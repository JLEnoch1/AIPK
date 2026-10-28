"""DEC-031 守护 — AppShark 引擎移除后 stages/ifds.py 的降级契约。

背景（2026-10-28 结构治理轮）：
  * DEC-031 拍板「AppShark 彻底删除；--enable-ifds 不再走 AppShark」，但部署级
    移除后代码级 finder 仍会解析 APPSHARK_HOME/.tools/appshark——任何带 jar 的
    机器上 run_appshark 会深入执行体，并在 tempfile.mkdtemp 处 NameError 崩溃
    （模块从未 import tempfile）。
  * 本轮把 find_appshark() 改为恒 None（引擎级移除），run_appshark 走既有
    "unavailable" 降级分支 = 生产容器自 DEC-031 部署以来的行为，零新增路径。
  * run_appshark/appshark_paths/appshark_rule_processed/find_appshark 四个符号
    被 pipeline.py:259（IT-11 只读保护）按名导入，摘除属 Stage C（需 golden
    重 bless + pipeline.py 豁免审查），本守护同时钉住符号存在性。

守护断言：
  1. find_appshark() 恒 (None,None,None,None)，即使 APPSHARK_HOME 指向带
     jar 的假 home（防「恢复解析」回退）。
  2. run_appshark(selected=True) 降级为 status=unavailable / paths=[]，
     不抛异常、无文件系统副作用（stage_dir 不被创建）。
  3. run_appshark(selected=False) 保持 skipped 语义。
  4. 模块已 import tempfile（NameError 回归钉）+ pipeline 依赖的四符号可导入。
"""
from __future__ import annotations

from ampkit_static.stages import ifds


def test_find_appshark_returns_none_even_with_populated_home(tmp_path, monkeypatch):
    """APPSHARK_HOME 指向结构完整的假引擎目录也必须解析为 None（DEC-031）。"""
    fake_home = tmp_path / "appshark"
    (fake_home / "build" / "libs").mkdir(parents=True)
    (fake_home / "build" / "libs" / "AppShark-0.1.2-all.jar").write_bytes(b"fake")
    (fake_home / "config" / "tools" / "platforms").mkdir(parents=True)
    monkeypatch.setenv("APPSHARK_HOME", str(fake_home))
    monkeypatch.setenv("APPSHARK_JAVA", "/usr/bin/java")
    assert ifds.find_appshark() == (None, None, None, None)


def test_run_appshark_degrades_to_unavailable(tmp_path):
    """selected=True 在引擎移除后必须走 unavailable 降级分支，且无副作用。"""
    stage_dir = tmp_path / "stage" / "appshark"
    apk = tmp_path / "dummy.apk"  # 不需要存在——降级分支不读 apk
    stage, paths = ifds.run_appshark(
        apk=apk,
        artifact_sha="0" * 64,
        expected_package=None,
        stage_dir=stage_dir,
        cache_dir=tmp_path / "cache",
        use_cache=False,
        selected=True,
        timeout_seconds=1,
        inject_fault=None,
    )
    assert stage["stage"] == "appshark"
    assert stage["status"] == "unavailable"
    assert stage["coverage"] == "incomplete"
    assert stage["producer"]["name"] == "AppShark"
    assert stage["producer"]["commit"] == ifds.APPSHARK_COMMIT
    assert paths == []
    assert not stage_dir.exists(), "降级分支不应创建 stage_dir（零副作用）"


def test_run_appshark_unselected_skips(tmp_path):
    stage, paths = ifds.run_appshark(
        apk=tmp_path / "dummy.apk",
        artifact_sha="0" * 64,
        expected_package=None,
        stage_dir=tmp_path / "stage",
        cache_dir=tmp_path / "cache",
        use_cache=True,
        selected=False,
        timeout_seconds=1,
        inject_fault=None,
    )
    assert stage["status"] == "skipped"
    assert stage["coverage"] == "not_applicable"
    assert paths == []


def test_pipeline_contract_symbols_and_tempfile_regression():
    """pipeline.py:259 按名导入的四个符号必须存在；tempfile 必须已导入。

    tempfile 断言钉的是历史 bug：执行体两处 tempfile.mkdtemp 而模块从未
    import tempfile——Stage C 摘除执行体前该 NameError 地雷必须保持排除。
    """
    from ampkit_static.stages.ifds import (  # noqa: F401
        find_appshark,
        appshark_paths,
        appshark_rule_processed,
        run_appshark,
    )
    import tempfile as _tempfile

    assert ifds.tempfile is _tempfile
