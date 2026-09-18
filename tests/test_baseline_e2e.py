"""E2E-02/03：真值账本回归（A 路径）+ 夹具 A schema 校验（常绿路径）。

双轨执行（测试计划 §2 夹具 A / 红线 2）：
- 本机存在 gpcclient 4.80.1 APK（sha256 校验通过）**且工具链齐** → 跑全量
  账本 diff（11 verdict 逐项 + open 验缺口声明 + negative_assertion 验不默认
  判安全 + methodology_reference 不 diff）——验收门 1（D22 账本口径）。
- APK 缺失/工具链不全 → **allowed-skip，skip 原因显式打印**（不得假绿；
  发布前 checklist 强制人工确认 A 路径已跑——红线 2，机器闭环外的人工节点）。

夹具 A 的 schema 校验与再生成守护**恒跑**（无 APK 也绿）：入库夹具必须与
pack 账本零漂移（A17：改真值 → 改 pack → regen 夹具，CI 拦截跳步）。
"""
from __future__ import annotations

import hashlib
import json
import os
from pathlib import Path

import pytest

from ampkit_static.baseline.ground_truth import FIXTURE_SCHEMA, build_fixture_a
from ampkit_static.baseline.pack import BaselinePack

ROOT = Path(__file__).resolve().parent.parent
FIXTURE_A = ROOT / "tests/fixtures/baseline-ground-truth-A.json"

LEGAL_RESULTS = {"风险", "安全", "无法确定", "未检测", "不适用"}
LEGAL_TIERS = {"covered", "未检测", "proxy", "not_applicable", "floor"}


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture(scope="module")
def fixture_a() -> dict:
    return json.loads(FIXTURE_A.read_text(encoding="utf-8"))


# ── 常绿路径：夹具 A schema 校验 + 再生成守护 ────────────────────────────────

def test_fixture_a_exists_and_schema_valid(fixture_a: dict, pack: BaselinePack):
    assert fixture_a["schema"] == FIXTURE_SCHEMA
    assert fixture_a["generated_from"]["pack_revision"] == pack.revision
    ledger = pack.ground_truth_ledger
    counts = fixture_a["ledger_counts"]
    assert counts["total_entries"] == ledger["total_entries"] == 15
    assert counts["verdict_entries"] == ledger["verdict_entries"] == 11
    assert counts["open_entries"] == 1
    assert counts["negative_assertion_entries"] == 2
    assert counts["methodology_reference_entries"] == 1
    for entry in fixture_a["entries"]:
        assert entry["kind"] in {"verdict", "open", "negative_assertion", "methodology_reference"}
        if entry["kind"] == "verdict":
            assert entry["expected"] in {"安全", "风险", "不适用"}
        assert entry["apk_sha256"] == fixture_a["primary_sample"]["sha256"]


def test_fixture_a_is_regenerable(fixture_a: dict, pack: BaselinePack):
    """入库夹具 == build_fixture_a(pack)：pack 改真值未 regen 夹具 → 红（A17 守护）。"""
    assert build_fixture_a(pack) == fixture_a


def test_fixture_a_caliber_annotation(fixture_a: dict):
    """UT-01c 夹具侧：3.3.1 真值必须带 crypto caliber；V1 归第②章。"""
    entry = next(e for e in fixture_a["entries"]
                 if e["item"] == "3.3.1" and e["kind"] == "verdict")
    assert "加密密钥" in entry["caliber"]
    assert entry["expected"] == "安全"
    assert "漏洞清单第②章" in entry["evidence_ref"]


def test_fixture_a_carries_retracted_inferences(fixture_a: dict):
    """完成标准 5：R1/R2/R3 撤回推断 + U3/U5 未验项负向断言随夹具入库。"""
    joined = "\n".join(fixture_a["negative_assertions_required"])
    assert len(fixture_a["negative_assertions_required"]) == 5
    for marker in ("R1", "R2", "R3", "U5", "U3"):
        assert marker in joined


# ── A 路径：真值账本回归（skip-gated）────────────────────────────────────────

