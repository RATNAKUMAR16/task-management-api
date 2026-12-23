# Task Management REST API (Spring Boot 3)

A Spring Boot 3.3 REST API featuring **Spring Data JPA / Hibernate**, **H2 (MySQL mode)**, **Jakarta Bean Validation**, **SLF4J logging**, **Spring Security**, **JWT utility service**, and **MockMvc integration tests**.

## Security Note
No hardcoded production secrets are committed. Set `JWT_SECRET` via environment variable before deploying (a dev-only placeholder default is used solely for local tests).

## Endpoints
- `GET /api/tasks?status=TODO|IN_PROGRESS|DONE`
- `POST /api/tasks`
- `PATCH /api/tasks/{id}/status?status=DONE`
- `DELETE /api/tasks/{id}`

## Run Tests
```bash
mvn -B test
```
