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
    if (confirm('Czy na pewno chcesz usunąć ten produkt z koszyka?')) {
      this.cartService.removeFromCart(menuItemId);
    }
  }

  clearCart(): void {
    if (confirm('Czy na pewno chcesz wyczyścić cały koszyk?')) {
      this.cartService.clearCart();
    }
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
            alert(`Zamówienie ${order.orderNumber} zostało złożone!`);
            this.cartService.clearCart();
            this.router.navigate(['/orders']);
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
