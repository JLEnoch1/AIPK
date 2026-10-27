"""期2 taint 面 × 3.4.1/3.4.2/3.5.7 判据测试。

三层验证（与期1 各面的测试纪律同构）：
    1. 面层：scan 产物的三源消费（findings taint_path / appshark / semgrep 锚点）
       + E1 miss 的诚实 failed
    2. detector 层：污点路径 → taint Hit → matrix 正面命中（风险）；
       无路径 + heuristic 锚点 → notes 线索、不命中；负面方向恒被
       INCOMPLETE_CRITERIA 挡住（0 路径 ≠ 安全）
    3. 期次门控回归：CURRENT_PHASE=2 后 3.4.1/3.4.2/3.5.7 不再因期次出未检测；
       期3（3.5.2/3.5.3/3.2.2）/期4（3.2.1）仍被门控
"""
from __future__ import annotations

import json
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import INCOMPLETE_CRITERIA, detect
from ampkit_static.baseline.matrix import evaluate_all
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import SUCCESS, SurfaceResult
from ampkit_static.baseline.surfaces.taint import TAINT_SCENARIO_MAP, scan_taint
from ampkit_static.flutter.flutter_detect import FlutterTarget

# ── fixtures（与 test_baseline_matrix 同款 helpers）─────────────────────────


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    path = tmp_path / "mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
    return path


def make_ctx(apk: Path, tmp_path: Path) -> SampleContext:
    flutter = FlutterTarget(
        is_flutter=True, is_aot=True,
        snapshot_flags={"obfuscate": False, "product": True},
    )
    return SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=flutter, scan_cache=ScanCacheProbe.missing(), workdir=tmp_path,
    )


def sr(surface_id: str, state: str = SUCCESS, facts: dict | None = None,
       errors: list[str] | None = None) -> SurfaceResult:
    return SurfaceResult(surface_id=surface_id, state=state, facts=facts or {},
                         scope={}, truncated=False, errors=errors or [])


def item(result, record_id):
    return next(i for i in result.items if i.record_id == record_id)

# ── fixtures ────────────────────────────────────────────────────────────────


class _Ctx:
    """scan_cache stub —— scan_taint 只读 ctx.scan_cache 与其 Path 字段。"""

    def __init__(self, found: bool, scan_output: Path | None = None, hint: str = "miss"):
        from ampkit_static.baseline.context import ScanCacheProbe
        self.scan_cache = ScanCacheProbe(
            found=found, scan_output=scan_output,
            semgrep_results=None, jadx_sources=None, hint=hint,
        )


def _write_scan_output(tmp_path: Path, *, findings=None, appshark=None, semgrep=None):
    out = tmp_path / "scan-out"
    out.mkdir()
    if findings is not None:
        (out / "findings.json").write_text(json.dumps(findings), encoding="utf-8")
    if appshark is not None:
        d = out / "stage" / "appshark"
        d.mkdir(parents=True)
        (d / "results.json").write_text(json.dumps(appshark), encoding="utf-8")
    if semgrep is not None:
        d = out / "stage" / "semgrep"
        d.mkdir(parents=True)
        (d / "results.json").write_text(json.dumps(semgrep), encoding="utf-8")
    return out


def _provider_taint_path():
    """findings.json 里的 3.4.1 场景 taint_path 条目（judge 正典化后形态）。"""
    return [{
        "scenario_id": "android.provider-path-traversal",
        "taint_path": [{"position": "L1", "entry_method": "com.example.Provider.openFile"}],
        "source": {"display": {"path": "com/example/Provider.java", "line": 41,
                                "rule_id": "rules.semgrep.ampkit.android.provider-path-traversal.source"}},
        "sink": {"display": {"path": "com/example/Provider.java", "line": 46,
                              "rule_id": "rules.semgrep.ampkit.android.provider-path-traversal.sink"}},
        "location": "com/example/Provider.java:46",
        "entry_method": "com.example.Provider.openFile",
        "engines": ["flowdroid"],
        "verdict": "proven",
    }]


