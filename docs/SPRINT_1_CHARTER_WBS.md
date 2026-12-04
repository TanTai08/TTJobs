# TTJobs · Charter, WBS và lịch bàn giao

Bản rà soát ngày 04/12/2026 cho học phần Quản lý dự án phần mềm tại VKU. Sprint 1 là mốc **Ổn định bản chạy** trên kế hoạch Kanban. Ngày lập tài liệu và thời lượng ước lượng dưới đây được ghi riêng với lịch sử thực hiện.

## Project Charter

| Mục | Nội dung |
| --- | --- |
| 1. Nhận diện | TTJobs. Project Key đề xuất: TTJOBS. Lớp học phần, mã nhóm và Project Key chính thức chờ xác nhận. |
| 2. Lý do | Cung cấp nền tảng tìm việc, nộp hồ sơ và quản lý ứng viên, đồng thời lưu minh chứng quản lý dự án. |
| 3. Mục tiêu | Demo được hai vai trò, có kết quả kiểm thử truy xuất theo SHA, có bản bàn giao chạy được và bộ hồ sơ nộp. |
| 4. Trong phạm vi | Đăng nhập phân vai trò, tìm và lưu việc, nộp CV, recruiter xem CV và cập nhật trạng thái, triển khai demo, QA và hồ sơ dự án. |
| 5. Ngoài phạm vi nghiệm thu cốt lõi | AI, diễn đàn và phỏng vấn trực tuyến là phần giới thiệu thêm nếu nhóm xác nhận phạm vi. |
| 6. Nguồn mã | Có mã nguồn kế thừa và các phần nhóm bổ sung. Đối chiếu nguồn và SHA tại [timeline evidence](PROJECT_TIMELINE_EVIDENCE.md). Sourcing Pathway theo biểu mẫu lớp chờ xác nhận. |
| 7. Stakeholder | Nhóm phát triển, đại diện ứng viên và nhà tuyển dụng, giảng viên. Danh tính người xác nhận nghiệm thu chờ chốt. |
| 8. Vai trò | Ngô Nhật điều phối. Tấn Tài phụ trách kỹ thuật/triển khai. Quốc Thiên phụ trách backend. Hoàng Trọng phụ trách frontend. Trần Tiến phụ trách QA/UAT. Phần thông tin sinh viên và tỷ lệ theo bản Drive được đề cập tại #4. |
| 9. Đầu ra | Charter, WBS/CPM, board và hồ sơ rủi ro/thay đổi/Retro, sản phẩm demo, biên bản QA/UAT, báo cáo và slide. |
| 10. Mốc | Sprint 1 ổn định bản chạy. Sprint 2 nghiệm thu và bàn giao. Hạn nộp chính thức chờ đối chiếu. |
| 11. Nghiệm thu | CI đạt trên SHA được công bố, minh chứng thao tác hai vai trò, URL HTTPS/SHA demo có kiểm tra thực tế, tài liệu có liên kết tới nguồn và người xác nhận. |
| 12. Rủi ro và giới hạn | Quick Tunnel phụ thuộc máy triển khai, có phương án local. Upload CV phụ thuộc cấu hình Cloudinary. Evidence thiếu hoặc khác SHA được ghi rõ trong báo cáo. |
| 13. Phê duyệt | Ngô Nhật trình nhóm rà soát. Phạm vi, stakeholder/PO, giảng viên và bản Charter đã ký trên Drive đang chờ xác nhận. |

## WBS và từ điển gói công việc

Các gói dưới đây bao phủ toàn bộ phạm vi cốt lõi tại mục 4 và đầu ra quản lý tại mục 9. Mỗi issue phân công chính xuất hiện đúng một lần trong bảng. Số ngày là **ngày làm việc ước lượng cho kế hoạch**, cần Tấn Tài rà lại phụ thuộc trước khi dùng làm đường cơ sở.

