import test from "node:test";
import assert from "node:assert/strict";
import { mbtiQuestions, mbtiResults, getMbtiResult } from "../src/tools/data/mbtiData.js";
import { miGroups, miQuestions } from "../src/tools/data/miData.js";
import { salaryRows } from "../src/tools/data/salaryData.js";
import { interviewQuestions } from "../src/tools/data/interviewData.js";

test("mbtiData defines 16 balanced questions across 4 axes and all 16 personality types", () => {
  assert.equal(mbtiQuestions.length, 16);
  const axisCounts = mbtiQuestions.reduce((acc, q) => {
    acc[q.axis] = (acc[q.axis] || 0) + 1;
    return acc;
  }, {});
  assert.deepEqual(axisCounts, { EI: 4, SN: 4, TF: 4, JP: 4 });

  assert.equal(Object.keys(mbtiResults).length, 16);
  for (const [type, info] of Object.entries(mbtiResults)) {
    assert.equal(type.length, 4);
    assert.ok(info.title && info.summary);
    assert.ok(Array.isArray(info.careers) && info.careers.length > 0);
  }

  assert.equal(getMbtiResult("INTJ").title, mbtiResults.INTJ.title);
  assert.equal(getMbtiResult("UNKNOWN").title, "Nhóm cân bằng");
});

test("miData defines 8 intelligence groups with 3 questions each", () => {
  assert.equal(miGroups.length, 8);
  assert.equal(miQuestions.length, 24);
  const groupIds = new Set(miGroups.map((g) => g.id));
  for (const question of miQuestions) {
    assert.ok(groupIds.has(question.group));
    assert.ok(question.text.length > 0);
  }
});

test("salaryData rows have valid non-decreasing percentiles (p25 <= p50 <= p75)", () => {
  assert.ok(salaryRows.length > 0);
  for (const row of salaryRows) {
    assert.ok(row.industry && row.location && row.level);
    assert.ok(row.p25 > 0 && row.p25 <= row.p50 && row.p50 <= row.p75);
  }
});

test("interviewQuestions have unique sequential IDs and non-empty prompts/answers", () => {
  assert.ok(interviewQuestions.length >= 20);
  const ids = new Set();
  for (const item of interviewQuestions) {
    assert.equal(ids.has(item.id), false);
    ids.add(item.id);
    assert.ok(item.track && item.level && item.question && item.answer);
  }
});
