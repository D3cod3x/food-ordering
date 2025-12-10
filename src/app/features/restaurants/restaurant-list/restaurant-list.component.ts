import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RestaurantService } from '../../../core/services/restaurant.service';
import { Restaurant } from '../../../core/models/restaurant.model';
import {RouterLink} from '@angular/router';

@Component({
  selector: 'app-restaurant-list',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './restaurant-list.component.html',
  styleUrls: ['./restaurant-list.component.css']
})
export class RestaurantListComponent implements OnInit {
  restaurants: Restaurant[] = [];
  filteredRestaurants: Restaurant[] = [];
  isLoading = false;

  // Filtry
  searchTerm = '';
  selectedCuisine = '';
  minRating = 0;

  cuisineTypes = ['Włoska', 'Japońska', 'Amerykańska', 'Chińska', 'Meksykańska'];

  constructor(private restaurantService: RestaurantService) {}

  ngOnInit(): void {
    this.loadRestaurants();
  }

  loadRestaurants(): void {
    this.isLoading = true;
    this.restaurantService.getAllRestaurants().subscribe({
      next: (data) => {
        this.restaurants = data;
        this.applyFilters();
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading restaurants', error);
        this.isLoading = false;
      }
    });
  }

  applyFilters(): void {
    this.filteredRestaurants = this.restaurants.filter(restaurant => {
      const matchesSearch = !this.searchTerm ||
        restaurant.name.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
        restaurant.description.toLowerCase().includes(this.searchTerm.toLowerCase());

      const matchesCuisine = !this.selectedCuisine ||
        restaurant.cuisineType === this.selectedCuisine;

      const matchesRating = restaurant.rating >= this.minRating;

      return matchesSearch && matchesCuisine && matchesRating;
    });
  }

  onSearchChange(): void {
    this.applyFilters();
  }

  onCuisineChange(): void {
    this.applyFilters();
  }

  onRatingChange(): void {
    this.applyFilters();
  }

  clearFilters(): void {
    this.searchTerm = '';
    this.selectedCuisine = '';
    this.minRating = 0;
    this.applyFilters();
  }
}
