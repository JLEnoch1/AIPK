"""apksigner surface — signature schemes V1/V2/V3 (3.7.6 Janus, CVE-2017-13156).

FACTS CONTRACT (design §3.3):
    verified: bool            apksigner 总体校验通过
    v1: bool | None           JAR signing
    v2: bool | None           APK Signature Scheme v2
    v3: bool | None           APK Signature Scheme v3
    cert_subjects: [str]      Signer #N certificate DN
    signer_count: int | None

Janus 判定规则（pack 3.7.6 detectors.vulnerability_rule）在 detectors 层：
minSdk ≤ 26 ∧ 仅 V1（V2=false ∧ V3=false）→ 风险。本面只产事实。

Tool missing / verify failure → `failed`（错误即数据；UT-03c：3.7.6 →
未检测，不输出「安全」）。exec/parse 分离，parse 纯函数可 golden 单测。
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import SurfaceResult
from ampkit_static.stages.infra import run_process

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "apksigner"

__all__ = ["scan_apksigner", "parse_apksigner_output", "SURFACE_ID"]

_SCHEME_RE = re.compile(
    r"Verified using v(?P<num>\d+) scheme[^:]*:\s*(?P<value>true|false)", re.I
)
_DN_RE = re.compile(r"Signer #(?P<n>\d+) certificate DN:\s*(?P<dn>.+)")
_SIGNER_COUNT_RE = re.compile(r"Number of signers:\s*(?P<count>\d+)")


def parse_apksigner_output(text: str) -> dict[str, Any]:
    """`apksigner verify -v --print-certs` stdout → facts（纯函数）。"""
    facts: dict[str, Any] = {
        "verified": False,
        "v1": None, "v2": None, "v3": None,
        "cert_subjects": [],
        "signer_count": None,
    }
    for match in _SCHEME_RE.finditer(text):
        num = int(match.group("num"))
        if num in (1, 2, 3):
            facts[f"v{num}"] = match.group("value").lower() == "true"
    for match in _DN_RE.finditer(text):
        facts["cert_subjects"].append(match.group("dn").strip())
    m = _SIGNER_COUNT_RE.search(text)
    if m:
        facts["signer_count"] = int(m.group("count"))
    facts["verified"] = bool(re.search(r"^Verifies$", text, re.M))
    return facts


def scan_apksigner(ctx: "SampleContext") -> SurfaceResult:
    apk = ctx.apk
    apksigner = ctx.tools.get("apksigner")
    if apksigner is None:
        return SurfaceResult.failed(
            SURFACE_ID, ctx.tools.missing_reason("apksigner") or "apksigner unavailable")
    if not apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {apk}")

    result = run_process(
        [str(apksigner), "verify", "-v", "--print-certs", str(apk)],
        timeout_seconds=120,
    )
    stdout = result.get("stdout") or ""
    stderr = (result.get("stderr") or "").strip()
    # apksigner 对校验失败的 APK 返回非零，但 stdout 仍含 scheme 信息；
    # 只有「无法解析出任何 scheme 行」才判面失败。
    facts = parse_apksigner_output(stdout)
    if facts["v1"] is None and facts["v2"] is None and facts["v3"] is None:
        return SurfaceResult.failed(
            SURFACE_ID,
            f"apksigner produced no scheme lines (rc={result.get('returncode')}): "
            f"{stderr[:300] or stdout[:300]}",
        )
    errors = [] if result.get("returncode") == 0 else [f"verify rc={result.get('returncode')}: {stderr[:200]}"]
    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts=facts,
        scope={
            "applicable": True,
            "command": "apksigner verify -v --print-certs",
            "schemes_examined": ["v1", "v2", "v3"],
        },
        errors=errors,
    )
