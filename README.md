# Task Management API

A simple RESTful Task Management API built with **Java 21** and **Spring Boot 3**, following **Domain-Driven Design (DDD)** principles with a clean layered architecture.

The application provides CRUD operations for managing tasks and uses an **in-memory `ConcurrentHashMap` repository** for persistence, making it lightweight and easy to run without any external database.

---

## Features

* Create a task
* Retrieve a task by ID
* List all tasks
* Update an existing task
* Delete a task
* Request validation
* Global exception handling
* Layered architecture following DDD principles
* Unit tests for Service and Controller layers

---

## Tech Stack

* Java 21
* Spring Boot 3
* Spring Web
* Maven
* JUnit 5
* Mockito
* ConcurrentHashMap (In-Memory Repository)

---

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com/lalit/task_management
│   │       ├── TaskManagementApplication.java
│   │       ├── config
│   │       ├── controller
│   │       │   └── TaskController.java
│   │       ├── domain
│   │       │   ├── model
│   │       │   │   ├── Task.java
│   │       │   │   └── TaskStatus.java
│   │       │   └── repository
│   │       │       └── TaskRepository.java
│   │       ├── dto
│   │       │   ├── CreateTaskRequest.java
│   │       │   ├── UpdateTaskRequest.java
│   │       │   ├── TaskResponse.java
│   │       │   └── TaskMapper.java
│   │       ├── exception
│   │       │   ├── GlobalExceptionHandler.java
│   │       │   └── TaskNotFoundException.java
│   │       ├── infrastructure
│   │       │   └── repository
│   │       │       └── InMemoryTaskRepository.java
│   │       └── service
│   │           └── TaskService.java
│   └── resources
│       └── application.properties
└── test
    └── java
        └── com/lalit/task_management
            ├── TaskManagementApplicationTests.java
            ├── controller
            │   └── TaskControllerTest.java
            └── service
                └── TaskServiceTest.java
```

---

## Getting Started

### Prerequisites

* Java 21+
* Maven 3.9+

---

### Clone the Repository

```bash
git clone https://github.com/<your-username>/task-management.git
cd task-management
```

---

### Build the Project

```bash
./mvnw clean install
```

or

```bash
mvn clean install
```

---

### Run the Application

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

The application starts on:

```
http://localhost:8080
```

---

### Run Tests

```bash
./mvnw test
```

or

```bash
mvn test
```

---

# API Endpoints

## Create Task

**POST** `/tasks`

### Request

```bash
curl --location 'http://localhost:8080/tasks' \
--header 'Content-Type: application/json' \
--data '{
  "title": "Learn Spring Boot",
  "description": "Complete the assignment"
}'
```

### Response

```json
{
  "id": "9ae4cfb5-7d26-49c7-b0e0-34aef0d0e785",
  "title": "Learn Spring Boot",
  "description": "Complete the assignment",
  "status": "TODO",
  "createdAt": "2026-07-19T18:28:16.350802",
  "updatedAt": "2026-07-19T18:28:16.350857"
}
```

---

## Get Task By ID

**GET** `/tasks/{id}`

### Request

```bash
curl --location 'http://localhost:8080/tasks/0e861462-b51d-4c01-9629-1c578c4def1c'
```

### Response

```json
{
  "id": "0e861462-b51d-4c01-9629-1c578c4def1c",
  "title": "Learn Spring Boot Updated",
  "description": "Assignment completed",
  "status": "COMPLETED",
  "createdAt": "2026-07-19T18:28:15.474896",
  "updatedAt": "2026-07-19T18:31:23.718703"
}
```

---

## Get All Tasks

**GET** `/tasks`

### Request

```bash
curl --location 'http://localhost:8080/tasks'
```

### Response

```json
[
  {
    "id": "7b38ae9a-c9f6-4c39-b186-c0cfeb7c17ec",
    "title": "Learn Spring Boot",
    "description": "Complete the assignment",
    "status": "TODO",
    "createdAt": "2026-07-19T18:28:03.566468",
    "updatedAt": "2026-07-19T18:28:03.566490"
  },
  {
    "id": "0e861462-b51d-4c01-9629-1c578c4def1c",
    "title": "Learn Spring Boot Updated",
    "description": "Assignment completed",
    "status": "COMPLETED",
    "createdAt": "2026-07-19T18:28:15.474896",
    "updatedAt": "2026-07-19T18:31:23.718703"
  }
]
```

---

## Update Task

**PUT** `/tasks/{id}`

### Request

```bash
curl --location --request PUT 'http://localhost:8080/tasks/0e861462-b51d-4c01-9629-1c578c4def1c' \
--header 'Content-Type: application/json' \
--data '{
  "title": "Learn Spring Boot Updated",
  "description": "Assignment completed",
  "status": "COMPLETED"
}'
```

### Response

```json
{
  "id": "0e861462-b51d-4c01-9629-1c578c4def1c",
  "title": "Learn Spring Boot Updated",
  "description": "Assignment completed",
  "status": "COMPLETED",
  "createdAt": "2026-07-19T18:28:15.474896",
  "updatedAt": "2026-07-19T18:31:23.718703"
}
```

---

## Delete Task

**DELETE** `/tasks/{id}`

### Request

```bash
curl --location --request DELETE 'http://localhost:8080/tasks/d199e67a-2b88-485b-a2af-d89ba4e6a4e4'
```

### Response

```
HTTP 204 No Content
```

---

# Design Decisions

* Followed a layered architecture inspired by Domain-Driven Design (DDD).
* Separated responsibilities into Controller, Service, Domain, DTO, Repository, and Infrastructure layers.
* Introduced DTOs to decouple the API contract from the domain model.
* Used a `TaskRepository` interface to keep the service layer independent of the persistence implementation.
* Implemented an `InMemoryTaskRepository` backed by `ConcurrentHashMap` instead of a database to keep the project lightweight and aligned with the assignment requirements.
* Used constructor-based dependency injection for better testability.
* Implemented centralized exception handling using `@ControllerAdvice`.
* Added unit tests for the Controller and Service layers using JUnit 5 and Mockito.

---

# Future Improvements

* Replace the in-memory repository with a persistent database (H2/PostgreSQL/MySQL).
* Add pagination and filtering for task listing.
* Introduce OpenAPI (Swagger) documentation.
* Add Docker support.
* Add integration tests using MockMvc and H2.
* Implement authentication and authorization.

---

# AI Assistance

This project was developed with assistance from ChatGPT for discussing architecture, design decisions, and implementation approaches.

**Conversation Link:**

```
https://chatgpt.com/share/6a5cd702-c658-83ee-bc5a-6ea967fdfc51
```

---

## Author

**Lalit Gupta**
