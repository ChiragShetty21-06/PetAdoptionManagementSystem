# Pet Adoption Management System – Docker Deployment

This guide describes how to run the full system using Docker and Docker Compose.

## Prerequisites

- **Docker Engine** installed
- **Docker Compose** (v2+)
- **Resources:** 8 CPU cores, 16 GB RAM, 100 GB disk recommended
- **Network:** Access to clone the repo and pull base images

## Quick Start

From the `PetAdoptionManagementSystem` directory (same folder as `docker-compose.yml`):

```bash
# Build and start all containers
docker-compose up -d --build

# View logs
docker-compose logs -f

# Stop all
docker-compose down
```

## Architecture

| Component          | Container name                 | Port  | Description                    |
|-------------------|---------------------------------|-------|--------------------------------|
| MySQL             | pet-adoption-mysql             | 3306  | Database (persistent volume)   |
| Eureka Server     | pet-adoption-eureka            | 9050  | Service registry               |
| API Gateway       | pet-adoption-gateway           | 9060  | Routes to microservices        |
| Security Service  | pet-adoption-security          | 9030  | Auth & JWT                     |
| Pet Service       | pet-adoption-pet-service       | 8080  | Pet profiles                   |
| Adopter Service   | pet-adoption-adopter-service   | 8090  | Adopter management             |
| Adoption Service  | pet-adoption-adoption-service  | 9010  | Adoption workflow              |
| Medical Service   | pet-adoption-medical-service   | 9020  | Medical & vaccination          |
| Validation Service| pet-adoption-validation-service| 9040  | Business rules                 |
| Frontend Service  | pet-adoption-frontend          | 9000  | Thymeleaf UI                   |

- **Network:** `pet-adoption-network` (bridge)
- **Volume:** `mysql-data` for MySQL persistence

## Deployment Steps (Detailed)

### 1. Clone and go to project root

```bash
git clone <repository-url>
cd PetAdoptionManagementSystem
```

### 2. (Optional) Configure environment

Copy `.env.example` to `.env` and set `MYSQL_ROOT_PASSWORD`, `MYSQL_DATABASE`, etc. if you need non-default values.

### 3. Build images

```bash
docker-compose build
```

Or build and start in one step:

```bash
docker-compose up -d --build
```

### 4. Startup order

Compose starts services in dependency order:

1. **MySQL** – with health check  
2. **Eureka Server** – after MySQL is healthy  
3. **API Gateway, Security, Pet, Adopter, Adoption, Medical, Validation** – after Eureka  
4. **Frontend** – after Eureka and API Gateway  

### 5. Verify

- **Eureka dashboard:** http://localhost:9050  
- **Frontend (Thymeleaf):** http://localhost:9000  
- **API Gateway:** http://localhost:9060  

Ensure all microservices appear in Eureka after 1–2 minutes.

### 6. Health checks

- Confirm all containers: `docker-compose ps`
- Check logs: `docker-compose logs -f [service_name]`
- Test login and role-based access via Security Service and API Gateway

## Building a single service

Example for Pet Service:

```bash
docker-compose build pet-service
docker-compose up -d pet-service
```

## Cleanup

```bash
# Stop and remove containers (keeps volumes)
docker-compose down

# Remove containers and mysql-data volume
docker-compose down -v
```

## Troubleshooting

- **Services not registering in Eureka:** Wait 1–2 minutes and ensure Eureka is reachable at `http://eureka-server:9050/eureka` from other containers.
- **DB connection errors:** Ensure MySQL is healthy (`docker-compose ps`) and that `SPRING_DATASOURCE_*` in compose match MySQL credentials.
- **Feign / inter-service calls:** Feign clients use Eureka service names (e.g. `PetService`, `SecurityService`). No hardcoded `url` is used so discovery works in Docker.

## Security note

Change `MYSQL_ROOT_PASSWORD` and any JWT or app secrets for non-local environments; use `.env` or a secrets manager and do not commit real credentials.
