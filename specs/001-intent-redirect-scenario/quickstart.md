# Quickstart: Intent Redirect Scenario Pack

**Date**: 2026-07-27 | **Feature**: `specs/001-intent-redirect-scenario/spec.md`

## Prerequisites

1. Bootstrap M0 toolchain (JADX, Semgrep, AppShark, aapt2):
   ```bash
   ./scripts/bootstrap_static_m0.sh
   ```
2. Build intent-redirect fixtures (five APKs):
   ```bash
   cd prototype/intent-redirect && ./build.sh
   ```
   Verify SHA-256 hashes match the frozen values in
   `prototype/intent-redirect/apks/sha256.txt`.

## Validation Scenarios

### V1: Intent-Redirect Five-Fixture Acceptance

Run each fixture APK through the `static-m1` profile and verify the
expected verdict per SC-001..003:

```bash
# Vulnerable fixture → actionable_static, guard.status = not_seen
./ampkit scan prototype/intent-redirect/apks/vulnerable.apk \
  --profile static-m1 --output evidence/ir-vuln

# Safe fixture → suppressed, guard.status = proven
./ampkit scan prototype/intent-redirect/apks/safe.apk \
  --profile static-m1 --output evidence/ir-safe

# Guard-ignored → needs_review, guard.status = seen_not_proven
./ampkit scan prototype/intent-redirect/apks/guard-ignored.apk \
  --profile static-m1 --output evidence/ir-guard-ignored

# Attacker-controlled allowlist → needs_review
./ampkit scan prototype/intent-redirect/apks/attacker-allowlist.apk \
  --profile static-m1 --output evidence/ir-attacker-allowlist

# Wrong branch → needs_review
./ampkit scan prototype/intent-redirect/apks/wrong-branch.apk \
  --profile static-m1 --output evidence/ir-wrong-branch
```

Automated verification:
```bash
./scripts/verify_intent_redirect.sh
```

Expected outcomes:
| Fixture | verdict | guard.status |
|---------|---------|-------------|
| vulnerable | actionable_static | not_seen |
| safe | suppressed | proven |
| guard-ignored | needs_review | seen_not_proven |
| attacker-allowlist | needs_review | seen_not_proven |
| wrong-branch | needs_review | seen_not_proven |

### V2: Regression Preservation (SC-005)

Re-run deeplink-webview M0 fixtures with `static-m1` profile.
Compare finding_id and verdict against frozen M0 evidence:

```bash
./ampkit scan prototype/falsification-001/apks/vulnerable.apk \
  --profile static-m1 --output evidence/regression-vuln
./ampkit scan prototype/falsification-001/apks/safe.apk \
  --profile static-m1 --output evidence/regression-safe

./scripts/verify_regression.sh
```

Expected: all deeplink-webview finding_id and verdict values match
the frozen M0 evidence exactly. No verdict flip, no new suppressed
finding.

### V3: Multi-Scenario Single-Scan

Run one scan covering both scenarios on a fixture that has both
deeplink-webview and intent-redirect paths:

```bash
./ampkit scan <combined-apk> --profile static-m1 \
  --output evidence/multi-scenario
```

Expected: findings under both `android.deeplink-webview` and
`android.intent-redirect` scenario_ids, each independently judged.

### V4: Degradation → Inconclusive (SC-004)

Run with fault injection on intent-redirect stage:

```bash
./ampkit scan prototype/intent-redirect/apks/vulnerable.apk \
  --profile static-m1 --output evidence/ir-fault \
  --inject-fault appshark-timeout
```

Expected: intent-redirect finding verdict = `inconclusive` with
`coverage_gaps` listed. No "no finding = safe" conclusion.

### V5: Contract Validation

```bash
./scripts/verify_contracts.sh evidence/ir-vuln evidence/ir-safe
```

Expected: all JSON schema contracts pass for both scenarios.

### V6: Performance (SC-006)

```bash
./scripts/benchmark_static_m0.sh --profile static-m1 \
  --fixture FIX-STD-001 --cold-runs 5 --warm-runs 5
```

Expected: cold full P95 ≤ 300s. Document if not met.

## Reference

- Contracts: `specs/001-intent-redirect-scenario/contracts/`
- Data model: `specs/001-intent-redirect-scenario/data-model.md`
- Acceptance plan pattern: `04_acceptance_plan.md`
