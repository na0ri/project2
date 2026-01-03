
---

# Project 2: First REST API Spring Boot Application

This project is a fully functional **REST API** developed using the Spring Framework.  
It is a backend-only application designed to manage a simple product catalog and demonstrate REST principles, layered architecture, and exception handling.

---

## 🛠 Technologies & Requirements

- **Java**: Version 17 or later  
- **Spring Boot**: Spring Web, Spring Data JPA, Spring DevTools  
- **Database**: H2 In-Memory Database  
- **API Documentation**: Swagger UI / OpenAPI  
- **Testing Tools**: Postman, Swagger UI, Web Browser  

---

## 📂 Project Architecture

The application follows a layered architecture and is divided into the following packages:

- **api**  
  Contains `ProductController` and DTO classes:
  - `ProductRequest`
  - `ProductResponse`

- **domain**  
  Contains the `Product` entity which represents the database model.

- **service**  
  Contains `ProductService` responsible for business logic.

- **repository**  
  Contains `ProductRepository` which extends `JpaRepository` for database operations.

- **support**  
  Contains:
  - `ProductMapper`
  - Custom exceptions
  - Global exception handler using `@ControllerAdvice`

---

## 🚀 Use Cases & Endpoints

### 1. Create Product (POST)
Adds a new product to the database.



> Screenshot: *![post.png](screenshots/post.png)*

---

### 2. Find All Products (GET)

Returns a list of all products stored in the database.


> Screenshot: *![getall.png](screenshots/getall.png)*

---

### 3. Find Product by ID (GET)

Retrieves a product by its unique identifier.

> Screenshot: *![getid.png](screenshots/getid.png)*
---

### 4. Update Product (PUT)
Update Product by id in database.



> Screenshot: *![put.png](screenshots/put.png)*

 ### 5. Delete Product (DELETE)
Delete Product from database.


> Screenshot: *![delete.png](screenshots/delete.png)*

## 🗄 Database Management (H2 Console)

The project uses an **H2 In-Memory Database** for data storage and testing.

* **H2 Console URL**

  ```
  http://localhost:8080/console
  ```

* **JDBC URL**

  ```
  jdbc:h2:mem:testdb
  ```



> Screenshot of Console: *![console.png](screenshots/console.png)*
> Screenshot of Database working: *![database.png](screenshots/database.png)*

---

## 🔧 How to Run the Application

1. Clone the repository.
2. Open the project in **IntelliJ IDEA**.
3. Ensure Maven dependencies are downloaded.
4. Run the application using:

   ```
   Project2Application
   ```
5. The application will be available at:

   ```
   http://localhost:8080
   ```

---

## 📘 API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```
> Screenshot of Swagger: *![swagger.png](screenshots/swagger.png)*


---

## ✅ Summary

This project demonstrates:

* REST API design principles
* CRUD operations
* DTO usage (Request / Response)
* Spring Data JPA integration
* In-memory database usage
* Centralized exception handling
* API documentation with Swagger

