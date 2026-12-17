# Student Management REST API

A RESTful Student Management application built using **Java and Spring Boot**. This project implements basic CRUD operations with a layered architecture, DTO pattern, and Jakarta Bean Validation to manage student records efficiently.

## 🚀 Features

- **Create Student:** Add new student records.
- **Get Student:** Retrieve student details by ID.
- **Get All Students:** Fetch all registered students.
- **Update Student (PUT):** Update complete student information.
- **Partial Update (PATCH):** Update specific student fields without modifying the remaining data.
- **Delete Student:** Remove student records by ID.
- **DTO Pattern:** Separate request, response, and update objects.
- **Input Validation:** Validate incoming data using Jakarta Bean Validation.

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- Maven
- MySQL
- Postman
- Git & GitHub

## 📂 Project Structure

```text
src/main/java/
└── in/strikes/demoDtoCrud/
    ├── controller/
    ├── services/
    ├── repository/
    ├── entity/
    └── dto/
        ├── StudentRequestDTO.java
        ├── StudentResponseDTO.java
        └── StudentUpdateDTO.java
```

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Create a student |
| GET | `/students/{id}` | Get student by ID |
| GET | `/students` | Get all students |
| PUT | `/students/updateOne/{id}` | Update student |
| PATCH | `/students/updateOne/{id}` | Partially update student |
| DELETE | `/students/deleteOne/{id}` | Delete student |

*Adjust the endpoint paths according to your actual controller mappings.*

## ✅ Validation

Implemented input validation using Jakarta Bean Validation annotations:

- `@NotBlank` – Ensures required String fields are not empty.
- `@NotNull` – Prevents null values.
- `@Size` – Restricts String length.
- `@Email` – Validates email format.
- `@Min` and `@Max` – Define numeric boundaries.
- `@Positive` – Ensures positive numeric values.
- `@Valid` – Triggers validation in controller request bodies.

## ⚙️ How to Run

1. Clone the repository:

   ```bash
   git clone YOUR_REPOSITORY_URL
   ```

2. Open the project in IntelliJ IDEA or your preferred IDE.

3. Configure your database settings in `application.properties`.

4. Build the project:

   ```bash
   mvn clean install
   ```

5. Run the Spring Boot application:

   ```bash
   mvn spring-boot:run
   ```

6. Test the REST APIs using Postman.

## 🎯 Learning Objectives

This project helped me understand:

- Building RESTful APIs using Spring Boot.
- Implementing CRUD operations.
- Understanding Controller, Service, and Repository layers.
- Working with DTOs for request and response handling.
- Implementing partial updates using PATCH.
- Applying input validation using Jakarta Bean Validation.
- Testing REST APIs using Postman.

## 👨‍💻 Author

**Krishna Deo**

GitHub: https://github.com/krishna-deo

---

⭐ If you find this project useful, feel free to explore the repository!
