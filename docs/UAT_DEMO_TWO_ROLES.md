# Kế hoạch UAT và diễn tập demo hai vai trò — Issue #16

## Tóm tắt kết quả cập nhật ngày 13/12/2026 (UTC+7)

| Nhóm | Kết quả |
|---|---:|
| Candidate (UAT-C01–C05) | **5/5 PASS** |
| Recruiter (UAT-R01–R05) | **5/5 PASS** |
| Phân quyền (UAT-A01–A03) | **3 ca PENDING** |
| Tổng cộng | **10/13 PASS; 3 PENDING** |

Minh chứng Candidate: [C01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668609183), [C02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668618484), [C03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668631273), [C04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668640462), [C05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668649254).

Minh chứng Recruiter: [R01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668664566), [R02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668832375), [R03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668839743), [R04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668845757), [R05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668852101).

Ghi chú: PASS chỉ áp dụng cho 10 thao tác có comment minh chứng gắn trực tiếp từng mã ca. URL/SHA deploy, thiết bị/trình duyệt, ba ca phân quyền và stakeholder sign-off vẫn cần xác nhận riêng; không suy diễn các thông tin này từ ảnh.


## Kết quả UAT cập nhật ngày 13/12/2026


| Nhóm | Kết quả | Minh chứng |
|---|---:|---|
| Ứng viên (UAT-C01–C05) | **5/5 PASS** | Ảnh thao tác thực tế được liên kết tại từng ca ở Issue #16 |
| Nhà tuyển dụng (UAT-R01–R05) | **5/5 PASS** | Ảnh thao tác thực tế được liên kết tại từng ca ở Issue #16 |
| Phân quyền (UAT-A01–A03) | **3/3 PENDING** | Chưa thấy minh chứng riêng cho các bước kiểm tra phân quyền |
| **Tổng cộng** | **10/13 PASS; 3/13 PENDING** | 10 ca Candidate/Recruiter có ảnh gắn riêng từng mã; 3 ca phân quyền chờ minh chứng |

> Các ca C01–C05 và R01–R05 được đánh dấu PASS theo ảnh có mô tả tương ứng trong Issue #16. Các ảnh chứng minh thao tác được hiển thị, không tự chứng minh những điều kiện ngoài khung hình. A01–A03 tiếp tục chờ bằng chứng kiểm tra phân quyền. Việc stakeholder ký xác nhận và đối chiếu URL/SHA triển khai vẫn là bước riêng.


- Người phụ trách: `Txtien-225`
- Ngày lập kế hoạch: 29/11/2026 (UTC+7)
- Hạn nội bộ: 30/11/2026 (UTC+7)
- Phạm vi: luồng Ứng viên và Nhà tuyển dụng
- Trạng thái tài liệu: **Đã có minh chứng thực hiện 10/13 ca UAT (C01–C05, R01–R05); A01–A03 và xác nhận stakeholder còn chờ.**

## 1. Mục tiêu

Tổ chức một buổi User Acceptance Testing (UAT) và diễn tập demo để xác nhận hai luồng nghiệp vụ cốt lõi của TTJobs:

1. Ứng viên đăng nhập, tìm việc, xem tin tuyển dụng và nộp hồ sơ.
2. Nhà tuyển dụng đăng nhập, xem hồ sơ ứng tuyển tương ứng và cập nhật trạng thái xử lý.

UAT chỉ được xem là hoàn tất khi có người thử thực tế, kết quả từng ca, bằng chứng phù hợp và xác nhận của stakeholder. Việc chuẩn bị tài liệu hoặc chạy CI không thay thế xác nhận UAT.

## 2. Môi trường và baseline

