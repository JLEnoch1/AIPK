"""守护：大 blob 体积门（scripts/gate_blob_size.sh）真的能拦、且接线不漂。

对应契约：**被跟踪文件不得 > 10 MiB**——依赖实体是「商品」，仓库只提交「账单」。
成因见 gate_blob_size.sh 头注（.git 1.4GB 中 ~960MB 是历史混入的 >10MB 死 blob；
`git rm --cached` 只停止跟踪、blob 永久留存 ⇒ 防线必须前移到「拒入」）。

⚠️ 反向注入的方式是**把阈值降到 1 字节**（BLOB_SIZE_LIMIT_BYTES=1），而不是造一个
   >10MB 的文件 `git add` 进索引：本仓常有并发会话在同一工作树提交，动 index 会让
   它把探针文件一起提交进去。降阈值同样能证明「检测逻辑非空转 + 会点名肇事文件」，
   而「扫的是索引而非 HEAD」由 test_gate_scans_index_so_staged_files_are_caught 单独钉。
"""
from __future__ import annotations

import os
import re
import subprocess
import sys
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
GATE = ROOT / "scripts/gate_blob_size.sh"
PR_GATE = ROOT / "scripts/pr_gate.sh"
CI_YML = ROOT / ".github/workflows/ci.yml"

TEN_MIB = 10 * 1024 * 1024


def _gate_text() -> str:
    return GATE.read_text(encoding="utf-8")


def _run_gate(limit: int | None = None) -> subprocess.CompletedProcess:
    env = dict(os.environ)
    if limit is not None:
        env["BLOB_SIZE_LIMIT_BYTES"] = str(limit)
    else:
        env.pop("BLOB_SIZE_LIMIT_BYTES", None)
    return subprocess.run(["bash", str(GATE)], capture_output=True, text=True,
                          cwd=str(ROOT), env=env)


def _tracked() -> list[Path]:
    out = subprocess.run(["git", "-C", str(ROOT), "ls-files", "-z"],
                         capture_output=True, text=True, check=True).stdout
    return [ROOT / r for r in out.split("\0") if r]


# ─────────────────────── 1) 脚本本体 ───────────────────────

def test_gate_exists_and_syntax_ok():
    """发布/门禁通路脚本必须通过 shell 语法检查。"""
    assert GATE.is_file(), f"缺 {GATE}"
    r = subprocess.run(["bash", "-n", str(GATE)], capture_output=True, text=True)
    assert r.returncode == 0, r.stderr


def test_default_threshold_is_10_mib():
    """默认阈值 = 10 MiB = 10485760 B（不是 10 MB；本项目对 MB/MiB 口径有过教训）。"""
    m = re.search(r'LIMIT_BYTES="\$\{BLOB_SIZE_LIMIT_BYTES:-(\d+)\}"', _gate_text())
    assert m, "找不到 LIMIT_BYTES 默认值（脚本结构变了？请同步本守护）"
    assert int(m.group(1)) == TEN_MIB, f"默认阈值应为 {TEN_MIB}，实到 {m.group(1)}"


def test_allowlist_is_deliberately_empty():
    """白名单必须为空——B1 apk（6.24MiB）在阈值之下，不需要豁免。

    把它列进白名单等于允许它将来无上限膨胀而门不响。夹具若真要变大，应走
    「外置 + 账单 + sha256 pin」，而不是放宽门。
    """
    m = re.search(r"^ALLOWLIST=\(\n(.*?)^\)", _gate_text(), re.S | re.M)
    assert m, "找不到 ALLOWLIST 定义（脚本结构变了？请同步本守护）"
    entries = [ln.strip() for ln in m.group(1).splitlines()
               if ln.strip() and not ln.strip().startswith("#")]
    assert entries == [], f"白名单应刻意留空，实到：{entries}"


