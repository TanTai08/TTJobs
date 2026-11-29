# Issue #7 — Kiểm thử luồng nhà tuyển dụng và chuẩn bị minh chứng demo

**Phụ trách:** `Txtien-225`  
**Issue:** https://github.com/TanTai08/TTJobs/issues/7  
**Baseline tham chiếu:** `main` — `c1715ee3823407ace18bc1e9cf9307cb872468aa`  
**Trạng thái:** Đã chuẩn bị kịch bản; kiểm thử thủ công chưa được thực hiện.

## 1. Mục tiêu

Kiểm tra luồng Recruiter: đăng nhập, dashboard, danh sách hồ sơ thuộc công ty quản lý, tìm/lọc hồ sơ, xem chi tiết/CV, cập nhật trạng thái và xác minh trạng thái được lưu. Kiểm tra thêm quyền truy cập của Candidate và khả năng cô lập hồ sơ giữa hai công ty.

Không lấy AI scoring, email hoặc phỏng vấn realtime làm điều kiện PASS bắt buộc vì chúng có thể phụ thuộc dịch vụ ngoài.

## 2. Môi trường và baseline

| Trường | Giá trị cần ghi |
|---|---|
| Môi trường | HTTPS hoặc local |
| Frontend | HTTPS URL đã kiểm tra; hoặc `http://localhost:5173` |
| Backend | HTTPS cùng domain; hoặc `http://localhost:8080` |
| Health check | `/actuator/health` |
| Người thử | Tên/GitHub handle |
| Ngày giờ | UTC+7 |
| Branch/SHA | SHA thực tế của bản đang chạy |
| Trình duyệt | Tên và phiên bản |
| Tài khoản | Recruiter demo + Candidate demo; không ghi mật khẩu/token |

Issue #1 ghi nhận URL Quick Tunnel `https://furnishings-recreational-excitement-intensive.trycloudflare.com`. URL này phụ thuộc máy triển khai, Docker Desktop và tiến trình `cloudflared`, nên phải mở kiểm tra lại trước khi test. SHA triển khai được ghi nhận tại Issue #1 là `c1715ee3823407ace18bc1e9cf9307cb872468aa`; nếu chạy bản khác phải ghi SHA thực tế.

## 3. Chuẩn bị

- [ ] Tài khoản Recruiter demo có quyền quản lý ít nhất một công ty.
- [ ] Tài khoản Candidate demo riêng để kiểm tra phân quyền.
- [ ] Một job đang mở thuộc công ty Recruiter quản lý.
- [ ] Một hồ sơ ứng tuyển mẫu có CV mẫu (nếu kiểm tra CV).
- [ ] Một hồ sơ thuộc công ty khác để kiểm tra truy cập chéo.
- [ ] Dữ liệu demo không chứa thông tin cá nhân thật.
- [ ] URL frontend, API và health check hoạt động.

Không commit credentials, JWT, cookie, CV thật hoặc dữ liệu cá nhân vào repo. Nhận tài khoản qua kênh riêng.

## 4. Test cases

Tất cả ca bắt đầu ở trạng thái `NOT RUN`. Chỉ cập nhật kết quả sau khi thực hiện và lưu bằng chứng.

| ID | Chức năng | Bước kiểm thử | Kết quả mong đợi | Trạng thái |
|---|---|---|---|---|
| REC-01 | Đăng nhập | Đăng nhập bằng tài khoản Recruiter hợp lệ | Đăng nhập thành công, vào được khu vực Recruiter | NOT RUN |
| REC-02 | Dashboard | Mở Recruiter Dashboard | Dashboard và số liệu tổng quan tải được, không có lỗi nghiêm trọng | NOT RUN |
| REC-03 | Danh sách hồ sơ | Mở mục quản lý hồ sơ ứng tuyển | Hiển thị hồ sơ thuộc job/công ty được quản lý; thông tin và trạng thái đọc được | NOT RUN |
| REC-04 | Tìm kiếm/lọc | Lọc theo trạng thái hoặc tìm theo tên/email/job; sau đó xóa lọc | Kết quả phù hợp điều kiện; xóa lọc trả về danh sách phù hợp; không lộ hồ sơ ngoài quyền | NOT RUN |
| REC-05 | Chi tiết hồ sơ | Mở một hồ sơ từ danh sách | Thông tin ứng viên, job và trạng thái chính xác; trang không lỗi | NOT RUN |
| REC-06 | Xem CV | Mở/tải CV mẫu từ chi tiết hồ sơ | CV mẫu xem/tải được; không lộ dữ liệu hoặc CV của người khác | NOT RUN |
| REC-07 | Cập nhật trạng thái | Đổi trạng thái hồ sơ mẫu bằng lựa chọn có sẵn trên UI | Thao tác thành công; đúng hồ sơ được cập nhật đúng trạng thái đã chọn | NOT RUN |
| REC-08 | Kiểm tra lưu | Tải lại trang hoặc mở lại hồ sơ vừa cập nhật | Trạng thái mới vẫn còn và nhất quán giữa danh sách/chi tiết | NOT RUN |
| REC-09 | Candidate bị giới hạn | Đăng nhập Candidate, thử vào Recruiter UI/API | Candidate không truy cập được dashboard/danh sách/chi tiết Recruiter; server từ chối (thường HTTP 403) | NOT RUN |
| REC-10 | Cô lập công ty | Recruiter A thử xem chi tiết hoặc cập nhật hồ sơ thuộc công ty Recruiter B | Không đọc được và không cập nhật được hồ sơ ngoài phạm vi; server từ chối | NOT RUN |
| REC-11 | ID không tồn tại | Mở một application ID không tồn tại | Trả thông báo không tìm thấy phù hợp; không lộ stack trace hoặc làm hỏng trang | NOT RUN |

