"""smali surface — apktool decompile + 归属(动作2) + 死代码图(动作3) + 字面量匹配.

FACTS CONTRACT (design §3.3 — detectors/matrix may consume only these keys):
    decompile_ok: bool            apktool rc==0 且 smali 文件数 > 0（W1 输入）
    package: str | None           应用包名（decoded AndroidManifest.xml）
    smali_file_count: int
    class_count: int
    literal_matches: {literal: [{"loc": "smali/…:line", "ownership": …,
                                 "domain": "string"|"ref"}]}   （每字面量 capped）
    dead_classes: [str]           无 new-instance/const-class 引用且非 manifest
                                  组件（动作3：3.5.5 死代码判定输入）。
                                  ⚠️ 格式契约：**斜杠形态、无 smali 目录前缀、
                                  无 .smali 后缀**（`com/x/Y$a`）—— detectors
                                  的 `_class_from_loc` 按此 join，两处同改。
    manifest_components: [str]
    ownership_census: {"first_party": n, "third_party": {prefix: n}, "unknown": n}

判据注入（R10①/D19）：字面量清单来自 pack —— runner 经 `collect_scan_specs`
收集进 `ctx.scan_specs["smali"]`，本面只做**机制**（单遍匹配 + 归属 + 死代码），
不知道任何记录。命中→Hit 的语义组装在 detectors 层。

匹配分两个域，防「sdk」类短 token 误命中包路径（hit_is_safe 记录的假命中
会翻转成假「安全」，比漏检更糟）：
  A 字符串内容域 —— const-string 提取值 ← 原始字面量（su 路径/Build 值/包名）
  B 代码引用域   —— 全文 ← 点号字面量的 smali 形态（`Debug;->isDebuggerConnected`、
    `android/os/Debug;->isDebuggerConnected`）

归属（§6.6 标注而非过滤）：THIRD_PARTY_PREFIXES 只读 import 自
report_admission（UT-04c：不复制清单）；命中附 `third_party:<prefix>`。

缓存与可重放：apktool 树落 `ctx.workdir/smali-<sha12>/`，marker 文件命中
即跳过重跑（验收门 4：两次跑字节一致；IT 层 apktool 最重可预构建缓存）。

**apktool 不直接吃原 APK**：本面先重建一个只含 AndroidManifest.xml +
resources.arsc + 归档根 `classes*.dex` 的最小 APK 再喂给它（`_build_dex_only_apk`）。
原因是 apktool 会枚举归档内**任意** `*.dex` 并尝试解码，而三方 SDK 会在
`assets/` 下塞非 DEX 魔数的加密 blob（MSA OAID 的 `assets/A3AEECD8.dex`，魔数
`cf77 4cc7`）—— 撞上即 rc=1 整体 abort，一个良性 blob 打掉整个面。root DEX
自身魔数非法才是壳信号（`find_tools.py:22-23` 双源之一），两者必须分开：
前者跳过并列入 scope，后者判 failed。
"""
from __future__ import annotations

import re
import zipfile
from dataclasses import dataclass
from pathlib import Path
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import THIRD_PARTY_MARKER, SurfaceResult
# DEX_MAGICS 只读复用（不复制清单 —— 58dbe74d 收敛过的四类信息泄露之一）。
# 3.1.3 的 dex 面与本面对「什么是合法 DEX 魔数」必须是同一个事实源。
from ampkit_static.baseline.surfaces.dex_pack import DEX_MAGICS
from ampkit_static.report_admission import THIRD_PARTY_PREFIXES, classify_component_ownership
from ampkit_static.stages.infra import run_process

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "smali"

__all__ = ["scan_smali", "analyze_tree", "literal_match_forms", "classify_path_ownership",
           "SURFACE_ID"]

_MAX_MATCHES_PER_LITERAL = 10
_MAX_TOTAL_MATCHES = 5000
_MAX_DEAD_CLASSES = 2000

