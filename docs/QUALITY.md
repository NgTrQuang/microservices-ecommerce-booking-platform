# 📘 QUALITY STANDARD

## Microservices Engineering

---

# 1. 🎯 PURPOSE

Define quality standards to:

* Ensure consistency
* Maintain system reliability
* Reduce bugs

---

# 2. ✅ DEFINITION OF DONE (DoD)

Một task được coi là hoàn thành khi:

* Code hoạt động đúng
* Có unit test (nếu cần)
* API đúng theo spec
* Có logging
* Được code review
* Không có lỗi nghiêm trọng

---

# 3. 💻 CODE QUALITY

* Clean code
* Không hardcode
* Tách layer rõ ràng
* Proper error handling

---

# 4. 🔌 API QUALITY

* Tuân theo API spec
* Response format thống nhất
* Validate input
* Sử dụng HTTP status đúng

---

# 5. 🗄️ DATA QUALITY

* Không truy cập DB service khác
* Không join cross-service
* Data consistent

---

# 6. 🧪 TESTING QUALITY

* Test các flow chính
* Test edge case
* API test bằng Postman

---

# 7. 🔍 CODE REVIEW CHECKLIST

Trước khi merge phải kiểm tra:

* Code có đúng design không?
* Có bug logic không?
* Có xử lý error chưa?
* Có log chưa?

---

# 8. 📡 SYSTEM QUALITY

* Không crash
* Có logging
* Có thể debug

---

# 9. ⚠️ RULES

* Không merge nếu chưa review
* Không deploy nếu chưa test
* Không bỏ qua validation

---
