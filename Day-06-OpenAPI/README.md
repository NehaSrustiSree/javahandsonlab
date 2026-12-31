# Day 06 — API Documentation with OpenAPI

Springdoc generates an OpenAPI 3 specification from the documented student CRUD endpoints.

## Run and explore

```shell
mvn spring-boot:run
```

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Use Swagger UI's **Try it out** actions to invoke `GET`, `POST`, `PUT`, and `DELETE /students` operations. Endpoint descriptions include request/response schemas and the expected success and error status codes.

```shell
mvn test
```
