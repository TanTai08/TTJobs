# Hướng dẫn xử lý sự cố triển khai TTJobs (Deployment Troubleshooting)

Tài liệu tổng hợp các lỗi thường gặp khi chạy cục bộ hoặc triển khai **TTJobs** qua Docker Compose + Nginx và cách khắc phục nhanh.

---

## 1. Backend không khởi động được do PostgreSQL / Flyway

- **Triệu chứng:** `Connection refused` hoặc `FlywayValidateException` khi chạy `./mvnw spring-boot:run` hoặc `docker compose up`.
- **Cách kiểm tra & xử lý:**
  1. Đảm bảo PostgreSQL 16 đang chạy và thông số `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD` khớp với `.env`.
  2. Kiểm tra log container backend:
     ```bash
     docker compose -f docker-compose.prod.yml logs --tail=100 backend
     ```
  3. Không sửa trực tiếp các file migration Flyway đã chạy trên database cũ; nếu đang dùng DB test local thì tạo lại volume sạch (`docker compose down -v`).

---

## 2. Lỗi CORS hoặc mất đăng nhập (401/403) giữa Frontend và Backend

- **Triệu chứng:** Trình duyệt báo `CORS policy blocked` hoặc API trả về `401 Unauthorized`.
- **Cách kiểm tra & xử lý:**
  1. Đảm bảo `TTJOBS_CORS_ALLOWED_ORIGINS` và `TTJOBS_APP_BASE_URL` trong `.env` khớp chính xác domain (gồm cả `https://`, không dư dấu `/` ở cuối).
  2. Kiểm tra `JWT_SECRET` có tối thiểu **32 ký tự ASCII ngẫu nhiên** và không đổi giữa các lần restart nếu muốn giữ phiên đăng nhập cũ.
  3. Kiểm tra endpoint sức khỏe:
     ```bash
     curl -fsS http://127.0.0.1:8088/actuator/health
     ```

---

## 3. WebSocket (`/ws`) không kết nối được qua Nginx

- **Triệu chứng:** Tin nhắn realtime không cập nhật ngay hoặc console báo lỗi `WebSocket handshake failed`.
- **Cách kiểm tra & xử lý:**
  1. Xác nhận cấu hình reverse proxy trong `deploy/nginx/ttjobs.conf` đã chuyển tiếp đầy đủ header:
     - `Upgrade: $http_upgrade`
     - `Connection: "upgrade"`
  2. Nếu chạy HTTPS, đảm bảo frontend kết nối qua `wss://` thay vì `ws://`.

---

## 4. Phòng phỏng vấn 1-1 (`/interviews/:interviewId/room`) không mở được Camera / Micro

- **Triệu chứng:** Trình duyệt từ chối `navigator.mediaDevices.getUserMedia` hoặc 2 bên không thấy video khi khác mạng.
- **Cách kiểm tra & xử lý:**
  1. Trình duyệt yêu cầu **HTTPS (Secure Context)** cho WebRTC ngoại trừ `localhost`. Đảm bảo domain production đã cấu hình SSL/TLS hợp lệ.
  2. Nếu ứng viên và nhà tuyển dụng ở sau NAT/firewall khác nhau, cần cấu hình thêm máy chủ **TURN** bên cạnh STUN.

---

## 5. Lỗi tải ảnh / CV hoặc gửi email

- **Upload ảnh thất bại:** Kiểm tra đủ các biến `CLOUDINARY_*` trong `.env`.
- **Lỗi SMTP khi bật email:** Giữ `TTJOBS_EMAIL_ENABLED=false` cho đến khi xác thực xong thông số SMTP thực tế.