_CONST_STRING_RE = re.compile(r'const-string(?:/jumbo)?\s+[vp]\d+,\s*"((?:[^"\\]|\\.)*)"')
_CLASS_LINE_RE = re.compile(r"^\.class\s+[^\n]*?L([^;\s]+);", re.M)
_NEW_INSTANCE_RE = re.compile(r"(?:new-instance|const-class)\s+[vp]\d+,\s*L([^;\s]+);")
_PACKAGE_RE = re.compile(r'package="([^"]+)"')
_COMPONENT_TAGS = ("activity", "service", "receiver", "provider")


@dataclass(frozen=True)
class _Limits:
    max_matches_per_literal: int = _MAX_MATCHES_PER_LITERAL
    max_total_matches: int = _MAX_TOTAL_MATCHES


# ── 字面量形态生成（机制知识；判据内容永远来自 pack）────────────────────────

def literal_match_forms(literal: str) -> tuple[list[str], list[str]]:
    """一个 pack 字面量 → (A 域形态, B 域形态)。

    A 域（const-string 内容）：原始字面量。
    B 域（代码引用，全文匹配）——三类形态：
      1. 点号字面量的 smali 成员形态：
         `Debug.isDebuggerConnected`    → `Debug;->isDebuggerConnected`
         `android.os.Debug.isDebugger…` → 上者 + `android/os/Debug;->isDebugger…`
      2. 代码形状 token（含 `;->` / `(` 等标点）：原文进 B 域
         （`getSharedPreferences(`、`SslErrorHandler;->proceed`）
      3. 长标识符（≥8 字符，如 `AllowAllHostnameVerifier`）：原文进 B 域
         —— smali 描述子 `Lorg/…/AllowAllHostnameVerifier;` 内含该 token。
    短 token（`DES`/`MD5`/`MMKV`）**只进 A 域**：全文匹配会让 `DESede`
    之类的标识符子串误命中，hit_is_risk 记录吃进假阳性。
    ⚠️ 2.1.5/B3 补丁：A 域曾同样是子串语义（`DES`⊂`DESCRIPTION` 实锤污染
    两真样本报告）——现纯标识符 token 的 A 域形态在 analyze_tree 里走
    `\b` 词边界（_compile_bounded），路径/标点 token 保持子串。
    """
    a_forms = [literal]
    b_forms: list[str] = []
    if "." in literal and not literal.startswith("/"):
        parts = literal.split(".")
        if len(parts) >= 2:
            b_forms.append(f"{parts[-2]};->{parts[-1]}")
        if len(parts) >= 3:
            b_forms.append("/".join(parts[:-1]) + ";->" + parts[-1])
    if re.search(r"[;>()]", literal) or re.fullmatch(r"[A-Za-z_][A-Za-z0-9_]{7,}", literal):
        b_forms.append(literal)
    return a_forms, b_forms


def _compile(alternatives: list[str]) -> re.Pattern[str] | None:
    unique = sorted(set(a for a in alternatives if len(a) >= 3))
    if not unique:
        return None
    return re.compile("|".join(re.escape(a) for a in unique))


#: 纯标识符 token（B3/2.1.5）：A 域须词边界匹配 —— `DES`⊂`DESCRIPTION`、
#: `sign`⊂`design`、`eng`⊂`length` 是子串噪音（两真样本普查实锤，见
#: docs/findings/2026-09-22-b3-substring-audit.md）。含标点/路径/数字开头的
#: token（`/system/bin/su`、`.setString(`、`test-keys`）保持子串语义——
#: 它们在 const-string 里就是以子串形态出现，属合法命中。
_IDENTIFIER_TOKEN_RE = re.compile(r"[A-Za-z_][A-Za-z0-9_]*")


def _compile_bounded(alternatives: list[str]) -> re.Pattern[str] | None:
    unique = sorted(set(a for a in alternatives if len(a) >= 3))
    if not unique:
        return None
    unique.sort(key=len, reverse=True)   # 长 token 优先（\b 守护下顺序不敏感，稳健而已）
    return re.compile("|".join(rf"\b{re.escape(a)}\b" for a in unique))


# ── 归属（动作2；THIRD_PARTY_PREFIXES 只读复用，不复制清单）──────────────────

