## Mô tả thay đổi (Summary)

- Mô tả ngắn gọn mục đích của Pull Request này.
- Liên kết Issue (nếu có): `Closes #...`

## Loại thay đổi (Type of Change)

- [ ] `feat`: Tính năng mới
- [ ] `fix`: Sửa lỗi
- [ ] `docs`: Tài liệu / minh chứng kiểm thử
- [ ] `test`: Bổ sung hoặc cập nhật test
- [ ] `chore` / `refactor`: Cấu hình, dọn dẹp mã nguồn

## Kiểm tra trước khi merge (Checklist)

- [ ] Backend tests pass (`cd backend && ./mvnw test`) – nếu có chỉnh sửa backend
- [ ] Frontend build & unit tests pass (`cd frontend && npm run build`) – nếu có chỉnh sửa frontend
- [ ] Không commit thông tin nhạy cảm (`.env`, mật khẩu, JWT secret, API key)
- [ ] Thay đổi có phạm vi rõ ràng, không ảnh hưởng ngoài ý muốn tới luồng đang hoạt động
