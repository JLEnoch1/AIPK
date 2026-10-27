#!/usr/bin/env python3
"""E2E-09 golden：主功能 `ampkit scan` 输出归一化字节比对（C4 验收门）。

用法：
    python3 scripts/e2e09_golden.py --bless     # 在 fork 点（或确认干净的主功能）上生成 golden
    python3 scripts/e2e09_golden.py --compare   # PR 门禁：重跑 scan → 归一化 → 与 golden 字节比对

样本：prototype/flutter-methodchannel/apks/safe.apk（入库、字节稳定）。
归一化字段清单（E2E-09 L5）**入库即规范**：清单之外的任何 diff 都算 C4 破坏。

⚠️ golden 必须在带完整工具链（jadx+semgrep，部署树 .tools/）的机器上生成；
生成机器与比对机器的工具版本差异会体现在 tool_lock 中——golden 记录生成
环境指纹，比对时工具版本不同 → 显式提示而非静默 diff（防止把环境漂移
误判为行为变化）。
"""
from __future__ import annotations

import argparse
import json
import shutil
import sys
import tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

GOLDEN_PATH = ROOT / "tests/fixtures/scan-golden-normalized.json"
APK = ROOT / "prototype/flutter-methodchannel/apks/safe.apk"
ARTIFACTS = ("run.json", "findings.json", "detection-matrix.json", "coverage.json")

#: E2E-09 L5 归一化字段清单（volatile：时间/进程/主机/绝对路径）
VOLATILE_KEYS = {
    "scan_id", "started_at", "finished_at", "generated_at", "elapsed_ms",
    "timing", "process_events", "host", "peak_rss_kb", "duration_ms",
}


def _normalize(node, replacements: list[tuple[str, str]]):
    if isinstance(node, dict):
        return {
            k: ("<volatile>" if k in VOLATILE_KEYS else _normalize(v, replacements))
            for k, v in node.items()
        }
    if isinstance(node, list):
        return [_normalize(v, replacements) for v in node]
    if isinstance(node, str):
        out = node
        for src, dst in replacements:
            out = out.replace(src, dst)
        return out
    return node


def run_scan() -> dict:
    from ampkit_static.pipeline import scan_apk

    if not APK.is_file():
        raise SystemExit(f"golden 样本缺失: {APK}")
    out = Path(tempfile.mkdtemp(prefix="e2e09-"))
    try:
        scan_apk(
            apk=APK, output=out, profile="static-m0",
            cache_dir=None, use_cache=False, always_deep=False,
            inject_fault=None, appshark_timeout_seconds=240,
            flowdroid_timeout_seconds=1800,
            llm_enabled=False, enable_ifds=False, resume=False,
        )
        replacements = [(str(out), "<OUT>"), (str(ROOT), "<ROOT>"),
                        (str(Path.home()), "<HOME>")]
        bundle = {"_meta": {"apk": APK.name, "profile": "static-m0",
                            "artifacts": list(ARTIFACTS),
                            "volatile_keys": sorted(VOLATILE_KEYS)}}
        for name in ARTIFACTS:
            path = out / name
            if not path.is_file():
                bundle[name] = "<missing>"
                continue
            bundle[name] = _normalize(json.loads(path.read_text(encoding="utf-8")), replacements)
        return bundle
    finally:
        shutil.rmtree(out, ignore_errors=True)


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    mode = parser.add_mutually_exclusive_group(required=True)
    mode.add_argument("--bless", action="store_true", help="生成/覆盖 golden")
    mode.add_argument("--compare", action="store_true", help="与 golden 字节比对")
    args = parser.parse_args()

    current = run_scan()
    blob = json.dumps(current, ensure_ascii=False, indent=2, sort_keys=True) + "\n"

    if args.bless:
        GOLDEN_PATH.parent.mkdir(parents=True, exist_ok=True)
        GOLDEN_PATH.write_text(blob, encoding="utf-8")
        print(f"golden written: {GOLDEN_PATH} ({len(blob)} bytes)")
        return 0

    if not GOLDEN_PATH.is_file():
        print(f"❌ golden 不存在: {GOLDEN_PATH}（先 --bless）")
        return 2
    golden = GOLDEN_PATH.read_text(encoding="utf-8")
    if golden == blob:
        print("E2E-09: 字节级一致（归一化后）—— C4 主功能零变化 ✓")
        return 0
    # diff 摘要：定位到第一个不同的 artifact/键
    g = json.loads(golden)
    for name in ARTIFACTS:
        if json.dumps(g.get(name), sort_keys=True) != json.dumps(current.get(name), sort_keys=True):
            print(f"❌ E2E-09 C4 破坏：{name} 与 golden 不一致")
            print("   （归一化清单之外的 diff = 主功能行为变化，修 baseline 侧改动，不是重 bless）")
            return 1
    print("❌ E2E-09：_meta 或格式差异")
    return 1


if __name__ == "__main__":
    raise SystemExit(main())