def _resolve_truth_apk(fixture_sha: str) -> tuple[Path | None, str]:
    """定位真值 APK：env 显式指定 → 默认缓存目录 glob。sha 不符 = 不是真值样本。"""
    candidates: list[Path] = []
    env = os.environ.get("AMPKIT_BASELINE_TRUTH_APK", "").strip()
    if env:
        candidates.append(Path(env).expanduser())
    cache_dir = Path.home() / ".cache/aipk-verify/gpcclient-4.80.1"
    if cache_dir.is_dir():
        candidates.extend(sorted(cache_dir.glob("*.apk")))
    for path in candidates:
        if not path.is_file():
            continue
        digest = hashlib.sha256()
        with path.open("rb") as handle:
            for chunk in iter(lambda: handle.read(4 * 1024 * 1024), b""):
                digest.update(chunk)
        if digest.hexdigest() == fixture_sha:
            return path, ""
        return None, f"找到 {path.name} 但 sha256 不符真值样本（{digest.hexdigest()[:12]}…）"
    return None, "gpcclient 4.80.1 APK 不在本机"


def _toolchain_complete() -> tuple[bool, str]:
    from ampkit_static.baseline.find_tools import find_aapt2, find_apksigner, find_apktool
    missing = [name for name, found in
               (("aapt2", find_aapt2()), ("apksigner", find_apksigner()), ("apktool", find_apktool()))
               if found is None]
    if not missing:
        return True, ""
    return False, (f"工具链不全: {','.join(missing)}"
                   f"（A 路径须在部署树/带 SDK 机器跑，E2E-12；本机可设 ANDROID_HOME）")


_FIXTURE_SHA = json.loads(FIXTURE_A.read_text(encoding="utf-8"))["primary_sample"]["sha256"]
_TRUTH_APK, _APK_WHY = _resolve_truth_apk(_FIXTURE_SHA)
_TOOLS_OK, _TOOLS_WHY = _toolchain_complete()
_SKIP_WHY = _APK_WHY or _TOOLS_WHY


@pytest.fixture(scope="module")
def truth_scan_cache(tmp_path_factory):
    """E1 前置：baseline 不自跑 jadx/semgrep —— 先跑一次 ampkit scan 建缓存。

    module 级共享：E2E-02/E2E-03 复用同一份 scan 产物（93MB APK 的 jadx+
    semgrep 是 A 路径耗时大头，跑一次）。static-m0 profile：jadx_semgrep 面
    只需 results.json 存在且可解析（gate A），3.3.2/3.5.5 的判据走 smali 面。
    """
    if _SKIP_WHY:
        pytest.skip(_SKIP_WHY)
    from ampkit_static.pipeline import scan_apk
    out = tmp_path_factory.mktemp("truth-scan") / "scan"
    scan_apk(
        apk=_TRUTH_APK, output=out, profile="static-m0",
        cache_dir=None, use_cache=False, always_deep=False, inject_fault=None,
        appshark_timeout_seconds=240, llm_enabled=False, enable_ifds=False,
        resume=False,
    )
    assert (out / "stage/semgrep/results.json").is_file(), "scan 未产出 semgrep facts"
    return out


def diff_ledger(matrix: dict, fixture_a: dict) -> list[str]:
    """账本 diff（D22 口径）→ 失败清单。纯函数：手动跑 A 路径时同样复用。"""
    items = {i["record_id"]: i for i in matrix["items"]}
    failures: list[str] = []
    for entry in fixture_a["entries"]:
        row = items.get(entry["item"])
        if row is None:
            failures.append(f"{entry['item']}: 矩阵缺行")
            continue
        kind = entry["kind"]
        if kind == "verdict":
            if row["result"] != entry["expected"]:
                failures.append(
                    f"{entry['item']}: result={row['result']} != 账本 expected={entry['expected']}"
                    f"（{entry['evidence_ref'][:80]}）")
        elif kind == "open":
            if row["result"] in ("安全", "风险"):
                failures.append(f"{entry['item']}: open 项不得判 safe/risk，实得 {row['result']}")
            if not (row["reason"] or row["uncovered_note"]):
                failures.append(f"{entry['item']}: open 项须带缺口声明")
        elif kind == "negative_assertion":
            if row["result"] == "安全" and not row["absence_witness"]:
                failures.append(f"{entry['item']}: 不得『默认判安全』（U3/U5 未闭合）")
        # methodology_reference：不参与 diff（3.5.2 期3）
    return failures


