# QuickRide API - Spring Boot Ride-Sharing Service

A comprehensive backend application for ride-sharing services built with Spring Boot and MongoDB Atlas. Features include secure user authentication via JWT, role-based authorization, and full ride lifecycle management from booking to completion.

## Project Overview

QuickRide is a RESTful microservice designed to power ride-sharing platforms. The application enables passengers to book rides while allowing drivers to view, accept, and fulfill ride requests. All data persists securely in MongoDB Atlas cloud database, with JWT-based token authentication ensuring only authorized users can access protected endpoints.

The architecture follows industry best practices with clear separation of concerns across controllers, services, and repositories.

## Core Capabilities

### Security & Authentication
- Multi-role user registration (Passenger/Driver profiles)
- Secure credential-based authentication system
- JWT token generation upon successful authentication
- Token-based validation for all secured API endpoints

### Role-Based Functionality
- Passengers: Submit ride requests with pickup and destination
- Drivers: Browse available ride opportunities
- Drivers: Claim rides for service delivery
- Drivers: Mark rides complete upon passenger drop-off

### Complete Ride Lifecycle
- Initiate new ride requests
- Query available pending rides
- Driver acceptance of ride assignments
- Finalize completed trips
- Status tracking: REQUESTED → ACCEPTED → COMPLETED

### Cloud Database Integration
- MongoDB Atlas cloud-hosted database
- User profile persistence
- Ride transaction records
- Zero local database dependencies

### Layered Architecture Design
- REST Controllers: Handle HTTP request/response
- Service Layer: Business logic implementation
- Repository Layer: Database operations abstraction
- DTOs: Clean data transfer structures
- Entity Models: MongoDB document mappings
- Security Configuration: Authentication & authorization setup

## Technology Stack

- Spring Boot Framework 3.x
- Spring Security Module
- JWT Token Authentication
- MongoDB Atlas (Cloud NoSQL)
- Maven Build System

## REST API Endpoints

### Authentication Services
```
POST /auth/register - Create new user account
POST /auth/login    - Authenticate and receive JWT token
```

### Ride Management Services
```
POST /ride/request        - Book a new ride (Passengers)
GET  /ride/available      - List pending ride requests (Drivers)
POST /ride/accept/{id}    - Accept ride assignment (Drivers)
POST /ride/complete/{id}  - Mark ride as completed (Drivers)
```

## Application Structure

```
src/main/java/org/example/rideshare/
├── RideShareApplication.java    (Main entry point)
├── config/                       (Security & JWT configuration)
├── controller/                   (REST API handlers)
├── dto/                          (Request/Response objects)
├── model/                        (Database entities)
├── repository/                   (Data access interfaces)
├── service/                      (Business logic layer)
└── util/                         (Helper utilities)
```

## Setup Instructions

### Prerequisites
- Java JDK 17 or higher
- Maven 3.6+
- MongoDB Atlas account

### Running the Application

1. **Clone this repository**
   ```bash
   git clone <your-repo-url>
   cd RideShare-Springboot-
   ```

2. **Configure database connection**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster>.mongodb.net/<dbname>
   ```

3. **Build and launch**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Verify deployment**
   
   Server will start at `http://localhost:8080`

## Project Highlights

QuickRide demonstrates production-ready backend development using Spring Boot ecosystem. The application showcases proper architectural patterns including layered design, dependency injection, secure authentication flows, and cloud database integration. This service-oriented implementation provides a solid foundation for building scalable ride-sharing platforms with enterprise-grade security and maintainability.

---

**Developer:** Dhruv  
**License:** MIT

