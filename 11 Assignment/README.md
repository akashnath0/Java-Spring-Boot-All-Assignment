# Personal Finance Tracker (Transaction Management API)

## Problem Overview

Build a RESTful API for managing personal financial transactions using **Spring Boot**. The application will use an **in-memory List** to store transaction data, and the **Java Stream API** for data retrieval and filtering.

No database is required.

---

## Requirements

Implement the following REST API endpoints:

### Basic Endpoints

### 1. Get All Transactions

- **Method:** `GET`
- **Endpoint:** `/api/transactions`

Returns all transaction records.

---

### 2. Get Transaction by ID

- **Method:** `GET`
- **Endpoint:** `/api/transactions/{id}`

Returns the transaction with the specified ID.

---

### 3. Add a New Transaction

- **Method:** `POST`
- **Endpoint:** `/api/transactions`

Adds a new transaction to the in-memory list.

Example Request Body:

```json
{
  "id": 1,
  "title": "Salary",
  "amount": 50000,
  "type": "income"
}
```

---

### 4. Delete a Transaction

- **Method:** `DELETE`
- **Endpoint:** `/api/transactions/{id}`

Deletes the transaction with the specified ID.

---

## Advanced (Optional)

### Get Transactions by Type

- **Method:** `GET`
- **Endpoint:** `/api/transactions?type=income`

or

```
GET /api/transactions?type=expense
```

Returns only the transactions matching the given type.

---

## Transaction Model

Each transaction should contain the following fields:

| Field | Type | Description |
|--------|------|-------------|
| id | Integer | Unique transaction ID |
| title | String | Transaction title |
| amount | Double | Transaction amount |
| type | String | Transaction type (`income` or `expense`) |

---

## Constraints

- Use an **ArrayList** as the in-memory data store.
- Do **not** use any database.
- Implement the API using **Spring Boot**.
- Use the **Java Stream API** where appropriate.
- Return JSON responses.

---

## Expected Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/transactions` | Get all transactions |
| GET | `/api/transactions/{id}` | Get transaction by ID |
| POST | `/api/transactions` | Add a new transaction |
| DELETE | `/api/transactions/{id}` | Delete a transaction |
| GET *(Optional)* | `/api/transactions?type=income` | Filter transactions by type |

---

## Technologies

- Java
- Spring Boot
- REST API
- Java Collections (`ArrayList`)
- Java Stream API