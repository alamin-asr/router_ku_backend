# KU Router Backend

The backend REST API for the KU Router platform. Built with Spring Boot, it supports user authentication, OTP verification, events, competitions, workshops, and related registrations.

## Technology Stack

- Java 17
- Spring Boot 3.3.4
- Spring Web, Spring Security, and Spring Data JPA
- PostgreSQL and Flyway database migrations
- Redis for OTP data storage
- JWT authentication
- Spring Mail for sending OTP emails
- Springdoc OpenAPI / Swagger UI

## Prerequisites

- JDK 17+
- PostgreSQL
- Redis

The Maven Wrapper is included, so a separate Maven installation is not required.

## Getting Started

1. Clone the repository and change to the project directory.
2. Start PostgreSQL and Redis.
3. Configure the following properties in `src/main/resources/application.properties` for your environment:

| Property | Description |
| --- | --- |
| `spring.datasource.url` | PostgreSQL connection URL |
| `spring.datasource.username` / `spring.datasource.password` | Database credentials |
| `spring.data.redis.host` / `spring.data.redis.port` | Redis connection settings |
| `spring.mail.host` / `spring.mail.port` | SMTP server settings |
| `spring.mail.username` / `spring.mail.password` | SMTP credentials |
| `app.jwt.secret` | JWT signing secret; keep it secure |
| `app.jwt.expiration-ms` | JWT token lifetime in milliseconds |
| `app.otp.ttl-seconds` | OTP lifetime in seconds |

Set sensitive values as environment variables instead of storing them in `application.properties`:

```bash
export DB_PASSWORD='your-postgres-password'
export GMAIL_USERNAME='your-email@gmail.com'
export GMAIL_APP_PASSWORD='your-gmail-app-password'
export JWT_SECRET='a-long-random-secret'
```

For Gmail, use a Google App Password. The normal Gmail account password may not work.

4. Start the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

Flyway applies the SQL migrations in `src/main/resources/db/migration` during application startup.

## Build and Test

```bash
./mvnw clean verify
```

## Main API Areas

| Base path | Functionality |
| --- | --- |
| `/api/auth` | Registration requests, OTP verification, login, profile and password operations, and logout |
| `/api/users` | Current user profile, user listing, and user updates |
| `/api/v1/events` | Upcoming and past events, event creation, and deletion |
| `/api/competitions` | Competition management and competition registration |
| `/api/workshop` | Workshop management and workshop registration |

API documentation is generated with Springdoc OpenAPI. The Swagger UI and OpenAPI JSON paths are configured with the `springdoc.swagger-ui.path` and `springdoc.api-docs.path` properties.

## Project Structure

```text
src/main/java/com/ku/router/
├── config/       # Security, JWT, Redis, and application configuration
├── controller/   # REST API controllers
├── dto/          # Request and response data transfer objects
├── entity/       # JPA entities
├── repository/   # Data access layer
├── service/      # Business logic
└── util/         # Shared utilities

src/main/resources/
├── db/migration/ # Flyway SQL migrations
└── application.properties
```

## Configuration Security

Do not commit real database, SMTP, or Redis credentials, or JWT secrets, to source control. Use secure configuration and secret management for local development and deployment.