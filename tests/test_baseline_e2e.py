"""E2E-02/03：真值账本回归（双源）+ E2E-02'/03'：A2 独立真值红线 + 夹具 schema 与字节守护（常绿路径）。

三轨执行（测试计划 §2 / 红线 2 / 设计稿 fixture-b §7-2c）：
- **A 路径（人工红线）**：env `AMPKIT_BASELINE_TRUTH_APK` 或缓存目录存在
  gpcclient 4.80.1（sha256 校验通过）→ 用 A 样本跑全量账本 diff。发布前
  checklist 强制人工确认（skip≠绿，红线 2）。
- **B 路径（CI 常绿）**：仓库内夹具 `tests/fixtures/synthetic/
  B1-flutter-clean.apk`（sha256 pin）→ A 样本缺位时兜底跑同一套账本 diff
  （15 条 entries 复用夹具 A，设计稿 §2）。CI 上恒可跑，不再 allowed-skip。
- **A2 路径（rev8 车，D-A2-8）**：浙里报 3.0.3 手写账本（16 条，v1.1）——
  独立 env `AMPKIT_BASELINE_TRUTH_APK_A2` + 独立缓存目录 + 独立 sha pin，
  与 A 互不复用（G-A2-4 接线断言）。无人工样本时 allowed-skip（红线 2 同 A：
  发布前必须实跑）。M5④ = A/A2 对各自独立真值零特判一致。
- 两者皆缺/工具链不全 → allowed-skip，原因显式打印（不得假绿）。

⚠️ 网络依赖（2026-09-21 rev6 起大幅收窄）：3.7.1 已撤出 pub 判据（内网镜像内容
不作产品真值），**账本不再有任何一条依赖 pub 拉取成功**。pub_deps 面仍会跑（13 条
记录声明它作 gate A/W4 的范围门），但无论拉到与否都返回 success，且有 90s 整体
deadline 兜底（内网镜像静默不返回时不再挂死）→ A 路径账本现在是**确定性可跑**的。
B1 兜底路径同理不再需要真拉 dio。（rev6 前此处曾要求「3.7.1 判据须真实 fetch
dio@5.4.0」，故门禁绿不绿取决于公网可达性 —— 那个耦合已随 pub 层撤出而消失。）

夹具 A 的 schema 校验与再生成守护**恒跑**（无 APK 也绿）：入库夹具必须与
pack 账本零漂移（A17：改真值 → 改 pack → regen 夹具，CI 拦截跳步）。
"""
from __future__ import annotations

import hashlib
import json
import os
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.ground_truth import FIXTURE_SCHEMA, build_fixture_a
from ampkit_static.baseline.pack import BaselinePack

ROOT = Path(__file__).resolve().parent.parent
FIXTURE_A = ROOT / "tests/fixtures/baseline-ground-truth-A.json"

#: 夹具 B1（设计稿 design-baseline-fixture-b.md §11.2/§11.3）：账本 15/15 对齐实证样本。
#: sha256 pin = 字节守护（E2E-09 golden 同款思路）；重建走
#: tests/fixtures/build_synthetic_apk.sh --flutter（环境实证见工程 README）。
#: 2026-10-15 重建（§11.3）：旧版（e850152d…）DesCipherHelper 种料被 R8 整类
#: 剥除，3.3.2 的 B1「风险」全靠 DESTROYED⊃DES 子串假阳性撑起，B3 词边界出清
#: 后 CI 红（A 路径仍绿 → 双源盲区）。新版：种料迁 com.github.synthetic.sdk.demo
#: （前缀 ∈ THIRD_PARTY_PREFIXES，动作2归属可判）+ proguard keep 保名（防 R8
#: 重命名致归属失明）+ MainActivity 活引用（dead_code_rule）。
FIXTURE_B_APK = ROOT / "tests/fixtures/synthetic/B1-flutter-clean.apk"
FIXTURE_B_SHA = "1b0c1729bff5b44a185b1955deba3899d8f8a01e896615a02d4cfbceab063fb9"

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
    assert counts["verdict_entries"] == ledger["verdict_entries"] == 10
    assert counts["open_entries"] == 2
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


