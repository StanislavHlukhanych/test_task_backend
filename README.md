# Support Ticket System

A simple REST API for managing support tickets with comments, built with Java + Spring Boot and PostgreSQL.

---

## How to Run the Project

### With Docker (recommended)

```bash
docker compose up --build
```

The API will be available at `http://localhost:4000`.

### Locally (without Docker)

Prerequisites: Java 17, PostgreSQL running on port 5432 with database `tickets_db`.

1. Set environment variables or edit `application.yaml`:
   ```
   SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/tickets_db
   SPRING_DATASOURCE_USERNAME=postgres
   SPRING_DATASOURCE_PASSWORD=1111
   ```

2. Run:
   ```bash
   ./mvnw spring-boot:run
   ```

Liquibase will automatically create the database tables on startup.

---

## Technologies Used

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.0.6 |
| Web | Spring Web MVC |
| ORM | Spring Data JPA / Hibernate |
| Database migrations | Liquibase |
| Database | PostgreSQL 16 |
| Validation | Jakarta Bean Validation |
| Boilerplate reduction | Lombok |
| Containerization | Docker, Docker Compose |

---

## API Endpoints

Base URL: `http://localhost:4000`

### Tickets

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `GET` | `/api/tickets` | Get all tickets (includes comments) | — |
| `GET` | `/api/tickets/:id` | Get single ticket by ID | — |
| `POST` | `/api/tickets` | Create a new ticket | `{ title, description, status, priority }` |
| `PATCH` | `/api/tickets/:id` | Update ticket status and/or priority | `{ status?, priority? }` |
| `DELETE` | `/api/tickets/:id` | Delete a ticket | — |

### Comments

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| `POST` | `/api/tickets/:ticketId/comments` | Add a comment to a ticket | `{ message }` |
| `GET` | `/api/tickets/:ticketId/comments` | Get all comments for a ticket | — |

### Field values

**status**: `open` | `in_progress` | `resolved`

**priority**: `low` | `medium` | `high`

### Example requests

```bash
# Create a ticket
curl -X POST http://localhost:4000/api/tickets \
  -H "Content-Type: application/json" \
  -d '{"title":"Login bug","description":"Cannot login with Google","status":"open","priority":"high"}'

# Update status
curl -X PATCH http://localhost:4000/api/tickets/1 \
  -H "Content-Type: application/json" \
  -d '{"status":"in_progress"}'

# Add a comment
curl -X POST http://localhost:4000/api/tickets/1/comments \
  -H "Content-Type: application/json" \
  -d '{"message":"Assigned to backend team"}'

# Delete a ticket
curl -X DELETE http://localhost:4000/api/tickets/1
```

---

## Database Description

PostgreSQL database named `tickets_db` with two tables managed by Liquibase migrations.

### Table: `tickets`

| Column | Type | Constraints |
|--------|------|-------------|
| `id` | BIGINT | Primary key, auto-increment |
| `title` | VARCHAR(255) | NOT NULL |
| `description` | TEXT | NOT NULL |
| `status` | VARCHAR(20) | NOT NULL, default `OPEN` |
| `priority` | VARCHAR(20) | NOT NULL, default `MEDIUM` |
| `created_at` | TIMESTAMP | NOT NULL, default NOW() |

### Table: `comments`

| Column | Type | Constraints |
|--------|------|-------------|
| `id` | BIGINT | Primary key, auto-increment |
| `ticket_id` | BIGINT | NOT NULL, FK → tickets(id) ON DELETE CASCADE |
| `message` | TEXT | NOT NULL |
| `created_at` | TIMESTAMP | NOT NULL, default NOW() |

Relationship: one ticket → many comments. Deleting a ticket cascades to all its comments.

### Migrations

Located in `src/main/resources/db/changelog/migrations/`:
- `001-create-tickets.yaml` — creates the `tickets` table
- `002-create-comments.yaml` — creates the `comments` table with a foreign key

