# Food Ordering

A full-stack food ordering application built with **Angular 18**, **Spring Boot 4** and **PostgreSQL 16**. It lets users browse restaurants, view menus, place orders and manage their order history. An admin panel provides CRUD tools for restaurants, menu items and orders.

## Features

- JWT-based registration and login (Spring Security + BCrypt)
- Restaurant list with filtering, sorting, pagination and search
- Restaurant details with menu items
- Shopping cart and order placement
- Order history for the logged-in customer
- Admin panel for restaurants, menu items and orders
- Swagger UI with request/response examples
- Sample data: 20 restaurants, menus and test orders

## Tech stack

| Layer | Technology |
|---|---|
| Frontend | Angular 18, TypeScript, Tailwind CSS |
| Backend | Java 17+, Spring Boot 4, Spring Data JPA, Spring Security, JWT (JJWT), MapStruct, Lombok |
| Database | PostgreSQL 16 |
| API docs | SpringDoc OpenAPI / Swagger UI |
| Infrastructure | Docker Compose (PostgreSQL) |

## Project structure

```
food-ordering/
├── backend/          # Spring Boot REST API
│   ├── src/main/java/com/foodorder/
│   ├── src/main/resources/application.properties
│   ├── docker-compose.yml
│   └── pom.xml
├── frontend/         # Angular application
│   ├── src/app/
│   └── package.json
└── README.md
```

## Prerequisites

- **Java 17+** (tested with Java 21)
- **Node.js 20+** and npm (Angular 18 requires a modern Node LTS)
- **Docker Desktop** (for PostgreSQL)
- Maven is not required — the project includes the Maven wrapper (`mvnw` / `mvnw.cmd`).

## Quick start

### 1. Start PostgreSQL

```bash
cd backend
cp .env.example .env        # Windows: copy .env.example .env
docker compose up -d
```

This starts only the database. By default it is exposed on **port 5433** (`DB_PORT` in `.env`), so it does not conflict with other local PostgreSQL instances on 5432.

### 2. Start the backend

```bash
cd backend
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

The API runs at **http://localhost:9090**.

- Swagger UI: **http://localhost:9090/swagger-ui.html**
- OpenAPI JSON: **http://localhost:9090/api-docs**

### 3. Start the frontend

```bash
cd frontend
npm install
npm start
```

Open **http://localhost:4200**.

## Demo accounts

The application seeds these accounts on first start:

| Role | Username | Password |
|---|---|---|
| ADMIN | `admin` | `admin123` |
| USER | `jan` | `password123` |
| USER | `anna` | `password123` |

You can also create a new account from the registration page.

## Configuration

The backend reads `backend/.env` (if present) via `spring.config.import`:

```properties
DB_PASSWORD=foodorder_pass
DB_PORT=5433
```

| Variable | Default | Description |
|---|---|---|
| `DB_PASSWORD` | `foodorder_pass` | PostgreSQL password |
| `DB_PORT` | `5432` | Host port for PostgreSQL (`.env.example` uses `5433`) |

If port 5432 is free on your machine, you can set `DB_PORT=5432` and the backend will connect to it automatically. The JWT secret has a development default in `JwtService`; override `jwt.secret` and `jwt.expiration` in production.

## API overview

Authentication is handled with a Bearer JWT. Public endpoints include registration/login and `GET` requests for restaurants and menu items; the remaining endpoints require the `Authorization: Bearer <token>` header.

| Area | Endpoints |
|---|---|
| Auth | `POST /api/auth/register`, `POST /api/auth/login` |
| Restaurants | `GET/POST/PUT/DELETE /api/restaurants`, `GET /api/restaurants/page` |
| Menu items | `GET/POST/PUT/DELETE /api/menu-items`, `GET /api/menu-items/page` |
| Customers | `GET/POST/PUT/DELETE /api/customers`, `GET /api/customers/email/{email}` |
| Orders | `GET/POST /api/orders`, `PATCH /api/orders/{id}/status`, `GET /api/orders/page` |

The full, interactive list is available in Swagger UI.

## Useful commands

```bash
# Backend build
cd backend
mvnw.cmd clean package          # Windows
./mvnw clean package            # macOS / Linux

# Frontend production build
cd frontend
npm run build

# Reset the database (removes all data)
cd backend
docker compose down -v
docker compose up -d
```

## Troubleshooting

- **`port is already allocated`** — another PostgreSQL instance is using the host port. Keep `DB_PORT=5433` in `.env`, or stop the other container.
- **Old `foodorder-postgres` container** — if an old container with that name exists, remove it with `docker rm foodorder-postgres` (or `docker compose down` from the old project) before starting the new one.
- **CORS errors** — the backend allows `http://localhost:4200` and `http://localhost:4201`; make sure the frontend runs on one of these ports.

## Author

**D3cod3x** — [github.com/D3cod3x](https://github.com/D3cod3x)