def classify_path_ownership(dotted: str, app_package: str | None) -> str:
    """smali 路径/类名（点号形态）→ first_party | third_party:<prefix> | unknown。

    与 report_admission.classify_component_ownership 同一边界（只读复用），
    外加 prefix 明细 —— §6.6 报告要「归属三方 SDK（附包前缀）」。
    """
    base = classify_component_ownership(dotted, app_package or "")
    if base != "third_party":
        return base
    for prefix in THIRD_PARTY_PREFIXES:
        if dotted.startswith(prefix.rstrip(".")) :
            return f"{THIRD_PARTY_MARKER}{prefix.rstrip('.')}"
    return "third_party"


# ── 树分析（纯函数：手工 smali 树可单测，无需 apktool）───────────────────────

def analyze_tree(
    root: Path,
    literals: frozenset[str] | set[str],
    limits: _Limits = _Limits(),
) -> dict[str, Any]:
    """遍历 apktool 输出树：字面量匹配 + 类/引用图 + 归属普查。

    app_package 从 decoded AndroidManifest.xml 读取（apktool 已转纯文本 XML）。
    """
    manifest = root / "AndroidManifest.xml"
    app_package: str | None = None
    manifest_components: list[str] = []
    if manifest.is_file():
        text = manifest.read_text(encoding="utf-8", errors="replace")
        m = _PACKAGE_RE.search(text)
        app_package = m.group(1) if m else None
        for tag in _COMPONENT_TAGS:
            for block in re.finditer(rf"<{tag}\b(.*?)>", text, re.S):
                name = re.search(r'android:name="([^"]+)"', block.group(1))
                if name:
                    manifest_components.append(name.group(1))

    a_alts: dict[str, str] = {}     # A 域子串形态 → 原字面量（路径/标点类 token）
    ab_alts: dict[str, str] = {}    # A 域词边界形态 → 原字面量（纯标识符 token，B3）
    b_alts: dict[str, str] = {}     # B 域形态 → 原字面量
    for literal in sorted(literals):
        a_forms, b_forms = literal_match_forms(literal)
        for form in a_forms:
            if _IDENTIFIER_TOKEN_RE.fullmatch(form):
                ab_alts.setdefault(form, literal)
            else:
                a_alts.setdefault(form, literal)
        for form in b_forms:
            b_alts.setdefault(form, literal)
    a_pattern = _compile(list(a_alts))
    ab_pattern = _compile_bounded(list(ab_alts))
    b_pattern = _compile(list(b_alts))

    matches: dict[str, list[dict[str, str]]] = {}
    total_matches = 0
    truncated = False
    classes: set[str] = set()
    referenced: set[str] = set()
    smali_files = 0
    census: dict[str, int] = {"first_party": 0, "unknown": 0}
    third_party: dict[str, int] = {}

    for path in sorted(root.rglob("*.smali")):
        smali_files += 1
        rel = path.relative_to(root).as_posix()
        dotted = _smali_path_to_dotted(rel)
        ownership = classify_path_ownership(dotted, app_package)
        if ownership == "first_party":
            census["first_party"] += 1
        elif ownership.startswith("third_party"):
            key = ownership.split(":", 1)[1] if ":" in ownership else ownership
            third_party[key] = third_party.get(key, 0) + 1
        else:
            census["unknown"] += 1

        try:
            text = path.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue

        class_match = _CLASS_LINE_RE.search(text)
        if class_match:
            classes.add(class_match.group(1))
        for ref in _NEW_INSTANCE_RE.finditer(text):
            referenced.add(ref.group(1))

        if total_matches >= limits.max_total_matches:
            truncated = True
        else:
            # A 域：const-string 内容（纯标识符 token 词边界，路径/标点 token 子串）
            if a_pattern is not None or ab_pattern is not None:
                string_blob = "\n".join(_CONST_STRING_RE.findall(text))
                if string_blob:
                    for pattern, table in ((a_pattern, a_alts), (ab_pattern, ab_alts)):
                        if pattern is None or truncated:
                            continue
                        for hit in pattern.finditer(string_blob):
                            literal = table.get(hit.group(0))
                            if literal and _record_match(matches, literal, rel, ownership,
                                                         "string", limits):
                                total_matches += 1
                                if total_matches >= limits.max_total_matches:
                                    truncated = True
                                    break
            # B 域：代码引用（全文）
            if b_pattern is not None and not truncated:
                for hit in b_pattern.finditer(text):
                    literal = b_alts.get(hit.group(0))
                    if not literal:
                        continue
                    line = text.count("\n", 0, hit.start()) + 1
                    if _record_match(matches, literal, f"{rel}:{line}", ownership,
                                     "ref", limits):
                        total_matches += 1
                        if total_matches >= limits.max_total_matches:
                            truncated = True
                            break

    # manifest 组件（含相对名 .Foo 解析）不计死代码
    live_by_manifest: set[str] = set()
    for name in manifest_components:
        resolved = name
        if name.startswith(".") and app_package:
            resolved = f"{app_package}{name}"
        elif "." not in name and app_package:
            resolved = f"{app_package}.{name}"
        live_by_manifest.add(resolved.replace(".", "/"))

    dead = sorted(
        c for c in classes
        if c not in referenced and c not in live_by_manifest
    )

    return {
        "package": app_package,
        "smali_file_count": smali_files,
        "class_count": len(classes),
        "literal_matches": matches,
        "matches_truncated": truncated,
        "dead_classes": dead[:_MAX_DEAD_CLASSES],
        "dead_classes_truncated": len(dead) > _MAX_DEAD_CLASSES,
        "manifest_components": sorted(manifest_components),
        "ownership_census": {
            "first_party": census["first_party"],
            "third_party": dict(sorted(third_party.items())),
            "unknown": census["unknown"],
        },
    }


