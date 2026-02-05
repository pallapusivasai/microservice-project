# Stage 9 – Microservices: Service Decomposition

## Services
- Task Service → http://localhost:8081/api/tasks
- User Service → http://localhost:8082/api/users

## Run
```bash
mvn clean install
cd task-service && mvn spring-boot:run
cd user-service && mvn spring-boot:run
```
