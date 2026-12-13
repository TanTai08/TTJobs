import test from "node:test";
import assert from "node:assert/strict";
import { register } from "node:module";

register("./helpers/viteEnvLoader.mjs", import.meta.url);

const {
  applicationStatuses,
  applicationStatusLabels,
  jobStatuses,
  nextApplicationStatuses,
  formatNumber,
  formatDate,
  formatSalary,
  openCvBlob
} = await import("../src/pages/recruiter/recruiterUtils.js");

function createStorage(initial = {}) {
  const store = new Map(Object.entries(initial));
  return {
    getItem: (key) => (store.has(key) ? store.get(key) : null)
  };
}

test("application status workflow maps every status to a label and valid transitions", () => {
  const statusSet = new Set(applicationStatuses);
  assert.ok(jobStatuses.includes("open") && jobStatuses.includes("closed"));

  for (const status of applicationStatuses) {
    assert.ok(
      typeof applicationStatusLabels[status] === "string" && applicationStatusLabels[status].length > 0,
      `Missing label for status ${status}`
    );
    const nextList = nextApplicationStatuses[status];
    assert.ok(Array.isArray(nextList), `Missing transitions for status ${status}`);
    for (const nextStatus of nextList) {
      assert.ok(statusSet.has(nextStatus), `Invalid transition ${status} -> ${nextStatus}`);
    }
  }

  assert.deepEqual(nextApplicationStatuses.hired, []);
  assert.deepEqual(nextApplicationStatuses.rejected, []);
  assert.deepEqual(nextApplicationStatuses.withdrawn, []);
});

test("formatNumber, formatDate, and formatSalary handle valid and invalid inputs", () => {
  assert.equal(formatNumber(0), "0");
  assert.equal(formatNumber(-10), "0");
  assert.equal(formatNumber("abc"), "0");
  assert.equal(formatNumber(12500), (12500).toLocaleString("vi-VN"));

  assert.equal(formatDate(""), "Chưa có hạn");
  assert.equal(formatDate(null), "Chưa có hạn");
  assert.equal(formatDate("not-a-date"), "Chưa có hạn");
  const sampleIso = "2026-12-25T00:00:00Z";
  assert.equal(formatDate(sampleIso), new Date(sampleIso).toLocaleDateString("vi-VN"));

  assert.equal(formatSalary({ salaryMin: 0, salaryMax: 10_000_000 }), "Thỏa thuận");
  assert.equal(formatSalary({}), "Thỏa thuận");
  assert.equal(
    formatSalary({ salaryMin: 15_000_000, salaryMax: 25_000_000 }),
    `${(15_000_000).toLocaleString("vi-VN")} - ${(25_000_000).toLocaleString("vi-VN")} VND`
  );
  assert.equal(
    formatSalary({ salaryMin: 1500, salaryMax: 2500, currency: "USD" }),
    `${(1500).toLocaleString("vi-VN")} - ${(2500).toLocaleString("vi-VN")} USD`
  );
});

test("openCvBlob opens PDF in new tab, downloads DOCX, and throws on error", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  const originalWindow = globalThis.window;
  const originalDocument = globalThis.document;
  const originalCreateObjectURL = URL.createObjectURL;
  const originalRevokeObjectURL = URL.revokeObjectURL;

  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
    globalThis.window = originalWindow;
    globalThis.document = originalDocument;
    URL.createObjectURL = originalCreateObjectURL;
    URL.revokeObjectURL = originalRevokeObjectURL;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "recruiter-jwt" });

  let openedArgs = null;
  let scheduledTimeout = null;
  let revokedUrl = "";
  globalThis.window = {
    open: (...args) => {
      openedArgs = args;
    },
    setTimeout: (fn, delay) => {
      scheduledTimeout = { fn, delay };
    }
  };
  URL.createObjectURL = () => "blob:cv-preview";
  URL.revokeObjectURL = (url) => {
    revokedUrl = url;
  };

  globalThis.fetch = async () => ({
    ok: true,
    headers: new Headers({ "content-type": "application/pdf" }),
    blob: async () => new Blob(["%PDF-1.4"], { type: "application/pdf" })
  });

  await openCvBlob(42);
  assert.deepEqual(openedArgs, ["blob:cv-preview", "_blank", "noopener,noreferrer"]);
  assert.equal(scheduledTimeout.delay, 60000);
  scheduledTimeout.fn();
  assert.equal(revokedUrl, "blob:cv-preview");

  let downloadedName = "";
  let clicked = false;
  const link = {
    href: "",
    set download(name) {
      downloadedName = name;
    },
    click() {
      clicked = true;
    },
    remove() {}
  };
  globalThis.document = {
    createElement: () => link,
    body: { appendChild() {} }
  };

  globalThis.fetch = async () => ({
    ok: true,
    headers: new Headers({
      "content-type": "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
    }),
    blob: async () => new Blob(["docx-bytes"])
  });

  await openCvBlob(43);
  assert.equal(downloadedName, "cv.docx");
  assert.equal(clicked, true);

  globalThis.fetch = async () => ({ ok: false });
  await assert.rejects(() => openCvBlob(44), { message: "Không thể mở CV" });
});
