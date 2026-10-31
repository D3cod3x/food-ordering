import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpParams } from '@angular/common/http';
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

  // Filters
  searchTerm = '';
  selectedCuisine = '';
  minRating = 0;

  // Dynamiczne cuisineTypes z backendu
  cuisineTypes: string[] = [];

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
    private adminService: AdminService,
    private http: HttpClient
  ) {}

  ngOnInit(): void {
    this.loadRestaurants();
    this.loadCuisineTypes();
  }

  loadCuisineTypes(): void {
    // Pobierz unikalne typy kuchni z backendu
    this.restaurantService.getAllRestaurants().subscribe({
      next: (data) => {
        // Wyciągnij unikalne cuisineTypes
        this.cuisineTypes = [...new Set(data.map(r => r.cuisineType))].sort();
      },
      error: (error) => console.error('Error loading cuisine types', error)
    });
  }

  loadRestaurants(): void {
    this.isLoading = true;

    // Używamy endpoint /page z SFWP
    this.restaurantService.getRestaurantsPage(
      0,  // page
      100, // size (duży rozmiar żeby pobrać wszystkie)
      this.selectedCuisine || undefined,
      this.minRating || undefined,
      this.searchTerm || undefined,
      'name,asc' // sortowanie
    ).subscribe({
      next: (page) => {
        this.restaurants = page.content;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading restaurants', error);
        this.isLoading = false;
      }
    });
  }

  onFilterChange(): void {
    this.loadRestaurants();
  }

  clearFilters(): void {
    this.searchTerm = '';
    this.selectedCuisine = '';
    this.minRating = 0;
    this.loadRestaurants();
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
      this.adminService.updateRestaurant(this.formData.id, this.formData).subscribe({
        next: () => {
          this.loadRestaurants();
          this.loadCuisineTypes(); // Odśwież listę typów kuchni
          this.closeForm();
        },
        error: (error) => {
          console.error('Error updating restaurant', error);
          alert('Błąd aktualizacji restauracji');
        }
      });
    } else {
      const { id, ...restaurantData } = this.formData;

      this.adminService.createRestaurant(restaurantData as Restaurant).subscribe({
        next: () => {
          this.loadRestaurants();
          this.loadCuisineTypes(); // Odśwież listę typów kuchni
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
          this.loadRestaurants();
          this.loadCuisineTypes(); // Odśwież listę typów kuchni
        },
        error: (error) => {
          console.error('Error deleting restaurant', error);
          alert('Błąd usuwania restauracji');
        }
      });
    }
  }
}