# ── 1. 面层 ─────────────────────────────────────────────────────────────────

def test_taint_surface_e1_miss_is_failed(tmp_path):
    result = scan_taint(_Ctx(found=False, hint="先跑 `ampkit scan`（E1/R12）"))
    assert result.state == "failed"
    assert "ampkit scan" in result.errors[0]


def test_taint_surface_consumes_findings_taint_path(tmp_path):
    out = _write_scan_output(tmp_path, findings=_provider_taint_path())
    result = scan_taint(_Ctx(found=True, scan_output=out))
    assert result.state == "success"
    assert result.facts["taint_path_count"] == 1
    paths = result.facts["taint_paths"]["android.provider-path-traversal"]
    assert paths[0]["engines"] == ["flowdroid"]
    assert paths[0]["entry_method"] == "com.example.Provider.openFile"


def test_taint_surface_heuristic_anchors_are_observed_only(tmp_path):
    """semgrep source/sink 锚点只计数（heuristic_anchors），不进 taint_paths。"""
    semgrep = {"results": [
        {"check_id": "rules.semgrep.ampkit.android.provider-path-traversal.source",
         "path": "com/example/Provider.java", "start": {"line": 41}},
        {"check_id": "rules.semgrep.ampkit.android.provider-path-traversal.sink",
         "path": "com/example/Provider.java", "start": {"line": 46}},
        {"check_id": "unrelated.rule", "path": "x.java", "start": {"line": 1}},
    ]}
    findings = [{"scenario_id": "android.provider-path-traversal", "verdict": "cha_reachable",
                 "taint_path": None, "engines": ["heuristic"]}]
    out = _write_scan_output(tmp_path, findings=findings, semgrep=semgrep)
    result = scan_taint(_Ctx(found=True, scan_output=out))
    assert result.state == "success"
    assert result.facts["taint_path_count"] == 0
    assert result.facts["heuristic_anchors"]["android.provider-path-traversal"] == 2


def test_taint_surface_missing_findings_is_failed(tmp_path):
    out = _write_scan_output(tmp_path)          # 空目录：无 findings.json
    result = scan_taint(_Ctx(found=True, scan_output=out))
    assert result.state == "failed"
    assert "findings.json" in result.errors[0]


# ── 2. detector + matrix 层 ─────────────────────────────────────────────────

def _taint_surface(paths_by_scenario: dict, anchors: dict | None = None):
    return sr("taint", facts={
        "cache_found": True,
        "taint_paths": paths_by_scenario,
        "taint_path_count": sum(len(v) for v in paths_by_scenario.values()),
        "heuristic_anchors": anchors or {},
    })


def test_provider_traversal_taint_path_yields_risk(pack, apk, tmp_path):
    """3.4.1 正面命中：污点路径存在 → covered/风险/positive_hit（§6.7）。"""
    ctx = make_ctx(apk, tmp_path)
    path = TAINT_SCENARIO_MAP["3.4.1"][0]
    surfaces = {"taint": _taint_surface({path: [{
        "rule_id": path, "entry_method": "com.example.Provider.openFile",
        "source": {}, "sink": {"display": {"path": "com/example/Provider.java"}},
        "engines": ["flowdroid"],
    }]})}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = item(result, "3.4.1")
    assert row.tier == "covered"
    assert row.result == "风险"
    assert row.conclusion_direction == "positive_hit"
    assert row.hits[0].kind == "taint_path"


