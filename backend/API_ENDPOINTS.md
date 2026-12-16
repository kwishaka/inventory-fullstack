# Inventory Management API

## Base URL

For local development, the API base URL is `http://localhost:8080`. The controllers allow cross-origin requests from `http://localhost:5173`.

All request and response bodies use JSON unless noted otherwise. Path parameters in braces (such as `{id}`) should be replaced with actual values.

## Authentication

| Method | Path | Purpose | Success |
|---|---|---|---|
| `POST` | `/api/auth/register` | Register an employee | `201 Created` |
| `POST` | `/api/auth/login` | Log in | `200 OK` |

Login request:

```json
{
  "email": "employee@example.com",
  "password": "password123",
  "role": "employee"
}
```

Registration accepts `name`, `email`, and `password`; `phone` and `department` are optional. The server assigns the `employee` role during registration. Passwords are excluded from JSON responses.

## Products

| Method | Path | Purpose | Success |
|---|---|---|---|
| `GET` | `/api/products` | List products | `200 OK` |
| `GET` | `/api/products/low-stock` | List low-stock products | `200 OK` |
| `GET` | `/api/products/{id}` | Get one product | `200 OK` |
| `POST` | `/api/products` | Create a product | `201 Created` |
| `PUT` | `/api/products/{id}` | Update a product | `200 OK` |
| `DELETE` | `/api/products/{id}` | Delete a product | `204 No Content` |

Product fields in the entity include `name`, `category`/`categoly`, `supplier`, `quantity`, `unitPrice`, and `reorderLevel`. See the implementation caveats below before relying on create, update, or get-by-ID from the frontend.

## Stock movements

| Method | Path | Purpose | Success |
|---|---|---|---|
| `GET` | `/api/movements` | List all movements | `200 OK` |
| `GET` | `/api/movements?employeeId={employeeId}` | List movements for an employee | `200 OK` |
| `POST` | `/api/movements` | Submit a stock movement | `201 Created` |
| `PUT` | `/api/movements/{id}/status` | Change a movement's status | `200 OK` |

Status update request:

```json
{
  "status": "Approved"
}
```

Allowed status values are `Pending`, `Approved`, and `Rejected`. Movement type values are intended to be `Stock In` and `Stock Out`.

## Purchase orders

| Method | Path | Purpose | Success |
|---|---|---|---|
| `GET` | `/api/orders` | List orders | `200 OK` |
| `POST` | `/api/orders` | Create an order | `201 Created` |
| `PUT` | `/api/orders/{id}/receive?managerId={managerId}` | Receive an order | `200 OK` |

Create-order request:

```json
{
  "productId": 1,
  "quantity": 10,
  "externalOrderNumber": "PO-1001"
}
```

When an order is created, the application sends an email to the product's
`supplierEmail`. Add the supplier email when creating or updating a product.
If the email is missing or SMTP delivery fails, the order is still saved and
a warning is logged.

Configure email delivery with these environment variables:

```text
SPRING_MAIL_USERNAME
SPRING_MAIL_PASSWORD
SPRING_MAIL_HOST (default: smtp.gmail.com)
SPRING_MAIL_PORT (default: 587)
```

## Frontend example

```js
const response = await fetch("http://localhost:8080/api/products");

if (!response.ok) {
  throw new Error(`Request failed: ${response.status}`);
}

const products = await response.json();
```

For JSON requests with a body, set the `Content-Type` header to `application/json` and use `JSON.stringify(body)`.

## Current implementation notes

- The product service's `findById` currently returns `null`, so `GET /api/products/{id}`, product update, and product delete are not ready to use.
- Several `Product` setters are empty, so create/update requests may not persist the submitted values as expected.
- Stock movement submission depends on placeholder entity methods that return fixed or null values. Its request contract needs to be corrected before the frontend can reliably submit movements.
- `SecurityConfig` permits requests from `http://localhost:5173`, handles CORS preflight, and currently permits all API requests without authentication. This is suitable only for local development; add real authentication and authorization before exposing the API beyond a trusted development environment.

## Controller sources

- `src/main/java/org/example/controler/AuthController.java`
- `src/main/java/org/example/controler/ProductController.java`
- `src/main/java/org/example/controler/MovementController.java`
- `src/main/java/org/example/controler/OrderController.java`
