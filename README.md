# JWT Authentication - Java Spring Boot

This repository contains a base configuration for authentication via **JWT (JSON Web Token)** using **Java + Spring Boot**.  
The structure was designed to be **flexible and reusable**, and can be easily adapted to different APIs.

---

## Technologies used

- **Java**
- **Spring Boot**

---

## Usage guidelines

### 1. Adjust `SecurityConfig`
Edit the parameters according to the API that will use JWT.  
In the `SecurityFilterChain` *bean*, add the endpoints that **will not use JWT authentication**.

### 2. Configure `JwtService`
Follow the comments present in the file to adapt the implementation to the API being developed.  
The comments indicate where and how to adjust the token service according to the authentication flow.

### 3. Create a Test Controller
Implement a `/test` endpoint that generates a JWT token from a **login/authentication DTO** (depending on the API).  
This endpoint is essential for local testing and can be easily integrated into **REST API** test automations.

---

## Practical tip

Use the `/test` endpoint to quickly validate the generation and decoding of JWT tokens before applying full security to the API.

---

## Important notes

All files have **detailed comments** explaining the logic and the configurable parts.  
Base yourself on them to **customize the authentication behavior** according to your project's needs.

---

## Summary

This template serves as a starting point for **secure and scalable APIs** with JWT authentication, following **best practices** and ensuring **clarity in configuration**.
