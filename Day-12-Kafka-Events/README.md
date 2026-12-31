# Day 12 — Event-Driven Microservices with Kafka

The Student Registration REST API publishes a JSON `StudentRegisteredEvent` to `student-events`; the Marks Service consumer records the event in its local registration projection and logs it.

## Start Kafka and the application

```shell
docker compose up -d
mvn spring-boot:run
```

The application creates the topic on startup. Register a student:

```shell
curl -X POST http://localhost:8090/students `
  -H "Content-Type: application/json" `
  -d '{"studentId":"STU-12","studentName":"Asha Rao"}'
```

Follow the Spring Boot logs to see the consumer receive the event. The Marks Service projection can be read at `GET http://localhost:8090/marks/registrations`. Set `KAFKA_BOOTSTRAP_SERVERS` when using a broker outside localhost.

The student ID is the Kafka record key, preserving per-student partition ordering. Producer failures remain exceptional and are not converted into a success response.

```shell
mvn test
```
