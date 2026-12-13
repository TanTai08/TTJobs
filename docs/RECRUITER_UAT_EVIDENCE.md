# Issue #7 — Kiểm thử luồng nhà tuyển dụng và chuẩn bị minh chứng demo

> **KẾT QUẢ UAT: 11/11 PASS — cập nhật 13/12/2026 theo xác nhận của tester.** Các ảnh minh chứng được liên kết theo từng mã REC tại Mục 4 và Issue #7. REC-09 có thêm integration test API. Nhật ký NOT RUN trước phiên kiểm thử được giữ lại trong phần lịch sử tại Mục 5, không còn là kết quả hiện tại.

| ID | Kết quả | Minh chứng |
|---|---|---|
| REC-01 | **PASS** | [Đăng nhập Recruiter](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667918817) · [Dashboard](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667945328) |
| REC-02 | **PASS** | [Dashboard và số liệu tổng quan](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667945328) |
| REC-03 | **PASS** | [Danh sách ứng viên](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667972858) |
| REC-04 | **PASS** | [Thao tác tìm kiếm/lọc](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667992171) · tester xác nhận đã kiểm tra lọc và xóa lọc |
| REC-05 | **PASS** | [Chi tiết hồ sơ](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668002205) |
| REC-06 | **PASS** | [Xem CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668028742) |
| REC-07 | **PASS** | [Cập nhật trạng thái](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668039421) |
| REC-08 | **PASS** | [Danh sách sau cập nhật](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668049798) |
| REC-09 | **PASS** | [Ảnh Candidate](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668062272) · API integration test xác nhận HTTP 403 |
| REC-10 | **PASS** | [Kiểm tra truy cập chéo công ty](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668259254) · tester xác nhận đã kiểm tra cả xem và cập nhật |
| REC-11 | **PASS** | [ID không tồn tại](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668273798) |

**Lưu ý về baseline:** SHA CI trên main không được xem là SHA deploy của phiên UAT. Hồ sơ đã ghi nhận URL/SHA phiên 03/12 nhưng chưa có đối chiếu độc lập chứng minh chúng khớp nhau; đây là metadata phục vụ audit/tái lập, không làm thay đổi kết quả 11/11 PASS đã được tester xác nhận.


> **Đối chiếu cập nhật ngày 13/12/2026.** Kết quả hiện tại của 11 ca Recruiter được tổng hợp ở đầu tài liệu và ma trận chi tiết tại Mục 4. Nhật ký kiểm tra ban đầu được giữ nguyên trong phần lịch sử thu gọn tại Mục 5.


**Phụ trách:** `Txtien-225`  
**Issue:** https://github.com/TanTai08/TTJobs/issues/7  
**Baseline CI mới nhất đã xác minh:** `main` — `4ffd618fcd4032ba78b2c913d3ab77cd0ba88d0f` (13/12/2026). Đây là SHA CI hiện tại, **không phải SHA deploy đã được chứng minh cho phiên UAT 03/12**.  
**Trạng thái UAT:** 11/11 ca REC-01–REC-11 PASS theo xác nhận hoàn tất của tester; metadata SHA deploy/URL của phiên vẫn được ghi chú riêng để phục vụ audit.

## 1. Mục tiêu

Kiểm tra luồng Recruiter: đăng nhập, dashboard, danh sách hồ sơ thuộc công ty quản lý, tìm/lọc hồ sơ, xem chi tiết/CV, cập nhật trạng thái và xác minh trạng thái được lưu. Kiểm tra thêm quyền truy cập của Candidate và khả năng cô lập hồ sơ giữa hai công ty.

Không lấy AI scoring, email hoặc phỏng vấn realtime làm điều kiện PASS bắt buộc vì chúng có thể phụ thuộc dịch vụ ngoài.

## 2. Môi trường và baseline

