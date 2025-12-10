import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService } from '../../../core/services/admin.service';
import { Order, OrderStatus } from '../../../core/models/order.model';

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
  selectedStatus = '';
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

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.loadOrders();
  }

  loadOrders(): void {
    this.isLoading = true;
    this.adminService.getAllOrders().subscribe({
      next: (data) => {
        this.orders = data.sort((a, b) =>
          new Date(b.orderDate).getTime() - new Date(a.orderDate).getTime()
        );
        this.applyFilter();
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading orders', error);
        this.isLoading = false;
      }
    });
  }

  applyFilter(): void {
    if (!this.selectedStatus) {
      this.filteredOrders = this.orders;
    } else {
      this.filteredOrders = this.orders.filter(order => order.status === this.selectedStatus);
    }
  }

  onStatusFilterChange(): void {
    this.applyFilter();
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
