# Food Ordering Backend

Spring Boot REST API for the [Food Ordering](../README.md) application. It provides JWT authentication, restaurant/menu management, customers and orders, with PostgreSQL persistence and Swagger documentation.

## Requirements

- Java 17+
- Docker Desktop (PostgreSQL)
- Maven wrapper is included (`mvnw` / `mvnw.cmd`)

## Running

The full setup is described in the [root README](../README.md).

```bash
cd backend
cp .env.example .env        # Windows: copy .env.example .env
docker compose up -d        # starts PostgreSQL on DB_PORT (default 5433)
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

- API: **http://localhost:9090**
- Swagger UI: **http://localhost:9090/swagger-ui.html**
- OpenAPI JSON: **http://localhost:9090/api-docs**

## Demo accounts

| Role | Username | Password |
|---|---|---|
| ADMIN | `admin` | `admin123` |
| USER | `jan` | `password123` |
| USER | `anna` | `password123` |

## Authentication

Send the JWT returned by login/registration in the `Authorization` header:

```
Authorization: Bearer <token>
```

Public endpoints: `POST /api/auth/register`, `POST /api/auth/login`, `GET /api/restaurants*`, `GET /api/menu-items*`, Swagger and OpenAPI docs. Other endpoints require authentication.

## Main endpoints

### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`

### Restaurants
- `GET /api/restaurants`, `GET /api/restaurants/page`
- `GET /api/restaurants/{id}`
- `POST /api/restaurants`, `PUT /api/restaurants/{id}`, `DELETE /api/restaurants/{id}`

### Menu items
- `GET /api/menu-items`, `GET /api/menu-items/page`
- `GET /api/menu-items/restaurant/{restaurantId}`
- `GET /api/menu-items/{id}`
- `POST /api/menu-items`, `PUT /api/menu-items/{id}`, `DELETE /api/menu-items/{id}`

### Customers
- `GET /api/customers`, `GET /api/customers/{id}`
- `GET /api/customers/email/{email}`
- `POST /api/customers`, `PUT /api/customers/{id}`, `DELETE /api/customers/{id}`

### Orders
- `GET /api/orders`, `GET /api/orders/page`
- `GET /api/orders/{id}`, `GET /api/orders/number/{orderNumber}`, `GET /api/orders/customer/{customerId}`
- `POST /api/orders`
- `PATCH /api/orders/{id}/status`
- `DELETE /api/orders/{id}`
