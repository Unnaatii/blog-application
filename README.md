# Blog Application API

A RESTful Blog Application built using **Spring Boot**, providing APIs to manage blog posts, categories, and users.  
This project follows clean architecture principles and is designed for scalability and real-world backend use cases.

---

## 🚀 Features

- Create, update, delete blog posts
- Categorize posts
- Fetch posts with pagination and sorting
- RESTful API design
- Centralized exception handling
- Input validation
- Clean layered architecture

---

## 🛠 Tech Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven
- MySQL / H2
- Postman

---

## 📂 Project Structure

Blog_App_Api
├── src/main/java
│ └── com.example.blog
│ ├── controller
│ ├── service
│ ├── repository
│ ├── entity
│ └── exception
├── src/main/resources
│ └── application.properties
├── pom.xml
└── README.md



---

## ⚙️ How to Run the Project

### Prerequisites
- Java 17+
- Maven
- Eclipse / IntelliJ

### Steps
```bash
git clone https://github.com/Unnaatii/blog-application.git
cd blog-application
mvn spring-boot:run

Application will start at:

http://localhost:8080




🔗 Sample API Endpoints

| Method | Endpoint          | Description    |
| ------ | ----------------- | -------------- |
| POST   | `/api/posts`      | Create a post  |
| GET    | `/api/posts`      | Get all posts  |
| GET    | `/api/posts/{id}` | Get post by ID |
| PUT    | `/api/posts/{id}` | Update post    |
| DELETE | `/api/posts/{id}` | Delete post    |





📌 Future Enhancements

JWT Authentication

Role-based access

Image upload

Swagger documentation

Comment system