def _smali_path_to_dotted(rel_path: str) -> str:
    """smali_classes2/com/x/Y.smali → com.x.Y"""
    parts = Path(rel_path).with_suffix("").parts
    if parts and parts[0].startswith("smali"):
        parts = parts[1:]
    return ".".join(parts)


def _record_match(matches: dict[str, list[dict[str, str]]], literal: str, loc: str,
                  ownership: str, domain: str, limits: _Limits) -> bool:
    bucket = matches.setdefault(literal, [])
    if len(bucket) >= limits.max_matches_per_literal:
        return False
    bucket.append({"loc": loc, "ownership": ownership, "domain": domain})
    return True


# ── exec：apktool 反编译（一次/样本，marker 缓存）────────────────────────────

#: 只解**归档根**的 classes*.dex。`assets/` 等处的 `*.dex` 一律不参与解码 ——
#: apktool CLI 没有「只解 root dex」的开关（`--only-main-classes` 会丢掉
#: classes2..N），所以由本面重建一个最小 APK 喂给它，见 `_build_dex_only_apk`。
_ROOT_DEX_RE = re.compile(r"^classes(\d*)\.dex$")

#: 重建最小 APK 时一并保留的条目：apktool 在 `--no-res` 下仍要把
#: AndroidManifest.xml 转成纯文本 XML（`analyze_tree` 从里面读 package），
#: 而 AXML 的属性名解析需要资源表。
_DEX_ONLY_KEEP_EXTRA = ("AndroidManifest.xml", "resources.arsc")


def _root_dex_sort_key(name: str) -> tuple[int, str]:
    """classes.dex < classes2.dex < … < classes10.dex（数字序，非字典序）。"""
    match = _ROOT_DEX_RE.match(name)
    digits = match.group(1) if match else ""
    return (int(digits) if digits else 0, name)


def _root_dex_entries(apk: Path) -> list[str]:
    """归档根的 classes*.dex 条目名，按数字序。"""
    with zipfile.ZipFile(apk) as zf:
        names = [n for n in zf.namelist() if _ROOT_DEX_RE.match(n)]
    return sorted(names, key=_root_dex_sort_key)


_MAX_SKIPPED_DEX_LISTED = 20


