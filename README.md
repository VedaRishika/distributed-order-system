# Distributed Order Processing System

## Overview

A distributed event-driven order processing platform built using Spring Boot microservices, PostgreSQL, Redis, and asynchronous worker services.

The system decouples order creation from inventory processing using Redis-based message queues and a dedicated worker service, enabling scalable and resilient order fulfillment workflows.

## Architecture

Client → Order Service → Redis Queue → Worker Service → Inventory Service → PostgreSQL

## Features

* Distributed microservice architecture
* Asynchronous order processing
* Redis-backed message queue
* Inventory reservation workflow
* PostgreSQL persistence
* Inter-service communication using REST APIs
* Order status tracking
* Error handling and failure recovery

## Technology Stack

* Java 17
* Spring Boot
* PostgreSQL
* Redis
* Maven
* Spring Data JPA
* WebClient

## Example Workflow

1. User creates an order.
2. Order Service stores the order in PostgreSQL.
3. Order ID is pushed to a Redis queue.
4. Worker Service consumes the queue.
5. Worker Service calls Inventory Service.
6. Inventory is reserved if stock is available.
7. Order status is updated to COMPLETED or FAILED.

## Future Enhancements

* Docker Compose deployment
* Apache Kafka integration
* Dead Letter Queue (DLQ)
* Retry mechanisms
* Circuit Breakers (Resilience4j)
* API Gateway
* JWT Authentication
* Distributed Tracing
* Monitoring and Metrics
