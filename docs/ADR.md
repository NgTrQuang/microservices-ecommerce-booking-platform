# 📘 ARCHITECTURE DECISION RECORD (ADR)

---

## ADR-001: Use Microservices Architecture

### Context

Hệ thống cần scale và mở rộng nhiều domain

### Decision

Sử dụng kiến trúc microservices

### Consequences

* (+) Scale tốt
* (-) Complexity cao

---

## ADR-002: Separate Auth Service

### Context

Authentication là core concern

### Decision

Tách Auth thành service riêng

### Consequences

* (+) Dễ scale
* (-) Tăng số service

---

## ADR-003: Use RabbitMQ for Event-driven

### Context

Cần async communication

### Decision

Sử dụng RabbitMQ

### Consequences

* (+) Decouple services
* (-) Debug khó hơn

---

## ADR-004: Database per Service

### Context

Tránh coupling

### Decision

Mỗi service có DB riêng

### Consequences

* (+) Independent
* (-) Data duplication

---
