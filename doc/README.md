# Screenshots

All screenshots were taken with the application running locally (IntelliJ IDEA, `http://localhost:8080`),
requests sent with the IntelliJ IDEA HTTP Client (`requests.http`).

| # | What | File |
|---|---|---|
| 1 | Application running locally (`Started CrudApplication`, Tomcat on port 8080) | [01-app-running.png](01-app-running.png) |
| 2 | `GET /api/info` → 200 | [02-api-info.png](02-api-info.png) |
| 3 | `GET /api/customers` → 200 | [03-get-all-customers.png](03-get-all-customers.png) |
| 4 | `POST /api/customers` → 201 Created | [04-post-create-201.png](04-post-create-201.png) |
| 5 | `PUT /api/customers/1` → 200 OK | [05-put-update-200.png](05-put-update-200.png) |
| 6 | `DELETE /api/customers/2` → 204 No Content | [06-delete-204.png](06-delete-204.png) |
| 7 | `GET /api/customers?name=John` → filtering | [07-filter-by-name.png](07-filter-by-name.png) |
| 8 | `GET /api/customers/999` → 404 Not Found | [08-error-404.png](08-error-404.png) |
| 9 | `POST` with invalid data → 400 Bad Request | [09-error-400.png](09-error-400.png) |
| 10 | `GET /api/customers/statistics` → statistics endpoint (added by partner 72709) | [10-statistics.png](10-statistics.png) |

## 1. Application running
![app running](01-app-running.png)

## 2. GET /api/info
![info](02-api-info.png)

## 3. GET all customers
![get all](03-get-all-customers.png)

## 4. POST – create customer (201)
![post](04-post-create-201.png)

## 5. PUT – update customer (200)
![put](05-put-update-200.png)

## 6. DELETE – delete customer (204)
![delete](06-delete-204.png)

## 7. Filter by name
![filter](07-filter-by-name.png)

## 8. Error – 404 Not Found
![404](08-error-404.png)

## 9. Error – 400 Bad Request
![400](09-error-400.png)

## 10. Statistics endpoint
![statistics](10-statistics.png)
