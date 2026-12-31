# Day 03 — JPA Advanced Operations

Standalone Spring Boot application demonstrating pageable and sorted student queries, JPA entity relationships, and custom JPQL.

## Requirements and database

- Java 17 or newer
- Maven 3.6.3 or newer
- MySQL 8 or newer for running the application

Create an independent database for this lab:

```sql
CREATE DATABASE studentadvanceddb;
```

By default the app connects to local MySQL as `root`. Set `DB_PASSWORD` before starting; override `DB_URL` or `DB_USER` if needed. The password stays outside source control.

```powershell
$env:DB_PASSWORD = "your-local-mysql-password"
mvn spring-boot:run
```

## Relationship model

- `Student` ↔ `Address`: one-to-one; student owns the address foreign key.
- `Department` → `Student`: one-to-many / many-to-one.
- `Student` ↔ `Course`: many-to-many through `student_courses`.

The REST API uses DTOs rather than serializing bidirectional JPA entities, avoiding recursive JSON output.

## Create related records

Create a department:

```http
POST /departments
Content-Type: application/json

{"departmentName":"Computer Science"}
```

Create a course:

```http
POST /courses
Content-Type: application/json

{"courseName":"Spring Data JPA"}
```

Use the returned `departmentId` and `courseId` values to create a student:

```http
POST /students
Content-Type: application/json

{
  "studentName": "Asha Rao",
  "email": "asha@example.com",
  "marks": 94,
  "departmentId": 1,
  "address": {
    "street": "10 College Road",
    "city": "Pune",
    "state": "Maharashtra",
    "postalCode": "411001"
  },
  "courseIds": [1]
}
```

## Student endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/students?page=0&size=10&sortBy=studentName&direction=asc` | Page and sort by `studentName` or `marks` |
| `GET` | `/students/{id}` | Find one student |
| `POST` | `/students` | Create student and associate department, address, and courses |
| `PUT` | `/students/{id}` | Replace student details and associations |
| `GET` | `/students/search/department?name=Computer%20Science` | Page students by department |
| `GET` | `/students/search/department-and-marks?name=Computer%20Science&minimumMarks=90` | Custom JPQL department/marks query |
| `GET` | `/students/search/course?name=Spring%20Data%20JPA` | Custom JPQL many-to-many course query |

Page size is limited to 100. Unsupported sort fields and directions return `400 Bad Request`.

## Test

```shell
mvn test
```

Integration tests use in-memory H2 and verify pagination, sorting, relationship persistence, custom JPQL, and invalid page/sort parameters without requiring a MySQL server.
