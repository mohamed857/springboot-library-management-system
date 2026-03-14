# Library Management System (Spring Boot)

A simple RESTful API for managing authors and books using Spring Boot.

## Features

- Add Author
- Get Author by ID
- Get Author by Name
- Add Book
- Get Books by Author
- Get Books by Publish Year
- Delete Author
- Delete Book

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- REST API

## API Endpoints

### Author

POST /library/authors  
GET /library/authors/{id}  
GET /library/authors  
DELETE /library/authors/{id}

### Book

POST /library/books  
GET /library/books/{id}  
GET /library/books  
GET /library/books/author/{authorId}  
DELETE /library/books/{id}

## Run Project

```bash
mvn spring-boot:run