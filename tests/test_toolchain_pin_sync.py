"""守护：semgrep 安装钉版必须「多处互指认」一致（轴2 纪律③——结构断言，不写死版本号）。

背景（2026-10-28「只提交账单不提交商品」审计轮）：
  semgrep 是最大单项依赖（~250MB 安装后）且**是扫描器本身**——换版即改检测语义。
  审计发现它已在多处钉死 1.171.0：
    * `.github/workflows/ci.yml:53`（且 :35 注明「漂移 = C4 破坏，须在此同步或重 bless」）
    * `scripts/bootstrap_static_m0.sh:17`（dev 侧 venv 引导）
    * `scripts/verify_sbom.py:83`（SBOM 声明）
    * `tests/fixtures/scan-golden-normalized.json`（E2E-09 golden 的 producer.version）
  唯独**生产 `deploy.sh` 裸装**（`pip install --no-cache-dir semgrep`）⇒ 容器可能跑在
  与 golden 不同版本的 semgrep 上。已修；本文件防复发。

  同类事故已发生两次，都是「版本没钉住」：
    * apktool 2.9.3 vs 3.0.2（轴2）——2.9.3 枚举归档内任意 `*.dex`，撞加密 blob
      `assets/A3AEECD8.dex` 整体 abort ⇒ smali 面 failed ⇒ 12/37 项失去负面结论能力
    * starlette 1.8（`requirements-web.txt:9-15` 那段注释是其墓志铭）——pr-gate 红 3 周

  ⚠️ 本守护**不硬编码版本号**：它从各安装点抽取钉版值，要求全仓一致，并要求该值同时
  被 golden 与 SBOM 指认。⇒ 谁想换版本，必须同时改所有安装点 + 重 bless golden + 改
  SBOM，否则这里红。这正是 apktool 那套「三处互指认」的做法。

  同款可扩展到 jadx / apktool（见 `_PINS` 表，本轮按用户授权只覆盖 semgrep）。
"""
from __future__ import annotations

import json
import re
import subprocess
import sys
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
if str(ROOT) not in sys.path:
    sys.path.insert(0, str(ROOT))

#: 会真正执行 `pip install semgrep` 的**活体**站点（validation/** 是冻结证据快照，见下）
INSTALL_SITES = [
    "deploy.sh",                              # 生产容器部署
    ".github/workflows/ci.yml",               # CI（golden 的 bless 环境）
    "scripts/bootstrap_static_m0.sh",         # dev 侧 venv 引导
]

#: 冻结的历史证据快照——里面的 deploy.sh 副本保留**当时**的裸装形态，是证据不是活体，
#: 严禁「顺手修正」（改它等于篡改 2026-09 三次验证的复现现场）。
FROZEN_PREFIXES = ("validation/",)

#: 冻结区里保留裸装形态的 deploy.sh 精确清单（2026-10-28 实测 8 份）。
#: ⚠️ 用精确清单而非「至少有一份」——后者是钝刀：8 份里改掉 1 份仍非空，守护空转
#: （本清单就是被 work/probe_pin_guards.py 的注入实验证伪后才收紧的）。
FROZEN_BARE_DEPLOY_SH = [
    "validation/platform-ingress-config-20260903/modified-tree/deploy.sh",
    "validation/platform-ingress-config-20260903/original-tree/deploy.sh",
    "validation/platform-ingress-config-20260903/rollback-copy/deploy.sh",
    "validation/web-console-ui-20260902/modified-tree/deploy.sh",
    "validation/web-console-ui-20260902/original-tree/deploy.sh",
    "validation/web-console-ui-20260902/rollback-copy/deploy.sh",
    "validation/web-upload-fix-20260901/original/aipk-deploy/deploy.sh",
    "validation/web-upload-fix-20260901/original/deploy.sh",
]

#: 版本指认方（不是安装点，但必须与钉版一致）
ATTESTORS = [
    "scripts/verify_sbom.py",                          # SBOM 声明
    "tests/fixtures/scan-golden-normalized.json",      # E2E-09 golden producer.version
]

_PIN_RE = re.compile(r"semgrep==([0-9][0-9A-Za-z.\-]*)")
_PIP_RE = re.compile(r"\b(?:pip|pip3|uv)\b")


def _is_bare_install(line: str) -> bool:
    """该行是否「用 pip/uv 装 semgrep 却没钉版」。

    刻意不用一条花哨正则：负向前瞻容易锚错位置（对已钉版的行误报），
    逐条判断更可读也更难写错。
    """
    low = line.lower()
    if "install" not in low or "semgrep" not in low:
        return False
    if not _PIP_RE.search(low):
        return False
    return "semgrep==" not in line


