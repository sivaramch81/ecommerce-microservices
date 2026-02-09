# E-Commerce Microservices Platform

Complete microservices-based e-commerce platform built with Spring Boot, Angular, Docker, and Kubernetes.

## 🏗️ Architecture

```
Frontend (Angular 17) → API Gateway → Microservices
                                    ├── Product Service (MongoDB)
                                    ├── User Service (PostgreSQL + JWT)
                                    └── Order Service (PostgreSQL)
                        Eureka Server (Service Discovery)
```

## 📦 Services

### Product Service (Port 8081)
- MongoDB database
- Product catalog management
- Search functionality
- Stock management

### User Service (Port 8082)
- PostgreSQL database
- User registration & authentication
- JWT token generation
- Role-based access control

### Order Service (Port 8083)
- PostgreSQL database
- Order management
- Order status tracking

### API Gateway (Port 8080)
- Single entry point
- Request routing
- Load balancing

### Eureka Server (Port 8761)
- Service discovery
- Health monitoring

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.6+
- Docker & Docker Compose
- Node.js 18+ (for frontend)

### Run with Docker Compose

```bash
# Clone the repository
git clone <your-repo>
cd ecommerce-microservices

# Build and start all services
docker-compose up -d

# Check service health
docker-compose ps
```

### Access the Application

- Frontend: http://localhost:4200
- API Gateway: http://localhost:8080
- Eureka Dashboard: http://localhost:8761
- Product Service: http://localhost:8081
- User Service: http://localhost:8082
- Order Service: http://localhost:8083

## 🛠️ Local Development

### Run Individual Services

#### Product Service
```bash
cd product-service
mvn spring-boot:run
```

#### User Service
```bash
cd user-service
mvn spring-boot:run
```

#### Order Service
```bash
cd order-service
mvn spring-boot:run
```

### Database Setup

#### MongoDB (Product Service)
```bash
docker run -d -p 27017:27017 --name mongodb mongo:7.0
```

#### PostgreSQL (User & Order Services)
```bash
docker run -d -p 5432:5432 \
  -e POSTGRES_DB=ecommerce \
  -e POSTGRES_USER=admin \
  -e POSTGRES_PASSWORD=admin123 \
  --name postgres postgres:16
```

## 📚 API Documentation

### Product Service API

```bash
# Get all products
GET http://localhost:8081/api/products

# Get product by ID
GET http://localhost:8081/api/products/{id}

# Create product
POST http://localhost:8081/api/products
{
  "name": "Laptop",
  "description": "Gaming Laptop",
  "price": 999.99,
  "stock": 10,
  "category": "Electronics"
}

# Search products
GET http://localhost:8081/api/products/search?keyword=laptop
```

### User Service API

```bash
# Register
POST http://localhost:8082/api/auth/register
{
  "username": "john",
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe"
}

# Login
POST http://localhost:8082/api/auth/login
{
  "username": "john",
  "password": "password123"
}
# Returns: { "token": "eyJhbGciOiJIUzI1..." }
```

### Order Service API

```bash
# Create order
POST http://localhost:8083/api/orders
Authorization: Bearer {token}
{
  "userId": 1,
  "shippingAddress": "123 Main St",
  "paymentMethod": "Credit Card",
  "items": [
    {
      "productId": "1",
      "productName": "Laptop",
      "price": 999.99,
      "quantity": 2
    }
  ]
}

# Get user orders
GET http://localhost:8083/api/orders/user/{userId}

# Update order status
PATCH http://localhost:8083/api/orders/{id}/status?status=CONFIRMED
```

## 🧪 Testing

### Run Unit Tests
```bash
# Product Service
cd product-service
mvn test

# User Service
cd user-service
mvn test

# Order Service
cd order-service
mvn test
```

### Test Coverage
```bash
mvn clean test jacoco:report
# View report: target/site/jacoco/index.html
```

## 🐳 Docker

### Build Individual Services
```bash
# Product Service
cd product-service
docker build -t product-service:1.0 .

# User Service
cd user-service
docker build -t user-service:1.0 .

# Order Service
cd order-service
docker build -t order-service:1.0 .
```

### Run with Docker
```bash
docker run -p 8081:8081 product-service:1.0
```

## ☸️ Kubernetes Deployment

```bash
# Apply all deployments
kubectl apply -f kubernetes/

# Check deployments
kubectl get deployments
kubectl get services
kubectl get pods

# Access services
kubectl port-forward service/api-gateway 8080:8080
```

## 🔧 Configuration

### Application Properties

Each service can be configured via `application.yml`:

```yaml
spring:
  application:
    name: service-name
  datasource:
    url: jdbc:postgresql://localhost:5432/ecommerce
server:
  port: 8081
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

### Environment Variables

```bash
SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/ecommerce
SPRING_DATASOURCE_USERNAME=admin
SPRING_DATASOURCE_PASSWORD=admin123
EUREKA_CLIENT_SERVICEURL_DEFAULTZONE=http://eureka-server:8761/eureka/
```

## 📊 Monitoring

### Eureka Dashboard
Visit http://localhost:8761 to see all registered services

### Health Checks
```bash
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:8083/actuator/health
```

## 🛡️ Security

- JWT-based authentication
- Password encryption with BCrypt
- Role-based access control (RBAC)
- CORS configuration
- Stateless session management

## 📖 Learning Resources

See the `/docs` folder for detailed guides:
- Angular Development Guide
- Spring Boot Microservices
- Docker & Kubernetes Tutorial
- Testing Best Practices
- Interview Questions

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📝 License

This project is licensed under the MIT License

## 👨‍💻 Author

Sivaramakrishna CH
- LinkedIn: linkedin.com/in/sivaramakrishna-ch
- Email: Sivaramch81@gmail.com

## 🎯 Project Goals

This project demonstrates:
- Microservices architecture
- REST API design
- JWT authentication
- Database integration (SQL & NoSQL)
- Service discovery
- Containerization
- Kubernetes orchestration
- Unit & integration testing
- CI/CD pipeline

---

**Happy Coding!** 🚀
