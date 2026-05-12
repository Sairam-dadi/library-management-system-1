# 📚 Library Management System

A full-stack Library Management System built with **Spring Boot**, **MySQL**, and vanilla **HTML/CSS/JS**.

## Features
- Add, search, and delete books
- Register and manage members
- Issue and return books with due dates
- Auto fine calculation (₹5/day overdue)
- Overdue tracking dashboard
- Live stats dashboard

## Tech Stack
- **Backend:** Java 17, Spring Boot 3.2, Spring Data JPA
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript (served from Spring Boot static)

---

## Run Locally

### Prerequisites
- Java 17+
- Maven
- MySQL running locally

### Steps

1. Create the database:
```sql
CREATE DATABASE librarydb;
```

2. Update `src/main/resources/application.properties`:
```
spring.datasource.url=jdbc:mysql://localhost:3306/librarydb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

3. Run the app:
```bash
mvn spring-boot:run
```

4. Open browser: `http://localhost:8080`

---

## Deploy on Railway (Free)

1. Push this repo to GitHub
2. Go to [railway.app](https://railway.app) → New Project → Deploy from GitHub repo
3. Add a **MySQL** service inside Railway (click + → Database → MySQL)
4. Railway auto-injects these env vars — set them in your Spring Boot service:
   - `DATABASE_URL` → copy the MySQL URL from Railway (format: `jdbc:mysql://...`)
   - `DATABASE_USERNAME` → from Railway MySQL credentials
   - `DATABASE_PASSWORD` → from Railway MySQL credentials
5. Deploy — Railway builds with Maven automatically
6. Your app is live at the generated Railway URL

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/books` | Get all books |
| POST | `/api/books` | Add book |
| DELETE | `/api/books/{id}` | Delete book |
| GET | `/api/books/available` | Available books |
| GET | `/api/books/search?title=` | Search by title |
| GET | `/api/members` | Get all members |
| POST | `/api/members` | Add member |
| DELETE | `/api/members/{id}` | Delete member |
| POST | `/api/issue/issue` | Issue a book |
| POST | `/api/issue/return/{id}` | Return a book |
| GET | `/api/issue/issued` | All issued records |
| GET | `/api/issue/overdue` | Overdue records |

---

## Project Structure
```
src/main/java/com/library/
├── LibraryApplication.java
├── model/          Book, Member, IssueRecord
├── repository/     BookRepository, MemberRepository, IssueRecordRepository
├── service/        BookService, MemberService, IssueService
├── controller/     BookController, MemberController, IssueController
└── exception/      GlobalExceptionHandler
src/main/resources/
├── application.properties
└── static/index.html   ← Frontend
```

---

## Developer
**Dadi Sairam** | [github.com/jsairamdadi](https://github.com/jsairamdadi) | [linkedin.com/in/sairam-dadi](https://linkedin.com/in/sairam-dadi)
