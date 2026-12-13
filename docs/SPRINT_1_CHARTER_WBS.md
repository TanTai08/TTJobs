# TTJobs · Charter, WBS và lịch bàn giao

Bản rà soát ngày 04/12/2026 cho học phần Quản lý dự án phần mềm tại VKU. Sprint 1 là mốc **Ổn định bản chạy** trên kế hoạch Kanban. Ngày lập tài liệu và thời lượng ước lượng dưới đây được ghi riêng với lịch sử thực hiện.

## Project Charter

| Mục | Nội dung |
| --- | --- |
| 1. Nhận diện | TTJobs · Nhóm 10 — The Five. Người phụ trách: Hoàng Tấn Tài (`TanTai08`). Giảng viên: TS. Nguyễn Thanh Tuấn. Project Key đề xuất: TTJOBS. Lớp học phần: Quản lý dự án phần mềm (4). Project Key chính thức chờ xác nhận. |
| 2. Lý do | Cung cấp nền tảng tìm việc, nộp hồ sơ và quản lý ứng viên, đồng thời lưu minh chứng quản lý dự án. |
| 3. Mục tiêu | Demo được hai vai trò, có kết quả kiểm thử truy xuất theo SHA, có bản bàn giao chạy được và bộ hồ sơ nộp. |
| 4. Trong phạm vi | Đăng nhập phân vai trò, tìm và lưu việc, nộp CV, recruiter xem CV và cập nhật trạng thái, triển khai demo, QA và hồ sơ dự án. |
| 5. Ngoài phạm vi nghiệm thu cốt lõi | AI, diễn đàn và phỏng vấn trực tuyến là phần giới thiệu thêm nếu nhóm xác nhận phạm vi. |
| 6. Nguồn mã | Có mã nguồn kế thừa và các phần nhóm bổ sung. Đối chiếu nguồn và SHA tại [timeline evidence](PROJECT_TIMELINE_EVIDENCE.md). Sourcing Pathway theo biểu mẫu lớp chờ xác nhận. |
| 7. Stakeholder và PO | TS. Nguyễn Thanh Tuấn (giảng viên phụ trách học phần), Nhóm 10 — The Five (nhóm thực hiện), ứng viên và nhà tuyển dụng (hai nhóm người dùng mục tiêu). Đề xuất Hoàng Tấn Tài (`TanTai08`) làm PO nội bộ, phụ trách chốt phạm vi, ưu tiên tính năng và xác nhận đầu ra theo tiêu chí đã thống nhất. Chờ nhóm xác nhận phân công. |
| 8. Vai trò | Ngô Nhật điều phối. Tấn Tài phụ trách kỹ thuật/triển khai. Quốc Thiên phụ trách backend. Hoàng Trọng phụ trách frontend. Trần Tiến phụ trách QA/UAT. Phần thông tin sinh viên và tỷ lệ theo bản Drive được đề cập tại #4. |
| 9. Đầu ra | Charter, WBS/CPM, board và hồ sơ rủi ro/thay đổi/Retro, sản phẩm demo, biên bản QA/UAT, báo cáo và slide. |
| 10. Mốc | Sprint 1 ổn định bản chạy. Sprint 2 nghiệm thu và bàn giao, kết thúc ngày 13/12/2026. Ngày thi: 14/12/2026. Hạn nộp chính thức chờ đối chiếu. |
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

Gói E có thể chuẩn bị kịch bản sớm. Mốc bắt đầu trong CPM là lúc có bản tích hợp để thực hiện hồi quy. Gói G biểu diễn thời lượng tổng hợp hồ sơ, còn theo dõi rủi ro diễn ra trong suốt dự án. Mốc kiểm soát Sprint 1 được đề xuất khi hoàn tất phạm vi ổn định bản chạy liên quan A/B/C, sau đó dùng kết quả làm đầu vào nghiệm thu và bàn giao. Milestone GitHub là nơi đối chiếu việc thuộc từng mốc.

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

