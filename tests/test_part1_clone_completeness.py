"""守护：全新 clone 出来的树必须能直接 `bash pack.sh` 打出 part1。

对应缺陷（2026-10-28 实测，已修 `ef215083`）：
  `.gitignore:6` 的 `.env*`（本意挡真密钥）把**模板** `.env.example` 一起吞了，
  而它是 `pack.sh` 的 `PART1_ROOT_FILES` 第 2 项 ⇒

      git clone → 851 文件，无 .env.example
      bash pack.sh → cp: .env.example: No such file or directory
                   → exit=1，dist/ 零产出（pack.sh:29 set -euo pipefail 中止）

  「clone 后一条命令」在第一步就断。现网没暴露，只因为 part1 是 2026-10-13 在
  **本机恰好有该文件**的工作树上打的——典型的「本地能跑、新环境必炸」。

  修法 = `.gitignore` 加**根锚定**反忽略 `!/.env.example`。锚定是必须的：非锚定的
  `!.env.example` 会连 `validation/**` 里 5 份冻结证据快照的同名模板一起反忽略
  （实测变成 ?? 噪音，谁 `git add -A` 就把历史快照误入库）。

本文件两侧都守：
  ① 完整性——part1 需要的每个文件都必须在索引里（含端到端真打包）
  ② 不开口子——真密钥文件与冻结快照必须**仍然**被忽略
"""
from __future__ import annotations

import re
import subprocess
import tarfile
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
PACK_SH = ROOT / "pack.sh"

#: pack_part1() 逐个 cp 的 6 个单文件（pack.sh:107-112）
PART1_SINGLE_FILES = [
    "scripts/render_html_report.py",
    "tests/test_manifest.py",
    "tools/CallGraphExporter.java",
    "tools/CallGraphExporter.class",
    "tools/CallGraphExporter$Edge.class",
    "tools/soot-patches.jar",
]

#: pack_part1() 整目录 cp -R 的两个目录（pack.sh:102-103）
PART1_DIRS = ["ampkit_static", "rules"]

#: 必须**保持被忽略**的路径（反忽略不能开出泄密口子 / 不能碰冻结快照）
MUST_STAY_IGNORED = [
    ".env",
    ".env.local",
    ".env.production",
    ".env.aipk-web",
    ".envrc",
    "validation/web-upload-fix-20260901/original/.env.example",
    "validation/web-upload-fix-20260901/original/aipk-deploy/.env.example",
    "validation/platform-ingress-config-20260903/modified-tree/.env.example",
    "validation/platform-ingress-config-20260903/original-tree/.env.example",
    "validation/platform-ingress-config-20260903/rollback-copy/.env.example",
]


def _git(*args: str) -> subprocess.CompletedProcess:
    return subprocess.run(["git", "-C", str(ROOT), *args],
                          capture_output=True, text=True)


def _tracked() -> set[str]:
    r = _git("ls-files", "-z")
    assert r.returncode == 0, r.stderr
    return {p for p in r.stdout.split("\0") if p}


def _is_ignored(rel: str) -> bool:
    """git **实际行为**口径：默认查索引 ⇒ 已跟踪文件恒报「不忽略」。"""
    return _git("check-ignore", "-q", rel).returncode == 0


def _ignored_by_rules(rel: str) -> bool:
    """**纯规则**口径（--no-index）：只看 .gitignore 的模式匹配，不管是否已跟踪。

    两者必须分开断言。实测（2026-10-28，临时仓最小复现）：`.env.example` 已跟踪
    且反忽略那条被删掉时——
        check-ignore -q            → exit=1（报「不忽略」，因为查索引看到它已跟踪）
        check-ignore --no-index -q → exit=0（报「忽略」，决定性规则 `.env*`）
    只断言默认口径的守护是**索引盲**的：文件一旦入库就永远不会红，
    无论 .gitignore 写成什么样（漂移注入 3 实证过这个空转）。
    """
    return _git("check-ignore", "--no-index", "-q", rel).returncode == 0


