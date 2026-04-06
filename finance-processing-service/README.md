# Finance Processing and Access Control Backend

A backend system for a finance dashboard that handles financial records, user roles, access control, and summary analytics. Built with Java and Spring Boot.

---

## Tech Stack

Java 17, Spring Boot 3.5.13, MySQL 8.0, Flyway, Spring Security, JWT, Spring Data JPA, Lombok, Maven, SpringDoc OpenAPI

---

## Resources

- GitHub Repository: https://github.com/avhijay/finance-processing-service
- Swagger UI: http://localhost:8080/swagger-ui.html (available after running the application locally)
- Postman Collection: available in the `/postman/finance-processing-service.json` file in the repository

---

## Getting Started

You will need Java 17, MySQL 8, and Maven installed.

Clone the repository and create a MySQL database called `finance_system`. Then create a file at `src/main/resources/application-local.properties` with your local configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_system
spring.datasource.username=your_username
spring.datasource.password=your_password

jwt.secret=your-secret-key-minimum-32-characters
jwt.expiration=86400000
```

Run the application with `mvn spring-boot:run`. Flyway will handle all table creation automatically on startup.

Swagger UI will be available at `http://localhost:8080/swagger-ui.html` once running.

---

## First Admin User

Since all registrations default to VIEWER role, the first admin must be set directly in the database after registering:

```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your@email.com';
```

After that, log in again to get a fresh token with the ADMIN role. All subsequent role assignments can be done through the API.

---

## Project Structure

The project follows a standard layered architecture. Controllers handle HTTP, services handle business logic, repositories handle data access, and DTOs keep the API contract separate from the database models. Security runs as a filter before any request reaches a controller.

```
config        - Security configuration
controller    - REST endpoints
dto           - Request and response objects
entity        - Database models
enums         - Role, Status, TransactionType, Category
exception     - Global error handling
filter        - JWT authentication filter
repository    - Data access
service       - Business logic
util          - JWT utility
```

---

## Roles and Access

There are three roles in the system. VIEWER can only access the dashboard. ANALYST can view transaction records and the dashboard. ADMIN has full access including creating and managing transactions and users.

Access is enforced at the security layer before requests reach any controller.

---

## API Overview

Authentication endpoints are public. Everything else requires a JWT token passed as `Authorization: Bearer token` in the request header. Tokens are valid for 24 hours.

**Auth**
- `POST /api/auth/register` - create a new account, defaults to VIEWER role
- `POST /api/auth/login` - returns a JWT token

**Transactions** - ANALYST and ADMIN can read, only ADMIN can write
- `POST /api/transactions` - create a transaction
- `GET /api/transactions` - get all transactions, supports optional filters: type, category, from, to and pagination via page and size parameters
- `GET /api/transactions/{id}` - get one transaction
- `PUT /api/transactions/{id}` - update a transaction
- `DELETE /api/transactions/{id}` - delete a transaction
- `GET /api/transactions/user/{userId}` - get all transactions by a specific user

**Dashboard** - accessible by all roles
- `GET /api/dashboard` - returns total income, total expenses, net balance, category totals, recent transactions, and monthly trends

**User Management** - ADMIN only
- `GET /api/users` - list all users
- `GET /api/users/{id}` - get a specific user
- `PATCH /api/users/{id}/role?role=ADMIN` - change a user role
- `PATCH /api/users/{id}/status?status=INACTIVE` - activate or deactivate a user

---

## Pagination

The transaction listing endpoint supports pagination. Pass `page` and `size` as query parameters:

```
GET /api/transactions?page=0&size=10
GET /api/transactions?type=INCOME&page=0&size=5
```

Page numbering starts at 0. The response includes the records along with total pages, total elements, and current page information.

---

## Key Decisions and Assumptions

**Default role on registration** - New users are always registered as VIEWER. This prevents anyone from self-assigning elevated roles. An admin must explicitly change the role through the user management endpoint.

**First admin bootstrap** - The first admin must be set via a direct database update. This is a standard pattern for systems where no admin exists yet. All subsequent role management happens through the API.

**Flyway for schema management** - Hibernate is set to validate mode only. Flyway owns the schema through versioned migration scripts. This gives full control over schema changes and is the industry standard approach.

**Database level filtering** - Transaction filters are applied in the JPQL query, not by fetching all records and filtering in Java. Only the required data is fetched from the database.

**DECIMAL for money** - All amounts use DECIMAL(15,2) instead of float or double to avoid floating point precision issues in financial calculations.

**Single dashboard endpoint** - All summary data is returned in one response rather than separate endpoints per metric. A dashboard loads everything at once so one call is more efficient.

**Transaction date vs created_at** - These are intentionally separate fields. The date field is when the financial event happened. created_at is when the record was entered into the system.

---

## Error Responses

All errors return a consistent structure:

```json
{
    "message": "Transaction does not exist",
    "status": 404,
    "path": "/api/transactions/999",
    "timeStamp": "2024-01-15T10:30:00"
}
```

Validation errors include the specific field that failed. Unexpected internal errors return a generic message without exposing any internals.

---

## What Could Be Improved

Transactions are currently hard deleted with no audit trail. Soft delete with a deleted flag would be the first improvement. There are no unit or integration tests due to time constraints, those would be added next. Rate limiting would also be important in a production context.