| Hạng mục | Thông tin |
|---|---|
| Repo | `TanTai08/TTJobs` |
| Nhánh baseline được ghi nhận trong Issue #1 | `main` |
| SHA triển khai HTTPS được Issue #1 ghi nhận | `c1715ee3823407ace18bc1e9cf9307cb872468aa` |
| URL HTTPS được ghi nhận | [TTJobs demo](https://furnishings-recreational-excitement-intensive.trycloudflare.com) |
| Frontend local theo README | `http://localhost:5173` |
| Backend health | `/actuator/health` |
| API base | `/api` |
| Trạng thái xác minh hiện tại | URL HTTPS là Quick Tunnel, phụ thuộc máy triển khai và tiến trình `cloudflared`; phải mở lại và xác nhận hoạt động ngay trước buổi UAT. Chưa xác minh được URL còn hoạt động tại thời điểm lập tài liệu. |

**Không đưa mật khẩu, JWT secret, token hoặc dữ liệu cá nhân thật vào tài liệu, commit hay ảnh chụp màn hình.** Tài khoản demo và mật khẩu phải được PM/QA cấp qua kênh riêng trước buổi thử.

## 3. Chuẩn bị trước buổi UAT

- [ ] PM xác nhận thời gian, người tham gia và stakeholder có quyền nghiệm thu.
- [ ] Xác nhận URL HTTPS hoạt động; nếu không, khởi động bản local theo hướng dẫn kỹ thuật.
- [ ] Ghi chính xác môi trường, URL, thời điểm và SHA đang chạy.
- [ ] Chuẩn bị một tài khoản Ứng viên demo.
- [ ] Chuẩn bị một tài khoản Nhà tuyển dụng demo có quyền xem hồ sơ của công ty tương ứng.
- [ ] Chuẩn bị ít nhất một tin tuyển dụng đang nhận hồ sơ và hồ sơ/CV mẫu không chứa dữ liệu nhạy cảm.
- [ ] Kiểm tra hai tài khoản đăng nhập được, phân quyền đúng vai trò.
- [ ] Mở sẵn trình duyệt, cửa sổ ẩn danh hoặc profile riêng để tránh nhầm session giữa hai vai trò.
- [ ] Chuẩn bị file ghi kết quả, ảnh/video bằng chứng và danh sách lỗi.
- [ ] Thống nhất phương án dự phòng: demo local hoặc video quay sẵn; phải ghi rõ nếu dùng phương án dự phòng thay cho UAT HTTPS trực tiếp.

## 4. Kịch bản UAT — vai trò Ứng viên (5/5 PASS)

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-C01 | Mở trang TTJobs và đăng nhập bằng tài khoản Ứng viên | Đăng nhập thành công, vào đúng giao diện ứng viên | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668609183) | PASS |
| UAT-C02 | Mở trang tìm việc và tìm theo từ khóa/vị trí | Danh sách việc làm hiển thị phù hợp với điều kiện tìm kiếm | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668618484) | PASS |
| UAT-C03 | Mở một tin tuyển dụng đang hoạt động | Hiển thị thông tin chi tiết tin tuyển dụng | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668631273) | PASS |
| UAT-C04 | Nộp hồ sơ cho tin tuyển dụng bằng CV mẫu | Hệ thống tiếp nhận hồ sơ và hiển thị thông báo/trạng thái phù hợp | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668640462) | PASS |
| UAT-C05 | Kiểm tra lịch sử/ danh sách hồ sơ đã nộp nếu giao diện hỗ trợ | Hồ sơ vừa nộp được ghi nhận, không tạo bản ghi trùng ngoài ý muốn | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668649254) | PASS |

