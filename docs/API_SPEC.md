# 📘 API SPECIFICATION

## Microservices E-Commerce & Booking Platform

---

# 1. 🎯 COMMON RESPONSE FORMAT

```json
{
  "success": true,
  "data": {},
  "message": "string"
}
```

---

# 2. 🔐 AUTH SERVICE

---

## POST /auth/register

### Request

```json
{
  "email": "string",
  "password": "string"
}
```

### Response

```json
{
  "success": true,
  "data": {
    "user_id": "uuid"
  }
}
```

---

## POST /auth/login

### Request

```json
{
  "email": "string",
  "password": "string"
}
```

### Response

```json
{
  "success": true,
  "data": {
    "token": "jwt"
  }
}
```

---

# 3. 📦 PRODUCT SERVICE

---

## GET /products

### Response

```json
{
  "success": true,
  "data": [
    {
      "id": "uuid",
      "name": "string",
      "price": 100
    }
  ]
}
```

---

## POST /products

### Request

```json
{
  "name": "string",
  "price": 100,
  "stock": 10
}
```

---

# 4. 🛒 ORDER SERVICE

---

## POST /orders

### Request

```json
{
  "user_id": "uuid",
  "items": [
    {
      "product_id": "uuid",
      "quantity": 1
    }
  ]
}
```

### Response

```json
{
  "success": true,
  "data": {
    "order_id": "uuid"
  }
}
```

---

## GET /orders/{id}

### Response

```json
{
  "success": true,
  "data": {
    "id": "uuid",
    "status": "CREATED",
    "total_price": 200
  }
}
```

---

# 5. 💳 PAYMENT SERVICE

---

## POST /payments

### Request

```json
{
  "order_id": "uuid",
  "amount": 200
}
```

---

# 6. ⚠️ RULES

* Tất cả API phải theo format chung
* Không trả raw data
* Phải validate input

---
