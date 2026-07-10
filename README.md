# Order Events Platform
Backend project for practicing modern Java and Spring Boot development through an incremental order management system.
The project is intentionally built step by step. Each feature is added in small, understandable changes instead of generating the whole application at once.
## Current Status

The project currently supports:

- Creating orders through a REST API.
- Persisting orders using a JPA-backed repository adapter.
- Querying orders by id.
- Storing `OrderCreatedEvent` records in a transactional outbox table as part of the same database transaction as order creation.
- Publishing pending outbox events to Kafka through a scheduled publisher.
- Consuming `OrderCreatedEvent` messages from Kafka and projecting them into a MongoDB read model.
- Inspecting Kafka topics and messages locally with Kafka UI.

## Tech Stack
Current stack:
- Java 21
- Spring Boot 3.5.x
- Maven
- Spring Web MVC
- Bean Validation
- Spring Boot Actuator
- Spring Data JPA
- H2 Database
- Spring Kafka
- Spring Data MongoDB
- Docker Compose
- Kafka
- Kafka UI
- MongoDB

Planned additions include PostgreSQL, Flyway, security, caching, observability and CI/CD.
## Purpose
The project is intended to practice backend concepts commonly used in Java applications:
- REST API design
- Clean package structure
- Hexagonal Architecture
- Basic DDD concepts
- Testing
- Database persistence
- Docker-based local development
- Security
- Event-driven communication

## Architecture flow

The main order creation flow is:

```text
POST /api/orders
    ↓
OrderController
    ↓
CreateOrderService
    ↓
JPA order repository
    ↓
outbox_events table
    ↓
scheduled OutboxEventPublisher
    ↓
Kafka topic: order-created
    ↓
MongoOrderReadModelProjectionAdapter
    ↓
MongoDB read model
```

The project uses the transactional outbox pattern to avoid losing domain events when the order is saved successfully but Kafka publishing fails.

Instead of publishing directly to Kafka inside the request transaction, the application stores the event in the outbox_events table together with the order. A scheduled publisher later reads pending events, publishes them to Kafka, and marks them as published.


## Running locally
Run tests:
```bash
./mvnw clean test
```
### Start local infrastructure
Start Kafka, Kafka UI and MongoDB:
```bash
docker compose up -d
```
Check running services:
```bash
docker compose ps
```
Kafka UI is available at:
```text
http://localhost:8085
```
Stop local infrastructure:
```bash
docker compose down
```
Run the application:
```bash
./mvnw spring-boot:run
```
### API documentation
Swagger UI is available at:
```text
http://localhost:8080/swagger-ui.html
```
OpenAPI JSON is available at:
```text
http://localhost:8080/v3/api-docs
```
### Create an order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"11111111-1111-1111-1111-111111111111"}'
```
This creates an order, persists it, stores an `OrderCreatedEvent` in the transactional outbox, and the scheduled publisher later sends the event to Kafka so it can be projected into MongoDB.

The Kafka topic is:
```text
order-created
```
You can inspect the message in Kafka UI under:
```text
Topics → order-created → Messages
```
Check application health:
```text
GET http://localhost:8080/actuator/health
```
Expected response:
```json
{
  "status": "UP"
}
```
## Build
Create the application JAR:
```bash
./mvnw clean package
```
The generated artifact is created under:
```text
target/
```
## Git workflow
This project uses small feature branches and Conventional Commits.
Examples:
```text
chore: bootstrap Spring Boot project
feat: add order domain model
test: add order use case tests
infra: add docker compose environment
```
