import test from "node:test";
import assert from "node:assert/strict";
import {
  REGION_MINIMUM_WAGE_2026,
  PERSONAL_DEDUCTION,
  DEPENDENT_DEDUCTION,
  calculatePit,
  calculateGrossNet
} from "../src/tools/calculators/salaryCalc.js";

test("calculatePit returns zero tax for non-positive or invalid taxable income", () => {
  assert.equal(calculatePit(0).total, 0);
  assert.equal(calculatePit(-5_000_000).total, 0);
  assert.equal(calculatePit("not-a-number").total, 0);
});

test("calculatePit calculates progressive brackets accurately", () => {
  // 5,000,000 * 5% = 250,000
  const bracket1 = calculatePit(5_000_000);
  assert.equal(bracket1.total, 250_000);
  assert.equal(bracket1.rows.length, 1);

  // 5M * 5% (250k) + 5M * 10% (500k) + 2M * 15% (300k) = 1,050,000
  const bracket3 = calculatePit(12_000_000);
  assert.equal(bracket3.total, 1_050_000);
  assert.equal(bracket3.rows.length, 3);
});

test("calculateGrossNet computes standard salary, insurance, and PIT for Region 1", () => {
  const result = calculateGrossNet({
    grossSalary: 20_000_000,
    dependents: 0,
    region: 1,
    contractType: "standard"
  });

  assert.equal(result.gross, 20_000_000);
  assert.equal(result.regionMinimum, REGION_MINIMUM_WAGE_2026[1]);
  assert.equal(result.bhxh, 1_600_000);
  assert.equal(result.bhyt, 300_000);
  assert.equal(result.bhtn, 200_000);
  assert.equal(result.totalInsurance, 2_100_000);
  assert.equal(result.taxableIncome, 20_000_000 - 2_100_000 - PERSONAL_DEDUCTION);
  assert.equal(result.net, result.gross - result.totalInsurance - result.pit);
});

test("calculateGrossNet reduces taxable income with dependents", () => {
  const noDependents = calculateGrossNet({ grossSalary: 25_000_000, dependents: 0, region: 1 });
  const twoDependents = calculateGrossNet({ grossSalary: 25_000_000, dependents: 2, region: 1 });

  assert.equal(
    noDependents.taxableIncome - twoDependents.taxableIncome,
    2 * DEPENDENT_DEDUCTION
  );
  assert.ok(twoDependents.net > noDependents.net);
});

test("calculateGrossNet enforces 20x regional minimum wage insurance cap", () => {
  const capRegion4 = REGION_MINIMUM_WAGE_2026[4] * 20;
  const result = calculateGrossNet({
    grossSalary: 150_000_000,
    region: 4,
    contractType: "standard"
  });

  assert.equal(result.insuranceBase, capRegion4);
  assert.equal(result.bhxh, Math.round(capRegion4 * 0.08));
});

test("calculateGrossNet sets zero insurance for seasonal contracts", () => {
  const result = calculateGrossNet({
    grossSalary: 15_000_000,
    contractType: "seasonal"
  });

  assert.equal(result.insuranceBase, 0);
  assert.equal(result.totalInsurance, 0);
  assert.equal(result.taxableIncome, 15_000_000 - PERSONAL_DEDUCTION);
});

test("calculateGrossNet safely clamps negative and invalid inputs", () => {
  const result = calculateGrossNet({
    grossSalary: -10_000_000,
    dependents: -3,
    region: 99
  });

  assert.equal(result.gross, 0);
  assert.equal(result.net, 0);
  assert.equal(result.regionMinimum, REGION_MINIMUM_WAGE_2026[1]);
});
