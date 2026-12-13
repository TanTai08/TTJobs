# Kế hoạch UAT và diễn tập demo hai vai trò — Issue #16

> **Kết quả luồng chức năng:** 10/10 PASS (Candidate 5/5, Recruiter 5/5), có ảnh minh chứng theo từng mã ca và xác nhận nghiệm thu nội bộ của Technical Lead.
>
> **Nghiệm thu nội bộ ngày 13/12/2026.** QA báo cáo thêm 3/3 ca A01–A03 PASS. Cả 13 ca đã có [xác nhận của Hoàng Tấn Tài với tư cách stakeholder nội bộ](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669785537).

- **Người thực hiện:** `Txtien-225`
- **Repository:** [TanTai08/TTJobs](https://github.com/TanTai08/TTJobs)
- **Issue:** [#16 — UAT hai vai trò](https://github.com/TanTai08/TTJobs/issues/16)
- **Ngày ghi nhận:** 13/12/2026 (UTC+7)

## 1. Môi trường và baseline

| Hạng mục | Thông tin |
|---|---|
| Môi trường | Docker Compose + Cloudflare Tunnel |
| URL demo được Technical Lead cung cấp ngày 13/12 | [TTJobs — trang đăng nhập](https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login) |
| Địa chỉ local | `http://127.0.0.1:8088` |
| Git SHA tại máy chạy Docker do Technical Lead cung cấp | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` |

**Đối chiếu thanh địa chỉ trên ảnh #16 ngày 13/12/2026.** Cả 13 mã ca có ảnh hiển thị tên miền `dictionary-toolbox-hostel-registrar.trycloudflare.com`, khớp URL Tài cung cấp. C01–C05 hiển thị trang chủ, danh sách việc, tin 604 và lịch sử ứng tuyển. R01–R05 hiển thị trang chủ, danh sách hồ sơ và hồ sơ 10. A01 hiển thị đường dẫn `/recruiter/dashboard`, A02 hiển thị `/recruiter/applications/10`, A03 hiển thị trang chủ. Kết quả thao tác do QA báo cáo.

**Đối chiếu Docker ngày 13/12/2026.** Tấn Tài cung cấp kết quả `git rev-parse HEAD`, `docker compose ps` và `docker compose images` tại `D:\WebJob\TTJobs-https`. Cả bốn container đã chạy khoảng 3 giờ tại thời điểm kiểm tra.

| Thành phần | Kết quả trên máy demo | Đối chiếu |
|---|---|---|
| Git | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` | Trùng SHA checkout trong [hồ sơ ngày 04/12](https://github.com/TanTai08/TTJobs/issues/17#issuecomment-7398435468). |
| Nginx | `sha256:0fad6b09d7c67e84e41031f7fd29f5811d8977d049ea5194b58b88d1a629f4bf` | Khớp tiền tố `0fad6b09d7c67` ghi tại #17. Cổng local `127.0.0.1:8088` chuyển đến cổng 80. |
| Backend | Image ID `326ba8b6ed00`, trạng thái `healthy` | Nhãn Compose xác nhận dự án `ttjobs-https`, dịch vụ `backend`. Image không có nhãn `org.opencontainers.image.revision`. |
| PostgreSQL và Redis | `postgres:16.4` và `redis:7.4-alpine` | Cả hai đều báo `healthy`. |

Kết quả trên mô tả thời điểm chạy lệnh. [Dockerfile backend tại 7805b82](https://github.com/TanTai08/TTJobs/blob/7805b8289cc3c4e82de73d04ee29c54310ed0e4e/backend/Dockerfile) không tự gắn Git SHA vào image. Kết quả `docker image inspect 326ba8b6ed00 --format '{{json .Config.Labels}}'` cho thấy các nhãn Ubuntu 26.04 và Docker Compose 5.7.1. Trường `org.opencontainers.image.created` đi kèm thông tin Ubuntu không xác định ngày build TTJobs. Chưa có bằng chứng liên kết image backend với commit checkout.

## 2. Kết quả UAT — Candidate (5/5 PASS)

| ID | Thao tác | Kết quả ghi nhận | Minh chứng | Trạng thái |
|---|---|---|---|---|
| UAT-C01 | Đăng nhập bằng tài khoản Ứng viên | Đăng nhập thành công, vào đúng giao diện Ứng viên | [Ảnh C01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668609183) | **PASS** |
| UAT-C02 | Tìm việc theo từ khóa/vị trí | Mở trang tìm việc và tìm theo từ khóa/vị trí | [Ảnh C02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668618484) | **PASS** |
| UAT-C03 | Mở tin tuyển dụng | Mở một tin tuyển dụng đang hoạt động | [Ảnh C03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668631273) | **PASS** |
| UAT-C04 | Nộp hồ sơ bằng CV mẫu | Nộp hồ sơ cho tin tuyển dụng bằng CV mẫu | [Ảnh C04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668640462) | **PASS** |
| UAT-C05 | Kiểm tra danh sách hồ sơ đã nộp | Kiểm tra lịch sử/danh sách hồ sơ đã nộp | [Ảnh C05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668649254) | **PASS** |

## 3. Kết quả UAT — Recruiter (5/5 PASS)

| ID | Thao tác | Kết quả ghi nhận | Minh chứng | Trạng thái |
|---|---|---|---|---|
| UAT-R01 | Đăng nhập bằng tài khoản Nhà tuyển dụng | Đăng nhập thành công, vào đúng giao diện Nhà tuyển dụng | [Ảnh R01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668664566) | **PASS** |
| UAT-R02 | Mở danh sách hồ sơ ứng tuyển | Mở danh sách hồ sơ của tin đã dùng ở UAT-C04 | [Ảnh R02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668832375) | **PASS** |
| UAT-R03 | Mở chi tiết hồ sơ ứng viên | Mở chi tiết hồ sơ ứng viên | [Ảnh R03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668839743) | **PASS** |
| UAT-R04 | Cập nhật trạng thái hồ sơ | Cập nhật trạng thái sang trạng thái hợp lệ tiếp theo (ví dụ: Đang xem xét) | [Ảnh R04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668845757) | **PASS** |
| UAT-R05 | Tải lại/mở lại hồ sơ | Tải lại trang hoặc mở lại hồ sơ sau cập nhật | [Ảnh R05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668852101) | **PASS** |

## 4. Trình tự demo hai vai trò

1. Mở trang đăng nhập TTJobs.
2. Đăng nhập tài khoản Candidate; tìm một tin tuyển dụng đang mở.
3. Mở chi tiết tin, chọn CV và nộp hồ sơ.
4. Mở danh sách hồ sơ đã ứng tuyển để xác nhận hồ sơ được ghi nhận.
5. Đăng xuất Candidate; đăng nhập tài khoản Recruiter.
6. Mở danh sách hồ sơ ứng tuyển và tìm hồ sơ vừa nộp.
7. Mở chi tiết hồ sơ, cập nhật trạng thái.
8. Tải lại trang hoặc mở lại hồ sơ để xác nhận trạng thái được lưu.

## 5. Nhật ký kết quả

| Nhóm ca | Người thực hiện | Ngày/giờ ghi nhận | Kết quả | Minh chứng |
|---|---|---|---|---|
| UAT-C01–C05 | `Txtien-225` | 13/12/2026, khoảng 15:01–15:04 (UTC+7) | **5/5 PASS** | 5 comment ảnh tại Issue #16, liên kết ở Mục 2 |
| UAT-R01–R05 | `Txtien-225` | 13/12/2026, khoảng 15:05–15:19 (UTC+7) | **5/5 PASS** | 5 comment ảnh tại Issue #16, liên kết ở Mục 3 |
| UAT-A01 | `Txtien-225` | 13/12/2026, 15:49 (UTC+7) | QA báo cáo PASS; đã khớp tên miền | [Ảnh A01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669585233) |
| UAT-A02 | `Txtien-225` | 13/12/2026, 16:18 (UTC+7) | QA báo cáo PASS; đã khớp tên miền | [Ảnh A02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669626162) |
| UAT-A03 | `Txtien-225` | 13/12/2026, 16:20 (UTC+7) | QA báo cáo PASS; đã khớp tên miền | [Ảnh A03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669648900) |

*Thời gian trên được quy đổi từ timestamp comment GitHub (UTC) sang UTC+7; đây là thời điểm đăng comment minh chứng, không nhất thiết là thời điểm bắt đầu/kết thúc thao tác kiểm thử. Môi trường được ghi nhận cho phiên UAT ngày 13/12 theo thông tin Technical Lead cung cấp tại Mục 1; comment ảnh không gắn metadata URL/SHA riêng cho từng ca.*

## 6. Kiểm tra phân quyền và tính nhất quán (UAT-A01–A03)

| ID | Thao tác | Kết quả mong đợi | Kết quả QA ghi nhận | Minh chứng | Trạng thái |
|---|---|---|---|---|---|
| UAT-A01 | Dùng URL truy cập ứng dụng hoặc chức năng dành riêng cho Nhà tuyển dụng bằng tài khoản Candidate | Bị chặn/chuyển hướng phù hợp; Candidate không được xem hoặc sửa dữ liệu Recruiter | QA ghi nhận chuyển hướng phù hợp và Candidate không được xem/sửa dữ liệu Recruiter. | [Ảnh A01 và mô tả kết quả](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669585233) | **PASS — QA báo cáo; đã khớp tên miền, chờ xác minh commit build backend** |
| UAT-A02 | Dùng tài khoản Nhà tuyển dụng ngoài công ty để truy cập hoặc cập nhật hồ sơ ngoài phạm vi được phép | Không thể xem hoặc cập nhật dữ liệu ngoài công ty | QA ghi nhận không thể xem hoặc cập nhật dữ liệu ngoài phạm vi được phân quyền. | [Ảnh A02 và mô tả kết quả](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669626162) | **PASS — QA báo cáo; đã khớp tên miền, chờ xác minh commit build backend** |
| UAT-A03 | Kiểm tra dữ liệu/quyền của hai vai trò, không dùng chéo phiên hoặc dữ liệu trái quyền | Candidate và Recruiter được tách biệt về dữ liệu và quyền | QA báo cáo dữ liệu và quyền của hai vai trò được tách biệt, không dùng chéo phiên hoặc dữ liệu trái quyền. | [Ảnh A03 và mô tả kết quả](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669648900) | **PASS — QA báo cáo; đã khớp tên miền, chờ xác minh commit build backend** |

### Ghi chú phạm vi và xác nhận

- A01–A03 đã có comment ảnh mới ngày 13/12/2026 kèm mô tả kết quả QA; cập nhật này thay thế ghi chú cũ rằng cả ba ca chưa có bằng chứng.
- QA ghi nhận kết quả A01–A03 tại các liên kết trên.
- Sau [xác nhận ban đầu cho 10 ca](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669237777), cả 13 ca đã có [xác nhận của Hoàng Tấn Tài với tư cách stakeholder nội bộ](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669785537).
- Chưa thấy xác nhận riêng của PM và đại diện người dùng trong các cập nhật đã rà soát. Không ghi nhận thay cho stakeholder khi chưa có comment xác nhận tương ứng.
- Không đưa mật khẩu, token hoặc thông tin đăng nhập vào issue, tài liệu hay ảnh chụp.

## 7. Checklist kết quả

- [x] Candidate UAT-C01–C05 có ảnh minh chứng và kết quả PASS.
- [x] Recruiter UAT-R01–R05 có ảnh minh chứng và kết quả PASS.
- [x] Technical Lead xác nhận nghiệm thu nội bộ trong phạm vi 10 ca chức năng.
- [x] QA đã đăng ảnh và mô tả kết quả cho UAT-A01–A03.
- [x] Cập nhật URL demo theo thông tin Technical Lead xác nhận ngày 13/12/2026: [https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login](https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login); thay URL Quick Tunnel cũ trong mô tả Issue #16.
- [x] Đối chiếu tên miền trên ảnh của 13 ca và ghi nhận nghiệm thu nội bộ 13/13.
- [x] Ghi nhận SHA checkout, ID image backend và đối chiếu tiền tố image Nginx ngày 13/12 với #17.
- [x] Kiểm tra nhãn của image `326ba8b6ed00` ngày 13/12. Image không ghi Git SHA.
- [ ] Đối chiếu nhật ký build gốc hoặc bản ghi nguồn gốc của image `326ba8b6ed00` để xác định commit backend.
- [ ] Bổ sung xác nhận riêng của PM và đại diện người dùng (chưa thấy comment sign-off tương ứng trong Issue #16).

## 8. Kết luận

Ngày 13/12/2026, Hoàng Tấn Tài đã nghiệm thu nội bộ **13/13 ca** theo báo cáo QA, gồm 10 ca chức năng và 3 ca phân quyền, tách biệt phiên. Xác nhận riêng của PM, đại diện người dùng và việc xác minh commit build backend được theo dõi tại mục 7.