def test_fixture_b_is_regenerable():
    """夹具 B1 守护（常绿，无工具链依赖）：sha pin + 种入完整性 + caliber 红线。

    - sha256 pin：防入库字节被静默改动（E2E-09 golden 同型守护）；完整重建 =
      build_synthetic_apk.sh --flutter（环境实证见 fixture_b_app/README；
      种入+重签步骤已证字节级可重现，设计稿 §11.2）。
    - 泄漏串：libapp.so 内经典 pub-cache 形态（3.7.1 判据链前置，§11.1）。
    - caliber 红线：包内无私钥材料（3.3.1 负面-安全前提，工程 README 红线 1/2）。
    """
    apk, why = _resolve_fixture_b()
    assert apk is not None, why
    with zipfile.ZipFile(apk) as z:
        names = z.namelist()
        libapp_names = [n for n in names if n.endswith("/libapp.so")]
        assert libapp_names, "libapp.so 缺失（非 Flutter AOT 形态）"
        assert any(b".pub-cache/hosted/pub.flutter-io.cn/dio-5.4.0/" in z.read(n)
                   for n in libapp_names), \
            "pub-cache 泄漏种入串缺失（seed_fixture_b.py 后处理未执行）"
        bad_ext = [n for n in names if n.endswith((".key", ".p12", ".pfx", ".jks", ".bks"))]
        assert not bad_ext, f"caliber 红线：私钥材料入库 {bad_ext}"
        for n in names:
            if n.endswith((".cer", ".pem", ".crt")):
                assert b"PRIVATE KEY" not in z.read(n), f"caliber 红线：{n} 含 PRIVATE KEY 段"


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
_TRUTH_APK_A, _APK_A_WHY = _resolve_truth_apk(_FIXTURE_SHA)


