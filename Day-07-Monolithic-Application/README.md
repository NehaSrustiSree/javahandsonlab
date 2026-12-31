# Day 07 — Monolithic Student Management

One Spring Boot application hosts four modules: Student, Course, Marks, and Department. Marks are associated with student and course IDs and the monolith validates those module dependencies. The sample uses in-memory storage to keep the architecture exercise focused.

## Run and test

```shell
mvn spring-boot:run
mvn test
```

## API examples

- `POST /departments` — `{"name":"Computer Science"}`
- `POST /courses` — `{"name":"Spring"}`
- `POST /students` — `{"studentName":"Asha Rao","email":"asha@example.com","departmentId":1}`
- `POST /marks` — `{"studentId":1,"courseId":1,"score":92}`
- `GET /marks?studentId=1`

## Architecture

```mermaid
flowchart TD
  Client --> SpringBootMonolith
  subgraph SpringBootMonolith
    StudentModule --> DepartmentModule
    MarksModule --> StudentModule
    MarksModule --> CourseModule
    StudentModule --> SharedProcess
    CourseModule --> SharedProcess
    DepartmentModule --> SharedProcess
    MarksModule --> SharedProcess
  end
```

The modules share one deployable, runtime, and data store. A microservice architecture deploys modules independently, communicates over network APIs or events, and allows per-service scaling and data ownership, at the cost of distributed failure modes and operational complexity.
