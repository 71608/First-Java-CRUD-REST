# First-Java-CRUD-REST

Java CRUD application (Spring Boot) with a REST API for managing customers.

**Student ID:** 71608

## Tech stack

- Java 17+
- Spring Boot 3 (Web, Validation)
- springdoc-openapi (Swagger UI)
- Maven

## Project structure

```
src/main/java/pl/vistula/crud/
├── CrudApplication.java            – entry point
├── model/Customer.java             – entity (id, firstName, lastName, email)
├── service/CustomerService.java    – business logic, in-memory storage
├── controller/CustomerController.java – REST endpoints /api/customers
├── controller/InfoController.java  – GET /api/info
└── exception/                      – 404 / 400 error handling
src/main/resources/static/index.html – simple web GUI (uses the same API and data)
requests.http                        – ready requests for IntelliJ HTTP Client
doc/                                 – screenshots
```

## How to run

Requirements: JDK 17 or newer, Maven (or IntelliJ IDEA, which has Maven built in).

**IntelliJ IDEA:** open the folder → wait for Maven import → run `CrudApplication.main()`.

**Terminal:**
```bash
mvn spring-boot:run
```

The application starts on **http://localhost:8080**

- GUI: http://localhost:8080/
- Swagger UI: http://localhost:8080/swagger-ui.html

Run tests: `mvn test`

> Data is stored in memory. After restart the app starts again with 3 sample customers.

## API endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200, 404 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/customers?name=John` | Filter customers by first or last name | 200 |
| GET | `/api/info` | Application info (no authentication) | 200 |
| GET | `/api/customers/statistics` | Total number of customers (added by partner) | 200 |

Customer JSON:
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

## Example requests (curl)

```bash
# all customers
curl http://localhost:8080/api/customers

# by id
curl http://localhost:8080/api/customers/1

# filter
curl "http://localhost:8080/api/customers?name=John"

# create
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Piotr","lastName":"Zielinski","email":"piotr@example.com"}'

# update
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Smith","email":"john.new@example.com"}'

# delete
curl -X DELETE http://localhost:8080/api/customers/2

# error example -> 404
curl -i http://localhost:8080/api/customers/999

# app info
curl http://localhost:8080/api/info

# statistics
curl http://localhost:8080/api/customers/statistics
```

Example error response (404):
```json
{ "status": 404, "error": "Not Found", "message": "Customer with id 999 not found" }
```

All requests are also in `requests.http` (open in IntelliJ and click ▶).

## Screenshots

See the [`doc`](doc/) directory.

## Team collaboration – Pull Requests

- Partner's PR to my repository (statistics endpoint, student 72709): https://github.com/71608/First-Java-CRUD-REST/pull/1
- My PR to partner's repository (statistics endpoint, student 71608): https://github.com/vistula-team-project-72709/First-Java-CRUD-REST/pull/1
