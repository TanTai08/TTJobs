import test from "node:test";
import assert from "node:assert/strict";
import {
  legacyToolSlugMap,
  toolGroups,
  toolsCatalog
} from "../src/tools/toolsCatalog.js";

test("toolsCatalog has unique ids, slugs, and routes starting with /tools/", () => {
  const ids = new Set();
  const slugs = new Set();
  const routes = new Set();

  for (const tool of toolsCatalog) {
    assert.ok(tool.id && typeof tool.id === "string");
    assert.ok(tool.slug && typeof tool.slug === "string");
    assert.ok(tool.title && typeof tool.title === "string");
    assert.ok(tool.to.startsWith("/tools/"), `Route should start with /tools/: ${tool.to}`);
    assert.equal(ids.has(tool.id), false, `Duplicate tool id: ${tool.id}`);
    assert.equal(slugs.has(tool.slug), false, `Duplicate tool slug: ${tool.slug}`);
    assert.equal(routes.has(tool.to), false, `Duplicate tool route: ${tool.to}`);

    ids.add(tool.id);
    slugs.add(tool.slug);
    routes.add(tool.to);
  }
});

test("every tool in toolsCatalog belongs to a defined toolGroup", () => {
  const groupIds = new Set(toolGroups.map((group) => group.id));
  assert.ok(groupIds.size >= 3);

  for (const tool of toolsCatalog) {
    assert.ok(groupIds.has(tool.group), `Unknown group "${tool.group}" on tool "${tool.id}"`);
  }
});

test("every legacyToolSlugMap target resolves to a valid slug in toolsCatalog", () => {
  const catalogSlugs = new Set(toolsCatalog.map((tool) => tool.slug));

  for (const [legacySlug, targetSlug] of Object.entries(legacyToolSlugMap)) {
    assert.ok(
      catalogSlugs.has(targetSlug),
      `Legacy slug "${legacySlug}" maps to missing slug "${targetSlug}"`
    );
  }
});
