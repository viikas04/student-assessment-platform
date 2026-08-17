# Student Assessment Platform

A web-based platform supporting quiz management and automated evaluation workflows for students.

## Features

- Question management — create, update, and organize quiz questions
- Submission handling — students submit answers via REST APIs
- Automated result processing and evaluation
- CORS-enabled frontend-backend communication for seamless client-server interaction
- API functionality validated through Postman-based test collections

## Tech Stack

- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **Frontend:** HTML, JavaScript

## How to Run

### Prerequisites

- Java 17+ (or your project's configured JDK version)
- Maven
- MySQL running locally

### 1. Clone the repository

```
git clone https://github.com/viikas04/student-assessment-platform.git
cd student-assessment-platform
```

### 2. Configure your database connection

Edit `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Build and run

```
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

## Author

Vikas C Sidenur
