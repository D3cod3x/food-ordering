# Food Ordering Backend

## Project Description
This is a backend service for a Food Ordering application. It provides RESTful APIs to manage customers, menu items, restaurants, and orders. The service handles order processing, querying, and basic management of these entities.

## Technology Stack
- Java 17
- Spring Boot 4
- Spring Data JPA
- PostgreSQL
- MapStruct (for object mapping)
- Lombok (boilerplate reduction)
- SpringDoc OpenAPI (Swagger UI for API documentation)
- Docker and Docker Compose for containerization

## REST API Main Endpoints
### Customers
- `GET /api/customers` - List all customers
- `GET /api/customers/{id}` - Get customer by ID
- `GET /api/customers/email/{email}` - Get customer by email
- `POST /api/customers` - Create a new customer
- `PUT /api/customers/{id}` - Update a customer
- `DELETE /api/customers/{id}` - Delete a customer

### Menu Items
- `GET /api/menu-items` - List all menu items
- `GET /api/menu-items/page` - Get paged menu items with filters
- `GET /api/menu-items/restaurant/{restaurantId}` - List menu items by restaurant
- `GET /api/menu-items/{id}` - Get menu item by ID
- `POST /api/menu-items` - Create a menu item
- `PUT /api/menu-items/{id}` - Update a menu item
- `DELETE /api/menu-items/{id}` - Delete a menu item

### Orders
- `GET /api/orders` - List all orders
- `GET /api/orders/page` - Get paged orders with filters
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/number/{orderNumber}` - Get order by order number
- `GET /api/orders/customer/{customerId}` - List orders by customer
- `POST /api/orders` - Create an order
- `PATCH /api/orders/{id}/status` - Update order status
- `DELETE /api/orders/{id}` - Delete an order

### Restaurants
- `GET /api/restaurants` - List all restaurants
- `GET /api/restaurants/page` - Get paged restaurants with filters
- `GET /api/restaurants/{id}` - Get restaurant by ID
- `POST /api/restaurants` - Create a restaurant
- `PUT /api/restaurants/{id}` - Update a restaurant
- `DELETE /api/restaurants/{id}` - Delete a restaurant

## Running the Application

### Using Docker Compose
1. Copy `.env.example` to `.env` and set the environment variables:
```
cp .env.example .env
# Adjust DB_PASSWORD if needed
```
2. Run Docker Compose to start PostgreSQL and the backend service:
```
docker-compose up --build
```
The backend will be available at `http://localhost:9090`.

### Running Locally with Maven
1. Make sure PostgreSQL is running locally with the database `foodorderdb` created, and the user credentials match your `.env` settings.
2. Build and run the Spring Boot application:
```
mvn clean spring-boot:run
```

## API Documentation
Swagger UI is available at `http://localhost:9090/swagger-ui.html` when the service is running.

---

This project is ready for demonstration to recruiters with environment variable management and full documentation for setup and usage.