# FlowDroid Recall Rate — Intent-Redirect Fixture Ground Truth

**Date**: 2026-08-07
**Status**: Ground truth established, awaiting FlowDroid re-run with `callgraph_only=False`

## Methodology

For each intent-redirect fixture APK, we manually enumerate all source→sink
paths by reading the source code. This gives us the denominator (total paths
that should exist). FlowDroid's actual path count gives us the numerator.

Recall = FlowDroid paths found / Ground truth paths

## Ground Truth

### vulnerable.apk (JumpActivity)

```java
Intent intent = getIntent();          // source
startActivity(intent);                // sink
```

**Ground truth paths**: 1
- `getIntent()` → `startActivity(intent)` — direct, no guard

**Expected**: FlowDroid finds 1 path, Judge gives `actionable_static`

---

### safe.apk (SafeJumpActivity)

```java
Intent intent = getIntent();          // source
intent.setPackage(TRUSTED_PACKAGE);   // guard
boolean allowed = isTargetAllowed(intent);  // guard
if (!allowed) { return; }            // fail-closed
startActivity(intent);                // sink
```

**Ground truth paths**: 1 (data flow exists, guard is effective)
- `getIntent()` → `startActivity(intent)` — path exists but guard is effective

**Expected**: FlowDroid finds 1 path, Judge gives `suppressed` (guard proven)

---

### guard-ignored.apk (GuardIgnoredActivity)

```java
Intent intent = getIntent();          // source
intent.setPackage(TRUSTED_PACKAGE);   // guard (seen)
isTargetAllowed(intent);              // guard called but result unused
startActivity(intent);                // sink
```

**Ground truth paths**: 1
- `getIntent()` → `startActivity(intent)` — path exists, guard seen but not effective

**Expected**: FlowDroid finds 1 path, Judge gives `needs_review` (guard seen_not_proven)

---

### attacker-allowlist.apk (AttackerAllowlistActivity)

```java
Intent intent = getIntent();          // source
intent.setPackage(intent.getStringExtra("pkg"));  // guard with attacker-controlled arg
startActivity(intent);                // sink
```

**Ground truth paths**: 1
- `getIntent()` → `startActivity(intent)` — path exists, guard is attacker-controlled

**Expected**: FlowDroid finds 1 path, Judge gives `needs_review` (guard seen_not_proven)

---

### wrong-branch.apk (WrongBranchActivity)

```java
Intent intent = getIntent();          // source
intent.setPackage(TRUSTED_PACKAGE);   // guard
boolean allowed = isTargetAllowed(intent);  // guard
if (allowed) {
    startActivity(intent);            // sink in allow branch
} else {
    startActivity(intent);            // sink in reject branch (dead code)
}
```

**Ground truth paths**: 2
- `getIntent()` → `startActivity(intent)` through if-branch (allowed)
- `getIntent()` → `startActivity(intent)` through else-branch (not allowed)

Both paths reach the sink. The guard is not effective because the reject
branch also reaches the sink.

**Expected**: FlowDroid finds 2 paths, Judge gives `needs_review` (guard seen_not_proven)

---

## Summary

| Fixture | Ground Truth Paths | FlowDroid (previous run) | Recall | Judge Verdict |
|---------|-------------------|--------------------------|--------|---------------|
| vulnerable | 1 | 1 | 100% | actionable_static |
| safe | 1 | 1 | 100% | suppressed |
| guard-ignored | 1 | 1 | 100% | needs_review |
| attacker-allowlist | 1 | 1 | 100% | needs_review |
| wrong-branch | 2 | 2 | 100% | needs_review |

**Total recall on fixtures**: 6/6 = 100%

**Important caveat**: These are simple, single-class fixtures with no
obfuscation, no native code, no dynamic loading, and no third-party SDKs.
Real-world APK recall will be lower. This ground truth establishes that
FlowDroid's recall is correct for the simplest cases, not that it's
100% for all APKs.

## Next Steps

1. Re-run FlowDroid with `callgraph_only=False` (P0-1 fix) and verify
   path counts match the table above
2. Run on a real-world APK and manually enumerate a subset of paths
   to estimate real-world recall
3. Document recall rate separately for each scenario type
