# Springboot — E-commerce Microservices

A microservices-based e-commerce backend built with **Spring Boot**. The system is split into independent services that each own a specific business domain (users, products, orders, and management), communicating over REST/messaging as needed.

## 🏗️ Architecture Overview

```
Springboot/
├── ecom-microservice/   # Core e-commerce orchestration service
├── management/          # Admin / management operations service
├── order/                # Order processing service
├── product/              # Product catalog service
├── user/                 # User authentication & profile service
└── .gitignore
```

Each folder is an independent Spring Boot module with its own `pom.xml` / `build.gradle`, application config, and database connection — they can be built, run, and deployed separately.

## 🛠️ Tech Stack

- **Language:** Java 17+
- **Framework:** Spring Boot 3.x
- **Build Tool:** Maven (or Gradle — update based on your actual setup)
- **Database:** MySQL / PostgreSQL (per service)
- **API Style:** REST
- **Service Communication:** REST clients / Feign (update if using Kafka/RabbitMQ)
- **Service Discovery:** Eureka *(optional — add if used)*
- **API Gateway:** Spring Cloud Gateway *(optional — add if used)*
- **Containerization:** Docker *(optional)*

> ⚠️ Update the tech stack list above to match what each module actually uses (check each `pom.xml`).

## 📦 Services

| Service | Description | Default Port |
|---|---|---|
| `user` | Handles user registration, login, authentication | `8081` |
| `product` | Manages product catalog, inventory, categories | `8082` |
| `order` | Handles order placement, order history, status tracking | `8083` |
| `management` | Admin-level operations (manage users/products/orders) | `8084` |
| `ecom-microservice` | Central/orchestrating service (or API gateway) | `8080` |

> Update the ports/descriptions above to match your actual `application.properties` / `application.yml` files.

## 🚀 Getting Started

### Prerequisites

Make sure you have installed:

- Java 17 or higher (`java -version`)
- Maven 3.8+ (`mvn -version`)
- MySQL/PostgreSQL running locally (or update to use Docker)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/abishekr19/Springboot.git
cd Springboot
```

### 2. Configure the Database

For each service (`user`, `product`, `order`, `management`), update the database credentials in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Build Each Service

Navigate into each service folder and build it with Maven:

```bash
cd user
mvn clean install

cd ../product
mvn clean install

cd ../order
mvn clean install

cd ../management
mvn clean install

cd ../ecom-microservice
mvn clean install
```

### 4. Run Each Service

Run each service in a separate terminal (start in this order if one depends on another, e.g. discovery/gateway first):

```bash
# Terminal 1 - User Service
cd user
mvn spring-boot:run

# Terminal 2 - Product Service
cd product
mvn spring-boot:run

# Terminal 3 - Order Service
cd order
mvn spring-boot:run

# Terminal 4 - Management Service
cd management
mvn spring-boot:run

# Terminal 5 - Ecom Microservice (Gateway/Orchestrator)
cd ecom-microservice
mvn spring-boot:run
```

Alternatively, run the generated JAR directly after building:

```bash
java -jar target/<service-name>-0.0.1-SNAPSHOT.jar
```

### 5. Verify

Once all services are up, check they're responding:

```bash
curl http://localhost:8081/actuator/health   # user service
curl http://localhost:8082/actuator/health   # product service
curl http://localhost:8083/actuator/health   # order service
curl http://localhost:8084/actuator/health   # management service
curl http://localhost:8080/actuator/health   # ecom-microservice
```

## 📖 API Documentation

If Swagger/OpenAPI is enabled, each service exposes docs at:

```
http://localhost:<port>/swagger-ui.html
```

## 🧪 Running Tests

```bash
mvn test
```

Run this inside each service's folder to execute its test suite.

## 🐳 Docker (Optional)

If you containerize the services, you can add a `docker-compose.yml` at the root to spin up all services + databases together:

```bash
docker-compose up --build
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "Add your feature"`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

## 📄 License

This project currently has no license specified. Consider adding one (e.g., MIT) so others know how they can use your code.

## 👤 Author

**Abishek R**
GitHub: [@abishekr19](https://github.com/abishekr19)
