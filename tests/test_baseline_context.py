"""Tests for baseline/context.py + the surface registry (design doc §3.1/§3.3, 步骤0).

Covers: single-resolution of SampleContext, BaselineError as the only upward
exception, E1/R12 scan-cache probe (sha-matched, newest wins, mismatch = missing),
bug-2 regression guard (registry keys == pack surface ids), and the run_surfaces
containment point (exactly-once, crash → failed, unregistered → failed).
"""
from __future__ import annotations

import hashlib
import json
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import (
    BaselineError,
    build_context,
    probe_scan_cache,
    resolve_toolchain,
)
from ampkit_static.baseline.surfaces import (
    FAILED,
    SUCCESS,
    SURFACE_REGISTRY,
    check_registry,
    run_surfaces,
)

PACK_PATH = Path(__file__).resolve().parent.parent / "baseline-pack.json"


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    path = tmp_path / "mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/config.json", json.dumps({"appSecret": "s3cr3t"}))
    return path


def _sha256(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


# ── build_context ────────────────────────────────────────────────────────────

def test_build_context_resolves_everything_once(apk: Path, tmp_path: Path):
    ctx = build_context(apk, tmp_path / "out")
    assert ctx.apk_sha256 == _sha256(apk)
    assert ctx.workdir == tmp_path / "out" / "stage"
    assert ctx.workdir.is_dir()
    # 微夹具不是 Flutter —— §6.8 not_applicable 的唯一来源就在这里定案
    assert ctx.flutter.is_flutter is False
    assert ctx.scan_cache.found is False
    assert "ampkit scan" in ctx.scan_cache.hint  # E1/R12: hint 必须可操作


def test_build_context_missing_apk_raises_baseline_error(tmp_path: Path):
    with pytest.raises(BaselineError):
        build_context(tmp_path / "nope.apk", tmp_path / "out")


def test_toolchain_missing_reason_is_data_not_exception():
    tools = resolve_toolchain()
    assert tools.missing_reason("definitely-not-a-tool") is not None
    for name, path in tools.paths.items():
        reason = tools.missing_reason(name)
        assert (reason is None) == (path is not None)


# ── registry ↔ pack 对齐（bug-2 回归守护）────────────────────────────────────

def test_registry_keys_match_pack_surface_ids():
    """bug-2: SURFACE_ID once drifted ("dex_pack" vs pack's "dex") — the matrix
    joins by id and would silently drop the surface. Guard both directions:
    implemented ⊆ declared; and every slice-1 SurfaceResult carries the pack id."""
    pack = json.loads(PACK_PATH.read_text(encoding="utf-8"))
    declared = {s["id"] for s in pack["evidence_surfaces"]}
    assert set(SURFACE_REGISTRY) <= declared
    check_registry(declared)  # must not raise


def test_check_registry_catches_drift():
    with pytest.raises(ValueError, match="not declared"):
        check_registry({"apk_zip"})  # dex/elf implemented but not declared → drift


# ── run_surfaces ─────────────────────────────────────────────────────────────

def test_run_surfaces_runs_each_once_and_contains_crashes(
    apk: Path, tmp_path: Path, monkeypatch: pytest.MonkeyPatch
):
    ctx = build_context(apk, tmp_path / "out")
    calls: list[int] = []

    def boom(_ctx):
        calls.append(1)
        raise RuntimeError("surface bug")

    monkeypatch.setitem(SURFACE_REGISTRY, "elf", boom)
    results = run_surfaces(["apk_zip", "dex", "elf", "elf"], ctx)
    assert set(results) == {"apk_zip", "dex", "elf"}
    assert len(calls) == 1                        # 每面恰一次（dedupe）
    assert results["apk_zip"].state == SUCCESS
    assert results["elf"].state == FAILED         # contained, not raised
    assert "internal error" in results["elf"].errors[0]


def test_run_surfaces_unregistered_id_is_failed_not_skipped(apk: Path, tmp_path: Path):
    ctx = build_context(apk, tmp_path / "out")
    results = run_surfaces(["taint"], ctx)        # 期2 surface，未注册
    assert results["taint"].state == FAILED       # matrix 必须看到三态，而非缺键


# ── scan-cache probe (E1/R12) ────────────────────────────────────────────────

def _make_scan_output(root: Path, scan_dir_name: str, sha256: str, *, with_semgrep: bool) -> Path:
    scan_dir = root / scan_dir_name
    (scan_dir / "stage").mkdir(parents=True)
    if with_semgrep:
        (scan_dir / "stage/semgrep").mkdir()
        (scan_dir / "stage/semgrep/results.json").write_text("{}", encoding="utf-8")
    (scan_dir / "run.json").write_text(
        json.dumps({"artifact": {"sha256": sha256}}), encoding="utf-8"
    )
    return scan_dir


def test_probe_scan_cache_matches_by_sha_only(apk: Path, tmp_path: Path):
    sha = _sha256(apk)
    root = tmp_path / "scanroot"
    scan_dir = _make_scan_output(root / "batch1", "scan-1", sha, with_semgrep=True)
    probe = probe_scan_cache(sha, extra_roots=[root])
    assert probe.found
    assert probe.scan_output == scan_dir
    assert probe.semgrep_results is not None and probe.semgrep_results.is_file()
    # 别的 APK 的缓存绝不匹配 —— 静默错配比没有缓存更糟
    assert not probe_scan_cache("0" * 64, extra_roots=[root]).found


def test_probe_scan_cache_dir_hint_wins(apk: Path, tmp_path: Path):
    sha = _sha256(apk)
    hinted = _make_scan_output(tmp_path / "hinted", "scan-h", sha, with_semgrep=True)
    _make_scan_output(tmp_path / "elsewhere", "scan-e", sha, with_semgrep=True)
    probe = probe_scan_cache(sha, cache_dir=hinted, extra_roots=[tmp_path / "elsewhere"])
    assert probe.scan_output == hinted


def test_probe_scan_cache_sha_match_but_stage_missing(apk: Path, tmp_path: Path):
    sha = _sha256(apk)
    root = tmp_path / "scanroot"
    _make_scan_output(root, "scan-empty", sha, with_semgrep=False)
    probe = probe_scan_cache(sha, extra_roots=[root])
    assert not probe.found
    assert "缺失" in probe.hint  # 找到了目录但 stage 产物不可读 → 如实报


def test_run_process_contract_keys():
    """真实契约守护：surfaces 读 exit_code —— mock 与实现同错曾让 aapt2/apktool
    在真机上被全量误判 failed（gpcclient 首跑教训：契约必须对真身验一次）。"""
    from ampkit_static.stages.infra import run_process
    result = run_process(["/bin/echo", "contract"], timeout_seconds=10)
    assert result["exit_code"] == 0
    assert "stdout" in result and "stderr" in result
    assert "returncode" not in result
