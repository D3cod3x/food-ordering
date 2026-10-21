import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { RestaurantService } from '../../../core/services/restaurant.service';
import { CartService } from '../../../core/services/cart.service';
import { Restaurant, MenuItem } from '../../../core/models/restaurant.model';

@Component({
  selector: 'app-restaurant-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './restaurant-details.component.html',
  styleUrls: ['./restaurant-details.component.css']
})
export class RestaurantDetailsComponent implements OnInit {
  restaurant: Restaurant | null = null;
  menuItems: MenuItem[] = [];
  isLoading = false;
  showToast = false;
  toastMessage = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private restaurantService: RestaurantService,
    private cartService: CartService
  ) {}

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.loadRestaurant(id);
      this.loadMenu(id);
    }
  }

  loadRestaurant(id: number): void {
    this.isLoading = true;
    this.restaurantService.getRestaurantById(id).subscribe({
      next: (data) => {
        this.restaurant = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading restaurant', error);
        this.isLoading = false;
      }
    });
  }

  loadMenu(restaurantId: number): void {
    this.restaurantService.getRestaurantMenu(restaurantId).subscribe({
      next: (data) => {
        this.menuItems = data;
      },
      error: (error) => {
        console.error('Error loading menu', error);
      }
    });
  }

  addToCart(menuItem: MenuItem): void {
    this.cartService.addToCart(menuItem, 1);
    this.toastMessage = `${menuItem.name} dodano do koszyka!`;
    this.showToast = true;

    setTimeout(() => {
      this.showToast = false;
    }, 3000);
  }

  goBack(): void {
    this.router.navigate(['/restaurants']);
  }
}
