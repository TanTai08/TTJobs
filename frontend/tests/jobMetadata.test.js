import test from "node:test";
import assert from "node:assert/strict";
import { register } from "node:module";

register("./helpers/viteEnvLoader.mjs", import.meta.url);

const {
  fallbackJobMetadata,
  normalizeMetadata,
  loadJobMetadata,
  getOptionLabel,
  mergeCategoryStats,
  loadProvinceGroups
} = await import("../src/lib/jobMetadata.js");

function createStorage() {
  return {
    getItem: () => null,
    setItem: () => {},
    removeItem: () => {}
  };
}

test("normalizeMetadata fills missing or empty arrays from fallbackJobMetadata", () => {
  const fromEmpty = normalizeMetadata({});
  assert.deepEqual(fromEmpty.categories, fallbackJobMetadata.categories);
  assert.deepEqual(fromEmpty.jobTypes, fallbackJobMetadata.jobTypes);
  assert.deepEqual(fromEmpty.experienceLevels, fallbackJobMetadata.experienceLevels);
  assert.deepEqual(fromEmpty.locationsFallback, fallbackJobMetadata.locationsFallback);

  const customCategories = [{ value: "DATA", label: "Dữ liệu" }];
  const partial = normalizeMetadata({ categories: customCategories, jobTypes: [] });
  assert.deepEqual(partial.categories, customCategories);
  assert.deepEqual(partial.jobTypes, fallbackJobMetadata.jobTypes);
});

test("getOptionLabel resolves matching option label, raw value, or fallback", () => {
  const options = fallbackJobMetadata.jobTypes;
  assert.equal(getOptionLabel(options, "Full-time"), "Toàn thời gian");
  assert.equal(getOptionLabel(options, "UNKNOWN_TYPE"), "UNKNOWN_TYPE");
  assert.equal(getOptionLabel(options, "", "Không xác định"), "Không xác định");
  assert.equal(getOptionLabel(options, null), "");
});

test("mergeCategoryStats maps known counts and appends extra server categories", () => {
  const metadataCategories = [
    { value: "IT", label: "CNTT" },
    { value: "SALES", label: "Kinh doanh" }
  ];
  const stats = [
    { category: "IT", jobCount: "14" },
    { category: "LEGAL", label: "Pháp lý", jobCount: 3 }
  ];

  const merged = mergeCategoryStats(metadataCategories, stats);
  assert.deepEqual(merged, [
    { category: "IT", label: "CNTT", jobCount: 14 },
    { category: "SALES", label: "Kinh doanh", jobCount: 0 },
    { category: "LEGAL", label: "Pháp lý", jobCount: 3 }
  ]);
});

test("loadJobMetadata returns normalized API data and falls back on fetch failure", async (t) => {
  const originalFetch = globalThis.fetch;
  const originalStorage = globalThis.localStorage;
  t.after(() => {
    globalThis.fetch = originalFetch;
    globalThis.localStorage = originalStorage;
  });

  globalThis.localStorage = createStorage();

  globalThis.fetch = async () => ({
    ok: true,
    headers: new Headers({ "content-type": "application/json" }),
    json: async () => ({
      categories: [{ value: "AI", label: "Trí tuệ nhân tạo" }]
    })
  });
  const loaded = await loadJobMetadata();
  assert.deepEqual(loaded.categories, [{ value: "AI", label: "Trí tuệ nhân tạo" }]);
  assert.deepEqual(loaded.jobTypes, fallbackJobMetadata.jobTypes);

  globalThis.fetch = async () => {
    throw new Error("Network unavailable");
  };
  const fallback = await loadJobMetadata();
  assert.deepEqual(fallback, fallbackJobMetadata);
});

test("loadProvinceGroups maps valid provinces and falls back when API fails or returns empty", async (t) => {
  const originalFetch = globalThis.fetch;
  t.after(() => {
    globalThis.fetch = originalFetch;
  });

  globalThis.fetch = async () => ({
    ok: true,
    json: async () => [
      { code: 1, name: "Hà Nội", districts: [{ name: "Cầu Giấy" }, { name: "" }] },
      { code: 2, name: "", districts: [] }
    ]
  });

  const provinces = await loadProvinceGroups();
  assert.deepEqual(provinces, [
    { code: 1, province: "Hà Nội", districts: ["Cầu Giấy"] }
  ]);

  const customFallback = [{ code: "remote", province: "Remote", districts: ["Remote"] }];
  globalThis.fetch = async () => ({ ok: false, json: async () => [] });
  assert.deepEqual(await loadProvinceGroups(customFallback), customFallback);
});
