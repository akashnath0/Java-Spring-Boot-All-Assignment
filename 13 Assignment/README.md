# Book Library Management System (REST API)

## Problem Overview

Build a RESTful API for managing a library's book collection using
**Spring Boot**, **Spring Data JPA**, and the **H2 Database**. The
system should allow librarians to perform CRUD operations on books and
provide additional search and summary functionalities.

## Objective

Create a Java Spring Boot application that exposes RESTful endpoints for
managing books in a library.

## Entity Structure

### Book

  Field             Type      Description
  ----------------- --------- ------------------------------
  id                Long      Primary Key (Auto-generated)
  title             String    Title of the book
  author            String    Author of the book
  publication       String    Publication name
  publicationYear   Integer   Year of publication
  availableCopies   Integer   Number of available copies
  genre             Enum      Book category

### Genre Enum

-   `FICTION`
-   `SCIENCE_FICTION`
-   `NON_FICTION`
-   `FANTASY`

## Functional Requirements

1.  **POST `/api/books`** -- Add a new book.
2.  **GET `/api/books`** -- Get all books.
3.  **GET `/api/books/{id}`** -- Get a book by ID.
4.  **PUT `/api/books/{id}`** -- Update a book.
5.  **DELETE `/api/books/{id}`** -- Delete a book.
6.  **GET `/api/books/author/{authorName}`** -- Find books by author.
7.  **GET `/api/books/genre/{genre}`** -- Find books by genre.
8.  **GET `/api/books/publication/{publication}`** -- Find books by
    publication.
9.  **GET `/api/books/publication/{publication}/summary`** -- Return:
    -   Total number of books from the publication.
    -   Total available copies of those books.
10. **GET `/api/books/genre/{genre}/total`** -- Return total number of
    books in the genre.

### Example Summary Response

``` json
{
  "totalBooks": 3,
  "totalAvailableCopies": 35
}
```

## Technical Requirements

-   Java 17+
-   Spring Boot
-   Spring Web
-   Spring Data JPA
-   H2 Database
-   Maven

## Expected Endpoints

  Method   Endpoint
  -------- ------------------------------------------------
  POST     `/api/books`
  GET      `/api/books`
  GET      `/api/books/{id}`
  PUT      `/api/books/{id}`
  DELETE   `/api/books/{id}`
  GET      `/api/books/author/{authorName}`
  GET      `/api/books/genre/{genre}`
  GET      `/api/books/publication/{publication}`
  GET      `/api/books/publication/{publication}/summary`
  GET      `/api/books/genre/{genre}/total`

## Deliverables

-   Spring Boot project
-   Book entity
-   Genre enum
-   Repository
-   Service
-   Controller
-   H2 configuration
-   All endpoints implemented and tested