def _bare_lines(text: str) -> list[str]:
    return [f"{i}: {ln.strip()}" for i, ln in enumerate(text.splitlines(), 1)
            if _is_bare_install(ln)]


def _read(rel: str) -> str:
    p = ROOT / rel
    assert p.is_file(), f"站点文件不存在：{rel}"
    return p.read_text(encoding="utf-8")


def _pins(rel: str) -> list[str]:
    return _PIN_RE.findall(_read(rel))


# ─────────────────────── 1) 不许裸装 ───────────────────────

@pytest.mark.parametrize("rel", INSTALL_SITES)
def test_no_unpinned_semgrep_install(rel: str):
    """活体站点里不得出现「install … semgrep」而无 `==` 钉版的行。"""
    offenders = _bare_lines(_read(rel))
    assert not offenders, (
        "semgrep 裸装（版本未钉）——换版即改检测语义，且会与 golden 漂移：\n  "
        + "\n  ".join(f"{rel}:{o}" for o in offenders)
    )


@pytest.mark.parametrize("rel", INSTALL_SITES)
def test_site_actually_pins_a_version(rel: str):
    """每个活体站点都必须真的写出钉版值（防止「删掉安装行」绕过上一条守护）。"""
    pins = _pins(rel)
    assert pins, f"{rel} 里没有 semgrep==<版本> 形式的钉版"


# ─────────────────── 2) 全仓钉版必须一致 ───────────────────

def test_all_install_sites_agree():
    """三处安装点必须钉同一个版本（单一事实源靠一致性锁，而非靠某个文件）。"""
    per_site = {rel: sorted(set(_pins(rel))) for rel in INSTALL_SITES}
    distinct = {tuple(v) for v in per_site.values() if v}
    assert len(distinct) == 1, (
        f"semgrep 钉版在各站点不一致（会导致 dev/CI/生产跑不同扫描器）：\n  "
        + "\n  ".join(f"{k} = {v}" for k, v in per_site.items())
    )


def _consensus() -> str:
    versions = {v for rel in INSTALL_SITES for v in _pins(rel)}
    assert len(versions) == 1, f"无法取得共识版本：{sorted(versions)}"
    return versions.pop()


# ─────────────── 3) 钉版必须被 golden 与 SBOM 指认 ───────────────

@pytest.mark.parametrize("rel", ATTESTORS)
def test_pin_attested_by(rel: str):
    """钉版值必须同时出现在 SBOM 与 golden 里——否则「装了 A、祝圣的是 B」。"""
    ver = _consensus()
    assert ver in _read(rel), (
        f"{rel} 未指认当前钉版 semgrep=={ver}；"
        f"换版必须同步该文件（并重 bless golden，见 ci.yml:35 的 C4 纪律）"
    )


def test_consensus_version_shape():
    """钉版必须是完整三段式，禁止 >=/~/latest 这类漂移形态混进来。"""
    ver = _consensus()
    assert re.fullmatch(r"\d+\.\d+\.\d+", ver), f"钉版形态可疑：{ver!r}"


# ─────────────── 4) 冻结快照的排除必须是自觉的 ───────────────

def _tracked_deploy_sh() -> list[str]:
    """git 跟踪的所有 deploy.sh（用 ls-files 而非 rglob——后者会白走 250MB 的 venv）。"""
    out = subprocess.run(
        ["git", "-C", str(ROOT), "ls-files", "-z", "--", "deploy.sh", "*/deploy.sh"],
        capture_output=True, text=True, check=True).stdout
    return sorted(r for r in out.split("\0") if r)


def _bare_deploy_sh() -> list[str]:
    return [rel for rel in _tracked_deploy_sh()
            if _bare_lines((ROOT / rel).read_text(encoding="utf-8", errors="replace"))]


def test_install_sites_are_not_in_frozen_zone():
    """排除前缀只能命中 validation/**；活体站点绝不能落进去（否则守护形同虚设）。"""
    for rel in INSTALL_SITES:
        assert not rel.startswith(FROZEN_PREFIXES), f"{rel} 被误列为冻结快照"


def test_no_bare_semgrep_install_outside_frozen_zone():
    """冻结区之外不得有任何裸装 semgrep 的 deploy.sh（活体必须全部钉版）。"""
    outside = [r for r in _bare_deploy_sh() if not r.startswith(FROZEN_PREFIXES)]
    assert not outside, f"冻结区之外仍有裸装 semgrep 的 deploy.sh：{outside}"


