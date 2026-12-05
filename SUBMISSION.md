# Problem 1 - High-Precision Bond Pricing Engine

**Candidate Name:** Manjushree R G  
**Institution & Roll Identifier:** Madras Institute of Technology, Anna University - 2023503524
**GitHub Repository Link:** https://github.com/Manjushree-12/High-Precision-Bond-Pricing-Engine 
**Target Commit Hash:** 637fe8fd37d5f7aac5b17eeebc13283b58b1f341  

## 1. Problem Definition

The objective is to develop a high-precision bond pricing engine that calculates bond valuation, financial risk metrics and estimated demand. The system integrates bond reference data, market information, financial conventions and cash-flow schedules to produce valuation results.

## 2. Solution Approach with Use Case

The application follows a microservices-based approach.

**User workflow:**
1. The user accesses the React dashboard.
2. The user selects a bond and enters valuation inputs.
3. The Valuation Orchestrator coordinates the backend services.
4. Bond data, market quotes, conventions and cash flows are retrieved.
5. The Pricing Service calculates bond prices.
6. Risk and Demand Analytics services calculate additional metrics.
7. The final valuation is displayed and stored for historical retrieval.

Independent services provide modularity and easier maintenance, while introducing additional inter-service communication overhead.

## 3. User Interface Design

A React.js dashboard provides bond valuation inputs and displays pricing results, risk metrics, demand estimates and valuation history. The frontend communicates with the backend through REST APIs.

## 4. System Architecture & Technical Approach

The system consists of eight independent Spring Boot services:

- Bond Master Service
- Market Data Service
- Convention Service
- Cash Flow Service
- Pricing Service
- Risk Analytics Service
- Demand Analytics Service
- Valuation Orchestrator

The pricing calculation uses discounted future cash flows:

\[
PV_i=\frac{CF_i}{(1+y/m)^{mt_i}}
\]

where \(CF_i\) is the future cash flow, \(y\) is the annual yield, \(m\) is the compounding frequency and \(t_i\) is the time to payment in years.

Risk analytics calculates Macaulay Duration, Modified Duration, DV01 and Convexity. Demand estimation uses price elasticity to estimate changes in demand.

**Technology:** Java 21, Spring Boot, React.js, Vite, PostgreSQL 18, Spring Data JPA, Hibernate, Docker and Docker Compose.

## 5. Invariants, Concurrency & Edge Conditions

Validation covers invalid yields, empty cash-flow lists, missing inputs, invalid demand parameters, zero prices and negative estimated demand. Tests also verify pricing behaviour under yield changes, settlement-date cash-flow exclusion, duration relationships and DV01 consistency.

PostgreSQL persistence supports valuation history. Independent services isolate business responsibilities.

## 6. Empirical Benchmarks & Performance Metrics

Development environment: Windows 11, Docker Desktop, Docker Engine 29.10.1, Docker Compose 5.8.1, Java 21 and PostgreSQL 18.

All eight Maven service test suites passed during development.

A sample corporate bond valuation:

- ISIN: INE005A01036
- Coupon: 8% semi-annual
- Market yield: 9%
- Face value: INR 10,000
- Clean price: 9663.648642
- Dirty price: 10004.952990
- Macaulay Duration: 3.426337
- Modified Duration: 3.278792
- DV01: 3.280416
- Convexity: 13.663179

Dedicated latency and throughput benchmarks have not yet been measured.

## 7. Trade-Off Analysis & Scalability Limits

Microservices improve modularity and independent deployment but introduce network latency and service coordination overhead. At 10x workload, database connection pooling, indexing, caching, asynchronous processing and horizontal service scaling can help address bottlenecks.

## 8. AI Assistance Audit Log

**AI tools used:**
- ChatGPT: Development guidance, debugging, test-case design, documentation and architecture discussions.
- Napkin AI: Generating the system architecture diagram.

**Flawed AI suggestion and correction:**
An initial AI suggestion treated zero market yield as invalid. This was incorrect because zero yield is a valid bond-pricing input. The validation logic was corrected to allow zero yield and reject negative yields. Corresponding test coverage was added.

AI-generated suggestions and outputs were reviewed and verified before implementation.


