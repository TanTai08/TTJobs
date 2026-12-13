# TTJobs trên Linux · Bản core

Cần Git, Docker Engine, Compose v2.24.4 trở lên và curl. Thực hiện bước sao chép cấu hình một lần khi clone mới.

```bash
git clone https://github.com/TanTai08/TTJobs.git
cd TTJobs
cp .env.example .env
```

Điền thông số trong [README](README.md) trước khi chạy. Dùng cùng hai tệp Compose khi khởi động, xem trạng thái và dừng.

```bash
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env config --quiet
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env up -d --build --wait
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env ps
curl -fsS http://127.0.0.1:8088/ > /dev/null
curl -fsS 'http://127.0.0.1:8088/api/jobs?size=1'
```

Cổng mặc định chỉ mở trên loopback. Để dùng HTTPS và WebSocket, làm theo [hướng dẫn bàn giao](docs/TECHNICAL_HANDOFF.md). Kiểm tra health backend trong mạng Docker. Khi đổi HTTP_PORT, thay 8088 tương ứng trong các lệnh kiểm tra.

## Vận hành

Xem log và sao lưu trước khi thay đổi phiên bản. Kiểm tra tệp sao lưu và giữ ngoài repository.

```bash
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env logs --tail 100 backend nginx
docker exec ttjobs-postgres sh -c 'pg_dump -U "$POSTGRES_USER" "$POSTGRES_DB"' > "../ttjobs-$(date +%Y%m%d-%H%M%S).sql"
```

Dừng khi đã kết thúc demo. Lệnh giữ lại volume dữ liệu.

```bash
docker compose -f docker-compose.prod.yml -f docker-compose.core.yml --env-file .env down
```

Xem [mô hình Linux mở rộng](LINUX_DEPLOYMENT.md) khi có đủ mã nguồn AI và các model.
