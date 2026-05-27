# 📘 PROJECT PLAN

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 Mục tiêu dự án

Xây dựng hệ thống đa domain gồm:

* E-commerce (bán sách, quần áo)
* Service Booking (đặt dịch vụ)

Theo kiến trúc:

* Microservices
* Event-driven
* Containerized (Docker)

---

# 2. 🧠 Tư duy thiết kế (Design Thinking)

## 2.1 Vấn đề từ hệ thống cũ (Monolith)

* Code tightly coupled
* Khó scale từng module
* Deploy toàn hệ thống khi thay đổi nhỏ
* Khó tích hợp real-time và async processing

---

## 2.2 Mục tiêu kiến trúc mới

* Tách domain rõ ràng
* Scale độc lập từng service
* Cho phép async communication (RabbitMQ)
* Dễ maintain và mở rộng

---

# 3. 🧩 Phân tích Domain (QUAN TRỌNG)

## 3.1 Các domain chính

| Domain       | Mô tả                    |
| ------------ | ------------------------ |
| Identity     | Xác thực người dùng      |
| User         | Thông tin người dùng     |
| Product      | Sản phẩm (sách, quần áo) |
| Order        | Đơn hàng                 |
| Payment      | Thanh toán               |
| Booking      | Đặt dịch vụ              |
| Notification | Thông báo                |

---

## 3.2 Nguyên tắc chia service

Mỗi service phải:

* Có **business logic riêng**
* Có **database riêng**
* Có thể **deploy độc lập**

---

# 4. 🏗️ DANH SÁCH SERVICES (FINAL)

---

## 4.1 API Gateway (Node.js)

### Vai trò

* Entry point duy nhất cho client

### Chức năng

* Routing request
* Authentication middleware (JWT)
* Rate limiting

### Vì sao tách?

* Tránh client gọi trực tiếp từng service
* Centralize security & logging

---

## 4.2 Auth Service (Java - Spring Boot)

### Chức năng

* Đăng ký / đăng nhập
* JWT / refresh token

### Vì sao tách?

* Security là critical → cần độc lập
* Dễ scale khi user tăng

---

## 4.3 User Service (Java)

### Chức năng

* Quản lý profile
* Role (user / provider)

### Vì sao tách?

* Tránh phụ thuộc Auth
* Cho phép mở rộng profile (avatar, info...)

---

## 4.4 Product Service (Java)

### Chức năng

* Quản lý sản phẩm:

  * Sách
  * Quần áo

### Vì sao gộp?

* Cùng domain “product”
* Tránh duplication logic

---

## 4.5 Order Service (Java)

### Chức năng

* Tạo đơn hàng
* Quản lý trạng thái

### Vì sao tách?

* Business logic phức tạp
* Có lifecycle riêng (pending → paid → shipped)

---

## 4.6 Payment Service (Java)

### Chức năng

* Xử lý thanh toán (PayPal mock/real)

### Vì sao tách?

* Transaction quan trọng
* Có thể thay đổi provider (PayPal → Stripe)

---

## 4.7 Booking Service (Node.js)

### Chức năng

* Đặt dịch vụ
* Quản lý trạng thái booking

### Vì sao dùng Node.js?

* Phù hợp real-time
* Event-driven tốt

---

## 4.8 Notification Service (Node.js)

### Chức năng

* Gửi thông báo:

  * WebSocket
  * Email mock

### Vì sao tách?

* Async processing
* Không làm chậm hệ thống chính

---

# 5. 🔄 GIAO TIẾP GIỮA SERVICES

---

## 5.1 REST (Sync)

* Dùng cho:

  * Query
  * Auth

---

## 5.2 Event-driven (RabbitMQ)

### Flow ví dụ:

Order Created
→ publish event
→ Notification Service nhận

### Vì sao dùng RabbitMQ?

* Giảm coupling
* Không block request
* Dễ scale

---

# 6. 🗄️ DATABASE DESIGN

## Nguyên tắc:

👉 Database per service

| Service      | Database       |
| ------------ | -------------- |
| Auth         | PostgreSQL     |
| User         | PostgreSQL     |
| Product      | PostgreSQL     |
| Order        | PostgreSQL     |
| Payment      | PostgreSQL     |
| Booking      | MongoDB        |
| Notification | Redis / Memory |

---

## Vì sao không dùng chung DB?

* Tránh coupling
* Tránh lock toàn hệ thống
* Dễ scale độc lập

---

# 7. 🐳 DOCKER ARCHITECTURE

## Mục tiêu

* Chạy toàn hệ thống bằng 1 lệnh

## Thành phần

* Mỗi service → 1 container
* RabbitMQ container
* Database containers

---

# 8. 📂 CẤU TRÚC PROJECT

```
microservices-platform/
│
├── gateway/
├── services/
│   ├── auth-service/
│   ├── user-service/
│   ├── product-service/
│   ├── order-service/
│   ├── payment-service/
│   ├── booking-service/
│   └── notification-service/
│
├── docker-compose.yml
├── docs/
└── README.md
```

---

# 9. 🗺️ ROADMAP TRIỂN KHAI

---

## Phase 1 – Refactor Monolith

* Tách Auth
* Tách Product
* Tách Order

---

## Phase 2 – API Gateway

* Routing
* JWT middleware

---

## Phase 3 – Docker

* Dockerfile
* docker-compose

---

## Phase 4 – RabbitMQ

* Publish event
* Subscribe event

---

## Phase 5 – Booking Service

* Service mới (Node.js)

---

## Phase 6 – Notification

* Event handling
* WebSocket

---

## Phase 7 – Testing

* Postman
* End-to-end flow

---

# 10. ⚠️ RỦI RO & GIẢI PHÁP

| Rủi ro                | Giải pháp                           |
| --------------------- | ----------------------------------- |
| Service giao tiếp lỗi | Retry + logging                     |
| Debug khó             | Centralized logging                 |
| Data inconsistency    | Event-driven + eventual consistency |

---

# 11. 🎯 KẾT LUẬN

Hệ thống:

* Tách biệt rõ ràng
* Có khả năng mở rộng cao
* Phù hợp thực tế production

Đây không chỉ là project demo mà là:
👉 nền tảng có thể phát triển thành sản phẩm thật