def test_frozen_bare_copies_match_exact_list():
    """精确清单比对：任何一份冻结副本被「修正」或消失都变红。

    这是防篡改绊线——回头改历史证据（把 2026-09 快照里的裸装补成钉版）会让复现现场
    失真：那时容器跑的确实是不钉版的 semgrep，这正是本次要修的缺陷本身。
    """
    actual = [r for r in _bare_deploy_sh() if r.startswith(FROZEN_PREFIXES)]
    expected = sorted(FROZEN_BARE_DEPLOY_SH)
    assert actual == expected, (
        "冻结证据快照的裸装形态变了。若不是有意的（新增/清理验证快照 ⇒ 请同步更新 "
        "FROZEN_BARE_DEPLOY_SH），就是有人回头「修正」了历史现场：\n"
        f"  被改/消失: {sorted(set(expected) - set(actual))}\n"
        f"  新增:      {sorted(set(actual) - set(expected))}"
    )


# ─────────────────────── 5) 发布通路不能断 ───────────────────────

def test_deploy_sh_syntax_ok():
    """改过 deploy.sh 必须仍通过 shell 语法检查（部署通路不能断）。"""
    r = subprocess.run(["bash", "-n", str(ROOT / "deploy.sh")],
                       capture_output=True, text=True)
    assert r.returncode == 0, r.stderr


def test_requirements_header_no_longer_contradicts_deploy():
    """requirements-web.txt 头注不得再声称「扫描引擎 not pip-installed」。

    那句与同文件 :13 的 `semgrep==1.171.0→mcp` 传递耦合说明、以及 deploy.sh 的 pip 安装
    自相矛盾；误导会让人以为改 semgrep 版本与本文件无关。
    """
    text = _read("requirements-web.txt")
    assert "not pip-installed" not in text
    assert "semgrep==" in text, "头注应指明 semgrep 的钉版供给方式在别处"


# ─────────── 6) jadx 钉版同款互指认（2026-10-28 结构治理轮扩展） ───────────
#
# 背景：deploy.sh 曾下载 jadx **1.5.0**，而 CI/golden 钉 **1.5.5**——apktool
# 2.9.3 同款的轴2 漂移（jadx 是反编译器，换版即改 semgrep 锚点看到的内容）。
# 已修；本节按 §1-3 同款「多处互指认」结构防复发（不硬编码版本号）。
# 只匹配真实路径/URL 形态（jadx-<ver> / jadx/<ver>），不匹配散文注释——
# 注释落后不构成漂移，可执行串落后才构成。

JADX_INSTALL_SITES = [
    "deploy.sh",                           # 生产容器部署（在线下载路径）
    ".github/workflows/ci.yml",            # CI（golden 的 bless 环境）
]

_JADX_VER_RE = re.compile(r"jadx[-/](\d+\.\d+\.\d+)")


def _jadx_pins(rel: str) -> list[str]:
    """抽取**可执行串**里的 jadx 版本；跳过 # 注释行——散文落后不构成漂移，
    且历史说明注释会合法引用旧版本号（deploy.sh 的修复注释即引用了 1.5.0）。"""
    versions = set()
    for line in _read(rel).splitlines():
        if line.lstrip().startswith("#"):
            continue
        versions.update(_JADX_VER_RE.findall(line))
    return sorted(versions)


@pytest.mark.parametrize("rel", JADX_INSTALL_SITES)
def test_jadx_site_pins_single_version(rel: str):
    """每个站点只允许出现一个 jadx 版本（URL 与解包路径不许各说各话）。"""
    pins = _jadx_pins(rel)
    assert len(pins) == 1, f"{rel} 出现多个/零个 jadx 版本形态：{pins}"


def test_jadx_install_sites_agree():
    per_site = {rel: _jadx_pins(rel) for rel in JADX_INSTALL_SITES}
    distinct = {tuple(v) for v in per_site.values()}
    assert len(distinct) == 1, (
        f"jadx 钉版在各站点不一致（容器与 golden bless 环境跑不同反编译器）：\n  "
        + "\n  ".join(f"{k} = {v}" for k, v in per_site.items())
    )


def _golden_jadx_version() -> str:
    g = json.loads(_read("tests/fixtures/scan-golden-normalized.json"))
    versions = {
        str((s.get("producer") or {}).get("version"))
        for s in g["run.json"]["stages"]
        if s.get("stage") == "jadx"
    }
    assert len(versions) == 1, f"golden 无法唯一指认 jadx 版本：{sorted(versions)}"
    return versions.pop()


def test_jadx_pin_attested_by_golden():
    """钉版必须与 golden 的 jadx producer.version 一致——否则「装了 A、祝圣的是 B」。"""
    consensus = _jadx_pins(JADX_INSTALL_SITES[0])[0]
    golden = _golden_jadx_version()
    assert consensus == golden, (
        f"jadx 钉版 {consensus} 未被 golden 指认（golden = {golden}）；"
        f"换版必须同步所有安装点并重 bless golden（C4 纪律）"
    )
