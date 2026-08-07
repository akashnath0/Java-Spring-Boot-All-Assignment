# Product Inventory Management System (REST API)

## Problem Overview

Build a RESTful API using **Spring Boot**, **Spring Data JPA**, **H2 Database**, **Jakarta Validation**, and **SpringDoc OpenAPI (Swagger)** to manage a product inventory.

The application should allow users to perform CRUD (Create, Read, Update, Delete) operations on products while ensuring proper validation, exception handling, logging, and business rules.

---

# Objective

Develop a Spring Boot REST API that:

- Manages product inventory.
- Stores product information in an H2 database.
- Validates incoming request data.
- Uses custom exceptions for business rules.
- Implements centralized exception handling.
- Logs all important application events.
- Generates API documentation using Swagger.

---

# Technologies

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Jakarta Validation
- SpringDoc OpenAPI (Swagger)

---

# Product Entity

| Field | Type | Constraints |
|--------|------|-------------|
| id | Long | Primary Key, Auto Generated |
| name | String | Must not be blank |
| description | String | Optional, Maximum 500 characters |
| sku | String | Must not be blank, Unique |
| price | Double | Must not be null, Positive |
| quantity | Integer | Must not be null, Minimum 0 |
| status | Enum | ACTIVE, INACTIVE, DISCONTINUED |

---

# Product Status

```java
ACTIVE
INACTIVE
DISCONTINUED
```

---

# Business Rules

## SKU Format

The SKU must follow this format:

```text
SKU-XXXXXXXX
```

Where:

- Starts with `SKU-`
- Followed by exactly **8 alphanumeric characters**

### Valid Examples

```text
SKU-A1B2C3D4
SKU-1234ABCD
SKU-Z9Y8X7W6
```

### Invalid Examples

```text
ABC12345
SKU-123
SKU-ABCDEFGHIJK
```

---

# Additional Rules

- SKU must be unique.
- SKU cannot be changed after product creation.
- Product ID must exist before update or delete.
- Validation errors should return meaningful messages.

---

# REST API Endpoints

## Create Product

**Method**

```http
POST
```

**URL**

```text
/api/products
```

---

## Get All Products

**Method**

```http
GET
```

**URL**

```text
/api/products
```

---

## Get Product By ID

**Method**

```http
GET
```

**URL**

```text
/api/products/{id}
```

---

## Update Product

**Method**

```http
PUT
```

**URL**

```text
/api/products/{id}
```

---

## Delete Product

**Method**

```http
DELETE
```

**URL**

```text
/api/products/{id}
```

---

# Validation Rules

| Field | Validation |
|--------|------------|
| name | Must not be blank |
| description | Maximum 500 characters |
| sku | Must not be blank |
| price | Positive value |
| quantity | Zero or greater |
| status | Must not be null |

---

# Custom Exceptions

Implement the following custom exceptions:

- ProductNotFoundException
- InvalidSkuFormatException
- SkuAlreadyExistsException

---

# Exception Handling

Use a Global Exception Handler.

## Handle

- MethodArgumentNotValidException → **400 Bad Request**
- ProductNotFoundException → **404 Not Found**
- InvalidSkuFormatException → **400 Bad Request**
- SkuAlreadyExistsException → **409 Conflict**

---

# Logging Requirements

Use Lombok's `@Slf4j`.

## DEBUG

Log incoming requests.

Example:

```java
log.debug("Received request to create product: {}", product);
```

---

## INFO

Log successful operations.

Example:

```java
log.info("Product created with ID: {} and SKU: {}", product.getId(), product.getSku());
```

---

## WARN

Log client-related issues.

Example:

```java
log.warn("Product not found with ID: {}", id);
```

---

## ERROR

Log exceptions before returning responses.

Example:

```java
log.error("Validation failed: {}", exception.getMessage());
```

---

# Sample Request

```json
{
  "name": "Dell Inspiron 15",
  "description": "15.6 inch Intel Core i5 Laptop",
  "sku": "SKU-A1B2C3D4",
  "price": 65000.00,
  "quantity": 15,
  "status": "ACTIVE"
}
```

---

# Sample Success Response

```json
{
  "id": 1,
  "name": "Dell Inspiron 15",
  "description": "15.6 inch Intel Core i5 Laptop",
  "sku": "SKU-A1B2C3D4",
  "price": 65000.00,
  "quantity": 15,
  "status": "ACTIVE"
}
```

---

# Sample Validation Error

```json
{
  "message": "Product name cannot be blank.",
  "status": 400
}
```

---

# Sample Product Not Found

```json
{
  "message": "Product not found with ID: 10",
  "status": 404
}
```

---

# Sample Duplicate SKU

```json
{
  "message": "SKU already exists.",
  "status": 409
}
```

---

# Project Structure

```text
product_inventory
│
├── Controller
│   └── ProductController.java
│
├── Entity
│   ├── Product.java
│   └── ProductStatus.java
│
├── Repository
│   └── ProductRepository.java
│
├── Service
│   └── ProductService.java
│
├── Exception
│   ├── ExceptionResponse.java
│   ├── GlobalExceptionHandler.java
│   ├── ProductNotFoundException.java
│   ├── InvalidSkuFormatException.java
│   └── SkuAlreadyExistsException.java
│
├── ProductInventoryApplication.java
│
├── application.properties
│
└── pom.xml
```

---

# Expected Outcome

After completing this project, the application should:

- Perform complete CRUD operations.
- Validate all incoming requests.
- Enforce SKU format and uniqueness.
- Prevent SKU modification after creation.
- Return meaningful JSON error responses.
- Log application activity using SLF4J.
- Store data in an H2 database.
- Provide interactive API documentation using Swagger.