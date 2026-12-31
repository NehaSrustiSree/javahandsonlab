# Day 11 — Resilience4j Circuit Breaker

The Student Service calls the Course Service through OpenFeign and protects the call with a Resilience4j circuit breaker.

- Sliding window: 4 calls
- Minimum calls before evaluation: 4
- Failure threshold: 50%
- Open wait: 10 seconds
- Half-open trial calls: 2
- Fallback identifies the unavailable course service

Run the Day 09 Course Service on port 8082, then start this service with `mvn spring-boot:run`. Try `GET /students/1/courses/2`. Simulate the failure by stopping Course Service and repeating requests.

Actuator exposes `/actuator/health`, `/actuator/circuitbreakers`, and `/actuator/circuitbreakerevents`. Circuit states progress CLOSED → OPEN → HALF_OPEN as calls and the wait interval permit.

```shell
mvn test
```
