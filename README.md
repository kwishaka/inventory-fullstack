

# Inventory Management System


## Student

- Full name: Ukwishaka Sandrine
- Student ID: 27672

## Project Overview

This submission contains two applications for the Inventory Management System:

- `frontend/`: React and Vite user-interface demonstration.
- `backend/`: Spring Boot REST API using PostgreSQL.

The applications are included together, but the current React frontend uses
browser-local demo data and is not yet connected to the Spring Boot API. The
backend API can be run and tested separately using the endpoints documented in
`backend/API_ENDPOINTS.md`.

## Technologies

- Frontend: React 18, React Router, Vite, JavaScript, CSS
- Backend: Java 21, Spring Boot 3.5, Spring Data JPA, Spring Security,
  Jakarta Validation, PostgreSQL, Maven

## Requirements

- Node.js 18 or later and npm
- Java 21
- Maven 3.9 or later
- PostgreSQL

## Run the Backend

1. Create a PostgreSQL database named `inventory_db`.
2. Set database connection environment variables for your local PostgreSQL:

   ```text
   SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/inventory_db
   SPRING_DATASOURCE_USERNAME=postgres
   SPRING_DATASOURCE_PASSWORD=your-local-database-password
   ```

3. From the `backend` directory, run:

   ```bash
   mvn spring-boot:run
   ```

The API listens on `http://localhost:8080`. Hibernate creates or updates the
tables at startup. Seeded backend accounts are:

- Manager: `manager@imsportal.rw` / `Manager@123`
- Employee: `aline@imsportal.rw` / `Employee@123`

Email notifications for purchase orders require optional SMTP settings
(`SPRING_MAIL_USERNAME` and `SPRING_MAIL_PASSWORD`); details are in
`backend/API_ENDPOINTS.md`.

## Run the Frontend

From the `frontend` directory, run:

```bash
npm install
npm run dev
```

Open the Vite URL, normally `http://localhost:5173`. Its demo accounts are
listed in `frontend/README.md`.

## Documentation and Screenshots

- API reference: `backend/API_ENDPOINTS.md`
- Frontend walkthrough and screenshots: `frontend/documentation/DOCUMENTATION.md`
- Frontend interface screenshots: `frontend/documentation/`
