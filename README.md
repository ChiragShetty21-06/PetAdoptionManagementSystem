🐾 Pet Adoption Management System

A microservices-based Pet Adoption Management System built using Spring Boot & Spring Cloud, designed to manage pet adoption workflows efficiently with scalability, security, and service discovery.

🚀 Project Overview

This system simplifies the pet adoption process by splitting responsibilities into independent microservices.
Each service handles a specific domain such as pets, adopters, medical records, adoption flow, authentication, and validation.

The project demonstrates real-world microservices architecture using industry-standard tools.

🏗️ Architecture

Client (Frontend)
        |
   API Gateway
        |
------------------------------------------------
|     |        |        |        |        |
Pet  Adopter Adoption Medical Security Validation
Service Service Service Service Service Service
        |
   Eureka Server (Service Discovery)

🧩 Microservices Included

| Service Name          | Description                                        |
| --------------------- | -------------------------------------------------- |
| **EurekaServer**      | Service discovery and registration                 |
| **ApiGateway**        | Central entry point for all services               |
| **PetService**        | Manage pet details (availability, type, age, etc.) |
| **AdopterService**    | Manage adopter/user information                    |
| **AdoptionService**   | Handle adoption requests & approvals               |
| **MedicalService**    | Maintain pet medical records                       |
| **SecurityService**   | Authentication & authorization                     |
| **ValidationService** | Request validation & business rules                |
| **FrontendService**   | User-facing frontend service                       |

🛠️ Tech Stack

Backend: Java, Spring Boot

Microservices: Spring Cloud

Service Discovery: Eureka

API Gateway: Spring Cloud Gateway

Security: Spring Security

Containerization: Docker & Docker Compose

Build Tool: Maven

⚙️ Setup & Run
🔹 Prerequisites

Java 17+

Maven

Docker & Docker Compose

Run Using Docker (Recommended)
docker-compose up --build

All services will start automatically and register with Eureka Server.

🔹 Run Manually

Start EurekaServer

Start other services one by one:

ApiGateway

PetService

AdopterService

AdoptionService

MedicalService

SecurityService

ValidationService

FrontendService


🌐 Important URLs

| Service          | URL                                       |
| ---------------- | ----------------------------------------- |
| Eureka Dashboard | `http://localhost:8761`                   |
| API Gateway      | `http://localhost:8080`                   |
| Frontend         | `http://localhost:3000` *(if configured)* |

📦 Docker Support

This project includes:

docker-compose.yml

DOCKER_DEPLOYMENT.md

Each microservice runs in its own container, ensuring:

Isolation

Scalability

Easy deployment

📦 Docker Support

This project includes:

docker-compose.yml

DOCKER_DEPLOYMENT.md

Each microservice runs in its own container, ensuring:

Isolation

Scalability

Easy deployment

📁 Project Structure

PetAdoptionManagementSystem/
│
├── EurekaServer
├── ApiGateway
├── PetService
├── AdopterService
├── AdoptionService
├── MedicalService
├── SecurityService
├── ValidationService
├── FrontendService
│
├── docker-compose.yml
└── DOCKER_DEPLOYMENT.md

🧪 Future Enhancements

JWT-based authentication

Role-based access control

Database integration (PostgreSQL / MySQL)

CI/CD pipeline

Cloud deployment (AWS / Azure)

👨‍💻 Author

Chirag Shetty
Software Engineer Intern
Passionate about Java, Spring Boot & Microservices

⭐ Show Your Support

If you like this project, give it a ⭐ on GitHub!
