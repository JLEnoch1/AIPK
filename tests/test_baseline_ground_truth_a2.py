"""A2 真值夹具守护（G-A2-1~4）—— 手写账本红线。

纪律（docs/test-plan-a2-authoring.md §2/§4，v1.0 冻结）：
- A2 是手写账本（generated_from=null），出现 pack 生成链即红（G-A2-3）——
  从 pack 再生成 = 真值再经被测系统 = 再闭环（工作单红线：A2 不配 is_regenerable）；
- sha pin 防字节篡改（G-A2-2）：改真值必须走副署流程（附录 A）并更新 pin；
- expected 值域封闭 + provenance 完整（G-A2-1）；
- 双源隔离（G-A2-4，结构级）：A2 样本/schema 与 A 互异；env/缓存隔离断言随
  E2E 扩展（rev8 车，D-A2-8）补入 test_baseline_e2e.py。
"""
from __future__ import annotations

import ast
import hashlib
import json
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parents[1]
FIXTURE_A2 = ROOT / "tests" / "fixtures" / "baseline-ground-truth-A2.json"
FIXTURE_A = ROOT / "tests" / "fixtures" / "baseline-ground-truth-A.json"

#: G-A2-2 字节 pin —— 改一个字节即红；更新前提 = 走完副署流程（test-plan 附录 A）
#: 当前值 = v1.1（2026-09-24 副署重开：3.2.3 expected 安全→风险，rev8 R5 复合键
#: W-1 重拍板，记录 = 附录 A v1.1 + 夹具 provenance.countersign_reopens）；
#: 旧值 86ddee4c7cb3c483e9e534133f34e4eb1707da38230b78e2dd317b989e858858 = v1.0。
FIXTURE_A2_SHA256 = "30aaab72db50116ed35128b50d1194b7239cec43a88b4c7d7967014748fa077d"

A2_SCHEMA = "baseline-fixture-a2/v1"
LEGAL_KINDS = {"verdict", "open", "negative_assertion", "methodology_reference"}
VERDICT_VALUES = {"安全", "风险", "不适用"}
ZHELIBAO_SHA = "cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a"


@pytest.fixture(scope="module")
def a2() -> dict:
    assert FIXTURE_A2.is_file(), (
        "A2 夹具缺失——手写账本，来源=docs/test-plan-a2-authoring.md 附录 A 副署记录"
        "（工作单：docs/findings/2026-09-22-a2-authoring-worksheet-zhelibao.md）")
    return json.loads(FIXTURE_A2.read_text(encoding="utf-8"))


def test_g_a2_1_schema_and_provenance(a2: dict):
    """S1~S3：schema/手写红线/provenance 五字段/entries 值域封闭/账本计数自洽。"""
    from ampkit_static.baseline.pack import BaselinePack
    pack = BaselinePack.load(ROOT / "baseline-pack.json")
    assert a2["schema"] == A2_SCHEMA
    assert a2["generated_from"] is None, \
        "手写红线：generated_from 出现 pack 生成链 = 再闭环（工作单红线5）"
    prov = a2["provenance"]
    for key in ("author", "contamination", "countersigned", "evidence_pack", "worksheet"):
        assert prov.get(key), f"provenance.{key} 缺失（HANDOFF §12 A2 专项）"
    assert prov["contamination"] == "full", "起草人污染级申报不得降级"
    # 9 项 hit_is_safe 逐项副署（8 记录项 + 3.2.2 豁免）
    assert len(prov["countersigned"]) == 9, prov["countersigned"]
    assert "3.2.2-exemption" in prov["countersigned"]
    for pol_item in ("3.1.1", "3.1.2", "3.1.3", "3.1.4", "3.1.5", "3.1.6", "3.1.8", "3.1.9"):
        assert pol_item in prov["countersigned"], f"hit_is_safe {pol_item} 未逐项副署"
    for pol in ("P1", "P2", "P3"):
        assert prov["policy_rulings"].get(pol), f"政策裁决 {pol} 原文缺失"

    sample = a2["primary_sample"]
    assert sample["sha256"] == ZHELIBAO_SHA
    assert sample["package"] == "cn.gov.zcy.reimburse.client"
    assert sample["size_bytes"] == 99571088

    valid_ids = {r.item_id for r in pack.records}
    for e in a2["entries"]:
        assert e["item"] in valid_ids, e["item"]
        assert e["kind"] in LEGAL_KINDS, e["kind"]
        assert e["apk_sha256"] == ZHELIBAO_SHA, e["item"]
        assert e["evidence_ref"].strip(), f"{e['item']} 证据引文必填"
        if e["kind"] == "verdict":
            assert e["expected"] in VERDICT_VALUES, e
        elif e["kind"] == "open":
            assert e["expected"] == "未定", e
        elif e["kind"] == "negative_assertion":
            assert e["expected"] == "未验项", e

    kinds = [e["kind"] for e in a2["entries"]]
    counts = a2["ledger_counts"]
    assert counts["total_entries"] == len(a2["entries"])
    assert counts["verdict_entries"] == kinds.count("verdict")
    assert counts["open_entries"] == kinds.count("open")
    assert counts["negative_assertion_entries"] == kinds.count("negative_assertion")
    assert counts["records_with_ground_truth"] == len({e["item"] for e in a2["entries"]})


