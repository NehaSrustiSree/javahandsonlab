# Day 01 — Spring REST Student Management

A Spring Boot REST API implementing in-memory student CRUD operations from the Wipro TalentNext hands-on lab.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

## Run

```shell
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints

| Method | Path | Result |
|---|---|---|
| `GET` | `/students` | List students |
| `GET` | `/students/{id}` | Get one student |
| `POST` | `/students` | Create a student (returns `201 Created` and a `Location` header) |
| `PUT` | `/students/{id}` | Replace a student's details |
| `DELETE` | `/students/{id}` | Delete a student (returns `204 No Content`) |

### Create a student

```shell
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"studentName":"Asha Rao","department":"Computer Science","email":"asha@example.com","marks":91.5}'
```

The server assigns `studentId`. Student data is held in memory and resets when the application restarts; database persistence is covered in the next lab.

## Test

```shell
mvn test
```

The MockMvc integration test exercises create, list, retrieve, update, delete, and not-found behavior.

## Next labs

- [Day 02 — Spring Data JPA and MySQL](Day-02-Spring-Data-JPA/README.md)
- [Day 03 — JPA Pagination, Relationships, and JPQL](Day-03-JPA-Advanced/README.md)
- [Day 04 — Exception handling and validation](Day-04-Exception-Handling/README.md)
- [Day 05 — JUnit, Mockito, and MockMvc](Day-05-Spring-Testing/README.md)
- [Day 06 — OpenAPI and Swagger UI](Day-06-OpenAPI/README.md)
- [Day 07 — Monolithic application](Day-07-Monolithic-Application/README.md)
- [Day 08 — Independent microservices](Day-08-Independent-Microservices/README.md)
- [Day 09 — Eureka and OpenFeign](Day-09-Eureka-OpenFeign/README.md)
- [Day 10 — Spring Cloud Gateway](Day-10-API-Gateway/README.md)
- [Day 11 — Resilience4j circuit breaker](Day-11-Circuit-Breaker/README.md)
- [Day 12 — Kafka events](Day-12-Kafka-Events/README.md)
- [Day 13 — Backend evaluation](Day-13-Backend-Evaluation/README.md)
- [Java backend capstone](Capstone-Project/README.md)
