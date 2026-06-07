# Distributed Order Processing Platform

A scalable distributed order processing platform built using Spring Boot microservices, Redis message queues, and PostgreSQL. The system demonstrates asynchronous order handling, inter-service communication, inventory validation, and event-driven processing patterns commonly used in modern backend architectures.

## Overview

Traditional monolithic applications often struggle to handle high volumes of concurrent order requests. This project addresses that challenge by decomposing the workflow into independent microservices that communicate asynchronously through a Redis-based queue.

The platform accepts customer orders, publishes them to a message queue, processes them in a dedicated worker service, validates inventory through a separate inventory service, and updates order status in a PostgreSQL database.

This architecture improves scalability, fault isolation, and system responsiveness while modeling real-world distributed systems used in e-commerce and enterprise applications.

---

## Architecture

```text
                    ┌─────────────────┐
                    │     Client      │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │  Order Service  │
                    │     :8080       │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │      Redis      │
                    │   Message Queue │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │ Worker Service  │
                    │     :8081       │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │ Inventory Service│
                    │      :8082      │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │   PostgreSQL    │
                    └─────────────────┘
```

---

## Microservices

### Order Service

Responsibilities:

* Accept customer orders through REST APIs
* Persist order information
* Publish order IDs to Redis queues
* Track order lifecycle and status updates

Technologies:

* Spring Boot
* Spring Data JPA
* PostgreSQL
* Redis

---

### Worker Service

Responsibilities:

* Consume order events from Redis
* Process orders asynchronously
* Invoke Inventory Service through REST APIs
* Update order status based on inventory availability
* Handle failures and retries

Technologies:

* Spring Boot
* Redis
* WebClient
* Scheduled Background Workers

---

### Inventory Service

Responsibilities:

* Maintain inventory records
* Validate product availability
* Reserve inventory upon successful order processing
* Update stock quantities

Technologies:

* Spring Boot
* Spring Data JPA
* PostgreSQL

---

## Key Features

### Asynchronous Processing

Orders are processed asynchronously through Redis queues, preventing long-running operations from blocking client requests.

### Event-Driven Workflow

Order creation triggers an event that is consumed independently by worker services.

### Inventory Reservation

Inventory is validated and reserved automatically during order processing.

### Fault Tolerance

The architecture supports retry mechanisms and can be extended with Dead Letter Queues (DLQ) for failed messages.

### Microservice Communication

Services communicate through REST APIs, demonstrating service-to-service interaction patterns.

### Database Persistence

All order and inventory data is persisted using PostgreSQL.

---

## Technology Stack

### Backend

* Java 21
* Spring Boot 3
* Spring Data JPA
* Spring Web
* Spring WebFlux

### Messaging

* Redis

### Database

* PostgreSQL

### Build Tools

* Maven

### API Testing

* Postman

### Version Control

* Git
* GitHub

---

## Order Processing Flow

### Step 1: Create Order

Client submits an order:

```http
POST /orders
```

Example:

```json
{
  "userId": 999,
  "productId": 1
}
```

---

### Step 2: Queue Order

The Order Service stores the order and pushes its ID into Redis.

---

### Step 3: Process Order

The Worker Service consumes the order ID from Redis.

---

### Step 4: Validate Inventory

Worker Service calls Inventory Service:

```http
POST /inventory/reserve/{productId}
```

---

### Step 5: Reserve Inventory

Inventory Service:

* Checks stock availability
* Reduces quantity
* Returns reservation status

---

### Step 6: Update Order Status

Worker Service updates the order:

```text
PENDING → PROCESSING → COMPLETED
```

or

```text
PENDING → FAILED
```

---

## Running the Project

### Start PostgreSQL

Ensure PostgreSQL is running locally.

### Start Redis

```bash
redis-server
```

### Start Inventory Service

```bash
cd inventoryservice
./mvnw spring-boot:run
```

### Start Order Service

```bash
cd orderservice
./mvnw spring-boot:run
```

### Start Worker Service

```bash
cd workerservice
./mvnw spring-boot:run
```

---

## Example API Request

```http
POST http://localhost:8080/orders
```

Request Body:

```json
{
  "userId": 999,
  "productId": 1
}
```

Response:

```json
{
  "id": 5,
  "status": "PENDING"
}
```

---

## Future Enhancements

* Docker Compose deployment
* Apache Kafka integration
* Dead Letter Queue (DLQ)
* Distributed tracing with OpenTelemetry
* API Gateway
* Service Discovery
* Circuit Breaker patterns
* Kubernetes deployment
* Prometheus & Grafana monitoring
* Authentication and Authorization

---

## Learning Outcomes

This project demonstrates practical experience with:

* Distributed Systems
* Microservices Architecture
* Event-Driven Design
* Asynchronous Processing
* Message Queues
* Service-to-Service Communication
* Database Persistence
* Backend Scalability Patterns
* Fault-Tolerant System Design

---

## Author

VedaRishika Reddy Nalla

Master's in Computer Science
University of Cincinnati

Actively seeking Software Engineering opportunities focused on backend systems, distributed architectures, and cloud-native development.
