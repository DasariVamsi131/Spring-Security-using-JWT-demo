# 🔐 JWT Authentication – Spring Boot

A simple Spring Boot application demonstrating **JWT-based authentication**
using **Spring Security**.  
Includes user registration, login, token generation, and secured REST APIs.

---

## ✨ Features

- JWT authentication (stateless)
- User registration & login
- Secured REST endpoints
- Spring Security filter-based authentication
- Swagger UI with JWT support
- H2 in-memory database
- Clean layered project structure



---

🔐 Authentication Flow
User registers via /auth/register

Password is encrypted and stored in database

User logs in via /auth/login

Credentials are authenticated

JWT token is generated

Client sends token in Authorization header

JwtAuthFilter validates token

Secured endpoints are accessed

📌 API Endpoints
🔓 Public APIs
Register
POST /auth/register
{
  "username": "user1",
  "password": "password"
}
Login
POST /auth/login
{
  "username": "user1",
  "password": "password"
}
Response:

{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
🔒 Secured API
Hello API
GET /api/hello
Header:

Authorization: Bearer <JWT_TOKEN>
Response:

Hello, JWT Secured World!
🧪 Swagger UI
Swagger UI is enabled for API testing.

http://localhost:8080/swagger-ui.html
Steps:

Login and get JWT token

Click Authorize

Paste token (without Bearer)

Call secured APIs

🗄 H2 Database Console
http://localhost:8080/h2-console
JDBC URL:

jdbc:h2:mem:testdb
▶️ Run the Application
mvn spring-boot:run
Or run directly from IDE:

JwtDemoApplication.java
🛠 Tech Stack
Java 17

Spring Boot

Spring Security

JWT (JJWT)

Spring Data JPA

H2 Database

Lombok

Swagger / OpenAPI