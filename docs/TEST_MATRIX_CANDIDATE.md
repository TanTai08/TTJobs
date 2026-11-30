# Test Matrix – Candidate Regression (Issue #15)

- **Owner:** Txtien-225
- **Related issues:** #5 (CI/Flyway/save concurrency), #6 (sample jobs and candidate application flow)
- **Prepared:** 2026-11-29 (UTC+7)
- **Baseline branch:** `main`
- **Baseline SHA:** `c1715ee3823407ace18bc1e9cf9307cb872468aa`
- **Execution status:** **NOT RUN** – this document was prepared from repository source and API contracts. No application instance, test database, browser session, or test credentials were available in this GitHub-only session. Do not treat expected results as observed results.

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

**Result key:** NOT RUN = no execution evidence yet; PASS/FAIL must only be assigned after running the case. The SHA column identifies the code baseline to which the case applies, not proof that it passed.

| ID | Scenario / Priority | Preconditions | Steps | Expected result | Actual result | Status | SHA |
|---|---|---|---|---|---|---|---|
| TC-01 | Candidate login – valid credentials / P1 | Active candidate A exists; signed out | 1. Open sign-in. 2. Enter A's valid email/password. 3. Submit. | Login succeeds; token/session is established; candidate reaches the authenticated area. | Not run – awaiting test environment and account. | NOT RUN | `c1715ee` |
| TC-02 | Candidate login – wrong password / P1 | A exists; signed out | 1. Enter A's email and an incorrect password. 2. Submit. | Login is rejected; no authenticated session/token is issued; a safe error is shown. | Not run – awaiting test environment and account. | NOT RUN | `c1715ee` |
| TC-03 | Filter jobs by keyword and location / P1 | Public jobs seeded with distinguishable title/location | 1. Open job listing. 2. Search a keyword matching one job. 3. Add a location filter. 4. Clear filters. | Results satisfy all active filters; clearing filters restores the broader public list; no unrelated job is shown. | Not run – awaiting seeded jobs and running app. | NOT RUN | `c1715ee` |
| TC-04 | Filter jobs by type, experience, and salary / P2 | Seed jobs cover different values and salary bands | 1. Select job type. 2. Select experience level. 3. Set minimum/maximum salary. 4. Change sort/page. | Every returned job matches selected criteria; pagination/sort does not break filtering; invalid page/size is rejected safely. | Not run – awaiting seeded jobs and running app. | NOT RUN | `c1715ee` |
| TC-05 | View job detail / P1 | One existing public job and one nonexistent ID | 1. Open an existing job detail. 2. Open a nonexistent job ID. | Existing job details load correctly; nonexistent ID returns a not-found response/UI, without exposing a server stack trace. | Not run – awaiting running app and seeded jobs. | NOT RUN | `c1715ee` |
| TC-06 | Save a job / P1 | Candidate A signed in; target job is public and not yet saved | 1. Click Save on target job. 2. Open saved-jobs list or refresh. | Save action succeeds; target appears once in A's saved list and remains saved after refresh. | Not run – awaiting candidate account and running app. | NOT RUN | `c1715ee` |
| TC-07 | Unsave a job / P1 | Candidate A has target job saved | 1. Click Unsave/remove. 2. Refresh saved-jobs list. | Removal succeeds; target no longer appears; unrelated saved jobs remain unchanged. | Not run – awaiting candidate account and running app. | NOT RUN | `c1715ee` |
| TC-08 | Submit application with valid CV / P1 | Candidate A signed in; target job is open; valid CV file or CV ID is available | 1. Open job application form. 2. Select target job and CV. 3. Add optional cover letter. 4. Submit once. 5. Check My Applications. | Application is created once and associated with A and the selected job; confirmation is shown; application appears in A's list. | Not run – awaiting CV, account, storage integration, and running app. | NOT RUN | `c1715ee` |
| TC-09 | Submit application with missing/invalid data / P1 | Candidate A signed in; target job exists | 1. Submit without required `jobId`. 2. Repeat with invalid/nonexistent `jobId` or unsupported/empty CV input. | Request is rejected with a 4xx/validation response; no partial or duplicate application is created; UI explains the issue. | Not run – awaiting running app and test database. | NOT RUN | `c1715ee` |
| TC-10 | Authorization – unauthenticated and wrong owner / P1 | A and B exist; A has a saved job and application | 1. Call saved-jobs and applications endpoints without token. 2. Sign in as B and attempt to read A's private saved jobs/application data or access candidate-only actions as the wrong owner. | Unauthenticated protected requests return 401; authenticated user without permission receives 403 (or a non-disclosing not-found response where ownership policy requires it); private data is not leaked or modified. | Not run – requires two accounts and API execution. | NOT RUN | `c1715ee` |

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

For every run, replace the relevant “Not run” actual result with observed behavior, set PASS/FAIL, record the full commit SHA actually tested, and attach screenshots/API response or CI run where possible. For a failure:

1. Create a GitHub issue with reproduction steps, expected vs actual result, evidence, severity, and priority.
2. Link that issue in the defect log and in the failing test row.
3. After the fix is merged, rerun the failed case plus the relevant regression cases; record the fix SHA and retest result.
4. Do not mark this matrix complete while any P1 case is NOT RUN or FAIL.

## 5. Existing CI evidence (not a substitute for this matrix)

The repository's latest recorded CI run referenced by issue #5 is [Actions run #46156350159](https://github.com/TanTai08/TTJobs/actions/runs/46156350159), completed successfully for commit `14ef236fe204e4e7062c1b555f81690c08678475`. The current `main` baseline is `c1715ee3823407ace18bc1e9cf9307cb872468aa`. CI success does not prove that the manual candidate scenarios in this matrix passed.
