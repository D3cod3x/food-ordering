import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Restaurant, MenuItem } from '../models/restaurant.model';

export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}

@Injectable({
  providedIn: 'root'
})
export class RestaurantService {
  private apiUrl = 'http://localhost:9090/api';

  constructor(private http: HttpClient) {}

  // ===== RESTAURANTS =====

  getAllRestaurants(): Observable<Restaurant[]> {
    return this.http.get<Restaurant[]>(`${this.apiUrl}/restaurants`);
  }

  getRestaurantsPage(
    page: number = 0,
    size: number = 20,
    cuisineType?: string,
    minRating?: number,
    search?: string,
    sort?: string
  ): Observable<Page<Restaurant>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    if (cuisineType) params = params.set('cuisineType', cuisineType);
    if (minRating) params = params.set('minRating', minRating.toString());
    if (search) params = params.set('search', search);
    if (sort) params = params.set('sort', sort);

    return this.http.get<Page<Restaurant>>(`${this.apiUrl}/restaurants/page`, { params });
  }

  getRestaurantById(id: number): Observable<Restaurant> {
    return this.http.get<Restaurant>(`${this.apiUrl}/restaurants/${id}`);
  }

  // ===== MENU ITEMS =====

  getRestaurantMenu(restaurantId: number): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(`${this.apiUrl}/menu-items/restaurant/${restaurantId}`);
  }

  getMenuItemsPage(
    page: number = 0,
    size: number = 20,
    category?: string,
    available?: boolean,
    restaurantId?: number,
    search?: string,
    sort?: string
  ): Observable<Page<MenuItem>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    if (category) params = params.set('category', category);
    if (available !== undefined) params = params.set('available', available.toString());
    if (restaurantId) params = params.set('restaurantId', restaurantId.toString());
    if (search) params = params.set('search', search);
    if (sort) params = params.set('sort', sort);

    return this.http.get<Page<MenuItem>>(`${this.apiUrl}/menu-items/page`, { params });
  }
}