| Mã | Gói công việc · người phụ trách | Đầu ra và tiêu chí nghiệm thu | Trước | Ngày | Issue |
| --- | --- | --- | --- | ---: | --- |
| A | Khởi động và kế hoạch · Ngô Nhật | Charter được xác nhận, WBS và CPM được rà | — | 5 | #4, #9 |
| B | Ổn định backend và dữ liệu · Quốc Thiên | CI, migration, seed, lưu việc và API ứng tuyển/phân quyền có kết quả kiểm tra | A | 7 | #5, #6, #13, #14 |
| C | Frontend hai vai trò · Hoàng Trọng | Minh chứng ứng viên desktop và recruiter/mobile, bản sửa giao diện có PR | A | 6 | #10, #12 |
| D | Triển khai và bàn giao · Tấn Tài | Stack chạy, URL demo, SHA, kiểm tra trang chủ và API, phương án local | B, C | 5 | #1, #17 |
| E | Thiết kế kiểm thử và hồi quy · Trần Tiến | Test Matrix và nhật ký chạy có kết quả, lỗi, môi trường và SHA | B, C | 5 | #7, #15 |
| F | UAT hai vai trò · Trần Tiến | Biên bản theo ca, minh chứng và trạng thái xác nhận stakeholder | D, E | 5 | #16 |
| G | Rủi ro, thay đổi và hồi cứu · Ngô Nhật | Risk Register, hồ sơ thay đổi thực tế và Retro được liên kết | A | 5 | #11 |
| H | Tổng hợp hồ sơ nộp · Ngô Nhật | Báo cáo, slide, rubric và đường dẫn minh chứng truy cập được | F, G | 5 | #8 |

Gói E có thể chuẩn bị kịch bản sớm. Mốc bắt đầu trong CPM là lúc có bản tích hợp để thực hiện hồi quy. Gói G biểu diễn thời lượng tổng hợp hồ sơ, còn theo dõi rủi ro diễn ra trong suốt dự án. Dần chốt mốc Sprint 1 khi hoàn tất phạm vi ổn định bản chạy liên quan A/B/C, sau đó dùng kết quả làm đầu vào nghiệm thu và bàn giao. Milestone GitHub là nơi đối chiếu việc thuộc từng mốc.

## Lịch CPM đề xuất

Mốc 0 là lúc bắt đầu kế hoạch. ES/EF là thời điểm bắt đầu/kết thúc sớm. LS/LF là thời điểm bắt đầu/kết thúc muộn. Dự trữ bằng LS − ES. Mô hình giả định các gói đủ người để chạy song song theo quan hệ trước–sau trong bảng.

| Gói | ES | EF | LS | LF | Dự trữ |
| --- | ---: | ---: | ---: | ---: | ---: |
| A | 0 | 5 | 0 | 5 | 0 |
| B | 5 | 12 | 5 | 12 | 0 |
| C | 5 | 11 | 6 | 12 | 1 |
| D | 12 | 17 | 12 | 17 | 0 |
| E | 12 | 17 | 12 | 17 | 0 |
| F | 17 | 22 | 17 | 22 | 0 |
| G | 5 | 10 | 17 | 22 | 12 |
| H | 22 | 27 | 22 | 27 | 0 |

Hai đường găng **A → B → D → F → H** và **A → B → E → F → H**, tổng **27 ngày làm việc ước lượng**. Vì Ngô Nhật phụ trách cả A, G và H, lịch sớm đặt ba gói này nối tiếp theo các khoảng 0–5, 5–10 và 22–27. Các mốc kiểm soát dự kiến gồm chốt kế hoạch (ngày 5), sẵn sàng tích hợp (ngày 12), sẵn sàng UAT (ngày 17), kết quả nghiệm thu (ngày 22) và khóa hồ sơ (ngày 27).

Nguồn đối chiếu: [Charter #4](https://github.com/TanTai08/TTJobs/issues/4), [WBS #9](https://github.com/TanTai08/TTJobs/issues/9), [bảng phân công](https://docs.google.com/spreadsheets/d/1LLgVDMrBhsA6G6C0bVWVMa891NLdicib/edit), [Kanban](https://github.com/users/TanTai08/projects/11/views/1). Cần đối chiếu tiếp từng dòng của bảng 55 đầu việc và ghi nhận lượt rà của Technical Lead.
