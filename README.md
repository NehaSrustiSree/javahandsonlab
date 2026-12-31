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
