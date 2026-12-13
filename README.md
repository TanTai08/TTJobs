# TTJobs

TTJobs kết nối ứng viên và nhà tuyển dụng bằng React, Spring Boot và PostgreSQL. Bản bàn giao chạy bốn dịch vụ gồm Nginx, backend, PostgreSQL và Redis. Mã nguồn frontend nằm trong `frontend/`.

## Chạy bản demo từ thư mục gốc

Dùng Docker Compose v2.24.4 trở lên. Sao chép `.env.example` thành `.env` nếu chưa có. Thay các giá trị `CHANGE_ME`, đặt mật khẩu PostgreSQL và JWT_SECRET ngẫu nhiên ít nhất 32 ký tự ASCII. Giữ `.env` ngoài Git. Với local, đặt HTTP_PORT=8088 và dùng `http://127.0.0.1:8088` cho TTJOBS_PUBLIC_URL, TTJOBS_APP_BASE_URL và TTJOBS_CORS_ALLOWED_ORIGINS. Khi triển khai HTTPS, dùng origin HTTPS thực tế cho ba biến này.

```bash
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env config --quiet
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env up -d --build --wait
curl -fsS "http://127.0.0.1:8088/api/jobs?size=1"
```

Mở [trang chủ](http://127.0.0.1:8088/). Cần có nguồn AI riêng để chạy cấu hình đầy đủ. Bản core chạy được khi thiếu thư mục `ai-service/`. Dùng CV tạo trong TTJobs cho demo. Tải tệp PDF cần Cloudinary đã cấu hình.

### Dữ liệu mẫu

Chỉ chạy trên database demo sau khi Flyway hoàn thành. Lệnh Bash dưới đây lấy thông tin kết nối từ container PostgreSQL.

```bash
docker exec -i ttjobs-postgres sh -c 'psql -v ON_ERROR_STOP=1 -U "$POSTGRES_USER" -d "$POSTGRES_DB"' < backend/src/main/resources/db/sample/seed_100_companies_all_categories.sql
```

## Phát triển và kiểm thử

Dùng Java 17, Node.js 22 và database riêng cho test. Thiết lập datasource và JWT theo [hướng dẫn backend](docs/BACKEND_DATABASE.md). Chạy từng khối từ thư mục gốc trong terminal riêng. Dừng bản Docker core nếu dùng cùng cổng hoặc tên container.

```bash
cd backend
./mvnw test
./mvnw spring-boot:run
```

```bash
cd frontend
npm ci
npm test
npm run build
VITE_API_BASE_URL=http://localhost:8080 npm run dev
```

## Hồ sơ bàn giao

- [Kiến trúc, PowerShell và HTTPS](docs/TECHNICAL_HANDOFF.md) · [Linux core](QUICK_START_LINUX.md) · [API](docs/API_REFERENCE.md)
- [Kiểm thử ứng viên](docs/TEST_MATRIX_CANDIDATE.md) · [Nhà tuyển dụng](docs/RECRUITER_UAT_EVIDENCE.md) · [UAT hai vai trò](docs/UAT_DEMO_TWO_ROLES.md)
- [Kanban](https://github.com/users/TanTai08/projects/11/views/1) · [Bàn giao](docs/PROJECT_HANDOFF_EVIDENCE.md) · [Release](https://github.com/TanTai08/TTJobs/releases)

## Production deployment

Production checklist:

- Set `JWT_SECRET` to a random value of at least 32 ASCII characters.
- Set `POSTGRES_PASSWORD` to a strong password.
- Set `TTJOBS_APP_BASE_URL` and `TTJOBS_CORS_ALLOWED_ORIGINS` to the public HTTPS domain.
- Keep `VITE_ENABLE_DEMO_FALLBACK=false`.
- Keep `TTJOBS_EMAIL_ENABLED=false` until SMTP credentials are valid.
- Configure `CLOUDINARY_*` before using image upload in production.
- Serve the site through HTTPS. Browser camera/microphone APIs for interview rooms require a secure context.
- Add a TURN server later if WebRTC users are often on different networks/NAT.

## Key URLs

- Frontend: `http://localhost:5173` in development
- Backend health: `/actuator/health`
- API base: `/api`
- WebSocket endpoint: `/ws`
- Interview room route: `/interviews/:interviewId/room`

## Deployment Files

- `.env.example`: complete environment template
- `docker-compose.prod.yml`: production-oriented local build stack
- `docker-compose.images.yml`: image-based stack for prebuilt images
- `deploy/nginx/ttjobs.conf`: frontend, API, and WebSocket reverse proxy