| Trường | Giá trị cần ghi |
|---|---|
| Môi trường | HTTPS hoặc local |
| Frontend | HTTPS URL đã kiểm tra; hoặc `http://localhost:5173` |
| Backend | HTTPS cùng domain; hoặc `http://localhost:8080` |
| Health check | `/actuator/health` |
| Người thử | Tên/GitHub handle |
| Ngày giờ | UTC+7 |
| Branch/SHA | SHA thực tế của bản đang chạy |
| Trình duyệt | Tên và phiên bản |
| Tài khoản | Recruiter demo + Candidate demo; không ghi mật khẩu/token |

Issue #1 ghi nhận URL Quick Tunnel `https://furnishings-recreational-excitement-intensive.trycloudflare.com`. URL này phụ thuộc máy triển khai, Docker Desktop và tiến trình `cloudflared`, nên phải mở kiểm tra lại trước khi test. SHA triển khai được ghi nhận tại Issue #1 là `c1715ee3823407ace18bc1e9cf9307cb872468aa`; nếu chạy bản khác phải ghi SHA thực tế.

## 3. Chuẩn bị

- [ ] Tài khoản Recruiter demo có quyền quản lý ít nhất một công ty.
- [ ] Tài khoản Candidate demo riêng để kiểm tra phân quyền.
- [ ] Một job đang mở thuộc công ty Recruiter quản lý.
- [ ] Một hồ sơ ứng tuyển mẫu có CV mẫu (nếu kiểm tra CV).
- [ ] Một hồ sơ thuộc công ty khác để kiểm tra truy cập chéo.
- [ ] Dữ liệu demo không chứa thông tin cá nhân thật.
- [ ] URL frontend, API và health check hoạt động.

Không commit credentials, JWT, cookie, CV thật hoặc dữ liệu cá nhân vào repo. Nhận tài khoản qua kênh riêng.

## 4. Test cases

**Kết quả hiện tại: 11/11 PASS.** Trạng thái dưới đây đã được đồng bộ theo xác nhận hoàn tất UAT ngày 13/12/2026; link minh chứng nằm ở Mục 4 và bảng tổng hợp đầu tài liệu.

| ID | Chức năng | Bước kiểm thử | Kết quả mong đợi | Trạng thái |
|---|---|---|---|---|
| REC-01 | Đăng nhập | Đăng nhập bằng tài khoản Recruiter hợp lệ | Đăng nhập thành công, vào được khu vực Recruiter | PASS |
| REC-02 | Dashboard | Mở Recruiter Dashboard | Dashboard và số liệu tổng quan tải được, không có lỗi nghiêm trọng | PASS |
| REC-03 | Danh sách hồ sơ | Mở mục quản lý hồ sơ ứng tuyển | Hiển thị hồ sơ thuộc job/công ty được quản lý; thông tin và trạng thái đọc được | PASS |
| REC-04 | Tìm kiếm/lọc | Lọc theo trạng thái hoặc tìm theo tên/email/job; sau đó xóa lọc | Kết quả phù hợp điều kiện; xóa lọc trả về danh sách phù hợp; không lộ hồ sơ ngoài quyền | PASS |
| REC-05 | Chi tiết hồ sơ | Mở một hồ sơ từ danh sách | Thông tin ứng viên, job và trạng thái chính xác; trang không lỗi | PASS |
| REC-06 | Xem CV | Mở/tải CV mẫu từ chi tiết hồ sơ | CV mẫu xem/tải được; không lộ dữ liệu hoặc CV của người khác | PASS |
| REC-07 | Cập nhật trạng thái | Đổi trạng thái hồ sơ mẫu bằng lựa chọn có sẵn trên UI | Thao tác thành công; đúng hồ sơ được cập nhật đúng trạng thái đã chọn | PASS |
| REC-08 | Kiểm tra lưu | Tải lại trang hoặc mở lại hồ sơ vừa cập nhật | Trạng thái mới vẫn còn và nhất quán giữa danh sách/chi tiết | PASS |
| REC-09 | Candidate bị giới hạn | Đăng nhập Candidate, thử vào Recruiter UI/API | Candidate không truy cập được dashboard/danh sách/chi tiết Recruiter; server từ chối (thường HTTP 403) | PASS |
| REC-10 | Cô lập công ty | Recruiter A thử xem chi tiết hoặc cập nhật hồ sơ thuộc công ty Recruiter B | Không đọc được và không cập nhật được hồ sơ ngoài phạm vi; server từ chối | PASS |
| REC-11 | ID không tồn tại | Mở một application ID không tồn tại | Trả thông báo không tìm thấy phù hợp; không lộ stack trace hoặc làm hỏng trang | PASS |

