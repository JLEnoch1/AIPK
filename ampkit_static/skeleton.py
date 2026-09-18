"""AMPKIT 核心骨架 —— 整条管线「最核心的 20%」。

这是 pipeline.py 的极简对照实现，只保留黄金路径：

    APK → preflight → manifest → jadx → semgrep → selector → appshark → judge → report

读这个文件就能看懂「系统本质上在做什么」，不需要读 1379 行的 pipeline.py。

砍掉的 80%（健壮性 / 运维边角，pipeline.py 里已实现）：
  - 缓存（cache_dir / use_cache / 缓存 key 计算）
  - 故障注入（inject_fault）
  - 双证据清单（evidence-index.json / manifest.json）
  - 峰值 RSS 监控、超时 SIGKILL 级联
  - 多场景循环（只跑 pack 里第一个场景）
  - tool_version 探测、多路径可执行解析、ZIP 炸弹 / unsafe path 校验

保留的依赖（这两个本身已是干净设计，骨架直接复用）：
  - scenario_pack.py  —— 场景配置（selector 门槛 / guard 策略 / verdict 映射）
  - guard_evaluators.py —— 场景 guard 证明义务评估

用法：
    python3 -m ampkit_static.skeleton scan app.apk --output /tmp/out
"""

from __future__ import annotations

import argparse
import hashlib
import json
import re
import shutil
import subprocess
import time
import zipfile
from collections import Counter
from datetime import datetime
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent

SCHEMA_VERSIONS = {
    "run": "run/v1",
    "fact": "fact/v1",
    "candidate": "candidate/v1",
    "finding": "finding/v1",
    "coverage": "coverage/v1",
}


class ScanError(RuntimeError):
    pass


# ────────────────────────────────────────────────────────────
# 工具（极简封装，无缓存 / 无监控）
# ────────────────────────────────────────────────────────────

def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def stable_hash(*parts: str, length: int = 20) -> str:
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


def run(cmd: list[str], timeout: int = 300) -> dict[str, Any]:
    """运行外部工具，返回 exit_code / stdout / stderr（骨架不监控峰值）。"""
    started = time.monotonic()
    try:
        proc = subprocess.run(cmd, capture_output=True, text=True, timeout=timeout)
    except subprocess.TimeoutExpired as exc:
        return {
            "exit_code": -1,
            "timed_out": True,
            "stdout": (exc.stdout or "").decode(errors="replace") if isinstance(exc.stdout, bytes) else "",
            "stderr": (exc.stderr or "").decode(errors="replace") if isinstance(exc.stderr, bytes) else "",
        }
    return {
        "exit_code": proc.returncode,
        "timed_out": False,
        "stdout": proc.stdout,
        "stderr": proc.stderr,
        "elapsed_ms": round((time.monotonic() - started) * 1000),
    }


def write_json(path: Path, value: Any) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(
        json.dumps(value, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )


def which(name: str) -> str | None:
    return shutil.which(name)


# ────────────────────────────────────────────────────────────
# Stage 1: preflight —— 校验输入 + 身份锚点（SHA-256）
# ────────────────────────────────────────────────────────────

def preflight(apk: Path) -> dict[str, Any]:
    if not apk.is_file():
        raise ScanError(f"APK not found: {apk}")
    if apk.suffix.lower() != ".apk":
        raise ScanError("input must use the .apk extension")
    size = apk.stat().st_size
    if size <= 0:
        raise ScanError(f"APK is empty: {size} bytes")
    try:
        with zipfile.ZipFile(apk) as archive:
            names = archive.namelist()
    except zipfile.BadZipFile as exc:
        raise ScanError(f"invalid APK ZIP: {exc}") from exc
    if "AndroidManifest.xml" not in names:
        raise ScanError("APK lacks AndroidManifest.xml")
    return {"sha256": sha256_file(apk), "bytes": size, "zip_entries": len(names)}


# ────────────────────────────────────────────────────────────
# Stage 2: manifest —— aapt2 → 可外部触发性（selector 的输入）
# ────────────────────────────────────────────────────────────

def manifest(apk: Path, stage_dir: Path) -> dict[str, Any]:
    aapt2 = which("aapt2")
    if not aapt2:
        return {
            "stage": "manifest", "status": "unavailable", "coverage": "degraded",
            "facts": {},
        }
    result = run([aapt2, "dump", "xmltree", str(apk), "--file", "AndroidManifest.xml"], timeout=60)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "manifest_xmltree.txt").write_text(result["stdout"], encoding="utf-8")
    package = re.search(r'^\s*A: package="([^"]+)"', result["stdout"], re.M)
    facts = {
        "package": package.group(1) if package else None,
        "exported_browsable": all(
            (
                "android:exported" in result["stdout"] and "=true" in result["stdout"],
                "android.intent.category.BROWSABLE" in result["stdout"],
                "android.intent.action.VIEW" in result["stdout"],
            )
        ),
    }
    ok = result["exit_code"] == 0 and package
    return {
        "stage": "manifest",
        "status": "complete" if ok else "degraded",
        "coverage": "complete" if ok else "degraded",
        "facts": facts,
    }


