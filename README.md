# Credential Manager Service

## Overview
A credential management service for HVAC inspectors.  
Implemented with **Java 21**, **Spring Boot 4.0.2**, and **PostgreSQL**.  
Dockerized for easy deployment.

---


## Environment Variables

Before running the application, you must define the following environment variable in a `.env` file in the project root:

#### Example
```
JWT_SECRET=351aaec7b3f7fdaca4667f57987670f93800d14cf66c3cbf43845e0ac94bef6a
```

This value is required for signing and validating JWT tokens. For testing purposes, you can use the example above.

## How to Run

1. Build the Docker containers:

```bash
docker compose build --no-cache
```

2. Start the application:
```bash
docker compose up
```

The PostgreSQL database runs on port 5433 to avoid conflicts with local installations.

3. Project Structure
```bash
src/main/java/com/credentialmanager/credential_manager/
├── configuration      # App configuration classes
├── controllers        # REST controllers
├── dto                # Data Transfer Objects
├── exception          # Custom exceptions
├── jobs               # Scheduled jobs (expiration logic)
├── jwt                # JWT utilities and filters
├── mapper             # DTO mappe
├── models             # JPA entities
├── repository         # Spring Data JPA repositories
├── services           # Business logic
├── specifications     # Dynamic filtering specifications
└── CredentialManagerApplication.java

src/main/resources/
├── db
├── static
└── templates
```

---

## API Routes

### Public Routes
The following endpoints are accessible without authentication:

| Method | Endpoint                | Description                 |
| ------ | ----------------------- | --------------------------- |
| POST   | `/api/v1/auth/register` | Register a new user         |
| POST   | `/api/v1/auth/login`    | Login and receive JWT token |

### Protected Routes
All other endpoints require a valid JWT token:

| Method | Endpoint                                | Description                           |
| ------ | --------------------------------------- | ------------------------------------- |
| POST   | `/api/v1/credentials`                   | Create a new credential               |
| GET    | `/api/v1/credentials`                   | List all credentials                  |
| GET    | `/api/v1/credentials/{id}`              | Get credential by ID                  |
| DELETE | `/api/v1/credentials/{id}`              | Soft-delete a credential              |
| PUT    | `/api/v1/admin/credentials/{id}/status` | Update credential status (admin only) |


---

> Note: The assessment does not include logout or token revocation.
> In production, JWT revocation and preventing multiple simultaneous logins would be recommended.


## Postman Collection

You can use the included Postman collection to test the API endpoints:  

[Download / Open Postman Collection](./postman_collection.json)
