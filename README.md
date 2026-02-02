# Warehouse Management System (WMS)

A Spring Boot REST API for managing warehouse inventory. Built with industry-standard practices to ensure scalability and maintainability.

## ✨ Key Features
- **Layered Architecture:** Clear separation of concerns (Controller, Service, Repository).
- **Custom Response Wrapper:** Consistent API responses using `APIResponse<T>`.
- **Global Exception Handling:** Centralized error management to avoid raw stack traces.
- **In-Memory Database:** Uses H2 for rapid development and testing.

## 🛠️ Tech Stack
- **Java:** 21 (LTS)
- **Framework:** Spring Boot 3.4.2
- **Database:** H2 (In-memory)
- **Build Tool:** Maven

## 📂 Project Structure
- `entity`: Database models.
- `dto`: Data Transfer Objects for API responses.
- `service`: Business logic layer.
- `controller`: REST endpoints.
- `exception`: Custom error handling.

## 🚀 How to Run
1. Clone the repository.
2. Ensure you have JDK 21 installed.
3. Run `mvn spring-boot:run`.
4. Access H2 Console: `http://localhost:8081/h2-console`
