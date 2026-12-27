# Student Management REST API

A REST API built with Java and Spring Boot to add, view, update and delete student records.

## Technologies
Java 17, Spring Boot, Spring Data JPA, PostgreSQL, Maven, Postman, Git and GitHub

## Features
- Add, list, view, update and delete students
- Input validation and error handling
- Data stored in PostgreSQL

## Student details
ID, Full Name, Email, Course and Age (16 to 100)

## API endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/students | Add a student |
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get a student by ID |
| PUT | /api/students/{id} | Update a student |
| DELETE | /api/students/{id} | Delete a student |

## Sample request
POST `http://localhost:8080/api/students`

```json
{
  "fullName": "Rahul Kumar",
  "email": "rahul@gmail.com",
  "course": "Java Full Stack",
  "age": 22
}
```

## Status codes
- 200: successful GET or PUT
- 201: student created
- 204: student deleted
- 400: invalid details
- 404: student not found
- 409: email already exists

## How to run
1. Clone the repository and import it into STS as a Maven project.
2. Create a PostgreSQL database named `student_management`.
3. Set the `DB_PASSWORD` environment variable to your PostgreSQL password.
4. Run `StudentManagementApiApplication` as a Spring Boot App.
5. Open http://localhost:8080/api/students

## Author
Kavati Raju
