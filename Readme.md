# Finance Dashboard Backend API

A production-style **Spring Boot backend** for a **Finance Dashboard Management System** with **JWT authentication, role-based access control, financial record management, dashboard analytics, filtering, validation, and user administration**.

---

## 🚀 Features

### 🔐 Authentication & Authorization

* User registration and login
* JWT-based authentication
* Role-based access control (RBAC)
* Roles supported:

    * `VIEWER` → read-only access
    * `ANALYST` → create/update records + analytics
    * `ADMIN` → full access including user management

### 💰 Financial Records Management

* Create financial records
* Update records
* Delete records
* Get record by ID
* Filter records by:

    * transaction type
    * category
    * start date
    * end date

### 📊 Dashboard Analytics

* Total income
* Total expenses
* Net balance
* Category-wise totals
* Recent activity
* Monthly trends

### 👥 User Management

* Get all users
* Get user by ID
* Update user role
* Toggle active/inactive status
* Delete users

### ✅ Validation & Error Handling

* DTO validation
* Global exception handling
* Proper HTTP status codes
* Protection against invalid operations

---

## 🛠️ Tech Stack

* Java 17+
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* Hibernate
* MySQL / PostgreSQL
* Lombok
* Swagger / OpenAPI

---

## 📁 Project Structure

```text
src/main/java/com/dashboard/finance
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
├── service
└── util
```

---

## 🔑 API Endpoints

## Authentication

### Register

`POST /api/auth/register`

### Login

`POST /api/auth/login`

---

## Dashboard

### Get Dashboard Summary

`GET /api/dashboard/summary`

Allowed Roles:

* VIEWER
* ANALYST
* ADMIN

---

## Financial Records

### Create Record

`POST /api/records`

Allowed Roles:

* ADMIN
* ANALYST

### Get All Records (with filters)

`GET /api/records`

Optional query params:

* `type`
* `category`
* `startDate`
* `endDate`

Example:

```http
GET /api/records?type=EXPENSE&category=FOOD&startDate=2026-04-01&endDate=2026-04-30
```

### Get Record by ID

`GET /api/records/{id}`

### Update Record

`PUT /api/records/{id}`

Allowed Roles:

* ADMIN
* ANALYST

### Delete Record

`DELETE /api/records/{id}`

Allowed Roles:

* ADMIN

---

## User Management

### Get All Users

`GET /api/users`

### Get User by ID

`GET /api/users/{id}`

### Update User Role

`PUT /api/users/{id}/role?role=ADMIN`

### Toggle User Status

`PUT /api/users/{id}/toggle-status`

### Delete User

`DELETE /api/users/{id}`

Allowed Role for all user APIs:

* ADMIN

---

## 🧪 Sample Record JSON

```json
{
  "amount": 2500.00,
  "type": "EXPENSE",
  "category": "FOOD",
  "date": "2026-04-07",
  "notes": "Dinner with team"
}
```

---

## 🔒 Security Rules

| Role    | Dashboard | Read Records | Create/Update | Delete | User Mgmt |
| ------- | --------- | ------------ | ------------- | ------ | --------- |
| VIEWER  | ✅         | ✅            | ❌             | ❌      | ❌         |
| ANALYST | ✅         | ✅            | ✅             | ❌      | ❌         |
| ADMIN   | ✅         | ✅            | ✅             | ✅      | ✅         |

---

## 📘 Swagger Documentation

After running the application:

* Swagger UI: `http://localhost:8080/swagger-ui/index.html`
* OpenAPI JSON: `http://localhost:8080/v3/api-docs`

---

## ▶️ Run Locally

```bash
mvn clean install
mvn spring-boot:run
```

---

## 👨‍💻 Author

**Rahul Kumar**
Backend Developer | Java | Spring Boot | Security | REST APIs
