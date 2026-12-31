# Java Backend Capstone — Student Management Microservices

This capstone assembles a runnable secured Student API with the independent service, discovery, gateway, resilience, and event labs. `backend/` provides JWT-protected Student and Department REST endpoints backed by Spring Data JPA and MySQL. Course and Marks service examples and distributed infrastructure are exercised in the linked Day 08–12 projects.

## Components

- Student Registration Service — Day 08 / Day 09, port 8081
- Course Management Service — Day 08 / Day 09, port 8082
- Marks Management Service — Day 08 / Day 09, port 8083
- Eureka Discovery Server — Day 09, port 8761
- API Gateway — Day 10, port 8080
- Resilience4j student-to-course client — Day 11
- Kafka `student-events` producer/consumer — Day 12
- Secured Student API with roles, validation, JPA, MySQL, and OpenAPI — `backend/`, port 8085
- MySQL schema, Postman collection, and architecture — this folder

The capstone API accepts signed HS256 JWTs with a `roles` claim. `ADMIN` and `FACULTY` can register/update students; only `ADMIN` can delete; authenticated `STUDENT`, `FACULTY`, and `ADMIN` roles can read. The included token script is for local learning only; use a trusted identity provider in production.

## Start local infrastructure

Docker Compose starts MySQL and Kafka for a local demonstration:

```shell
Copy-Item .env.example .env
# Set MYSQL_ROOT_PASSWORD in .env to a strong local-only value.
docker compose up -d
```

The SQL script creates three independent service databases. Configure each service's datasource from environment variables before using MySQL; do not commit credentials. Day 08 defaults to durable, independent H2 files so its CRUD lessons run without Docker.

Run the API with a local JWT key (at least 32 bytes):

```powershell
$env:DB_PASSWORD = "your-local-mysql-password"
$env:JWT_SECRET = "a-local-key-with-at-least-32-characters"
cd backend
mvn spring-boot:run
```

Generate a short-lived local demo token from the repository root:

```powershell
python backend/scripts/mint-demo-token.py neha ADMIN
```

Send it as `Authorization: Bearer <token>`. Swagger UI is available at `http://localhost:8085/swagger-ui/index.html`.

Then start the Eureka server, the three registered Day 09 services, and the Day 10 gateway in separate terminals. Start the Day 11 Student client and Day 12 event application when demonstrating fallback and Kafka. Each day README lists its run command and API.

## Verify the capstone

1. Import `postman/student-management.postman_collection.json` and set `baseUrl` to the service under test.
2. Run the Maven tests in Days 08–12; the H2/Mockito tests do not require Docker.
3. Open `http://localhost:8761` and confirm service registrations.
4. Call direct service URLs and gateway routes (`http://localhost:8080/api/...`).
5. Stop Course Service, make repeated Day 11 requests, and inspect `/actuator/circuitbreakers`.
6. POST a registration event to Day 12 and verify consumer output.
7. Use `database/mysql-schema.sql` for the evaluation database setup and capture the resulting records.

## Security and final submission

The capstone API protects data endpoints as a JWT resource server and applies role-based access rules. The demo token script trusts the local shared key and is not an authentication service; never give end users the key or use the script in production. Never commit signing keys.

Submit source code, SQL, Postman collection, architecture, test results, screenshots, and a live walkthrough. Explain the service boundaries, data ownership, event flow, gateway, and behavior during a Course Service outage.
