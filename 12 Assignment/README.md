# Book Library Management System (REST API)

## Problem Overview

Build a RESTful API for managing a library's book collection using **Spring Boot**, **Spring Data JPA**, and the **H2 Database**. The system should allow librarians to perform CRUD operations on books and provide custom search functionalities using the **Java Stream API**.

---

## Objective

Create a Java Spring Boot application that exposes RESTful endpoints for managing books in a library system.

---

## Entity: Book

| Field | Type | Description |
|--------|------|-------------|
| id | Integer | Primary Key (Auto-generated) |
| title | String | Title of the book |
| author | String | Author of the book |
| publication | String | Publication name |
| publicationYear | Integer | Year the book was published |
| availableCopies | Integer | Number of available copies |
| genre | Enum | Book genre |

### Genre Enum

```java
FICTION,
SCIENCE_FICTION,
NON_FICTION,
FANTASY
```

---

## Functional Requirements

### 1. Add a New Book

**Endpoint**

```http
POST /api/books
```

**Description**

Adds a new book to the library.

---

### 2. Get All Books

**Endpoint**

```http
GET /api/books
```

**Description**

Returns all books available in the library.

---

### 3. Get Book by ID

**Endpoint**

```http
GET /api/books/{id}
```

**Description**

Returns a specific book using its ID.

---

### 4. Update Book Information

**Endpoint**

```http
PUT /api/books/{id}
```

**Description**

Updates the information of an existing book.

---

### 5. Delete a Book

**Endpoint**

```http
DELETE /api/books/{id}
```

**Description**

Removes a book from the library.

---

### 6. Find Books by Author (Java Stream API)

**Endpoint**

```http
GET /api/books/author/{authorName}
```

**Description**

Returns all books written by the specified author using the Java Stream API.

---

### 7. Find Books by Genre (Java Stream API)

**Endpoint**

```http
GET /api/books/genre/{genre}
```

**Description**

Returns all books that belong to the specified genre using the Java Stream API.

---

### 8. Find Books by Publication (Java Stream API)

**Endpoint**

```http
GET /api/books/publication/{publication}
```

**Description**

Returns all books published by the specified publication using the Java Stream API.

---

### 9. Publication Summary (Java Stream API)

**Endpoint**

```http
GET /api/books/publication/{publication}/summary
```

**Description**

Returns:

- Total number of books published by the specified publication.
- Total number of available copies of those books combined.

This functionality must be implemented using the Java Stream API.

---

## Technology Stack

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Lombok (Optional)

---

## Expected Project Structure

```
src
└── main
    ├── java
    │   └── dev
    │       └── akash
    │           └── assignment
    │               ├── Controller
    │               │   └── BookController.java
    │               ├── Entity
    │               │   ├── Book.java
    │               │   └── Genre.java
    │               ├── Repository
    │               │   └── BookRepository.java
    │               └── AssignmentApplication.java
    └── resources
        ├── application.properties
        └── data.sql (Optional)
```

---

## REST API Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/books` | Add a new book |
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book by ID |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |
| GET | `/api/books/author/{authorName}` | Find books by author |
| GET | `/api/books/genre/{genre}` | Find books by genre |
| GET | `/api/books/publication/{publication}` | Find books by publication |
| GET | `/api/books/publication/{publication}/summary` | Get publication summary |

---

## Notes

- Use **Spring Boot REST Controller** for implementing the APIs.
- Store data using the **H2 in-memory database**.
- Use **Spring Data JPA** for database operations.
- Implement the author, genre, publication, and publication summary endpoints using the **Java Stream API**.
- Return appropriate HTTP status codes (`200 OK`, `201 Created`, `404 Not Found`, etc.).
- Follow RESTful API design principles.
