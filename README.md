# Order Processor Service

Simple Spring Boot service for creating and fetching customer orders with PostgreSQL, Liquibase, RFC 7807 error handling, and audit logging.

## Stack
- Java 21, Spring Boot 4.x
- PostgreSQL 16, Liquibase
- Testcontainers, JUnit 5, MockMvc

## Endpoints
- `POST /api/v1/orders` — create an order (`201 Created`)
- `GET /api/v1/orders/{id}` — get order by ID (`200 OK` / `404 Not Found`)

Example body for `POST /api/v1/orders`:
```json
{
  "customerEmail": "alice@example.com",
  "customerPhone": "123-123-123",
  "description": "test order",
  "amount": 100.00,
  "channelType": "EMAIL"
}
```

## Run Locally
1. Start PostgreSQL in Docker:
```bash
docker run --name orders-postgres \
  -e POSTGRES_DB=orders \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  -d postgres:16-alpine
```
2. Run the app:
```bash
mvn spring-boot:run
```

## Run Tests
Make sure Docker is running:
```bash
mvn test
```