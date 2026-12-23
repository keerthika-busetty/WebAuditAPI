# WebAuditAPI — Spring Boot REST Service

RESTful API (Java 21, Spring Boot 3.4.1) to manage, filter, and sort website
audit data. Clean layered architecture +  MockMvc unit tests.

## Tech Stack
Java 21 · Spring Boot 3.4.1 · Spring Data JPA · H2 · JUnit 5 + Mockito (MockMvc) · Maven

## Endpoints
| Method | Path | Behavior |
|---|---|---|
| POST | /api/scan/create | Create record (200) |
| GET  | /api/scan/{id} | Fetch by id (200 / 404) |
| PUT  | /api/scan/post | Update record (200 / 404) |
| DELETE | /api/scan/{id} | Logical delete (200 / 404) |
| GET | /api/scan/search/{domainName}?orderBy={col} | Filter + sort (200 / 400 on bad column) |

## Tests
5 MockMvc unit tests: happy paths, 404s, 400 validation, sort-order check.

## Run
`mvn spring-boot:run` → http://localhost:8080
