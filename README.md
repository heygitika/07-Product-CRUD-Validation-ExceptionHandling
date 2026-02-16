# 07 – Product CRUD (Validation + Exception Handling)

**Difficulty:** ⭐⭐ Medium  
**Focus:** Full CRUD, request validation, and **centralized exception handling**.

## What you learn

- **Validation**: `@Valid`, `@NotBlank`, `@NotNull`, `@Size`, `@DecimalMin` on request DTOs.
- **Exception handling**: `@RestControllerAdvice` and `@ExceptionHandler` so all errors return a consistent `ErrorResponse`.
- **ResourceNotFoundException**: throw from service; handler converts to 404.
- **MethodArgumentNotValidException**: validation failures become 400 with a list of field errors.
- H2 in-memory DB so you can run without PostgreSQL.

## How to run

```bash
mvn spring-boot:run
```

- `GET /api/products` – list all  
- `GET /api/products/{id}` – get one (404 if not found)  
- `POST /api/products` – create (body validated; 400 if invalid)  
- `PUT /api/products/{id}` – update (404 if not found, 400 if invalid)  
- `DELETE /api/products/{id}` – delete (404 if not found)  

Example valid body: `{"name":"Widget","description":"A widget","price":9.99}`  
Try sending invalid data (e.g. empty name, negative price) to see validation error response.

## Why this project

Real APIs need predictable error responses. One global handler keeps controllers thin and clients get the same error shape for every failure.