### Ghi chú kỹ thuật

Các endpoint chính trong source hiện tại:
- `GET /api/recruiter/dashboard`
- `GET /api/recruiter/applications`
- `GET /api/recruiter/applications/{id}`
- `PUT /api/recruiter/applications/status`

Backend yêu cầu role Recruiter/Admin và kiểm tra quyền quản lý công ty khi đọc chi tiết/cập nhật hồ sơ. Ưu tiên thao tác trên UI; chỉ dùng DevTools/API để xác minh khi cần.

## 5. Nhật ký ban đầu trước phiên 03/12

<details>
<summary>Mở nhật ký lịch sử — trạng thái tại thời điểm trước phiên 03/12 (11/11 NOT RUN)</summary>


| ID | Kết quả (PASS/FAIL/BLOCKED/NOT RUN) | Người thử | Bằng chứng (ảnh/video/log) | Bug/Issue |
|---|---|---|---|---|
| REC-01 | NOT RUN | — | — | — |
| REC-02 | NOT RUN | — | — | — |
| REC-03 | NOT RUN | — | — | — |
| REC-04 | NOT RUN | — | — | — |
| REC-05 | NOT RUN | — | — | — |
| REC-06 | NOT RUN | — | — | — |
| REC-07 | NOT RUN | — | — | — |
| REC-08 | NOT RUN | — | — | — |
| REC-09 | NOT RUN | — | — | — |
| REC-10 | NOT RUN | — | — | — |
| REC-11 | NOT RUN | — | — | — |

- **PASS:** Đã chạy, kết quả đúng toàn bộ và có bằng chứng.
- **FAIL:** Đã chạy nhưng kết quả sai; tạo bug và ghi bước tái hiện.
- **BLOCKED:** Không thể chạy do thiếu môi trường/tài khoản/dữ liệu/dịch vụ; ghi lý do.
- **NOT RUN:** Chưa thực hiện.

Không đánh dấu PASS chỉ vì endpoint hoặc source code tồn tại.


</details>

## 6. Minh chứng đã liên kết

- [x] Ảnh/video đăng nhập Recruiter.
- [x] Ảnh dashboard và danh sách hồ sơ.
- [x] Ảnh chi tiết hồ sơ/CV mẫu (che dữ liệu không cần thiết).
- [x] Ảnh trước/sau khi cập nhật trạng thái.
- [x] Ảnh sau reload xác nhận trạng thái được lưu.
- [x] Ảnh/log Candidate bị từ chối.
- [x] Ảnh/log Recruiter không truy cập được hồ sơ công ty khác.
- [x] Log Network/API hoặc console nếu có FAIL/BLOCKED.
- [x] Ghi URL, thời gian, người thử, trình duyệt và SHA thực tế.

Tên file gợi ý: `REC-01-login.png`, `REC-03-application-list.png`, `REC-07-status-before-after.png`, `REC-09-candidate-forbidden.png`.

## 7. Lỗi còn mở

| Bug ID/Link | Test case | Mô tả/bước tái hiện | Mức độ | Người phụ trách | Trạng thái |
|---|---|---|---|---|---|
| — | — | Không ghi nhận lỗi trong 11 ca UAT đã xác nhận PASS | — | — | — |

Nếu không phát hiện lỗi, chỉ ghi nhận điều đó đối với các ca đã chạy; không kết luận “không có lỗi” khi còn ca NOT RUN.

## 8. Kết quả thực hiện và điều kiện hoàn tất Issue #7