def _sha256_of(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(4 * 1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def _resolve_fixture_b() -> tuple[Path | None, str]:
    """夹具 B1（CI 常绿兜底）：入库即可解析；sha 漂移 = 须重建或确认后更新 pin。"""
    if not FIXTURE_B_APK.is_file():
        return None, "夹具 B1 未入库（tests/fixtures/build_synthetic_apk.sh --flutter）"
    digest = _sha256_of(FIXTURE_B_APK)
    if digest != FIXTURE_B_SHA:
        return None, (f"夹具 B1 sha256 漂移（{digest[:12]}… ≠ pin {FIXTURE_B_SHA[:12]}…）"
                      "——按脚本重建，或人工确认后更新 FIXTURE_B_SHA")
    return FIXTURE_B_APK, ""


_FIXTURE_B, _FIXTURE_B_WHY = _resolve_fixture_b()
# 双源同一套断言：A 路径优先（人工红线样本），B1 兜底（CI 常绿，设计稿 §7-2c）
_TRUTH_APK = _TRUTH_APK_A or _FIXTURE_B
_APK_WHY = _APK_A_WHY if _TRUTH_APK is None else ""
_TRUTH_SAMPLE = "A/gpcclient" if _TRUTH_APK_A else ("B1/fixture-b" if _FIXTURE_B else None)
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
    """完成标准 4 + A1：**2 纠正** / 1 纠正于 rev6 撤回 / 2 撤过度纠正（归属标注同向）
    / 2 未定；V1 明文凭据出现在章节② feed 而非 3.3.1 矩阵行。"""
    matrix = truth_baseline_run["matrix"]
    items = {i["record_id"]: i for i in matrix["items"]}

    # 2 项纠正（默安实错）
    assert items["3.7.5"]["result"] == "不适用"         # _kDart* 快照容器，方法失效
    assert items["3.7.5"]["method_variant"]            # 原方法/失效原因/外部依据文案
    assert items["3.5.4"]["result"] == "风险"          # NSC 经资源 ID 解析命中
    # ⚠️ rev6 撤回的第三项纠正：3.7.1 原为「风险」（print × access_token，唯一证据在
    # 内网 pub 镜像恢复的依赖 Dart 源码里）。内网内容不作产品判据（用户拍板）→ pub 层
    # 已撤、artifact_sensitive_log 失去唯一数据源，本项恒为 open。**能力净减已在 pack
    # 3.7.1 ground_truth.note 显式认领**；这里锁的是失败方向必须保守 ——
    # 未检测 + 缺口声明，绝不允许退化成「安全」。
    assert items["3.7.1"]["result"] in ("未检测", "无法确定"), items["3.7.1"]["result"]
    assert items["3.7.1"]["result"] != "安全", "判据未闭环时不得判安全（INCOMPLETE_CRITERIA）"
    assert items["3.7.1"]["reason"] or items["3.7.1"]["uncovered_note"], "open 项须带缺口声明"
    assert "rev6" in (items["3.7.1"]["reason"] + items["3.7.1"]["uncovered_note"]), \
        "缺口声明须指明 rev6 撤层，否则日后看不出是口径变更还是漏实现"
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


# ── A2 路径（rev8 车 / D-A2-8）：浙里报 3.0.3 独立真值红线 ────────────────────
# 双源隔离（G-A2-4 接线断言）：独立 env（AMPKIT_BASELINE_TRUTH_APK_A2）、独立
# 缓存目录（~/.cache/aipk-verify/zhelibao-3.0.3）、独立 sha pin——与 A 解析链
# 互不复用。夹具 A2 = 手写账本（v1.1，16 条；3.2.3 副署重开记录 = test-plan-
# a2-authoring.md 附录 A）。rev8 起 A2 红线**无需 scan 缓存前置**：3.2.3 =
# 正面命中单面定案（W-1 重拍板 2026-09-24，r5-authoring §5）——原「覆盖缺口→
# 需 scan 缓存」口径仅适用于无命中场景（B6/E1 挂账文案保留给该场景）。

FIXTURE_A2 = ROOT / "tests/fixtures/baseline-ground-truth-A2.json"
_ZHELIBAO_SHA = "cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a"


def _resolve_truth_apk_a2() -> tuple[Path | None, str]:
    """A2 解析链（与 A 互不复用）：env 显式指定 → 独立缓存目录 glob。
    sha 不符 = 不是真值样本（浙里报 3.0.3，夹具 A2 primary_sample pin）。"""
    candidates: list[Path] = []
    env = os.environ.get("AMPKIT_BASELINE_TRUTH_APK_A2", "").strip()
    if env:
        candidates.append(Path(env).expanduser())
    cache_dir = Path.home() / ".cache/aipk-verify/zhelibao-3.0.3"
    if cache_dir.is_dir():
        candidates.extend(sorted(cache_dir.glob("*.apk")))
    for path in candidates:
        if not path.is_file():
            continue
        digest = _sha256_of(path)
        if digest == _ZHELIBAO_SHA:
            return path, ""
        return None, f"找到 {path.name} 但 sha256 不符浙里报真值样本（{digest[:12]}…）"
    return None, ("浙里报 3.0.3 APK 不在本机（env AMPKIT_BASELINE_TRUTH_APK_A2 "
                  "或 ~/.cache/aipk-verify/zhelibao-3.0.3/）")


_TRUTH_APK_A2, _APK_A2_WHY = _resolve_truth_apk_a2()
_SKIP_WHY_A2 = _APK_A2_WHY or _TOOLS_WHY


@pytest.fixture(scope="module")
def fixture_a2() -> dict:
    return json.loads(FIXTURE_A2.read_text(encoding="utf-8"))


@pytest.fixture(scope="module")
def truth_baseline_run_a2(tmp_path_factory) -> dict:
    """A2 红线全链只跑一次（99.5MB 样本 ≈15-25 分钟），e2e02'/03' 共享 matrix。
    cache_dir=None：rev8 起 3.2.3 正面命中关闭（§6.7 单面即可），不依赖 scan 缓存。"""
    if _SKIP_WHY_A2:
        pytest.skip(_SKIP_WHY_A2)
    from ampkit_static.baseline import run_baseline
    out = tmp_path_factory.mktemp("truth-baseline-a2") / "run"
    run_baseline(_TRUTH_APK_A2, out, cache_dir=None)
    return {
        "out": out,
        "matrix": json.loads((out / "matrix.json").read_text(encoding="utf-8")),
    }


@pytest.mark.skipif(bool(_SKIP_WHY_A2), reason=f"E2E-02' A2 路径 allowed-skip：{_SKIP_WHY_A2}（红线2：发布前人工确认已跑）")
def test_e2e02_a2_truth_ledger_regression(fixture_a2: dict, truth_baseline_run_a2: dict):
    """E2E-02'（rev8 车收口 = M5④）：A2 手写账本 16 条对 scanner **零特判** diff。
    A/A2 双源对各自独立真值一致——单样本过拟合治理的终态指标。"""
    matrix = truth_baseline_run_a2["matrix"]
    assert len(matrix["items"]) == 37
    for row in matrix["items"]:
        assert row["result"] in LEGAL_RESULTS, row["record_id"]
        assert row["tier"] in LEGAL_TIERS, row["record_id"]
    failures = diff_ledger(matrix, fixture_a2)
    assert not failures, (
        "A2 账本 diff 失败（修 scanner 不修夹具——夹具=手写副署账本，改 expected "
        "须重开副署流程，附录 A）:\n" + "\n".join(failures))


@pytest.mark.skipif(bool(_SKIP_WHY_A2), reason=f"E2E-03' A2 路径 allowed-skip：{_SKIP_WHY_A2}")
def test_e2e03_a2_conflict_register_resolutions(truth_baseline_run_a2: dict):
    """E2E-03'：冲突登记册 3⚡ 修复实证 + 3.2.3 方向语义（真值冲突 vs 覆盖缺口
    区分，登记册 §5 口径）+ 3.7.1 保守方向维持（rev6）。"""
    matrix = truth_baseline_run_a2["matrix"]
    items = {i["record_id"]: i for i in matrix["items"]}

    # ⚡3.1.6（过严→漏认真防护）：frida 检测例程命中支撑「安全」（N26 活体实锤）
    assert items["3.1.6"]["result"] == "安全", items["3.1.6"]["result"]
    frida_hits = [h for h in items["3.1.6"]["hits"] if "libtiny_magic" in h["location"]]
    assert frida_hits and "frida" in frida_hits[0]["evidence_ref"], \
        "3.1.6 安全必须由 libtiny_magic.so frida 族命中支撑（豁免共现路径，非 TracerPid）"

    # ⚡3.1.1/3.1.2（过宽→假安全）：窄读形态过滤后鉴权转发排除 → 风险（D-A2-6）
    for iid in ("3.1.1", "3.1.2"):
        assert items[iid]["result"] == "风险", \
            f"{iid} 窄读后仍非风险 = 形态过滤未生效（冲突登记册 ⚡，实得 {items[iid]['result']}）"

    # 3.2.3（W-1 重拍板 2026-09-24）：device 族复合键正面命中 → 风险 + §6.6 归属标注
    r323 = items["3.2.3"]["result"]
    assert r323 == "风险", (
        f"3.2.3 实得 {r323}——方向语义区分（authoring §5）：「未检测」= 面 failed/覆盖缺口"
        f"（指向 B6/E1 挂账，非真值冲突）；「安全」= 真值冲突（W-1 重拍板判据回归，查 R5 清单/合取机制）")
    assert items["3.2.3"]["hits"], "3.2.3 风险必须带合取命中证据（risk_api × sensitive_key 同文件）"
    # §6.6 断言 = 命中未被归属门吃掉（合规矩阵豁免 ownership 门 → verdict 由命中支撑，
    # 默安「DES 全在三方 SDK 被吃成安全」的成因不复现）。具体 ownership 标签不在本断言：
    # ① 生产匹配 caps（per-literal=10/total=5000，归属无关截断、非 §6.6 过滤）下三方 SDK
    #    文件命中潜伏，A2 样本存活命中 = 兄弟包 GPCClientApp（device_id B 域 ref）；
    # ② 标签精度 = B2 挂账（归属前缀表缺 anet/兄弟包：浙里报 app 包 reimburse.client 下
    #    cn.gov.zcy.gpcclient 判 unknown）。此处只锁 ownership 值域合法（标注存在）。
    for h in items["3.2.3"]["hits"]:
        own = h.get("ownership") or ""
        assert own in ("unknown", "first_party") or own.startswith("third_party:"), \
            f"3.2.3 命中 ownership 值域非法：{own!r}（§6.6 标注协议）"

    # 3.7.1 open（rev6 撤层）：失败方向保守——恒缺口声明，绝不误判安全
    assert items["3.7.1"]["result"] in ("未检测", "无法确定"), items["3.7.1"]["result"]
    assert items["3.7.1"]["result"] != "安全"
    assert "rev6" in (items["3.7.1"]["reason"] + items["3.7.1"]["uncovered_note"]), \
        "缺口声明须指明 rev6 撤层（同 A 侧 E2E-03 口径）"
