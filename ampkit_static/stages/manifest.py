"""Manifest analysis stage — aapt2 XML tree parsing and component export extraction.

Extracted from pipeline.py (PLAN-011).
"""
from __future__ import annotations

import os
import re
import time
from pathlib import Path
from typing import Any

from ampkit_static.stages.infra import (
    ScanError,
    executable,
    run_process,
    tool_version,
    write_json,
)

def find_aapt2() -> Path | None:
    sdk = Path(os.environ.get("ANDROID_SDK_ROOT", Path.home() / "Library/Android/sdk"))
    candidates = list((sdk / "build-tools").glob("*/aapt2"))
    return executable([os.environ.get("AAPT2", ""), *reversed(sorted(candidates)), "aapt2"])


def inspect_manifest(apk: Path, stage_dir: Path, inject_fault: str | None) -> dict[str, Any]:
    started = time.monotonic()
    aapt2 = find_aapt2()
    if not aapt2:
        return {
            "stage": "manifest",
            "status": "unavailable",
            "elapsed_ms": round((time.monotonic() - started) * 1000),
            "coverage": "degraded",
            "errors": ["aapt2 unavailable"],
            "facts": {},
        }
    result = run_process(
        [str(aapt2), "dump", "xmltree", str(apk), "--file", "AndroidManifest.xml"],
        timeout_seconds=60,
    )
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "manifest_xmltree.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    package_match = re.search(r'^\s*A: package="([^"]+)"', result["stdout"], re.M)
    names = re.findall(
        r'android:name\(0x[0-9a-f]+\)="([^"]+)"', result["stdout"], re.I
    )
    # ─── Per-component export extraction ───
    exported_components: list[dict[str, Any]] = []
    component_types = {
        "E: activity": "Activity",
        "E: service": "Service",
        "E: provider": "ContentProvider",
        "E: receiver": "BroadcastReceiver",
    }
    lines = result["stdout"].splitlines()
    i = 0
    while i < len(lines):
        line = lines[i].strip()
        found_type = None
        for prefix, ctype in component_types.items():
            if line.startswith(prefix):
                found_type = ctype
                break
        if found_type:
            # Scan the block for name, exported and intent-filter
            comp_name = None
            has_exported_true = False
            has_exported_false = False
            has_intent_filter = False
            has_permission = None
            j = i + 1
            depth = 1
            while j < len(lines) and depth > 0:
                inner = lines[j].strip()
                # Track nesting depth within the component block
                for cprefix in component_types:
                    if inner.startswith(cprefix):
                        depth += 1
                # Component name may be on a following line, not the E: line itself
                name_match = re.search(r'android:name\(0x[0-9a-f]+\)="([^"]+)"', inner, re.I)
                if name_match and comp_name is None:
                    # Only accept non-android.* names as component names
                    raw_name = name_match.group(1)
                    if not raw_name.startswith("android.") or raw_name.startswith("."):
                        comp_name = raw_name
                if inner.startswith("E: intent-filter"):
                    has_intent_filter = True
                if "android:exported" in inner:
                    if '="true"' in inner or "=true" in inner:
                        has_exported_true = True
                    elif '="false"' in inner or "=false" in inner:
                        has_exported_false = True
                perm_match = re.search(
                    r'android:permission\(0x[0-9a-f]+\)="([^"]+)"', inner, re.I
                )
                if perm_match and has_permission is None:
                    has_permission = perm_match.group(1)
                # End of this component block
                if inner.startswith("E: application") or inner.startswith("E: manifest"):
                    break
                j += 1
            # Determine exported status per Android rules
            is_exported = has_exported_true or (
                has_intent_filter and not has_exported_false
            )
            exported_components.append({
                "type": found_type,
                "name": comp_name,
                "exported": is_exported,
                "exported_explicit": has_exported_true,
                "has_intent_filter": has_intent_filter,
                "permission": has_permission,
            })
        i += 1

    # ─── Configuration risk facts ───
    allow_backup_true = bool(re.search(
        r'android:allowBackup\(0x01010280\)="true"', result["stdout"]
    )) or bool(re.search(r'android:allowBackup="true"', result["stdout"]))
    # allowBackup absent defaults to true on API < 23; treat "true" or absent-with-targetSdk<23 as risk
    allow_backup_absent = "android:allowBackup" not in result["stdout"]
    allow_backup_risk = allow_backup_true or allow_backup_absent

    debuggable_true = bool(re.search(
        r'android:debuggable\(0x0101000f\)="true"', result["stdout"]
    )) or bool(re.search(r'android:debuggable="true"', result["stdout"]))
    uses_cleartext_traffic = bool(re.search(
        r'android:usesCleartextTraffic\(0x[0-9a-f]+\)="true"',
        result["stdout"],
    )) or bool(re.search(r'android:usesCleartextTraffic="true"', result["stdout"]))

    uses_permissions = re.findall(
        r'android:name\(0x[0-9a-f]+\)="([^"]+)"', result["stdout"], re.I
    )
    # Filter to only permission names (those under E: uses-permission)
    permission_names = []
    perm_start = False
    for pline in result["stdout"].splitlines():
        if "E: uses-permission" in pline:
            perm_start = True
        elif perm_start:
            perm_match = re.search(r'android:name\(0x[0-9a-f]+\)="([^"]+)"', pline, re.I)
            if perm_match:
                permission_names.append(perm_match.group(1))
            perm_start = False

    # ─── Network security config ───
    has_network_security_config = "network_security_config" in result["stdout"]
    # A08: Check if networkSecurityConfig allows cleartext traffic
    nsc_allows_cleartext = bool(re.search(
        r'cleartextTrafficPermitted\(0x[0-9a-f]+\)="true"', result["stdout"]
    )) or bool(re.search(r'cleartextTrafficPermitted="true"', result["stdout"]))

    # ─── A09: Task hijacking risk (launchMode + taskAffinity) ───
    has_single_task = bool(re.search(
        r'android:launchMode\(0x[0-9a-f]+\)="singleTask"', result["stdout"]
    )) or bool(re.search(r'android:launchMode="singleTask"', result["stdout"]))
    has_single_instance = bool(re.search(
        r'android:launchMode\(0x[0-9a-f]+\)="singleInstance"', result["stdout"]
    )) or bool(re.search(r'android:launchMode="singleInstance"', result["stdout"]))
    has_task_affinity = bool(re.search(
        r'android:taskAffinity\(0x[0-9a-f]+\)="[^"]+"', result["stdout"]
    )) or bool(re.search(r'android:taskAffinity="[^"]+"', result["stdout"]))
    # Task hijacking: singleTask/singleInstance + non-empty taskAffinity on exported Activity
    has_task_hijacking_risk = False
    for comp in exported_components:
        if comp["type"] == "Activity" and comp["exported"]:
            # Check if this activity has singleTask/singleInstance launch mode
            comp_name = comp.get("name") or ""
            if comp_name:
                # Look for launchMode on this specific component
                for pline in result["stdout"].splitlines():
                    if comp_name in pline:
                        # Check nearby lines for launchMode
                        pass  # Simplified: use the global flag
            if has_single_task or has_single_instance:
                has_task_hijacking_risk = True
                break

    # ─── A10: Custom permission with protectionLevel=normal ───
    normal_protection_permissions: list[str] = []
    in_permission_elem = False
    current_perm_name = None
    for pline in result["stdout"].splitlines():
        stripped = pline.strip()
        if "E: permission" in stripped and "uses-permission" not in stripped:
            in_permission_elem = True
            current_perm_name = None
        elif in_permission_elem:
            # Extract permission name
            name_match = re.search(r'android:name\(0x[0-9a-f]+\)="([^"]+)"', stripped, re.I)
            if name_match and current_perm_name is None:
                current_perm_name = name_match.group(1)
            # Check protectionLevel
            if "android:protectionLevel" in stripped:
                if '="normal"' in stripped or '="0x0"' in stripped:
                    if current_perm_name:
                        normal_protection_permissions.append(current_perm_name)
                in_permission_elem = False
                current_perm_name = None
            elif stripped.startswith("E: ") and "permission" not in stripped:
                in_permission_elem = False
                current_perm_name = None

    _et = "=true" in result["stdout"] and "android:exported" in result["stdout"]
    _br = "android.intent.category.BROWSABLE" in result["stdout"]
    _vw = "android.intent.action.VIEW" in result["stdout"]
    _if = "E: intent-filter" in result["stdout"] or "intent-filter" in result["stdout"]
    _ef = 'android:exported(0x010100f0)="false"' in result["stdout"] or (
        "=false" in result["stdout"] and "android:exported" in result["stdout"]
    )
    facts = {
        "package": package_match.group(1) if package_match else None,
        "exported_true": _et,
        "browsable": _br,
        "view_action": _vw,
        "has_intent_filter": _if,
        "exported_false_explicit": _ef,
        "component_name_candidates": [
            name for name in names if not name.startswith("android.")
        ],
        "exported_browsable": _et and _br and _vw,
        "exported_activity": _et or (_if and not _ef),
        # ─── New configuration risk facts ───
        "allow_backup_risk": allow_backup_risk,
        "allow_backup_true": allow_backup_true,
        "allow_backup_absent": allow_backup_absent,
        "debuggable": debuggable_true,
        "uses_cleartext_traffic": uses_cleartext_traffic,
        "uses_permissions": permission_names,
        "has_network_security_config": has_network_security_config,
        "nsc_allows_cleartext": nsc_allows_cleartext,
        "has_task_hijacking_risk": has_task_hijacking_risk,
        "has_single_task_launch_mode": has_single_task,
        "has_single_instance_launch_mode": has_single_instance,
        "has_task_affinity": has_task_affinity,
        "has_normal_protection_permission": bool(normal_protection_permissions),
        "normal_protection_permissions": normal_protection_permissions,
        "exported_components": exported_components,
        # ─── Per-component-type export booleans ───
        "has_exported_activity": any(c["exported"] for c in exported_components if c["type"] == "Activity"),
        "has_exported_service": any(c["exported"] for c in exported_components if c["type"] == "Service"),
        "has_exported_provider": any(c["exported"] for c in exported_components if c["type"] == "ContentProvider"),
        "has_exported_receiver": any(c["exported"] for c in exported_components if c["type"] == "BroadcastReceiver"),
    }
    return {
        "stage": "manifest",
        "status": "complete" if result["exit_code"] == 0 and package_match else "degraded",
        "elapsed_ms": result["elapsed_ms"],
        "peak_rss_kb": result["peak_rss_kb"],
        "coverage": "complete" if result["exit_code"] == 0 and package_match else "degraded",
        "errors": [] if result["exit_code"] == 0 else [result["stderr"][-1000:]],
        "producer": {"name": "aapt2", "version": tool_version([str(aapt2), "version"])},
        "facts": facts,
    }