def _part1_root_files() -> list[str]:
    """从 pack.sh 解析 PART1_ROOT_FILES（不复制一份清单，避免两处漂移）。"""
    text = PACK_SH.read_text(encoding="utf-8")
    m = re.search(r"^PART1_ROOT_FILES=\(\n(.*?)^\)", text, re.S | re.M)
    assert m, "pack.sh 里找不到 PART1_ROOT_FILES 定义（结构变了？请同步本守护）"
    return re.findall(r"[^\s]+", re.sub(r"#.*", "", m.group(1)))


# ─────────────── ① 完整性：part1 所需文件必须在索引里 ───────────────

def test_part1_root_files_definition_is_parsable():
    entries = _part1_root_files()
    assert len(entries) >= 10, f"PART1_ROOT_FILES 解析结果可疑：{entries}"
    assert ".env.example" in entries, (
        "PART1_ROOT_FILES 里没有 .env.example —— 若这是有意的，请同步删掉本守护的相关断言"
    )


def test_every_part1_root_file_is_tracked():
    """核心断言：pack_part1 要 cp 的每个根级文件都必须在 git 索引里。

    这条守护的是**类**，不只是 .env.example：将来往 PART1_ROOT_FILES 加任何新文件，
    忘了 git add 就会在这里红，而不是等到别人 clone 后打包失败。
    """
    tracked = _tracked()
    missing = [f for f in _part1_root_files() if f not in tracked]
    assert not missing, (
        f"part1 需要但 git 未跟踪（全新 clone 会导致 pack.sh 中止）：{missing}\n"
        f"  逐个查忽略规则：git check-ignore -v {' '.join(missing)}"
    )


def test_every_part1_single_file_is_tracked():
    tracked = _tracked()
    missing = [f for f in PART1_SINGLE_FILES if f not in tracked]
    assert not missing, f"pack_part1 逐个 cp 的单文件未跟踪：{missing}"


@pytest.mark.parametrize("d", PART1_DIRS)
def test_part1_dir_has_tracked_files(d: str):
    """整目录 cp -R 的两个目录必须在索引里非空（否则 part1 里没有运行时代码）。"""
    n = sum(1 for p in _tracked() if p.startswith(d + "/"))
    assert n > 0, f"{d}/ 在索引里是空的"


def test_part1_files_exist_on_disk():
    """索引里有还不够——pack.sh 是从工作区 cp 的，文件必须真实存在。"""
    missing = [f for f in _part1_root_files() + PART1_SINGLE_FILES
               if not (ROOT / f).is_file()]
    assert not missing, f"工作区缺文件（pack.sh 的 cp 会失败）：{missing}"


# ─────────── ② 不开口子：真密钥与冻结快照必须仍被忽略 ───────────

def test_env_example_not_ignored_by_rules():
    """**规则**口径：.gitignore 的反忽略必须真的把根 .env.example 放出来。

    这条是注入 3（删掉 `!/.env.example` 整条）的唯一有效防线——默认口径查索引，
    对已跟踪文件恒报「不忽略」，抓不到规则被删。
    """
    assert not _ignored_by_rules(".env.example"), (
        ".gitignore 的规则仍会忽略根 .env.example —— 需要根锚定反忽略 !/.env.example"
        f"（决定性规则：{_git('check-ignore', '--no-index', '-v', '.env.example').stdout.strip()}）"
    )


def test_env_example_not_ignored_in_practice():
    """**实际行为**口径：git 眼里它不该是被忽略的路径（否则 git add 会被拒）。"""
    assert not _is_ignored(".env.example"), "git 实际仍把 .env.example 当忽略路径"


def test_env_example_is_tracked():
    """真正让 clone 能用的是「它在索引里」——单独断言，不与忽略规则混为一谈。"""
    assert ".env.example" in _tracked(), ".env.example 未被 git 跟踪"


@pytest.mark.parametrize("rel", MUST_STAY_IGNORED)
def test_must_stay_ignored_by_rules(rel: str):
    """反忽略必须是**根锚定**的窄口子：真密钥与冻结快照在规则层面仍被 `.env*` 挡住。"""
    assert _ignored_by_rules(rel), (
        f"{rel} 在规则层面不再被忽略了 —— 反忽略范围过宽（非锚定的 `!.env.example` "
        f"会连 validation/** 的冻结快照一起放出来）"
    )