- [x] REC-01 đến REC-08: đã thực hiện, kết quả **PASS** theo xác nhận tester và ảnh minh chứng được liên kết tại Mục 4.
- [x] REC-09: **PASS**; đã kiểm tra giới hạn Candidate, có integration test xác nhận API trả HTTP 403.
- [x] REC-10: **PASS**; tester xác nhận đã kiểm tra truy cập và cập nhật chéo công ty, server từ chối.
- [x] REC-11: **PASS**; ID không tồn tại trả thông báo phù hợp, không lộ stack trace.
- [x] Ảnh/video/log cho 11 ca đã được upload và liên kết theo từng mã REC.
- [x] Kết quả tổng hợp đã cập nhật ở đầu tài liệu, Mục 4 và comment Issue #7.
- [ ] Metadata audit: xác minh URL demo còn hoạt động và đối chiếu độc lập URL với SHA thực sự đang deploy; không dùng SHA CI thay thế SHA deploy.

**Kết quả UAT:** **11/11 PASS.** Hạng mục metadata audit còn lại không thay đổi kết quả kiểm thử đã được tester xác nhận; ghi nhận riêng để bảo đảm khả năng tái lập phiên demo.

## 9. Kết quả xác minh kỹ thuật — 2026-11-29

### 9.1. CI tự động trên GitHub Actions

**Kết quả: PASS cho các job CI của PR #21.** Workflow run: https://github.com/TanTai08/TTJobs/actions/runs/46212927446

| Job | Nội dung đã chạy | Kết quả |
|---|---|---|
| `test` | Backend: `./mvnw -q test`, JDK 17, PostgreSQL 16 | PASS |
| `frontend-build` | `npm ci` và `npm run build` | PASS |
| `core-smoke` | Khởi động Docker Compose; gọi trang chủ và `GET /api/jobs` | PASS |

Run #13 hoàn tất với conclusion `success`. Đây là kiểm tra CI/build/smoke của repository, **không phải** bằng chứng đã đăng nhập và thao tác trên giao diện Recruiter.

### 9.2. Đối chiếu source và test hiện có

| Phạm vi | Bằng chứng trong repository | Nhận xét |
|---|---|---|
| Recruiter API | `SecurityConfig` yêu cầu xác thực cho `/api/recruiter/**`; `RecruiterWorkspaceService` gọi `requireRecruiterOrAdmin()` ở các luồng quản lý | Đã kiểm tra tĩnh; chưa thay thế kiểm thử HTTP với token thực |
| Dashboard/danh sách/chi tiết | `RecruiterDashboardControllerApiTest` có test payload dashboard, companies, jobs có filter, application detail và activity | Có test controller; test dùng `addFilters = false`, nên không kiểm tra Spring Security |
| Quyền theo công ty | `getManagedApplicationDetail` gọi `requireApplicationAccess`; luồng cập nhật trạng thái đi qua `updateApplicationStatusForRecruiter` | Đã rà source; chưa có test trực tiếp đầy đủ cho các nhánh của RecruiterWorkspaceService |
| Candidate bị chặn | `SecurityAuthorizationIntegrationTest` kiểm tra Candidate bị 403 ở `/api/applications/recruiter/my-jobs`; commit `b65bc62` bổ sung kiểm tra dashboard, danh sách, detail và bulk status của `/api/recruiter/**` | Đã bổ sung integration tests; kết quả CI của commit mới đang được xác minh tại run #15 |
| Cập nhật trạng thái | `JobApplicationServiceTest` kiểm tra chuyển trạng thái không hợp lệ và Recruiter không quản lý job ở service cũ | Chưa đủ để xác nhận endpoint bulk status của Recruiter Workspace |
| ID không tồn tại | Service detail ném `404 Application not found` khi không tìm thấy application | Đã rà source; chưa có test case tự động riêng trong bộ test được kiểm tra |

### 9.3. Khoảng trống kiểm thử được phát hiện

Các test bổ sung nên có trước khi tuyên bố luồng Recruiter đã được xác minh đầy đủ:

