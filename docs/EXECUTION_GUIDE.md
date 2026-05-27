# 📘 EXECUTION GUIDE

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 OBJECTIVE

Triển khai hệ thống theo thiết kế:

* Microservices
* API-driven
* Event-driven

---

# 2. 🗺️ DEVELOPMENT STRATEGY

* Build từ core → mở rộng
* Mỗi phase phải chạy được
* Không code khi chưa có API spec

---

# 3. 🧱 PHASE BREAKDOWN

---

## Phase 1 – Core System

### Scope

* Auth Service
* Product Service
* Order Service

### Goal

* User login
* Xem sản phẩm
* Đặt hàng

---

## Phase 2 – Gateway & Integration

### Scope

* API Gateway
* Service routing

### Goal

* Unified entry point

---

## Phase 3 – Infrastructure

### Scope

* Docker
* Database setup

### Goal

* System chạy bằng container

---

## Phase 4 – Async Processing

### Scope

* RabbitMQ
* Event-driven

### Goal

* Decouple services

---

## Phase 5 – Extended Features

### Scope

* Booking Service
* Notification Service

---

# 4. 📌 TASK TEMPLATE

Mỗi task phải có:

* Title
* Description
* Input
* Output
* Done Criteria

---

## Example

### Task: Implement Login API

* Input: API Spec
* Output: Endpoint hoạt động
* Done:

  * Trả JWT
  * Pass test
  * Có log

---

# 5. 🔄 DAILY WORKFLOW

1. Pick task
2. Check API spec
3. Implement
4. Test
5. Create Pull Request
6. Code Review
7. Merge

---

# 6. ⚠️ RULES

* Không code khi chưa có API spec
* Không merge khi chưa review
* Không deploy khi chưa test

---

# 7. 🎯 MILESTONES

| Phase   | Output            |
| ------- | ----------------- |
| Phase 1 | Core system chạy  |
| Phase 2 | Gateway hoạt động |
| Phase 3 | Dockerized        |
| Phase 4 | Event-driven      |
| Phase 5 | Full system       |

---
