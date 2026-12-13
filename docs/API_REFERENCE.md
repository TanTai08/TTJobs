# TTJobs REST API Reference

Tài liệu tổng hợp toàn bộ REST API của backend TTJobs (Spring Boot), được đối chiếu trực tiếp từ 25 controller trong `backend/src/main/java/com/ttjobs/backend/controller/`.

- **Base URL (local):** `http://localhost:8080`
- **API Prefix:** `/api`
- **WebSocket / STOMP:** `/ws`
- **Health check:** `GET /actuator/health`
- **Xác thực:** JWT Bearer Token (`Authorization: Bearer <token>`)

---

## 1. Authentication (`/api/auth`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `POST` | `/api/auth/register` | Public | Đăng ký tài khoản mới (Candidate / Recruiter) |
| `POST` | `/api/auth/login` | Public | Đăng nhập, trả về JWT token & thông tin user |

---

## 2. Users, Profile, CV & Avatar (`/api/users`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/users/info` | Authenticated | Lấy thông tin cơ bản user hiện tại |
| `GET` | `/api/users/me` | Authenticated | Lấy hồ sơ chi tiết của user hiện tại |
| `PUT` | `/api/users/me` | Authenticated | Cập nhật hồ sơ cá nhân |
| `GET` | `/api/users/dashboard` | Authenticated | Dữ liệu dashboard ứng viên |
| `GET` | `/api/users/me/interviews` | Authenticated | Danh sách lịch phỏng vấn của ứng viên |
| `POST` | `/api/users/me/email-change/request` | Authenticated | Yêu cầu đổi email |
| `POST` | `/api/users/me/email-change/confirm` | Authenticated | Xác nhận đổi email |
| `PUT` | `/api/users/me/password` | Authenticated | Đổi mật khẩu |
| `GET` | `/api/users/me/personality` | Authenticated | Lấy kết quả trắc nghiệm tính cách của bản thân |
| `POST` | `/api/users/me/personality` | Authenticated | Lưu kết quả trắc nghiệm tính cách |
| `GET` | `/api/users/{id}/personality` | Authenticated | Xem kết quả tính cách theo `userId` |
| `GET` | `/api/users/me/cv` | Authenticated | Lấy CV mặc định |
| `GET` | `/api/users/me/cvs` | Authenticated | Danh sách tất cả CV đã tải lên |
| `POST` / `PUT` | `/api/users/me/cv` | Authenticated (`multipart/form-data`) | Tải lên / cập nhật file CV |
| `DELETE` | `/api/users/me/cv` | Authenticated | Xóa CV mặc định |
| `DELETE` | `/api/users/me/cvs/{id}` | Authenticated | Xóa CV theo ID |
| `GET` | `/api/users/me/cv-stream` | Authenticated | Stream/tải file CV mặc định |
| `GET` | `/api/users/me/cvs/{id}/stream` | Authenticated | Stream/tải file CV theo ID |
| `GET` / `POST` | `/api/users/me/cv-text` | Authenticated | Đọc / cập nhật nội dung văn bản CV |
| `POST` | `/api/users/me/cv/parse-skills` | Authenticated | Trích xuất kỹ năng từ CV |
| `GET` | `/api/users/me/avatar` | Authenticated | Lấy ảnh đại diện |
| `POST` / `PUT` | `/api/users/me/avatar` | Authenticated (`multipart/form-data`) | Tải lên / cập nhật ảnh đại diện |
| `DELETE` | `/api/users/me/avatar` | Authenticated | Xóa ảnh đại diện |

---

## 3. Jobs (`/api/jobs`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/jobs` | Public | Danh sách việc làm có lọc & phân trang |
| `GET` | `/api/jobs/search` | Public | Tìm kiếm việc làm nâng cao |
| `GET` | `/api/jobs/count` | Public | Tổng số tin tuyển dụng đang mở |
| `GET` | `/api/jobs/highlights` | Public | Việc làm nổi bật |
| `GET` | `/api/jobs/best` | Public | Việc làm tốt nhất |
| `GET` | `/api/jobs/categories/top` | Public | Thống kê ngành nghề hàng đầu |
| `GET` | `/api/jobs/metadata` | Public | Danh mục ngành nghề, loại hình, cấp bậc, địa điểm |
| `GET` | `/api/jobs/{id}` | Public | Chi tiết việc làm |
| `GET` | `/api/jobs/company/{companyId}` | Public | Danh sách việc làm của một công ty |
| `POST` | `/api/jobs` | Recruiter / Admin | Đăng tin tuyển dụng mới |
| `PUT` | `/api/jobs/{id}` | Recruiter / Admin | Cập nhật tin tuyển dụng |
| `POST` | `/api/jobs/{id}/image` | Recruiter / Admin (`multipart/form-data`) | Tải ảnh minh họa tin tuyển dụng |
| `PUT` | `/api/jobs/{id}/close` | Recruiter / Admin | Đóng tin tuyển dụng |
| `DELETE` | `/api/jobs/{id}` | Recruiter / Admin | Xóa tin tuyển dụng |