def test_gate_scans_index_so_staged_files_are_caught():
    """扫描口径必须是 `git ls-files`（索引）而非 `git ls-tree HEAD`。

    差别在于：`git add` 了但还没 commit 的大文件，索引口径能当场拦下，HEAD 口径要
    等它进了提交才看得见——防线就从「入库前」退到「入库后」。

    ⚠️ 只检查**可执行行**（剥掉注释）：脚本头注里为了说明口径，正当提到了
    「不是 git ls-tree HEAD」，不剥注释会让这条断言被自己的解释文字打红。
    """
    code = "\n".join(ln for ln in _gate_text().splitlines()
                     if not ln.lstrip().startswith("#"))
    assert "git ls-files" in code, "应扫索引（git ls-files）"
    assert "git ls-tree" not in code, "不应改用 git ls-tree（会漏掉已 add 未 commit 的文件）"


# ─────────────────── 2) 正向：当前必须绿 ───────────────────

def test_gate_green_at_default_threshold():
    r = _run_gate()
    assert r.returncode == 0, f"体积门在默认阈值下应绿：\n{r.stdout}\n{r.stderr}"
    assert "ok:" in r.stdout


def test_gate_actually_scanned_the_tree():
    """防空转：必须真的扫到了本仓的被跟踪文件（不是 0 个文件所以「绿」）。"""
    r = _run_gate()
    m = re.search(r"被跟踪文件 (\d+) 个", r.stdout)
    assert m, f"输出里没有文件计数：\n{r.stdout}"
    assert int(m.group(1)) > 500, f"只扫到 {m.group(1)} 个文件，疑似扫描范围失效"


def test_largest_tracked_file_is_the_b1_fixture_and_under_threshold():
    """钉住「10MiB 阈值零误伤」这个事实本身。

    当前最大被跟踪文件 = B1-flutter-clean.apk 6,539,046 B（6.24 MiB），是 .gitignore:54
    显式白名单入库的 Flutter AOT 夹具（CI 不可现场再生）。若这条断言红了，说明有人
    入库了更大的文件 ⇒ 体积门会拦它，且 gate_blob_size.sh 头注与
    docs/porting-manifest.md §1 的「零误伤」结论需要同步更新。
    """
    sizes = [(p.stat().st_size, p.relative_to(ROOT).as_posix())
             for p in _tracked() if p.is_file()]
    assert sizes, "没有被跟踪文件？"
    biggest, path = max(sizes)
    assert path == "tests/fixtures/synthetic/B1-flutter-clean.apk", (
        f"最大被跟踪文件变了：{path}（{biggest} B）——请同步体积门头注与移植清单 §1"
    )
    assert biggest < TEN_MIB, f"{path} = {biggest} B 已超 10 MiB 阈值"


# ─────────── 3) 反向注入：证明门非空转（不碰 index）───────────

def test_gate_red_when_threshold_lowered_to_1_byte():
    """阈值降到 1 字节 ⇒ 必须变红。若仍绿，说明检测逻辑是空转的。"""
    r = _run_gate(limit=1)
    assert r.returncode == 1, f"阈值=1B 时应红，实到 rc={r.returncode}：\n{r.stdout}"


def test_gate_names_the_offender_when_red():
    """变红时必须点名肇事文件与字节数（否则用户无从处置）。"""
    r = _run_gate(limit=1)
    assert "❌" in r.stdout
    assert "tests/fixtures/synthetic/B1-flutter-clean.apk" in r.stdout, (
        f"未点名最大那个文件：\n{r.stdout}"
    )
    assert re.search(r"\d+ B\s+\S+", r.stdout), "未按「字节数 + 路径」格式列出"


def test_gate_red_output_carries_disposal_guidance():
    """报错必须自带处置指引（账单化/外置/夹具外置 + filter-repo 提示），而不只是拒绝。"""
    out = _run_gate(limit=1).stdout
    for needle in ("git rm --cached", ".gitignore", "filter-repo", "sha256"):
        assert needle in out, f"处置指引缺「{needle}」"


