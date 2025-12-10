import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CartService, CartItem } from '../../../core/services/cart.service';
import { OrderService } from '../../../core/services/order.service';
import { AuthService } from '../../../core/services/auth.service';
import { CreateOrderRequest } from '../../../core/models/order.model';


@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent implements OnInit {
  cartItems: CartItem[] = [];
  deliveryAddress = '';
  isSubmitting = false;
  errorMessage = '';
  showConfirmModal = false;
  itemToRemove: number | null = null;
  showSuccessToast = false;
  successMessage = '';

  constructor(
    private cartService: CartService,
    private orderService: OrderService,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.cartService.cart$.subscribe(items => {
      this.cartItems = items;
    });
  }

  getTotalPrice(): number {
    return this.cartService.getTotalPrice();
  }

  updateQuantity(menuItemId: number, quantity: number): void {
    this.cartService.updateQuantity(menuItemId, quantity);
  }

  removeItem(menuItemId: number): void {
    this.itemToRemove = menuItemId;
    this.showConfirmModal = true;
  }

  confirmRemove(): void {
    if (this.itemToRemove !== null) {
      this.cartService.removeFromCart(this.itemToRemove);
      this.showConfirmModal = false;
      this.itemToRemove = null;
    }
  }

  cancelRemove(): void {
    this.showConfirmModal = false;
    this.itemToRemove = null;
  }

  showClearModal = false;

  clearCart(): void {
    this.showClearModal = true;
  }

  confirmClear(): void {
    this.cartService.clearCart();
    this.showClearModal = false;
  }

  cancelClear(): void {
    this.showClearModal = false;
  }

  placeOrder(): void {
    if (!this.deliveryAddress) {
      this.errorMessage = 'Proszę podać adres dostawy';
      return;
    }

    if (this.cartItems.length === 0) {
      this.errorMessage = 'Koszyk jest pusty';
      return;
    }

    const user = this.authService.getCurrentUser();
    if (!user) {
      this.router.navigate(['/login']);
      return;
    }

    this.isSubmitting = true;
    this.errorMessage = '';

    // Pobierz customerId z backendu
    this.authService.getCustomerId().subscribe({
      next: (customerId) => {
        if (!customerId) {
          this.errorMessage = 'Nie znaleziono danych klienta';
          this.isSubmitting = false;
          return;
        }

        const restaurantId = this.cartItems[0].menuItem.restaurantId;

        const orderRequest: CreateOrderRequest = {
          customerId: customerId,
          restaurantId: restaurantId,
          deliveryAddress: this.deliveryAddress,
          items: this.cartItems.map(item => ({
            menuItemId: item.menuItem.id,
            quantity: item.quantity
          }))
        };

        // Złóż zamówienie
        this.orderService.createOrder(orderRequest).subscribe({
          next: (order) => {
            this.successMessage = `Zamówienie ${order.orderNumber} zostało złożone!`;
            this.showSuccessToast = true;
            this.cartService.clearCart();

            setTimeout(() => {
              this.showSuccessToast = false;
              this.router.navigate(['/orders']);
            }, 2000);
          },
          error: (error) => {
            console.error('Error creating order', error);
            this.errorMessage = error.error?.message || 'Błąd przy składaniu zamówienia. Spróbuj ponownie.';
            this.isSubmitting = false;
          },
          complete: () => {
            this.isSubmitting = false;
          }
        });
      },
      error: (error) => {
        console.error('Error getting customerId', error);
        this.errorMessage = 'Błąd pobierania danych klienta';
        this.isSubmitting = false;
      }
    });
  }
}
