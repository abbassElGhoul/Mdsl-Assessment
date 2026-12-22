# mdsl-assessment

A small Spring Boot REST API built as a technical assessment: user sign-up and log-in with JWT,
and CRUD for institutions (code, name, active status).

Stack: Java 11, Spring Boot 2.7 (Web, Data JPA, Security), jjwt, H2 in-memory database, Maven.

## Run

The JWT signing key comes from the `JWT_SECRET` environment variable (see `.env.example`).

```
export JWT_SECRET=<a long random value>
./mvnw spring-boot:run
```

The H2 database lives in memory; `schema.sql` and `data.sql` create the tables and load sample
institutions on start. The H2 console is at `/h2-console`.

## Endpoints

| Method | Path | Auth |
|---|---|---|
| POST | `/auth/sign-up` | none |
| POST | `/auth/log-in` | none, returns a JWT |
| GET | `/api/v1/institution/get-all` | Bearer token |
| GET | `/api/v1/institution/get-by-id?id=` | Bearer token |
| GET | `/api/v1/institution/get-active` | Bearer token |
| POST | `/api/v1/institution/create-update` | Bearer token |
| DELETE | `/api/v1/institution/delete-by-id?id=` | Bearer token |

## Test

```
./mvnw test
```
