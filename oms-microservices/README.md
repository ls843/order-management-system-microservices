# OMS Microservices (Spring Boot 3.3.x, Spring Cloud, JWT, AOP)

Services:
- discovery-server (Eureka) :8761
- api-gateway (Spring Cloud Gateway, JWT validation) :8080
- auth-service (issues JWT via HS256) :8081
- order-service (secure REST, async processing, AOP) :8082
- analytics-service (secure REST, OpenFeign -> order-service, AOP) :8083

## Quick start (each in separate terminal)
1. `cd discovery-server && mvn spring-boot:run`
2. `cd api-gateway && mvn spring-boot:run`
3. `cd auth-service && mvn spring-boot:run`
4. `cd order-service && mvn spring-boot:run`
5. `cd analytics-service && mvn spring-boot:run`

## Login (Auth Service via Gateway)
POST http://localhost:8080/api/v1/auth/login
Body: {"username":"trader","password":"trader123"}
Copy `accessToken` → use header `Authorization: Bearer <token>` for all calls.

## endpoints (through Gateway)
- POST http://localhost:8080/api/v1/orders
- GET  http://localhost:8080/api/v1/orders
- GET  http://localhost:8080/api/v1/orders/{id}
- POST http://localhost:8080/api/v1/orders/{id}/cancel
- GET  http://localhost:8080/api/v1/analytics/summary
