# TodoAPI

A RESTful Todo List API built with Spring Boot, PostgreSQL, and Docker. Built as a portfolio project demonstrating production-ready backend development practices including database migrations, containerization, API documentation, and automated testing.

## Tech Stack

| Layer | Technology |
|---|---|
| Runtime | Java 21 (Eclipse Temurin) |
| Framework | Spring Boot 3.5 |
| Database | PostgreSQL 17 |
| ORM | Spring Data JPA + Hibernate |
| Migrations | Flyway |
| Validation | Spring Validation (Jakarta) |
| Documentation | Springdoc OpenAPI (Swagger UI) |
| Containerization | Docker + Docker Compose |
| Testing | JUnit 5, Mockito, MockMvc, H2 |
| Build Tool | Maven |

## Project Structure

```
src/main/java/com/jeetgr/todoapi
├── controller          # REST controllers
├── service             # Business logic
├── repository          # Spring Data JPA repositories
├── model               # JPA entities
├── dto                 # Request / Response DTOs
├── mapper              # Entity ↔ DTO mapping
└── exception           # Global exception handling

src/main/resources
└── db/migration        # Flyway SQL migrations
```

## Getting Started

### Prerequisites

- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- That's it

### Run the full stack

```bash
git clone https://github.com/jeetgr/java-todoapi.git
cd java-todoapi
docker compose up --build
```

On first run Docker will pull the PostgreSQL image and build the application jar — this takes a few minutes. Subsequent runs are significantly faster due to Docker's layer cache.

| Service | URL |
|---|---|
| API | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Adminer (DB GUI) | http://localhost:8081 |

### Run locally (app only)

If you want to run the Spring Boot app from IntelliJ with only the database in Docker:

```bash
# Start only the database
docker compose up db -d

# Run the app from IntelliJ or:
./mvnw spring-boot:run
```

### Stop

```bash
# Stop containers, keep database volume
docker compose down

# Stop containers and wipe database
docker compose down -v
```

## API Endpoints

| Method | Endpoint | Description | Success | Error |
|---|---|---|---|---|
| `GET` | `/todos` | Get all todos (paginated) | `200 OK` | — |
| `GET` | `/todos/{id}` | Get a todo by ID | `200 OK` | `404 Not Found` |
| `POST` | `/todos` | Create a new todo | `201 Created` | `400 Bad Request` |
| `PUT` | `/todos/{id}` | Update a todo | `200 OK` | `404 Not Found` |
| `DELETE` | `/todos/{id}` | Delete a todo | `204 No Content` | `404 Not Found` |

### Pagination

The `GET /todos` endpoint supports pagination and sorting via query parameters:

```
GET /todos?page=0&size=10
GET /todos?page=1&size=5&sort=createdAt,desc
GET /todos?sort=title,asc
```

### Request / Response Examples

**Create a todo**
```http
POST /todos
Content-Type: application/json

{
  "title": "Buy groceries",
  "completed": false
}
```

```json
{
  "id": 1,
  "title": "Buy groceries",
  "completed": false,
  "createdAt": "2026-05-31T12:00:00",
  "updatedAt": "2026-05-31T12:00:00"
}
```

**Get all todos (paginated)**
```json
{
  "content": [
    {
      "id": 1,
      "title": "Buy groceries",
      "completed": false,
      "createdAt": "2026-05-31T12:00:00",
      "updatedAt": "2026-05-31T12:00:00"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "first": true,
  "last": true
}
```

## Database Migrations

Schema changes are managed by Flyway. Migration files live in `src/main/resources/db/migration` and follow the naming convention `V{version}__{description}.sql`.

| Version | Description |
|---|---|
| V1 | Create todos table |

Flyway runs automatically on application startup and applies any pending migrations before Hibernate validates the schema.

## Testing

```bash
./mvnw test
```

Tests use an in-memory H2 database (PostgreSQL-compatible mode) so no running database is required. Flyway is disabled for tests — schema is managed by `ddl-auto: create-drop`.

| Test Class | Type | Description |
|---|---|---|
| `TodoServiceTest` | Unit | Service layer with Mockito mocks |
| `TodoControllerIntegrationTest` | Integration | Full HTTP layer with MockMvc |

## API Documentation

Interactive Swagger UI is available at `http://localhost:8080/swagger-ui.html` when the app is running. The raw OpenAPI spec is available at `http://localhost:8080/v3/api-docs`.