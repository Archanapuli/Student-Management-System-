# Student Management REST API

## Project Description

A Student Management REST API developed using Java and Spring Boot.

This application allows users to perform CRUD operations
(Create, Read, Update, Delete) on student records.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Maven
- REST API
- Postman
- Git and GitHub

## Features

- Add a new student
- Retrieve all students
- Retrieve a student by ID
- Update student details
- Delete a student
- Validate student information
- Handle invalid requests

## Student Details

Each student contains the following information:

- ID
- Full Name
- Age
- Course
- Email

## API Endpoints

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| POST | /api/students | Add a student |
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |

## Sample POST Request

URL:

http://localhost:8081/api/students

Request Body:

```json
{
  "fullName": "Rahul Kumar",
  "age": 22,
  "course": "Java Full Stack",
  "email": "rahul@gmail.com"
}
```

## HTTP Status Codes

- 200 OK: Successful GET or PUT
- 201 Created: Student created successfully
- 204 No Content: Student deleted successfully
- 400 Bad Request: Invalid student details
- 404 Not Found: Student not found

## How to Run the Project

1. Clone the GitHub repository.
2. Open the project in VS Code or IntelliJ IDEA.
3. Configure the database if required.
4. Open a terminal in the project directory.
5. Run:

```bash
mvn spring-boot:run
```

6. Access the API at:

http://localhost:8081/api/students

## API Testing

All CRUD operations were tested using Postman.

## Author

Developed as part of a Java Spring Boot assignment.