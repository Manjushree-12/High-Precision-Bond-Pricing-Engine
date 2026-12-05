# High-Precision Bond Pricing Engine

A microservices-based bond valuation platform designed to calculate bond prices, analyze financial risk and estimate demand using price elasticity.

## Project Overview

The High-Precision Bond Pricing Engine is a backend-driven financial application that automates bond valuation through independent microservices. It integrates bond reference data, market quotes, financial conventions, cash-flow generation, pricing calculations, risk analytics and demand estimation.

The application provides a React-based dashboard for users to perform valuations and view historical results.

## System Architecture

The system follows a microservices architecture with eight independent Spring Boot services, a React frontend and PostgreSQL databases.

![High-Precision Bond Pricing Engine Architecture](docs/architecture.png)

## Key Features

- Bond reference data management.
- Market quote retrieval and management.
- Financial day-count and coupon conventions.
- Automated coupon and principal cash-flow generation.
- Bond clean price and dirty price calculation.
- Accrued interest calculation.
- Risk analytics including Macaulay Duration, Modified Duration, DV01 and Convexity.
- Demand estimation using price elasticity.
- Valuation history storage and retrieval.
- Containerized deployment using Docker Compose.

## Technology Stack

Frontend: React.js, Vite, JavaScript
Backend: Java 21, Spring Boot
Database: PostgreSQL 18
ORM: Spring Data JPA, Hibernate
API Communication: REST APIs
Containerization: Docker, Docker Compose
Web Server: Nginx
Testing: JUnit, Maven

## Microservices

Bond Master Service (Port 8081): Manages bond reference information.
Market Data Service (Port 8082): Retrieves and manages market quotes.
Convention Service (Port 8083): Handles financial conventions and day-count calculations.
Cash Flow Service (Port 8084): Generates coupon and principal cash-flow schedules.
Pricing Service (Port 8085): Calculates bond valuation, clean price and dirty price.
Risk Analytics Service (Port 8086): Calculates Macaulay Duration, Modified Duration, DV01 and Convexity.
Demand Analytics Service (Port 8087): Estimates demand using price elasticity.
Valuation Orchestrator (Port 8088): Coordinates the valuation workflow and manages valuation results.

## Database Design

The application uses PostgreSQL with logically separated databases:

- `bond_master_db`
- `market_data_db`
- `convention_db`
- `cash_flow_db`
- `valuation_db`

Valuation results are persisted to support historical retrieval.

## Prerequisites

Install the following:

- Docker Desktop
- Docker Compose
- Git

Docker Desktop must be running before starting the application.

## Running the Application

### 1. Clone the repository

```bash
git clone https://github.com/Manjushree-12/High-Precision-Bond-Pricing-Engine
cd Bond-Pricing-Engine
```

### 2. Configure the database password

In PowerShell:

```powershell
$env:DB_PASSWORD="Manjushree@2006"
```

Use the database password expected by your Docker Compose configuration.

### 3. Build and start the application

```bash
docker compose up -d --build
```

Docker Compose builds and starts the PostgreSQL database, frontend and backend services.

### 4. Access the application

Frontend:

```text
http://localhost:5173
```

Backend services:

Bond Master: http://localhost:8081
Market Data: http://localhost:8082
Convention: http://localhost:8083
Cash Flow: http://localhost:8084
Pricing: http://localhost:8085
Risk Analytics: http://localhost:8086
Demand Analytics: http://localhost:8087
Valuation Orchestrator: http://localhost:8088

### 5. Check running containers

```bash
docker compose ps
```

### 6. View application logs

```bash
docker compose logs -f
```

## Sample Valuation

A sample corporate bond valuation performed during development:

Bond ID: 5
ISIN: INE005A01036
Coupon Rate: 8%
Coupon Frequency: Semi-Annual
Market Yield: 9%
Face Value: ₹10,000

**Valuation results:**

Sample Valuation Results
Clean Price: 9663.648642
Dirty Price: 10004.952990
Accrued Interest: 341.304348
Macaulay Duration: 3.426337
Modified Duration: 3.278792
Convexity: 13.663179
DV01: 3.280416
Estimated Demand: 992.476681

These values are from a development valuation run and depend on the valuation and settlement dates and market inputs.

## Testing

Each Spring Boot service has its own Maven test suite.

Run the tests for an individual service:

```bash
cd pricing-service
.\mvnw.cmd test
```

Repeat for the other service directories.

All eight service test suites have passed during development.

## Data Persistence

PostgreSQL data is maintained using a Docker named volume.

To stop the application:

```bash
docker compose down
```

This preserves the named database volume.

**Note:** Avoid `docker compose down -v` unless you intentionally want to delete the persistent database volume.

## Repository Structure

```text
Bond-Pricing-Engine/
│
├── bond-master-service/
├── market-data-service/
├── convention-service/
├── cash-flow-service/
├── pricing-service/
├── risk-analytics-service/
├── demand-analytics-service/
├── valuation-orchestrator/
│
├── bond-valuation-frontend/
│
├── docker/
│   └── postgres/
│
├── docs/
│   └── architecture.png
│
├── docker-compose.yml
├── Dockerfile.backend
├── .gitignore
├── README.md
└── SUBMISSION.md
```

## Future Improvements

- Performance benchmarking under different workloads.
- Improved caching for frequently accessed reference and market data.
- Horizontal scaling of individual services.
- Expanded financial validation and stress testing.
- Monitoring and observability integration.

---

**Project:** High-Precision Bond Pricing Engine  
**Architecture:** Microservices  
**Deployment:** Docker Compose
