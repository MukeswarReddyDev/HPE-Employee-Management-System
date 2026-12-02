# HPE-Employee-Management-System
# 🚀 HPE Employee Management System

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.10-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build%20Success-blue)
![Tests](https://img.shields.io/badge/Tests-21%20Passed-brightgreen)
![REST API](https://img.shields.io/badge/API-RESTful-blue)
![Status](https://img.shields.io/badge/Status-Completed-success)

## 📌 Project Overview

An Employee Management REST API developed as part of the
**Hewlett Packard Enterprise (HPE) – Software Engineering
Job Simulation through Forage**.

This project demonstrates Java backend development,
RESTful web services, layered architecture, JSON data
handling, CRUD operations and automated software testing
using Spring Boot.

The application allows users to retrieve, add, update
and delete employee records through HTTP requests.

---

## 🎯 Job Simulation Objectives

- Write a proposal for a RESTful web service to manage
  a list of employees.
- Build a web server application using Java Spring Boot.
- Accept and respond to HTTP requests.
- Implement JSON data upload functionality.
- Develop and execute unit tests to assess application
  functionality.

---

## ✨ Key Features

- Employee Management System
- RESTful API development
- Complete CRUD operations
- JSON request and response handling
- Layered application architecture
- Constructor-based dependency injection
- In-memory employee data management
- Appropriate HTTP status codes
- Employee not-found handling
- Automated unit testing
- REST API testing using Postman
- Executable JAR packaging using Maven

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java 17 | Backend programming |
| Spring Boot 4.0.10 | Application framework |
| Spring MVC | REST API development |
| Maven | Dependency and build management |
| JSON | Data exchange format |
| Postman | Manual API testing |
| JUnit | Unit testing |
| Mockito | Dependency mocking |
| MockMvc | HTTP request and response testing |
| Eclipse IDE | Development environment |
| GitHub | Source code management |

---

## 🏗️ System Architecture

The application follows a layered architecture to
maintain separation of concerns, readability and
testability.

```mermaid
flowchart TD
    A[Client / Postman] -->|HTTP Request| B[Controller Layer]
    B --> C[Service Interface]
    C --> D[Service Implementation]
    D --> E[Employee Manager]
    E --> F[In-Memory Employee List]
    F --> E
    E --> D
    D --> B
    B -->|JSON Response| A
```

### Layer Responsibilities

| Layer | Responsibility |
|-------|----------------|
| Controller | Handles HTTP requests and responses |
| Service | Defines business operation contracts |
| ServiceImpl | Implements service operations |
| Manager | Manages employee records |
| Model | Represents employee data |
| Test | Verifies application functionality |

---

## 📂 Project Structure

```text
HPE-Employee-Management-System/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/hpe/
│   │   │       ├── controller/
│   │   │       │   └── EmployeeController.java
│   │   │       ├── service/
│   │   │       │   └── EmployeeService.java
│   │   │       ├── serviceImpl/
│   │   │       │   └── EmployeeServiceImpl.java
│   │   │       ├── manager/
│   │   │       │   └── EmployeeManager.java
│   │   │       ├── model/
│   │   │       │   ├── Employee.java
│   │   │       │   └── Employees.java
│   │   │       └── RestServiceApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── com/hpe/
│               ├── controller/
│               │   └── EmployeeControllerTest.java
│               ├── manager/
│               │   └── EmployeeManagerTest.java
│               ├── model/
│               │   └── EmployeeTest.java
│               ├── serviceImpl/
│               │   └── EmployeeServiceImplTest.java
│               └── RestServiceApplicationTests.java
│
├── pom.xml
├── .gitignore
└── README.md
```

---

## 📡 REST API Endpoints

### Base URL

```text
http://localhost:8080
```

| HTTP Method | Endpoint | Description | Status |
|-------------|----------|-------------|--------|
| GET | /employees | Retrieve all employees | 200 OK |
| POST | /employees | Add a new employee | 201 Created |
| PUT | /employees/{id} | Update an employee | 200 OK |
| DELETE | /employees/{id} | Delete an employee | 204 No Content |
| PUT | /employees/{id} | Employee not found | 404 Not Found |
| DELETE | /employees/{id} | Employee not found | 404 Not Found |

---

## 📋 Employee Data Model

| Field | Data Type | Description |
|-------|-----------|-------------|
| employee_id | String | Employee identifier |
| first_name | String | Employee first name |
| last_name | String | Employee last name |
| email | String | Employee email address |
| title | String | Employee job title |

---

## 🔍 API Request and Response Examples

### 1. GET – Retrieve All Employees

**Request**

```http
GET /employees
```

**Response: 200 OK**

Example response containing one employee:

```json
{
    "employeeList": [
        {
            "employee_id": "101",
            "first_name": "John",
            "last_name": "Doe",
            "email": "john@example.com",
            "title": "Software Engineer"
        }
    ]
}
```

### 2. POST – Add a New Employee

**Request**

```http
POST /employees
Content-Type: application/json
```

**Request Body**

```json
{
    "employee_id": "106",
    "first_name": "Sai",
    "last_name": "Reddy",
    "email": "sai@example.com",
    "title": "Backend Developer"
}
```

**Response: 201 Created**

```json
{
    "employee_id": "106",
    "first_name": "Sai",
    "last_name": "Reddy",
    "email": "sai@example.com",
    "title": "Backend Developer"
}
```

### 3. PUT – Update an Existing Employee

**Request**

```http
PUT /employees/106
Content-Type: application/json
```

**Request Body**

```json
{
    "first_name": "Sai",
    "last_name": "Reddy",
    "email": "sai@example.com",
    "title": "Senior Backend Developer"
}
```

**Response: 200 OK**

```json
{
    "employee_id": "106",
    "first_name": "Sai",
    "last_name": "Reddy",
    "email": "sai@example.com",
    "title": "Senior Backend Developer"
}
```

### 4. DELETE – Delete an Employee

**Request**

```http
DELETE /employees/106
```

**Response**

```text
204 No Content
```

### 5. Employee Not Found

**Request**

```http
DELETE /employees/999
```

**Response**

```text
404 Not Found
```

---

## 🧪 Unit Testing

The application includes automated tests using
JUnit, Mockito and MockMvc.

Testing was implemented across the model, manager,
service and controller layers, along with a Spring Boot
application context test.

### Test Coverage

| Test Class | Tests | Passed | Failed |
|------------|-------|--------|--------|
| EmployeeTest | 2 | 2 | 0 |
| EmployeeManagerTest | 6 | 6 | 0 |
| EmployeeServiceImplTest | 6 | 6 | 0 |
| EmployeeControllerTest | 6 | 6 | 0 |
| RestServiceApplicationTests | 1 | 1 | 0 |
| **Total** | **21** | **21** | **0** |

### Testing Scenarios

- Employee constructor validation
- Employee getters and setters
- Retrieving employee records
- Adding new employees
- Updating existing employees
- Deleting existing employees
- Updating non-existing employees
- Deleting non-existing employees
- Service dependency interactions
- HTTP status code verification
- JSON response validation
- Spring Boot application context initialization

### Testing Architecture

```mermaid
flowchart TD
    A[JUnit Testing] --> B[Model Tests]
    A --> C[Manager Tests]
    A --> D[Service Tests]
    A --> E[Controller Tests]
    A --> F[Application Context Test]
    D --> G[Mockito]
    E --> G
    E --> H[MockMvc]
    B --> I[21 Tests Passed]
    C --> I
    D --> I
    E --> I
    F --> I
```

### Final Maven Build Results

```text
[INFO] Tests run: 21
[INFO] Failures: 0
[INFO] Errors: 0
[INFO] Skipped: 0

[INFO] BUILD SUCCESS

[INFO] Total time: 18.909 s
```

**Test Pass Rate: 100%**

All 21 planned test cases passed successfully.

---

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 17 or later
- Apache Maven
- Eclipse IDE or IntelliJ IDEA
- Postman
- Git (optional for ZIP-based installation)

### Step 1: Get the Project

Download the repository using:

**Code → Download ZIP**

Extract the downloaded ZIP file.

Alternatively, clone the repository using its Git URL.

### Step 2: Import into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Select Maven → Existing Maven Projects.
4. Browse to the extracted project folder.
5. Select pom.xml.
6. Click Finish.
7. Allow Maven to download the required dependencies.

### Step 3: Build the Application

Right-click the project and select:

```text
Run As → Maven build...
```

Enter the following Maven goal:

```text
clean package
```

Make sure Skip Tests is unchecked.

Alternatively, use the terminal:

```bash
mvn clean package
```

### Step 4: Run the Application

Right-click RestServiceApplication.java and select:

```text
Run As → Java Application
```

Alternatively, run the generated executable JAR:

```bash
java -jar target/hpe-employee-management-0.0.1-SNAPSHOT.jar
```

### Step 5: Access the Application

```text
http://localhost:8080/employees
```

Use Postman to test the GET, POST, PUT and DELETE
endpoints.

---

## 📦 Build and Packaging

The application is packaged as an executable Spring
Boot JAR using Maven.

Generated artifact:

```text
target/hpe-employee-management-0.0.1-SNAPSHOT.jar
```

The generated JAR contains the application and its
required runtime dependencies.

---

## 📚 Learning Outcomes

Through this project, I gained practical experience in:

- Java backend application development
- RESTful web service design
- Spring Boot and Spring MVC
- HTTP methods and status codes
- JSON serialization and deserialization
- Dependency injection
- Layered application architecture
- Business logic implementation
- API testing using Postman
- Unit testing using JUnit
- Mocking dependencies using Mockito
- Controller testing using MockMvc
- Maven dependency and build management
- Debugging and problem-solving

---

## 🏅 Certification

**Hewlett Packard Enterprise (HPE)**

**Software Engineering Job Simulation**

| Credential Detail | Information |
|-------------------|-------------|
| Organization | Hewlett Packard Enterprise (HPE) |
| Platform | Forage |
| Certification | Software Engineering Job Simulation |
| Completion Date | December 2, 2026 |
| Credential ID | 6b0e9ec92884e18f8a853923 |
| Status | Successfully Completed |

### 🔗 Credential Verification

[View and Verify Certificate](https://www.theforage.com/completion-certificates/fgHAi6dLhpRsGKyyN/da2T3WZCbMAJD7bNB_fgHAi6dLhpRsGKyyN_6b0e9d69e237a4cc5f442cb8_1796241360384_completion_certificate.pdf)

### Completed Simulation Tasks

- [x] Create a Proposal for a RESTful Web Service
- [x] Build a Basic RESTful Web Service
- [x] Implement the Ability to Upload Data
- [x] Create Unit Tests

---

## 🚧 Future Enhancements

- MySQL database integration
- Spring Data JPA and Hibernate
- Spring Security integration
- JWT authentication and authorization
- Role-based access control
- Employee ID uniqueness validation
- Bean validation
- Global exception handling
- Swagger / OpenAPI documentation
- Pagination and sorting
- Docker containerization
- CI/CD using GitHub Actions
- Cloud deployment

---

## ⚠️ Project Limitations

- Employee records are stored in memory.
- Data changes are not persisted after restarting
  the application.
- Authentication and authorization are not implemented.
- The application does not currently enforce unique
  employee IDs.
- Automated tests verify functionality and service
  interactions, not production load performance.

---

## 👨‍💻 Author

**Mukeswar Reddy Bandlapalli**

Java Backend Developer

Passionate about Java, Spring Boot, RESTful APIs,
backend application development and software engineering.

---

## 🙏 Acknowledgements

Special thanks to **Hewlett Packard Enterprise (HPE)**
and **Forage** for providing this practical software
engineering learning opportunity.

---

## 📄 Disclaimer

This project was independently developed for educational
and portfolio purposes as part of the Hewlett Packard
Enterprise Software Engineering Job Simulation on Forage.

It is not an official HPE production application and
does not represent employment or an internship at HPE.

---

⭐ If you find this project helpful, consider giving
the repository a star!
