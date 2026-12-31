# Day 13 — Backend Evaluation and Mini-Project

This day ties together the runnable projects from Days 04–12. The lab includes a MySQL schema, Postman requests, a system diagram, a test checklist, and structured GenAI exercises.

## Mini-project services

| Capability | Lab implementation |
|---|---|
| Student, Course, Marks APIs | [Day 08 — independent services](../Day-08-Independent-Microservices/README.md) |
| Eureka and OpenFeign | [Day 09 — discovery](../Day-09-Eureka-OpenFeign/README.md) |
| Gateway routes | [Day 10 — API Gateway](../Day-10-API-Gateway/README.md) |
| Circuit breaker and fallback | [Day 11 — Resilience4j](../Day-11-Circuit-Breaker/README.md) |
| Registration event | [Day 12 — Kafka](../Day-12-Kafka-Events/README.md) |
| SQL, API requests, architecture | `database/`, `postman/`, and `docs/` in this folder |

The Day 08 services use independent local H2 files for a zero-setup exercise. `database/mysql-schema.sql` is the MySQL starting schema for the evaluation deployment; services should be configured with separate schemas/credentials before using it.

## Test checklist

1. Register a student and retrieve the student from its service.
2. Create and retrieve a course, then create and retrieve marks.
3. Confirm all services appear in Eureka.
4. Repeat API calls through the gateway and compare with direct service access.
5. Stop Course Service; observe the circuit breaker fallback and state transitions.
6. Publish a registration event and verify the Kafka consumer log.
7. Run the JUnit, Mockito, and MockMvc suites in each day project.
8. Capture request/response evidence and explain each service's responsibility.

## GenAI practice

Use synthetic requests and sanitized source snippets only.

- Ask for REST test cases: “Generate positive and negative MockMvc tests for this student controller. Include status, response body, and boundary cases.”
- Explain an exception: “Explain this Spring exception using only the supplied stack trace. List the first three local checks; do not assume infrastructure details.”
- Review SQL: “Review these MySQL statements for correctness, constraints, and indexes. Show a corrected query for each issue.”
- Review a service: “Review this service for transaction boundaries, error handling, and testability. Identify evidence for each suggestion.”

Always run generated code and SQL through the project tests and local database; treat generated suggestions as unverified until checked.

## Submission

Submit source, SQL, the Postman collection, architecture diagram, test evidence, and a short demonstration of direct and gateway API access.
