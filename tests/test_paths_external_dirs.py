"""守护：缓存根与发布产物目录可外置，且**未设 env 时行为逐字节不变**（零变化红线）。

背景（2026-10-28 目录结构规范轮，Tier 2）：
  结构规范 = 代码与配置留在项目内，大文件与缓存可外置。本轮给两处加了 env 外置口：
    * `$AMPKIT_CACHE_ROOT` → `stages/infra.cache_root()`（默认仍 `<repo>/.ampkit-cache`）
    * `$AMPKIT_DIST_DIR`   → `pack.sh` 的 `DIST_DIR`（默认仍 `dist`）
  命名与既有惯例对齐：`cli._output_root()` 早有 `$AMPKIT_OUTPUT_ROOT`（扫描产物默认
  已外置到 `~/.ampkit/out`），`AMPKIT_DATA_DIR` 同理。

  ⚠️ 默认值刻意**不**改成仓外：部署树 `find_jadx()`(DEC-032)、`docker-compose.yml`
  的 `./.ampkit-cache:/app/.ampkit-cache` 挂载、`tests/test_llm_real.py:45` 都按仓内
  路径解析；改默认值 = 非零行为变化，属发布轮。

  本文件同时钉死「不外置时零变化」：test_default_* 与 test_*_negative_control。
"""
from __future__ import annotations

import json
import os
import subprocess
import sys
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
if str(ROOT) not in sys.path:
    sys.path.insert(0, str(ROOT))

from ampkit_static.stages.infra import (  # noqa: E402
    CACHE_DIR_NAME,
    CACHE_ENV,
    cache_root,
    externalized_cache_root,
)

PACK_SH = ROOT / "pack.sh"


# ───────────────────────── cache_root：默认值不变 ─────────────────────────

def test_cache_env_name_follows_output_root_convention():
    """命名必须与 $AMPKIT_OUTPUT_ROOT 同形（项目 env 惯例，勿随手改名）。"""
    assert CACHE_ENV == "AMPKIT_CACHE_ROOT"
    assert CACHE_DIR_NAME == ".ampkit-cache"


def test_default_cache_root_is_repo_local(monkeypatch: pytest.MonkeyPatch):
    """未设 env → 必须仍是 `<repo>/.ampkit-cache`（部署树/compose 挂载/既有测试依赖）。"""
    monkeypatch.delenv(CACHE_ENV, raising=False)
    assert cache_root() == (ROOT / CACHE_DIR_NAME).resolve()


def test_externalized_root_is_none_by_default(monkeypatch: pytest.MonkeyPatch):
    """保守助手：未设 env 返回 None ⇒ 调用方可保持自己原有的解析规则（产物零变化）。"""
    monkeypatch.delenv(CACHE_ENV, raising=False)
    assert externalized_cache_root() is None


def test_env_override_relocates_cache_root(monkeypatch: pytest.MonkeyPatch, tmp_path: Path):
    target = tmp_path / "elsewhere" / "cache"
    monkeypatch.setenv(CACHE_ENV, str(target))
    assert cache_root() == target.resolve()
    assert externalized_cache_root() == target.resolve()


def test_env_override_expands_user(monkeypatch: pytest.MonkeyPatch, tmp_path: Path):
    """`~` 必须展开（与 cli._output_root() 的 expanduser 行为一致）。"""
    monkeypatch.setenv("HOME", str(tmp_path))
    monkeypatch.setenv(CACHE_ENV, "~/.cache/ampkit")
    assert cache_root() == (tmp_path / ".cache/ampkit").resolve()


def test_env_override_is_read_at_call_time_not_import_time(monkeypatch: pytest.MonkeyPatch,
                                                            tmp_path: Path):
    """必须每次调用读 env —— 否则测试/长驻进程里改 env 不生效（webapp 是长驻进程）。"""
    monkeypatch.delenv(CACHE_ENV, raising=False)
    before = cache_root()
    monkeypatch.setenv(CACHE_ENV, str(tmp_path / "late"))
    assert cache_root() != before
    assert cache_root() == (tmp_path / "late").resolve()


# ─────────────── 端到端接线：baseline 老轨确实跟着 env 走 ───────────────

def _make_scan_dir_with_cache_key(base: Path, key: str) -> Path:
    scan_dir = base / "scan-out"
    (scan_dir / "stage/jadx").mkdir(parents=True)
    (scan_dir / "stage/jadx/completion.json").write_text(
        json.dumps({"cache": {"key": key}}), encoding="utf-8")
    return scan_dir


def test_jadx_sources_follows_env_cache_root(monkeypatch: pytest.MonkeyPatch, tmp_path: Path):
    """设了 env → `_jadx_sources()` 必须到外置缓存里找 sources（证明接线真的通）。"""
    from ampkit_static.baseline import context as ctx

    key = "deadbeefcafe"
    scan_dir = _make_scan_dir_with_cache_key(tmp_path, key)
    ext = tmp_path / "ext-cache"
    (ext / "jadx" / key / "sources").mkdir(parents=True)

    monkeypatch.setenv(CACHE_ENV, str(ext))
    got = ctx._jadx_sources(scan_dir)
    assert got == (ext / "jadx" / key / "sources").resolve()


