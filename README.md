## 📚 Student-Course Management System
A simple and scalable backend application to manage Students, Courses, and Enrollments using Spring Boot, REST APIs, and JPA/Hibernate.
## 🔍 Description
What this project does:
This system allows institutes to manage students, courses, trainers, batches, payments, and student enrollments in a clean REST-API architecture.
It includes CRUD operations, student-course mapping, error handling, and layered design (Controller → Service → Repository).
## ✨ Features
-	Add, update, delete & get Students
-	Add, update, delete & get Courses
-	Enroll student into a course
-	Get student’s enrolled courses
-	Global exception handling
-	Spring Boot REST API responses (JSON)
-	JPA/Hibernate entity relationships
-	MySQL database integration
## 🏗️ Tech Stack
```
| Layer             | Technology                            |
| ----------------- | --------------------------------------|
| Backend           | Java 17+, Spring Boot                 |
| Database          | MySQL + Spring Data JPA               |
| API               | REST (JSON)                           |
| Build Tool        | Maven                                 |
| Validation        | Jakarta Validation (JSR-380)          |
| Exception Layer   | Global Exception Handler              |
```
## 📦 Dependencies
### Core Spring Boot
-	spring-boot-starter-web
-	spring-boot-starter-data-jpa
-	spring-boot-starter-validation
### Database
-	MySQL Connector/J
### Tools
- Lombok (model + constructor + getter/setter)
## 🔧 How It Works Internally
1. Client sends request → Controller layer  
2. Controller calls → Service layer  
3. Service performs logic → Repository layer  
4. Repository runs SQL using JPA  
5. Results returned back as JSON  
## 📁 Project Structure
```
InstituteCourse-StudentManagementSystem/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/codegnan/
│   │   │       ├── InstituteCourseStudentManagementSystemApplication.java   # Main Spring Boot app
│   │   │
│   │   │       ├── controller/          # All REST Controllers
│   │   │       │   ├── StudentController.java
│   │   │       │   ├── CourseController.java
│   │   │       │   └── EnrollmentController.java
│   │   │
│   │   │       ├── exception/           # Centralized error handling
│   │   │       │   ├── GlobalExceptionHandler.java
│   │   │       │   └── ResourceNotFoundException.java
│   │   │
│   │   │       ├── model/               # JPA Entity classes
│   │   │       │   ├── Course.java
│   │   │       │   ├── Enrollment.java
│   │   │       │   └── Student.java
│   │   │
│   │   │       ├── repository/          # Spring Data JPA Repositories
│   │   │       │   ├── CourseRepository.java
│   │   │       │   ├── EnrollmentRepository.java
│   │   │       │   └── StudentRepository.java
│   │   │
│   │   │       └── service/             # Service Interfaces + Implementations
│   │   │           ├── CourseService.java
│   │   │           ├── CourseServiceImpl.java
│   │   │           ├── EnrollmentService.java
│   │   │           ├── EnrollmentServiceImpl.java
│   │   │           ├── StudentService.java
│   │   │           └── StudentServiceImpl.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties   # DB/JPA configuration
│   │
│   └── test/java/
│       └── (unit tests if any)                 
│
└── pom.xml                 # Maven dependencies & build config
```

## ⚙️ Setup & Installation
### 1️⃣ Clone the project
```
git clone https://github.com/yourname/Student-Course-Management.git
cd Student-Course-Management
```
### 2️⃣ Configure Database
In `application.properties`:
```
spring.datasource.url=jdbc:mysql://localhost:3306/institute_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```
### 3️⃣ Build & Run
```
mvn clean install
mvn spring-boot:run
```
## 🌐 API Endpoints
### Student API
```
POST   /students        # Create student
GET    /students        # List all
GET    /students/{id}   # Get one
PUT    /students/{id}   # Update
DELETE /students/{id}   # Delete
```
### Course API
```
POST   /courses
GET    /courses
GET    /courses/{id}
PUT    /courses/{id}
DELETE /courses/{id}
```
### Enrollment API
```
POST   /enroll?studentId=X&courseId=Y
GET    /enroll/student/{id}   # Get student's courses
```
## 🧪 Sample API Request
### Create Student
```
POST /students
{
  "fullName": "John Doe",
  "email": "john@gmail.com",
  "mobile": "9876543210",
  "address": "Hyderabad"
}
```
### Enroll Student
```
POST /enroll?studentId=1&courseId=3
```
## 🚀 Future Enhancements
- Add Trainer & Batch modules
- Add Payment module with invoice generation
- Add JWT security (Login/Register)
- Add Pagination & Sorting for Students/Courses
- Add UI using React or Angular