def _dex_decode_scope(apk: Path) -> dict[str, Any]:
    """本面的解码范围声明（W6 语义）：解了哪些 root DEX、**故意跳过**哪些 `*.dex`。

    跳过项必须列名 —— 「没搜」和「搜了没有」是两件事，静默跳过等于让负面结论
    冒充全覆盖（与 `apk_zip.py:25` "Never truncate silently" 同一条纪律）。
    注意这里只声明**本面的解码范围**，不对跳过项做任何加固/壳裁决 —— 那是
    `dex_pack.py`（3.1.3）带 msa_oaid guard 的职责，两处不双写。
    """
    try:
        with zipfile.ZipFile(apk) as zf:
            names = zf.namelist()
    except (zipfile.BadZipFile, OSError):
        return {}
    root = {n for n in names if _ROOT_DEX_RE.match(n)}
    skipped = sorted(n for n in names if n.endswith(".dex") and n not in root)
    return {
        "root_dex_count": len(root),
        "non_root_dex_skipped": skipped[:_MAX_SKIPPED_DEX_LISTED],
        "non_root_dex_skipped_truncated": len(skipped) > _MAX_SKIPPED_DEX_LISTED,
    }


def _bad_magic_entries(apk: Path, entries: list[str]) -> list[tuple[str, str]]:
    """root classes*.dex 中魔数非法者 → [(条目名, 前 4 字节 hex)]。

    为什么本面自己先验魔数：apktool 的 `NotADexFile` 异常串**只带魔数不带条目
    路径**（`Not a valid dex magic value: cf 77 4c c7 9b`），运维拿到报告无法
    知道是哪个文件崩的。精确归因必须在我们这一侧做。
    """
    bad: list[tuple[str, str]] = []
    with zipfile.ZipFile(apk) as zf:
        for name in entries:
            with zf.open(name) as handle:
                head = handle.read(8)
            if head not in DEX_MAGICS:
                bad.append((name, head[:4].hex(" ")))
    return bad


def _build_dex_only_apk(apk: Path, dest: Path, entries: list[str]) -> None:
    """重建只含 manifest + 资源表 + root classes*.dex 的最小 APK。

    动机（真样本 gpcclient 4.80.1，sha256 8ee2a0bc…）：MSA OAID SDK 会在
    `assets/A3AEECD8.dex` 放一个**非 DEX 魔数**的加密 blob（`cf77 4cc7`，该 .so
    自身被娜迦保护）。apktool 会枚举归档内**任意** `*.dex` 并尝试解码，撞上这个
    blob 就 rc=1 整体 abort —— 一个良性三方 blob 打掉整个 smali 面、12/37 项
    失去负面结论能力。dex 面（`dex_pack.py`，纯 Python 读 zip）有 msa_oaid guard
    能正确豁免它，smali 面走外部工具则没有：**判据层挡住了误报，工具层没挡住崩面。**

    条目顺序沿用原归档（`infolist()`）、时间戳随 `writestr(info, …)` 保留 →
    重建结果确定，两次跑字节一致（验收门 4）。
    """
    keep = set(entries)
    keep.update(_DEX_ONLY_KEEP_EXTRA)
    dest.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(apk) as src, \
            zipfile.ZipFile(dest, "w", zipfile.ZIP_DEFLATED, compresslevel=1) as dst:
        for info in src.infolist():
            if info.is_dir() or info.filename not in keep:
                continue
            dst.writestr(info, src.read(info.filename))


