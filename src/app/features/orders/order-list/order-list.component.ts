import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { OrderService } from '../../../core/services/order.service';
import { AuthService } from '../../../core/services/auth.service';
import { Order } from '../../../core/models/order.model';

@Component({
  selector: 'app-order-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './order-list.component.html',
  styleUrls: ['./order-list.component.css']
})
export class OrderListComponent implements OnInit {
  orders: Order[] = [];
  isLoading = false;

  constructor(
    private orderService: OrderService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.loadOrders();
  }

  loadOrders(): void {
    this.isLoading = true;

    this.authService.getCustomerId().subscribe({
      next: (customerId) => {
        if (!customerId) {
          this.isLoading = false;
          return;
        }

        this.orderService.getMyOrders(customerId).subscribe({
          next: (data) => {
            this.orders = data.sort((a, b) =>
              new Date(b.orderDate).getTime() - new Date(a.orderDate).getTime()
            );
            this.isLoading = false;
          },
          error: (error) => {
            console.error('Error loading orders', error);
            this.isLoading = false;
          }
        });
      },
      error: (error) => {
        console.error('Error getting customerId', error);
        this.isLoading = false;
      }
    });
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
