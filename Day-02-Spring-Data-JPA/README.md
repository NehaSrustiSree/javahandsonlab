# Day 02 — Spring Data JPA and MySQL

Standalone Spring Boot project for the Student entity, MySQL connectivity, CRUD persistence, and Spring Data derived queries.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer
- MySQL 8 or newer for running against the lab database

## Configure MySQL

Create the database:

```sql
CREATE DATABASE studentdb;
```

Set the connection values in the environment before launching the app. Defaults use the local MySQL server and `root` username; provide the password via `DB_PASSWORD` (or override `DB_URL` and `DB_USER` as needed).

```powershell
$env:DB_PASSWORD = "your-local-mysql-password"
mvn spring-boot:run
```

Hibernate creates/updates the `students` table on startup. The database password is not stored in the repository.

## REST endpoints

| Method | Path | Purpose |
|---|---|---|
| `GET` | `/students` | List students |
| `GET` | `/students/{id}` | Find by ID |
| `POST` | `/students` | Save a student |
| `PUT` | `/students/{id}` | Update a student |
| `DELETE` | `/students/{id}` | Delete by ID |
| `GET` | `/students/search/department?value=Computer%20Science` | `findByDepartment` |
| `GET` | `/students/search/name?value=Asha%20Rao` | `findByStudentName` |
| `GET` | `/students/search/marks?greaterThan=80` | `findByMarksGreaterThan` |

Example request body:

```json
{
  "studentName": "Asha Rao",
  "department": "Computer Science",
  "email": "asha@example.com",
  "marks": 91.5
}
```

## Verify MySQL records

```sql
USE studentdb;
SELECT student_id, student_name, department, email, marks FROM students;
```

## Test

```shell
mvn test
```

Tests use an isolated in-memory H2 database and do not require MySQL.