def test_g_a2_2_sha_pin():
    """S4：手写字节防篡改（E2E-09 golden / 夹具 B1 同型）。"""
    assert FIXTURE_A2.is_file(), "A2 夹具缺失"
    digest = hashlib.sha256(FIXTURE_A2.read_bytes()).hexdigest()
    assert digest == FIXTURE_A2_SHA256, (
        f"A2 账本字节漂移（{digest[:12]}… ≠ pin {FIXTURE_A2_SHA256[:12]}…）——"
        "真值变更必须走副署流程（test-plan-a2-authoring.md 附录 A）并同 commit 更新本 pin")


def test_g_a2_3_no_regeneration_path():
    """手写红线的代码侧负断言：ground_truth.py 不得出现 A2 构建函数/schema 串。"""
    gt = (ROOT / "ampkit_static" / "baseline" / "ground_truth.py").read_text(encoding="utf-8")
    tree = ast.parse(gt)
    fn_names = {n.name for n in ast.walk(tree)
                if isinstance(n, (ast.FunctionDef, ast.AsyncFunctionDef))}
    offenders = {n for n in fn_names if "a2" in n.lower()}
    assert not offenders, (
        f"ground_truth.py 出现 A2 构建函数 {offenders}——A2 不得从 pack 生成（再闭环红线）")
    assert "baseline-fixture-a2" not in gt, "A2 schema 串不得出现在生成器代码里"


def test_g_a2_4_dual_source_isolation(a2: dict):
    """双源隔离（结构级 + rev8/D-A2-8 接线断言）：A/A2 样本与 schema 互异；
    A2 解析链独立 env/独立缓存目录/独立 sha pin（test_baseline_e2e.py 侧）。"""
    fixture_a = json.loads(FIXTURE_A.read_text(encoding="utf-8"))
    assert a2["primary_sample"]["sha256"] != fixture_a["primary_sample"]["sha256"], \
        "A/A2 必须指向不同样本（双源意义）"
    assert a2["schema"] != fixture_a["schema"]
    assert a2["generated_from"] is None and fixture_a["generated_from"] is not None, \
        "A=pack 生成（A17），A2=手写——生成链形态必须相反"

    # ── rev8 接线断言（E2E-02'/03' 已落 test_baseline_e2e.py，D-A2-8）──
    e2e_src = (ROOT / "tests" / "test_baseline_e2e.py").read_text(encoding="utf-8")
    tree = ast.parse(e2e_src)
    fn = next((n for n in ast.walk(tree)
               if isinstance(n, ast.FunctionDef) and n.name == "_resolve_truth_apk_a2"), None)
    assert fn is not None, "E2E-02'/03' A2 解析链缺失（rev8 车 D-A2-8 接线）"
    seg = ast.get_source_segment(e2e_src, fn)
    assert "AMPKIT_BASELINE_TRUTH_APK_A2" in seg, "A2 解析链必须用独立 env（不复用 A）"
    assert "zhelibao" in seg, "A2 解析链必须用独立缓存目录（不复用 A 的 gpcclient 目录）"
    assert '"AMPKIT_BASELINE_TRUTH_APK"' not in seg, \
        "A2 解析链不得读 A 的 env 名（双源隔离，G-A2-4）"
    assert "gpcclient" not in seg, "A2 解析链不得引用 A 缓存目录（双源隔离）"
    assert ZHELIBAO_SHA in e2e_src, "A2 sha pin 必须进 E2E 解析链"
    for tname in ("test_e2e02_a2_truth_ledger_regression",
                  "test_e2e03_a2_conflict_register_resolutions"):
        assert any(isinstance(n, ast.FunctionDef) and n.name == tname
                   for n in ast.walk(tree)), f"E2E 双源红线缺 {tname}"
