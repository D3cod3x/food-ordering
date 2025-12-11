import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RestaurantService, Page } from '../../../core/services/restaurant.service';
import { AdminService } from '../../../core/services/admin.service';
import { MenuItem, Restaurant } from '../../../core/models/restaurant.model';

@Component({
  selector: 'app-manage-menu-items',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './manage-menu-items.component.html',
  styleUrls: ['./manage-menu-items.component.css']
})
export class ManageMenuItemsComponent implements OnInit {
  menuItems: MenuItem[] = [];
  restaurants: Restaurant[] = [];
  isLoading = false;
  showForm = false;
  isEditing = false;

  // Filters
  selectedRestaurant = '';
  selectedCategory = '';

  // Pagination & Sorting
  currentPage = 0;
  pageSize = 10;
  totalElements = 0;
  totalPages = 0;
  sortBy = 'name';
  sortOrder = 'asc';

  formData: MenuItem = {
    id: 0,
    name: '',
    description: '',
    price: 0,
    category: '',
    imageUrl: '',
    available: true,
    restaurantId: 0,
    restaurantName: ''
  };

  constructor(
    private adminService: AdminService,
    private restaurantService: RestaurantService
  ) {}

  ngOnInit(): void {
    this.loadRestaurants();
    this.loadMenuItems();
  }

  loadRestaurants(): void {
    this.restaurantService.getAllRestaurants().subscribe({
      next: (data) => {
        this.restaurants = data;
      },
      error: (error) => console.error('Error loading restaurants', error)
    });
  }

  loadMenuItems(): void {
    this.isLoading = true;

    const restaurantId = this.selectedRestaurant ? Number(this.selectedRestaurant) : undefined;
    const category = this.selectedCategory || undefined;
    const sort = `${this.sortBy},${this.sortOrder}`;

    this.restaurantService.getMenuItemsPage(
      this.currentPage,
      this.pageSize,
      category,
      undefined,
      restaurantId,
      undefined,
      sort
    ).subscribe({
      next: (page) => {
        this.menuItems = page.content;
        this.totalElements = page.totalElements;
        this.totalPages = page.totalPages;
        this.isLoading = false;
      },
      error: (error) => {
        console.error('Error loading menu items', error);
        this.isLoading = false;
      }
    });
  }

  onFilterChange(): void {
    this.currentPage = 0;
    this.loadMenuItems();
  }

  nextPage(): void {
    if (this.currentPage < this.totalPages - 1) {
      this.currentPage++;
      this.loadMenuItems();
    }
  }

  previousPage(): void {
    if (this.currentPage > 0) {
      this.currentPage--;
      this.loadMenuItems();
    }
  }

  goToPage(page: number): void {
    this.currentPage = page;
    this.loadMenuItems();
  }

  changeSort(field: string): void {
    if (this.sortBy === field) {
      this.sortOrder = this.sortOrder === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortBy = field;
      this.sortOrder = 'asc';
    }
    this.currentPage = 0;
    this.loadMenuItems();
  }

  openCreateForm(): void {
    this.showForm = true;
    this.isEditing = false;
    this.formData = {
      id: 0,
      name: '',
      description: '',
      price: 0,
      category: '',
      imageUrl: '',
      available: true,
      restaurantId: 0,
      restaurantName: ''
    };
  }

  openEditForm(menuItem: MenuItem): void {
    this.showForm = true;
    this.isEditing = true;
    this.formData = { ...menuItem };
  }

  closeForm(): void {
    this.showForm = false;
  }

  saveMenuItem(): void {
    if (this.isEditing) {
      this.adminService.updateMenuItem(this.formData.id, this.formData).subscribe({
        next: () => {
          this.loadMenuItems();
          this.closeForm();
        },
        error: (error) => {
          console.error('Error updating menu item', error);
          alert('Błąd aktualizacji pozycji menu');
        }
      });
    } else {
      // CREATE - tworzymy nowy obiekt bez ID i restaurantName
      const { id, restaurantName, ...menuItemData } = this.formData;

      this.adminService.createMenuItem(menuItemData as MenuItem).subscribe({
        next: () => {
          this.loadMenuItems();
          this.closeForm();
        },
        error: (error) => {
          console.error('Error creating menu item', error);
          alert('Błąd tworzenia pozycji menu');
        }
      });
    }
  }

  deleteMenuItem(id: number, name: string): void {
    if (confirm(`Czy na pewno chcesz usunąć "${name}"?`)) {
      this.adminService.deleteMenuItem(id).subscribe({
        next: () => {
          this.loadMenuItems();
        },
        error: (error) => {
          console.error('Error deleting menu item', error);
          alert('Błąd usuwania pozycji menu');
        }
      });
    }
  }

  getUniqueCategories(): string[] {
    return [...new Set(this.menuItems.map(item => item.category))];
  }

  getPageNumbers(): number[] {
    return Array.from({ length: this.totalPages }, (_, i) => i);
  }
}
