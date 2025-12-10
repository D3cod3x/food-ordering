export interface Restaurant {
  id: number;
  name: string;
  description: string;
  cuisineType: string;
  rating: number;
  imageUrl: string;
}

export interface MenuItem {
  id: number;
  name: string;
  description: string;
  price: number;
  category: string;
  imageUrl: string;
  available: boolean;
  restaurantId: number;
  restaurantName: string;
}