def test_jadx_sources_negative_control_without_env(monkeypatch: pytest.MonkeyPatch,
                                                   tmp_path: Path):
    """负向对照：未设 env 时**不得**解析到仓外那份缓存 ⇒ 默认行为与改前一致。"""
    from ampkit_static.baseline import context as ctx

    key = "deadbeefcafe"
    scan_dir = _make_scan_dir_with_cache_key(tmp_path, key)
    ext = tmp_path / "ext-cache"
    (ext / "jadx" / key / "sources").mkdir(parents=True)

    monkeypatch.delenv(CACHE_ENV, raising=False)
    assert ctx._jadx_sources(scan_dir) is None   # 仓内无此 key，且 stage/jadx/sources 不存在


# ─────────── 结构守护：调用点不得再硬编码仓内缓存路径 ───────────

#: 必须改用 cache_root() 的产品/工具站点
HELPER_CALLERS = [
    "ampkit_static/cli.py",
    "ampkit_static/pipeline.py",
    "ampkit_static/baseline/context.py",
    "tools/baseline_collect.py",
    "scripts/recover_scan.py",
]


@pytest.mark.parametrize("rel", HELPER_CALLERS)
def test_site_resolves_cache_via_helper(rel: str):
    text = (ROOT / rel).read_text(encoding="utf-8")
    assert "cache_root()" in text, f"{rel} 未改用 cache_root()"
    for bad in ('ROOT / ".ampkit-cache"', 'root / ".ampkit-cache"',
                'ROOT / ".ampkit-cache/jadx"'):
        assert bad not in text, f"{rel} 仍硬编码缓存路径：{bad}"


def test_render_script_uses_conservative_helper_only():
    """报告渲染脚本必须用 externalized_cache_root()（仅显式外置时改解析）。

    若它改用无条件的 cache_root()，仓外 bundle（默认输出已在 ~/.ampkit/out）的
    报告会突然多出源码内联 = 产物非零变化，本轮不授权。
    """
    text = (ROOT / "scripts/render_static_html_report.py").read_text(encoding="utf-8")
    assert "externalized_cache_root" in text
    assert "cache_root()" not in text.replace("externalized_cache_root()", "")


def test_no_hardcoded_cache_literal_left_in_package():
    """包内不得再有以路径拼接形式出现的 ".ampkit-cache" 字面量（定义处 infra.py 除外）。"""
    offenders = []
    for py in (ROOT / "ampkit_static").rglob("*.py"):
        if py.name == "infra.py":
            continue
        for i, line in enumerate(py.read_text(encoding="utf-8").splitlines(), 1):
            if '".ampkit-cache' in line and "/" in line.split('".ampkit-cache')[-1][:3]:
                offenders.append(f"{py.relative_to(ROOT)}:{i}")
    assert not offenders, f"仍硬编码缓存路径拼接：{offenders}"


# ───────────────────── pack.sh 的 $AMPKIT_DIST_DIR ─────────────────────

def _dist_dir_line() -> str:
    lines = [ln for ln in PACK_SH.read_text(encoding="utf-8").splitlines()
             if ln.startswith("DIST_DIR=")]
    assert len(lines) == 1, f"pack.sh 里 DIST_DIR 赋值应恰有 1 处，实到 {lines}"
    return lines[0]


def test_pack_sh_dist_dir_assignment_shape():
    assert _dist_dir_line() == 'DIST_DIR="${AMPKIT_DIST_DIR:-dist}"'


def _eval_dist_dir(env_extra: dict[str, str] | None = None) -> str:
    """把 pack.sh 里那行赋值抽出来在 sh 里真跑一遍（测的是脚本本身，不是我的想象）。"""
    env = dict(os.environ)
    env.pop("AMPKIT_DIST_DIR", None)      # 基线：先确保环境里没有它
    env.update(env_extra or {})
    r = subprocess.run(
        ["sh", "-c", f'{_dist_dir_line()}; printf %s "$DIST_DIR"'],
        capture_output=True, text=True, env=env, check=True)
    return r.stdout


def test_pack_sh_dist_dir_default_is_dist():
    assert _eval_dist_dir() == "dist"


def test_pack_sh_dist_dir_env_override(tmp_path: Path):
    target = str(tmp_path / "release-out")
    assert _eval_dist_dir({"AMPKIT_DIST_DIR": target}) == target


def test_pack_sh_syntax_ok():
    """改过 pack.sh 必须仍能通过 shell 语法检查（发布通路不能断）。"""
    r = subprocess.run(["bash", "-n", str(PACK_SH)], capture_output=True, text=True)
    assert r.returncode == 0, r.stderr


def test_pack_sh_documents_both_env_vars():
    """约定段必须写明外置口，否则下一个人不知道有这功能（文档即接口）。"""
    text = PACK_SH.read_text(encoding="utf-8")
    assert "AMPKIT_DIST_DIR" in text