@pytest.fixture(scope="module")
def truth_baseline_run(tmp_path_factory, truth_scan_cache: Path) -> dict:
    """A 路径 baseline 全链只跑一次（93MB 样本：apktool 50k smali + dart 池 +
    pub 拉取 ≈ 15-25 分钟），e2e02/e2e03 共享 matrix —— 与 truth_scan_cache
    同模式（fixture 即产物缓存）。"""
    from ampkit_static.baseline import run_baseline
    out = tmp_path_factory.mktemp("truth-baseline") / "run"
    run_baseline(_TRUTH_APK, out, cache_dir=truth_scan_cache)
    return {
        "out": out,
        "matrix": json.loads((out / "matrix.json").read_text(encoding="utf-8")),
        "report": json.loads((out / "report.json").read_text(encoding="utf-8")),
    }


@pytest.mark.skipif(bool(_SKIP_WHY), reason=f"E2E-02 A 路径 allowed-skip：{_SKIP_WHY}（红线2：发布前人工确认已跑）")
def test_e2e02_truth_ledger_regression(fixture_a: dict, truth_baseline_run: dict):
    """验收门 1：真值账本全部记录一致，不一致即失败（禁项数口径，D4/D22）。"""
    matrix = truth_baseline_run["matrix"]

    # 全表合法性（37 行恒满 + 值域封闭）——无真值项只验出表与档位（D22）
    assert len(matrix["items"]) == 37
    for row in matrix["items"]:
        assert row["result"] in LEGAL_RESULTS, row["record_id"]
        assert row["tier"] in LEGAL_TIERS, row["record_id"]

    failures = diff_ledger(matrix, fixture_a)
    assert not failures, "真值账本 diff 失败（修 scanner 不修夹具——夹具=一手验证）:\n" + "\n".join(failures)


@pytest.mark.skipif(bool(_SKIP_WHY), reason=f"E2E-03 A 路径 allowed-skip：{_SKIP_WHY}")
def test_e2e03_moan_corrections_and_v1_routing(fixture_a: dict, truth_baseline_run: dict):
    """完成标准 4 + A1：3 纠正 / 2 撤过度纠正（归属标注同向）/ 2 未定；
    V1 明文凭据出现在章节② feed 而非 3.3.1 矩阵行。"""
    matrix = truth_baseline_run["matrix"]
    items = {i["record_id"]: i for i in matrix["items"]}

    # 3 项纠正（默安实错）
    assert items["3.7.1"]["result"] == "风险"          # print(access_token) 经 pub 源码，非 logcat
    assert items["3.7.5"]["result"] == "不适用"         # _kDart* 快照容器，方法失效
    assert items["3.7.5"]["method_variant"]            # 原方法/失效原因/外部依据文案
    assert items["3.5.4"]["result"] == "风险"          # NSC 经资源 ID 解析命中
    # 2 项撤过度纠正（默安同向）：风险 + 三方归属标注（§6.6 标注不过滤）
    assert items["3.3.2"]["result"] == "风险"
    assert items["3.5.5"]["result"] == "风险"
    assert any("third_party" in n for n in items["3.3.2"]["ownership_notes"] + items["3.5.5"]["ownership_notes"]) \
        or items["3.3.2"]["ownership_notes"] or items["3.5.5"]["ownership_notes"], "归属标注缺失"
    # 2 项未定/未闭环
    assert items["3.3.1"]["result"] == "安全"           # caliber=加密密钥（V1 不在本行）
    assert items["3.5.6"]["result"] in ("未检测", "无法确定")
    # V1 → 章节②：vulnerability_feed 含 appSecret 类明文凭据
    assert any(h["kind"] == "credential_appsecret" for h in matrix["vulnerability_feed"]), \
        "V1 明文凭据应进漏洞清单第②章 feed（A1/E9）"
    # R2 不复现：3.5.4 的 NSC 命中必须经资源 ID 解析（W5）
    assert items["3.5.4"]["witnesses"].get("W5_nsc_resolved", False) or \
        any(h["kind"].startswith("nsc_") for h in items["3.5.4"]["hits"])