## 5. Kịch bản UAT — vai trò Nhà tuyển dụng (5/5 PASS)

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-R01 | Đăng nhập bằng tài khoản Nhà tuyển dụng | Đăng nhập thành công, vào đúng giao diện nhà tuyển dụng | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668664566) | PASS |
| UAT-R02 | Mở danh sách hồ sơ ứng tuyển của tin tuyển dụng đã dùng ở UAT-C04 | Thấy hồ sơ của ứng viên vừa nộp | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668832375) | PASS |
| UAT-R03 | Mở chi tiết hồ sơ ứng viên | Thông tin hồ sơ/CV hiển thị theo quyền được cấp | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668839743) | PASS |
| UAT-R04 | Cập nhật trạng thái hồ sơ sang trạng thái hợp lệ tiếp theo (ví dụ: Đang xem xét) | Hệ thống lưu trạng thái và hiển thị trạng thái mới | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668845757) | PASS |
| UAT-R05 | Tải lại trang hoặc mở lại hồ sơ | Trạng thái mới vẫn được lưu, không bị mất sau khi tải lại | Đã thực hiện; [ảnh minh chứng](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668852101) | PASS |

## 6. Kiểm tra phân quyền và tính nhất quán

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-A01 | Dùng tài khoản Ứng viên truy cập URL/chức năng dành riêng cho Nhà tuyển dụng | Bị chặn hoặc chuyển hướng phù hợp; không xem/sửa dữ liệu trái quyền | Chưa chạy | NOT RUN |
| UAT-A02 | Dùng tài khoản Nhà tuyển dụng kiểm tra hồ sơ ngoài phạm vi công ty được phép | Không truy cập được dữ liệu ngoài quyền | Chưa chạy | NOT RUN |
| UAT-A03 | Đăng xuất vai trò thứ nhất rồi đăng nhập vai trò thứ hai trong session riêng | Không bị lẫn dữ liệu hoặc quyền giữa hai vai trò | Chưa chạy | NOT RUN |

## 7. Trình tự diễn tập demo đề xuất

1. PM giới thiệu mục tiêu, môi trường, phiên bản và phạm vi demo.
2. Người demo vai trò Ứng viên đăng nhập, tìm tin tuyển dụng, mở chi tiết và nộp CV mẫu.
3. Chuyển sang cửa sổ/profile Nhà tuyển dụng, đăng nhập và tìm hồ sơ vừa nộp.
4. Nhà tuyển dụng mở hồ sơ, cập nhật trạng thái và tải lại trang để xác nhận dữ liệu được lưu.
5. Thực hiện kiểm tra phân quyền ngắn nếu thời gian cho phép.
6. QA ghi kết quả PASS/FAIL/BLOCKED cho từng ca, đính kèm bằng chứng và tạo issue cho lỗi.
7. Stakeholder nêu ý kiến và xác nhận nghiệm thu hoặc ghi rõ các điều kiện còn tồn tại.

## 8. Biểu mẫu ghi nhận kết quả buổi UAT

Đã cập nhật theo các minh chứng ảnh thực tế liên kết tại Issue #16. Chỉ các ca có ảnh tương ứng mới được chuyển PASS; các ca phân quyền chưa có bằng chứng tiếp tục NOT RUN/PENDING.

| Trường | Giá trị cần ghi |
|---|---|
| Ngày/giờ UAT | 13/12/2026 (UTC+7), theo thời điểm đăng các ảnh minh chứng; giờ thao tác cụ thể chưa được ghi riêng |
| Người đăng minh chứng | `Txtien-225` (theo tác giả comment; chưa xác nhận là người điều phối) |
| Người thử vai trò Ứng viên | Chưa xác nhận độc lập; ảnh được đăng bởi `Txtien-225` |
| Người thử vai trò Nhà tuyển dụng | Chưa xác nhận độc lập; ảnh được đăng bởi `Txtien-225` |
| Stakeholder nghiệm thu | Chờ PM xác nhận |
| Môi trường | Chưa xác nhận HTTPS/local tại thời điểm chạy |
| URL thực tế | Ghi URL đã mở thành công |
| Git SHA thực tế | Ghi SHA của bản đang chạy |
| Tổng số ca | 13 (10 PASS, 3 NOT RUN) |
| PASS / FAIL / BLOCKED / NOT RUN | **10 / 0 / 0 / 3** |
| Lỗi còn mở | Ghi ID issue, mức độ, người phụ trách |
| Kết luận | **PENDING** — 10 ca Candidate/Recruiter có ảnh PASS; 3 ca phân quyền và stakeholder sign-off còn chờ |