---

## Docker Description

The project runs via Docker Compose with two services:

```
backend   — Spring Boot app  → http://localhost:4000
postgres  — PostgreSQL 16    → localhost:5432
```

### Services

**postgres**
- Image: `postgres:16-alpine`
- Database: `tickets_db`, user: `postgres`, password: `1111`
- Data persisted in a named volume `postgres_data`
- Healthcheck: `pg_isready` before backend starts

**backend**
- Built from `Dockerfile` using multi-stage build (Maven builder + JRE runtime)
- Depends on `postgres` with `condition: service_healthy`
- Restarts automatically on failure (`restart: on-failure`)
- Liquibase runs migrations on startup automatically

### Run

```bash
# Start everything
docker compose up --build

# Stop and remove containers
docker compose down

# Stop and remove containers + database volume
docker compose down -v
```

---

## What Is Completed

- [x] `GET /api/tickets` — list all tickets with their comments
- [x] `GET /api/tickets/:id` — get single ticket
- [x] `POST /api/tickets` — create ticket with validation
- [x] `PATCH /api/tickets/:id` — update status and/or priority
- [x] `DELETE /api/tickets/:id` — delete ticket (cascades to comments)
- [x] `POST /api/tickets/:ticketId/comments` — add comment with validation
- [x] `GET /api/tickets/:ticketId/comments` — get comments for a ticket
- [x] Request validation (title, description required; empty comment blocked; invalid enum values rejected with descriptive error)
- [x] Global exception handler with structured JSON error responses
- [x] PostgreSQL with Liquibase migrations (schema created automatically)
- [x] Docker Compose with health check and restart policy
- [x] Multi-stage Dockerfile (Maven build → JRE runtime image)
- [x] CORS enabled for all origins

## What Is Not Completed

- [ ] Frontend (no UI — backend only)
- [ ] Authentication / authorization
- [ ] Pagination for ticket list
- [ ] Ticket filtering by status or priority

---

## AI Usage Report

- **AI tool used:** Claude (Claude Code CLI)

- **What I used AI for:** Generating the initial project structure — entities, repositories, service layer, controller, DTOs, Liquibase migration YAML files, Dockerfile, and docker-compose.yml. Also used to configure `application.yaml` with PostgreSQL datasource and Liquibase settings.

- **2–3 example prompts:**
  1. *"Create a Spring Boot backend for a support ticket system with PostgreSQL. Include entities Ticket and Comment, REST endpoints GET/POST/PATCH/DELETE /tickets and POST /tickets/:id/comments, Liquibase migrations, and a docker-compose.yml."*
  2. *"Write a GlobalExceptionHandler that handles NotFoundException and MethodArgumentNotValidException and returns structured JSON errors."*
  3. *"Write a Dockerfile using multi-stage build: Maven builder stage and eclipse-temurin JRE runtime stage, expose port 4000."*

- **What I changed manually:**
  - Renamed package from `org.test.test_task` to `org.test.test`
  - Replaced separate `Status`/`Priority` enums with `TicketStatus`/`TicketPriority` with `@JsonCreator`/`@JsonValue` for lowercase JSON serialization
  - Merged `CommentService` into `TicketService` (single service class)
  - Moved DTOs from `dto/request` and `dto/response` subpackages to a flat `dto` package
  - Changed migration file paths from `changes/` to `migrations/`
  - Adjusted `docker-compose.yml` — switched to `postgres:16-alpine`, added `restart: on-failure`
  - Changed database password to `1111`, updated `application.yaml` accordingly
  - Added `@Query` with JOIN FETCH in `TicketRepository` to avoid N+1 on `getAllTickets`

- **What was difficult:** Configuring Liquibase path correctly so Spring Boot picks up the master changelog from the classpath. Also making sure the Docker healthcheck fires before the backend attempts to run Liquibase migrations (solved with `condition: service_healthy` in `depends_on`).
