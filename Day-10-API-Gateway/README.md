# Day 10 — Spring Cloud Gateway

The gateway routes requests through Eureka service discovery:

| Gateway prefix | Discovered service | Forwarded path |
|---|---|---|
| `/api/students/**` | `student-service` | `/students/**` |
| `/api/courses/**` | `course-service` | `/courses/**` |
| `/api/marks/**` | `marks-service` | `/marks/**` |

Start the Day 09 Eureka server and registered services, then start this application:

```shell
mvn spring-boot:run
```

Send requests through `http://localhost:8080/api/...`; direct service URLs remain available on 8081–8083 for comparison. The gateway uses `lb://` URIs and strips only the leading `/api` segment.

```shell
mvn test
```
