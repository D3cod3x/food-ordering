import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { MenuItem } from '../models/restaurant.model';

export interface CartItem {
  menuItem: MenuItem;
  quantity: number;
}

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private cartItems: CartItem[] = [];
  private cartSubject = new BehaviorSubject<CartItem[]>([]);

  public cart$ = this.cartSubject.asObservable();

  constructor() {
    this.loadCart();
  }

  addToCart(menuItem: MenuItem, quantity: number = 1): void {
    const existingItem = this.cartItems.find(item => item.menuItem.id === menuItem.id);

    if (existingItem) {
      existingItem.quantity += quantity;
    } else {
      this.cartItems.push({ menuItem, quantity });
    }

    this.saveCart();
  }

  removeFromCart(menuItemId: number): void {
    this.cartItems = this.cartItems.filter(item => item.menuItem.id !== menuItemId);
    this.saveCart();
  }

  updateQuantity(menuItemId: number, quantity: number): void {
    const item = this.cartItems.find(item => item.menuItem.id === menuItemId);
    if (item) {
      item.quantity = quantity;
      if (item.quantity <= 0) {
        this.removeFromCart(menuItemId);
      } else {
        this.saveCart();
      }
    }
  }

  clearCart(): void {
    this.cartItems = [];
    this.saveCart();
  }

  getCartItems(): CartItem[] {
    return this.cartItems;
  }

  getTotalPrice(): number {
    return this.cartItems.reduce((total, item) =>
      total + (item.menuItem.price * item.quantity), 0
    );
  }

  getItemCount(): number {
    return this.cartItems.reduce((count, item) => count + item.quantity, 0);
  }

  private saveCart(): void {
    localStorage.setItem('cart', JSON.stringify(this.cartItems));
    this.cartSubject.next(this.cartItems);
  }

  private loadCart(): void {
    const saved = localStorage.getItem('cart');
    if (saved) {
      this.cartItems = JSON.parse(saved);
      this.cartSubject.next(this.cartItems);
    }
  }
}
