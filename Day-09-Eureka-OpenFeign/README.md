# Day 09 — Eureka Discovery and OpenFeign

This Maven reactor provides a Eureka registry, three registered services, and a Student Service OpenFeign client that resolves `course-service` through Spring Cloud LoadBalancer.

## Run

From this directory, open five terminals:

```shell
mvn -pl eureka-server spring-boot:run
mvn -pl course-service spring-boot:run
mvn -pl student-service spring-boot:run
mvn -pl marks-service spring-boot:run
```

Open the Eureka dashboard at `http://localhost:8761`. Once registered, try `GET http://localhost:8081/students/7/courses/3`; the Student Service resolves the Course Service by its registered service name rather than a fixed host.

```shell
mvn test
```

Each registered service has its own Spring Boot application and port: Student 8081, Course 8082, Marks 8083.