# ────────────────────────────────────────────────────────────
# Stage 3: jadx —— 反编译 → sources 目录（semgrep 的输入 + judge 定位源码）
# ────────────────────────────────────────────────────────────

def jadx(apk: Path, stage_dir: Path) -> tuple[dict[str, Any], Path | None]:
    jadx_bin = which("jadx") or "/opt/homebrew/bin/jadx"
    target = stage_dir / "jadx-sources"
    result = run(
        [jadx_bin, "--no-res", "--show-bad-code", "--output-dir", str(target), str(apk)],
        timeout=180,
    )
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    sources = target / "sources"
    count = len(list(sources.rglob("*.java"))) if sources.is_dir() else 0
    ok = result["exit_code"] == 0 and count > 0
    return (
        {
            "stage": "jadx",
            "status": "complete" if ok else "degraded",
            "coverage": "complete" if ok else "degraded",
            "source_files": count,
        },
        sources if ok else None,
    )


# ────────────────────────────────────────────────────────────
# Stage 4: semgrep —— source/sink/guard 规则 → facts（不判漏洞）
# ────────────────────────────────────────────────────────────

def semgrep(sources: Path | None, artifact_sha: str, stage_dir: Path) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    semgrep_bin = which("semgrep") or str(ROOT / ".tools/semgrep-venv/bin/semgrep")
    rule = ROOT / "rules/semgrep/static-m0.yml"
    if not sources:
        return {"stage": "semgrep", "status": "unavailable", "coverage": "degraded"}, []
    result = run(
        [semgrep_bin, "scan", "--metrics=off", "--json", "--config", str(rule), str(sources)],
        timeout=120,
    )
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    try:
        raw = json.loads(result["stdout"])
    except json.JSONDecodeError:
        raw = {"results": [], "errors": [{"message": "invalid JSON"}]}
    write_json(stage_dir / "results.json", raw)
    facts = _normalize_semgrep(raw, artifact_sha)
    return (
        {
            "stage": "semgrep",
            "status": "complete" if result["exit_code"] == 0 and not raw.get("errors") else "degraded",
            "coverage": "complete" if result["exit_code"] == 0 and not raw.get("errors") else "degraded",
            "fact_count": len(facts),
        },
        facts,
    )


def _normalize_semgrep(raw: dict[str, Any], artifact_sha: str) -> list[dict[str, Any]]:
    facts = []
    for item in raw.get("results", []):
        check_id = str(item.get("check_id", ""))
        kind = "other"
        if check_id.endswith(".source"):
            kind = "source"
        elif check_id.endswith(".sink"):
            kind = "sink"
        elif ".guard-" in check_id:
            kind = "guard"
        path = item.get("path")
        if path and "/sources/" in str(path):
            path = str(path).split("/sources/", 1)[1]
        start = item.get("start") or {}
        facts.append({
            "schema_version": SCHEMA_VERSIONS["fact"],
            "fact_id": "fact_" + stable_hash(artifact_sha, check_id, str(path), str(start.get("line"))),
            "kind": kind,
            "rule_id": check_id,
            "anchor": {"engine": "semgrep", "rule_id": check_id, "path": path,
                       "line": start.get("line"), "column": start.get("col")},
        })
    return facts


# ────────────────────────────────────────────────────────────
# Stage 5: selector —— 快扫门控：可外部触发 + source/sink 命中 → 是否深扫
# ────────────────────────────────────────────────────────────

def selector(manifest_info: dict[str, Any], facts: list[dict[str, Any]], scenario) -> dict[str, Any]:
    kinds = Counter(f["kind"] for f in facts)
    exported = all(manifest_info.get("facts", {}).get(req, False)
                   for req in scenario.selector_manifest_required)
    semgrep_matched = all(kinds[k] > 0 for k in scenario.selector_semgrep_required_kinds)
    selected = exported and semgrep_matched
    return {
        "stage": "selector", "selected": selected,
        "reason": "fast_gate_match" if selected else "no_candidate",
        "rule_ids": [scenario.appshark_rule_name] if selected else [],
        "fact_counts": dict(kinds),
    }


# ────────────────────────────────────────────────────────────
# Stage 6: appshark —— 深扫 → taint paths
# ────────────────────────────────────────────────────────────

