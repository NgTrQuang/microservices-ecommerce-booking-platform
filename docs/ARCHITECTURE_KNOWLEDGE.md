# 📘 ARCHITECTURE KNOWLEDGE

---

# 1. MICROSERVICES

## Ưu điểm

* Scale độc lập
* Dễ mở rộng

## Nhược điểm

* Complexity cao
* Khó debug

---

# 2. EVENT-DRIVEN ARCHITECTURE

## Mô hình

* Producer → Broker → Consumer

## Ưu điểm

* Async
* Loose coupling

---

# 3. API GATEWAY

## Vai trò

* Entry point
* Auth handling

---

# 4. DATABASE PER SERVICE

## Nguyên tắc

* Không share DB
* Không join cross-service

---

# 5. TRADE-OFF

| Quyết định    | Lợi ích | Chi phí    |
| ------------- | ------- | ---------- |
| Microservices | Scale   | Complexity |
| Event-driven  | Async   | Debug khó  |

---