Nguồn đối chiếu: [Charter #4](https://github.com/TanTai08/TTJobs/issues/4), [WBS #9](https://github.com/TanTai08/TTJobs/issues/9), [bảng phân công](https://docs.google.com/spreadsheets/d/1LLgVDMrBhsA6G6C0bVWVMa891NLdicib/edit), [Kanban](https://github.com/users/TanTai08/projects/11/views/1). Rà soát kỹ thuật ngày 13/12/2026 tại [hồ sơ bàn giao](PROJECT_HANDOFF_EVIDENCE.md).

## Đối chiếu danh sách chức năng với WBS

Nguồn là CSV `Phan-cong-TTJobs-55-cong-viec.csv` do nhóm cung cấp. Bảng đi theo 25 dòng ngày của CSV. Các ngày là nhãn trong nguồn phân công. Issue dẫn chiếu chỉ bao phủ phần nêu rõ trong cột đối chiếu. Phần mở rộng để nhóm quyết định trong Charter hoặc Change Request. Bảng không dùng để xác nhận ngày thực hiện hay trạng thái hoàn thành.

| Dòng CSV | Đối chiếu phần cốt lõi | Phần mở rộng hoặc cần xác nhận riêng |
| --- | --- | --- |
| 28/09 | B/E/F · #14, #15, #16 cho đăng nhập, phân quyền và điều hướng | Đăng ký, đổi mật khẩu. Đăng xuất chỉ đối chiếu ở ca đổi phiên UAT |
| 30/09 | B/C · #5, #10 cho trang việc làm, tìm/lọc, sắp xếp và chi tiết | — |
| 02/10 | B/C · #6, #10 cho hồ sơ/CV dùng trong ứng tuyển | Quản lý hồ sơ đầy đủ và nháp thư xin việc |
| 05/10 | — | Dashboard, quyền tài khoản, nhật ký và báo cáo Admin |
| 06/10 | — | Điều hướng Admin sau đăng nhập |
| 07/10 | C/E · #12, #7 cho workspace Recruiter | Quản lý thành viên, hồ sơ công ty và yêu cầu xác minh |
| 10/10 | — | Đổi email và quên mật khẩu |
| 13/10 | — | Xét duyệt doanh nghiệp và quản lý tin qua Admin |
| 16/10 | — | Vòng đời tin do Recruiter đăng và chiến dịch |
| 19/10 | — | Trang công ty, tin theo công ty, theo dõi và đánh giá |
| 21/10 | B/E · #6, #15 cho nộp file CV và kết quả kiểm tra | Trích xuất kỹ năng, thông báo, email và quản lý Cloudinary ngoài luồng nộp |
| 22/10 | B/C/E · #5, #10, #15 cho lưu/bỏ lưu | Lưu bộ lọc và thiết lập nhu cầu |
| 23/10 | B · #5, PR #3 cho đếm và phân trang | — |
| 24/10 | B/C/F · #6, #10, #14, #16 cho nộp và theo dõi trạng thái | Rút hồ sơ |
| 28/10 | B/C/E/F · #7, #12, #14, #16 cho lọc hồ sơ, xem CV và đổi trạng thái | Cập nhật hàng loạt và phỏng vấn là ca riêng cần xác nhận phạm vi |
| 03/11 | — | Diễn đàn, kiểm duyệt, cẩm nang và quản lý kỹ năng |
| 05/11 | B/E · #6, #15 cho lỗi CV và phương án dùng CV TTJobs | Thay đổi nội dung thông báo cần minh chứng riêng |
| 07/11 | — | Cẩm nang, lộ trình AI và bộ công cụ |
| 09/11 | — | Nhắn tin, đính kèm và cuộc gọi phỏng vấn |
| 12/11 | — | Kết nối Recruiter và theo dõi lượt xem hồ sơ |
| 17/11 | — | Sàng lọc AI và xuất báo cáo tuyển dụng |
| 18/11 | C/E · #12, #7 cho mở workspace và đăng nhập Recruiter | Cần minh chứng riêng cho lỗi nút điều hướng nếu dùng làm ca hồi quy |
| 22/11 | — | Giám sát AI, xuất dữ liệu và xếp hạng ứng viên |
| 26/11 | B · #5, PR #3 cho lưu việc đồng thời | — |
| 28/11 | — | Gợi ý việc làm và lịch phỏng vấn của ứng viên |

Đối chiếu cùng [Charter trên Drive](https://docs.google.com/document/d/16IyXVg62-AHKYDgDYM_G78jYpfIFhTcu/edit) và [WBS Dictionary trên Drive](https://docs.google.com/document/d/1BFCD3NVpXATxfGMB3ZtY_Q8lIOgyy7da/edit). Bản Charter trên Drive ghi chờ phê duyệt. Bản WBS trên Drive là đường cơ sở đề xuất, còn bảng CPM ở trên chờ xác nhận thời lượng và quan hệ phụ thuộc.
