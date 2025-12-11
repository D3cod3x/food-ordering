import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RestaurantService } from '../../../core/services/restaurant.service';
import { AdminService } from '../../../core/services/admin.service';
import { Restaurant } from '../../../core/models/restaurant.model';

@Component({
  selector: 'app-manage-restaurants',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manage-restaurants.component.html',
  styleUrls: ['./manage-restaurants.component.css']
})
export class ManageRestaurantsComponent implements OnInit {
  restaurants: Restaurant[] = [];
  isLoading = false;
  showForm = false;
  isEditing = false;

  formData: Restaurant = {
    id: 0,
    name: '',
    description: '',
    cuisineType: '',
    rating: 0,
    imageUrl: ''
  };

  constructor(
    private restaurantService: RestaurantService,
    private adminService: AdminService
  ) {}

  ngOnInit(): void {
    this.loadRestaurants();
  }

  loadRestaurants(): void {
    this.isLoading = true;
    this.restaurantService.getAllRestaurants().subscribe({
      next: (data) => {
        this.restaurants = data;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading restaurants', error);
        this.isLoading = false;
      }
    });
  }

  openCreateForm(): void {
    this.showForm = true;
    this.isEditing = false;
    this.formData = {
      id: 0,
      name: '',
      description: '',
      cuisineType: '',
      rating: 0,
      imageUrl: ''
    };
  }

  openEditForm(restaurant: Restaurant): void {
    this.showForm = true;
    this.isEditing = true;
    this.formData = { ...restaurant };
  }

  closeForm(): void {
    this.showForm = false;
  }

  saveRestaurant(): void {
    if (this.isEditing) {
      // EDIT - wysyłamy z ID
      this.adminService.updateRestaurant(this.formData.id, this.formData).subscribe({
        next: () => {
          this.loadRestaurants();
          this.closeForm();
        },
        error: (error) => {
          console.error('Error updating restaurant', error);
          alert('Błąd aktualizacji restauracji');
        }
      });
    } else {
      // CREATE - tworzymy nowy obiekt bez ID
      const { id, ...restaurantData } = this.formData;

      this.adminService.createRestaurant(restaurantData as Restaurant).subscribe({
        next: () => {
          this.loadRestaurants();
          this.closeForm();
        },
        error: (error) => {
          console.error('Error creating restaurant', error);
          alert('Błąd tworzenia restauracji');
        }
      });
    }
  }

  deleteRestaurant(id: number, name: string): void {
    if (confirm(`Czy na pewno chcesz usunąć restaurację "${name}"?`)) {
      this.adminService.deleteRestaurant(id).subscribe({
        next: () => {
          alert('Restauracja usunięta!');
          this.loadRestaurants();
        },
        error: (error) => {
          console.error('Error deleting restaurant', error);
          alert('Błąd usuwania restauracji');
        }
      });
    }
  }
}
