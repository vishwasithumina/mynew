# Store API

Java 21 + Spring Boot 4.2 modular-monolith backend for an e-commerce platform.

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

As features grow, each module should own its API, application/service, domain and infrastructure code. Avoid directly modifying another module's repositories; use public application services or domain events.

## Requirements
- JDK 21
- Docker Compose
- Maven 3.6.3+

## Run locally
1. Start PostgreSQL: `docker compose up -d postgres`
2. Run the API: `mvn spring-boot:run`
3. Check: http://localhost:8080/api/v1/health

## Configuration
Copy `.env.example` to `.env` and provide local values. Never commit real credentials. The datasource password fallback is development-only; replace it outside local development.

## Current scope
This commit establishes the project foundation and module boundaries. Business workflows, database migrations, authentication rules, payment integration and automated integration tests are not implemented yet.
