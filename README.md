# 🚀 Employee Management REST API

A RESTful Employee Management Web Service built using Java Spring Boot.  
This project demonstrates how to create and manage REST APIs that support HTTP GET and POST requests for employee data handling in JSON format.

---

# 📌 Features

✅ Retrieve all employees using HTTP GET  
✅ Add new employees using HTTP POST  
✅ JSON request & response handling  
✅ RESTful API architecture  
✅ Spring Boot backend implementation  
✅ Unit testing with JUnit  
✅ Maven project structure  

---

# 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Maven | Dependency Management |
| REST API | Web Service Communication |
| JSON | Data Exchange Format |
| JUnit | Unit Testing |

---

# 📂 Project Structure

```text
src
 ├── main
 │   ├── java/com/example/restservice
 │   │   ├── Employee.java
 │   │   ├── Employees.java
 │   │   ├── EmployeeManager.java
 │   │   ├── EmployeeController.java
 │   │   └── RestserviceApplication.java
 │
 ├── test
 │   ├── java/com/example/restservice
 │   │   └── EmployeeControllerTest.java
```

---

# ⚙️ REST API Endpoints

## 🔹 Get All Employees

### Request

```http
GET /employees
```

### Example URL

```text
http://localhost:8080/employees
```

### Response

```json
{
  "employees": [
    {
      "employee_id": "E101",
      "first_name": "Pushkar",
      "last_name": "Prajapati",
      "email": "pushkar@gmail.com",
      "title": "Software Intern"
    }
  ]
}
```

---

# ➕ Add New Employee

### Request

```http
POST /employees
```

### Example JSON Body

```json
{
  "employee_id": "E104",
  "first_name": "Rohit",
  "last_name": "Singh",
  "email": "rohit@gmail.com",
  "title": "Java Developer"
}
```

### Response

```text
Employee added successfully
```

---

# ▶️ How To Run The Project

## 1️⃣ Clone Repository

```bash
git clone https://github.com/PrajapatiPushkar/restservice.git
```

---

## 2️⃣ Open Project

Open the project using:
- IntelliJ IDEA
- VS Code
- Spring Tool Suite

---

## 3️⃣ Run Application

Run:

```text
RestserviceApplication.java
```

OR terminal command:

```bash
mvn spring-boot:run
```

---

## 4️⃣ Test API

Use:
- Browser
- Postman
- Thunder Client

API URL:

```text
http://localhost:8080/employees
```

---

# 🧪 Unit Testing

This project includes JUnit test cases for:

✅ Employee retrieval  
✅ Employee addition  
✅ Application validation  

Run tests using:

```bash
mvn test
```

---

# 📖 Concepts Learned

- RESTful Web Services
- Spring Boot Basics
- HTTP GET & POST Methods
- JSON Serialization & Deserialization
- MVC Architecture
- Unit Testing with JUnit
- Maven Dependency Management

---

# 👨‍💻 Author

## Pushkar Prajapati

B.Tech CSE Student | Java Backend Learner | Spring Boot Enthusiast

---

# ⭐ If you like this project

Give this repository a ⭐ on GitHub!
