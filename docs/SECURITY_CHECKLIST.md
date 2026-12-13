# Production Security & Release Readiness Checklist – TTJobs

Danh sách kiểm tra bảo mật và sẵn sàng phát hành trước khi triển khai **TTJobs** lên môi trường staging hoặc production.

---

## 1. Bí mật & Biến môi trường (Secrets & Environment)

- [ ] Đã thay thế toàn bộ giá trị `CHANGE_ME` trong `.env` (tạo từ `.env.example`).
- [ ] `JWT_SECRET` là chuỗi ngẫu nhiên tối thiểu 32 ký tự ASCII, không dùng lại giá trị mặc định hay giá trị trong CI.
- [ ] `POSTGRES_PASSWORD` đủ mạnh và không công khai cổng `5432` ra internet.
- [ ] File `.env` và mọi khóa bí mật **không** nằm trong Git history (`.gitignore` đã chặn).

## 2. Mạng, HTTPS & CORS

- [ ] `TTJOBS_APP_BASE_URL` và `TTJOBS_CORS_ALLOWED_ORIGINS` chỉ cho phép đúng domain HTTPS production (không dùng wildcard `*`).
- [ ] Toàn bộ lưu lượng frontend, `/api` và WebSocket `/ws` đi qua **HTTPS/WSS** để bảo vệ JWT token và kích hoạt API camera/microphone cho phòng phỏng vấn 1-1.
- [ ] `VITE_ENABLE_DEMO_FALLBACK=false` trên bản build production.

## 3. Phân quyền & Dữ liệu người dùng (Authorization & Privacy)

- [ ] Kiểm tra xác thực phân quyền giữa 3 vai trò `CANDIDATE`, `RECRUITER`, `ADMIN` (xem `SecurityAuthorizationIntegrationTest.java`).
- [ ] Chỉ thành viên hợp lệ của hội thoại hoặc lịch phỏng vấn mới được tải tệp đính kèm chat và tham gia phòng phỏng vấn (`/api/interviews/{id}/rooms/*`).
- [ ] Cấu hình `CLOUDINARY_*` riêng cho môi trường production; kiểm tra giới hạn dung lượng & định dạng file CV/avatar.
- [ ] Giữ `TTJOBS_EMAIL_ENABLED=false` cho tới khi kiểm thử xong thông tin SMTP hợp lệ.

## 4. Kiểm chứng CI & Smoke Test trước khi phát hành

- [ ] Backend tests pass: `cd backend && ./mvnw test`
- [ ] Frontend build & unit tests pass: `cd frontend && npm ci && npm run build && npm test`
- [ ] Smoke check Docker Compose pass: trang chủ trả về `TTJobs`, `/actuator/health` là `UP`, và `GET /api/jobs` trả về JSON array hợp lệ.