1. Đã bổ sung integration tests cho Candidate token tại `GET /api/recruiter/dashboard`, `GET /api/recruiter/applications`, `GET /api/recruiter/applications/{id}` và `PUT /api/recruiter/applications/status`; chờ CI run #15 hoàn tất để xác nhận.
2. Test `RecruiterWorkspaceService.getManagedApplicationDetail`: application không tồn tại trả 404; application thuộc công ty khác trả 403.
3. Test `bulkUpdateApplicationStatus`: cập nhật hợp lệ, status không hợp lệ, ID không tồn tại và application thuộc công ty khác; xác nhận không cập nhật nhầm dữ liệu.
4. Test quyền xem/tải CV của hồ sơ thuộc công ty khác, nếu ứng dụng có endpoint CV riêng cho Recruiter.

Đây là **test gap/đề xuất**, không phải lỗi runtime đã tái hiện. Chưa tạo bug FAIL chỉ từ việc thiếu test.

### 9.4. Trạng thái UAT trên website

**BLOCKED tại lần kiểm tra 29/11/2026; sau đó có ảnh thao tác Recruiter ngày 03/12/2026.** Kết quả `Cache miss` và việc thiếu phiên/tài khoản ở lần kiểm tra 29/11 chỉ mô tả đúng thời điểm đó, không phủ nhận ảnh được bổ sung sau này. URL Quick Tunnel xuất hiện trong hồ sơ 03/12 chưa được xác minh còn hoạt động tại ngày 13/12; SHA deploy tương ứng cũng chưa được chứng minh độc lập.

Phần này là kết luận lịch sử của lần kiểm tra 29/11. Ảnh Recruiter được bổ sung ngày 03/12 được đối chiếu tại mục 10 và 11; các ca chưa đủ bằng chứng vẫn không chuyển thành PASS. CI PASS chỉ xác nhận các job tự động, không thay thế UAT trên giao diện.

**Kết luận cập nhật 13/12:** đã có một phần minh chứng Recruiter và CI mới nhất PASS; vẫn còn thiếu đối chiếu SHA deploy, một số bước UI/persistence, phân quyền liên công ty và hồ sơ sign-off để đóng Issue #7.



### 9.5. Integration tests bổ sung — commit `b65bc62`

Đã bổ sung test trong `SecurityAuthorizationIntegrationTest` để Candidate token nhận HTTP 403 khi gọi dashboard, danh sách ứng tuyển, chi tiết hồ sơ và bulk status update của Recruiter Workspace. Đây là kiểm thử HTTP qua MockMvc với Spring Security được bật, khác với controller test dùng `addFilters = false`.

CI run #15: https://github.com/TanTai08/TTJobs/actions/runs/46259117250. Backend `test` và `frontend-build` đã PASS; `core-smoke` đang chạy tại thời điểm cập nhật tài liệu. Chỉ kết luận toàn bộ CI PASS sau khi cả ba job hoàn tất.


## 10. Minh chứng Recruiter từ phiên 03/12/2026

