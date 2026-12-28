# Reusable List Page Backend

Read-only API behind [list.mericlomlu.com](https://list.mericlomlu.com). It serves four lists of synthetic showcase data: Components, Issues, Deployments and Packages. The Next.js frontend is in [reusable-list-page-architecture](https://github.com/mericlomlu/reusable-list-page-architecture).

Java 25, Spring Boot, PostgreSQL, Flyway, plain SQL through `JdbcClient`.

## Structure

A modular monolith. Each list lives in its own package under `com.mericlomlu.listpage` and never uses another list. Inside a package, calls go one way: controller, service, repository. `ArchitectureTest` enforces both rules.

## API

`GET /api/v1/{components|issues|deployments|packages}` returns `{ "records": [], "total": 0, "page": 1 }`.

Every list accepts `search`, `sort`, `page` and `pageSize`, plus its own filters. A page past the end returns the last page. Invalid values return `400` and an unavailable database returns `503`, both with a problem detail body.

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

## Deployment

PostgreSQL runs on Neon and the API on Railway, both on free plans. Both sleep when idle, so the first request after a quiet period is slower.

### Database

1. Create a Neon project with PostgreSQL 18 in AWS US East 1, near the Railway region and the frontend's Vercel functions.
2. Copy `.env.example` to `.env.neon` (git-ignored). Use this form for both URLs: `jdbc:postgresql://<host>/<database>?sslmode=verify-full&sslfactory=org.postgresql.ssl.DefaultJavaSSLFactory`. Put the URLs in double quotes, because the shell would cut them at the `&`.
   - Use the direct host, without `-pooler`. The pooled host rejects the `statement_timeout` option that the API sends when it connects.
   - `sslfactory` makes the driver check the certificate against Java's trusted certificates. Without it, `verify-full` looks for a local `root.crt` file.
3. As the owner, create the API's read-only account. Neon rejects weak passwords:

```sql
create role list_page_reader login password '<strong password>';
alter role list_page_reader set default_transaction_read_only = on;
```

4. Apply the migrations:

```bash
set -a; . ./.env.neon; set +a
./mvnw flyway:migrate
```

This needs outbound access to port 5432, which some networks block.

### API

1. Create an empty Railway service in US East. Enable Serverless and set the health check path to `/actuator/health`.
2. Set only `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD`. Never add the `FLYWAY_*` values.
3. Deploy. `railway up` uploads the local files, not a commit from GitHub, so check out an up-to-date `main` without local changes first. Railway builds the `Dockerfile` and provides `PORT`:

```bash
git switch main
git pull --ff-only
railway up
```

Run new migrations before deploying code that needs them. Hikari keeps no idle connections, because an open connection would keep both services awake and use up the free quota.

Do not point an uptime monitor at the API. Every request wakes Railway, and `/actuator/health` also wakes Neon.

### Measured behavior

Measured on 2026-12-28 from outside Railway, over three rounds that each waited for the API to sleep. Railway ran on its trial, with a 1 GB memory limit.

| Measurement | Result |
| --- | --- |
| Railway goes to sleep | About 6 minutes after the last request |
| First response after sleep | 7.1 to 9.4 seconds, no 502 |
| Response while awake | 0.27 to 0.34 seconds |
| Memory | 303 to 324 MB, 357 MB after light load |

The frontend gives up after 45 seconds. Railway documents that the first request to a sleeping service may return a 502, so the frontend retries a 502 once.

The Free plan's 0.5 GB memory limit has not been tested on Railway. In local Docker with a 512 MB limit, memory stayed near 330 MB with 250 concurrent clients.

## Database accounts

| Account | Used by | Access |
| --- | --- | --- |
| Owner | Flyway, run by hand | Schema and seed data |
| `list_page_reader` | The API | `select` on the list tables only |

The API never receives the owner credentials. `list_page_reader` must exist before the first migration; create it with SQL as described under [Database](#database), because roles made in the Neon console get broader rights.

## License

[MIT](LICENSE)