def appshark(apk: Path, package: str | None, stage_dir: Path, selected: bool, scenario) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    if not selected:
        return {"stage": "appshark", "status": "skipped", "coverage": "not_applicable"}, []
    home = Path(__import__("os").environ.get("APPSHARK_HOME", ROOT / ".tools/appshark")).expanduser()
    if not home.is_dir():
        return {"stage": "appshark", "status": "unavailable", "coverage": "incomplete"}, []
    jars = sorted((home / "build/libs").glob("AppShark-*-all.jar"))
    if not jars:
        return {"stage": "appshark", "status": "unavailable", "coverage": "incomplete"}, []
    jar = jars[-1].resolve()
    java = which("java")
    out = stage_dir / "out"
    config = {
        "apkPath": str(apk.resolve()),
        "out": str(out),
        "rules": scenario.appshark_rule_name + ".json",
        "rulePath": str((ROOT / scenario.appshark_rule_file).parent.resolve()),
        "maxPointerAnalyzeTime": 60,
        "maxThread": 1,
        "maxPathLength": 8,
        "wholeProcessMode": False,
        "javaSource": False,
        "logLevel": 1,
        "sdkPath": str((home / "config/tools/platforms").resolve()),
        "toolsPath": str((home / "config/tools").resolve()),
    }
    config_path = stage_dir / "config.json"
    write_json(config_path, config)
    result = run([java, "-Xmx4g", "-jar", str(jar), str(config_path)], timeout=240)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    raw: dict[str, Any] = {}
    raw_path = out / "results.json"
    if raw_path.is_file():
        try:
            raw = json.loads(raw_path.read_text(encoding="utf-8"))
        except json.JSONDecodeError:
            raw = {}
    write_json(stage_dir / "results.json", raw)
    paths = _appshark_paths(raw, scenario) if raw else []
    return (
        {
            "stage": "appshark",
            "status": "complete" if raw else "inconclusive",
            "coverage": "complete" if raw else "incomplete",
            "path_count": len(paths),
        },
        paths,
    )


def _appshark_paths(raw: dict[str, Any], scenario) -> list[dict[str, Any]]:
    rule = raw.get("SecurityInfo", {}).get(scenario.appshark_category, {}).get(scenario.appshark_rule_name, {})
    paths = []
    for vuln in rule.get("vulners", []) or []:
        details = vuln.get("details") or {}
        paths.append({
            "rule_id": scenario.appshark_rule_name,
            "position": details.get("position"),
            "entry_method": details.get("entryMethod"),
            "source": details.get("Source"),
            "sink": details.get("Sink"),
            "target": details.get("target") or [],
        })
    return paths


# ────────────────────────────────────────────────────────────
# Stage 7: judge —— guard 评估 → verdict（复用 guard_evaluators）
# ────────────────────────────────────────────────────────────

def judge(artifact_sha: str, package: str | None, manifest_info: dict[str, Any],
          facts: list[dict[str, Any]], paths: list[dict[str, Any]],
          sources: Path | None, scenario) -> list[dict[str, Any]]:
    from ampkit_static.guard_evaluators import GuardEvaluator

    evaluator = GuardEvaluator.for_scenario(scenario.scenario_id)
    source_fact = next((f for f in facts if f["kind"] == "source"), None)
    sink_fact = next((f for f in facts if f["kind"] == "sink"), None)
    findings = []
    for path in paths:
        source_file = _locate_source(sources, path)
        guard = evaluator.evaluate(source_file)
        verdict = scenario.verdict_for_guard(guard["status"])
        position = str(path.get("position") or path.get("entry_method") or "")
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": "fnd_" + stable_hash(artifact_sha, scenario.scenario_id, position),
            "scenario_id": scenario.scenario_id,
            "verdict": verdict,
            "evidence_level": "static_taint_path",
            "artifact_sha256": artifact_sha,
            "entry": {"package": package,
                      "exported_browsable": manifest_info.get("facts", {}).get("exported_browsable")},
            "source": {"engine_anchor": path.get("source"),
                       "display": source_fact["anchor"] if source_fact else None},
            "sink": {"method_signature": scenario.sink_method_signature,
                     "engine_anchor": path.get("sink"),
                     "display": sink_fact["anchor"] if sink_fact else None},
            "taint_path": path.get("target"),
            "guard": {"status": guard["status"], "policy": guard["policy"]},
            "title": scenario.title_for_guard(guard["status"]),
            "remediation": scenario.remediation,
        })
    return findings


def _locate_source(sources: Path | None, path: dict[str, Any]) -> Path | None:
    if not sources:
        return None
    signature = str(path.get("position") or path.get("entry_method") or "")
    match = re.match(r"<([^:]+):", signature)
    if match:
        candidate = sources / (match.group(1).replace(".", "/") + ".java")
        if candidate.is_file():
            return candidate
    return None


