# 🎬 Movie Ticket Booking System (BMS Backend & UI)

<div align="center">

![Java](https://img.shields.io/badge/Java-21%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.3-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)

<p align="center">
  A high-performance, enterprise-grade Movie Ticket Booking System backend built with <b>Spring Boot</b> and <b>Spring Data JPA</b>, paired with an interactive frontend interface.
</p>

[Explore Features](#-key-features) • [Architecture](#-system-architecture) • [API Documentation](#-api-endpoints) • [Quick Start](#-getting-started) • [Database Schema](#-database-schema)

</div>

---

## 📌 Overview

The **Movie Ticket Booking System** is a robust, scalable backend solution designed to power modern cinema ticket reservation platforms (similar to *BookMyShow*). It provides comprehensive management for multi-city cinema chains, multiplex theaters, multi-screen seat layouts (Regular, Premium, VIP), show scheduling, and real-time seat reservation with conflict prevention.

---

## ✨ Key Features

- 🏙️ **Multi-City & Theater Management**: Organize theaters and multiplex screens across different cities.
- 🎟️ **Tiered Seat Layouts**: Dynamic seating configurations with seat categories (`REGULAR`, `PREMIUM`, `VIP`).
- 🎬 **Movie Catalog**: Rich movie metadata including title, genre, language, duration, release dates, and posters.
- ⏰ **Show Scheduling**: Schedule shows with custom time slots, screen assignments, and dynamic ticket pricing.
- 💺 **Real-time Seat Availability**: Live seat availability calculation per show to prevent overbooking.
- 📦 **Booking & Cancellation Lifecycle**: End-to-end booking flow with statuses (`CONFIRMED`, `CANCELLED`, `PENDING`).
- 👤 **User Authentication**: Secure user registration, authentication, and booking history tracking.
- 🛡️ **Global Exception Handling**: Centralized error interceptor providing structured HTTP error responses.
- 🌐 **CORS Enabled**: Cross-origin configuration ready for web and mobile frontends.
- 🖥️ **Integrated Web UI**: Lightweight HTML5/CSS3/JavaScript responsive web interface for users and admins.

---

## 🏛️ System Architecture

```mermaid
graph TD
    UI[🖥️ Web Frontend UI] -->|HTTP / REST JSON| Controller[🎮 Spring Boot REST Controllers]
    
    subgraph Spring Boot Backend
        Controller -->|DTO Validation| Service[⚙️ Service Layer]
        Service -->|Business Logic| Repository[🗄️ Spring Data JPA Repositories]
        Repository -->|ORM Mapping| Entities[📦 Domain Entities]
    end

    Repository -->|JDBC / Connection Pool| MySQL[(🛢️ MySQL Database)]
```

---

## 🗂️ Project Structure

```
Movie-Ticket-Booking-System/
├── .mvn/                                # Maven Wrapper configuration
├── UI/                                  # Frontend Web Interface
│   ├── css/
│   │   └── style.css                    # Modern, dark-mode themed styles
│   ├── js/
│   │   ├── api.js                       # API Client & endpoint integration
│   │   └── utils.js                     # Utility helpers & UI renderers
│   ├── pages/
│   │   ├── admin.html                   # Admin dashboard (Theaters/Shows/Movies)
│   │   ├── bookings.html                # User booking history & cancellation
│   │   ├── login.html                   # User login page
│   │   ├── movie-detail.html            # Movie info & showtime picker
│   │   ├── movies.html                  # Movie catalog & search
│   │   ├── register.html                # User registration
│   │   └── theaters.html                # Theater & screen locator
│   └── index.html                       # Landing page & featured movies
├── src/
│   ├── main/
│   │   ├── java/com/springboot/MovieTicketBookingSystem/
│   │   │   ├── config/                  # CORS & Web MVC configuration
│   │   │   ├── controller/              # REST Controllers
│   │   │   ├── dto/                     # Request & Response Data Transfer Objects
│   │   │   ├── entity/                  # JPA Entities (JPA Annotations)
│   │   │   ├── enums/                   # BookingStatus, SeatType
│   │   │   ├── exception/               # GlobalExceptionHandler & custom exceptions
│   │   │   ├── repository/              # Spring Data JPA interfaces
│   │   │   ├── service/                 # Business logic & transaction boundaries
│   │   │   └── MovieTicketBookingSystemApplication.java  # Main Entry Point
│   │   └── resources/
│   │       ├── application.properties   # App configurations & DB credentials
│   │       └── BMS.sql                  # Database schema & sample seed data
├── mvnw                                 # Unix Maven wrapper
├── mvnw.cmd                             # Windows Maven wrapper
└── pom.xml                              # Maven project dependencies & build plugins
```

---

## 🗄️ Database Schema

```mermaid
erDiagram
    CITY ||--o{ THEATER : contains
    THEATER ||--o{ SCREEN : has
    SCREEN ||--o{ SEAT : has
    SCREEN ||--o{ SHOW : hosts
    MOVIE ||--o{ SHOW : features
    SHOW ||--o{ BOOKING : reserved_in
    USER ||--o{ BOOKING : makes
    BOOKING ||--|{ BOOKING_SEATS : includes
    SEAT ||--o{ BOOKING_SEATS : mapped_to

    CITY {
        bigint id PK
        string name
        string state
    }
    THEATER {
        bigint id PK
        string name
        string address
        bigint city_id FK
    }
    SCREEN {
        bigint id PK
        string name
        int total_seats
        bigint theater_id FK
    }
    SEAT {
        bigint id PK
        string seat_number
        string seat_row
        int seat_col
        string seat_type
        bigint screen_id FK
    }
    MOVIE {
        bigint id PK
        string title
        string description
        string genre
        string language
        int duration_minutes
        double rating
        date release_date
        string poster_url
    }
    SHOW {
        bigint id PK
        bigint movie_id FK
        bigint screen_id FK
        date show_date
        time start_time
        time end_time
        double ticket_price
    }
    BOOKING {
        bigint id PK
        bigint user_id FK
        bigint show_id FK
        double total_price
        string status
        datetime booked_at
    }
```

---

## 🔌 API Endpoints Reference

### 🔐 User & Authentication (`/api/users`)
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/users/register` | Register a new user |
| `POST` | `/api/users/login` | Authenticate user credentials |
| `GET` | `/api/users` | List all users |
| `GET` | `/api/users/{id}` | Get user by ID |

### 🎬 Movies (`/api/movies`)
| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/movies` | Fetch all movies |
| `GET` | `/api/movies/{id}` | Get movie details by ID |
| `GET` | `/api/movies/search?title={title}` | Search movies by title |
| `GET` | `/api/movies/genre/{genre}` | Filter movies by genre |

### 🏙️ Cities & Theaters (`/api/cities`, `/api/theaters`)
| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/cities` | List all cities |
| `GET` | `/api/cities/{id}` | Get city details |
| `GET` | `/api/theaters` | List all theaters |
| `GET` | `/api/theaters/city/{cityId}` | Get theaters in a specific city |

### 📺 Screens & Seats (`/api/screens`, `/api/seats`)
| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/screens/theater/{theaterId}` | Get screens inside a theater |
| `GET` | `/api/seats/screen/{screenId}` | Get seat configuration for a screen |

### ⏰ Shows (`/api/shows`)
| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/shows` | List all shows |
| `GET` | `/api/shows/{id}` | Get show details & ticket pricing |
| `GET` | `/api/shows/movie/{movieId}` | Get upcoming shows for a movie |
| `GET` | `/api/shows/movie/{movieId}/date?date=YYYY-MM-DD` | Filter shows by movie and date |

### 🎟️ Bookings (`/api/bookings`)
| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/bookings` | Create a new ticket booking |
| `GET` | `/api/bookings/{id}` | Retrieve booking receipt details |
| `GET` | `/api/bookings/user/{userId}` | List bookings for a user |
| `GET` | `/api/bookings/show/{showId}/available-seats` | Get available unreserved seats for a show |
| `PUT` | `/api/bookings/{id}/cancel` | Cancel an existing booking |

---

## 🚀 Getting Started

### 📋 Prerequisites
- **Java**: JDK 21 or higher
- **Maven**: Maven 3.9+ (or use the included `./mvnw`)
- **Database**: MySQL 8.0+

### ⚙️ Database Configuration

1. Start your local MySQL service.
2. Create the database (or let Spring Boot auto-create it):
   ```sql
   CREATE DATABASE BMS;
   ```
3. Update database credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/BMS?createDatabaseIfNotExist=true
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   ```
4. *(Optional)* Seed initial data using `src/main/resources/BMS.sql`.

---

### 🔨 Build & Run

#### 1. Build the Backend
```bash
# Using Maven Wrapper (Windows)
.\mvnw.cmd clean install

# Using Maven Wrapper (Linux / macOS)
./mvnw clean install
```

#### 2. Run the Application
```bash
# Using Maven
.\mvnw.cmd spring-boot:run

# Or run the packaged JAR directly
java -jar target/MovieTicketBookingSystem-0.0.1-SNAPSHOT.jar
```

The application will start on **`http://localhost:8080`**.

#### 3. Launch Frontend UI
Open `UI/index.html` in your favorite web browser or serve it via any static file server:
```bash
# Using Python Simple HTTP Server
cd UI
python -m http.server 3000
```
Visit **`http://localhost:3000`** in your browser.

---

## 🧪 Sample Booking Request

**Endpoint:** `POST /api/bookings`  
**Headers:** `Content-Type: application/json`

```json
{
  "userId": 1,
  "showId": 1,
  "seatIds": [1, 2]
}
```

**Response (`200 OK`):**
```json
{
  "id": 1,
  "userId": 1,
  "showId": 1,
  "totalPrice": 500.0,
  "status": "CONFIRMED",
  "bookedAt": "2026-08-30T16:30:00"
}
```

---

## 🛠️ Tech Stack & Dependencies

- **Framework**: Spring Boot 4.0.3
- **ORM / Persistence**: Spring Data JPA, Hibernate
- **Database Driver**: MySQL Connector/J
- **Boilerplate Reduction**: Project Lombok
- **Build Tool**: Apache Maven
- **Frontend**: Vanilla HTML5, CSS3 (Flexbox & Grid), ES6 JavaScript

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

<div align="center">
  Developed by <a href="https://github.com/dipanshu-singh-tech"><b>Dipanshu Singh</b></a>
</div>