### Ghi chú kỹ thuật

Các endpoint chính trong source hiện tại:
- `GET /api/recruiter/dashboard`
- `GET /api/recruiter/applications`
- `GET /api/recruiter/applications/{id}`
- `PUT /api/recruiter/applications/status`

Backend yêu cầu role Recruiter/Admin và kiểm tra quyền quản lý công ty khi đọc chi tiết/cập nhật hồ sơ. Ưu tiên thao tác trên UI; chỉ dùng DevTools/API để xác minh khi cần.

## 5. Nhật ký thực thi

| ID | Kết quả (PASS/FAIL/BLOCKED/NOT RUN) | Người thử | Bằng chứng (ảnh/video/log) | Bug/Issue |
|---|---|---|---|---|
| REC-01 | NOT RUN | — | — | — |
| REC-02 | NOT RUN | — | — | — |
| REC-03 | NOT RUN | — | — | — |
| REC-04 | NOT RUN | — | — | — |
| REC-05 | NOT RUN | — | — | — |
| REC-06 | NOT RUN | — | — | — |
| REC-07 | NOT RUN | — | — | — |
| REC-08 | NOT RUN | — | — | — |
| REC-09 | NOT RUN | — | — | — |
| REC-10 | NOT RUN | — | — | — |
| REC-11 | NOT RUN | — | — | — |

- **PASS:** Đã chạy, kết quả đúng toàn bộ và có bằng chứng.
- **FAIL:** Đã chạy nhưng kết quả sai; tạo bug và ghi bước tái hiện.
- **BLOCKED:** Không thể chạy do thiếu môi trường/tài khoản/dữ liệu/dịch vụ; ghi lý do.
- **NOT RUN:** Chưa thực hiện.

Không đánh dấu PASS chỉ vì endpoint hoặc source code tồn tại.

## 6. Minh chứng cần lưu

- [ ] Ảnh/video đăng nhập Recruiter.
- [ ] Ảnh dashboard và danh sách hồ sơ.
- [ ] Ảnh chi tiết hồ sơ/CV mẫu (che dữ liệu không cần thiết).
- [ ] Ảnh trước/sau khi cập nhật trạng thái.
- [ ] Ảnh sau reload xác nhận trạng thái được lưu.
- [ ] Ảnh/log Candidate bị từ chối.
- [ ] Ảnh/log Recruiter không truy cập được hồ sơ công ty khác.
- [ ] Log Network/API hoặc console nếu có FAIL/BLOCKED.
- [ ] Ghi URL, thời gian, người thử, trình duyệt và SHA thực tế.

Tên file gợi ý: `REC-01-login.png`, `REC-03-application-list.png`, `REC-07-status-before-after.png`, `REC-09-candidate-forbidden.png`.

## 7. Lỗi còn mở

| Bug ID/Link | Test case | Mô tả/bước tái hiện | Mức độ | Người phụ trách | Trạng thái |
|---|---|---|---|---|---|
| — | — | Chưa ghi nhận; cập nhật sau khi chạy test | — | — | — |

Nếu không phát hiện lỗi, chỉ ghi nhận điều đó đối với các ca đã chạy; không kết luận “không có lỗi” khi còn ca NOT RUN.

## 8. Điều kiện hoàn tất Issue #7

- [ ] REC-01 đến REC-08 đã được chạy trên một SHA xác định; lỗi còn lại được ghi nhận.
- [ ] REC-09 và REC-10 xác minh phân quyền/cô lập dữ liệu.
- [ ] URL HTTPS được kiểm tra tại thời điểm demo hoặc có minh chứng local.
- [ ] Có ảnh/video/log đối chiếu kết quả.
- [ ] Có danh sách bug còn mở hoặc xác nhận không phát hiện lỗi trong phạm vi đã chạy.
- [ ] Cập nhật URL, SHA, người thử và kết quả vào Issue #7; phối hợp QA/PM trước khi đóng.

**Hiện trạng:** Tác vụ này chỉ chuẩn bị kịch bản và biểu mẫu. Chưa có tài khoản demo, phiên chạy thực tế hoặc ảnh/log được xác minh; toàn bộ ca vẫn là `NOT RUN`, Issue #7 chưa đủ điều kiện đóng.