### Nhật ký từng ca

| Test ID | Người thử | Thời điểm | Kết quả thực tế / bằng chứng | Trạng thái | Issue lỗi |
|---|---|---|---|---|---|
| UAT-C01 đến UAT-C05 | Txtien-225 (theo người đăng ảnh) | 13/12/2026 | Có ảnh tương ứng tại Issue #16, xem bảng Mục 4 | **5 PASS** | — |
| UAT-R01 đến UAT-R05 | Txtien-225 (theo người đăng ảnh) | 13/12/2026 | Có ảnh tương ứng tại Issue #16, xem bảng Mục 5 | **5 PASS** | — |
| UAT-A01 đến UAT-A03 | Chờ xác minh | Chưa có | Chưa thấy ảnh/log gắn riêng từng mã trong Issue #16 | PENDING (3/3) | — |

## 9. Quy tắc phân loại kết quả

- **PASS:** thao tác đã thực hiện trên môi trường được ghi nhận, kết quả thực tế đúng mong đợi và có bằng chứng.
- **FAIL:** đã thực hiện nhưng kết quả khác mong đợi; cần ghi bước tái hiện, kết quả mong đợi/thực tế, ảnh hoặc log và tạo issue.
- **BLOCKED:** không thể thực hiện do môi trường, tài khoản, dữ liệu hoặc lỗi phụ thuộc.
- **NOT RUN:** chưa thực hiện.
- Lỗi mức Blocker/Critical ở luồng đăng nhập, nộp hồ sơ, xem hồ sơ hoặc cập nhật trạng thái phải được xử lý hoặc có quyết định chấp nhận rủi ro rõ ràng trước khi nghiệm thu.

## 10. Tiêu chí hoàn tất Issue #16

**Tiến độ hiện tại:** C01–C05 và R01–R05 đã có ảnh và PASS (10/13). A01–A03 vẫn NOT RUN/PENDING do chưa có bằng chứng phân quyền riêng. URL/SHA của phiên chụp và stakeholder sign-off vẫn cần ghi nhận.

- [ ] Có tài khoản demo cho cả hai vai trò, được xác nhận hoạt động.
- [ ] Có môi trường HTTPS hoặc local và SHA thực tế của bản chạy.
- [ ] Các ca UAT được thực hiện và ghi kết quả, không để trống trạng thái.
- [ ] Lỗi phát hiện được ghi nhận thành issue và liên kết tại đây.
- [ ] Có bằng chứng phù hợp (ảnh/video/log), đã che thông tin đăng nhập và dữ liệu cá nhân.
- [ ] PM phối hợp stakeholder xác nhận kết quả UAT.
- [ ] Nếu không thể tổ chức trực tiếp, ghi rõ demo local/video là phương án thay thế và không mô tả đó là UAT trực tiếp.

## 11. Xác nhận nghiệm thu

| Vai trò | Họ tên | Kết luận | Ngày xác nhận |
|---|---|---|---|
| QA/người điều phối | Chờ xác nhận | PENDING | — |
| Đại diện Ứng viên | Chờ xác nhận | PENDING | — |
| Đại diện Nhà tuyển dụng | Chờ xác nhận | PENDING | — |
| Stakeholder/PM | Chờ xác nhận | PENDING | — |

**Kết luận cập nhật ngày 13/12/2026:** Có minh chứng cho 10/13 ca UAT: UAT-C01–C05 và UAT-R01–R05 đều PASS theo ảnh đính kèm tại Issue #16. UAT-A01–A03 ở trạng thái PENDING (chưa có minh chứng kiểm tra phân quyền). URL/SHA thực tế của phiên UAT, thiết bị/trình duyệt và xác nhận stakeholder/PM vẫn chưa được ghi nhận đầy đủ. Giữ Issue #16 mở cho đến khi hoàn tất các phần còn lại.
