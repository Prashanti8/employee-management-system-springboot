# Employee Management System

## Author
Prashanti Penumatsa

## Project Overview
The Employee Management System is a RESTful backend
application developed using Java, Spring Boot and MySQL.

It allows users to create, retrieve, update, delete,
search and filter employee records. The application
includes input validation, centralized exception
handling and appropriate HTTP status codes.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven
- Jakarta Bean Validation
- Visual Studio Code
- PowerShell

## Key Features

- Create new employees
- Retrieve all employees
- Retrieve an employee by ID
- Update employee details
- Delete employees
- Case-insensitive search by employee name
- Case-insensitive filtering by department
- Input validation
- Duplicate email prevention
- Centralized exception handling
- MySQL database persistence

## Project Architecture

The application follows a layered architecture:

Controller -> Service -> Repository -> MySQL

- Controller: Handles HTTP requests and responses.
- Service: Implements business logic.
- Repository: Handles database operations.
- Entity: Represents the employee database table.
- Exception: Handles application errors centrally.

## Database Schema

Database Name: employee_management
Table Name: employees

| Column | Data Type | Constraint |
|---|---|---|
| id | BIGINT | Primary Key, Auto Increment |
| name | VARCHAR(255) | NOT NULL |
| email | VARCHAR(255) | UNIQUE, NOT NULL |
| department | VARCHAR(255) | NOT NULL |
| salary | DECIMAL(12,2) | NOT NULL |
| status | VARCHAR(255) | NOT NULL |

## Prerequisites

- Java 17 or above
- MySQL Server
- Internet connection for initial Maven dependencies

## Setup Instructions

1. Extract the project folder.
2. Open the project in Visual Studio Code.
3. Start MySQL Server.
4. Create the database using the following command:

```sql
CREATE DATABASE IF NOT EXISTS employee_management;
```

5. Configure the database username and URL in:

src/main/resources/application.properties

6. Set the MySQL password in PowerShell:

```powershell
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host "Enter MySQL password" -AsSecureString)).Password
```

7. Compile the application:

```powershell
.\mvnw.cmd clean compile
```

8. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

Hibernate automatically creates the employees table.

The application runs at:

http://localhost:8080

## REST API Endpoints

| Method | Endpoint | Description | Success Code |
|---|---|---|---|
| POST | /api/employees | Create employee | 201 |
| GET | /api/employees | Get all employees | 200 |
| GET | /api/employees/{id} | Get employee by ID | 200 |
| PUT | /api/employees/{id} | Update employee | 200 |
| DELETE | /api/employees/{id} | Delete employee | 204 |
| GET | /api/employees/search?name=Sharma | Search by name | 200 |
| GET | /api/employees/department?department=IT | Filter by department | 200 |

## Sample Request Body

```json
{
    "name": "Priya Sharma",
    "email": "priya@example.com",
    "department": "IT",
    "salary": 45000,
    "status": "ACTIVE"
}
```

## Sample POST Request Using PowerShell

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/employees" -Method Post -ContentType "application/json" -Body '{"name":"Priya Sharma","email":"priya@example.com","department":"IT","salary":45000,"status":"ACTIVE"}'
```

## Input Validation

- Name must not be blank.
- Email must be valid and unique.
- Department must not be blank.
- Salary must be greater than zero.
- Status must be ACTIVE or INACTIVE.
- All required fields must be provided.

## Exception Handling

| HTTP Status | Description |
|---|---|
| 400 Bad Request | Invalid input or request body |
| 404 Not Found | Employee does not exist |
| 409 Conflict | Duplicate email or database constraint violation |

## Testing

Manual testing was performed using PowerShell,
Google Chrome and MySQL Command Line Client.

| Test Case | Result |
|---|---|
| Create employee | Passed |
| Retrieve all employees | Passed |
| Retrieve employee by ID | Passed |
| Update employee | Passed |
| Delete employee | Passed |
| Search by name | Passed |
| Filter by department | Passed |
| Employee not found | Passed |
| Invalid email | Passed |
| Negative salary | Passed |
| Invalid status | Passed |
| Missing required fields | Passed |
| Duplicate email | Passed |

## Bonus Features

1. Search employees by partial name with
   case-insensitive matching.

2. Filter employees by department with
   case-insensitive matching.

## Security Considerations

- Database password is supplied through an
  environment variable.
- Database credentials are not hardcoded.
- User input is validated before persistence.
- Database error details are not exposed directly
  in API responses.

## Future Enhancements

- Authentication and role-based authorization
- Pagination and sorting
- Automated unit and integration tests
- Employee status change notifications
- Audit logging
- External system integration

## Conclusion

The Employee Management System demonstrates REST API
development, layered architecture, database integration,
business logic, input validation and exception handling
using Java, Spring Boot and MySQL.