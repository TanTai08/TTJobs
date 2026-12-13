# Kế hoạch UAT và diễn tập demo hai vai trò — Issue #16

> **Kết quả UAT: 10/10 PASS (Candidate 5/5, Recruiter 5/5).** Đồng bộ ngày 13/12/2026 (UTC+7) theo các ảnh minh chứng gắn trực tiếp với từng mã ca tại Issue #16.

- **Người thực hiện:** `Txtien-225`
- **Repository:** [TanTai08/TTJobs](https://github.com/TanTai08/TTJobs)
- **Issue:** [#16 — UAT hai vai trò](https://github.com/TanTai08/TTJobs/issues/16)
- **Ngày ghi nhận:** 13/12/2026 (UTC+7)

## 1. Môi trường và baseline

| Hạng mục | Thông tin |
|---|---|
| Môi trường | Docker Compose + Cloudflare Tunnel |
| URL demo HTTPS | [TTJobs — trang đăng nhập](https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login) |
| Địa chỉ local | `http://127.0.0.1:8088` |
| Git SHA triển khai được người thực hiện cung cấp | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` |

Thông tin môi trường và SHA được ghi nhận theo thông tin người thực hiện cung cấp trong quá trình UAT; đây là metadata của phiên demo, không phải SHA CI.

## 2. Kết quả UAT — Candidate (5/5 PASS)

| ID | Thao tác | Kết quả ghi nhận | Minh chứng | Trạng thái |
|---|---|---|---|---|
| UAT-C01 | Đăng nhập bằng tài khoản Ứng viên | Đăng nhập và vào khu vực Ứng viên | [Ảnh C01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668609183) | **PASS** |
| UAT-C02 | Tìm việc theo từ khóa/vị trí | Trang tìm việc hiển thị danh sách kết quả theo điều kiện tìm | [Ảnh C02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668618484) | **PASS** |
| UAT-C03 | Mở tin tuyển dụng | Trang chi tiết tin tuyển dụng hiển thị | [Ảnh C03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668631273) | **PASS** |
| UAT-C04 | Nộp hồ sơ bằng CV mẫu | Hệ thống tiếp nhận hồ sơ và hiển thị trạng thái phù hợp | [Ảnh C04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668640462) | **PASS** |
| UAT-C05 | Kiểm tra danh sách hồ sơ đã nộp | Hồ sơ vừa nộp xuất hiện trong danh sách ứng tuyển | [Ảnh C05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668649254) | **PASS** |

## 3. Kết quả UAT — Recruiter (5/5 PASS)

| ID | Thao tác | Kết quả ghi nhận | Minh chứng | Trạng thái |
|---|---|---|---|---|
| UAT-R01 | Đăng nhập bằng tài khoản Nhà tuyển dụng | Đăng nhập và vào khu vực Recruiter | [Ảnh R01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668664566) | **PASS** |
| UAT-R02 | Mở danh sách hồ sơ ứng tuyển | Recruiter nhìn thấy hồ sơ ứng viên đã nộp | [Ảnh R02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668832375) | **PASS** |
| UAT-R03 | Mở chi tiết hồ sơ ứng viên | Chi tiết hồ sơ hiển thị trong khu vực Recruiter | [Ảnh R03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668839743) | **PASS** |
| UAT-R04 | Cập nhật trạng thái hồ sơ | Trạng thái hồ sơ được cập nhật sang trạng thái mới | [Ảnh R04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668845757) | **PASS** |
| UAT-R05 | Tải lại/mở lại hồ sơ | Trạng thái mới vẫn được hiển thị sau khi mở lại | [Ảnh R05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668852101) | **PASS** |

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

| Nhóm ca | Người thực hiện | Ngày ghi nhận | Kết quả | Minh chứng |
|---|---|---|---|---|
| UAT-C01–C05 | `Txtien-225` | 13/12/2026 | **5/5 PASS** | 5 comment ảnh tại Issue #16, liên kết ở Mục 2 |
| UAT-R01–R05 | `Txtien-225` | 13/12/2026 | **5/5 PASS** | 5 comment ảnh tại Issue #16, liên kết ở Mục 3 |

## 6. Checklist kết quả

- [x] Đã ghi nhận môi trường Docker Compose + Cloudflare Tunnel, URL HTTPS, địa chỉ local và SHA được cung cấp.
- [x] Candidate UAT-C01–C05 đã có kết quả PASS.
- [x] Recruiter UAT-R01–R05 đã có kết quả PASS.
- [x] 10/10 ca có ảnh minh chứng gắn theo đúng mã tại Issue #16.
- [x] Bảng tổng hợp, nhật ký và kết luận đã đồng bộ với 10 ca kiểm thử.


## 6. Kiểm tra phân quyền và tính nhất quán (UAT-A01–A03)

> Ba ca dưới đây được bổ sung theo yêu cầu. Đây là nhóm kiểm tra bổ sung, tách khỏi 10 ca UAT luồng chính ở Mục 2–3. Bằng chứng kỹ thuật cũ không được xem là kết quả UI của phiên demo ngày 03/12/2026.

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế / tham chiếu | Trạng thái |
|---|---|---|---|---|
| UAT-A01 | Dùng URL truy cập ứng dụng hoặc chức năng dành riêng cho Nhà tuyển dụng bằng tài khoản Candidate | Bị chặn hoặc chuyển hướng phù hợp; Candidate không được xem/sửa dữ liệu Recruiter | PR [#21](https://github.com/TanTai08/TTJobs/pull/21) bổ sung integration tests xác nhận Candidate token bị từ chối tại các API Recruiter (HTTP 403). Đây là bằng chứng ở API, không phải kết quả kiểm tra truy cập URL/giao diện của phiên demo 03/12. | **THAM CHIẾU KỸ THUẬT — CHƯA XÁC NHẬN UI** |
| UAT-A02 | Dùng tài khoản Nhà tuyển dụng ngoài công ty để truy cập hoặc cập nhật hồ sơ không thuộc phạm vi được phép | Không thể xem hoặc cập nhật dữ liệu ngoài công ty được phân quyền | Issue [#14](https://github.com/TanTai08/TTJobs/issues/14) ghi nhận ngày 29/11/2026: Nhà tuyển dụng ngoài công ty thử đổi trạng thái hồ sơ nhận HTTP 403 tại SHA [c1715ee](https://github.com/TanTai08/TTJobs/commit/c1715ee3823407ace18bc1e9cf9307cb872468aa). Chưa có kết quả truy cập hồ sơ ngoài công ty trong phiên demo 03/12. | **THAM CHIẾU KỸ THUẬT — CHƯA XÁC NHẬN PHIÊN DEMO** |
| UAT-A03 | Đăng nhập vai trò thứ nhất, đăng xuất; sau đó đăng nhập vai trò thứ hai trong phiên riêng biệt | Dữ liệu và quyền của hai vai trò được tách biệt; không dùng chéo phiên hoặc dữ liệu trái quyền | Issue [#16](https://github.com/TanTai08/TTJobs/issues/16) có ảnh minh chứng các màn hình Candidate và Recruiter. Tuy nhiên, ảnh hiện có chưa chứng minh riêng thao tác đăng xuất/đăng nhập ở hai phiên độc lập hoặc xác nhận không rò rỉ session. | **CHƯA ĐỦ BẰNG CHỨNG ĐỂ KẾT LUẬN** |

### Ghi chú phạm vi

- UAT-A01 và UAT-A02 có bằng chứng kiểm thử API/integration test ở các mốc SHA được nêu; không gán các kết quả đó thành PASS cho kiểm thử giao diện của phiên demo 03/12.
- UAT-A03 có ảnh của hai vai trò trong UAT hai vai trò, nhưng chưa có bằng chứng riêng cho tính độc lập của session.
- Ba ca này không làm thay đổi kết quả 10/10 PASS của nhóm UAT luồng chính; cần đánh giá riêng nếu muốn kết luận toàn bộ nhóm phân quyền và tính nhất quán đã PASS.

## 7. Kết luận

**Issue #16 — UAT hai vai trò: 10/10 PASS.** Candidate đạt 5/5 và Recruiter đạt 5/5 theo ảnh minh chứng liên kết trực tiếp trong tài liệu. Môi trường demo và SHA được ghi nhận theo thông tin người thực hiện cung cấp.
