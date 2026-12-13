# Employee Management API

A Spring Boot REST API for managing employees and departments. It uses Spring Data JPA and PostgreSQL by default.

## Requirements

- Java 17+
- PostgreSQL (for the default profile)

## Run the application

The default configuration connects to `jdbc:postgresql://localhost:5432/company_db`. Set the database password in the environment rather than storing it in the project:

```bash
export DB_USERNAME=second
export DB_PASSWORD="replace-with-your-database-password"
./mvnw spring-boot:run
```

The server listens on `http://localhost:8081`.

To run with the included in-memory H2 development profile instead:

```bash
SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run
```

Run the test suite with:

```bash
./mvnw test
```

## API

### Employees

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/api/employees` | Create an employee |
| `GET` | `/api/employees` | List employees with pagination and sorting |
| `GET` | `/api/employees/department/{department}` | Find employees by department name |
| `DELETE` | `/api/employees/{id}` | Delete an employee |

Employee list query parameters are `page` (default `0`), `size` (default `5`), `sortBy` (default `id`), and `direction` (default `asc`).

Example create request:

```json
{
  "name": "Alex Smith",
  "email": "alex@example.com",
  "salary": 65000,
  "departmentId": 1
}
```

### Departments

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/api/departments` | Create a department |
| `DELETE` | `/api/departments/{id}` | Delete a department if it has no employees |

Example create request:

```json
{
  "departmentName": "Engineering"
}
```

Deleting a department that still has employees returns `409 Conflict`; employees are not deleted automatically.

## Error handling

`GlobalExceptionHandler` applies to REST controllers through Spring's `@RestControllerAdvice`. It converts known exceptions into consistent HTTP responses:

| Exception | HTTP status | Meaning |
| --- | --- | --- |
| `MethodArgumentNotValidException` | `400 Bad Request` | Request validation failed. The response includes a `fieldErrors` object with field names and validation messages. |
| `DuplicateEmailException` | `409 Conflict` | An employee already uses the submitted email address. |
| `DepartmentHasEmployeesException` | `409 Conflict` | The department cannot be deleted while employees are assigned to it. |
| Other `Exception` types | `500 Internal Server Error` | Unexpected server error. The response uses a generic message rather than exposing internal details. |

Example validation error:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "fieldErrors": {
    "email": "Invalid email"
  }
}
```
