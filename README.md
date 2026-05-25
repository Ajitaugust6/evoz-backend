# ⚡ Evoz User Management - Backend API

A robust RESTful API built with Spring Boot to manage user data, authentication, and search functionality. This serves as the backend for the Evoz User Management system.

## 🛠️ Tech Stack
* **Framework:** Spring Boot (Java)
* **Database:** MySQL
* **ORM:** Spring Data JPA / Hibernate
* **Build Tool:** Maven

## ✨ Features
* **User Authentication:** Secure user registration and login functionality using password hashing and salting.
* **CRUD Operations:** Complete endpoints to Create, Read, Update, and Delete users.
* **Advanced Search & Pagination:** Optimized native SQL queries to filter users by keyword with built-in pagination to handle large datasets.
* **CORS Configured:** Fully integrated with cross-origin resource sharing to accept requests from independent frontend clients.

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 11 or higher
* MySQL Server installed and running
* Maven

### Installation & Setup
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_USERNAME/evoz-backend.git](https://github.com/YOUR_USERNAME/evoz-backend.git)

   Database Setup:
   Open your MySQL client and create the required database:
   SQLCREATE DATABASE evozappdb;
   
Configure Database Credentials:
Update your src/main/resources/application.properties file with your local MySQL username and password:
Propertiesspring.datasource.url=jdbc:mysql://localhost:3306/evozappdb
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update


Run the Application:
Run the Application.java file via your IDE, or use Maven via the terminal:Bashmvn spring-boot:run

The server will start on http://localhost:8080📡 API EndpointsAll endpoints are prefixed with /evoz.MethodEndpointDescriptionPOST/register

Register a new userGET/loginAuthenticate a userGET/listusers?pageNo=XRetrieve a paginated list of usersGET/search/listusers?keyword=X

Search users by keywordPUT/update/{email}Update user detailsDELETE/delete/{email}Delete a user from the system


*(Note: Don't forget to replace `YOUR_USERNAME` in the clone links with your actual GitHub username!)*
