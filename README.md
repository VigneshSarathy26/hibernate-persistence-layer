# Hibernate Advanced Persistence Module
![Java](https://img.shields.io/badge/Java-17-orange)
![Hibernate](https://img.shields.io/badge/Hibernate-6.4-red)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Ansible](https://img.shields.io/badge/Ansible-Automation-black)

A dedicated persistence module showcasing advanced Hibernate mappings and multi-database support. This project demonstrates high-performance relational mapping strategies, data auditing with Envers, and a hybrid SQL/NoSQL persistence model.

## 🛠 Tech Stack
| Category | Technology |
| :--- | :--- |
| **Core Framework** | Spring Boot 3.2, Hibernate 6.4 |
| **Relational DBs** | MySQL 8.0, PostgreSQL 15, Oracle XE |
| **NoSQL DB** | MongoDB (Product Reviews) |
| **Caching** | Ehcache 3 (L2 Cache via JCache) |
| **Auditing** | Hibernate Envers (Data Versioning) |
| **Config Mgmt** | Ansible (Automated Deployment) |
| **Reverse Proxy** | Nginx (Reverse Proxy & Load Balancing) |
| **Documentation** | SpringDoc OpenAPI (Swagger UI) |

## 🏗 Key Features
- **Advanced Mappings**: Inheritance (JOINED strategy), Soft Deletes, and Optimistic Locking.
- **Hybrid Persistence**: Seamless integration of SQL (JPA) and NoSQL (MongoDB) in a single service layer.
- **Data Auditing**: Automatic history tracking with Hibernate Envers.
- **Performance**: Second-level caching (L2) to minimize database round-trips.
- **Infrastructure-as-Code**: Automated provisioning using Docker Compose and Ansible.

## 📂 Project Structure
```text
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/api/
│   │   │   ├── config/         # Multi-DB & Cache configurations
│   │   │   ├── controller/     # REST Endpoints
│   │   │   ├── dto/            # Data Transfer Objects
│   │   │   ├── exception/      # Global error handling
│   │   │   ├── mapper/         # MapStruct Mappers
│   │   │   ├── model/          # JPA Entities & Mongo Documents
│   │   │   ├── repository/     # SQL & NoSQL Repositories
│   │   │   ├── service/        # Hybrid Business Logic
│   │   │   └── EcommerceApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/   # Portable Flyway Migrations
├── ansible/                    # Automated Deployment Playbooks
├── tests/                      # Cypress E2E Testing Suite
├── compose.yaml                # Multi-DB Infrastructure setup
├── Dockerfile                  # Multi-stage optimized build
└── nginx.conf                  # Reverse proxy configuration
```

## 🚀 Quick Start
### Prerequisites
- Docker & Docker Compose
- Java 17 (Optional, for local dev)

### Deployment (Docker)
```bash
# Clone and spin up the multi-database stack
git clone <repo-url>
cd hibernate-persistence-layer
docker compose up -d --build
```
*The stack includes built-in health checks and will wait for databases (MySQL, Postgres, Oracle) to be ready before starting the application.*

### Local Development (Maven)
You can also run the application locally by targeting a specific database profile:
```bash
# Run with MySQL profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev,mysql

# Run with PostgreSQL profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev,postgres
```

## 🔍 How to Verify Output
Once the application is running, you can verify the system through several layers:

### 1. Check Service Logs
Monitor the startup process and database connectivity:
```bash
docker compose logs -f app
```

### 2. Verify API Output
Use `curl` or any API client to test the hybrid persistence layer:
```bash
# Fetch products (SQL) and their reviews (NoSQL)
curl -X GET http://localhost/api/products
```

### 3. Check Database Health
The infrastructure includes built-in health checks. You can verify the status of all containers:
```bash
docker compose ps
```

## 🧪 Testing & Quality
As per standard enterprise Java practices, this project incorporates the following quality gates:

| Category | Tools | Command |
| :--- | :--- | :--- |
| **Unit Testing** | JUnit 5, AssertJ | `mvn test` |
| **E2E Testing** | Cypress | `cd tests && npm run e2e` |
| **Linting** | Checkstyle, SpotBugs | `mvn compile checkstyle:check` |
| **Build Tool** | Maven | `mvn clean install` |

### Running E2E Tests
1. Ensure the stack is up: `docker compose up -d`
2. Initialize and run Cypress:
   ```bash
   cd tests
   npm install
   npm run e2e
   ```

## 📥 API Reference
Access the interactive API documentation once the services are running:

- **Swagger UI**: `http://localhost/swagger-ui.html`
- **OpenAPI Spec**: `http://localhost/v3/api-docs`

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **GET** | `/api/products` | Retrieve all products (cached + aggregated reviews) |
| **POST** | `/api/products/{id}/reviews` | Add a NoSQL review to a SQL-based product |

### Sample Output (GET /api/products)
```json
[
  {
    "id": 1,
    "name": "GAMING LAPTOP",
    "description": "High-performance gaming laptop with advanced cooling.",
    "price": 1499.99,
    "status": "AVAILABLE",
    "categories": ["Electronics", "Computers"],
    "reviews": [
      {
        "customerEmail": "user@example.com",
        "comment": "Amazing performance!",
        "rating": 5
      }
    ]
  }
]
```

## 🔧 Troubleshooting
> [!IMPORTANT]
> **Oracle XE Startup**: Oracle XE can take several minutes to initialize. The application uses a Docker health check to wait for the database, but you may see initial connection retries in the logs.

- **App stays in 'unhealthy' state**: Check logs with `docker compose logs -f app`. It usually means one of the three SQL databases is still initializing.
- **Nginx returns 502**: The Spring Boot application is still booting. Wait a few seconds for the upstream service to become available.
- **Database Port Conflicts**: Ensure ports `3306` (MySQL), `5432` (Postgres), `1521` (Oracle), and `27017` (Mongo) are not in use.