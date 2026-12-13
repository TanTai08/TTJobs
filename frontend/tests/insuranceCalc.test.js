import test from "node:test";
import assert from "node:assert/strict";
import { REGION_MINIMUM_WAGE_2026 } from "../src/tools/calculators/salaryCalc.js";
import {
  calculateUnemploymentInsurance,
  calculateSocialInsuranceOnce
} from "../src/tools/calculators/insuranceCalc.js";

test("calculateUnemploymentInsurance returns 0 benefit months when paid < 12 months", () => {
  const result = calculateUnemploymentInsurance({
    salary: 15_000_000,
    region: 1,
    paidMonths: 11
  });

  assert.equal(result.benefitMonths, 0);
  assert.equal(result.totalBenefit, 0);
  assert.equal(result.monthlyBenefit, 9_000_000);
});

test("calculateUnemploymentInsurance calculates benefit duration for 12-36 and >36 months", () => {
  const base36 = calculateUnemploymentInsurance({
    salary: 10_000_000,
    region: 1,
    paidMonths: 36
  });
  assert.equal(base36.benefitMonths, 3);
  assert.equal(base36.monthlyBenefit, 6_000_000);
  assert.equal(base36.totalBenefit, 18_000_000);

  const sixtyMonths = calculateUnemploymentInsurance({
    salary: 10_000_000,
    region: 1,
    paidMonths: 60
  });
  assert.equal(sixtyMonths.benefitMonths, 5);
  assert.equal(sixtyMonths.totalBenefit, 30_000_000);
});

test("calculateUnemploymentInsurance caps benefit duration at 12 months and monthly benefit at 5x regional min", () => {
  const result = calculateUnemploymentInsurance({
    salary: 100_000_000,
    region: 2,
    paidMonths: 240
  });

  assert.equal(result.monthlyCap, REGION_MINIMUM_WAGE_2026[2] * 5);
  assert.equal(result.monthlyBenefit, result.monthlyCap);
  assert.equal(result.benefitMonths, 12);
  assert.equal(result.totalBenefit, result.monthlyCap * 12);
});

test("calculateSocialInsuranceOnce computes amounts before and from July 2025", () => {
  const result = calculateSocialInsuranceOnce({
    yearsBeforeJuly2025: 2,
    yearsFromJuly2025: 3,
    averageSalary: 10_000_000
  });

  // 2 * 1.5 * 10M = 30M; 3 * 2 * 10M = 60M
  assert.equal(result.beforeAmount, 30_000_000);
  assert.equal(result.afterAmount, 60_000_000);
  assert.equal(result.total, 90_000_000);
});

test("calculateSocialInsuranceOnce safely clamps invalid or negative inputs", () => {
  const result = calculateSocialInsuranceOnce({
    yearsBeforeJuly2025: -2,
    yearsFromJuly2025: "bad",
    averageSalary: -5_000_000
  });

  assert.equal(result.beforeAmount, 0);
  assert.equal(result.afterAmount, 0);
  assert.equal(result.total, 0);
});
