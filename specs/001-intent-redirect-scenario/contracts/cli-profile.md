# Contract: CLI Profile — ampkit scan

**Date**: 2026-07-27

## Interface

```bash
ampkit scan <apk> --profile <profile> --output <dir> [--no-cache] [--cache-dir <dir>]
```

## Profile Choices

| Profile | Scenario Pack | Scenarios Covered |
|---------|--------------|-------------------|
| `static-m0` | `static-m0@1.0.0` | `android.deeplink-webview` only |
| `static-m1` | `static-m0@1.1.0` | `android.deeplink-webview` + `android.intent-redirect` |

## Changes from M0

- `cli.py` `--profile` choices extended: `["static-m0", "static-m1"]`
- `static-m1` loads `scenario-pack.json` with pack_id `static-m0@1.1.0`
  (both scenarios included)
- `static-m0` remains unchanged for regression; no behavioral change

## Backward Compatibility

- `--profile static-m0` produces identical output to current M0
- `--profile static-m1` is the new multi-scenario profile
- Default profile remains `static-m0` until M1 acceptance passes