---

## 4. Companies, Follows & Reviews (`/api/companies`, `/api/company-follows`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/companies` | Public | Danh sách công ty |
| `GET` | `/api/companies/top-saved-jobs` | Public | Công ty có nhiều tin được lưu |
| `GET` | `/api/companies/{id}` | Public | Chi tiết công ty |
| `GET` | `/api/companies/{companyId}/jobs` | Public | Tin tuyển dụng của công ty |
| `GET` | `/api/companies/{companyId}/public-page` | Public | Trang công khai của công ty |
| `POST` | `/api/companies` | Recruiter / Admin | Tạo hồ sơ công ty |
| `PUT` | `/api/companies/{id}` | Recruiter / Admin | Cập nhật thông tin công ty |
| `POST` | `/api/companies/{id}/logo` | Recruiter / Admin (`multipart/form-data`) | Tải lên logo công ty |
| `DELETE` | `/api/companies/{id}` | Recruiter / Admin | Xóa công ty |
| `GET` / `POST` | `/api/companies/{companyId}/members` | Recruiter / Admin | Xem / thêm thành viên công ty |
| `PUT` / `DELETE` | `/api/companies/{companyId}/members/{memberId}` | Recruiter / Admin | Cập nhật / xóa thành viên công ty |
| `GET` / `PUT` | `/api/companies/{companyId}/verification` | Recruiter / Admin | Xem / gửi hồ sơ xác minh doanh nghiệp |
| `GET` / `POST` | `/api/companies/{companyId}/reviews` | Public (`GET`) / Auth (`POST`) | Xem / viết đánh giá công ty |
| `GET` | `/api/companies/{companyId}/follow-status` | Authenticated | Kiểm tra trạng thái theo dõi công ty |
| `GET` | `/api/company-follows/me` | Authenticated | Danh sách công ty đang theo dõi |
| `GET` / `POST` / `DELETE` | `/api/company-follows/{companyId}` | Authenticated | Trạng thái / theo dõi / bỏ theo dõi công ty |

---

## 5. Job Applications (`/api/applications`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/applications` | Authenticated | Danh sách đơn ứng tuyển |
| `GET` | `/api/applications/me` | Candidate | Danh sách đơn đã nộp của tôi |
| `GET` | `/api/applications/user/{userId}` | Authenticated | Đơn ứng tuyển theo user |
| `GET` | `/api/applications/job/{jobId}` | Recruiter / Admin | Danh sách ứng viên nộp vào một tin |
| `GET` | `/api/applications/recruiter/my-jobs` | Recruiter | Tất cả đơn ứng tuyển thuộc tin của recruiter |
| `POST` | `/api/applications/apply` | Candidate (`multipart/form-data`) | Nộp đơn ứng tuyển (kèm CV file hoặc `cvId`) |
| `PUT` | `/api/applications/{applicationId}/status` | Recruiter / Admin | Cập nhật trạng thái đơn ứng tuyển |
| `PUT` | `/api/applications/{applicationId}/withdraw` | Candidate | Rút đơn ứng tuyển |
| `DELETE` | `/api/applications/{applicationId}` | Authenticated | Xóa đơn ứng tuyển |
| `GET` | `/api/applications/{applicationId}/timeline` | Authenticated | Lịch sử thay đổi trạng thái đơn |
| `GET` | `/api/applications/{applicationId}/cv-stream` | Authenticated | Xem/tải CV đính kèm trong đơn |

---

