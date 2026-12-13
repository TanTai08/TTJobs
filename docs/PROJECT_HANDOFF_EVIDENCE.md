# Minh chứng bàn giao TTJobs

Bản tổng hợp ngày 05/12/2026, đối chiếu kỹ thuật ngày 13/12/2026 (UTC+7) cho Issue [#8](https://github.com/TanTai08/TTJobs/issues/8) và [#11](https://github.com/TanTai08/TTJobs/issues/11).

## Rà soát kỹ thuật ngày 13/12/2026

- [15 issue đã đóng](https://github.com/TanTai08/TTJobs/issues?q=is%3Aissue+is%3Aclosed) và 15 thẻ Done. [Milestone đã đóng](https://github.com/TanTai08/TTJobs/milestones?state=closed) gồm Sprint 1 (7/7, hạn 05/12) và Sprint 2 (8/8, hạn 13/12). Theo trường iteration trên Board, hai nhóm lần lượt có 10 và 5 thẻ. #1, #12, #14 thuộc iteration 1 và Milestone 2. Số liệu 7 và 8 issue trong báo cáo này dùng Milestone. #15 đóng ngày 13/12, sau hạn Sprint 1.
- Gói B và C có [minh chứng API](https://github.com/TanTai08/TTJobs/issues/14) và [giao diện](FRONTEND_ACCEPTANCE_EVIDENCE.md). Luồng dùng CV trong hệ thống đã đạt. [Lần tải PDF tại #6](https://github.com/TanTai08/TTJobs/issues/6) gặp HTTP 503 khi thiếu Cloudinary.
- Gói D dùng [bản core](TECHNICAL_HANDOFF.md). Bản release v1.0.0 là mốc trước khi nhập [PR #43](https://github.com/TanTai08/TTJobs/pull/43) vào [main 88036cf](https://github.com/TanTai08/TTJobs/actions/runs/49094307113). Tên miền Quick Tunnel có thể thay đổi. Kiểm tra trang chủ và API trước khi demo. Dự phòng bằng local và video.
- Gói E và F có [Candidate](TEST_MATRIX_CANDIDATE.md), [Recruiter](RECRUITER_UAT_EVIDENCE.md) và [13 ca UAT được nghiệm thu nội bộ](UAT_DEMO_TWO_ROLES.md). Các bộ kiểm thử có thao tác trùng nhau. SHA checkout máy demo là `7805b82`. Image backend chưa xác định được commit build. Xác nhận PM và đại diện người dùng được theo dõi riêng.
- D1 và D2 là đề xuất mở rộng theo [WBS](SPRINT_1_CHARTER_WBS.md). [AdminController](../backend/src/main/java/com/ttjobs/backend/controller/AdminController.java) có API thống kê, quản lý người dùng, đổi quyền và đọc nhật ký. [Bài kiểm tra phân quyền](../backend/src/test/java/com/ttjobs/backend/integration/SecurityAuthorizationIntegrationTest.java) bao gồm truy cập thống kê. [Router frontend](../frontend/src/main.jsx) cho ADMIN dùng khu vực tuyển dụng. Chưa có bằng chứng nghiệm thu giao diện dashboard Admin, đổi quyền và nhật ký riêng. Các mục này nằm ngoài 13 ca đã xác nhận.

## Hồ sơ nộp

- [Board Kanban](https://github.com/users/TanTai08/projects/11/views/1) và [Charter, WBS, CPM](SPRINT_1_CHARTER_WBS.md).
- [Báo cáo kỹ thuật](https://drive.google.com/open?id=13p54vxPuDskMOI8EFBDUBVpku41dggzq), [slide bảo vệ](https://drive.google.com/open?id=16IQczNhMMHI_JjcZVHCHWv7RnCgpaBU_) và [video demo](https://drive.google.com/open?id=1ULLcJetMPZYniyz0gN6fQG6RF27mCQQ4).
- [Release v1.0.0](https://github.com/TanTai08/TTJobs/releases/tag/v1.0.0), [CI trên bản phát hành](https://github.com/TanTai08/TTJobs/actions/runs/46460699796/attempts/2), [nghiệm thu UAT #16](https://github.com/TanTai08/TTJobs/issues/16) và [bàn giao HTTPS #17](https://github.com/TanTai08/TTJobs/issues/17).

## Rủi ro, thay đổi và hồi cứu

| Đầu ra | Dấu vết đối chiếu |
| --- | --- |
| [Risk Register](https://drive.google.com/open?id=1EbG3_Jp5zHx1DbJ5K0n878q-NQM21YrZ) | Sáu rủi ro có người theo dõi, biện pháp và điểm hồi cứu hai Sprint. Bảng chấm gốc tuần 6 và 11 chưa được xác minh. |
| [Hồ sơ thay đổi](https://drive.google.com/open?id=1mXma2QxmJwaZmElT11BVSC4TeAg7Gz7H) | CR-001 tích hợp frontend qua [PR #22](https://github.com/TanTai08/TTJobs/pull/22). CR-002 sửa banner mobile qua [PR #24](https://github.com/TanTai08/TTJobs/pull/24). Chữ ký CCB riêng chưa được xác nhận. |
| [Hồi cứu Sprint](https://drive.google.com/open?id=1mQGd1G1Sg0hdUd8orw4PM8U1N5pTU4A5) | Tổng hợp 4Ls và Sailboat ngày 05/12. Biên bản họp và danh sách tham dự chờ xác nhận. |

## Kiểm tra trước khi nộp

Xác nhận chữ ký, quy cách tệp, quyền mở liên kết và URL HTTPS cùng SHA của phiên demo. Đối chiếu kết quả UAT theo từng ca có minh chứng.
