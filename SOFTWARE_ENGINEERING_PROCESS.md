# 📘 SOFTWARE ENGINEERING PROCESS

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 TỔNG QUAN QUY TRÌNH

Toàn bộ dự án được chia thành 6 giai đoạn:

1. Idea & Problem Definition
2. Requirement Analysis
3. System Design (High-level → Low-level)
4. Planning & Task Breakdown
5. Implementation
6. Testing & Delivery

👉 Nguyên tắc:

* Không code khi chưa xong design
* Không design khi chưa rõ business

---

# 2. 🧠 GIAI ĐOẠN 1 – IDEA & PROBLEM DEFINITION

## Mục tiêu

Xác định:

* Bài toán là gì?
* Ai là người dùng?
* Giá trị hệ thống mang lại?

---

## Output cần có

* Problem Statement
* User Personas
* High-level Features

---

## Áp dụng vào project

### Problem

Người dùng cần:

* Mua sản phẩm (sách, quần áo)
* Đặt dịch vụ

### Solution

Xây dựng hệ thống:

* Unified platform (multi-domain)
* Scalable (microservices)

---

# 3. 📊 GIAI ĐOẠN 2 – REQUIREMENT ANALYSIS

## 3.1 Functional Requirements

### User

* Đăng ký / đăng nhập
* Xem sản phẩm
* Đặt hàng
* Đặt dịch vụ

### Admin

* Quản lý sản phẩm
* Quản lý đơn hàng

---

## 3.2 Non-functional Requirements

* Scalability
* Availability
* Performance
* Security (JWT)

---

## Output

* SRS (Software Requirement Specification)

---

# 4. 🏗️ GIAI ĐOẠN 3 – SYSTEM DESIGN

---

## 4.1 High-Level Design (HLD)

### Kiến trúc

* Microservices
* API Gateway
* Event-driven

---

## 4.2 Service Decomposition

### Nguyên tắc chia:

* Theo business domain
* High cohesion – low coupling

---

### Services

| Service      | Responsibility |
| ------------ | -------------- |
| API Gateway  | Routing        |
| Auth         | Authentication |
| User         | Profile        |
| Product      | Product        |
| Order        | Order          |
| Payment      | Payment        |
| Booking      | Booking        |
| Notification | Async events   |

---

## 4.3 Data Design

* Database per service
* Không share DB

---

## 4.4 Communication Design

### Sync:

* REST API

### Async:

* RabbitMQ

---

## 4.5 Low-Level Design (LLD)

Mỗi service cần:

* Controller
* Service layer
* Repository
* DTO
* Entity

---

## Output

* Architecture Diagram
* API Design
* Database Schema

---

# 5. 🗂️ GIAI ĐOẠN 4 – PLANNING & TASK BREAKDOWN

---

## 5.1 Chia phase

### Phase 1 – Core services

* Auth
* Product
* Order

### Phase 2 – Gateway + Docker

### Phase 3 – Event-driven

### Phase 4 – Booking + Notification

---

## 5.2 Task breakdown (ví dụ Auth Service)

* Setup project
* Design DB
* Implement register API
* Implement login API
* JWT
* Test API

---

## 5.3 Phân công (nếu có team)

| Role         | Responsibility |
| ------------ | -------------- |
| Backend Dev  | Services       |
| Frontend Dev | UI             |
| DevOps       | Docker         |
| Tech Lead    | Design         |

---

## 5.4 Workflow làm việc

* Git flow:

  * main
  * develop
  * feature/*
* Code review bắt buộc

---

## Output

* Task list (Jira / Trello)
* Sprint plan

---

# 6. 💻 GIAI ĐOẠN 5 – IMPLEMENTATION

---

## 6.1 Nguyên tắc

* Code theo design
* Không tự ý thay đổi kiến trúc
* Viết clean code

---

## 6.2 Thứ tự triển khai

1. Auth Service
2. Product Service
3. Order Service
4. API Gateway
5. Docker
6. RabbitMQ
7. Booking
8. Notification

---

## 6.3 Coding standard

* Layered architecture
* Exception handling
* Logging

---

# 7. 🧪 GIAI ĐOẠN 6 – TESTING & DELIVERY

---

## 7.1 Testing

* Unit test
* Integration test
* API test (Postman)

---

## 7.2 Deployment

* Docker Compose

---

## 7.3 Documentation

* README
* API docs (Swagger)
* Architecture docs

---

# 8. 🔄 QUY TRÌNH LÀM VIỆC (TEAM FLOW)

---

## Flow chuẩn

1. Nhận requirement
2. Phân tích
3. Design
4. Review design
5. Code
6. Code review
7. Test
8. Merge

---

## Nguyên tắc quan trọng

* Không code khi chưa rõ requirement
* Không merge khi chưa review
* Mỗi feature phải test

---

# 9. 🎯 TƯ DUY SYSTEM ARCHITECT

---

## Khi thiết kế luôn hỏi:

* Service này có cần tồn tại riêng không?
* Có scale riêng không?
* Có thể tách DB không?

---

## Trade-off

| Quyết định    | Lợi ích   | Chi phí        |
| ------------- | --------- | -------------- |
| Microservices | Scale tốt | Complexity cao |
| Event-driven  | Async     | Debug khó      |

---

# 10. 📌 KẾT LUẬN

Quy trình này đảm bảo:

* Làm việc có hệ thống
* Không bị “code theo cảm hứng”
* Có thể scale thành team thật

👉 Đây chính là cách làm việc của:

* Senior Developer
* Tech Lead
* System Architect
