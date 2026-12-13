# Hướng dẫn sử dụng TTJobs (User Guide)

Tài liệu tóm tắt luồng sử dụng chính cho 3 vai trò trên nền tảng tuyển dụng **TTJobs**.

---

## 1. Dành cho Ứng viên (Candidate)

1. **Đăng ký & hoàn thiện hồ sơ**
   - Đăng ký tài khoản với vai trò **Candidate** và đăng nhập.
   - Vào khu vực **Hồ sơ cá nhân (`ProfileSettings`)** để cập nhật thông tin, ảnh đại diện và tải lên **CV (`MyCv`)** hoặc tạo CV trực tiếp tại **Tạo CV (`CreateCV`)**.
   - Thiết lập **Nhu cầu việc làm (`JobNeedsSettings`)** để hệ thống gợi ý việc làm phù hợp tại **Việc làm phù hợp (`MatchingJobs`)**.
2. **Tìm kiếm, lưu tin & ứng tuyển**
   - Tìm kiếm và lọc việc làm theo từ khóa, ngành nghề, địa điểm, loại hình, kinh nghiệm và mức lương tại trang **Danh sách việc làm (`JobsList`)**.
   - Lưu tin quan tâm (**Việc làm đã lưu**) hoặc nhấn **Ứng tuyển** kèm CV và thư giới thiệu (**Cover Letter**).
   - Theo dõi tiến độ xử lý hồ sơ (và rút đơn nếu cần) tại **Việc làm đã nộp (`AppliedJobs`)**.
3. **Trao đổi, phỏng vấn & công cụ hỗ trợ**
   - Nhắn tin trực tiếp với nhà tuyển dụng tại **Tin nhắn (`Messages`)** và tham gia phòng phỏng vấn 1-1 tại **Lịch phỏng vấn (`MyInterviews`)** (`/interviews/:interviewId/room`).
   - Sử dụng bộ **Công cụ nghề nghiệp (`Tools`)**: tính lương Gross–Net, thuế TNCN, BHXH một lần, BHTN, lãi suất kép, kế hoạch tiết kiệm, tra cứu mức lương, trắc nghiệm MBTI & Đa trí thông minh.
   - Tham gia thảo luận tại **Cộng đồng (`Community`)** và đọc **Cẩm nang nghề nghiệp (`CareerGuide`)**.

---

## 2. Dành cho Nhà tuyển dụng (Recruiter)

1. **Quản lý công ty & xác minh**
   - Tạo và cập nhật hồ sơ doanh nghiệp, logo và thành viên tại **Quản lý công ty (`RecruiterCompanies`)**.
   - Gửi yêu cầu xác minh doanh nghiệp để tăng độ tin cậy của tin tuyển dụng.
2. **Đăng tin & chiến dịch tuyển dụng**
   - Tạo mới, chỉnh sửa hoặc đóng tin tuyển dụng tại **Quản lý tin (`RecruiterJobs`)** và tổ chức **Chiến dịch (`RecruiterCampaigns`)**.
3. **Sàng lọc hồ sơ & phỏng vấn**
   - Xem danh sách ứng viên nộp hồ sơ tại **Hồ sơ ứng tuyển (`RecruiterApplications`)**, sử dụng tính năng **AI chấm điểm / sàng lọc**, và cập nhật trạng thái theo quy trình (`submitted` → `reviewing` → `shortlisted` → `interviewed` → `offered` → `hired` / `rejected`).
   - Chủ động tìm kiếm ứng viên tại **Tìm ứng viên (`RecruiterCandidateSearch`)**, nhắn tin tại **Chat (`RecruiterChat`)** và đặt lịch/mở phòng phỏng vấn 1-1 tại **Phỏng vấn (`RecruiterInterviews`)**.
   - Theo dõi chỉ số hiệu quả tại **Dashboard (`RecruiterDashboard`)** và **Báo cáo (`RecruiterReports`)**.

---

## 3. Dành cho Quản trị viên (Admin)

1. **Giám sát hệ thống**: Theo dõi thống kê tổng quan (`/api/admin/stats`), nhật ký kiểm toán (`/api/admin/audit-logs`) và trạng thái dịch vụ AI (`/api/admin/ai/monitoring`).
2. **Quản lý người dùng, công ty & tin tuyển dụng**: Phân quyền tài khoản, phê duyệt/từ chối/đình chỉ xác minh doanh nghiệp, và kiểm duyệt tin tuyển dụng.
3. **Kiểm duyệt cộng đồng & nội dung**: Xử lý báo cáo vi phạm diễn đàn (ẩn/khôi phục bài viết, cảnh cáo/khóa quyền đăng bài người dùng) và xuất bản bài viết Cẩm nang nghề nghiệp.