@pytest.mark.parametrize("rel", MUST_STAY_IGNORED)
def test_must_stay_ignored_not_tracked(rel: str):
    """规则之外再守一层：这些路径**不得**出现在索引里（防谁 git add -f 误入库）。"""
    assert rel not in _tracked(), (
        f"{rel} 竟然被跟踪了 —— 真密钥或 validation 冻结快照不应入库"
    )


def test_negation_is_root_anchored():
    """.gitignore 里的反忽略必须写成 `!/.env.example`（带前导斜杠）。"""
    text = (ROOT / ".gitignore").read_text(encoding="utf-8")
    assert "\n!/.env.example" in text, "反忽略必须根锚定：!/.env.example"
    bare = re.findall(r"^!\.env\.example\s*$", text, re.M)
    assert not bare, "存在非锚定的 !.env.example —— 会连 validation/** 一起反忽略"


def test_env_example_carries_no_secret_values():
    """模板入库前必须确认它只是模板：不允许出现真值形态的密钥。"""
    suspicious = []
    for i, line in enumerate((ROOT / ".env.example").read_text(encoding="utf-8").splitlines(), 1):
        s = line.strip()
        if not s or s.startswith("#"):
            continue
        m = re.match(r"([A-Za-z_][A-Za-z0-9_]*)\s*=\s*(.+)$", s)
        if not m:
            continue
        key, val = m.group(1).upper(), m.group(2).strip().strip("'\"")
        if not re.search(r"KEY|SECRET|TOKEN|PASSWORD|PASSWD|CREDENTIAL", key):
            continue
        if not val or re.search(r"your-|xxx+|<|\{\{|placeholder|example|changeme|TODO", val, re.I):
            continue
        # 允许明显非敏感的固定枚举值
        if val in {"anthropic", "openai", "true", "false"}:
            continue
        suspicious.append(f".env.example:{i}: {key}={val[:12]}…")
    assert not suspicious, f"模板里疑似真密钥，禁止入库：{suspicious}"


# ─────────── ③ 端到端：归档出净工作树，真跑一次 pack.sh ───────────

def test_fresh_checkout_can_build_part1(tmp_path):
    """把 HEAD 归档成一棵「只有被跟踪文件」的净树（等价于全新 clone），真跑 pack.sh。

    用 `git archive HEAD`（而非再 clone 一次）：不含 .git、不含任何 gitignored 文件、
    不复制 1.4GB 历史，几秒内完成，且**恰好** reproduces 别人 clone 后看到的东西。
    """
    work = tmp_path / "tree"
    work.mkdir()
    r = subprocess.run(f'git -C "{ROOT}" archive HEAD | tar -x -C "{work}"',
                       shell=True, capture_output=True, text=True)
    assert r.returncode == 0, f"归档失败：{r.stderr}"
    assert not (work / ".git").exists(), "净树里不该有 .git"
    assert (work / ".env.example").is_file(), (
        "净树里没有 .env.example —— 这正是 ef215083 修掉的断链，回归了"
    )

    pack = subprocess.run(["bash", "pack.sh"], cwd=str(work),
                          capture_output=True, text=True)
    assert pack.returncode == 0, (
        f"全新 clone 后 `bash pack.sh` 失败（exit={pack.returncode}）：\n"
        f"{pack.stdout}\n{pack.stderr}"
    )
    shards = sorted((work / "dist").glob("aipk-*-part1-code.tar.gz"))
    assert len(shards) == 1, f"应恰好产出一个 part1 分片，实到 {[s.name for s in shards]}"
    assert shards[0].stat().st_size > 100_000, f"part1 体积可疑：{shards[0].stat().st_size} B"


