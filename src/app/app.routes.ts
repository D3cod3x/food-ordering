import { Routes } from '@angular/router';
import { LoginComponent } from './features/auth/login/login.component';
import { RegisterComponent } from './features/auth/register/register.component';
import { RestaurantListComponent } from './features/restaurants/restaurant-list/restaurant-list.component';
import { RestaurantDetailsComponent } from './features/restaurants/restaurant-details/restaurant-details.component';
import { CartComponent } from './features/orders/cart/cart.component';
import { OrderListComponent } from './features/orders/order-list/order-list.component';
import { DashboardComponent } from './features/admin/dashboard/dashboard.component';
import { ManageRestaurantsComponent } from './features/admin/manage-restaurants/manage-restaurants.component';
import { ManageOrdersComponent } from './features/admin/manage-orders/manage-orders.component';
import { authGuard } from './core/guards/auth.guard';
import { adminGuard } from './core/guards/admin.guard';
import { ManageMenuItemsComponent } from './features/admin/manage-menu-items/manage-menu-items.component';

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
  {
    path: 'admin',
    component: DashboardComponent,
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'admin/restaurants',
    component: ManageRestaurantsComponent,
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'admin/orders',
    component: ManageOrdersComponent,
    canActivate: [authGuard, adminGuard]
  },
  {
    path: 'admin/menu-items',
    component: ManageMenuItemsComponent,
    canActivate: [authGuard, adminGuard]
  },
  { path: '**', redirectTo: '/restaurants' }
];
