# ⚠️ PROJECT STATUS NOTICE 

#  This project started as a MONOLITH and is being migrated to MICROSERVICES 

### The current module split does not yet mean full service independence — this is a work in progress.
---
# E-Commerce Microservices
A Spring Boot–based e-commerce backend, structured as a multi-module Maven project, migrating from a monolithic design toward true independent microservices.
## Current Modules
| Module | Responsibility |
|---|---|
| `framework` | Shared code — common DTOs, exception handling, utilities |
| `security` | Authentication and authorization |
| `user` | User account management |
| `product` | Product catalog |
| `shopping-cart` | Cart and checkout logic |
## Tech Stack
- Java 17
- Spring Boot 3.4.0
- Spring Cloud 2024.0.0
- PostgreSQL
- Docker & Docker Compose
- MapStruct
## Architecture — Where This Stands Right Now
```
                 ┌─────────────┐
                 │  postgres-db │
                 └──────┬──────┘
        ┌───────────────┼────────────────┬─────────────────┐
        ▼                ▼                ▼                 ▼
 ┌─────────────┐  ┌──────────────┐ ┌───────────────┐ ┌──────────────────┐
 │ user-service │  │security-svc  │ │ product-svc    │ │ shopping-cart-svc │
 │   :8081      │  │   :8083      │ │    :8082       │ │      :8084        │
 └─────────────┘  └──────────────┘ └───────────────┘ └──────────────────┘
```
**Known architectural gaps, being addressed incrementally:**
- No API Gateway yet — each service is called directly on its own port
- No Service Discovery (Eureka) yet — services don't register/discover each other dynamically
- `user-service` and `security-service` currently share the same database (`user_db`) — this violates the database-per-service principle and is planned to be split
## Getting Started
### Prerequisites
- Java 17+
- Maven
- Docker & Docker Compose
### 1. Create a `.env` file in the project root
```
DB_USER=postgres
DB_PASS=your-local-password
USER_DB=user_db
PRODUCT_DB=product_db
SHOPPING_CART_DB=cart_db

USER_SERVICE_PORT=8081
PRODUCT_SERVICE_PORT=8082
SECURITY_SERVICE_PORT=8083
SHOPPING_CART_SERVICE_PORT=8084
```
### 2. Build all modules
```bash
mvn clean install
```
### 3. Run everything with Docker Compose
```bash
docker-compose up --build
```
Each service becomes available on its configured port (see table above).
## Roadmap
- [ ] Split `user_db` and `security_db` into fully independent databases
- [ ] Add a Eureka Server for service discovery
- [ ] Add a Spring Cloud Gateway as the single entry point
- [ ] Introduce async communication (Kafka/RabbitMQ) between services where appropriate
- [ ] Add centralized configuration (Spring Cloud Config)
## Security Notes
- `.env` is gitignored and never committed
- Application config files (`application.yml` / `application.properties`) are also gitignored per module — copy from `.example` files if provided, or configure locally
