# 🚀 My First Spring Boot REST API

## 📖 Overview

This project is my first Spring Boot assignment. The goal is to learn the fundamentals of Spring Boot by creating a simple REST API that responds to HTTP requests through a web browser.

Instead of printing output to the console, this application exposes multiple REST endpoints that return information as plain text or HTML.

---

## 🎯 Assignment Objective

Build a Spring Boot application using a `@RestController` that handles multiple web requests.

The application demonstrates:

- Creating a Spring Boot project
- Using Spring Web dependency
- Creating REST endpoints with `@GetMapping`
- Returning text/HTML responses
- Running a web application on **localhost:8080**

---

## 🛠️ Project Setup

| Property | Value |
|----------|-------|
| Project Type | Maven |
| Language | Java |
| JDK Version | 21 |
| Framework | Spring Boot |
| Dependency | Spring Web |
| IDE | IntelliJ IDEA |

---

## 📂 Project Structure

```
src
└── main
    └── java
        └── com.example.assignment
            ├── AssignmentApplication.java
            └── StudentController.java
```

---

## 🌐 REST API Endpoints

### 📌 `/info`

Displays:

- Full Name
- Course Name (Spring Boot Development)
- Date (Nov 29, 2010)
- Greeting Message

Example:

```
Full Name: Akash Nath
Course: Spring Boot Development
Date: Nov 29, 2010
Hello, fellow developers!
```

---

### 🎯 `/goal`

Displays your learning goal for this course.

Example:

```
My goal is to learn how to build production-ready APIs using Spring Boot.
```

---

### 📚 `/learning-summary`

Displays a short summary of Module 1.

Topics include:

- Java JDK installation
- IntelliJ IDEA setup
- Spring Initializr
- Spring Boot project structure
- Maven
- REST Controller
- @GetMapping

---

### ⭐ `/review`

Displays:

- Number of Java/Spring projects completed
- Review of the previous project
- Suggestions for improvement

---

## ▶️ Running the Application

### Clone the repository

```bash
git clone https://github.com/your-username/your-repository.git
```

### Open the project

Open the project using **IntelliJ IDEA**.

### Run the application

Run:

```
AssignmentApplication.java
```

The application will start on:

```
http://localhost:8080
```

---

## 🧪 Test the API

Open your browser and visit:

| Endpoint | URL |
|----------|-----|
| Info | http://localhost:8080/info |
| Goal | http://localhost:8080/goal |
| Learning Summary | http://localhost:8080/learning-summary |
| Review | http://localhost:8080/review |

---

## 💻 Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Maven
- IntelliJ IDEA

---

## 📸 Sample Output

```
Full Name: Akash Nath
Course: Spring Boot Development
Date: Nov 29, 2010
Hello, fellow developers!
```

---

## 📚 Learning Outcomes

After completing this assignment, I learned how to:

- Create a Spring Boot project
- Use Spring Initializr
- Build REST APIs
- Create controllers using `@RestController`
- Handle HTTP GET requests with `@GetMapping`
- Test APIs in a web browser

---

## 👨‍💻 Author

**Akash Nath**

Spring Boot Development Assignment
