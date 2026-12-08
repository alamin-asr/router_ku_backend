# KU Router Backend

KU Router platform-এর backend REST API। এটি Spring Boot-এ তৈরি এবং user authentication, OTP verification, events, competitions, workshops ও registration-সহ platform-এর বিভিন্ন কার্যক্রম পরিচালনা করে।

## প্রযুক্তি

- Java 17
- Spring Boot 3.3.4
- Spring Web, Spring Security, Spring Data JPA
- PostgreSQL ও Flyway database migrations
- Redis (OTP data সংরক্ষণ)
- JWT authentication
- Spring Mail (OTP email পাঠাতে)
- Springdoc OpenAPI / Swagger UI

## প্রয়োজনীয় সফটওয়্যার

- JDK 17+
- PostgreSQL
- Redis

Maven Wrapper repository-তে আছে; আলাদাভাবে Maven ইনস্টল করা বাধ্যতামূলক নয়।

## চালু করার নিয়ম

1. Repository clone করে project directory-তে যান।
2. PostgreSQL database এবং Redis চালু করুন।
3. `src/main/resources/application.properties`-এ নিচের configuration-গুলো আপনার environment অনুযায়ী সেট করুন:

| Property | বর্ণনা |
| --- | --- |
| `spring.datasource.url` | PostgreSQL connection URL |
| `spring.datasource.username` / `spring.datasource.password` | Database credentials |
| `spring.data.redis.host` / `spring.data.redis.port` | Redis connection |
| `spring.mail.host` / `spring.mail.port` | SMTP server configuration |
| `spring.mail.username` / `spring.mail.password` | SMTP credentials |
| `app.jwt.secret` | JWT signing secret; নিরাপদ ও গোপন রাখুন |
| `app.jwt.expiration-ms` | JWT token-এর মেয়াদ (milliseconds) |
| `app.otp.ttl-seconds` | OTP-এর মেয়াদ (seconds) |

4. Application চালু করুন:

```bash
./mvnw spring-boot:run
```

Windows-এ চালাতে:

```bat
mvnw.cmd spring-boot:run
```

Flyway application startup-এর সময় `src/main/resources/db/migration`-এ থাকা migration-গুলো প্রয়োগ করে।

## Build ও test

```bash
./mvnw clean verify
```

## API-এর প্রধান অংশ

| Base path | কার্যক্রম |
| --- | --- |
| `/api/auth` | Registration request, OTP verification, login, profile ও password operations, logout |
| `/api/users` | Current user profile, user list ও user update |
| `/api/v1/events` | Upcoming/past events, event creation ও deletion |
| `/api/competitions` | Competition management ও competition registration |
| `/api/workshop` | Workshop management ও workshop registration |

API documentation-ийг Springdoc OpenAPI দিয়ে তৈরি করা হয়। Swagger UI এবং OpenAPI JSON-এর path `springdoc.swagger-ui.path` ও `springdoc.api-docs.path` properties দিয়ে নির্ধারিত হয়।

## Project structure

```text
src/main/java/com/ku/router/
├── config/       # Security, JWT, Redis ও application configuration
├── controller/   # REST API controllers
├── dto/          # Request/response data transfer objects
├── entity/       # JPA entities
├── repository/   # Data access layer
├── service/      # Business logic
└── util/         # Shared utilities

src/main/resources/
├── db/migration/ # Flyway SQL migrations
└── application.properties
```

## Configuration security

Real database, SMTP, Redis credentials বা JWT secret-গুলো source control-এ commit করবেন না। Local development এবং deployment-এ নিরাপদ configuration/secrets ব্যবহার করুন।