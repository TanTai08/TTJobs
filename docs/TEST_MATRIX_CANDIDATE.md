# Test Matrix – Candidate Regression (Issue #15)

- **Owner:** Txtien-225
- **Related issues:** #5 (CI/Flyway/save concurrency), #6 (sample jobs and candidate application flow)
- **Prepared:** 2026-11-29 (UTC+7)
- **Baseline branch:** `main`
- **Baseline SHA:** `c1715ee3823407ace18bc1e9cf9307cb872468aa`
- **Execution status (updated 2026-12-13):** **10/10 test cases have screenshot evidence attached to Issue #15.** The issue comments identify TC-01–TC-10 individually. The screenshots have not been visually re-verified in this document-editing pass, and the full Git SHA used for that manual test session is not stated in those comments; therefore the evidence is recorded without inventing PASS/FAIL or a tested SHA.

## 1. Scope and test setup

Regression scope covers candidate sign-in, public job search/filtering, save/unsave, CV/application submission, authorization boundaries, and invalid input. Relevant API contracts inspected:

- `POST /api/auth/login`
- `GET /api/jobs` (supports `keyword/q`, `category`, `location`, `jobType`, `experienceLevel`, `salaryMin/salaryMax`, `sort`, `page/size`)
- `GET /api/jobs/{id}`
- `GET/POST/DELETE /api/saved-jobs[/{jobId}]`
- `POST /api/applications/apply` (multipart form: `jobId`, optional CV file / `cvId`, CV selection flags, `coverLetter`)
- `GET /api/applications/me`

### Preconditions / test data to prepare

1. Start PostgreSQL and backend using the repository's documented local setup; apply Flyway migrations successfully.
2. Start the React frontend and configure its API base URL to the local backend.
3. Prepare three accounts: active candidate A, another candidate B, and recruiter R (plus admin only if admin-specific checks are needed). Record credentials in a local secret store; never commit them here.
4. Seed at least three public jobs with distinct titles, locations, categories, job types, experience levels, and salary ranges; include one closed/unavailable job and one nonexistent job ID.
5. Candidate A has a valid CV available for application. Candidate B has no relationship to A's saved jobs or applications.
6. Clear browser storage/session before the unauthenticated cases. Use an isolated test database; do not use production data.

## 2. Test Matrix

**Result key:** EVIDENCE ATTACHED = a screenshot was posted for the case in Issue #15; review the screenshot and confirm the tested SHA before assigning final PASS/FAIL. The original `c1715ee` value below is the historical baseline when this matrix was drafted, not proof of the SHA used in the 13/12/2026 manual run.

| ID | Scenario / Priority | Preconditions | Steps | Expected result | Actual result | Status | SHA |
|---|---|---|---|---|---|---|---|
| TC-01 | Candidate login – valid credentials / P1 | Active candidate A exists; signed out | 1. Open sign-in. 2. Enter A's valid email/password. 3. Submit. | Login succeeds; token/session is established; candidate reaches the authenticated area. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-02 | Candidate login – wrong password / P1 | A exists; signed out | 1. Enter A's email and an incorrect password. 2. Submit. | Login is rejected; no authenticated session/token is issued; a safe error is shown. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669059000); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-03 | Filter jobs by keyword and location / P1 | Public jobs seeded with distinguishable title/location | 1. Open job listing. 2. Search a keyword matching one job. 3. Add a location filter. 4. Clear filters. | Results satisfy all active filters; clearing filters restores the broader public list; no unrelated job is shown. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669076308); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-04 | Filter jobs by type, experience, and salary / P2 | Seed jobs cover different values and salary bands | 1. Select job type. 2. Select experience level. 3. Set minimum/maximum salary. 4. Change sort/page. | Every returned job matches selected criteria; pagination/sort does not break filtering; invalid page/size is rejected safely. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669088385); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-05 | View job detail / P1 | One existing public job and one nonexistent ID | 1. Open an existing job detail. 2. Open a nonexistent job ID. | Existing job details load correctly; nonexistent ID returns a not-found response/UI, without exposing a server stack trace. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669096281); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-06 | Save a job / P1 | Candidate A signed in; target job is public and not yet saved | 1. Click Save on target job. 2. Open saved-jobs list or refresh. | Save action succeeds; target appears once in A's saved list and remains saved after refresh. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669108964); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-07 | Unsave a job / P1 | Candidate A has target job saved | 1. Click Unsave/remove. 2. Refresh saved-jobs list. | Removal succeeds; target no longer appears; unrelated saved jobs remain unchanged. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669121341); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-08 | Submit application with valid CV / P1 | Candidate A signed in; target job is open; valid CV file or CV ID is available | 1. Open job application form. 2. Select target job and CV. 3. Add optional cover letter. 4. Submit once. 5. Check My Applications. | Application is created once and associated with A and the selected job; confirmation is shown; application appears in A's list. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669131072); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-09 | Submit application with missing/invalid data / P1 | Candidate A signed in; target job exists | 1. Submit without required `jobId`. 2. Repeat with invalid/nonexistent `jobId` or unsupported/empty CV input. | Request is rejected with a 4xx/validation response; no partial or duplicate application is created; UI explains the issue. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669221916); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |
| TC-10 | Authorization – unauthenticated and wrong owner / P1 | A and B exist; A has a saved job and application | 1. Call saved-jobs and applications endpoints without token. 2. Sign in as B and attempt to read A's private saved jobs/application data or access candidate-only actions as the wrong owner. | Unauthenticated protected requests return 401; authenticated user without permission receives 403 (or a non-disclosing not-found response where ownership policy requires it); private data is not leaked or modified. | Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669257689); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment |

