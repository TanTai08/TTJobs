import test from "node:test";
import assert from "node:assert/strict";
import { register } from "node:module";

register("./helpers/viteEnvLoader.mjs", import.meta.url);

const { cvService } = await import("../src/services/cvService.js");

function createStorage(initial = {}) {
  const store = new Map(Object.entries(initial));
  return {
    getItem: (key) => (store.has(key) ? store.get(key) : null)
  };
}

test("cvService invokes expected REST endpoints, HTTP methods, and payloads", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage({ ttjobs_token: "candidate-jwt" });

  const calls = [];
  globalThis.fetch = async (url, options) => {
    calls.push({ url, options });
    return {
      ok: true,
      headers: new Headers({ "content-type": "application/json" }),
      json: async () => ({ ok: true })
    };
  };

  await cvService.getMyCvProfile();
  assert.ok(calls[0].url.endsWith("/api/users/me"));
  assert.equal(calls[0].options.headers.Authorization, "Bearer candidate-jwt");

  const updatePayload = { name: "Nguyen Van A", cvRole: "Backend Developer" };
  await cvService.updateCvProfile(updatePayload);
  assert.ok(calls[1].url.endsWith("/api/users/me"));
  assert.equal(calls[1].options.method, "PUT");
  assert.equal(calls[1].options.body, JSON.stringify(updatePayload));

  const mockFile = new Blob(["%PDF-1.4"], { type: "application/pdf" });
  await cvService.uploadCvFile(mockFile);
  assert.ok(calls[2].url.endsWith("/api/users/me/cv"));
  assert.equal(calls[2].options.method, "POST");
  assert.ok(calls[2].options.body instanceof FormData);
  assert.equal(calls[2].options.headers["Content-Type"], undefined);

  await cvService.deleteCvFile();
  assert.ok(calls[3].url.endsWith("/api/users/me/cv"));
  assert.equal(calls[3].options.method, "DELETE");
});