## 6. Saved Jobs, Saved Searches & Job Needs

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/saved-jobs` | Candidate | Danh sách việc làm đã lưu |
| `POST` / `DELETE` | `/api/saved-jobs/{jobId}` | Candidate | Lưu / bỏ lưu việc làm |
| `GET` / `POST` | `/api/saved-searches` | Candidate | Xem / tạo bộ tìm kiếm đã lưu |
| `PUT` / `DELETE` | `/api/saved-searches/{id}` | Candidate | Sửa / xóa bộ tìm kiếm |
| `POST` | `/api/saved-searches/{id}/run` | Candidate | Chạy tìm kiếm theo bộ đã lưu |
| `POST` | `/api/saved-searches/alerts/run` | Authenticated | Kích hoạt kiểm tra thông báo việc làm |
| `GET` / `PUT` | `/api/job-needs/preferences` | Candidate | Đọc / cập nhật nhu cầu việc làm |

---

## 7. Recruiter Workspace (`/api/recruiter`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/recruiter/dashboard` | Recruiter | Tổng quan dashboard nhà tuyển dụng |
| `GET` | `/api/recruiter/companies` | Recruiter | Công ty thuộc quyền quản lý |
| `GET` | `/api/recruiter/jobs` | Recruiter | Tin tuyển dụng của nhà tuyển dụng |
| `GET` | `/api/recruiter/applications` | Recruiter | Danh sách hồ sơ ứng tuyển |
| `GET` | `/api/recruiter/applications/{id}` | Recruiter | Chi tiết hồ sơ ứng tuyển |
| `POST` | `/api/recruiter/applications/ai-screen` | Recruiter | Sàng lọc hàng loạt hồ sơ bằng AI |
| `POST` | `/api/recruiter/applications/{id}/ai-score` | Recruiter | Chấm điểm AI cho 1 hồ sơ |
| `PUT` | `/api/recruiter/applications/status` | Recruiter | Cập nhật trạng thái hàng loạt |
| `GET` | `/api/recruiter/candidates/search` | Recruiter | Tìm kiếm ứng viên |
| `GET` | `/api/recruiter/reports` | Recruiter | Báo cáo tuyển dụng |
| `GET` / `POST` | `/api/recruiter/interviews` | Recruiter | Danh sách / tạo lịch phỏng vấn |
| `PUT` | `/api/recruiter/interviews/{id}/status` | Recruiter | Cập nhật trạng thái lịch phỏng vấn |
| `GET` / `POST` | `/api/recruiter/campaigns` | Recruiter | Danh sách / tạo chiến dịch tuyển dụng |
| `PUT` | `/api/recruiter/campaigns/{id}` | Recruiter | Cập nhật chiến dịch tuyển dụng |
| `GET` | `/api/recruiter/activity` | Recruiter | Lịch sử hoạt động của nhà tuyển dụng |

---

