import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { RestaurantListComponent } from './features/restaurants/restaurant-list/restaurant-list.component';
import { RestaurantDetailsComponent } from './features/restaurants/restaurant-details/restaurant-details.component';
import { CartComponent } from './features/orders/cart/cart.component';
import { OrderListComponent } from './features/orders/order-list/order-list.component';
import { authGuard } from './core/guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/restaurants', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  {
    path: 'restaurants',
    component: RestaurantListComponent,
    canActivate: [authGuard]
  },
  {
    path: 'restaurants/:id',
    component: RestaurantDetailsComponent,
    canActivate: [authGuard]
  },
  {
    path: 'cart',
    component: CartComponent,
    canActivate: [authGuard]
  },
  {
    path: 'orders',
    component: OrderListComponent,
    canActivate: [authGuard]
  },
  { path: '**', redirectTo: '/restaurants' }
];
