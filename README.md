# Java Spring Boot Boilerplates

This repository contains a collection of base configurations and reusable modules designed to accelerate the development of robust APIs using **Java 17** and **Spring Boot**.

---

## Technologies

- **Java 17**
- **Spring Boot 3**
- **Spring Security**
- **Maven**

---

## Project Structure

The repository is organized into independent modules that can be easily integrated into any Spring Boot project:

### 1. JWT Authentication
A complete implementation for stateless security.
* Custom `SecurityFilterChain` configuration.
* Token generation and validation service (`JwtService`).
* Integration with Spring Security filters.

### 2. Core Components
* **Global Exception Handling:** Standardized API error responses.
* **Database Persistence:** Pre-configured JPA/Hibernate setups.
* **Documentation:** OpenAPI/Swagger integration for interactive API docs.

---

## Usage Guidelines

### 1. Module Integration
Select the desired module and copy the configuration packages to your project's source folder.

### 2. Dependency Management
Ensure your `pom.xml` includes the necessary dependencies for the modules you are importing (e.g., `spring-boot-starter-security`, `jjwt,....`).

### 3. Application Properties
Adjust the `application.yml` or `application.properties` with your specific environment variables, such as JWT secret keys or database credentials.

---

## Summary

These boilerplates serve as a professional starting point, eliminating repetitive setup tasks and ensuring consistency across different projects.
