# Reusable List Page Backend

Read-only API behind [list.mericlomlu.com](https://list.mericlomlu.com). It serves four lists of synthetic showcase data: Components, Issues, Deployments and Packages.

Java 25, Spring Boot, PostgreSQL, Flyway, plain SQL through `JdbcClient`.

## Structure

A modular monolith. Each list lives in its own package under `com.mericlomlu.listpage` and never uses another list. Inside a package, calls go one way: controller, service, repository. `ArchitectureTest` enforces both rules.

## API

`GET /api/v1/{components|issues|deployments|packages}` returns `{ "records": [], "total": 0, "page": 1 }`.

Every list accepts `search`, `sort`, `page` and `pageSize`, plus its own filters. A page past the end returns the last page. Invalid values return `400` with a problem detail body.

- Swagger UI: `/swagger`
- Contract: [`openapi.json`](openapi.json), checked against the running API by `OpenApiContractTest`

Deployments store an age in minutes instead of a date, so their times and date-range filters stay relative to now.

## Run locally

Requires JDK 25 and Docker.

1. Copy `.env.example` to `.env` and choose two local passwords.
2. Start PostgreSQL, apply the migrations and run the API:

```bash
docker compose up -d --wait
set -a; . ./.env; set +a
./mvnw flyway:migrate
./mvnw spring-boot:run
```

## Checks

```bash
./mvnw verify
```

The tests run against a real PostgreSQL container. `RecordedBehaviorTest` replays more than 6,000 queries recorded from the original in-memory implementation and expects identical results.

After an intended API change, refresh the contract:

```bash
./mvnw test -Dtest=OpenApiContractTest -DargLine=-Dopenapi.update=true
```

## Database accounts

| Account | Used by | Access |
| --- | --- | --- |
| Owner | Flyway, run by hand | Schema and seed data |
| `list_page_reader` | The API | `select` on the list tables only |

The API never receives the owner credentials. `list_page_reader` must exist before the first migration; create it with SQL as in `database/init/create-reader-role.sh`, because roles made in the Neon console get broader rights.
