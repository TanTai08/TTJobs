# Test Matrix — Candidate Regression (Issue #15)

> **Kết quả hiện tại: 10/10 PASS theo ảnh minh chứng đã đăng tại Issue #15.** Các ảnh đã được mở và đối chiếu nội dung; phạm vi từng ca dưới đây được mô tả theo những gì ảnh thể hiện.

- **Owner:** `Txtien-225`
- **Related issues:** #5 (CI/Flyway/save concurrency), #6 (sample jobs and candidate application flow)
- **Prepared:** 29/11/2026 (UTC+7)
- **Evidence update:** 13/12/2026 (UTC+7)
- **Issue:** [#15 — Candidate Test Matrix](https://github.com/TanTai08/TTJobs/issues/15)

## 1. Test Matrix

| ID | Scenario | Kết quả thực tế đối chiếu từ ảnh | Minh chứng | Status |
|---|---|---|---|---|
| TC-01 | Candidate đăng nhập hợp lệ / P1 | Ảnh sau đăng nhập hiển thị khu vực tài khoản/Workspace Candidate; có ảnh trang đăng nhập trong cùng comment | [Ảnh TC-01](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411) | **PASS** |
| TC-02 | Đăng nhập sai mật khẩu / P1 | Form đăng nhập hiển thị thông báo `Invalid email or password` | [Ảnh TC-02](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669059000) | **PASS** |
| TC-03 | Lọc việc theo từ khóa và ngành nghề / P1 | Ảnh thể hiện bộ lọc từ khóa, ngành Công nghệ thông tin và danh sách kết quả; ảnh đối chiếu thứ hai hiển thị danh sách rộng hơn khi bỏ lọc | [Ảnh TC-03](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669076308) | **PASS** |
| TC-04 | Lọc theo ngành, kinh nghiệm và lương tối thiểu / P2 | Ảnh thể hiện ngành Công nghệ thông tin, kinh nghiệm Entry/Fresher, lương tối thiểu 15.000.000 VND và kết quả đã lọc | [Ảnh TC-04](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669088385) | **PASS** |
| TC-05 | Xem chi tiết tin tuyển dụng / P1 | Trang chi tiết tin tuyển dụng hiển thị tên vị trí, lương, địa điểm, kinh nghiệm và nội dung mô tả | [Ảnh TC-05](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669096281) | **PASS** |
| TC-06 | Lưu tin tuyển dụng / P1 | Nút trạng thái trên tin chuyển sang `Đã lưu`; danh sách Công việc đã lưu hiển thị tin tương ứng | [Ảnh TC-06](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669108964) | **PASS** |
| TC-07 | Bỏ lưu tin tuyển dụng / P1 | Nút trên tin trở về `Lưu tin`; ảnh danh sách đối chiếu thể hiện trạng thái danh sách đã lưu thay đổi | [Ảnh TC-07](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669121341) | **PASS** |
| TC-08 | Nộp hồ sơ bằng CV và kiểm tra danh sách đã ứng tuyển / P1 | Tin tuyển dụng hiển thị `Đã ứng tuyển`; danh sách Việc làm đã ứng tuyển hiển thị đúng tin Product Designer Senior - 069-4 | [Ảnh TC-08](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669131072) | **PASS** |
| TC-09 | Xác thực dữ liệu nộp hồ sơ khi chưa chọn CV / P1 | Form nộp hồ sơ hiển thị cảnh báo yêu cầu tải CV mới hoặc chọn CV đã lưu | [Ảnh TC-09](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669221916) | **PASS** |
| TC-10 | Đối chiếu dữ liệu công việc đã lưu giữa hai tài khoản Candidate / P1 | Ảnh cho thấy một tài khoản có tin đã lưu; tài khoản khác hiển thị danh sách đã lưu trống. Kết quả này xác nhận phạm vi UI của dữ liệu đã lưu giữa hai tài khoản | [Ảnh TC-10](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669257689) | **PASS** |

## 2. Ghi chú phạm vi bằng chứng

- TC-03 được mô tả theo bộ lọc từ khóa/ngành nghề thể hiện trong ảnh; ảnh không thể hiện thao tác lọc theo địa điểm.
- TC-04 được mô tả theo các trường ngành, kinh nghiệm và lương tối thiểu nhìn thấy trong ảnh; không mở rộng kết luận sang loại việc, lương tối đa hoặc phân trang.
- TC-09 xác nhận cảnh báo khi chưa chọn CV; không suy rộng thành mọi trường hợp job ID sai/thiếu.
- TC-10 xác nhận kết quả hiển thị danh sách việc đã lưu giữa hai tài khoản ở giao diện; không thay thế kiểm thử API 401/403.
- Đối chiếu thanh địa chỉ trên ảnh đính kèm tại #15 cho thấy TC-01 đến TC-10 đều có ảnh trên `dictionary-toolbox-hostel-registrar.trycloudflare.com`. Ví dụ, [TC-01](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411) hiển thị `/login` và [TC-10](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669257689) hiển thị `/user/saved`.
- [Tài cung cấp thông tin máy chạy Docker ngày 13/12](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7669237777) với cùng tên miền và Git SHA `7805b8289cc3c4e82de73d04ee29c54310ed0e4e`. SHA của image phục vụ các ca này chưa được xác minh. Xem [đối chiếu phiên UAT](UAT_DEMO_TWO_ROLES.md#1-môi-trường-và-baseline).
- CI là bằng chứng tự động riêng, không thay thế ảnh UAT/regression.

## 3. Defect log

Không có lỗi được ghi nhận trong 10 ca đã đối chiếu ảnh minh chứng.

| Defect | Related test | Reproduction / evidence | Severity | Priority | GitHub issue | Fix SHA | Retest |
|---|---|---|---|---|---|---|---|
| Không ghi nhận | — | 10 ca có ảnh minh chứng tại Issue #15 | — | — | — | — | — |

## 4. CI evidence

[GitHub Actions run #46156350159](https://github.com/TanTai08/TTJobs/actions/runs/46156350159) hoàn tất thành công trên commit `14ef236fe204e4e7062c1b555f81690c08678475`. Đây là kết quả CI tự động của repository, không phải SHA thực thi được xác nhận cho phiên chụp ảnh thủ công.

## 5. Checklist kết quả

- [x] TC-01 đến TC-10 đều có comment ảnh minh chứng tại Issue #15.
- [x] Đã mở và đối chiếu ảnh minh chứng theo từng mã ca.
- [x] Tên ca và kết quả thực tế đã được giới hạn theo nội dung nhìn thấy trong ảnh.
- [x] Kết quả tổng hợp 10/10 PASS đã được đồng bộ với bảng test matrix.
- [x] CI được ghi riêng, không nhầm với SHA thực thi của phiên ảnh.

**Kết luận:** Candidate regression — **10/10 PASS theo phạm vi ảnh minh chứng đã đối chiếu**.
