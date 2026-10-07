import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Restaurant, MenuItem } from '../models/restaurant.model';

@Injectable({
  providedIn: 'root'
})
export class RestaurantService {
  private apiUrl = 'http://localhost:9090/api';

  constructor(private http: HttpClient) {}

  getAllRestaurants(): Observable<Restaurant[]> {
    return this.http.get<Restaurant[]>(`${this.apiUrl}/restaurants`);
  }

  searchRestaurants(search?: string, cuisineType?: string, minRating?: number): Observable<Restaurant[]> {
    let params = new HttpParams();

    if (search) {
      params = params.set('search', search);
    }
    if (cuisineType) {
      params = params.set('cuisineType', cuisineType);
    }
    if (minRating) {
      params = params.set('minRating', minRating.toString());
    }

    return this.http.get<Restaurant[]>(`${this.apiUrl}/restaurants`, { params });
  }

  getRestaurantById(id: number): Observable<Restaurant> {
    return this.http.get<Restaurant>(`${this.apiUrl}/restaurants/${id}`);
  }

  getRestaurantMenu(restaurantId: number): Observable<MenuItem[]> {
    return this.http.get<MenuItem[]>(`${this.apiUrl}/menu-items/restaurant/${restaurantId}`);
  }
}