## 8. Realtime Messaging & 1-1 Interview Rooms

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` / `POST` | `/api/conversations` | Authenticated | Danh sách / tạo hội thoại |
| `GET` / `POST` | `/api/conversations/{conversationId}/messages` | Authenticated | Đọc / gửi tin nhắn |
| `POST` | `/api/conversations/{conversationId}/messages/attachments` | Authenticated (`multipart/form-data`) | Gửi tệp đính kèm trong chat |
| `POST` | `/api/conversations/{conversationId}/read` | Authenticated | Đánh dấu đã đọc hội thoại |
| `POST` | `/api/conversations/{conversationId}/typing` | Authenticated | Gửi trạng thái đang nhập |
| `GET` | `/api/conversations/{conversationId}/attachments/{attachmentId}/download` | Authenticated | Tải tệp đính kèm |
| `POST` | `/api/interviews/{interviewId}/rooms` | Authenticated | Khởi tạo phòng phỏng vấn 1-1 |
| `POST` | `/api/interviews/{interviewId}/rooms/join` | Authenticated | Tham gia phòng phỏng vấn |
| `POST` | `/api/interviews/{interviewId}/rooms/leave` | Authenticated | Rời phòng phỏng vấn |
| `POST` | `/api/interviews/{interviewId}/rooms/end` | Authenticated | Kết thúc phòng phỏng vấn |
| `POST` | `/api/interviews/{interviewId}/rooms/signal` | Authenticated | Trao đổi tín hiệu WebRTC (SDP/ICE) |

---

## 9. AI, Recommendations, Forum, Career Guide, Notifications & Tools

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `POST` | `/api/ai/normalize-cv` | Authenticated | Chuẩn hóa dữ liệu CV bằng AI |
| `POST` | `/api/ai/normalize-job` | Authenticated | Chuẩn hóa mô tả công việc bằng AI |
| `POST` | `/api/ai/match-jobs` | Authenticated | Gợi ý việc làm phù hợp |
| `POST` | `/api/ai/match-candidates` | Authenticated | Gợi ý ứng viên phù hợp |
| `POST` | `/api/ai/rerank-matches` | Authenticated | Xếp hạng lại kết quả matching |
| `POST` | `/api/recommendations/cv` | Authenticated | Gợi ý việc làm dựa trên CV |
| `GET` | `/api/recommendations/job-needs` | Authenticated | Gợi ý việc làm theo nhu cầu đã lưu |
| `POST` | `/api/recommendations/cv-text` | Authenticated | Gợi ý việc làm từ nội dung text CV |
| `POST` | `/api/recommendations/jobs/{jobId}/event` | Authenticated | Ghi nhận tương tác gợi ý (click/apply) |
| `GET` / `POST` | `/api/forum/posts` | Public (`GET`) / Auth (`POST`) | Xem / đăng bài diễn đàn (JSON hoặc multipart) |
| `GET` / `PUT` / `DELETE` | `/api/forum/posts/{postId}` | Public (`GET`) / Auth | Xem / sửa / xóa bài viết |
| `POST` | `/api/forum/posts/{postId}/likes` | Authenticated | Thích / bỏ thích bài viết |
| `POST` | `/api/forum/posts/{postId}/comments` | Authenticated | Bình luận bài viết |
| `PUT` / `DELETE` | `/api/forum/comments/{commentId}` | Authenticated | Sửa / xóa bình luận |
| `POST` | `/api/forum/reports` | Authenticated | Báo cáo vi phạm trên diễn đàn |
| `GET` | `/api/career-guides` & `/api/career-guides/{slug}` | Public | Danh sách / chi tiết cẩm nang nghề nghiệp |
| `GET` | `/api/notifications` & `/api/notifications/unread-count` | Authenticated | Danh sách thông báo & số chưa đọc |
| `PUT` | `/api/notifications/{notificationId}/read` & `/read-all` | Authenticated | Đánh dấu đã đọc thông báo |
| `GET` / `PUT` | `/api/notifications/preferences` | Authenticated | Cài đặt nhận thông báo |
| `GET` | `/api/tools/salary-benchmark` | Public | Tra cứu mức lương tham khảo |
| `GET` / `POST` / `DELETE` | `/api/tools/sessions` (`/{id}`) | Authenticated | Quản lý phiên lưu công cụ tính toán |
| `GET` | `/api/skills` | Public | Danh mục kỹ năng |

---

## 10. Admin (`/api/admin`)

| Method | Endpoint | Auth | Mô tả |
|---|---|---|---|
| `GET` | `/api/admin/stats` | Admin | Thống kê tổng quan hệ thống |
| `GET` | `/api/admin/audit-logs` | Admin | Nhật ký kiểm toán hành động |
| `GET` | `/api/admin/users` | Admin | Danh sách người dùng |
| `PUT` | `/api/admin/users/{id}/role` | Admin | Thay đổi vai trò người dùng |
| `DELETE` | `/api/admin/users/{id}` | Admin | Xóa người dùng |
| `GET` / `PUT` / `DELETE` | `/api/admin/companies` (`/{id}`) | Admin | Quản lý công ty |
| `GET` | `/api/admin/companies/verifications` | Admin | Danh sách yêu cầu xác minh công ty |
| `POST` | `/api/admin/companies/{companyId}/verify` | Admin | Phê duyệt xác minh công ty |
| `POST` | `/api/admin/companies/{companyId}/reject` | Admin | Từ chối xác minh công ty |
| `POST` | `/api/admin/companies/{companyId}/suspend` | Admin | Đình chỉ công ty |
| `GET` / `PUT` / `DELETE` | `/api/admin/jobs` (`/{id}`) | Admin | Quản lý tin tuyển dụng |
| `POST` | `/api/admin/job-alerts/run` | Admin | Chạy job gửi cảnh báo việc làm |
| `GET` | `/api/admin/ai/monitoring` & `/ai/training-events` | Admin | Giám sát dịch vụ AI & sự kiện huấn luyện |
| `POST` / `PUT` / `DELETE` | `/api/admin/career-guides` (`/{id}`, `/{id}/publish`) | Admin | Quản lý & xuất bản cẩm nang nghề nghiệp |
| `POST` | `/api/admin/skills` | Admin | Thêm kỹ năng vào danh mục |
| `GET` / `PUT` | `/api/admin/forum/reports` (`/{reportId}`) | Admin | Xem / xử lý báo cáo diễn đàn |
| `POST` | `/api/admin/forum/reports/{reportId}/review` | Admin | Đánh dấu đã rà soát báo cáo |
| `PUT` / `DELETE` / `POST` | `/api/admin/forum/posts/{postId}` (`/hide`, `/restore`) | Admin | Ẩn / xóa / khôi phục bài viết |
| `POST` | `/api/admin/forum/comments/{commentId}/restore` | Admin | Khôi phục bình luận |
| `GET` | `/api/admin/forum/violations` | Admin | Danh sách vi phạm diễn đàn |
| `POST` | `/api/admin/forum/users/{userId}/warn` & `/mute` | Admin | Cảnh cáo / khóa quyền đăng bài người dùng |