def test_offender_list_is_capped_with_total_reported():
    """违规文件极多时（阈值=1B ⇒ 844 个）只列前 MAX_LISTED 个 + 报总数，不刷屏。"""
    m = re.search(r"^MAX_LISTED=(\d+)", _gate_text(), re.M)
    assert m, "找不到 MAX_LISTED 常量（脚本结构变了？请同步本守护）"
    cap = int(m.group(1))

    out = _run_gate(limit=1).stdout
    total_m = re.search(r"共 (\d+) 个", out)
    assert total_m, f"未报违规总数：\n{out[:400]}"
    total = int(total_m.group(1))
    assert total > cap, f"阈值=1B 时违规数应远超上限 {cap}，实到 {total}"

    listed = re.findall(r"^\s+\d+ B\s+\S+", out, re.M)
    assert len(listed) == cap, f"应只列前 {cap} 个，实列 {len(listed)}"
    assert f"仅列前 {cap} 个" in out, "应说明列表被截断"


def test_threshold_is_env_overridable():
    """阈值可被 BLOB_SIZE_LIMIT_BYTES 覆盖（守护自身依赖这一点做反向注入）。"""
    # 取一个介于「最大文件」与「无限大」之间的值：应绿
    r_green = _run_gate(limit=TEN_MIB)
    assert r_green.returncode == 0
    # 恰好低于最大文件：应红（证明阈值真被读取，而不是硬编码在逻辑里）
    biggest = max(p.stat().st_size for p in _tracked() if p.is_file())
    r_red = _run_gate(limit=biggest - 1)
    assert r_red.returncode == 1, "阈值调到刚好低于最大文件时应红"


# ─────────── 4) 扫描范围：未跟踪/被忽略的文件不该被拦 ───────────

def test_untracked_large_file_is_not_flagged(tmp_path):
    """仓内一个 >10MiB 的**未跟踪**文件不应触发本门（门的口径是「被跟踪文件」）。

    放在 gitignored 的 work/ 下：既在仓库目录内（放 pytest tmp_path 会跑到仓外，
    测试就成了空断言），又不会污染 git status / 不会被并发会话误提交。
    """
    work = ROOT / "work"
    work.mkdir(exist_ok=True)
    probe = work / "_gate_probe_untracked.bin"
    listed = subprocess.run(
        ["git", "-C", str(ROOT), "ls-files", "--", "work/_gate_probe_untracked.bin"],
        capture_output=True, text=True, check=True).stdout.strip()
    try:
        probe.write_bytes(b"\0" * (TEN_MIB + 1024))
        assert probe.stat().st_size > TEN_MIB
        assert listed == "", "探针文件不该出现在索引里（前提失效）"
        r = _run_gate()
        assert r.returncode == 0, f"未跟踪文件不应被拦：\n{r.stdout}"
        assert probe.name not in r.stdout
    finally:
        probe.unlink(missing_ok=True)


# ─────────── 4b) 端到端：临时仓里真 add 一个大文件 ───────────