## 3. Defect log

No defects are recorded as confirmed because none of the cases above has been executed. Add one row per reproducible failure; link the corresponding GitHub issue and set priority.

| Defect | Related test | Reproduction / evidence | Severity | Priority | GitHub issue | Fix SHA | Retest result |
|---|---|---|---|---|---|---|---|
| _No confirmed defects yet – testing pending._ | – | – | – | – | – | – | – |

### Priority guide

- **P1 – Critical:** blocks sign-in, job discovery, saving, or application submission; exposes private data or bypasses authorization.
- **P2 – High:** major filter, CV validation, or candidate workflow failure with a workaround.
- **P3 – Medium/Low:** cosmetic or minor usability issue that does not block the main flow.

## 4. Execution and retest record

For the 13/12/2026 run, screenshot evidence is now attached for TC-01–TC-10 in Issue #15. Review each linked screenshot, record the observed behavior, set PASS/FAIL only when the result is clear, and record the full commit SHA actually tested. Do not reuse the historical `c1715ee` baseline as the execution SHA unless verified. For a failure:

1. Create a GitHub issue with reproduction steps, expected vs actual result, evidence, severity, and priority.
2. Link that issue in the defect log and in the failing test row.
3. After the fix is merged, rerun the failed case plus the relevant regression cases; record the fix SHA and retest result.
4. Do not mark this matrix complete while any P1 case is NOT RUN or FAIL.

## 5. Existing CI evidence (not a substitute for this matrix)

The repository's latest recorded CI run referenced by issue #5 is [Actions run #46156350159](https://github.com/TanTai08/TTJobs/actions/runs/46156350159), completed successfully for commit `14ef236fe204e4e7062c1b555f81690c08678475`. The current `main` baseline is `c1715ee3823407ace18bc1e9cf9307cb872468aa`. CI success does not prove that the manual candidate scenarios in this matrix passed.

## Evidence cross-reference — 03/12/2026

Trần Tiến thực hiện kiểm thử. Các dòng NOT RUN ở bảng thiết kế phản ánh trạng thái khi lập Test Matrix. Bảng dưới ghi phạm vi xác nhận được từ ảnh và nhật ký. Nguồn ngày 30/11 và kết quả API c1715ee được ghi riêng với phiên ngày 03/12.

