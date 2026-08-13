# Contract: FindingEnvelope — extensions.intent_redirect

**Date**: 2026-07-27

## Base Contract (UNCHANGED — v1)

FindingEnvelope v1 core fields remain immutable. No field is removed,
renamed, or re-typed. See `data-model.md` for the complete v1 schema.

## Extension: extensions.intent_redirect

An optional dict appended to the FindingEnvelope. Present only when
`scenario_id = "android.intent-redirect"`. Missing for
deeplink-webview findings (backward compatible — no change to
existing findings).

### Fields

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `entry_component_exported` | boolean | yes | Whether the entry Activity is exported per Manifest facts |
| `target_intent_control` | string | yes | `tainted` | `constrained` | `unresolved` — whether the Intent target was modified before forwarding |
| `target_allowlist` | string | yes | Mirrors guard.status for Intent-target constraints: `not_proven` | `seen_not_proven` | `proven` |
| `signature_permission` | string | yes | `not_proven` | `seen` | `proven` — whether a signature-level permission protects the entry |

### Semantics

- `target_intent_control = "tainted"`: No setPackage/setComponent
  was called on the Intent before startActivity; the full external
  Intent object is forwarded unchanged.
- `target_intent_control = "constrained"`: setPackage or
  setComponent was called, but the constraint's effectiveness is
  still evaluated by the guard (may be proven or seen_not_proven).
- `target_intent_control = "unresolved"`: Normalizer could not
  determine whether the Intent was modified (e.g., complex
  inter-procedural flow).

- `target_allowlist = "not_proven"`: No setPackage/setComponent
  found on the taint path.
- `target_allowlist = "seen_not_proven"`: setPackage/setComponent
  found but not proven to constrain the target effectively.
- `target_allowlist = "proven"`: setPackage/setComponent proven
  fail-closed and dominating the sink.

- `signature_permission = "not_proven"`: No permission check found.
- `signature_permission = "seen"`: Permission check seen in Manifest
  or source but not proven to be signature-level.
- `signature_permission = "proven"`: Manifest facts prove the entry
  is protected by a signature-level permission.

### Backward Compatibility

- The `extensions` key is optional in v1; absent for
  deeplink-webview findings.
- Downstream consumers that don't know about
  `extensions.intent_redirect` ignore it (JSON schema allows
  unknown optional fields per existing contract testing).
- No v1 field is modified to accommodate the extension.
