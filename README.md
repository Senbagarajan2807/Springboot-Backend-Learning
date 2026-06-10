📚 Spring Boot CRUD API – Book Management

A simple Spring Boot REST API project demonstrating operations (Create,Update, Delete) using a Book entity. This project is built as a hands-on practice to understand how RESTful services work in backend development.

🚀 Tech Stack
Java
Spring Boot
Spring Web (REST API)
Maven
Postman (API Testing)
📂 Project Structure
src/main/java/com/springboot/first_springboot_app
│
├── BookController.java   # REST endpoints
├── BookData.java         # Model class
└── FirstSpringbootAppApplication.java  # Main class

src/main/resources
└── application.properties
⚙️ Features
Create a new book
Update existing book
Delete a book by ID
RESTful API design
JSON request/response handling
🔗 API Endpoints
➤ Create Book
<img width="1919" height="959" alt="Screenshot 2026-06-10 094549" src="https://github.com/user-attachments/assets/118956d5-f97f-4182-973c-55d3c5226f86" />

POST /bookApi/createBook

{
  "bookId": 102,
  "bookName": "Lord Shiva"
}

Response:

Data received: Lord Shiva102
➤ Update Book

PUT /bookApi/updateBook/{id}

{
  "bookId": 101,
  "bookName": "Lord Ayyappa"
}

Response:

{
  "bookId": 101,
  "bookName": "Lord Ayyappa"
}
➤ Delete Book

DELETE /bookApi/deleteBook/{id}

Response:

BookData Deleted
🧪 API Testing (Postman)
POST Request
4
PUT Request
DELETE Request
🧠 Learning Outcomes
Understanding REST API design
Difference between HTTP methods (POST, PUT, DELETE)
Handling JSON requests in Spring Boot
Basic controller-layer implementation
▶️ How to Run
Clone the repository
Open in IDE (IntelliJ / Eclipse)
Run FirstSpringbootAppApplication.java

Server starts at:

http://localhost:8081
Test APIs using Postman
📌 Future Improvements
Add Service Layer (best practice architecture)
Connect with Database (MySQL/PostgreSQL)
Add Exception Handling
Implement Validation
Add Swagger Documentation
💡 Note

This is a beginner-level project focused on core backend fundamentals. It can be extended into a production-ready application by adding layers and database integration.
