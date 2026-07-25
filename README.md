# 📓 JournalApp

A production-ready Spring Boot REST API that allows users to securely maintain a personal journal with authentication, sentiment analysis, weather integration, caching, asynchronous event processing, and scheduled weekly insights.

The project demonstrates modern backend development using **Spring Boot**, **MongoDB**, **Redis**, **Apache Kafka**, **JWT Authentication**, and **Railway Deployment**.

---

## ✨ Features

### 🔐 Authentication & Authorization
- User registration and login
- JWT-based authentication
- BCrypt password encryption
- Spring Security integration
- Role-based authorization (USER / ADMIN)

---

### 📖 Journal Management

- Create journal entries
- Read journal entries
- Update journal entries
- Delete journal entries
- Journal ownership validation
- Secure REST endpoints

---

### 😊 Sentiment Tracking

Each journal entry stores its sentiment.

Supported sentiments include:

- Happy
- Sad
- Angry
- Fear
- Neutral
- (Extendable)

A weekly scheduler analyzes journal activity from the previous 7 days and determines the dominant sentiment. Just a hardcoded analyser

---

### 📧 Weekly Sentiment Emails

Every Sunday, the application:

- Fetches active users
- Collects journal entries from the previous 7 days
- Determines the most frequent sentiment
- Publishes an event to Kafka
- Kafka consumer sends personalized email summaries asynchronously

---

### ⚡ Apache Kafka Integration

Instead of sending emails synchronously:

```
Scheduler
     │
     ▼
Kafka Producer
     │
     ▼
weekly_sentiments Topic
     │
     ▼
Kafka Consumer
     │
     ▼
Email Service
```

This keeps the scheduler lightweight while allowing email delivery to happen independently.

---

### 🚀 Redis Caching

Redis is used to cache application configuration and frequently accessed data, reducing unnecessary database lookups.

---

### 🌦 Weather Integration

The application integrates with the WeatherStack API to fetch current weather information.

---

### ⏰ Scheduled Tasks

Spring Scheduler is used for:

- Weekly sentiment email generation
- Periodic cache refresh

---

### 🔒 Secure Password Storage

Passwords are never stored in plain text.

They are hashed using:

- BCryptPasswordEncoder

---

### ☁ Deployment

The application is deployed on:

- Railway

Supports environment-variable based configuration for production deployments.

---

# 🛠 Tech Stack

### Backend

- Java 21
- Spring Boot 3
- Spring MVC
- Spring Security
- Spring Data MongoDB
- Spring Scheduler
- Spring Mail

### Database

- MongoDB Atlas

### Cache

- Redis Cloud

### Messaging

- Apache Kafka
- Confluent Cloud

### Authentication

- JWT (JSON Web Token)

### Build Tool

- Maven

### Deployment

- Railway

---

# 🏗 Architecture

```
                Client
                   │
                   ▼
          Spring Boot REST API
                   │
       ┌───────────┴────────────┐
       ▼                        ▼
 MongoDB Atlas              Redis Cache
       │
       ▼
 Journal Scheduler
       │
       ▼
 Kafka Producer
       │
       ▼
 weekly_sentiments Topic
       │
       ▼
 Kafka Consumer
       │
       ▼
 Email Service
```

---

# 📂 Project Structure

```
src
 ├── config
 ├── controller
 ├── entity
 ├── enums
 ├── filter
 ├── model
 ├── repository
 ├── scheduler
 ├── service
 ├── utils
 └── cache
```

---

# 🔑 Environment Variables

Configure the following variables before running the application.

```properties
MAIL_USERNAME=

MAIL_PASSWORD=

MONGODB_URI=

REDIS_URL=

KAFKA_BOOTSTRAP_SERVERS=

KAFKA_JAAS_CONFIG=

JWT_SECRET=

WEATHERSTACK_API_KEY=
```

---

# 🚀 Getting Started

### Clone Repository

```bash
git clone https://github.com/anuPhoenixbis/journalApp.git
```

### Navigate

```bash
cd journalApp
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

---

# 🔑 Authentication Flow

```
Register
    │
    ▼
Password encrypted using BCrypt
    │
    ▼
Saved in MongoDB
    │
    ▼
Login
    │
    ▼
AuthenticationManager
    │
    ▼
JWT Generated
    │
    ▼
Client stores JWT
    │
    ▼
JWT sent in Authorization Header
    │
    ▼
Protected APIs
```

---

# 📬 Kafka Flow

```
Weekly Scheduler
        │
        ▼
Find dominant sentiment
        │
        ▼
Publish SentimentData
        │
        ▼
weekly_sentiments Topic
        │
        ▼
Consumer
        │
        ▼
Email Service
        │
        ▼
Weekly Email Delivered
```

---

# 📌 Future Improvements

- Swagger / OpenAPI documentation
- Docker support
- Kubernetes deployment
- Refresh Tokens
- OAuth2 Login (Google/GitHub)
- Full-text journal search
- AI-powered journal summarization
- Mood trend visualization
- Unit & Integration test coverage improvements

---

# 👨‍💻 Author

**Anubhav Biswas**

- GitHub: https://github.com/anuPhoenixbis
- LinkedIn: www.linkedin.com/in/anubhav-biswas-39aa4928a

---

## ⭐ If you found this project useful, consider giving it a star!