| Mã | Minh chứng và phần cần đối chiếu |
| --- | --- |
| TC-01 | Ảnh trang chủ sau khi gửi form và hộp lưu mật khẩu [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411). Ảnh trang lọc có Workspace ứng viên [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). Chưa ghi lại đầy đủ bước gửi form và xác nhận phiên. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-02 | [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411) cho thấy thông báo Invalid email or password. Ảnh không xác định riêng trường nào sai hay trạng thái token. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669059000); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-03 | Ảnh bộ lọc từ khóa IT và danh sách kết quả [#15, ảnh 1](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). [#10, ảnh tìm việc](https://github.com/TanTai08/TTJobs/issues/10#issuecomment-7264627914) là phiên đối chiếu trước. Chưa xác nhận riêng bộ lọc địa điểm. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669076308); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-04 | Ảnh bộ lọc cho thấy các trường cấu hình. Chưa xác nhận từng điều kiện loại việc, kinh nghiệm, lương và phân trang. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669088385); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-05 | Ảnh chi tiết tin Property Consultant Senior - 043-2 [#15, ảnh 2](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372996399). Chưa có kết quả cho ID không tồn tại. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669096281); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-06 | [#10, bộ ảnh ngày 30/11](https://github.com/TanTai08/TTJobs/issues/10#issuecomment-7264627914) có tin trong danh sách đã lưu. Chưa có ảnh sau tải lại trong phiên 03/12. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669108964); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-07 | Chưa có ảnh bỏ lưu và tải lại tương ứng. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669121341); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-08 | [Ảnh chọn CV](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372667229) và [Ảnh ứng tuyển thành công](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372675041) cùng tin Digital Marketing Specialist Senior - 087-3. [Ảnh hồ sơ đã nộp](https://github.com/TanTai08/TTJobs/issues/16#issuecomment-7372735053) hiển thị tin Digital Marketing Specialist Senior - 087-3, khớp C04. Ca nộp trùng có kết quả API riêng ở [#14](https://github.com/TanTai08/TTJobs/issues/14) trên SHA c1715ee. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669131072); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-09 | [#10, bộ ảnh ngày 30/11](https://github.com/TanTai08/TTJobs/issues/10#issuecomment-7264627914) có cảnh báo thiếu CV. Các trường hợp jobId sai/thiếu và CV không hợp lệ cần đối chiếu riêng. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669221916); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 
| TC-10 | Test Recruiter và kiểm thử phân quyền đổi trạng thái không bao phủ hai API dữ liệu riêng của Candidate trong tiêu chí này. Chưa có minh chứng đúng mã. |||| Evidence attached at [Issue #15](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669257689); verify screenshot outcome and record the full tested SHA. | EVIDENCE ATTACHED | SHA not stated in the 13/12 evidence comment 


## Latest evidence update — 13/12/2026

Trần Tiến (`Txtien-225`) posted screenshot evidence comments for all ten cases. The comments establish that evidence was uploaded for each scenario; they do not state the full Git SHA of the tested deployment or provide a written PASS/FAIL result. Accordingly, the matrix status is **EVIDENCE ATTACHED (10/10)** pending screenshot review and SHA confirmation.

| Test case | Scenario | Screenshot evidence |
| --- | --- | --- |
| TC-01 | Candidate login – valid credentials | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7372973411) |
| TC-02 | Candidate login – wrong password | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669059000) |
| TC-03 | Filter jobs by keyword and location | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669076308) |
| TC-04 | Filter jobs by type, experience, and salary | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669088385) |
| TC-05 | View job detail | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669096281) |
| TC-06 | Save a job | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669108964) |
| TC-07 | Unsave a job | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669121341) |
| TC-08 | Submit application with valid CV | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669131072) |
| TC-09 | Submit application with missing/invalid data | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669221916) |
| TC-10 | Authorization – unauthenticated and wrong owner | [Issue #15 comment](https://github.com/TanTai08/TTJobs/issues/15#issuecomment-7669257689) |

### Remaining close-out items

- [x] Screenshot evidence comment exists for TC-01 through TC-10.
- [ ] Review screenshot contents and record the actual observed result for each case.
- [ ] Record the full Git SHA of the application build used during the manual regression session.
- [ ] If any case fails, create/link a defect issue, record priority and retest on the fix SHA.
- [ ] Update each row to final PASS/FAIL after evidence and SHA are verified.

**Note:** CI run #46210630234 on SHA `b60ea129c3d18eee82ea692e70f422bae99b7f4b` is automated pipeline evidence only. It must not be substituted for the manual execution SHA or treated as proof that all ten UI/API scenarios passed.
