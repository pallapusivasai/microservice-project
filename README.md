# Microservice Project (Spring Boot + Eureka)

##  Overview
This project demonstrates a **basic microservices architecture** using **Spring Boot** and **Netflix Eureka** for service discovery.

It consists of:
- **Discovery Server (Eureka Server)**
- **User Service**
- **Task Service**

Each service is a standalone Spring Boot application and communicates via service discovery instead of hardcoded URLs.

---

##  Project Structure

```text
microservice-project
│
├── discovery-server
│   ├── src/main/java/com/example/discoveryserver
│   │   └── DiscoveryServerApplication.java
│   └── src/main/resources/application.properties
│   └── pom.xml
│
├── user-service
│   ├── src/main/java/com/example/userservice
│   │   ├── controller
│   │   ├── model
│   │   ├── repository
│   │   └── UserServiceApplication.java
│   └── src/main/resources/application.properties
│   └── pom.xml
│
├── task-service
│   ├── src/main/java/com/example/taskservice
│   │   ├── controller
│   │   ├── model
│   │   ├── repository
│   │   └── TaskServiceApplication.java
│   └── src/main/resources/application.properties
│   └── pom.xml
│
└── pom.xml (parent)
```

---

##  Technologies Used

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Cloud Netflix Eureka
- Spring Cloud OpenFeign
- H2 In-Memory Database
- Maven

---

## Services Description

###  Discovery Server
- Acts as **service registry**
- All services register here
- URL: http://localhost:8761

### 👤 User Service
- Manages user data
- Registers with Eureka
- Runs on port **8081**

###  Task Service
- Manages tasks
- Calls User Service using **Feign**
- Multiple instances supported
- Runs on port **8082** (or more)

---

##  How to Run the Project

###  Start Discovery Server
```bash
cd discovery-server
mvn spring-boot:run
```

Access Eureka:
```
http://localhost:8761
```

---

###  Start User Service
```bash
cd user-service
mvn spring-boot:run
```

Runs on:
```
http://localhost:8081
```

---

###  Start Task Service
```bash
cd task-service
mvn spring-boot:run
```

Runs on:
```
http://localhost:8082
```

You can run **multiple instances** by changing the port.

---

##  Eureka Dashboard Example

```
TASK-SERVICE   UP (2)
USER-SERVICE   UP (1)
```

This means **multiple instances** of the same service are running.

---

## API Endpoints

### User Service
- `POST /api/users` – Create user
- `GET /api/users` – Get all users
- `GET /api/users/{id}` – Get user by ID

### Task Service
- `POST /api/tasks` – Create task
- `GET /api/tasks` – Get all tasks

---

##  Actuator Endpoints

Example:
```
/actuator/health
/actuator/info
```

Enabled using:
```properties
management.endpoints.web.exposure.include=health,info
```

---

## Testing

Run all tests:
```bash
mvn clean test
```

All controller and repository tests are included.

---

## Key Concepts Learned

- Microservices architecture
- Service Discovery
- Eureka Server & Client
- Multiple service instances
- Feign Client communication
- Spring Boot testing

---

##  Interview Notes

**Q: Why does Eureka show the same service multiple times?**  
A: Because multiple instances of the same application (same `spring.application.name`) are running on different ports.

---

##  Future Enhancements

- API Gateway
- Centralized Config Server
- Docker & Docker Compose
- Circuit Breaker (Resilience4j)
- Security with JWT

---

##  Author
Built for learning and practicing **Spring Boot Microservices**.

---

Happy Coding 
