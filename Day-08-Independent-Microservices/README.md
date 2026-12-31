# Day 08 — Independent Spring Boot Services

This Maven reactor contains three separately runnable Spring Boot applications with their own REST API and persistent H2 file database:

| Service | Port | API prefix | Local database file |
|---|---:|---|---|
| Student Service | 8081 | `/students` | `student-service/data/student-service` |
| Course Service | 8082 | `/courses` | `course-service/data/course-service` |
| Marks Service | 8083 | `/marks` | `marks-service/data/marks-service` |

Each service supports GET/list, GET/by ID, POST, PUT, and DELETE. Separate H2 files provide independent local storage without requiring an external database.

## Run and test

From this directory, open three terminals and run:

```shell
mvn -pl student-service spring-boot:run
mvn -pl course-service spring-boot:run
mvn -pl marks-service spring-boot:run
```

Test all modules:

```shell
mvn test
```

The module tests use isolated in-memory H2 databases. The services can be tested independently with Postman or curl on their configured ports.