def test_provider_sqli_uses_two_scenario_models(pack, apk, tmp_path):
    """3.4.2 判据映射 C01+C02/C03 双场景：任一场景路径命中即风险。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"taint": _taint_surface({
        "android.provider-sql": [{
            "rule_id": "android.provider-sql", "entry_method": "com.example.Q.query",
            "source": {}, "sink": {"display": {"path": "com/example/Q.java"}},
            "engines": ["appshark"],
        }],
    })}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = item(result, "3.4.2")
    assert row.tier == "covered" and row.result == "风险"


def test_zero_taint_paths_never_yield_safe(pack, apk, tmp_path):
    """负面方向恒开（INCOMPLETE_CRITERIA）：taint 面 success + 0 路径 →
    未检测（绝不判安全——静态污点模型内未见 ≠ 无漏洞）。"""
    assert "3.4.1" in INCOMPLETE_CRITERIA
    assert "3.4.2" in INCOMPLETE_CRITERIA
    assert "3.5.7" in INCOMPLETE_CRITERIA
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"taint": _taint_surface({}, anchors={
        "android.provider-path-traversal": 3})}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    for rid in ("3.4.1", "3.4.2", "3.5.7"):
        row = item(result, rid)
        assert row.tier == "未检测", f"{rid} 0 路径不应定案"
        assert row.result == "未检测"
    # heuristic 锚点降级为 notes 线索（never silent）
    note = " ".join(outcomes["3.4.1"].notes)
    assert "cha_reachable" in note


def test_taint_surface_failed_defers_items(tmp_path, pack, apk):
    """taint 面 failed（E1 miss）→ 3.4.1/3.4.2/3.5.7 未检测（诚实降级）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"taint": sr("taint", state="failed", errors=["ampkit scan 产物缺失"])}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    for rid in ("3.4.1", "3.4.2", "3.5.7"):
        assert item(result, rid).tier == "未检测"


# ── 3. 期次门控回归 ─────────────────────────────────────────────────────────

def test_phase2_lifted_but_later_phases_still_gated(pack, apk, tmp_path):
    """CURRENT_PHASE=2 时：期2 项不再因期次出未检测；期3/期4 项仍被门控。
    （期3 落码后 CURRENT_PHASE=3——本测试显式传 current_phase=2 保留
    门控机制的期次视角回归，与「当前期次」解耦。）"""
    ctx = make_ctx(apk, tmp_path)
    surfaces: dict = {}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx, current_phase=2)
    for rid in ("3.4.1", "3.4.2", "3.5.7"):
        row = item(result, rid)
        assert "期2" not in row.reason, (
            f"{rid} 已是期2 实现项，reason 不应再带期次门控：{row.reason}")
    for rid, phase in (("3.5.2", "期3"), ("3.5.3", "期3"), ("3.2.2", "期3"),
                       ("3.2.1", "期4")):
        assert phase in item(result, rid).reason


# ── 4. pattern 面声明门控（rev9 Step5 修，B1 红线 I5 实锤）─────────────────────

def test_357_pattern_base_never_emits_smali_hits(pack, apk, tmp_path):
    """3.5.7 的 judgment_basis 拆出 pattern base，但其 evidence_surfaces 不含
    smali——`_pattern` 的 smali 匹配对未声明面记录必须跳过（I5：hit 只能落
    声明面）。活体：B1 兜底红线跑，OkHttpClient.newCall 字面量命中 →
    smali 归因 hit 挂 3.5.7 → MatrixInvariantError。期2 疏漏——测试从未
    喂过 smali 面给 3.5.7。"""
    record = pack.record("3.5.7")
    assert "smali" not in record.evidence_surfaces, (
        "前提自检：3.5.7 不声明 smali（若已声明，本守护失效需重审）")
    surfaces = {
        "smali": SurfaceResult(
            surface_id="smali", state=SUCCESS,
            facts={"literal_matches": {
                "OkHttpClient.newCall": [
                    {"loc": "smali/okhttp3/OkHttpClient.smali:88",
                     "ownership": "third_party:okhttp", "domain": "ref"}],
                "token": [
                    {"loc": "smali/com/x/Api.smali:12",
                     "ownership": "unknown", "domain": "string"}],
            }, "dead_classes": []},
            scope={}),
    }
    ctx = make_ctx(apk, tmp_path)
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    # I5 等价断言（不跑全矩阵，直查 outcomes——3.5.7 不得有 smali 面 hit）
    hits_357 = [h for hits in outcomes["3.5.7"].hits_by_detector.values()
                for h in hits if h.surface_id == "smali"]
    assert hits_357 == [], f"3.5.7 产出 smali 归因 hit = I5 必炸：{hits_357[:2]}"
