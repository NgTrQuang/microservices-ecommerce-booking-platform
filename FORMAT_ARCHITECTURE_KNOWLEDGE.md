# 📘 ARCHITECTURE KNOWLEDGE BASE

## Microservices System Design Principles

---

# 1. 🎯 MỤC ĐÍCH

Tài liệu này giải thích:

* Vì sao hệ thống được thiết kế theo cách hiện tại
* Các pattern và nguyên lý áp dụng

👉 Dùng để:

* Onboard team
* Review design
* Trả lời phỏng vấn

---

# 2. 🧠 MICROSERVICES ARCHITECTURE

## 2.1 Định nghĩa

Hệ thống được chia thành nhiều service nhỏ:

* Deploy độc lập
* Có database riêng

---

## 2.2 Khi nào nên dùng?

* System lớn
* Cần scale
* Nhiều domain

---

## 2.3 Trade-off

| Lợi ích        | Nhược điểm     |
| -------------- | -------------- |
| Scale tốt      | Complexity cao |
| Deploy độc lập | Debug khó      |

---

# 3. 🔀 DOMAIN-DRIVEN DESIGN (DDD - BASIC)

## 3.1 Nguyên tắc

Chia service theo:

* Business domain
* Không theo technical layer

---

## 3.2 Áp dụng

* Product → riêng
* Order → riêng
* Payment → riêng

---

## 3.3 Vì sao không gộp?

👉 Tránh:

* Tight coupling
* Khó maintain

---

# 4. 🌐 API GATEWAY PATTERN

## 4.1 Vai trò

* Entry point duy nhất

---

## 4.2 Lợi ích

* Centralized auth
* Logging
* Rate limit

---

## 4.3 Trade-off

* Single point of failure (có thể scale)

---

# 5. 🔄 EVENT-DRIVEN ARCHITECTURE

## 5.1 Khái niệm

Service giao tiếp qua event:

* Publish / Subscribe

---

## 5.2 Khi dùng?

* Notification
* Order processing
* Async tasks

---

## 5.3 Vì sao dùng?

* Không block request
* Loose coupling

---

## 5.4 Nhược điểm

* Debug khó
* Eventual consistency

---

# 6. 🐰 RABBITMQ (MESSAGE QUEUE)

## 6.1 Vai trò

* Message broker

---

## 6.2 Flow

Producer → Queue → Consumer

---

## 6.3 Lợi ích

* Retry
* Decouple services

---

# 7. 🗄️ DATABASE PER SERVICE

## 7.1 Nguyên tắc

Mỗi service:

* DB riêng

---

## 7.2 Vì sao?

* Tránh dependency
* Scale độc lập

---

## 7.3 Nhược điểm

* Data duplication
* Sync phức tạp

---

# 8. 🔐 JWT AUTHENTICATION

## 8.1 Cách hoạt động

* User login → nhận token
* Token gửi mỗi request

---

## 8.2 Vì sao dùng?

* Stateless
* Phù hợp microservices

---

# 9. 🐳 DOCKER

## 9.1 Vai trò

* Container hóa service

---

## 9.2 Lợi ích

* Consistent environment
* Deploy dễ

---

# 10. ⚖️ TRADE-OFF TỔNG HỢP

| Quyết định          | Lý do     |
| ------------------- | --------- |
| Microservices       | Scale     |
| Node.js cho Gateway | I/O nhanh |
| Java cho core       | Stability |
| RabbitMQ            | Async     |
| MongoDB cho booking | Flexible  |

---

# 11. 🎯 NGUYÊN TẮC THIẾT KẾ CHUNG

* High cohesion
* Low coupling
* Single responsibility
* Stateless service

---

# 12. 📌 KẾT LUẬN

Tất cả quyết định kiến trúc đều dựa trên:
👉 Khả năng mở rộng
👉 Tính linh hoạt
👉 Khả năng bảo trì

Không có giải pháp “tốt nhất”, chỉ có:
👉 giải pháp “phù hợp nhất”
