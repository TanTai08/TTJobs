import test from "node:test";
import assert from "node:assert/strict";
import {
  calculateCompoundInterest,
  calculateSavingPlan
} from "../src/tools/calculators/financeCalc.js";

test("calculateCompoundInterest handles zero annual rate without compounding", () => {
  const result = calculateCompoundInterest({
    principal: 10_000_000,
    monthlyContribution: 1_000_000,
    annualRate: 0,
    years: 2
  });

  assert.equal(result.initial, 10_000_000);
  assert.equal(result.totalAdded, 24_000_000);
  assert.equal(result.interest, 0);
  assert.equal(result.finalValue, 34_000_000);
  assert.equal(result.points.length, 2);
});

test("calculateCompoundInterest generates positive interest for positive rate", () => {
  const result = calculateCompoundInterest({
    principal: 100_000_000,
    monthlyContribution: 2_000_000,
    annualRate: 12,
    years: 3
  });

  assert.equal(result.totalAdded, 72_000_000);
  assert.ok(result.interest > 0);
  assert.equal(result.finalValue, result.initial + result.totalAdded + result.interest);
  assert.equal(result.points.length, 3);
  assert.equal(result.points[2].label, "Năm 3");
});

test("calculateCompoundInterest safely handles negative and invalid values", () => {
  const result = calculateCompoundInterest({
    principal: -5_000_000,
    monthlyContribution: "invalid",
    annualRate: -10,
    years: 0
  });

  assert.equal(result.initial, 0);
  assert.equal(result.totalAdded, 0);
  assert.equal(result.interest, 0);
  assert.equal(result.finalValue, 0);
  assert.deepEqual(result.points, []);
});

test("calculateSavingPlan returns zero monthly requirement when target <= principal", () => {
  const result = calculateSavingPlan({
    principal: 50_000_000,
    target: 40_000_000,
    annualRate: 8,
    years: 5
  });

  assert.equal(result.requiredMonthly, 0);
  assert.equal(result.finalValue, 50_000_000);
  assert.equal(result.points.length, 1);
});

test("calculateSavingPlan computes monthly savings needed to reach target", () => {
  const target = 120_000_000;
  const result = calculateSavingPlan({
    principal: 20_000_000,
    target,
    annualRate: 6,
    years: 5
  });

  assert.ok(result.requiredMonthly > 0);
  assert.ok(result.finalValue >= target);
  assert.equal(result.points.length, 5);
});
