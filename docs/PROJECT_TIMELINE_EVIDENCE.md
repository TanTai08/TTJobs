# Hồi cứu các mốc phân công TTJobs

Tổng hợp ngày 03/12/2026 (UTC+7) để đối chiếu hồ sơ tại [Issue #8](https://github.com/TanTai08/TTJobs/issues/8).

Mười mốc kế hoạch dưới đây được lấy từ [PR #25](https://github.com/TanTai08/TTJobs/pull/25). Ngày ở cột thứ nhất là mốc mô phỏng trong kế hoạch. Ngày ở cột thứ ba là ngày GitHub ghi cho commit nguồn, theo giờ Việt Nam. Các link chứng minh nội dung cụ thể của từng commit nguồn. Mức độ hoàn thành từng luồng cần đối chiếu thêm với kết quả kiểm thử và nghiệm thu.

| Mốc kế hoạch | Nội dung ghi nhận | Ngày commit nguồn | Minh chứng GitHub |
| --- | --- | --- | --- |
| 2026-10-27 | Tích hợp frontend/backend | 2026-11-29 | [`ed16ec5`](https://github.com/TanTai08/TTJobs/commit/ed16ec5fd42e70e17af0fcd6af929399756f62be) · chore: track frontend source in TTJobs |
| 2026-10-30 | Sửa API, Flyway | 2026-11-28 | [`a1306a2`](https://github.com/TanTai08/TTJobs/commit/a1306a2069f4acb1d959feef213f029f8da354bc) · fix: giữ mã lỗi lưu việc và cấu hình Flyway an toàn |
| 2026-11-03 | Tích hợp frontend vào main | 2026-11-29 | [`ed16ec5`](https://github.com/TanTai08/TTJobs/commit/ed16ec5fd42e70e17af0fcd6af929399756f62be) · chore: track frontend source in TTJobs |
| 2026-11-08 | Kiểm thử hồi quy ứng viên | 2026-11-29 | [`b60ea12`](https://github.com/TanTai08/TTJobs/commit/b60ea129c3d18eee82ea692e70f422bae99b7f4b) · test: add candidate regression matrix for issue #15 |
| 2026-11-12 | Tài liệu UAT | 2026-11-29 | [`3257459`](https://github.com/TanTai08/TTJobs/commit/3257459df7801d54540edc84fcf3b6baa3d9973f) · docs: prepare two-role UAT and demo plan for issue #16 |
| 2026-11-17 | Kiểm thử Recruiter | 2026-11-29 | [`a982c0f`](https://github.com/TanTai08/TTJobs/commit/a982c0f03842640bd51373e81eb7d4e3309283fd) · test: cover unauthenticated recruiter workspace access |
| 2026-11-21 | Bàn giao kỹ thuật | 2026-11-28 | [`2b04c98`](https://github.com/TanTai08/TTJobs/commit/2b04c981697a0b3119fff73b95ede4e7f57252dd) · chore: ổn định CI và chuẩn bị bàn giao kỹ thuật |
| 2026-11-25 | Sửa giao diện Recruiter mobile | 2026-11-29 | [`95ccea6`](https://github.com/TanTai08/TTJobs/commit/95ccea6689fd2596aa88e0d20e44ceaddc8ec710) · fix: keep mobile account dropdown within viewport |
| 2026-11-27 | Sửa banner mobile | 2026-11-29 | [`78471ae`](https://github.com/TanTai08/TTJobs/commit/78471ae2681b4a9c92408f1cc07b13ca24126fb6) · fix: prevent featured jobs banner overlapping cards on mobile |
| 2026-11-29 | Chốt kiểm thử, nghiệm thu | 2026-11-30 | [`e574c40`](https://github.com/TanTai08/TTJobs/commit/e574c403686eb35d543a08861c4a1262c979f7a0) · docs: ghi kết quả nghiệm thu backend TTJobs |

Hai mốc tích hợp frontend cùng tham chiếu `ed16ec5`. Một commit nguồn có thể liên quan nhiều mốc, và được tính một lần khi thống kê lịch sử. Các mốc trước ngày commit nguồn cần bổ sung minh chứng độc lập nếu dùng để xác nhận hoạt động vào thời điểm đó.

## Đối chiếu từng mốc

Bổ sung ngày 13/12/2026. Các mục được sắp theo lịch phân công để dễ đối chiếu. Nội dung ghi phạm vi của bằng chứng và kết quả đã xác minh.

### 27/10 — Tích hợp frontend/backend

Commit `ed16ec5` đưa mã nguồn React vào cùng repo với Spring Boot. Trên `main`, hai phần nằm ở `frontend/` và `backend/`. Đây là bằng chứng về cấu trúc repo. Bằng chứng chạy ứng dụng và API nằm trong kiểm tra `core-smoke` của CI. [Thay đổi tích hợp](https://github.com/TanTai08/TTJobs/commit/ed16ec5fd42e70e17af0fcd6af929399756f62be) · [Lượt CI có core-smoke](https://github.com/TanTai08/TTJobs/actions/runs/46156350159)

### 30/10 — Sửa API, Flyway

Phạm vi PR #3 gồm xử lý lưu trùng, cấu hình Flyway và API đếm tin công khai. Kiểm thử ghi nhận hai yêu cầu lưu cùng tin nhận `200` và `409`, chỉ một bản ghi được tạo. PostgreSQL mới áp dụng đủ 42 migration và Maven đạt 188/188 bài. [PR sửa backend](https://github.com/TanTai08/TTJobs/pull/3) · [Kết quả lưu đồng thời và Flyway](https://github.com/TanTai08/TTJobs/issues/5)

### 03/11 — Tích hợp frontend vào main

PR #22 đưa commit `ed16ec5` vào `main` qua merge commit `28e466a`. Mốc này ghi thời điểm thay đổi được nhập vào nhánh chung. Mốc 27/10 và mốc này cùng tham chiếu một thay đổi mã nguồn. [PR đưa frontend vào main](https://github.com/TanTai08/TTJobs/pull/22) · [Merge commit](https://github.com/TanTai08/TTJobs/commit/28e466aa68e456ac8eacca8db70130b24a0a673a)

### 08/11 — Kiểm thử hồi quy ứng viên

PR #19 bổ sung ma trận kiểm thử cho issue #15. Khi trích kết quả, xem phần đối chiếu minh chứng theo từng ca. Chẳng hạn, ảnh báo sai thông tin đăng nhập xác nhận thông báo xuất hiện. Việc xác định riêng trường nào sai hoặc trạng thái token vẫn cần bằng chứng riêng. [PR ma trận kiểm thử](https://github.com/TanTai08/TTJobs/pull/19) · [Ma trận và minh chứng theo ca](TEST_MATRIX_CANDIDATE.md)

### 12/11 — Tài liệu UAT

PR #20 bổ sung kịch bản hai vai. Tài liệu hiện dẫn ảnh chọn CV, ảnh ứng tuyển thành công và ảnh hồ sơ đã nộp của cùng một tin. Kết quả API cho trường hợp nộp trùng được ghi riêng ở issue #14. [PR tài liệu UAT](https://github.com/TanTai08/TTJobs/pull/20) · [Kịch bản UAT và minh chứng](UAT_DEMO_TWO_ROLES.md) · [Kiểm tra nộp trùng](https://github.com/TanTai08/TTJobs/issues/14)

### 17/11 — Kiểm thử Recruiter

Commit `a982c0f` bổ sung bài kiểm tra chặn người chưa đăng nhập khi gọi API nhà tuyển dụng. Phần trình diễn giao diện và từng bước xử lý hồ sơ có nhật ký UAT riêng trong issue #7. [PR kiểm thử Recruiter](https://github.com/TanTai08/TTJobs/pull/21) · [Nhật ký UAT Recruiter](RECRUITER_UAT_EVIDENCE.md)

### 21/11 — Bàn giao kỹ thuật

PR #2 bổ sung quy trình CI và hướng dẫn chạy ứng dụng. Khi bàn giao, dùng hướng dẫn kỹ thuật để dựng môi trường. Dùng danh mục minh chứng bàn giao để tìm hồ sơ, rủi ro và tài liệu dự án. [PR bàn giao kỹ thuật](https://github.com/TanTai08/TTJobs/pull/2) · [Hướng dẫn chạy](TECHNICAL_HANDOFF.md) · [Danh mục minh chứng](PROJECT_HANDOFF_EVIDENCE.md)

### 25/11 — Sửa giao diện Recruiter mobile

Commit `95ccea6` chỉnh vị trí và chiều rộng menu tài khoản để menu nằm trong khung nhìn trên màn hình nhỏ. PR #23 đưa thay đổi vào `main`. Các kiểm tra giao diện khác được ghi ở tài liệu nghiệm thu frontend. [Commit sửa menu tài khoản](https://github.com/TanTai08/TTJobs/commit/95ccea6) · [PR sửa giao diện mobile](https://github.com/TanTai08/TTJobs/pull/23) · [Minh chứng frontend](FRONTEND_ACCEPTANCE_EVIDENCE.md)

### 27/11 — Sửa banner mobile

PR #24 đưa bản sửa lên `main` tại `7805b82`. CSS cho banner chiếm trọn hàng trên màn hình nhỏ và cho phép các nút ở tiêu đề xuống dòng, xử lý tình trạng banner chồng lên thẻ việc làm. Khi đối chiếu lịch sử `main`, dùng commit được merge này. [Bản sửa có trên main](https://github.com/TanTai08/TTJobs/commit/7805b8289cc3c4e82de73d04ee29c54310ed0e4e) · [PR sửa banner](https://github.com/TanTai08/TTJobs/pull/24)

### 29/11 — Chốt kiểm thử, nghiệm thu

Ngày 29/11/2026 là ngày chạy kiểm thử backend trên `c1715ee`. Bốn issue ghi kết quả lưu việc, nộp hồ sơ, dữ liệu mẫu và phân quyền. Luồng dùng CV tạo trong TTJobs đạt. Lần thử tải PDF trả `503` vì môi trường thử nghiệm thiếu cấu hình Cloudinary. [Bản backend đã kiểm thử](https://github.com/TanTai08/TTJobs/commit/c1715ee3823407ace18bc1e9cf9307cb872468aa) · [#5 Lưu việc](https://github.com/TanTai08/TTJobs/issues/5) · [#6 Nộp hồ sơ](https://github.com/TanTai08/TTJobs/issues/6) · [#13 Dữ liệu mẫu](https://github.com/TanTai08/TTJobs/issues/13) · [#14 Phân quyền](https://github.com/TanTai08/TTJobs/issues/14)
