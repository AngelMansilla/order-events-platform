# Order Events Platform

Backend project for practicing modern Java and Spring Boot development through an incremental order management system.

The project is intentionally built step by step. Each feature is added in small, understandable changes instead of generating the whole application at once.

## Current Status

Initial Spring Boot project bootstrap.

There is no business logic yet.

## Tech Stack

Current stack:

- Java 21
- Spring Boot 3.5.x
- Maven
- Spring Web MVC
- Bean Validation
- Spring Boot Actuator

Planned additions include PostgreSQL, Flyway, Docker, security, caching, messaging, observability and CI/CD.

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

## Running locally

 Run tests:
```bash
./mvnw clean test
```

 Run the application:
```bash
./mvnw spring-boot:run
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
