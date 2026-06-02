# Employee Management System

A Spring Boot REST API project for managing employee records. Built with Java 17, Spring Boot 3.2, MySQL, Spring Data JPA, Lombok, and Swagger.

---

## Tech Stack

| Technology         | Version |
|--------------------|---------|
| Java               | 17      |
| Spring Boot        | 3.2.0   |
| Spring Data JPA    | 3.2.0   |
| MySQL              | 8.x     |
| Lombok             | Latest  |
| Springdoc OpenAPI  | 2.3.0   |
| Maven              | 3.8+    |

---

## Project Structure

```
src/main/java/com/ems/
├── EmployeeManagementSystemApplication.java   ← Main class
├── config/
│   └── SwaggerConfig.java                     ← OpenAPI config
├── controller/
│   └── EmployeeController.java                ← REST endpoints
├── service/
│   ├── EmployeeService.java                   ← Interface
│   └── impl/
│       └── EmployeeServiceImpl.java           ← Business logic
├── repository/
│   └── EmployeeRepository.java                ← JPA queries
├── entity/
│   └── Employee.java                          ← DB entity
├── dto/
│   ├── EmployeeRequestDto.java                ← Input DTO
│   ├── EmployeeResponseDto.java               ← Output DTO
│   └── ApiResponse.java                       ← Wrapper response
└── exception/
    ├── ResourceNotFoundException.java
    ├── DuplicateEmailException.java
    ├── ErrorDetails.java
    └── GlobalExceptionHandler.java
```

---

## Setup Instructions

### Prerequisites

- Java 17 installed
- MySQL 8.x running locally
- Maven 3.8+ installed
- IDE (IntelliJ IDEA recommended)

### Step 1: Create the Database

Open MySQL and run:

```sql
CREATE DATABASE employee_db;
```

Then run the SQL script at `src/main/resources/schema.sql` to create the table and insert sample data.

### Step 2: Configure Database Credentials

Open `src/main/resources/application.properties` and update:

```properties
spring.datasource.username=root
spring.datasource.password=your_password_here
```

### Step 3: Build and Run

```bash
# Clone or download the project
cd employee-management-system

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The server starts at: `http://localhost:8080`

### Step 4: Access Swagger UI

Open in your browser:
```
http://localhost:8080/swagger-ui.html
```

---

## API Endpoints

| Method | URL                                  | Description                        |
|--------|--------------------------------------|------------------------------------|
| POST   | `/employees`                         | Create a new employee              |
| GET    | `/employees`                         | Get all employees (paginated)      |
| GET    | `/employees/{id}`                    | Get employee by ID                 |
| PUT    | `/employees/{id}`                    | Update employee by ID              |
| DELETE | `/employees/{id}`                    | Delete employee by ID              |
| GET    | `/employees/search/department`       | Search by department               |
| GET    | `/employees/search/name`             | Search by name keyword             |

### Pagination & Sorting Query Params

All list endpoints support these query parameters:

| Param     | Default        | Example              |
|-----------|----------------|----------------------|
| `page`    | `0`            | `?page=1`            |
| `size`    | `10`           | `?size=5`            |
| `sortBy`  | `id`           | `?sortBy=salary`     |
| `sortDir` | `asc`          | `?sortDir=desc`      |

---

## Sample Postman Requests

### 1. Create Employee — POST `/employees`

```json
POST http://localhost:8080/employees
Content-Type: application/json

{
  "employeeName": "Rahul Sharma",
  "email": "rahul.sharma@example.com",
  "department": "Engineering",
  "salary": 75000.00,
  "joiningDate": "2024-01-15"
}
```

### 2. Get All Employees — GET `/employees`

```
GET http://localhost:8080/employees?page=0&size=5&sortBy=salary&sortDir=desc
```

### 3. Get Employee by ID — GET `/employees/{id}`

```
GET http://localhost:8080/employees/1
```

### 4. Update Employee — PUT `/employees/{id}`

```json
PUT http://localhost:8080/employees/1
Content-Type: application/json

{
  "employeeName": "Rahul Kumar Sharma",
  "email": "rahul.kumar@example.com",
  "department": "Engineering",
  "salary": 85000.00,
  "joiningDate": "2024-01-15"
}
```

### 5. Delete Employee — DELETE `/employees/{id}`

```
DELETE http://localhost:8080/employees/1
```

### 6. Search by Department

```
GET http://localhost:8080/employees/search/department?department=Engineering&page=0&size=10
```

### 7. Search by Name

```
GET http://localhost:8080/employees/search/name?name=rahul&page=0&size=10
```

---

## Sample Responses

### Success Response

```json
{
  "success": true,
  "message": "Employee created successfully",
  "data": {
    "id": 1,
    "employeeName": "Rahul Sharma",
    "email": "rahul.sharma@example.com",
    "department": "Engineering",
    "salary": 75000.00,
    "joiningDate": "2024-01-15",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  },
  "timestamp": "2024-01-15T10:30:00"
}
```

### Validation Error Response

```json
{
  "statusCode": 400,
  "message": "Validation failed. Please check the field errors.",
  "path": "/employees",
  "timestamp": "2024-01-15T10:30:00",
  "fieldErrors": {
    "email": "Please provide a valid email address",
    "salary": "Salary must be greater than 0"
  }
}
```

### Not Found Error Response

```json
{
  "statusCode": 404,
  "message": "Employee not found with id: 99",
  "path": "/employees/99",
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## Common Issues

**Application fails to start:**
- Verify MySQL is running on port 3306
- Check the database name, username, and password in `application.properties`
- Make sure the `employee_db` database exists

**Port already in use:**
- Change `server.port=8080` to another port like `8081`

**Lombok not working:**
- Enable annotation processing in your IDE (IntelliJ: Settings → Build → Compiler → Annotation Processors)

---

## License

This project is for educational/interview purposes.
