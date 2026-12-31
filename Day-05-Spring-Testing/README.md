# Day 05 — Spring Testing and Mocking

The project separates `StudentService` from its repository so unit tests can mock the persistence boundary. `StudentServiceTest` demonstrates `@Mock`, `@InjectMocks`, `when(...).thenReturn(...)`, exception assertions, and `verify(...)`. The MockMvc integration test exercises the actual REST controller and Spring application context.

Run all unit and integration tests:

```shell
mvn test
```