def _decode(ctx: "SampleContext", apktool: Path) -> tuple[Path | None, str, bool]:
    """Return (tree_root, error, cached)。apktool 失败 → (None, reason, False)，
    同时 decompile_ok=False 喂 W1/G2 双源判定（不 raise，错误即数据）。"""
    tree = ctx.workdir / f"smali-{ctx.apk_sha256[:12]}"
    marker = tree / ".decompile-ok"
    if marker.is_file():
        return tree, "", True
    tree.mkdir(parents=True, exist_ok=True)

    try:
        entries = _root_dex_entries(ctx.apk)
    except (zipfile.BadZipFile, OSError) as exc:
        return None, f"APK 无法作为 zip 读取（{type(exc).__name__}）: {exc}", False
    if not entries:
        return None, "归档根无 classes*.dex —— 无可解码 DEX（W1 false）", False

    # root DEX 自身魔数非法 = 真加壳形态（find_tools.py:22-23 双源之一）。
    # 与「assets 下的良性 blob」必须分开：只有这一支才是壳信号。
    bad = _bad_magic_entries(ctx.apk, entries)
    if bad:
        detail = ", ".join(f"{name}(magic={magic})" for name, magic in bad)
        return None, f"root DEX 魔数非法 → 壳形态（W1 false）: {detail}", False

    stripped = ctx.workdir / f".smali-{ctx.apk_sha256[:12]}-dexonly.apk"
    try:
        _build_dex_only_apk(ctx.apk, stripped, entries)
        result = run_process(
            [str(apktool), "d", "-f", "--no-res", "-o", str(tree), str(stripped)],
            timeout_seconds=1800,   # E2E-14：93MB 混合 APK 的 apktool 长耗时
        )
    except (zipfile.BadZipFile, OSError) as exc:
        return None, f"重建 dex-only APK 失败（{type(exc).__name__}）: {exc}", False
    finally:
        stripped.unlink(missing_ok=True)

    if result.get("exit_code") != 0:
        stderr = (result.get("stderr") or "").strip()[:300]
        # 带上解码主体：root DEX 全部魔数合法却仍失败 = apktool 自身/环境问题，
        # 而不是「又一个异形 blob」——这两种失败要的处置完全不同。
        return None, (
            f"apktool decode failed (rc={result.get('exit_code')}) on "
            f"{len(entries)} root dex [{entries[0]}..{entries[-1]}], all magics valid: "
            f"{stderr}"
        ), False
    marker.write_text("ok\n", encoding="utf-8")
    return tree, "", False


def scan_smali(ctx: "SampleContext") -> SurfaceResult:
    apktool = ctx.tools.get("apktool")
    if apktool is None:
        return SurfaceResult.failed(SURFACE_ID, ctx.tools.missing_reason("apktool") or "apktool unavailable")
    if not ctx.apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {ctx.apk}")

    tree, error, cached = _decode(ctx, apktool)
    if tree is None:
        # 反编译失败 = W1 false + G2 双源信号（壳形态）；面 failed，不静默
        return SurfaceResult(
            surface_id=SURFACE_ID, state="failed",
            facts={"decompile_ok": False},
            scope={"applicable": True, "apktool_decode": "failed",
                   **_dex_decode_scope(ctx.apk)},
            errors=[error],
        )

    literals = set(ctx.scan_specs.get(SURFACE_ID, frozenset()))
    analysis = analyze_tree(tree, literals)
    decompile_ok = analysis["smali_file_count"] > 0
    errors: list[str] = []
    if not decompile_ok:
        errors.append("apktool rc=0 but 0 smali files — treated as NOT decompiled (W1/G2 双源)")
    scope = {
        "applicable": True,
        "apktool_decode": "cached" if cached else "fresh",
        "tree": tree.name,           # workdir 相对名，不放绝对路径（AD-10 可重放）
        "literals_searched": len(literals),
        "smali_file_count": analysis["smali_file_count"],
        # 类名必须取自 surfaces.CONTENT_CLASSES。此处曾写 "smali_literals"（非词汇
        # 字符串）→ matrix.py:234 的 `klass in truncated_classes` 永不命中、:232 的
        # 保守分支又因列表非 None 被跳过 → 5000 命中上限触顶（此后剩余文件不再搜）
        # 时 dex_text 仍算已覆盖，一个不完整的搜索能支撑负面结论。
        "truncated_classes": (["dex_text"] if analysis["matches_truncated"] else []),
        **_dex_decode_scope(ctx.apk),
    }
    return SurfaceResult(
        surface_id=SURFACE_ID,
        state="success" if decompile_ok else "failed",
        facts={"decompile_ok": decompile_ok, **analysis},
        scope=scope,
        errors=errors,
        truncated=analysis["matches_truncated"],
    )
