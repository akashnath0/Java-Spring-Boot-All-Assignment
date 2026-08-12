# Secure Note-Taking Application (Spring Security Basic Auth)

## 1. Problem Overview
Your task is to build a Secure **Note-Taking Application** using Spring Boot and Spring Security. The application will enforce role-based access control (RBAC) via **HTTP Basic Authentication**.

The system must support two user roles: `USER` and `ADMIN`. Users will manage their private notes, while Administrators will have oversight and management capabilities across all notes in the system.

## 2. Core Requirements

### 2.1. Security and Authentication
* **Authentication Mechanism:** HTTP Basic Authentication using Spring Security.
* **User Management:** In-memory or database-backed user store supporting roles.
* **Roles:**
    * `USER`: Standard note-taking capabilities.
    * `ADMIN`: System oversight and management.

### 2.2. Data Model (Note Entity)

| Field | Type | Constraint | Description |
| :--- | :--- | :--- | :--- |
| `id` | Long | Primary Key, Auto-generated | Unique Note ID |
| `title` | String | Not Null | Title of the note |
| `content` | String | Not Null | Body of the note |
| `ownerUsername` | String | Not Null | Username of the note creator (for ownership check) |

### 2.3. Endpoints and Access Control
The following RESTful API endpoints must be implemented, with access restricted based on the user's role.

#### User Endpoints (`ROLE_USER` Access)
Users can perform full CRUD operations on notes they own.

| Method | Endpoint | Description | Required Role |
| :--- | :--- | :--- | :--- |
| POST | `/api/notes` | Create a new note (the owner is set to the authenticated user). | `USER` |
| GET | `/api/notes` | Get a list of *all notes* owned by the authenticated user. | `USER` |
| GET | `/api/notes/{id}` | Get a specific note by ID (only if owned by the user). | `USER` |
| PUT | `/api/notes/{id}` | Update a specific note by ID (only if owned by the user). | `USER` |
| DELETE | `/api/notes/{id}` | Delete a specific note by ID (only if owned by the user). | `USER` |

#### Administrator Endpoints (`ROLE_ADMIN` Access)
Administrators have global read and delete access.

| Method | Endpoint | Description | Required Role |
| :--- | :--- | :--- | :--- |
| GET | `/api/admin/notes` | Get a list of **all notes** in the system, including their IDs and owner. | `ADMIN` |
| DELETE | `/api/admin/notes/{id}` | Delete any note by ID, regardless of the owner. | `ADMIN` |

#### Public Endpoints (Registration)
These endpoints allow new users to be created with a specified role.

| Method | Endpoint | Description | Required Role |
| :--- | :--- | :--- | :--- |
| POST | `/api/auth/register/user` | Register a new user with `USER`. | Public |
| POST | `/api/auth/register/admin` | Register a new user with `ADMIN`. | Public |