# 📘 SOFTWARE DEVELOPMENT PROCESS

## Microservices System – Engineering Workflow

---

# 1. 🎯 PURPOSE

Define a standardized development process to:

* Ensure consistent workflow
* Reduce ambiguity
* Enable scalable team collaboration

---

# 2. 🧭 PROCESS FLOW

```text
Idea → Requirement → Business Analysis → System Design → Data Design → API Design → Implementation → Testing → Deployment → Monitoring
```

---

# 3. 📌 CORE PRINCIPLES

* Không code khi chưa có API specification
* Không design khi chưa có requirement rõ ràng
* Mỗi phase phải có deliverables cụ thể
* Mỗi deliverable phải được review

---

# 4. 🧩 PHASE DEFINITIONS

---

## 4.1 IDEA & PROBLEM DEFINITION

**Objective**
Xác định bài toán và giá trị hệ thống

**Input**

* Market need
* Stakeholder input

**Output**

* Problem Statement
* Product Vision

**Owner**

* Product Owner

**Exit Criteria**

* Problem rõ ràng
* Vision được approve

---

## 4.2 REQUIREMENT ANALYSIS

**Objective**
Định nghĩa yêu cầu hệ thống

**Input**

* Product Vision

**Output**

* SRS (Functional + Non-functional)

**Owner**

* Business Analyst

**Exit Criteria**

* Không còn ambiguity
* Được review & approve

---

## 4.3 BUSINESS ANALYSIS

**Objective**
Phân tích logic nghiệp vụ

**Input**

* SRS

**Output**

* Use Cases
* Business Flow

**Owner**

* Business Analyst

**Exit Criteria**

* Flow rõ ràng, không mâu thuẫn

---

## 4.4 SYSTEM DESIGN

**Objective**
Thiết kế kiến trúc hệ thống

**Input**

* Business Flow

**Output**

* Architecture Diagram
* Service Design

**Owner**

* System Architect

**Exit Criteria**

* Design được review

---

## 4.5 DATA DESIGN

**Objective**
Thiết kế dữ liệu

**Input**

* Service Design

**Output**

* Database Schema
* ERD

**Owner**

* Backend Lead

**Exit Criteria**

* Schema validated

---

## 4.6 API DESIGN

**Objective**
Thiết kế giao tiếp hệ thống

**Input**

* Service Design
* Data Schema

**Output**

* OpenAPI Specification

**Owner**

* Backend / Architect

**Exit Criteria**

* API rõ ràng, không conflict

---

## 4.7 IMPLEMENTATION

**Objective**
Xây dựng hệ thống

**Input**

* API Spec
* Design

**Output**

* Source code

**Owner**

* Developers

**Exit Criteria**

* Code complete
* Code reviewed

---

## 4.8 TESTING

**Objective**
Đảm bảo chất lượng

**Input**

* Source code

**Output**

* Test Report

**Owner**

* QA

**Exit Criteria**

* Test pass

---

## 4.9 DEPLOYMENT

**Objective**
Triển khai hệ thống

**Input**

* Tested build

**Output**

* Running system

**Owner**

* DevOps

**Exit Criteria**

* System stable

---

## 4.10 MONITORING

**Objective**
Vận hành hệ thống

**Output**

* Logs
* Metrics

**Owner**

* DevOps + Dev

---

# 5. 🔄 WORKFLOW RULES

* Mỗi phase phải hoàn thành trước khi chuyển phase tiếp theo
* Thay đổi phải update tài liệu liên quan
* Code phải tuân theo API specification

---

# 6. 🎯 DEFINITION OF READY (DoR)

Một phase chỉ được bắt đầu khi:

* Input đã đầy đủ
* Dependencies đã rõ

---

# 7. 🎯 DEFINITION OF DONE (DoD)

Một phase hoàn thành khi:

* Deliverables tồn tại
* Được review
* Có thể sử dụng cho phase tiếp theo

---
