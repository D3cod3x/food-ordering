import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpParams } from '@angular/common/http';
import { AdminService } from '../../../core/services/admin.service';
import { Order, OrderStatus } from '../../../core/models/order.model';
import { Page } from '../../../core/services/restaurant.service';

@Component({
  selector: 'app-manage-orders',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manage-orders.component.html',
  styleUrls: ['./manage-orders.component.css']
})
export class ManageOrdersComponent implements OnInit {
  orders: Order[] = [];
  filteredOrders: Order[] = [];
  isLoading = false;

  // Data for dropdowns
  customers: any[] = [];
  restaurants: any[] = [];

  // Filters - poprawione
  selectedStatus = '';
  selectedCustomerId: number | null = null;
  selectedRestaurantId: number | null = null;
  dateFrom = '';
  dateTo = '';
  searchOrderNumber = '';

  // Pagination & Sorting
  currentPage = 0;
  pageSize = 10;
  totalElements = 0;
  totalPages = 0;
  sortBy = 'orderDate';
  sortOrder = 'desc';

  // Status modal
  showStatusModal = false;
  selectedOrder: Order | null = null;
  newStatus = '';

  statusOptions = [
    { value: '', label: 'Wszystkie' },
    { value: 'PENDING', label: 'Oczekuje' },
    { value: 'CONFIRMED', label: 'Potwierdzone' },
    { value: 'PREPARING', label: 'Przygotowywane' },
    { value: 'OUT_FOR_DELIVERY', label: 'W dostawie' },
    { value: 'DELIVERED', label: 'Dostarczone' },
    { value: 'CANCELLED', label: 'Anulowane' }
  ];

  constructor(
    private adminService: AdminService,
    private http: HttpClient
  ) {}

  ngOnInit(): void {
    this.loadCustomers();
    this.loadRestaurants();
    this.loadOrders();
  }

  loadCustomers(): void {
    this.http.get<any[]>('http://localhost:9090/api/customers').subscribe({
      next: (data) => {
        this.customers = data;
      },
      error: (error) => console.error('Error loading customers', error)
    });
  }

  loadRestaurants(): void {
    this.http.get<any[]>('http://localhost:9090/api/restaurants').subscribe({
      next: (data) => {
        this.restaurants = data;
      },
      error: (error) => console.error('Error loading restaurants', error)
    });
  }

  loadOrders(): void {
    this.isLoading = true;
    const sort = `${this.sortBy},${this.sortOrder}`;

    let params = new HttpParams()
      .set('page', this.currentPage.toString())
      .set('size', this.pageSize.toString())
      .set('sort', sort);

    if (this.selectedStatus) params = params.set('status', this.selectedStatus);
    if (this.selectedCustomerId) params = params.set('customerId', this.selectedCustomerId.toString());
    if (this.selectedRestaurantId) params = params.set('restaurantId', this.selectedRestaurantId.toString());

    // Konwersja dat do ISO format
    if (this.dateFrom) {
      const isoDateFrom = this.dateFrom + 'T00:00:00';
      params = params.set('dateFrom', isoDateFrom);
    }
    if (this.dateTo) {
      const isoDateTo = this.dateTo + 'T23:59:59';
      params = params.set('dateTo', isoDateTo);
    }

    if (this.searchOrderNumber) params = params.set('search', this.searchOrderNumber);

    this.http.get<Page<Order>>('http://localhost:9090/api/orders/page', { params }).subscribe({
      next: (page) => {
        this.orders = page.content;
        this.filteredOrders = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading orders', error);
        this.isLoading = false;
      }
    });
  }

  onFilterChange(): void {
    this.currentPage = 0;
    this.loadOrders();
  }

  clearFilters(): void {
    this.selectedStatus = '';
    this.selectedCustomerId = null;
    this.selectedRestaurantId = null;
    this.dateFrom = '';
    this.dateTo = '';
    this.searchOrderNumber = '';
    this.currentPage = 0;
    this.loadOrders();
  }

  changeSort(field: string): void {
    if (this.sortBy === field) {
      this.sortOrder = this.sortOrder === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortBy = field;
      this.sortOrder = 'asc';
    }
    this.currentPage = 0;
    this.loadOrders();
  }

  nextPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage++;
      this.loadOrders();
    }
  }

  previousPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.loadOrders();
    }
  }

  goToPage(page: number): void {
    this.currentPage = page;
    this.loadOrders();
  }

  getPageNumbers(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i);
  }

  changeOrderStatus(order: Order): void {
    this.selectedOrder = order;
    this.newStatus = order.status;
    this.showStatusModal = true;
  }

  closeStatusModal(): void {
    this.showStatusModal = false;
    this.selectedOrder = null;
  }

  confirmStatusChange(): void {
    if (this.selectedOrder && this.newStatus) {
      this.adminService.updateOrderStatus(this.selectedOrder.id, this.newStatus).subscribe({
        next: () => {
          this.loadOrders();
          this.closeStatusModal();
        },
        error: (error) => {
          console.error('Error updating order status', error);
          alert('Błąd aktualizacji statusu');
        }
      });
    }
  }

  getStatusBadgeClass(status: string): string {
    const classes: { [key: string]: string } = {
      'PENDING': 'bg-yellow-100 text-yellow-800',
      'CONFIRMED': 'bg-blue-100 text-blue-800',
      'PREPARING': 'bg-purple-100 text-purple-800',
      'OUT_FOR_DELIVERY': 'bg-orange-100 text-orange-800',
      'DELIVERED': 'bg-green-100 text-green-800',
      'CANCELLED': 'bg-red-100 text-red-800'
    };
    return classes[status] || 'bg-gray-100 text-gray-800';
  }

  getStatusText(status: string): string {
    const texts: { [key: string]: string } = {
      'PENDING': 'Oczekuje',
      'CONFIRMED': 'Potwierdzone',
      'PREPARING': 'Przygotowywane',
      'OUT_FOR_DELIVERY': 'W dostawie',
      'DELIVERED': 'Dostarczone',
      'CANCELLED': 'Anulowane'
    };
    return texts[status] || status;
  }
}
