# Micro Habit Tracker with Mood Tagging

A Spring Boot REST API for tracking daily micro habits with mood tags and notes.

## What has been implemented so far

### 1) Project setup
- Spring Boot 3.5.13
- Java 17
- Maven wrapper support
- Dependencies added and configured:
  - Spring Web
  - Spring Data JPA
  - H2 Database
  - Lombok
  - Spring Boot Test

### 2) Configuration
- Application name set to habittracker
- H2 in-memory datasource configured:
  - URL: jdbc:h2:mem:habitdb
  - Driver: org.h2.Driver
  - Username: sa
- JPA and Hibernate configured:
  - Dialect: org.hibernate.dialect.H2Dialect
  - DDL mode: update
  - SQL logging: enabled
- H2 console enabled at /h2-console

File: src/main/resources/application.properties

### 3) Domain entity
Created HabitEntry entity with:
- id (Long, primary key, auto-generated)
- name (String, not null)
- date (LocalDate)
- mood (String)
- note (String)

Lombok annotations used:
- Data
- NoArgsConstructor
- AllArgsConstructor

File: src/main/java/com/example/habittracker/entity/HabitEntry.java

### 4) Repository layer
Created HabitRepository:
- Extends JpaRepository<HabitEntry, Long>

File: src/main/java/com/example/habittracker/repository/HabitRepository.java

### 5) Service layer
Created HabitService with CRUD methods:
- createHabit(HabitEntry habit)
- getAllHabits()
- getHabitById(Long id)
- updateHabit(Long id, HabitEntry updatedHabit)
- deleteHabit(Long id)

Not found scenarios are handled using RuntimeException with clear messages.

File: src/main/java/com/example/habittracker/service/HabitService.java

### 6) Controller layer
Created HabitController with base mapping: /api/habits

Endpoints:
- POST /api/habits
- GET /api/habits
- GET /api/habits/{id}
- PUT /api/habits/{id}
- DELETE /api/habits/{id}

ResponseEntity is used for proper HTTP responses:
- 201 Created for POST
- 200 OK for GET and PUT
- 204 No Content for DELETE

File: src/main/java/com/example/habittracker/controller/HabitController.java

### 7) Root endpoint
Created HomeController to avoid 404 on root path.
- GET / returns API info and useful paths.

File: src/main/java/com/example/habittracker/controller/HomeController.java

### 8) Global CORS configuration
Created CorsConfig using WebMvcConfigurer and addCorsMappings:
- Allows all origins
- Allows methods: GET, POST, PUT, DELETE
- Allows all headers

File: src/main/java/com/example/habittracker/config/CorsConfig.java

### 9) Global exception handling
Created GlobalExceptionHandler using RestControllerAdvice:
- Habit not found runtime errors return 404 with JSON error message
- Other runtime errors return 400 with JSON error message

File: src/main/java/com/example/habittracker/config/GlobalExceptionHandler.java

### 10) Validation status
- Maven tests executed successfully:
  - BUILD SUCCESS
  - Context load test passed

## Current package structure

src/main/java/com/example/habittracker
- HabittrackerApplication.java
- config/
  - CorsConfig.java
  - GlobalExceptionHandler.java
- controller/
  - HabitController.java
  - HomeController.java
- entity/
  - HabitEntry.java
- repository/
  - HabitRepository.java
- service/
  - HabitService.java

## How to run

Option 1 (recommended on this project):
- Windows: .\mvnw.cmd spring-boot:run

Option 2:
- mvn spring-boot:run

App default URL:
- http://localhost:8080

Useful URLs:
- API root: http://localhost:8080/
- Habits API: http://localhost:8080/api/habits
- H2 Console: http://localhost:8080/h2-console

H2 console login values:
- JDBC URL: jdbc:h2:mem:habitdb
- User Name: sa
- Password: (leave empty)

## Postman quick requests

### Create habit
Method: POST
URL: http://localhost:8080/api/habits
Body:
{
  "name": "Drink Water",
  "date": "2026-04-07",
  "mood": "HAPPY",
  "note": "Completed 8 glasses"
}

Expected: 201 Created

### Get all habits
Method: GET
URL: http://localhost:8080/api/habits

Expected: 200 OK with array of habits

### Get habit by id
Method: GET
URL: http://localhost:8080/api/habits/1

Expected: 200 OK with one habit or 404 if not found

### Update habit
Method: PUT
URL: http://localhost:8080/api/habits/1
Body:
{
  "name": "Morning Walk + Stretch",
  "date": "2026-04-07",
  "mood": "RELAXED",
  "note": "25 minutes total"
}

Expected: 200 OK

### Delete habit
Method: DELETE
URL: http://localhost:8080/api/habits/1

Expected: 204 No Content

## Notes
- This project currently uses an in-memory database, so data resets when the app stops.
- If you want persistent data next, switch to file-based H2 or MySQL/PostgreSQL.
