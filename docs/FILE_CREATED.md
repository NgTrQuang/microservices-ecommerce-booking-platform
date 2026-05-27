CHUỖI FILE TẠO THÀNH:

IDEA
 ↓
PROCESS.md
 ↓
SERVICE_DESIGN.md
 ↓
DATA_SCHEMA.md
 ↓
API_SPEC.md
 ↓
EXECUTION_GUIDE.md
 ↓
QUALITY.md
 ↓
ADR.md (song song)
 ↓
ARCHITECTURE_KNOWLEDGE.md (song song)

🥇 1. PROCESS.md

👉 Sinh ra từ:

Tư duy làm việc của bạn

👉 Trả lời:

Làm theo quy trình nào?

👉 Không phụ thuộc file khác

🥈 2. SERVICE_DESIGN.md ⭐

👉 Sinh ra từ:

Idea + Requirement

👉 Trả lời:

Hệ thống gồm những gì?

👉 Đây là file gốc quan trọng nhất

🥉 3. DATA_SCHEMA.md

👉 Sinh ra từ:

SERVICE_DESIGN

👉 Vì:

Mỗi service cần DB
🧩 4. API_SPEC.md ⭐

👉 Sinh ra từ:

SERVICE_DESIGN + DATA_SCHEMA

👉 Vì:

API phải dựa trên:
Business logic
Data structure
🛠️ 5. EXECUTION_GUIDE.md

👉 Sinh ra từ:

SERVICE_DESIGN + API_SPEC

👉 Vì:

Phải biết:
Build cái gì
Build theo thứ tự nào
📏 6. QUALITY.md

👉 Sinh ra từ:

Kinh nghiệm + yêu cầu hệ thống

👉 Không phụ thuộc trực tiếp

🧾 7. ADR.md

👉 Sinh ra trong quá trình:

Design

👉 Ghi lại:

Quyết định kiến trúc
📘 8. ARCHITECTURE_KNOWLEDGE.md

👉 Sinh ra từ:

Tổng hợp kiến thức

👉 Không bắt buộc để build, nhưng:

Rất quan trọng để hiểu sâu

CHUỖI QUAN TRỌNG NHẤT (DEV FLOW):

SERVICE DESIGN
      ↓
DATA SCHEMA
      ↓
API SPEC
      ↓
EXECUTION GUIDE
      ↓
CODE

Đây là pipeline thực sự để dev/AI code