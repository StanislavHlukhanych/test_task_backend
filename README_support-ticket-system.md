# Test Task: Support Ticket System

## Goal

Create a simple full-stack application for managing support tickets.

Recommended time: **about 1 hour**.

The task is intentionally small. Do not try to build a perfect production system. The goal is to show basic full-stack understanding: simple UI, API, database, Docker, and ability to explain the code.

AI tools are allowed for development: ChatGPT, Claude, Cursor, Copilot, etc.  
Do **not** connect any AI API inside the project.


---

## Tech Stack

Preferred backend stack:

- **Node.js** or **Java**

But this is not strict. You may use another backend technology if you are more comfortable with it.

Frontend:

- React / Vue / Angular / plain HTML + JS

Database:

- PostgreSQL is preferred
- SQLite is acceptable if PostgreSQL setup takes too much time

Docker:

- Docker Compose is required
- At minimum, backend and database should run in Docker
- Frontend can run in Docker or separately, but Docker setup is preferred

---

## What to Build

The user should be able to manage support tickets.

Required features:

- View ticket list
- Create ticket
- Edit ticket status
- Edit ticket priority
- Delete ticket
- Add a simple comment to a ticket

To keep the task small, the comments can be shown on the same page as the ticket list or in a simple details view.

---

## Ticket Fields

Each ticket should have:

```txt
id
title
description
status
priority
createdAt
```

Status values:

```txt
open
in_progress
resolved
```

Priority values:

```txt
low
medium
high
```

---

## Comment Fields

Each comment should have:

```txt
id
ticketId
message
createdAt
```

Relationship:

```txt
one ticket -> many comments
```

If comments take too much time, implement only one simple comment field per ticket. But the preferred solution is a separate comments table.

---

## Frontend Tasks

Create a simple UI with:

- Ticket list
- Form to create ticket
- Status selector
- Priority selector
- Delete button
- Comment input
- List of comments
- Basic loading or error message

The design can be very simple.

---

## Backend Tasks

Create REST API endpoints:

```txt
GET    /tickets
POST   /tickets
PATCH  /tickets/:id
DELETE /tickets/:id
POST   /tickets/:ticketId/comments
```

Optional:

```txt
GET /tickets/:id
GET /tickets/:ticketId/comments
```

Basic validation:

- `title` is required
- `description` is required
- `status` must be valid
- `priority` must be valid
- comment message cannot be empty

---

## Database

Create tables:

```txt
tickets
comments
```

Recommended `tickets` fields:

```txt
id
title
description
status
priority
created_at
```

Recommended `comments` fields:

```txt
id
ticket_id
message
created_at
```

You may use:

- Prisma
- TypeORM
- Sequelize
- Spring Data JPA
- Hibernate
- Raw SQL
- Any other simple database approach

The database must store tickets permanently, not only in memory.

Example database URL:

```env
DATABASE_URL=postgresql://postgres:postgres@postgres:5432/tickets_db
```

---

## Docker

The project should run with:

```bash
docker compose up --build
```

Required services:

```txt
backend
database
```

Preferred services:

```txt
frontend
backend
database
```

Recommended ports:

```txt
frontend: http://localhost:3000
backend:  http://localhost:4000
database: localhost:5432
```

Example Docker Compose idea:

```yaml
services:
  backend:
    build: ./backend
    ports:
      - "4000:4000"
    environment:
      DATABASE_URL: postgresql://postgres:postgres@postgres:5432/tickets_db
    depends_on:
      - postgres

  postgres:
    image: postgres:16
    environment:
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
      POSTGRES_DB: tickets_db
    ports:
      - "5432:5432"
```

Frontend Docker is a bonus, but recommended.

---

## Suggested Structure

```txt
support-ticket-system/
  frontend/
  backend/
  docker-compose.yml
  README.md
```

---

## README Requirements

Your final README must include:

- How to run the project
- Technologies used
- API endpoints
- Database description
- Docker description
- What is completed
- What is not completed
- How AI was used

Add this section:

```md
## AI Usage Report

- AI tool used:
- What I used AI for:
- 2–3 example prompts:
- What I changed manually:
- What was difficult:
```

---

## Recording Requirement

Record the development process.

The video does not need to be one continuous recording. You can pause it.

The recording should show:

1. Project setup
2. AI usage
3. Backend implementation
4. Database setup
5. Frontend implementation
6. Docker setup
7. Running the project
8. Creating a ticket
9. Changing status and priority
10. Adding a comment
11. Deleting a ticket
12. Short explanation of the project structure

---

## Submission

Submit:

- Git repository link or project archive
- Video recording link or file
- Short note if something does not work
