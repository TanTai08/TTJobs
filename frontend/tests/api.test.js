import test from "node:test";
import assert from "node:assert/strict";
import { register } from "node:module";

register("./helpers/viteEnvLoader.mjs", import.meta.url);

globalThis.__VITE_ENV__ = { VITE_API_BASE_URL: "http://127.0.0.1:8080/" };

const {
  API_BASE_URL,
  apiRequest,
  downloadApiFile,
  extractFileName
} = await import("../src/lib/api.js");

function createStorage(initial = {}) {
  const store = new Map(Object.entries(initial));
  return {
    getItem(key) {
      return store.has(key) ? store.get(key) : null;
    },
    setItem(key, value) {
      store.set(key, String(value));
    },
    removeItem(key) {
      store.delete(key);
    },
    clear() {
      store.clear();
    }
  };
}

test("API_BASE_URL trims trailing slash from VITE_API_BASE_URL", () => {
  assert.equal(API_BASE_URL, "http://127.0.0.1:8080");
});

test("extractFileName parses plain, quoted, and UTF-8 Content-Disposition headers", () => {
  assert.equal(extractFileName(""), "");
  assert.equal(extractFileName(null), "");
  assert.equal(extractFileName('attachment; filename="resume.pdf"'), "resume.pdf");
  assert.equal(extractFileName("attachment; filename=report.docx"), "report.docx");
  assert.equal(
    extractFileName("attachment; filename=\"fallback.pdf\"; filename*=UTF-8''H%E1%BB%93%20s%C6%A1.pdf"),
    "Hồ sơ.pdf"
  );
});

test("apiRequest attaches Bearer token and JSON content type by default", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "jwt-123" });

  let capturedUrl = "";
  let capturedOptions = null;
  globalThis.fetch = async (url, options) => {
    capturedUrl = url;
    capturedOptions = options;
    return {
      ok: true,
      headers: new Headers({ "content-type": "application/json; charset=utf-8" }),
      json: async () => ({ status: "ok" }),
      text: async () => '{"status":"ok"}'
    };
  };

  const payload = await apiRequest("/api/jobs?size=1", { method: "GET" });
  assert.deepEqual(payload, { status: "ok" });
  assert.equal(capturedUrl, "http://127.0.0.1:8080/api/jobs?size=1");
  assert.equal(capturedOptions.headers.Authorization, "Bearer jwt-123");
  assert.equal(capturedOptions.headers["Content-Type"], "application/json");
});

test("apiRequest skips auth when skipAuth is true, preserves custom Content-Type, and omits it for FormData", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "secret-token" });

  const calls = [];
  globalThis.fetch = async (url, options) => {
    calls.push({ url, options });
    return {
      ok: true,
      headers: new Headers({ "content-type": "text/plain" }),
      text: async () => "accepted"
    };
  };

  const formData = new FormData();
  formData.append("file", new Blob(["hello"], { type: "text/plain" }), "cv.txt");

  const res1 = await apiRequest("/api/public/ping", {
    skipAuth: true,
    headers: { "Content-Type": "text/plain" }
  });
  assert.equal(res1, "accepted");
  assert.equal(calls[0].options.headers.Authorization, undefined);
  assert.equal(calls[0].options.headers["Content-Type"], "text/plain");

  const res2 = await apiRequest("/api/users/me/cv", { method: "POST", body: formData });
  assert.equal(res2, "accepted");
  assert.equal(calls[1].options.headers.Authorization, "Bearer secret-token");
  assert.equal(calls[1].options.headers["Content-Type"], undefined);
});

test("apiRequest surfaces server JSON error message or falls back to default message", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage();

  globalThis.fetch = async () => ({
    ok: false,
    headers: new Headers({ "content-type": "application/json" }),
    json: async () => ({ message: "Không có quyền truy cập" })
  });
  await assert.rejects(() => apiRequest("/api/admin"), { message: "Không có quyền truy cập" });

  globalThis.fetch = async () => ({
    ok: false,
    headers: new Headers({ "content-type": "text/plain" }),
    json: async () => {
      throw new SyntaxError("Unexpected token");
    }
  });
  await assert.rejects(() => apiRequest("/api/admin"), { message: "Request failed" });
});

test("downloadApiFile triggers anchor download and handles failure responses", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  const originalDocument = globalThis.document;
  const originalCreateObjectURL = URL.createObjectURL;
  const originalRevokeObjectURL = URL.revokeObjectURL;

  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
    globalThis.document = originalDocument;
    URL.createObjectURL = originalCreateObjectURL;
    URL.revokeObjectURL = originalRevokeObjectURL;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "dl-token" });

  let clicked = false;
  let removed = false;
  let revokedUrl = "";
  const createdLink = {
    href: "",
    download: "",
    click() {
      clicked = true;
    },
    remove() {
      removed = true;
    }
  };
  let appendedNode = null;
  globalThis.document = {
    createElement: () => createdLink,
    body: {
      appendChild(node) {
        appendedNode = node;
      }
    }
  };
  URL.createObjectURL = () => "blob:mock-download-url";
  URL.revokeObjectURL = (url) => {
    revokedUrl = url;
  };

  globalThis.fetch = async () => ({
    ok: true,
    headers: new Headers({ "content-disposition": 'attachment; filename="export.csv"' }),
    blob: async () => new Blob(["id,title"], { type: "text/csv" })
  });

  await downloadApiFile("/api/export", "fallback.csv");
  assert.equal(appendedNode, createdLink);
  assert.equal(createdLink.href, "blob:mock-download-url");
  assert.equal(createdLink.download, "export.csv");
  assert.equal(clicked, true);
  assert.equal(removed, true);
  assert.equal(revokedUrl, "blob:mock-download-url");

  globalThis.fetch = async () => ({
    ok: false,
    headers: new Headers({ "content-type": "application/json" }),
    json: async () => ({ message: "File not found" })
  });
  await assert.rejects(() => downloadApiFile("/api/export/missing"), { message: "File not found" });
});
