# 📘 DATA SCHEMA

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 OVERVIEW

Mỗi service sở hữu database riêng:

* Auth DB
* User DB
* Product DB
* Order DB
* Payment DB
* Booking DB

---

# 2. 🗄️ AUTH SERVICE DB

### Table: users

| Field      | Type     | Description     |
| ---------- | -------- | --------------- |
| id         | UUID     | User ID         |
| email      | string   | Login email     |
| password   | string   | Hashed password |
| role       | string   | User role       |
| created_at | datetime | Created time    |

---

# 3. 🗄️ USER SERVICE DB

### Table: profiles

| Field   | Type   |
| ------- | ------ |
| id      | UUID   |
| user_id | UUID   |
| name    | string |
| phone   | string |
| address | string |

---

# 4. 🗄️ PRODUCT SERVICE DB

### Table: products

| Field      | Type     |
| ---------- | -------- |
| id         | UUID     |
| name       | string   |
| price      | decimal  |
| stock      | int      |
| created_at | datetime |

---

# 5. 🗄️ ORDER SERVICE DB

### Table: orders

| Field       | Type     |
| ----------- | -------- |
| id          | UUID     |
| user_id     | UUID     |
| status      | string   |
| total_price | decimal  |
| created_at  | datetime |

---

### Table: order_items

| Field      | Type    |
| ---------- | ------- |
| id         | UUID    |
| order_id   | UUID    |
| product_id | UUID    |
| quantity   | int     |
| price      | decimal |

---

# 6. 🗄️ PAYMENT SERVICE DB

### Table: payments

| Field    | Type    |
| -------- | ------- |
| id       | UUID    |
| order_id | UUID    |
| amount   | decimal |
| status   | string  |
| method   | string  |

---

# 7. 🗄️ BOOKING SERVICE DB

### Table: bookings

| Field        | Type     |
| ------------ | -------- |
| id           | UUID     |
| user_id      | UUID     |
| service_name | string   |
| booking_time | datetime |
| status       | string   |

---

# 8. ⚠️ DATA RULES

* Không join giữa database khác service
* Không foreign key cross-service
* Chỉ lưu ID của entity khác service

---

# 9. 🔄 DATA COMMUNICATION

* Lấy thông tin qua API
* Hoặc qua event (RabbitMQ)

---