# ────────────────────────────────────────────────────────────
# Stage 8: report —— markdown 报告
# ────────────────────────────────────────────────────────────

def report(scan_id: str, state: str, artifact: dict[str, Any],
           findings: list[dict[str, Any]], scenario) -> str:
    counts = Counter(f["verdict"] for f in findings)
    lines = [
        "# AMPKIT 静态扫描报告（骨架）",
        "",
        f"- Scan ID：`{scan_id}`",
        f"- 状态：`{state}`",
        f"- APK SHA-256：`{artifact['sha256']}`",
        f"- 场景：`{scenario.scenario_id}`",
        f"- 结论：actionable_static={counts['actionable_static']}，"
        f"needs_review={counts['needs_review']}，suppressed={counts['suppressed']}",
        "",
    ]
    for f in findings:
        sink_display = (f.get("sink") or {}).get("display") or {}
        lines += [
            f"### {f['finding_id']} · {f['verdict']}",
            "",
            f["title"],
            "",
            f"- 位置：`{sink_display.get('path', 'unavailable')}:{sink_display.get('line', '-')}`",
            f"- Guard：`{f['guard']['status']}`",
            f"- 修复：{f['remediation']}",
            "",
        ]
    if not findings:
        lines += ["本场景未产生候选或路径。请结合 coverage 判断；这不是全量安全结论。", ""]
    return "\n".join(lines)


# ────────────────────────────────────────────────────────────
# 编排：黄金路径（只跑 pack 里第一个场景）
# ────────────────────────────────────────────────────────────

def scan(apk: Path, output: Path) -> dict[str, Any]:
    from ampkit_static.scenario_pack import ScenarioPack

    pack = ScenarioPack.load()
    scenario = pack.first_scenario()

    if output.exists() and any(output.iterdir()):
        raise ScanError(f"output directory must be absent or empty: {output}")
    output.mkdir(parents=True, exist_ok=True)
    apk = apk.resolve()
    scan_id = "scan-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")

    # 共享阶段
    artifact = preflight(apk)
    manifest_info = manifest(apk, output / "stage/manifest")
    jadx_info, sources = jadx(apk, output / "stage/jadx")
    semgrep_info, facts = semgrep(sources, artifact["sha256"], output / "stage/semgrep")

    # 场景阶段
    sel = selector(manifest_info, facts, scenario)
    appshark_info, paths = appshark(
        apk, manifest_info.get("facts", {}).get("package"),
        output / "stage" / scenario.scenario_id / "appshark", sel["selected"], scenario,
    )
    findings = judge(artifact["sha256"], manifest_info.get("facts", {}).get("package"),
                     manifest_info, facts, paths, sources, scenario)

    # 聚合输出（骨架只写核心 5 件套）
    write_json(output / "facts.json", facts)
    write_json(output / "findings.json", findings)
    coverage = {
        "schema_version": SCHEMA_VERSIONS["coverage"],
        "stages": {
            "manifest": manifest_info["coverage"],
            "jadx": jadx_info["coverage"],
            "semgrep": semgrep_info["coverage"],
            f"{scenario.scenario_id}/appshark": appshark_info["coverage"],
        },
        "gaps": [],
    }
    write_json(output / "coverage.json", coverage)
    state = "COMPLETED"
    run_info = {
        "schema_version": SCHEMA_VERSIONS["run"],
        "scan_id": scan_id,
        "state": state,
        "profile": "static-m0",
        "scenario_pack": pack.pack_id,
        "artifact": {"path": str(apk), **artifact},
        "stages": [manifest_info, jadx_info, semgrep_info, sel, appshark_info],
    }
    write_json(output / "run.json", run_info)
    (output / "report.md").write_text(
        report(scan_id, state, artifact, findings, scenario), encoding="utf-8"
    )
    return {
        "scan_id": scan_id,
        "state": state,
        "verdict_counts": dict(Counter(f["verdict"] for f in findings)),
        "report": str((output / "report.md").resolve()),
    }


def main() -> int:
    parser = argparse.ArgumentParser(prog="ampkit-skeleton")
    sub = parser.add_subparsers(dest="command", required=True)
    scan_p = sub.add_parser("scan")
    scan_p.add_argument("apk", type=Path)
    scan_p.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    if args.command != "scan":
        return 2
    try:
        summary = scan(args.apk, args.output)
    except ScanError as exc:
        print(f"AMPKIT input/tooling error: {exc}")
        return 2
    print(f"scan_id={summary['scan_id']} state={summary['state']} "
          f"actionable={summary['verdict_counts'].get('actionable_static', 0)} "
          f"report={summary['report']}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
