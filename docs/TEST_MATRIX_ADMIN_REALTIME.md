# Test Matrix – Admin Moderation, Realtime Chat & 1-1 Interview Room

- **Owner:** Hoangtrong-S1
- **Prepared:** 2026-12-13 (UTC+7)
- **Baseline branch:** `main`
- **Execution status:** **NOT RUN** – bộ test case được thiết kế từ mã nguồn controller và hợp đồng API hiện có trong repository. Chỉ cập nhật `PASS`/`FAIL` sau khi thực thi trên môi trường chạy thực tế kèm minh chứng.

---

## 1. Phạm vi kiểm thử & API liên quan

Bổ sung phạm vi kiểm thử cho các luồng chưa có trong `docs/TEST_MATRIX_CANDIDATE.md` và `docs/RECRUITER_UAT_EVIDENCE.md`:

- **Admin Moderation & Verification:**
  - `GET /api/admin/stats`, `GET /api/admin/audit-logs`
  - `GET /api/admin/companies/verifications`
  - `POST /api/admin/companies/{companyId}/verify|reject|suspend`
  - `GET /api/admin/forum/reports`, `POST /api/admin/forum/reports/{reportId}/review`
  - `PUT /api/admin/forum/posts/{postId}/hide`, `POST /api/admin/forum/posts/{postId}/restore`
  - `POST /api/admin/forum/users/{userId}/warn|mute`
- **Realtime Messaging (`/ws` & `/api/conversations`):**
  - `POST /api/conversations`, `GET /api/conversations`
  - `POST /api/conversations/{conversationId}/messages`
  - `POST /api/conversations/{conversationId}/messages/attachments`
  - `POST /api/conversations/{conversationId}/read`, `POST /api/conversations/{conversationId}/typing`
- **1-1 Interview Room (`/interviews/:interviewId/room` & `/api/interviews`):**
  - `POST /api/interviews/{interviewId}/rooms`
  - `POST /api/interviews/{interviewId}/rooms/join|leave|end|signal`

### Điều kiện chuẩn bị dữ liệu (Preconditions)

1. Khởi chạy PostgreSQL, backend Spring Boot và frontend React (truy cập qua HTTPS nếu kiểm thử camera/microphone WebRTC).
2. Chuẩn bị 3 tài khoản riêng biệt: **Admin**, **Recruiter**, và **Candidate** (và 1 tài khoản thứ tư không liên quan để kiểm tra phân quyền).
3. Có sẵn ít nhất 1 hồ sơ công ty đang chờ xác minh, 1 bài viết diễn đàn bị báo cáo vi phạm, và 1 lịch phỏng vấn hợp lệ giữa Recruiter và Candidate.

---

## 2. Test Matrix – Admin Moderation

| ID | Kịch bản / Độ ưu tiên | Điều kiện tiên quyết | Các bước thực hiện | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|---|---|
| ADM-01 | Truy cập Admin Dashboard bằng tài khoản Admin / P1 | Đăng nhập Admin | 1. Gọi `GET /api/admin/stats` và mở trang quản trị. | Trả về HTTP 200 kèm số liệu tổng hợp (users, companies, jobs). | Chưa chạy. | NOT RUN |
| ADM-02 | Chặn quyền truy cập Admin từ Candidate/Recruiter / P1 | Đăng nhập Candidate hoặc Recruiter | 1. Gọi `GET /api/admin/users`, `GET /api/admin/audit-logs`. | Hệ thống từ chối với HTTP 403; không lộ dữ liệu quản trị. | Chưa chạy. | NOT RUN |
| ADM-03 | Phê duyệt xác minh công ty / P1 | Có công ty đang chờ xác minh | 1. Xem danh sách `GET /api/admin/companies/verifications`. 2. Gọi `POST /api/admin/companies/{id}/verify`. 3. Kiểm tra `audit-logs`. | Trạng thái xác minh công ty chuyển sang đã duyệt; hành động được ghi nhận trong audit log. | Chưa chạy. | NOT RUN |
| ADM-04 | Từ chối / đình chỉ công ty vi phạm / P2 | Công ty tồn tại | 1. Gọi `POST /api/admin/companies/{id}/reject` hoặc `/suspend` kèm lý do. | Trạng thái cập nhật tương ứng; recruiter thấy trạng thái mới khi xem hồ sơ công ty. | Chưa chạy. | NOT RUN |
| ADM-05 | Xử lý báo cáo diễn đàn & ẩn/khôi phục bài viết / P1 | Có báo cáo bài viết trên diễn đàn | 1. Xem `GET /api/admin/forum/reports`. 2. Ẩn bài viết `PUT /api/admin/forum/posts/{id}/hide`. 3. Khôi phục `POST /api/admin/forum/posts/{id}/restore`. | Bài viết bị ẩn không còn hiện với người dùng thường; sau khi khôi phục thì hiển thị trở lại bình thường. | Chưa chạy. | NOT RUN |
| ADM-06 | Cảnh cáo / khóa quyền đăng bài người dùng vi phạm / P2 | User có báo cáo vi phạm | 1. Gọi `POST /api/admin/forum/users/{userId}/warn` và `/mute`. 2. Thử đăng bài bằng user bị mute. | Ghi nhận vi phạm trong `GET /api/admin/forum/violations`; user bị mute bị chặn đăng bài mới. | Chưa chạy. | NOT RUN |

