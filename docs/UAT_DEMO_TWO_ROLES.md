# Kế hoạch UAT và diễn tập demo hai vai trò — Issue #16

> **Đối chiếu ngày 04/12/2026 — phiên UAT 03/12/2026.** Trần Tiến thực hiện kiểm thử, Hoàng Tấn Tài đồng bộ tài liệu. [Issue #16](https://github.com/TanTai08/TTJobs/issues/16) đã đóng và checklist của issue ghi nhận đã chạy đủ 13 ca, có xác nhận PM/stakeholder. Bảng kết quả từng ca và bản xác nhận có tên/ngày chưa được liên kết đầy đủ trong hồ sơ được đối chiếu. Trạng thái theo minh chứng ở các bảng dưới không thay thế ghi nhận tổng hợp của issue.


- Người phụ trách: `Txtien-225`
- Ngày lập kế hoạch: 29/11/2026 (UTC+7)
- Hạn nội bộ: 30/11/2026 (UTC+7)
- Phạm vi: luồng Ứng viên và Nhà tuyển dụng
- Trạng thái tài liệu: **Đã có minh chứng cho một số ca Candidate và Recruiter trong Issue #16; các ca thiếu minh chứng theo mã được ghi CHỜ ĐỐI CHIẾU. Issue #16 đã tích xác nhận nghiệm thu. Bản xác nhận riêng chờ được liên kết.**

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

## 4. Kịch bản UAT — vai trò Ứng viên

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-C01 | Mở trang TTJobs và đăng nhập bằng tài khoản Ứng viên | Đăng nhập thành công, vào đúng giao diện ứng viên | Ảnh trang chủ sau khi gửi form và hộp lưu mật khẩu [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411). Ảnh trang lọc có Workspace ứng viên [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). Chưa ghi lại đầy đủ bước gửi form và xác nhận phiên. | MỘT PHẦN |
| UAT-C02 | Mở trang tìm việc và tìm theo từ khóa/vị trí | Danh sách việc làm hiển thị phù hợp với điều kiện tìm kiếm | Ảnh bộ lọc từ khóa IT và danh sách kết quả [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). [#10, ảnh tìm việc](https://github.com/TanTai08/TTJobs/issues/10#issuecomment-7264627914) là phiên đối chiếu trước. Chưa xác nhận riêng bộ lọc địa điểm. | PASS* |
| UAT-C03 | Mở một tin tuyển dụng đang hoạt động | Hiển thị thông tin chi tiết tin tuyển dụng | Ảnh chi tiết tin Property Consultant Senior - 043-2 [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). | PASS* |
| UAT-C04 | Nộp hồ sơ cho tin tuyển dụng bằng CV mẫu | Hệ thống tiếp nhận hồ sơ và hiển thị thông báo/trạng thái phù hợp | [Ảnh chọn CV](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372667229) và [Ảnh ứng tuyển thành công](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372675041) cùng tin Digital Marketing Specialist Senior - 087-3. | PASS* |
| UAT-C05 | Kiểm tra lịch sử/ danh sách hồ sơ đã nộp nếu giao diện hỗ trợ | Hồ sơ vừa nộp được ghi nhận, không tạo bản ghi trùng ngoài ý muốn | [Ảnh hồ sơ đã nộp](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372735053) hiển thị tin Digital Marketing Specialist Senior - 087-3, khớp C04. Ca nộp trùng có kết quả API riêng ở [#14](https://github.com/TanTai08/TTJobs/issues/14) trên SHA c1715ee. | PASS* |

## 5. Kịch bản UAT — vai trò Nhà tuyển dụng

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-R01 | Đăng nhập bằng tài khoản Nhà tuyển dụng | Đăng nhập thành công, vào đúng giao diện nhà tuyển dụng | [Ảnh #7](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372896781) cho thấy phiên Recruiter đã vào workspace. Chưa ghi lại thao tác đăng nhập. | MỘT PHẦN |
| UAT-R02 | Mở danh sách hồ sơ ứng tuyển của tin tuyển dụng đã dùng ở UAT-C04 | Thấy hồ sơ của ứng viên vừa nộp | [Ảnh Recruiter](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) và [Ảnh ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) cùng hiển thị tin Product Designer Lead - 069-2. C04 dùng tin Digital Marketing Specialist Senior - 087-3, nên chuỗi hiện có chưa đối chiếu được cùng hồ sơ C04. | MỘT PHẦN |
| UAT-R03 | Mở chi tiết hồ sơ ứng viên | Thông tin hồ sơ/CV hiển thị theo quyền được cấp | [Ảnh chi tiết hồ sơ](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372834556) và [Nhật ký mở CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372910548) cùng nhắc tin Product Designer Lead - 069-2. | PASS* |
| UAT-R04 | Cập nhật trạng thái hồ sơ sang trạng thái hợp lệ tiếp theo (ví dụ: Đang xem xét) | Hệ thống lưu trạng thái và hiển thị trạng thái mới | [Ảnh Recruiter đổi trạng thái](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) có thông báo cập nhật. [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) hiển thị tin tương ứng ở Đang xem. | PASS* |
| UAT-R05 | Tải lại trang hoặc mở lại hồ sơ | Trạng thái mới vẫn được lưu, không bị mất sau khi tải lại | [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) xác nhận thấy trạng thái Đang xem. Chưa có ảnh/log tải lại phía Recruiter. | CHỜ ĐỐI CHIẾU |

## 6. Kiểm tra phân quyền và tính nhất quán

| ID | Thao tác | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|
| UAT-A01 | Dùng tài khoản Ứng viên truy cập URL/chức năng dành riêng cho Nhà tuyển dụng | Bị chặn hoặc chuyển hướng phù hợp; không xem/sửa dữ liệu trái quyền | [Test tích hợp PR #21](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7255388571) bao phủ Candidate bị từ chối HTTP 403 ở API Recruiter. [#14](https://github.com/TanTai08/TTJobs/issues/14) ghi ca đổi trạng thái bị từ chối ở c1715ee. Chưa có kết quả UI/API của phiên 03/12 cho mã này. | THAM CHIẾU KỸ THUẬT |
| UAT-A02 | Dùng tài khoản Nhà tuyển dụng kiểm tra hồ sơ ngoài phạm vi công ty được phép | Không truy cập được dữ liệu ngoài quyền | [#14](https://github.com/TanTai08/TTJobs/issues/14) xác nhận Recruiter ngoài công ty đổi trạng thái bị từ chối HTTP 403 tại c1715ee. Chưa có kết quả truy cập hồ sơ ngoài công ty trong phiên 03/12. | THAM CHIẾU KỸ THUẬT |
| UAT-A03 | Đăng xuất vai trò thứ nhất rồi đăng nhập vai trò thứ hai trong session riêng | Không bị lẫn dữ liệu hoặc quyền giữa hai vai trò | Có ảnh của hai vai trò. Chưa có minh chứng chuỗi đăng xuất và đổi phiên tương ứng. | CHỜ ĐỐI CHIẾU |

## 7. Trình tự diễn tập demo đề xuất

1. PM giới thiệu mục tiêu, môi trường, phiên bản và phạm vi demo.
2. Người demo vai trò Ứng viên đăng nhập, tìm tin tuyển dụng, mở chi tiết và nộp CV mẫu.
3. Chuyển sang cửa sổ/profile Nhà tuyển dụng, đăng nhập và tìm hồ sơ vừa nộp.
4. Nhà tuyển dụng mở hồ sơ, cập nhật trạng thái và tải lại trang để xác nhận dữ liệu được lưu.
5. Thực hiện kiểm tra phân quyền ngắn nếu thời gian cho phép.
6. QA ghi kết quả PASS/FAIL/BLOCKED cho từng ca, đính kèm bằng chứng và tạo issue cho lỗi.
7. Stakeholder nêu ý kiến và xác nhận nghiệm thu hoặc ghi rõ các điều kiện còn tồn tại.

## 8. Biểu mẫu ghi nhận kết quả buổi UAT

Các ảnh hiện có đã được gắn vào đúng ca tương ứng. PASS* chỉ xác nhận thao tác thể hiện trong ảnh, không suy rộng sang các bước không được thể hiện.

| Trường | Giá trị cần ghi |
|---|---|
| Ngày/giờ UAT | Theo thời điểm của từng ảnh/comment; chưa có một biên bản xác nhận thời gian thống nhất |
| Người điều phối | Chờ PM xác nhận |
| Người thử vai trò Ứng viên | Chờ xác nhận |
| Người thử vai trò Nhà tuyển dụng | Chờ xác nhận |
| Stakeholder nghiệm thu | Chờ PM xác nhận |
| Môi trường | Chưa xác nhận HTTPS/local tại thời điểm chạy |
| URL thực tế | https://terrorism-psi-pics-queue.trycloudflare.com/ (Quick Tunnel do QA cung cấp; cần xác nhận còn hoạt động tại thời điểm chạy) |
| Git SHA thực tế | `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` (ghi tại [comment #7373452556](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373452556); cần đối chiếu với bản deploy) |
| Tổng số ca | 13 |
| PASS / FAIL / BLOCKED / NOT RUN | Cập nhật sau khi chạy |
| Lỗi còn mở | Ghi ID issue, mức độ, người phụ trách |
| Kết luận | Issue đã đóng. Chờ liên kết biên bản xác nhận vào hồ sơ. |

### Nhật ký từng ca

| Test ID | Người thử | Thời điểm | Kết quả thực tế / bằng chứng | Trạng thái | Issue lỗi |
|---|---|---|---|---|---|
| UAT-C01 | 03/12 · đối chiếu hồ sơ | Ảnh trang chủ sau khi gửi form và hộp lưu mật khẩu [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411). Ảnh trang lọc có Workspace ứng viên [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). Chưa ghi lại đầy đủ bước gửi form và xác nhận phiên. | MỘT PHẦN | — |
| UAT-C02 | 03/12 · đối chiếu hồ sơ | Ảnh bộ lọc từ khóa IT và danh sách kết quả [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). [#10, ảnh tìm việc](https://github.com/TanTai08/TTJobs/issues/10#issuecomment-7264627914) là phiên đối chiếu trước. Chưa xác nhận riêng bộ lọc địa điểm. | PASS* | — |
| UAT-C03 | 03/12 · đối chiếu hồ sơ | Ảnh chi tiết tin Property Consultant Senior - 043-2 [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). | PASS* | — |
| UAT-C04 | 03/12 · đối chiếu hồ sơ | [Ảnh chọn CV](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372667229) và [Ảnh ứng tuyển thành công](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372675041) cùng tin Digital Marketing Specialist Senior - 087-3. | PASS* | — |
| UAT-C05 | 03/12 · đối chiếu hồ sơ | [Ảnh hồ sơ đã nộp](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372735053) hiển thị tin Digital Marketing Specialist Senior - 087-3, khớp C04. Ca nộp trùng có kết quả API riêng ở [#14](https://github.com/TanTai08/TTJobs/issues/14) trên SHA c1715ee. | PASS* | — |
| UAT-R01 | 03/12 · đối chiếu hồ sơ | [Ảnh #7](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372896781) cho thấy phiên Recruiter đã vào workspace. Chưa ghi lại thao tác đăng nhập. | MỘT PHẦN | — |
| UAT-R02 | 03/12 · đối chiếu hồ sơ | [Ảnh Recruiter](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) và [Ảnh ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) cùng hiển thị tin Product Designer Lead - 069-2. C04 dùng tin Digital Marketing Specialist Senior - 087-3, nên chuỗi hiện có chưa đối chiếu được cùng hồ sơ C04. | MỘT PHẦN | — |
| UAT-R03 | 03/12 · đối chiếu hồ sơ | [Ảnh chi tiết hồ sơ](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372834556) và [Nhật ký mở CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372910548) cùng nhắc tin Product Designer Lead - 069-2. | PASS* | — |
| UAT-R04 | 03/12 · đối chiếu hồ sơ | [Ảnh Recruiter đổi trạng thái](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) có thông báo cập nhật. [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) hiển thị tin tương ứng ở Đang xem. | PASS* | — |
| UAT-R05 | 03/12 · đối chiếu hồ sơ | [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) xác nhận thấy trạng thái Đang xem. Chưa có ảnh/log tải lại phía Recruiter. | CHỜ ĐỐI CHIẾU | — |
| UAT-A01 | 03/12 · đối chiếu hồ sơ | [Test tích hợp PR #21](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7255388571) bao phủ Candidate bị từ chối HTTP 403 ở API Recruiter. [#14](https://github.com/TanTai08/TTJobs/issues/14) ghi ca đổi trạng thái bị từ chối ở c1715ee. Chưa có kết quả UI/API của phiên 03/12 cho mã này. | THAM CHIẾU KỸ THUẬT | — |
| UAT-A02 | 03/12 · đối chiếu hồ sơ | [#14](https://github.com/TanTai08/TTJobs/issues/14) xác nhận Recruiter ngoài công ty đổi trạng thái bị từ chối HTTP 403 tại c1715ee. Chưa có kết quả truy cập hồ sơ ngoài công ty trong phiên 03/12. | THAM CHIẾU KỸ THUẬT | — |
| UAT-A03 | 03/12 · đối chiếu hồ sơ | Có ảnh của hai vai trò. Chưa có minh chứng chuỗi đăng xuất và đổi phiên tương ứng. | CHỜ ĐỐI CHIẾU | — |

**Ghi chú:** `PASS*` = có ảnh chứng minh đúng thao tác được mô tả; cần đối chiếu môi trường/SHA trước khi chốt biên bản UAT chính thức.

## 9. Quy tắc phân loại kết quả

- **PASS:** thao tác đã thực hiện trên môi trường được ghi nhận, kết quả thực tế đúng mong đợi và có bằng chứng.
- **FAIL:** đã thực hiện nhưng kết quả khác mong đợi; cần ghi bước tái hiện, kết quả mong đợi/thực tế, ảnh hoặc log và tạo issue.
- **BLOCKED:** không thể thực hiện do môi trường, tài khoản, dữ liệu hoặc lỗi phụ thuộc.
- **NOT RUN:** chưa thực hiện.
- **CHỜ ĐỐI CHIẾU:** issue ghi đã thực hiện. Hồ sơ chưa có minh chứng đủ cho bước chính của mã ca.
- **MỘT PHẦN:** có ảnh của một phần thao tác hoặc phiên, còn thiếu bước trong tiêu chí.
- **THAM CHIẾU KỸ THUẬT:** có test hoặc kết quả API từ đợt/bản khác.
- Lỗi mức Blocker/Critical ở luồng đăng nhập, nộp hồ sơ, xem hồ sơ hoặc cập nhật trạng thái phải được xử lý hoặc có quyết định chấp nhận rủi ro rõ ràng trước khi nghiệm thu.

## 10. Tiêu chí hoàn tất Issue #16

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

**Kết luận đối chiếu:** #16 ghi nhận đã hoàn tất thực thi và xác nhận nghiệm thu. Các bảng ghi riêng phần nhìn thấy trong ảnh, ca có minh chứng kỹ thuật từ bản c1715ee và phần cần đối chiếu thêm. Biên bản xác nhận có tên/ngày và kết quả đầy đủ theo mã ca vẫn chờ liên kết.
