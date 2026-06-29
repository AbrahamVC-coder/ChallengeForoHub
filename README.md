# ForoHub — Forum REST API 🗂

A complete backend REST API for a forum platform, built with Java and Spring Boot 3.
Features stateless authentication, full CRUD operations, and containerized deployment.

---

## 🛠 Tech Stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=jsonwebtokens&logoColor=white)

---

## ✨ Features

- 🔐 Stateless authentication with **Spring Security + JWT**
- 📋 Full CRUD for topics, replies, and users
- 🗄 Relational schema with **5 entities** — users, profiles, courses, topics, replies
- 🔄 Versioned database migrations with **Flyway**
- 📦 Containerized with **Docker & Docker Compose**
- 📖 API documentation with **OpenAPI 3 / Swagger UI**

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/forohub/
│   │   ├── controller/      # REST endpoints
│   │   ├── service/         # Business logic
│   │   ├── repository/      # Data access layer
│   │   ├── model/           # Entities
│   │   ├── dto/             # Data Transfer Objects
│   │   └── security/        # JWT & Spring Security config
│   └── resources/
│       ├── db/migration/    # Flyway migrations
│       └── application.properties
```

---

## ⚙️ Getting Started

### Prerequisites
- Java 17+
- Docker & Docker Compose
- Maven

### Run with Docker (recommended)

```bash
# Clone the repository
git clone https://github.com/AbrahamVC-coder/ChallengeForoHub.git
cd ChallengeForoHub

# Start the app and database
docker-compose up --build
```

The API will be available at `http://localhost:8080`

### Run locally

```bash
# Configure your database in application.properties
# then run:
mvn spring-boot:run
```

---

## 🔑 Authentication

All endpoints except `/auth/login` require a Bearer token.

```http
POST /auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "yourpassword"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

Use the token in subsequent requests:
```http
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

## 📌 Main Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/login` | Authenticate and get JWT token |
| GET | `/topicos` | List all topics |
| POST | `/topicos` | Create a new topic |
| GET | `/topicos/{id}` | Get topic by ID |
| PUT | `/topicos/{id}` | Update a topic |
| DELETE | `/topicos/{id}` | Delete a topic |
| POST | `/respuestas` | Reply to a topic |

---

## 📖 API Documentation

Once the app is running, access the interactive Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

---

## 👤 Author

**Abraham Velázquez Carmona**  
[LinkedIn](https://linkedin.com/in/abraham-velazquez-carmona) · [GitHub](https://github.com/AbrahamVC-coder)