---

## 3. Test Matrix – Realtime Messaging & 1-1 Interview Room

| ID | Kịch bản / Độ ưu tiên | Điều kiện tiên quyết | Các bước thực hiện | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|---|---|
| RT-01 | Tạo hội thoại & gửi tin nhắn realtime / P1 | Recruiter và Candidate cùng mở ứng dụng | 1. Recruiter tạo hội thoại và gửi tin nhắn. 2. Quan sát phía Candidate. | Tin nhắn hiển thị tức thời qua WebSocket `/ws` mà không cần tải lại trang; lưu bền vững sau khi F5. | Chưa chạy. | NOT RUN |
| RT-02 | Trạng thái đã đọc & đang nhập (typing) / P2 | Hội thoại có tin nhắn chưa đọc | 1. Phía A nhập nội dung. 2. Phía B mở hội thoại và gọi `/read`. | Phía B nhận tín hiệu typing; số tin chưa đọc cập nhật về 0 sau khi đọc. | Chưa chạy. | NOT RUN |
| RT-03 | Gửi và tải tệp đính kèm trong hội thoại / P2 | Hội thoại hợp lệ | 1. Gửi file hợp lệ qua `/messages/attachments`. 2. Tải file qua `/attachments/{attachmentId}/download`. 3. Thử truy cập bằng user ngoài hội thoại. | Hai thành viên hội thoại tải được file; user ngoài hội thoại bị từ chối (HTTP 403/404). | Chưa chạy. | NOT RUN |
| INT-01 | Khởi tạo & tham gia phòng phỏng vấn 1-1 / P1 | Có lịch phỏng vấn hợp lệ giữa Recruiter & Candidate | 1. Recruiter khởi tạo phòng (`POST /rooms`) và bấm tham gia (`/join`). 2. Candidate mở `/interviews/:interviewId/room` và tham gia. | Cả hai tham gia thành công; WebRTC signaling (`/signal`) thiết lập kết nối audio/video ổn định. | Chưa chạy. | NOT RUN |
| INT-02 | Chặn người không liên quan vào phòng phỏng vấn / P1 | User C không thuộc lịch phỏng vấn | 1. User C gọi `POST /api/interviews/{id}/rooms/join` hoặc `/signal`. | Bị từ chối với HTTP 403; không thể nghe/xem hoặc gửi tín hiệu vào phòng. | Chưa chạy. | NOT RUN |
| INT-03 | Rời phòng & kết thúc phiên phỏng vấn / P1 | Phiên phỏng vấn đang diễn ra | 1. Candidate rời phòng (`/leave`). 2. Recruiter kết thúc phòng (`/end`). 3. Thử join lại sau khi phòng đã kết thúc. | Trạng thái phòng chuyển sang kết thúc; không cho phép trao đổi tín hiệu mới sau khi đóng phòng. | Chưa chạy. | NOT RUN |

---

## 4. Ghi nhận thực thi & báo lỗi (Defect Log)

| Mã lỗi | Test Case liên quan | Mô tả tái hiện / Minh chứng | Mức độ | Issue | Commit sửa | Kết quả retest |
|---|---|---|---|---|---|---|
| _Chưa có lỗi ghi nhận – đang chờ thực thi._ | – | – | – | – | – | – |
