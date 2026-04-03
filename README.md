# 💰 Finance Backend System

A backend application built using Spring Boot to manage financial records with role-based access control, dashboard analytics, filtering, and testing.

---

## 🚀 Features

* User Management (Admin, Analyst, Viewer)
* Role-Based Access Control
* Financial Records (CRUD operations)
* Dashboard Summary (income, expense, balance)
* Dynamic Filtering (type, category, date range)
* Global Exception Handling
* Unit & Integration Testing
* RESTful API Design

---

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Lombok
* JUnit & Mockito

---

## 📂 Project Structure

```
com.finance.backend
│
├── controller
├── service
├── repository
├── model
├── exception
├── security
├── test
```

---

## ⚙️ Setup Instructions

### 1. Clone Repository

```
git clone https://github.com/MohamedAbusayath/finance-backend.git
cd finance-backend
```

---

### 2. Create Database

```
CREATE DATABASE finance;
```

---

### 3. Configure application.properties

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 4. Run Application

```
mvn spring-boot:run
```

App runs at:

```
http://localhost:8080
```

---

## 🔐 Roles & Permissions

| Role    | Access           |
| ------- | ---------------- |
| ADMIN   | Full access      |
| ANALYST | View + dashboard |
| VIEWER  | Read-only        |

---

## 📡 API Endpoints

### User APIs

* POST `/users`
* GET `/users/{id}`

---

### Financial Records

* POST `/records?userId=1`
* GET `/records?userId=1`
* DELETE `/records/{id}?userId=1`

---

### Filtering

* GET `/records/filter?userId=1&type=INCOME`
* GET `/records/filter?userId=1&category=Food`
* GET `/records/filter?userId=1&startDate=2026-04-01&endDate=2026-04-10`

---

### Dashboard

* GET `/dashboard?userId=1`

---

## ⚠️ Exception Handling

Example response:

```
{
  "message": "User not found",
  "status": 404,
  "timestamp": "..."
}
```

---

## 🧪 Testing

* Unit Testing → Service layer (Mockito)
* Integration Testing → Controller APIs

Run tests:

```
mvn test
```

---

## ⚠️ Assumptions

* Authentication simplified using `userId`
* DTO not implemented (entities used directly)
* Security disabled for development

---

## 🚧 Future Improvements

* JWT Authentication
* Pagination
* DTO layer
* Advanced filtering (DB-level)
* Docker deployment

---

## 👨‍💻 Author

Mohamed Abusayath S

---

## ⭐ Purpose

This project demonstrates:

* Backend architecture
* Role-based access control
* API design
* Data handling
* Testing practices