def test_part1_tarball_contains_the_critical_files(tmp_path):
    """产出的 part1 里必须真有 .env.example 与运行时关键件（不只看退出码）。"""
    work = tmp_path / "tree"
    work.mkdir()
    subprocess.run(f'git -C "{ROOT}" archive HEAD | tar -x -C "{work}"',
                   shell=True, capture_output=True, text=True, check=True)
    subprocess.run(["bash", "pack.sh"], cwd=str(work),
                   capture_output=True, text=True, check=True)
    shard = next(iter(sorted((work / "dist").glob("aipk-*-part1-code.tar.gz"))))

    with tarfile.open(shard, "r:gz") as tf:
        names = set(tf.getnames())
    for must in [".env.example", "VERSION", "baseline-pack.json", "scenario-pack.json",
                 "09_coverage_taxonomy.md", "requirements-web.txt", "deploy.sh",
                 "ampkit_static/pipeline.py", "tools/soot-patches.jar"]:
        assert must in names, f"part1 缺 {must}（实到 {len(names)} 个成员）"
    assert any(n.startswith("rules/") for n in names), "part1 缺 rules/ 目录内容"
    assert any(n.startswith("ampkit_static/baseline_skill/") for n in names), (
        "part1 缺 web 合规轨 vendor 引擎 baseline_skill/"
    )


def test_part1_does_not_ship_dependency_artifacts(tmp_path):
    """反向断言（用户的「只提交账单不提交商品」原则）：part1 里不得混进依赖实体。

    part1 是代码片；工具链二进制属 part4/part5 或在线拉取。这条守住
    「打包边界」不被顺手放宽——例如有人图省事把 .tools/ 塞进 part1。
    """
    work = tmp_path / "tree"
    work.mkdir()
    subprocess.run(f'git -C "{ROOT}" archive HEAD | tar -x -C "{work}"',
                   shell=True, capture_output=True, text=True, check=True)
    subprocess.run(["bash", "pack.sh"], cwd=str(work),
                   capture_output=True, text=True, check=True)
    shard = next(iter(sorted((work / "dist").glob("aipk-*-part1-code.tar.gz"))))
    with tarfile.open(shard, "r:gz") as tf:
        names = set(tf.getnames())
        members = list(tf.getmembers())

    forbidden_prefixes = (".tools/", "dist/", ".ampkit-cache/", "data/", "out/")
    leaked = sorted(n for n in names if n.startswith(forbidden_prefixes))
    assert not leaked, f"part1 混进了依赖/产物实体：{leaked[:10]}"

    # 唯一允许入库的二进制是 DEC-030 的 soot 补丁 jar（1,925 B）与 CHA 导出器 class；
    # 它们体量以 KiB 计，且是「无法从别处拉取」的自研补丁，不是第三方依赖。
    big = [(m.name, m.size) for m in members
           if m.size > 1024 * 1024 and not m.name.endswith((".json", ".md"))]
    assert not big, f"part1 里出现 >1MiB 的非文档成员（疑似商品混入）：{big}"


# ─────────── ④ 账单侧：Layer 2/3 的下载来源必须在 pack.sh 里可查 ───────────

def test_fetch_tools_urls_are_declared():
    """part4/part5 的源不入库，但**账单**必须在：--fetch-tools 的下载 URL 要写死在 pack.sh。"""
    text = PACK_SH.read_text(encoding="utf-8")
    for needle in ("BUILD_TOOLS_URL", "APKTOOL_URL", "--fetch-tools"):
        assert needle in text, f"pack.sh 缺 {needle}（Layer 2 的账单断了）"
    assert "apktool_3.0.2.jar" in text, "apktool 钉版 3.0.2 应在 pack.sh 里可查"


def test_deploy_sh_declares_online_layer():
    """Layer 3（部署时在线拉）的账单必须在 deploy.sh 里可查且钉版。"""
    text = (ROOT / "deploy.sh").read_text(encoding="utf-8")
    assert "requirements-web.txt" in text, "deploy.sh 应经账单装 pip 依赖"
    assert "repo1.maven.org" in text, "FlowDroid 应从 Maven Central 在线拉（DEC-031）"
    assert re.search(r"semgrep==\d+\.\d+\.\d+", text), "semgrep 必须钉版"
