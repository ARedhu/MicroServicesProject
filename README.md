## ⚙️ Mircoservices and Kafka


<h2>Microservices with Spring Boot & Spring Cloud</h2>

This project demonstrates the implementation of microservices architecture using Spring Boot, Spring Cloud, and various distributed system tools.

The primary objective is to understand how microservices communicate, discover each other, handle failures, manage configurations, and maintain observability.

## 📚 Concepts Covered

### 1. Microservices Architecture
- Dividing an application into independent, loosely coupled services.
- Each service can be developed, deployed, and scaled independently.
- Implemented Student Service and Course Service.

### 2. Service Registry & Discovery
- Maintains information about available service instances.
- Eureka Server acts as a centralized service registry.
- Eureka Clients register themselves and discover other services.
- Eliminates the need for hardcoded service URLs.

### 3. Inter-Service Communication — OpenFeign
- Declarative REST client for communication between microservices.
- Reduces boilerplate code using `@FeignClient`.
- Integrates with service discovery and load balancing.

### 4. API Gateway — Spring Cloud Gateway
- Acts as a single entry point for incoming client requests.
- Routes requests to appropriate microservices.
- Handles cross-cutting concerns such as authentication and logging.

### 5. Load Balancing
- Distributes incoming requests across multiple instances of a service.
- Improves scalability and availability.
- Implemented using Spring Cloud LoadBalancer.

### 6. Fault Tolerance — Resilience4j

| Pattern | Purpose |
|---------|---------|
| Retry | Retries temporarily failed operations. |
| Timeout | Limits the waiting time for an operation. |
| Rate Limiting | Restricts the number of permitted requests. |
| Circuit Breaker | Prevents repeated calls to failing services. |
| Fallback | Provides an alternative response when an operation fails. |

Circuit Breaker States:
- CLOSED: Requests are allowed normally.
- OPEN: Requests are blocked.
- HALF_OPEN: Limited requests are allowed to check recovery.

### 7. API Gateway Filters
- Global Filters: Applied across all gateway routes.
- Gateway Filters: Applied to specific routes.
- Custom Filters: Used for JWT authentication, request mutation, and logging.

### 8. Centralized Configuration — Spring Cloud Config
- Manages configurations of multiple microservices centrally.
- Uses a GitHub repository as the configuration source.
- Supports environment-specific configurations and runtime refresh.

Configuration Flow:
GitHub Repository → Config Server → Microservices

### 9. Distributed Tracing — Micrometer & Zipkin
- Tracks a request as it travels across multiple microservices.
- Trace ID identifies the complete distributed request.
- Span ID identifies an individual operation within a trace.
- Zipkin visualizes request flow, latency, and service dependencies.

### 10. Centralized Logging — ELK Stack
- Collects logs from multiple microservices at a central location.
- Filebeat: Collects and forwards logs.
- Logstash: Processes and transforms logs.
- Elasticsearch: Stores and indexes logs.
- Kibana: Visualizes and searches logs.

Logging Flow:
Microservices → Filebeat → Logstash → Elasticsearch → Kibana


---

---




<h2>Kafka and Schema Registry</h2>

<p align="center">
  <img src="images/kafka-architecture.png" width="800" alt="Kafka Architecture">
</p>

### Key Notes

- Consumer will take the data from Kafka store and from that data a key as well. With the help of that key it can derive the schema(structure of data) from the schema registry. And, deserialize the data.
- **Avro:** This is basically a framework that helps us to generate this schema.