import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { RestaurantService, Page } from '../../../core/services/restaurant.service';
import { Restaurant } from '../../../core/models/restaurant.model';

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

  // Pagination & Sorting
  currentPage = 0;
  pageSize = 9;
  totalElements = 0;
  totalPages = 0;
  sortBy = 'name';
  sortOrder = 'asc';

  cuisineTypes = ['Włoska', 'Japońska', 'Amerykańska', 'Chińska', 'Meksykańska'];

  constructor(private restaurantService: RestaurantService) {}

  ngOnInit(): void {
    this.loadRestaurants();
  }

  loadRestaurants(): void {
    this.isLoading = true;
    const sort = `${this.sortBy},${this.sortOrder}`;

    this.restaurantService.getRestaurantsPage(
      this.currentPage,
      this.pageSize,
      this.selectedCuisine || undefined,
      this.minRating || undefined,
      this.searchTerm || undefined,
      sort
    ).subscribe({
      next: (page) => {
        this.restaurants = page.content;
        this.filteredRestaurants = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading restaurants', error);
        this.isLoading = false;
      }
    });
  }

  onSearchChange(): void {
    this.currentPage = 0;
    this.loadRestaurants();
  }

  onCuisineChange(): void {
    this.currentPage = 0;
    this.loadRestaurants();
  }

  onRatingChange(): void {
    this.currentPage = 0;
    this.loadRestaurants();
  }

  clearFilters(): void {
    this.searchTerm = '';
    this.selectedCuisine = '';
    this.minRating = 0;
    this.currentPage = 0;
    this.loadRestaurants();
  }

  nextPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage++;
      this.loadRestaurants();
    }
  }

  previousPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.loadRestaurants();
    }
  }

  goToPage(page: number): void {
    this.currentPage = page;
    this.loadRestaurants();
  }

  getPageNumbers(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i);
  }
}
