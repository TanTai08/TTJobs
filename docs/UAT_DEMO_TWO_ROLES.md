# Kế hoạch UAT và diễn tập demo hai vai trò — Issue #16

## Tóm tắt kết quả cập nhật ngày 13/12/2026 (UTC+7)

| Nhóm | Kết quả |
|---|---:|
| Candidate (UAT-C01–C05) | **5/5 PASS** |
| Recruiter (UAT-R01–R05) | **5/5 PASS** |
| **Tổng cộng** | **10/10 PASS** |

Minh chứng Candidate: [C01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668609183), [C02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668618484), [C03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668631273), [C04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668640462), [C05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668649254).

Minh chứng Recruiter: [R01](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668664566), [R02](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668832375), [R03](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668839743), [R04](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668845757), [R05](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7668852101).

Ghi chú: PASS áp dụng cho 10 thao tác có comment minh chứng gắn trực tiếp từng mã ca. URL/SHA triển khai, thiết bị/trình duyệt và stakeholder sign-off vẫn cần được xác nhận riêng; không suy diễn các thông tin này từ ảnh.


## Kết quả UAT cập nhật ngày 13/12/2026


| Nhóm | Kết quả | Minh chứng |
|---|---:|---|
| Ứng viên (UAT-C01–C05) | **5/5 PASS** | Ảnh thao tác thực tế được liên kết tại từng ca ở Issue #16 |
| Nhà tuyển dụng (UAT-R01–R05) | **5/5 PASS** | Ảnh thao tác thực tế được liên kết tại từng ca ở Issue #16 |
| **Tổng cộng** | **10/10 PASS** | Cả 10 ca Candidate và Recruiter đều có ảnh minh chứng gắn riêng từng mã |

> Các ca C01–C05 và R01–R05 được đánh dấu PASS theo ảnh có mô tả tương ứng trong Issue #16. Ảnh chứng minh thao tác được hiển thị, không tự chứng minh những điều kiện ngoài khung hình. Việc stakeholder ký xác nhận và đối chiếu URL/SHA triển khai vẫn là bước riêng.


- Người phụ trách: `Txtien-225`
- Ngày lập kế hoạch: 29/11/2026 (UTC+7)
- Hạn nội bộ: 30/11/2026 (UTC+7)
- Phạm vi: luồng Ứng viên và Nhà tuyển dụng
- Trạng thái tài liệu: **Đã có minh chứng thực hiện 10/10 ca UAT thuộc hai luồng Candidate và Recruiter; xác nhận stakeholder và thông tin môi trường triển khai còn chờ.**

## 1. Mục tiêu

Tổ chức một buổi User Acceptance Testing (UAT) và diễn tập demo để xác nhận hai luồng nghiệp vụ cốt lõi của TTJobs:

1. Ứng viên đăng nhập, tìm việc, xem tin tuyển dụng và nộp hồ sơ.
2. Nhà tuyển dụng đăng nhập, xem hồ sơ ứng tuyển tương ứng và cập nhật trạng thái xử lý.

UAT chỉ được xem là hoàn tất khi có người thử thực tế, kết quả từng ca, bằng chứng phù hợp và xác nhận của stakeholder. Việc chuẩn bị tài liệu hoặc chạy CI không thay thế xác nhận UAT.

## 2. Môi trường và baseline

