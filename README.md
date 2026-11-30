# Nx Full-Stack Monorepo: Angular, Kotlin Spring Boot & PostgreSQL

A reference monorepo demonstrating how to integrate a **Kotlin / Spring Boot (Maven)** backend into an existing **Nx Angular** workspace with unified task orchestration, Dockerized PostgreSQL, and automated OpenAPI-to-TypeScript contract sharing.

> 📖 **Companion Article:** _Setting Up a Full-Stack Monorepo: Angular, Kotlin Spring Boot, and PostgreSQL with Nx and Docker_

---

## Architecture & Tech Stack

- **Workspace & Orchestration:** [Nx](https://nx.dev/) (`@nx/maven` + custom `project.json` task pipelines)
- **Frontend:** Angular (`apps/todo-list`) & shared TypeScript models (`libs/core`)
- **Backend:** Kotlin, Spring Boot, Maven (`apps/todo-list-be`)
- **Database & Migrations:** PostgreSQL (via Docker Compose) & Flyway
- **API Contract & Codegen:** SpringDoc OpenAPI (`/v3/api-docs`) + [`@hey-api/openapi-ts`](https://heyapi.dev/)

### Workspace Structure

```text
├── apps/
│   ├── todo-list/          # Angular frontend application
│   ├── todo-list-e2e/      # End-to-end tests
│   └── todo-list-be/       # Kotlin + Spring Boot backend (Maven)
│       └── src/main/docker # Docker Compose configuration for PostgreSQL
├── libs/
│   ├── core/               # Shared core logic & generated OpenAPI TypeScript DTOs
│   ├── shared/             # Shared frontend utilities
│   └── ui/                 # Reusable UI components
├── nx.json                 # Nx workspace & @nx/maven plugin configuration
└── pom.xml                 # Root parent POM for Maven multi-module resolution
```

## Key Features

- **Single-Command Full-Stack Startup:** Serving the frontend automatically spins up the PostgreSQL Docker container, boots the Spring Boot server (continuous: true), and launches the Angular dev server in parallel.
- **Automated Type Sharing (No Manual DTO Sync):** A dedicated OpenApiExportTest extracts openapi.json via MockMvc without requiring a running database, and _@hey-api/openapi-ts_ generates strongly typed TypeScript interfaces into [libs/core/models](./libs/core/models/).
- **Clean OpenAPI Schemas:** Central trailing-slash handling via WebConfig prevents duplicate schema definitions in the generated specification.

## Prerequisites

- Node.js & pnpm
- Java 24+ & Maven
- Docker & Docker Compose

## Getting Started

1. Install workspace dependencies:

```bash
pnpm install
```

2. Start the entire stack (Database + Backend + Frontend):

```bash
pnpm start todo-list
```

This single command executes the dependency chain automatically:

- _todo-list-be:docker:up_ — Starts the PostgreSQL container via Docker Compose.
- _todo-list-be:run_ — Boots the Spring Boot application (mvn spring-boot:run) and applies Flyway migrations.
- _todo-list:serve_ — Starts the Angular development server in parallel.

3. Explore the API:

Once the backend is running, Swagger UI is available at: http://localhost:8080/swagger-ui/index.html

| Command                                 | Description                                                                  |
| --------------------------------------- | ---------------------------------------------------------------------------- |
| pnpm start todo-list                    | Launch Postgres, Spring Boot, and Angular together                           |
| pnpm nx run todo-list-be:run            | Start Docker Postgres and run the Spring Boot backend                        |
| pnpm nx run todo-list-be:export-openapi | Run OpenApiExportTest to regenerate openapi.json (no Docker required)        |
| pnpm nx run todo-list-be:docker:up      | Start the PostgreSQL Docker container                                        |
| pnpm nx run todo-list-be:docker:down    | Stop and remove the PostgreSQL Docker container                              |
| pnpm nx show projects                   | List all registered frontend, library, and backend projects in the workspace |

    |
