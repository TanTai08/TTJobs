# Hướng dẫn đóng góp vào TTJobs (Contributing Guide)

Cảm ơn bạn đã đóng góp cho dự án **TTJobs**. Để giữ nhánh `main` luôn ổn định và vượt qua toàn bộ kiểm tra CI (`.github/workflows/ci-cd.yml`), vui lòng tuân thủ quy trình dưới đây.

## 1. Quy ước nhánh (Branching)

Tạo nhánh mới từ `main` với tiền tố phù hợp:

- `feat/<mo-ta-ngan>` – Tính năng mới
- `fix/<mo-ta-ngan>` – Sửa lỗi
- `docs/<mo-ta-ngan>` – Tài liệu, test matrix, hướng dẫn
- `test/<mo-ta-ngan>` – Bổ sung unit test / integration test
- `chore/<mo-ta-ngan>` – Cấu hình repo, CI/CD, tooling

## 2. Quy ước Commit Message

Sử dụng Conventional Commits ngắn gọn, rõ ràng:

- `feat(frontend): ...`
- `fix(backend): ...`
- `docs: ...`
- `test(frontend): ...`
- `chore: ...`

## 3. Kiểm tra cục bộ trước khi mở Pull Request

### Backend (Java 17 + PostgreSQL)
```bash
cd backend
./mvnw test
```

### Frontend (Node.js 20+)
```bash
cd frontend
npm ci
npm run build
npm test
```

## 4. Quy tắc an toàn

- **Không commit** file `.env` thực tế, mật khẩu, JWT secret, hoặc khóa API.
- Giữ mỗi Pull Request tập trung vào một mục tiêu cụ thể để dễ review và rollback nếu cần.
- Đảm bảo toàn bộ job trong GitHub Actions (`test`, `frontend-build`, `core-smoke`) đều xanh trước khi merge vào `main`.