| Hạng mục | Thông tin |
|---|---|
| Repo | `TanTai08/TTJobs` |
| Môi trường chạy | Docker Compose + Cloudflare Tunnel |
| URL demo HTTPS được cung cấp cho phiên UAT | [Mở trang đăng nhập TTJobs](https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login) |
| Địa chỉ local | `http://127.0.0.1:8088` |
| Git SHA bản triển khai được cung cấp | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` |
| Trạng thái xác minh | Đã ghi nhận môi trường, URL, local endpoint và SHA theo thông tin người thực hiện cung cấp. Tài liệu chưa tự kiểm tra khả năng truy cập URL hoặc đối chiếu SHA với tiến trình/container đang chạy; cần kiểm tra lại trước buổi demo nếu phiên UAT diễn ra ở thời điểm khác. |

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

## 6. Trình tự diễn tập demo đề xuất

1. PM giới thiệu mục tiêu, môi trường, phiên bản và phạm vi demo.
2. Người demo vai trò Ứng viên đăng nhập, tìm tin tuyển dụng, mở chi tiết và nộp CV mẫu.
3. Chuyển sang cửa sổ/profile Nhà tuyển dụng, đăng nhập và tìm hồ sơ vừa nộp.
4. Nhà tuyển dụng mở hồ sơ, cập nhật trạng thái và tải lại trang để xác nhận dữ liệu được lưu.
5. QA tổng hợp kết quả PASS/FAIL/BLOCKED cho từng ca, đính kèm bằng chứng và tạo issue cho lỗi phát sinh.
6. Stakeholder nêu ý kiến và xác nhận nghiệm thu hoặc ghi rõ các điều kiện còn tồn tại.

## 7. Biểu mẫu ghi nhận kết quả buổi UAT

Đã cập nhật theo các minh chứng ảnh thực tế liên kết tại Issue #16. Cả 10 ca thuộc hai luồng Candidate và Recruiter đều có ảnh tương ứng và được ghi nhận PASS.

| Trường | Giá trị cần ghi |
|---|---|
| Ngày/giờ UAT | 13/12/2026 (UTC+7), theo thời điểm đăng các ảnh minh chứng; giờ thao tác cụ thể chưa được ghi riêng |
| Người đăng minh chứng | `Txtien-225` (theo tác giả comment; chưa xác nhận là người điều phối) |
| Người thử vai trò Ứng viên | Chưa xác nhận độc lập; ảnh được đăng bởi `Txtien-225` |
| Người thử vai trò Nhà tuyển dụng | Chưa xác nhận độc lập; ảnh được đăng bởi `Txtien-225` |
| Stakeholder nghiệm thu | Chờ PM xác nhận |
| Môi trường | Docker Compose + Cloudflare Tunnel (theo thông tin người thực hiện cung cấp) |
| URL HTTPS | [https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login](https://dictionary-toolbox-hostel-registrar.trycloudflare.com/login) |
| Local | `http://127.0.0.1:8088` |
| Git SHA được cung cấp | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` |
| Ghi chú xác minh | Đã ghi nhận URL và SHA; chưa có kết quả kiểm tra độc lập tình trạng URL/container tại thời điểm hiện tại. |
| Tổng số ca | 10 (10 PASS) |
| PASS / FAIL / BLOCKED / NOT RUN | **10 / 0 / 0 / 0** |
| Lỗi còn mở | Ghi ID issue, mức độ, người phụ trách |
| Kết luận | **UAT PASS về phạm vi 10 ca chức năng**; nghiệm thu chính thức chờ stakeholder xác nhận và hoàn thiện thông tin môi trường triển khai |

### Nhật ký từng ca

| Test ID | Người thử | Thời điểm | Kết quả thực tế / bằng chứng | Trạng thái | Issue lỗi |
|---|---|---|---|---|---|
| UAT-C01 đến UAT-C05 | Txtien-225 (theo người đăng ảnh) | 13/12/2026 | Có ảnh tương ứng tại Issue #16, xem bảng Mục 4 | **5 PASS** | — |
| UAT-R01 đến UAT-R05 | Txtien-225 (theo người đăng ảnh) | 13/12/2026 | Có ảnh tương ứng tại Issue #16, xem bảng Mục 5 | **5 PASS** | — |

## 8. Quy tắc phân loại kết quả

- **PASS:** thao tác đã thực hiện trên môi trường được ghi nhận, kết quả thực tế đúng mong đợi và có bằng chứng.
- **FAIL:** đã thực hiện nhưng kết quả khác mong đợi; cần ghi bước tái hiện, kết quả mong đợi/thực tế, ảnh hoặc log và tạo issue.
- **BLOCKED:** không thể thực hiện do môi trường, tài khoản, dữ liệu hoặc lỗi phụ thuộc.
- **NOT RUN:** chưa thực hiện.
- Lỗi mức Blocker/Critical ở luồng đăng nhập, nộp hồ sơ, xem hồ sơ hoặc cập nhật trạng thái phải được xử lý hoặc có quyết định chấp nhận rủi ro rõ ràng trước khi nghiệm thu.

## 9. Tiêu chí hoàn tất Issue #16

**Tiến độ hiện tại:** C01–C05 và R01–R05 đã có ảnh minh chứng và PASS (10/10 ca trong phạm vi UAT hai vai trò). Môi trường Docker Compose + Cloudflare Tunnel, URL HTTPS, địa chỉ local và Git SHA đã được ghi nhận theo thông tin người thực hiện cung cấp. Việc kiểm tra URL/container tại thời điểm nghiệm thu và stakeholder sign-off vẫn cần hoàn tất trước khi đóng Issue #16.

- [ ] Có tài khoản demo cho cả hai vai trò, được xác nhận hoạt động.
- [x] Đã ghi nhận môi trường Docker Compose + Cloudflare Tunnel, URL HTTPS, địa chỉ local và Git SHA của bản triển khai (theo thông tin người thực hiện cung cấp).
- [x] Các ca UAT trong phạm vi hai vai trò đã được thực hiện và ghi kết quả; 10/10 ca có trạng thái PASS.
- [ ] Lỗi phát hiện được ghi nhận thành issue và liên kết tại đây.
- [x] Đã đính kèm ảnh minh chứng cho 10/10 ca UAT tại Issue #16.
- [ ] PM phối hợp stakeholder xác nhận kết quả UAT.
- [ ] Nếu không thể tổ chức trực tiếp, ghi rõ demo local/video là phương án thay thế và không mô tả đó là UAT trực tiếp.

## 10. Xác nhận nghiệm thu

| Vai trò | Họ tên | Kết luận | Ngày xác nhận |
|---|---|---|---|
| QA/người điều phối | Chờ xác nhận | PENDING | — |
| Đại diện Ứng viên | Chờ xác nhận | PENDING | — |
| Đại diện Nhà tuyển dụng | Chờ xác nhận | PENDING | — |
| Stakeholder/PM | Chờ xác nhận | PENDING | — |

**Kết luận cập nhật ngày 13/12/2026:** Cả 10/10 ca UAT trong phạm vi hai vai trò Candidate và Recruiter (UAT-C01–C05, UAT-R01–R05) đều PASS theo ảnh minh chứng được liên kết tại Issue #16. Môi trường Docker Compose + Cloudflare Tunnel, URL HTTPS, địa chỉ local và Git SHA `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` đã được ghi nhận theo thông tin người thực hiện cung cấp. Việc kiểm tra URL/container tại thời điểm nghiệm thu, thiết bị/trình duyệt và chữ ký nghiệm thu của stakeholder/PM vẫn là các bước cần hoàn tất; tiếp tục mở Issue #16 cho đến khi có xác nhận nghiệm thu.
