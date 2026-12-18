# Store API

Java 21 + Spring Boot modular-monolith backend for an e-commerce platform.

## Modules
- identity — authentication, authorization and registration
- user — customer profiles
- catalog — products, categories and search
- cart — shopping carts
- order — checkout and order lifecycle
- payment — payment provider integration and refunds
- inventory — stock and reservations
- review — product ratings and reviews
- common — health endpoint and shared infrastructure

Each module owns its API, application/service, domain and infrastructure code. Avoid directly modifying another module's repositories; use public application services or domain events.

## Requirements
- JDK 21
- Docker Compose
- Maven 3.6.3+

## Run locally
1. Start PostgreSQL: `docker compose up -d postgres`
2. Run the API: `mvn spring-boot:run`
3. Check health: http://localhost:8080/actuator/health

## Product Catalog API
- `GET /api/v1/products?page=0&size=20` — public, paginated product list
- `GET /api/v1/products/{id}` — public product details
- `POST /api/v1/products` — authenticated product creation
- `PUT /api/v1/products/{id}` — authenticated product update
- `DELETE /api/v1/products/{id}` — authenticated product deletion

## Category API
- `GET /api/v1/categories` — public category list
- `GET /api/v1/categories/{id}` — public category details
- `POST /api/v1/categories` — authenticated category creation
- `PUT /api/v1/categories/{id}` — authenticated category update
- `DELETE /api/v1/categories/{id}` — authenticated category deletion; rejected while products reference it

Product create/update requests may include `categoryId`. It is optional to preserve support for uncategorized products. Category names and slugs are unique; slugs are normalized to lowercase.

Product writes and category writes currently use Spring Security HTTP Basic authentication as a temporary access gate. The scaffold does not yet include user accounts, roles, or admin authorization; replace this with the identity module before production. Public product reads expose products regardless of status for now; storefront filtering is a follow-up.

## Database
Flyway V1 creates products. Flyway V2 creates categories and adds the nullable product-to-category foreign key, preserving existing products.

## Configuration
Copy `.env.example` to `.env` and provide local values. Never commit real credentials. The datasource password fallback is development-only; replace it outside local development.