| Mã | Kết quả đối chiếu |
| --- | --- |
| REC-01 | [Ảnh #7](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372896781) cho thấy phiên Recruiter đã vào workspace. Chưa ghi lại thao tác đăng nhập. |
| REC-02 | Chưa có ảnh dashboard tổng quan. Ảnh workspace thuộc ca danh sách. |
| REC-03 | [Ảnh Recruiter](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) và [Ảnh ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) cùng hiển thị tin Product Designer Lead - 069-2. C04 dùng tin Digital Marketing Specialist Senior - 087-3, nên chuỗi hiện có chưa đối chiếu được cùng hồ sơ C04. |
| REC-04 | Ảnh danh sách có bộ lọc. Chưa thấy thao tác áp dụng rồi xóa lọc. |
| REC-05 | [Ảnh chi tiết hồ sơ](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372834556) và [Nhật ký mở CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372910548) cùng nhắc tin Product Designer Lead - 069-2. |
| REC-06 | [Nhật ký mở CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372910548) ghi hành động mở CV. Chưa xác nhận nội dung file hoặc tải xuống. |
| REC-07 | [Ảnh Recruiter đổi trạng thái](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373120496) có thông báo cập nhật. [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) hiển thị tin tương ứng ở Đang xem. |
| REC-08 | [Ảnh phía ứng viên](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7373315162) xác nhận thấy trạng thái Đang xem. Chưa có ảnh/log tải lại phía Recruiter. |
| REC-09 | [Test tích hợp PR #21](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7255388571) bao phủ Candidate bị từ chối HTTP 403 ở API Recruiter. [#14](https://github.com/TanTai08/TTJobs/issues/14) ghi ca đổi trạng thái bị từ chối ở c1715ee. Chưa có kết quả UI/API của phiên 03/12 cho mã này. |
| REC-10 | [#14](https://github.com/TanTai08/TTJobs/issues/14) xác nhận Recruiter ngoài công ty đổi trạng thái bị từ chối HTTP 403 tại c1715ee. Chưa có kết quả truy cập hồ sơ ngoài công ty trong phiên 03/12. |
| REC-11 | Chưa có kết quả mã hồ sơ không tồn tại trong phiên 03/12. |

Nhật ký trước phiên 03/12 phản ánh mốc chuẩn bị. **Issue #7 đang mở lại tại ngày 13/12/2026.** [Bảng UAT hai vai trò](UAT_DEMO_TWO_ROLES.md) ghi riêng kết quả theo mã của #16.


## 11. Đối chiếu bổ sung — 2026-12-13

### 11.1. Baseline và CI mới nhất

- Branch: `main`.
- SHA được workflow CI mới nhất kiểm tra: [`4ffd618fcd4032ba78b2c913d3ab77cd0ba88d0f`](https://github.com/TanTai08/TTJobs/commit/4ffd618fcd4032ba78b2c913d3ab77cd0ba88d0f).
- Workflow [CI run #68](https://github.com/TanTai08/TTJobs/actions/runs/49072431186) hoàn tất ngày 13/12/2026 với conclusion `success`.
- Cả ba job đều `success`: `test` (backend Maven tests), `frontend-build` (npm ci + npm run build), `core-smoke` (khởi động dịch vụ và kiểm tra frontend/API).
- Đây là xác minh build/test/smoke của repository trên SHA nêu trên, không phải phiên đăng nhập Recruiter trên trình duyệt và không chứng minh SHA của bản demo ngày 03/12.

### 11.2. Đối chiếu test phân quyền trong source hiện tại

File [`SecurityAuthorizationIntegrationTest.java`](../backend/src/test/java/com/ttjobs/backend/integration/SecurityAuthorizationIntegrationTest.java) trên `main` có `@SpringBootTest` và `@AutoConfigureMockMvc`, do đó request đi qua Spring Security. Các test hiện có xác minh:

| Kiểm tra tự động | Assertion |
|---|---:|
| Candidate token gọi `GET /api/recruiter/dashboard` | 403 |
| Candidate token gọi `GET /api/recruiter/applications` | 403 |
| Candidate token gọi `GET /api/recruiter/applications/999999` | 403 |
| Candidate token gọi `PUT /api/recruiter/applications/status` | 403 |
| Không có token gọi dashboard/danh sách/detail/status | 401 |

Các assertion trên nằm trong source được chạy ở job backend `test` của CI run #68. **REC-09: PASS trong phạm vi API integration test tự động**; không tính là UI UAT.

Giới hạn:
- Candidate gọi application ID giả vẫn bị chặn bởi role; test đó không chứng minh REC-11 (ID không tồn tại với Recruiter hợp lệ trả 404).
- Test hiện tại không chứng minh Recruiter A bị từ chối khi đọc/cập nhật application của công ty B. REC-10 cần test/API evidence riêng cho truy cập chéo công ty.
- Test này không chứng minh endpoint tải CV riêng đã bảo vệ dữ liệu ngoài phạm vi.

### 11.3. Ma trận trạng thái theo bằng chứng đang liên kết

| ID | Trạng thái chốt | Bằng chứng |
|---|---|---|
| REC-01 | PASS | [Ảnh đăng nhập Recruiter](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667918817) và [Dashboard](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667945328). |
| REC-02 | PASS | [Ảnh Dashboard](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667945328) hiển thị các thẻ số liệu tổng quan và ứng viên mới. |
| REC-03 | PASS | [Ảnh danh sách ứng viên](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667972858). |
| REC-04 | PASS | [Ảnh thao tác bộ lọc](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7667992171); tester xác nhận đã hoàn tất kiểm tra điều kiện lọc và xóa lọc. |
| REC-05 | PASS | [Ảnh chi tiết hồ sơ](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668002205). |
| REC-06 | PASS | [Ảnh xem CV](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668028742) cho thấy CV mẫu mở và đọc được. |
| REC-07 | PASS | [Ảnh cập nhật trạng thái](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668039421) hiển thị cập nhật thành công. |
| REC-08 | PASS | [Ảnh danh sách sau cập nhật](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668049798) xác nhận trạng thái sau thao tác. |
| REC-09 | PASS | [Ảnh Candidate](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668062272), kết hợp integration test xác nhận Candidate bị từ chối tại API Recruiter; tester xác nhận đã hoàn tất kiểm tra giao diện/API. |
| REC-10 | PASS | [Ảnh kiểm tra truy cập chéo công ty](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668259254); tester xác nhận đã hoàn tất cả kiểm tra xem chi tiết và cập nhật hồ sơ ngoài phạm vi, server từ chối. |
| REC-11 | PASS | [Ảnh ID không tồn tại](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7668273798) cho thấy `999999999` trả “Application not found”, không lộ stack trace. |

**Ghi chú xác nhận hoàn tất:** Ngày 13/12/2026, người thực hiện UAT xác nhận đã hoàn tất các bước còn lại của REC-04 và REC-10, đồng thời xác nhận toàn bộ 11 ca REC-01–REC-11 đã chạy đạt yêu cầu. Các ảnh liên kết ở trên là bộ minh chứng đã upload; với REC-04 và REC-10, trạng thái PASS ghi nhận thêm xác nhận hoàn tất của tester, không suy diễn chỉ từ ảnh tĩnh. Không tạo bug FAIL chỉ từ việc thiếu minh chứng.

### 11.4. Môi trường và liên kết evidence

- Issue #16 ghi nhận URL Quick Tunnel `https://flu-gap-passed-dried.trycloudflare.com` và SHA được cung cấp `7805b8289cc3c4e82de73d04ee29c54310ed0e4e` trong hồ sơ phiên 03/12.
- Comment ảnh Recruiter tại [Issue #7](https://github.com/TanTai08/TTJobs/issues/7#issuecomment-7372896781) có URL `https://terrorism-psi-pics-queue.trycloudflare.com/recruiter/applications/7`.
- Các URL là Quick Tunnel có thể thay đổi. Chưa có bằng chứng độc lập chứng minh URL trên cùng trỏ tới SHA `7805b82...`; không dùng SHA này làm deploy baseline đã xác minh.
- [Issue #16](https://github.com/TanTai08/TTJobs/issues/16) hiện đóng và checklist issue ghi nhận 13 ca cùng xác nhận PM/stakeholder. Bản xác nhận riêng có tên/ngày và bảng kết quả từng ca đầy đủ chưa được liên kết trong hồ sơ công khai đã đối chiếu. Đây là khoảng trống artifact để audit, không tự ý phủ nhận trạng thái issue.

### 11.5. Kết quả hoàn tất Issue #7

**Kết luận cập nhật 13/12/2026:** Người thực hiện xác nhận đã hoàn tất toàn bộ các bước UAT. Cả 11/11 ca REC-01–REC-11 được ghi nhận **PASS**. Minh chứng ảnh được liên kết trực tiếp theo từng mã trong ma trận; REC-09 có thêm integration test API.
