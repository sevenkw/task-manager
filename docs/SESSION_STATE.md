# Session State

## Date
- 2026-04-30

## Current Status
- `tasks` CRUD: done (`GET/GET by id/POST/PUT/DELETE by id/DELETE all`).
- `epics` CRUD: done (`GET/GET by id/POST/PUT/DELETE by id/DELETE all`).
- `subtasks` CRUD: done (`GET/GET by id/POST/PUT/DELETE by id/DELETE all`).
- `system` endpoints: done
  - `GET /system/history`
  - `GET /system/prioritized` (`TASK + SUBTASK`, ordered by `start_time NULLS LAST, id`).

## Architecture
- Pattern: `Controller -> Service -> Repository -> RowMapper`.
- DB: PostgreSQL (`task_status`, `task_type` enums; tables `tasks`, `epics`, `subtasks`, `task_history`).
- History is written on successful `GET by id` for `TASK`, `EPIC`, `SUBTASK`.

## Infra Context
- Local DB runs via `docker compose` (`compose.yaml`, service `db`, image `postgres:16.1`).
- DB init script is in `db/init/001_init.sql` (creates enums, tables, triggers, indexes).
- Main connection config is in `src/main/resources/application.properties` (`jdbc:postgresql://localhost:5432/taskmanager`).
- Useful commands:
  - `docker compose up -d`
  - `docker compose ps`
  - `docker exec -e PGPASSWORD=12345 -it taskmanager-postgres psql -U dbuser -d taskmanager`

## Known Blocker
- `mvn -DskipTests compile` fails because Lombok-generated getters/setters are not seen during compilation (annotation processing issue).
- Because of this, runtime API verification is limited.

## Next Steps
1. Fix Lombok/annotation processing and get green compile.
2. Add/complete validation constraints on models (`@NotBlank`, etc.) and wire `ValidationException` handler.
3. Add tests (repository + controller smoke/integration).

## Resume Prompt
- "Read `docs/SESSION_STATE.md`, fix the Lombok compile blocker, then add tests for `subtasks` and `system` endpoints."
