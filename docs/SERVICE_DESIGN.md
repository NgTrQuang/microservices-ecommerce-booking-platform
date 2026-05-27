# 📘 SERVICE DESIGN

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 SYSTEM OVERVIEW

Hệ thống bao gồm:

* E-commerce (Product, Order, Payment)
* Booking (Service booking)
* User management

Kiến trúc:

* Microservices
* API Gateway
* Event-driven (RabbitMQ)

---

# 2. 🧩 SERVICE LIST

| Service              | Responsibility                |
| -------------------- | ----------------------------- |
| API Gateway          | Routing, authentication entry |
| Auth Service         | Login, JWT                    |
| User Service         | User profile                  |
| Product Service      | Product management            |
| Order Service        | Order processing              |
| Payment Service      | Payment handling              |
| Booking Service      | Booking system                |
| Notification Service | Email / async events          |

---

# 3. 📦 SERVICE DETAILS

---

## 3.1 API Gateway

### Responsibility

* Entry point cho client
* Route request đến service

### Không làm

* Không chứa business logic

---

## 3.2 Auth Service

### Responsibility

* Register / Login
* JWT token

### Data

* User credentials

---

## 3.3 User Service

### Responsibility

* User profile
* User info

---

## 3.4 Product Service

### Responsibility

* CRUD product
* Product listing

---

## 3.5 Order Service

### Responsibility

* Tạo đơn hàng
* Quản lý trạng thái

---

## 3.6 Payment Service

### Responsibility

* Xử lý thanh toán
* Tích hợp PayPal

---

## 3.7 Booking Service

### Responsibility

* Đặt dịch vụ
* Quản lý lịch

---

## 3.8 Notification Service

### Responsibility

* Gửi email
* Xử lý async event

---

# 4. 🔌 COMMUNICATION DESIGN

---

## 4.1 Synchronous (REST)

* Gateway → Services
* Service ↔ Service (nếu cần)

---

## 4.2 Asynchronous (Event)

* Order → Payment
* Payment → Notification

---

# 5. 🗄️ DATA OWNERSHIP

* Mỗi service có database riêng
* Không truy cập DB của service khác

---

# 6. ⚠️ DESIGN RULES

* Không share database
* Không gọi service vòng tròn
* Không nhét nhiều domain vào 1 service

---