def test_gate_flags_a_staged_large_file_end_to_end(tmp_path):
    """在**临时 git 仓**里 `git add` 一个 >10MiB 文件（不 commit），门必须当场变红。

    这条测的是「防线在入库前」这个核心主张：文件已进索引、还没进 HEAD，
    索引口径能拦，HEAD 口径会漏——同一测试里把两种口径都比一遍。

    ⚠️ 刻意不在 AIPK 本仓做这个注入：本仓常有并发会话在同一工作树提交，
    `git add` 一个 10MiB 探针文件若被它一起提交进去，恰好就成了体积门本该拦住的
    东西，而且 blob 一旦入历史即永久留存（只能 filter-repo 清）。临时仓走的是
    同一个脚本、同一条代码路径，零风险。
    """
    import shutil

    repo = tmp_path / "repo"
    (repo / "scripts").mkdir(parents=True)
    # 脚本开头有 cd "$(dirname "$0")/.." ⇒ 必须放在 scripts/ 下，仓库根才是 repo
    shutil.copy(GATE, repo / "scripts/gate.sh")

    def git(*args: str) -> str:
        return subprocess.run(["git", "-C", str(repo), *args],
                              capture_output=True, text=True, check=True).stdout

    git("init", "-q")
    git("config", "user.email", "probe@example.invalid")
    git("config", "user.name", "probe")
    (repo / "small.txt").write_text("hello\n")
    git("add", "small.txt")
    git("commit", "-qm", "init")

    def run() -> subprocess.CompletedProcess:
        return subprocess.run(["bash", "scripts/gate.sh"], cwd=str(repo),
                              capture_output=True, text=True)

    # 基线：只有小文件 ⇒ 绿
    r0 = run()
    assert r0.returncode == 0, f"临时仓基线应绿：\n{r0.stdout}\n{r0.stderr}"

    # 注入：>10MiB 文件，只 add 不 commit
    (repo / "big-vendor-blob.bin").write_bytes(b"\0" * (TEN_MIB + 1))
    git("add", "big-vendor-blob.bin")

    r1 = run()
    assert r1.returncode == 1, f"已 add 的大文件必须被拦下：\n{r1.stdout}"
    assert "big-vendor-blob.bin" in r1.stdout, "未点名肇事文件"

    # 同一时刻的 HEAD 口径看不见它 ⇒ 证明「扫索引」不是可有可无的选择
    head_files = git("ls-tree", "-r", "--name-only", "HEAD")
    assert "big-vendor-blob.bin" not in head_files, (
        "前提失效：该文件已在 HEAD 里，本条就测不出「入库前拦截」了"
    )
    index_files = git("ls-files")
    assert "big-vendor-blob.bin" in index_files


# ─────────────── 5) 接线：pr_gate 与 ci 必须共用同一事实源 ───────────────

@pytest.mark.parametrize("rel,path", [
    ("pr_gate.sh", PR_GATE),
    ("ci.yml", CI_YML),
])
def test_gate_is_wired_into(rel: str, path: Path):
    """两处都必须调用 scripts/gate_blob_size.sh（杜绝各自拷一份阈值逻辑）。"""
    text = path.read_text(encoding="utf-8")
    assert "gate_blob_size.sh" in text, f"{rel} 未接入体积门"
    assert "bash scripts/gate_blob_size.sh" in text, f"{rel} 的调用方式不规范"


def test_wiring_does_not_duplicate_the_threshold():
    """接线处不得自己写死阈值/自己实现判断（单一事实源）。"""
    for path in (PR_GATE, CI_YML):
        text = path.read_text(encoding="utf-8")
        assert "10485760" not in text, f"{path.name} 里出现了硬编码阈值，应只调脚本"


def test_pr_gate_step_labels_are_renumbered_consistently():
    """pr_gate.sh 的步骤编号必须连续且分母一致（加步骤时最容易漏改）。"""
    labels = re.findall(r'echo "== \[(\d+)/(\d+)\]', PR_GATE.read_text(encoding="utf-8"))
    assert labels, "pr_gate.sh 里找不到步骤标签"
    nums = [int(a) for a, _ in labels]
    dens = {b for _, b in labels}
    assert dens == {str(len(nums))}, f"分母不一致：{dens}（应为 {len(nums)}）"
    assert nums == list(range(1, len(nums) + 1)), f"步骤编号不连续：{nums}"


def test_pr_gate_runs_size_gate_first():
    """体积门必须排在最前（最便宜、最快失败；不该先跑完全量测试才发现大文件）。"""
    text = PR_GATE.read_text(encoding="utf-8")
    assert text.index("gate_blob_size.sh") < text.index("pytest tests/"), (
        "体积门应在全量测试之前"
    )


def test_ci_runs_size_gate_before_installing_dependencies():
    """CI 里体积门必须在装依赖之前（只需 bash+git，失败越早越省 CI 分钟）。"""
    text = CI_YML.read_text(encoding="utf-8")
    assert text.index("gate_blob_size.sh") < text.index("Install dependencies"), (
        "体积门应在 Install dependencies 之前"
    )


def test_pr_gate_syntax_ok():
    r = subprocess.run(["bash", "-n", str(PR_GATE)], capture_output=True, text=True)
    assert r.returncode == 0, r.stderr
