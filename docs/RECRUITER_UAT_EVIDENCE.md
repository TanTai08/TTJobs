# UAT Recruiter — Issue #7

> **Kết quả hiện tại: 11/11 PASS (REC-01–REC-11).** Đồng bộ ngày 13/12/2026 theo xác nhận hoàn tất của tester và các ảnh minh chứng gắn theo từng mã ca tại Issue #7.

- **Người phụ trách:** `Txtien-225`
- **Repository:** [TanTai08/TTJobs](https://github.com/TanTai08/TTJobs)
- **Issue:** [#7 — Recruiter UAT](https://github.com/TanTai08/TTJobs/issues/7)
- **CI baseline:** [Run #68](https://github.com/TanTai08/TTJobs/actions/runs/49072431186), commit `4ffd618fcd4032ba78b2c913d3ab77cd0ba88d0f` — `test`, `frontend-build`, `core-smoke` đều success.
- **Môi trường demo được ghi nhận trong tài liệu UAT hai vai trò:** Docker Compose + Cloudflare Tunnel; URL và SHA triển khai được ghi tại [UAT_DEMO_TWO_ROLES.md](UAT_DEMO_TWO_ROLES.md).

## 1. Kết quả tổng hợp

| Mã | Chức năng | Kết quả | Minh chứng |
|---|---|---|---|
| REC-01 | Đăng nhập Recruiter | **PASS** | [Ảnh đăng nhập](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667918817) |
| REC-02 | Recruiter Dashboard | **PASS** | [Ảnh dashboard](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667945328) |
| REC-03 | Danh sách hồ sơ ứng tuyển | **PASS** | [Ảnh danh sách](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667972858) |
| REC-04 | Tìm kiếm và lọc hồ sơ | **PASS** | [Ảnh thao tác tìm kiếm/lọc](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667992171) |
| REC-05 | Xem chi tiết hồ sơ | **PASS** | [Ảnh chi tiết](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668002205) |
| REC-06 | Xem CV ứng viên | **PASS** | [Ảnh mở CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668028742) |
| REC-07 | Cập nhật trạng thái hồ sơ | **PASS** | [Ảnh cập nhật trạng thái](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668039421) |
| REC-08 | Kiểm tra trạng thái sau khi tải lại | **PASS** | [Ảnh sau cập nhật/reload](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668049798) |
| REC-09 | Candidate bị giới hạn quyền Recruiter | **PASS** | [Ảnh Candidate](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668062272) · [API integration test HTTP 403](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7255388571) |
| REC-10 | Cô lập dữ liệu giữa hai công ty | **PASS** | [Ảnh kiểm tra truy cập chéo công ty](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668259254) |
| REC-11 | Application ID không tồn tại | **PASS** | [Ảnh kết quả ID không tồn tại](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668273798) |

## 2. Phạm vi kiểm thử

Các ca bao phủ đăng nhập, dashboard, danh sách ứng tuyển, tìm kiếm/lọc, xem chi tiết và CV, cập nhật trạng thái, kiểm tra lưu sau reload, phân quyền Candidate, cô lập dữ liệu theo công ty và xử lý ID không tồn tại.

Các API chính trong phạm vi:
- `GET /api/recruiter/dashboard`
- `GET /api/recruiter/applications`
- `GET /api/recruiter/applications/{id}`
- `PUT /api/recruiter/applications/status`

## 3. Checklist kết quả

- [x] REC-01 đến REC-08 đã có kết quả PASS và ảnh minh chứng theo từng mã.
- [x] REC-09 đã có ảnh minh chứng và integration test xác nhận Candidate bị từ chối HTTP 403.
- [x] REC-10 đã có ảnh minh chứng kiểm tra truy cập chéo công ty; tester xác nhận đã kiểm tra cả đọc và cập nhật.
- [x] REC-11 đã có ảnh minh chứng xử lý application ID không tồn tại.
- [x] CI run #68 hoàn tất thành công cả ba job.
- [x] Bảng kết quả và liên kết minh chứng đã được đồng bộ trong tài liệu này.

## 4. Nhật ký lỗi

Không có lỗi được tester ghi nhận trong 11 ca UAT đã xác nhận PASS.

## 5. Kết luận

**Issue #7 — Recruiter UAT: 11/11 PASS.** Kết quả này dựa trên xác nhận hoàn tất của tester, ảnh minh chứng gắn với REC-01–REC-11 và bằng chứng integration test cho REC-09. CI được ghi riêng, không dùng thay cho kết quả UAT giao diện.
