# Day 04 — Exception Handling and REST Validation

This Spring Boot app uses `@Valid` and Jakarta Bean Validation for student requests, plus `@RestControllerAdvice` for consistent HTTP errors.

## Run and test

```shell
mvn spring-boot:run
mvn test
```

## Request

`POST /students` and `PUT /students/{id}` require a non-blank name and department, a valid unique email, and marks from 0 through 100.

```json
{"studentName":"Asha Rao","department":"Computer Science","email":"asha@example.com","marks":91}
```

The app returns `400` for invalid input, `404` for missing students, and `409` for duplicate email. Its dedicated `StudentNotFoundException`, `DuplicateStudentException`, and `InvalidMarksException` are mapped centrally to Problem Details responses.
