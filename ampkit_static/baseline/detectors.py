"""Observation layer — "what did this record's detectors see?" (design §3.4).

detectors answer ONE question: which of the record's criteria (literal lists
and rules from `baseline-pack.json`, D19) were observed in the surface facts.
They never decide tiers, polarity or witnesses — that is `matrix.py` (裁决).
The split follows the codebase precedent `guard_evaluators.py` (求值) vs
`evidence_chain.py` (评分), and design AD-1.

Vocabulary owned here:

* `Hit` — one positive observation, attributed to (record, detector, surface)
  so the matrix can apply §6.7 (positive hit needs only ONE surface) and the
  report can show per-surface attribution. `Hit` carries no verdict semantics.
* `DetectorOutcome` — per record: hits grouped by detector, proxy clues,
  chapter-② feed (A1/E9 caliber split), and the searched-scope payload for
  absence-witness.
* Content-class model (W6) — which layers of the APK a record's negative
  conclusion must have covered, and which surface capability satisfies each
  layer. Derived from pack data (record detectors' scope globs + declared
  surfaces), NOT hardcoded per record. 能力表 `SURFACE_COVERS` 是面→内容类的
  **单一事实源**（面侧只自报 `truncated_classes`，不重复自报能力——双写即漂移，
  审计收敛）。

Provisional notes (phase-1 walking skeleton, flagged for later migration):

* 3.1.6 presence consumes `elf.facts["anti_debug_hits"]` — the anti-debug
  literal lists are currently baked into the elf surface (slice-1 legacy).
  D19/R10① wants them pack-driven: migration = elf surface exposes raw
  symbol/string pools, this module matches pack literals. Same for dex_pack's
  shell-name list (3.1.3).
* 3.3.1 crypto-caliber key names are a module constant below until pack
  revision 3 splits `field_keys` into crypto / app-credential lists (A1).
"""
from __future__ import annotations

import re
from collections.abc import Callable
from dataclasses import dataclass, field
from pathlib import Path
from typing import TYPE_CHECKING, Any

# 词汇层 re-export（单一事实源在 surfaces/__init__；matrix/report 从本模块取用）
from ampkit_static.baseline.surfaces import CONTENT_CLASSES, THIRD_PARTY_MARKER, is_third_party

if TYPE_CHECKING:
    from ampkit_static.baseline.context import SampleContext
    from ampkit_static.baseline.pack import BaselineRecord
    from ampkit_static.baseline.surfaces import SurfaceResult

__all__ = [
    "Hit",
    "DetectorOutcome",
    "detect",
    "collect_literals",
    "collect_scan_specs",
    "required_content_classes",
    "class_coverage",
    "is_third_party",
    "CRYPTO_CALIBER_KEY_MARKERS",
    "THIRD_PARTY_MARKER",
    "KNOWN_HIT_KINDS",
]


# ── 跨模块字符串协议的单一事实源（审计收敛：此前散落 4 处）───────────────────
# ownership 标注格式 "third_party:<prefix>"（§6.6）定义在 surfaces/__init__
# （生产方 smali_ownership 在最下游，常量必须住词汇层）；此处 re-export 供
# matrix/report 消费。Hit.kind 词汇表留在本层（kind 由 detectors 生产）。

#: Hit.kind 的登记词汇表。kind 由本模块生产、report 章节② 按 kind 定 severity
#: （_CHAPTER2_SEVERITY）——未登记的 kind 会被守护测试拦（词汇漂移防线）。
KNOWN_HIT_KINDS = frozenset({
    # artifact（detectors._artifact_*）
    "packer_detected", "shell_so", "dart_obfuscated",
    "crypto_key_material", "crypto_key_hardcoded", "credential_appsecret",
    "private_key",
    "hardcoded_url", "internal_endpoint", "test_info", "internal_test_endpoint",
    "janus_vulnerable", "unprotected_native_lib",
    # presence / pattern / absence / config
    "presence_literal", "native_anti_debug", "pattern_literal",
    "ssl_error_proceed", "unprotected_sensitive_storage",
    "allow_backup_enabled", "exported_provider_unprotected",
    "nsc_cleartext_global", "nsc_cleartext_domain",
    "uses_cleartext_traffic", "platform_default_cleartext",
    # 双 detector（3.7.1）与 proxy 线索（3.1.7）
    "debuggable_true", "sensitive_log", "injection_clue",
})


# ── Vocabulary ───────────────────────────────────────────────────────────────

@dataclass(frozen=True)
class Hit:
    """One positive observation. Verdict-free by design (design §3.4).

    `evidence_ref` is a redacted pointer — never a plaintext credential value
    (slice-1 `apk_zip.redact` convention, UT-14d).
    """

    record_id: str
    detector: str            # detector name inside the record (basis name for single-detector records)
    surface_id: str          # which surface produced this — §6.7 attribution
    kind: str                # "private_key" | "packer_detected" | "hardcoded_url" | …
    location: str            # APK-relative path / class / resource id / file:line
    evidence_ref: str        # redacted pointer
    ownership: str = "unknown"       # "first_party" | "third_party:<prefix>" | "unknown" (§6.6 标注不过滤)
    dead_code: bool = False          # 动作3 (3.5.5): dead-code hits don't count positive
    detail: dict = field(default_factory=dict)


@dataclass
class DetectorOutcome:
    """Everything the matrix may know about one record's observations."""

    record_id: str
    hits_by_detector: dict[str, list[Hit]] = field(default_factory=dict)
    clues: list[Hit] = field(default_factory=list)        # proxy records (3.1.7): 线索 only
    chapter2: list[Hit] = field(default_factory=list)     # 漏洞清单第②章 feed (V1 appSecret 类, A1/E9)
    searched: dict[str, Any] = field(default_factory=dict)  # absence-witness payload (R10②: 清单版本+条目数)
    notes: list[str] = field(default_factory=list)
    incomplete: str = ""    # 判据未完整求值的诚实申报（挡负面结论，不挡正面命中）

    @property
    def all_hits(self) -> list[Hit]:
        out = [h for hits in self.hits_by_detector.values() for h in hits]
        return sorted(out, key=lambda h: (h.surface_id, h.location, h.kind))

    @property
    def live_hits(self) -> list[Hit]:
        """Hits that count as positive evidence (dead-code excluded, 动作3)."""
        return [h for h in self.all_hits if not h.dead_code]


# ── Content-class model (W6 的范围语义) ──────────────────────────────────────
#
# A negative conclusion must have covered every content class its criteria
# imply (§6.1 "搜索范围完整"). Classes are derived from pack scope globs —
# record criteria knowledge lives here, surface capability lives with the
# surfaces' own scope payloads (`covers_classes` / `truncated_classes`).

# CONTENT_CLASSES 的单一事实源在 surfaces/__init__.py（词汇层），本模块只
# re-export —— 面侧自报 truncated_classes 与本模块的 SURFACE_COVERS /
# _SCOPE_CLASS_HINTS 必须同一批名字，否则截断在裁决层静默失效（见该处注释）。

SURFACE_COVERS: dict[str, frozenset[str]] = {
    "apk_zip": frozenset({"zip_entries", "text_content", "cert_content"}),
    "elf": frozenset({"native_strings"}),
    "smali": frozenset({"dex_text"}),
    "dart_surface": frozenset({"dart_strings"}),
    "pub_deps": frozenset({"dep_source_text"}),
    "aapt2": frozenset({"manifest_config", "resource_config"}),
    "apksigner": frozenset({"signature_schemes"}),
    "jadx_semgrep": frozenset({"java_source_patterns"}),
    "dex": frozenset(),          # DEX 魔数/壳判定是 artifact 事实，不贡献内容类覆盖
    # 期2（2026-10-08）：taint 面读的是 scan 的 jadx/semgrep/appshark 产物，
    # 场景数据流路径锚定在 java 源层 → 覆盖 java_source_patterns（与
    # jadx_semgrep 同源同能力口径；截断自报因此合法）。
    "taint": frozenset({"java_source_patterns"}),
    # 期3（2026-10-08）：semantic 面读 jadx 源码树（LLM 窄口），同源口径。
    "semantic": frozenset({"java_source_patterns"}),
}

# (pack scope 字符串形态, 所需内容类) — 先匹配更具体的形态。
# `binary_content` 故意无面可满足：任何判据要求原始二进制深检的记录（3.5.6 的
# lib/** 私钥面）在期1 无法关闭负面结论 → 未定 + 缺口声明 —— 这正是账本
# kind=open 的机器化表达（E2E-02），不是特判。
_SCOPE_CLASS_HINTS: tuple[tuple[str, str], ...] = (
    ("lib/**/*.so（strings）", "native_strings"),
    ("lib/**/*.so(strings)", "native_strings"),
    ("*.dex（strings）", "dex_text"),
    ("*.dex(strings)", "dex_text"),
    ("lib/**", "binary_content"),
    ("*.dex", "binary_content"),
    ("assets/**", "text_content"),
    ("res/**", "text_content"),
    ("res/values/", "text_content"),
    ("res/xml/", "text_content"),
    ("META-INF/**", "zip_entries"),
    ("APK 根目录", "zip_entries"),
    ("根目录 *.cer", "cert_content"),
)


def _iter_scope_strings(record: "BaselineRecord") -> list[str]:
    """All scope-glob-ish strings declared in the record's detector spec."""
    out: list[str] = []
    for key in ("scope", "file_targets"):
        value = record.detectors.get(key)
        if isinstance(value, list):
            out.extend(str(v) for v in value)
    return out


def required_content_classes(record: "BaselineRecord") -> frozenset[str]:
    """Content classes the record's negative conclusion must cover (W6 payload).

    Derived from pack scope globs — no per-record hardcoding. Records without
    scope globs (presence 类) require no content classes: their W6 reduces to
    gate-A surface completeness.
    """
    required: set[str] = set()
    for scope_string in _iter_scope_strings(record):
        for hint, klass in _SCOPE_CLASS_HINTS:
            if hint in scope_string:
                required.add(klass)
                break  # 每条 scope 串只取最具体的一个类
    return frozenset(required)


def class_coverage(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
) -> dict[str, bool]:
    """For each required class: is it covered by a declared, successful,
    class-untruncated surface? (matrix W6 consumes this.)"""
    coverage: dict[str, bool] = {}
    for klass in required_content_classes(record):
        ok = False
        for sid in record.evidence_surfaces:
            if klass not in SURFACE_COVERS.get(sid, frozenset()):
                continue
            result = surfaces.get(sid)
            if result is None or result.state != "success":
                continue
            truncated_classes = result.scope.get("truncated_classes")
            if result.truncated and truncated_classes is None:
                continue  # 无细分信息 → 保守：整面截断挡住该类
            if truncated_classes and klass in truncated_classes:
                continue
            ok = True
            break
        coverage[klass] = ok
    return coverage


# ── 3.3.1 caliber（A1/E9，pack rev3 前的临时口径）────────────────────────────

#: field-key markers whose presence means *crypto* key material (JR/T §5.4
#: narrow caliber). Everything else (appSecret/apiKey/Basic…) is an
#: app-credential → chapter ②, NOT a 3.3.1 matrix-row hit.
CRYPTO_CALIBER_KEY_MARKERS = ("privatekey", "private_key", "secretkey", "secret_key",
                              "aeskey", "deskey", "rsakey", "pkcs")


def _is_crypto_caliber(field_label: str) -> bool:
    lowered = field_label.lower()
    return any(marker in lowered for marker in CRYPTO_CALIBER_KEY_MARKERS)


# ── Basis evaluators ─────────────────────────────────────────────────────────
#
# Signature: fn(record, surfaces, ctx, outcome) -> list[Hit] for ONE detector (named by
# the basis). Special multi-detector records go through RECORD_DETECTORS.

BasisEvaluator = Callable[..., dict[str, list[Hit]]]


def _hits(record, detector: str, hits: list[Hit]) -> dict[str, list[Hit]]:
    return {detector: hits} if hits else {}


def _presence(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """存在性口径（§5.2）：防护代码命中即 Hit。

    判据字面量来自 pack（record.detectors 的清单值），匹配机制在 smali 面
    （ctx.scan_specs 注入 → literal_matches）。本函数只做 literal→Hit 的
    语义组装（归属从面的 match 载荷透传，§6.6 标注不过滤）。

    Provisional: 3.1.6 另消费 elf `anti_debug_hits`（slice-1 baked lists，
    D19 迁移债见模块 docstring）。dart/pub 池随对应面落地接入。
    """
    hits: list[Hit] = []
    literals = collect_literals(record.detectors)
    if record.item_id == "3.1.6":
        # smali 路径同受意图判据约束：fork/wait 等短 token（及其子串形态）
        # 不得垫「安全」——与 elf 路径同一拍板（test-plan-2.1.4 §0）
        literals = [lit for lit in literals if lit in ANTI_DEBUG_INTENT]
    smali = surfaces.get("smali")
    if smali is not None and smali.state == "success":
        matches = smali.facts.get("literal_matches", {})
        if record.item_id in SELF_CHECK_FORM_RECORDS:
            # rev8/R1：3.1.1/3.1.2 窄读形态过滤（鉴权转发 ≠ 自校验，D-A2-6）
            hits.extend(_self_check_form_hits(record, literals, matches, outcome))
        elif record.item_id in API_VALUE_CONJUNCTION_RECORDS:
            # rev9/R1：3.1.4/3.1.8/3.1.9 值域词 × 判据 API 同文件合取
            hits.extend(_api_value_conjunction_hits(record, literals, matches, outcome))
        else:
            for literal in literals:
                for match in matches.get(literal, [])[:3]:
                    hits.append(Hit(
                        record_id=record.item_id, detector="presence", surface_id="smali",
                        kind="presence_literal", location=match["loc"],
                        evidence_ref=f"literal={literal!r} domain={match.get('domain', '?')}",
                        ownership=match.get("ownership", "unknown"),
                    ))
    elf = surfaces.get("elf")
    if elf is not None and elf.state == "success" and record.item_id == "3.1.6":
        # 意图信号过滤（2026-09-22 初拍板 → rev8 拍板① B-lite 库级防御上下文
        # 共现）。历史：初版任何符号/字符串都计 → gpcclient 首跑 34 假命中；
        # 「ptrace/inotify 前缀 OR 任意 strings」治了噪音却开了假安全向量
        # （崩溃库 ptrace 计防护）；2.1.4「TracerPid 裸串=意图信号」又被
        # D-A2-2 字节证伪（NIM/崩溃报告输出标签）。现判据：意图信号 ×
        # 共现规则（TracerPid 须同 .so ptrace 系防御符号/串；PTRACE_TRACEME/
        # frida 族豁免）。排除一律落 notes（never silent）。
        excluded_no_intent: list[str] = []
        excluded_no_context: list[str] = []
        for entry in elf.facts.get("anti_debug_hits", []):
            symbols = [str(s) for s in entry.get("symbols", [])]
            strings = [str(s) for s in entry.get("strings", [])]
            path = str(entry.get("path", "?"))
            intent = sorted(set(strings) & ANTI_DEBUG_INTENT)
            if not intent:
                excluded_no_intent.append(path)
                continue
            unconditional = sorted(set(intent) & COOCCURRENCE_EXEMPT_INTENT)
            needs_context = sorted(set(intent) - COOCCURRENCE_EXEMPT_INTENT)
            context = sorted((set(symbols) | set(strings)) & PTRACE_DEFENSE_CONTEXT)
            counted = list(unconditional)
            if needs_context:
                if context:
                    counted.extend(needs_context)
                else:
                    excluded_no_context.append(path)
            if not counted:
                continue
            hits.append(Hit(
                record_id=record.item_id, detector="presence", surface_id="elf",
                kind="native_anti_debug", location=path,
                evidence_ref=(f"intent={counted}"
                              + (f" context={context}" if context else "")
                              + f" symbols={symbols[:3]} strings={strings[:3]}"),
                ownership="unknown",  # .so 归属待 smali/native 归属面细化
            ))
        if excluded_no_intent:
            outcome.notes.append(
                f"3.1.6：{len(excluded_no_intent)} 个 .so 有反调试相关符号/通用内省串但无意图信号"
                f"（TracerPid/PTRACE_TRACEME/frida 族），不计防护（崩溃/监控库常态形态）："
                + "、".join(sorted(set(excluded_no_intent))[:5])
            )
        if excluded_no_context:
            outcome.notes.append(
                f"3.1.6：{len(excluded_no_context)} 个 .so 命中 TracerPid 但同库无 ptrace 系"
                f"防御符号/串共现（B-lite 库级防御上下文共现，rev8 拍板①）——监控/崩溃报告"
                f"输出标签形态（D-A2-2），不计防护："
                + "、".join(sorted(set(excluded_no_context))[:5])
            )
    return _hits(record, "presence", hits)


def collect_literals(detectors_spec: Any) -> list[str]:
    """record.detectors 里全部清单字面量（递归取 list 内字符串，标量是规则
    描述不参与匹配）。排序保证确定性（验收门 4）。"""
    out: set[str] = set()

    def walk(node: Any) -> None:
        if isinstance(node, list):
            for entry in node:
                if isinstance(entry, str) and entry.strip():
                    out.add(entry)
                elif isinstance(entry, (dict, list)):
                    walk(entry)
        elif isinstance(node, dict):
            for value in node.values():
                walk(value)

    walk(detectors_spec)
    return sorted(out)


#: 需要判据注入（ctx.scan_specs）的字面量扫描面
LITERAL_SCANNING_SURFACES = ("smali", "dart_surface", "pub_deps")

#: 机制字面量：Android/smali **格式事实**（API 名、描述子片段），与 PEM_MARKERS、
#: DEX 魔数同类 —— 由外部格式规范决定而非甲方约定，豁免「清单进 pack」（D19
#: 管的是判据内容）。3.5.5 的文件级合取需要这两个 token 在 smali 面可匹配。
MECHANISM_LITERALS: dict[str, frozenset[str]] = {
    "smali": frozenset({"onReceivedSslError", "SslErrorHandler;->proceed"}),
}

#: 3.1.6 frida 族意图信号（rev8/R2，D-A2-5/N26）：frida 生态工具工件名。
#: 活体实锤 = libtiny_magic.so（百度 mshield）strstr(栈缓冲,"frida") 检测例程
#: （GAP-9 指令级 xref）。不受 B-lite 共现约束（豁免见 COOCCURRENCE_EXEMPT_INTENT）。
#: ⚠️ 三落点耦合：本集合 + pack 3.1.6 detectors.strings（rev8）+ surfaces/elf.py
#: ANTI_DEBUG_STRINGS（提取侧）——单动一处无效（R2 红基线实证）。裸词 frida 的
#: 词边界防 blackfriday/Friday 子串假阳（N18，B3 同款）在两个提取面各自落实。
FRIDA_FAMILY_INTENT: frozenset[str] = frozenset({
    "frida", "frida-server", "frida-agent", "frida-gadget",
    "gum-js-loop", "linjector", "re.frida.server",
})

#: 3.1.6 反调试**意图信号**（2026-09-22 初拍板 → rev8/2026-09-24 修订）。
#: 历史：2.1.4 曾定「TracerPid 裸串=意图信号」——被双样本字节证伪（D-A2-2：
#: NIM libhigh_available_android.so 的 "TracerPid:" 是 aws-c-common 崩溃报告
#: **输出标签**，与浙里报/gpcclient 双样本同位次 39,957）。rev8 拍板① =
#: 候选 B（B-lite 库级防御上下文共现）：TracerPid 仅当同一 .so 含 ptrace 系
#: 防御符号/串才计；串形态（冒号与否）不作判别键——候选 A 有语义反例（真检测
#: 解析 /proc/self/status 的标准 token 恰是 "TracerPid:" 带冒号）。
#: PTRACE_TRACEME 自占与 frida 族不受共现约束。裸 ptrace 符号与 /proc/self/*
#: 通用内省串**不计**（崩溃/监控库常态，2.1.4 判据保留）。归属不过滤：采购的
#: 三方安全 SDK 防护凭意图信号照计（§6.6，与 3.1.5 壳清单机制一致）。
ANTI_DEBUG_INTENT: frozenset[str] = (
    frozenset({"TracerPid", "PTRACE_TRACEME"}) | FRIDA_FAMILY_INTENT
)

#: B-lite 共现判键：ptrace 系防御符号/串（Linux ABI 常量名 = 格式事实，D19
#: MECHANISM 豁免，与 TracerPid 字段名同类）。已知局限（拍板①入账，plan §7）：
#: 库粒度代理——「同库既有崩溃处理 ptrace 又打印 TracerPid」第三形态会误计；
#: 指令级 xref（GAP-9d 工具链已沉淀）留作人工裁决增强，不产品化（GAP-9 三坑）。
PTRACE_DEFENSE_CONTEXT: frozenset[str] = frozenset({
    "ptrace", "PTRACE_TRACEME", "PTRACE_ATTACH", "PTRACE_DETACH",
    "PTRACE_PEEKDATA", "PTRACE_POKEDATA",
})

#: 共现豁免（拍板①明文）：PTRACE_TRACEME 自占 = 直接防御动作；frida 族 =
#: 活体反 frida 检测例程标记（N26 实锤），均无需防御上下文佐证。
COOCCURRENCE_EXEMPT_INTENT: frozenset[str] = (
    frozenset({"PTRACE_TRACEME"}) | FRIDA_FAMILY_INTENT
)

#: 3.1.1/3.1.2 窄读形态过滤（rev8/R1，D-A2-6/冲突登记册 ⚡）：真值裁决 =
#: 「检测对方是否可信」（平台鉴权转发）≠「检测自己是否被魔改」（自校验比对）。
#: 活体：浙里报 hits=71/27 全部为 sharesdk 签名外送 / baidu AK hashCode 鉴权 /
#: R8 plumbing 桥形态（N16）——宽清单任一 API 触碰即计防护 = hit_is_safe
#: 致死方向（假安全）。计入形态（契约 §11）：同文件自校验比对（摘要/签名 API
#: × checkSign·verifyApk·tamper 类关键词**同文件合取**）/ 完整性·壳 SDK 类名
#: （防护存在本身）/ 硬编码摘要常量邻近（机制未落地——缺口为假风险方向 =
#: 保守，入账 plan §7）。排除一律落 notes（never silent，G3 同型）。
SELF_CHECK_FORM_RECORDS: frozenset[str] = frozenset({"3.1.1", "3.1.2"})
#: pack detectors 键 → 形态语义：verb（检查动词，A 域 string 命中才认证文件）/
#: protection（SDK 类名，自证防护存在）/ 其余键（apis/digest_algos/通用名词
#: keywords/flutter_plugins）= 形态依赖，仅在已认证文件内计入。键名即 pack
#: 判据结构，改键 = 判据变更需同 rev（版本纪律）。认证集收紧依据 = A2 红线
#: 活体教训（E2E-02' 首跑，2026-09-24）：通用名词 cert/sign/signature 会给
#: androidx 签名 plumbing（PackageInfoCompat 日志文案）发通行证 = 假安全。
_SELF_CHECK_VERB_KEYS = ("self_check_verbs",)
_SELF_CHECK_NOUN_KEYS = ("integrity_keywords_in_channel_names", "channel_keywords")
_SELF_CHECK_PROTECTION_KEYS = ("shell_or_integrity_sdk_classes",)


def _literals_under_keys(detectors: Any, keys: tuple[str, ...]) -> set[str]:
    out: set[str] = set()
    if isinstance(detectors, dict):
        for key in keys:
            if key in detectors:
                out.update(collect_literals(detectors[key]))
    return out


def _self_check_form_hits(record, literals, matches, outcome) -> list[Hit]:
    """R1：3.1.1/3.1.2 smali 命中的 per-file 形态过滤（同文件合取；
    per-file join 先例 = BT-UT-01 归属修复）。

    认证集（冻结计划 §1 R1「checkSign·verifyApk·tamper 类关键词」+ A2 红线
    活体教训收紧，2026-09-24）：
    - **完整性/壳 SDK 类名**（protection）：防护存在自证，无条件认证+计入；
    - **检查动词**（pack `self_check_verbs`）× **真 API**（apis/digest_algos
      等形态依赖键）**同文件合取**才认证，且动词仅 **A 域 string 命中**算数
      （词边界保护）。三条活体教训：① 通用名词（cert/sign/signature——如
      androidx PackageInfoCompat 日志文案 "SHA256 cert checking" 的 \\bcert\\b
      命中）**不认证**，否则平台签名 plumbing 借名词复活假安全（E2E-02'
      首跑 3.1.2=安全≠真值风险 实锤，N8「fq2 族=R8 androidx 桥」的非混淆
      孪生）；② B 域 ref 子串**不认证**——「checkSign」≥8 字符有 B 域子串
      形态，WXAPI「checkSignature」平台鉴权（P1 明文排除）会借子串认证
      （N18/B3 同族泄漏）；③ 合取两侧须来自**不同桶**——anet 网络库
      dispatch/b.smali 的 "checkSign" 是 ALog.e **日志标签**（网络响应验签 =
      P1「检测对方可信」鉴权类），若动词自身 ref 命中可充当合取另一侧，
      动词×动词自我合取会让零 API 文件通过（双样本 3.1.1 实证 hits 全为
      checkSign 自配对）。名词桶同不算 API 侧。假阴性=假风险方向，保守
      不致死（plan §7 入账）。
    - 其余（签名/摘要 API、通用名词、ref 域动词）= 形态依赖：仅在已认证
      文件内计入。排除文件落 notes（never silent）。
    """
    verbs = _literals_under_keys(record.detectors, _SELF_CHECK_VERB_KEYS)
    protection = _literals_under_keys(record.detectors, _SELF_CHECK_PROTECTION_KEYS)
    nouns = _literals_under_keys(record.detectors, _SELF_CHECK_NOUN_KEYS) - verbs
    per_file: dict[str, dict[str, list[Hit]]] = {}
    verb_string_seen: set[str] = set()
    for literal in literals:                       # collect_literals 已排序 → 确定性
        for match in matches.get(literal, [])[:3]:
            loc = match["loc"]
            file_key = loc.rsplit(":", 1)[0]
            hit = Hit(
                record_id=record.item_id, detector="presence", surface_id="smali",
                kind="presence_literal", location=loc,
                evidence_ref=f"literal={literal!r} domain={match.get('domain', '?')}",
                ownership=match.get("ownership", "unknown"),
            )
            if literal in protection:
                bucket = "protection"
            elif literal in verbs:
                bucket = "verb"
                if match.get("domain") == "string":   # A 域词边界才认证（教训②）
                    verb_string_seen.add(file_key)
            elif literal in nouns:
                bucket = "noun"                       # 通用名词：不认证（教训①）
            else:
                bucket = "api"                        # 形态依赖：合取的 API 侧
            per_file.setdefault(
                file_key, {"protection": [], "verb": [], "noun": [], "api": []}
            )[bucket].append(hit)
    hits: list[Hit] = []
    excluded: list[str] = []
    for file_key in sorted(per_file):
        buckets = per_file[file_key]
        if buckets["protection"] or (file_key in verb_string_seen and buckets["api"]):
            hits.extend(buckets["protection"] + buckets["verb"]
                        + buckets["noun"] + buckets["api"])
        else:
            excluded.append(file_key)
    if excluded:
        outcome.notes.append(
            f"{record.item_id}：{len(excluded)} 个文件命中签名/完整性 API 或孤立关键词，"
            f"但无同文件自校验比对形态（摘要/签名 API × checkSign·verifyApk·tamper 类"
            f"检查动词〔A 域词边界命中〕合取，或完整性/壳 SDK 类名），窄读裁决为平台"
            f"鉴权/plumbing 转发形态（D-A2-6），不计防护：" + "、".join(excluded[:5])
        )
    return hits


#: 3.1.4/3.1.8/3.1.9 窄读（rev9/R1，test-plan-rev9-narrow-read.md §0）：值域词
#: 撤出独立匹配，须同文件判据 API 合取；高特异性清单独立计入（§11.4 通则
#: 强证据第 2 条）。活体：10-08 三 App 假安全（job 99062d/c65d6a/5ae8f6）——
#: first_party hits=0，「安全」全由三方 SDK 日常词 any-match 支撑（umeng
#: Build.MODEL / 'unknown'/'sdk'/'which'/'eng'）。机制同构 rev8
#: `_self_check_form_hits`（per-file 分桶 + 合取 + 排除落 notes）。
API_VALUE_CONJUNCTION_RECORDS: frozenset[str] = frozenset({"3.1.4", "3.1.8", "3.1.9"})
#: pack detectors 键 → 合取语义（键名即判据结构，改键 = 判据变更需同 rev）：
#: - value：值域词（日常词，独立命中 = 噪音方向致死〔假安全〕，须合取）
#: - api：判据 API（检测意图侧——Build.*/Debug.*/exec/exists 等，合取左侧）
#: - high：高特异性清单（独立计入，§11.4 强证据：emulator_files/su_paths/
#:   root_packages——误报概率可忽略）
#: 其余键（flutter_plugins/proc_markers/telephony_markers/jdwp/native_side/
#: system_properties 里的 'ro.debuggable' 等值域属性）按 value 处理——
#: sensor_rule 等标量是规则描述不参与匹配（collect_literals 不取标量）。
_CONJUNCTION_VALUE_KEYS: dict[str, tuple[str, ...]] = {
    "3.1.4": ("build_type_values_flagged", "system_properties"),
    "3.1.8": ("build_values", "system_properties", "proc_markers", "telephony_markers"),
    "3.1.9": ("binaries", "commands", "system_properties"),
}
#: 3.1.4 的 apis 桶按检测语义分两档（rev9/R2，A2 真值仲裁）：强检测 API
#: （isDebuggerConnected/waitingForDebugger/VMDebug——显式调试器检测语义，
#: mshield 活体）独立计入（high）；泛读（ApplicationInfo.flags/Build.TYPE/
#: Thread.getAllStackTraces——崩溃库/日常代码常态触碰）须合取（api）。
#: jdwp 标识词（JDWP/jdwp）= 检测意图明确，升 high。
_CONJUNCTION_API_KEYS: dict[str, tuple[str, ...]] = {
    "3.1.4": (),  # 强检测 API 由 _STRONG_DEBUG_API_WORDS 承载（按词分档，不按键）
    "3.1.8": ("build_fields", "apis"),
    "3.1.9": ("apis",),
}
_CONJUNCTION_HIGH_KEYS: dict[str, tuple[str, ...]] = {
    "3.1.4": ("flutter_plugins",),  # jdwp 键内混档：JDWP/jdwp 标识词升 high（词级判别），
                                     # Thread.getAllStackTraces/getThreadGroup 泛读留合取
    "3.1.8": ("emulator_files", "flutter_plugins"),
    "3.1.9": ("su_paths", "root_packages", "flutter_plugins"),
}
#: 3.1.4 apis 桶内的**强检测**词（rev9/R2，独立计入）：显式调试器检测
#: 语义。R2 红基线 = A2 3.1.4 真值锚（com.baidu.mshield MsConfig 的
#: isDebuggerConnected 单 ref）——泛读词（ApplicationInfo.flags/Build.TYPE/
#: Debug.threadCpuTimeNanos——性能采样常态）留在合取左侧。
_STRONG_DEBUG_API_WORDS: frozenset[str] = frozenset({
    "android.os.Debug.isDebuggerConnected", "Debug.isDebuggerConnected",
    "android.os.Debug.waitingForDebugger", "Debug.waitingForDebugger",
    "dalvik.system.VMDebug",
})
#: 3.1.4 native_side 意图判据（rev9/R3，3.1.6 拍板同款）：TracerPid =
#: 意图信号（独立计入）；/proc/self/status = 通用内省串（崩溃库常态，
#: 须与意图信号同文件合取才计——native_side 键内的区分不走 pack 键
#: 结构，走词级判别：TracerPid ∈ ANTI_DEBUG_INTENT 复用）。
_314_NATIVE_INTENT_WORDS: frozenset[str] = frozenset({"TracerPid"})
#: 3.1.4 jdwp_thread_detection 键内的**标识词**（升 high）：JDWP 协议名
#: 自证检测意图。Thread.getAllStackTraces/getThreadGroup = 崩溃/监控库
#: 常态 API（R2-c 红基线：小米 CrashHandler 活体形态），留合取左侧
#: （该键整体不在 value/api/high 任一映射 → 落保守缺省 value 桶 →
#: 孤立命中被排除，须同文件强 API 合取）。
_314_JDWP_MARKER_WORDS: frozenset[str] = frozenset({"JDWP", "jdwp"})


def _api_value_conjunction_hits(record, literals, matches, outcome) -> list[Hit]:
    """rev9/R1：3.1.4/3.1.8/3.1.9 smali 命中的 per-file 合取过滤。

    认证形态（§11.4 双证据晋级通则的机械落地）：
    - **高特异性清单**（emulator_files/su_paths/root_packages/flutter_plugins）
      独立计入——误报概率可忽略（A2 3.1.9 libtiny_magic su 检测表即此形态，
      一刀切合取会误杀真防护，R1b 边界）；
    - **值域词 × 判据 API 同文件合取**才计入（Build.MODEL 读 × 'sdk' 值）；
      孤立值域词（umeng AnalyticsConfig 的 'sdk'）排除。
    排除文件落 notes（never silent，G3/R1b 同型）。
    """
    rid = record.item_id
    value_words = _literals_under_keys(record.detectors, _CONJUNCTION_VALUE_KEYS[rid])
    api_words = _literals_under_keys(record.detectors, _CONJUNCTION_API_KEYS[rid])
    high_words = _literals_under_keys(record.detectors, _CONJUNCTION_HIGH_KEYS[rid])
    per_file: dict[str, dict[str, list[Hit]]] = {}
    for literal in literals:                       # collect_literals 已排序 → 确定性
        for match in matches.get(literal, [])[:3]:
            loc = match["loc"]
            file_key = loc.rsplit(":", 1)[0]
            hit = Hit(
                record_id=rid, detector="presence", surface_id="smali",
                kind="presence_literal", location=loc,
                evidence_ref=f"literal={literal!r} domain={match.get('domain', '?')}",
                ownership=match.get("ownership", "unknown"),
            )
            if literal in high_words:
                bucket = "high"
            elif rid == "3.1.4" and (
                    literal in _STRONG_DEBUG_API_WORDS
                    or literal in _314_NATIVE_INTENT_WORDS
                    or literal in _314_JDWP_MARKER_WORDS):
                bucket = "high"       # R2/R3：强检测 API / TracerPid / JDWP 标识独立计入
            elif literal in value_words:
                bucket = "value"
            elif literal in api_words:
                bucket = "api"
            else:
                bucket = "value"   # 未知键的保守缺省：当值域词处理（窄读不对称）
            per_file.setdefault(
                file_key, {"high": [], "value": [], "api": []}
            )[bucket].append(hit)
    hits: list[Hit] = []
    excluded: list[str] = []
    for file_key in sorted(per_file):
        buckets = per_file[file_key]
        if buckets["high"] or (buckets["value"] and buckets["api"]):
            hits.extend(buckets["high"] + buckets["value"] + buckets["api"])
        else:
            excluded.append(file_key)
    if excluded:
        outcome.notes.append(
            f"{rid}：{len(excluded)} 个文件命中孤立值域词（sdk/unknown/which/eng 类"
            f"日常词）或孤立 API 触碰，但无同文件「判据 API × 值域」合取形态，"
            f"窄读裁决为三方 SDK 日常触碰（rev9，10-08 三 App 假安全根因），"
            f"不计防护：" + "、".join(excluded[:5])
        )
    return hits


def collect_scan_specs(pack: Any, current_phase: int) -> dict[str, frozenset[str]]:
    """runner 侧收集：每个字面量扫描面 ← 声明它的全部当期记录的字面量并集
    （+ 机制字面量）。

    面拿到的是匿名字符串集合（不知道记录），literal→record 的 join 在
    detect() 里完成 —— 判据知识不进 surface（design §11.1 Q2）。
    """
    specs: dict[str, set[str]] = {sid: set() for sid in LITERAL_SCANNING_SURFACES}
    for record in pack.records:
        if record.phase is None or record.phase > current_phase:
            continue
        literals = collect_literals(record.detectors)
        for sid in record.evidence_surfaces:
            if sid in specs:
                specs[sid].update(literals)
    for sid, mechanism in MECHANISM_LITERALS.items():
        specs.setdefault(sid, set()).update(mechanism)
    return {sid: frozenset(literals) for sid, literals in specs.items()}


def _artifact_313(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.1.3 DEX 加密程度（hit_is_safe：壳特征/加密 DEX 命中 = 防护存在）。"""
    hits: list[Hit] = []
    dex = surfaces.get("dex")
    if dex is not None and dex.state == "success" and dex.facts.get("packed"):
        verdict = dex.facts.get("verdict", {})
        hits.append(Hit(
            record_id=record.item_id, detector="artifact", surface_id="dex",
            kind="packer_detected", location=verdict.get("evidence", "classes*.dex"),
            evidence_ref=f"packed={verdict.get('reason', 'dual-source rule §4')}",
            detail={"confidence": dex.facts.get("confidence", "")},
        ))
    return hits


def _artifact_315(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.1.5 Native 加固（hit_is_safe）。

    防护命中 = Dart 快照 obfuscate 开启 / 壳 .so 特征。⚠️ 单纯 stripped 不算
    加固（release 构建默认 strip；gpcclient 真值：libapp.so 未混淆 → 风险，
    若把三方 .so 的 strip 算防护会翻转真值）。三方引擎 .so（libflutter 等）
    不算一方防护。

    obfuscate 信号来自 ctx 通道（flutter_detect，build_context 恒成功执行）——
    3.1.5 的 pack 面清单（elf, apk_zip）不含 dart_surface，归因到 ctx 通道是
    诚实的（matrix 会把 flutter_detect 加进该行 surfaces_used）。
    """
    hits: list[Hit] = []
    flags = (ctx.flutter.snapshot_flags or {}) if ctx.flutter.is_flutter else {}
    if flags.get("obfuscate"):
        hits.append(Hit(
            record_id=record.item_id, detector="artifact", surface_id="flutter_detect",
            kind="dart_obfuscated", location="libapp.so snapshot flags",
            evidence_ref="snapshot_flags.obfuscate=true",
        ))
    dex = surfaces.get("dex")
    if dex is not None and dex.state == "success":
        for shell in dex.facts.get("verdict", {}).get("shell_so_matches", []) or []:
            hits.append(Hit(
                record_id=record.item_id, detector="artifact", surface_id="dex",
                kind="shell_so", location=str(shell), evidence_ref="壳 .so 特征命中",
            ))
    return hits


def _artifact_331(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.3.1 密钥硬编码 — crypto caliber only（A1/E9）。

    appSecret/apiKey 类明文凭据 → chapter2（漏洞清单第②章 feed），绝不作为
    本矩阵行的 Hit：gpcclient 真值 expected=安全 而 V1 有 10+ 组 appSecret，
    混淆两者会直接翻转账本（IT-16 语义守护的口径）。

    keystore 文件（.bks/.jks）**不是硬编码密钥判据**（有口令保护、多为 SDK
    信任库）——记 artifact 注记供报告呈现，不产 Hit。gpcclient 首跑教训：
    把华为 grs/hms 信任库 .bks 当 crypto 命中会把 expected=安全 翻成风险。
    """
    hits: list[Hit] = []
    zip_result = surfaces.get("apk_zip")
    if zip_result is not None and zip_result.state == "success":
        for cert in zip_result.facts.get("certificates", []):
            if cert.get("kind") == "private_key":
                hits.append(Hit(
                    record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                    kind="crypto_key_material", location=cert["path"],
                    evidence_ref=f"private_key ext={cert['ext']} pem_marker={cert.get('pem_marker', '')}",
                ))
            elif cert.get("kind") == "keystore":
                outcome.notes.append(
                    f"keystore 工件（非硬编码密钥判据，内容未深检）: {cert['path']}")
        for cred in zip_result.facts.get("credentials", []):
            field_path = str(cred.get("field_path", cred.get("field", cred.get("label", ""))))
            leaf = field_path.rsplit(".", 1)[-1]
            ref = f"field={field_path} sha256_12={cred.get('sha256_12', '')}"
            if _is_crypto_caliber(leaf) or _is_crypto_caliber(field_path):
                hits.append(Hit(
                    record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                    kind="crypto_key_hardcoded", location=cred.get("path", ""),
                    evidence_ref=ref,
                ))
            else:
                # V1 形态：真实漏洞，但属第②章而非 3.3.1 矩阵行（A1/E9）
                outcome.chapter2.append(Hit(
                    record_id="chapter2", detector="credential_enumeration",
                    surface_id="apk_zip", kind="credential_appsecret",
                    location=cred.get("path", ""), evidence_ref=ref,
                ))
    return hits


def _artifact_356(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.5.6 证书明文存储（hit_is_risk）。

    pack severity_rule 口径：**私钥**（.key/.p12/.pfx/PEM PRIVATE KEY 段）=
    风险 Hit；公钥证书 = safe artifact（只记注记，§6.1 两类区分，默安 3.5.6
    教训）；keystore（.bks/.jks）**不在风险判据内**（有口令保护、多为 SDK
    信任库）——记注记 + 归 binary_content 缺口（内容未深检 → W6 挡负面 →
    未检测，正是账本 kind=open 的机器化形态）。gpcclient 首跑教训：把华为
    grs/hms .bks 与云信 .jks 当 Hit 会把 open 项错判成「风险」。
    """
    hits: list[Hit] = []
    zip_result = surfaces.get("apk_zip")
    if zip_result is not None and zip_result.state == "success":
        for cert in zip_result.facts.get("certificates", []):
            if cert.get("kind") == "private_key":
                hits.append(Hit(
                    record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                    kind="private_key", location=cert["path"],
                    evidence_ref=f"ext={cert['ext']} pem_marker={cert.get('pem_marker', '')}",
                ))
            elif cert.get("kind") == "keystore":
                outcome.notes.append(
                    f"keystore 工件（非风险判据；内容未深检，归 binary_content 缺口）: "
                    f"{cert['path']} ext={cert['ext']}")
            else:
                outcome.notes.append(
                    f"公钥证书（safe artifact，§6.1 只记不触发风险）: "
                    f"{cert['path']} ext={cert['ext']}")
    return hits


def _artifact_generic_urls(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.7.3 URL 硬编码：apk_zip urls + private_hosts。"""
    hits: list[Hit] = []
    zip_result = surfaces.get("apk_zip")
    if zip_result is not None and zip_result.state == "success":
        for url in zip_result.facts.get("urls", []):
            hits.append(Hit(
                record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                kind="hardcoded_url", location=url.get("path", ""),
                evidence_ref=url.get("url", ""),
            ))
        for host in zip_result.facts.get("private_hosts", []):
            hits.append(Hit(
                record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                kind="internal_endpoint", location=host.get("path", ""),
                evidence_ref=host.get("ip", ""),
                detail={"severity_note": "内网/私有地址入生产包，flag higher（pack detectors）"},
            ))
    return hits


def _artifact_generic_test_info(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.7.4 测试信息泄露（artifact 部分）：apk_zip test_info + private_hosts。"""
    hits: list[Hit] = []
    zip_result = surfaces.get("apk_zip")
    if zip_result is not None and zip_result.state == "success":
        for entry in zip_result.facts.get("test_info", []):
            hits.append(Hit(
                record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                kind="test_info", location=entry.get("path", ""),
                evidence_ref=f"keywords={entry.get('keywords')} matched_by={entry.get('matched_by')}",
            ))
        for host in zip_result.facts.get("private_hosts", []):
            hits.append(Hit(
                record_id=record.item_id, detector="artifact", surface_id="apk_zip",
                kind="internal_test_endpoint", location=host.get("path", ""),
                evidence_ref=f"内网地址 {host.get('ip', '')}（test_info 判据同源，pack private_hosts）",
            ))
    return hits


def _not_applicable_375(record, surfaces, ctx) -> list[Hit]:
    """3.7.5 非 Flutter 分支：缺 __stack_chk_fail 的真实 C/C++ .so = Hit
    （A18/D21：hit_is_risk，命中 = 存在未保护 native 库）。Flutter 分支由
    matrix 按 tier 特例处理，不产 Hit。"""
    hits: list[Hit] = []
    elf = surfaces.get("elf")
    if elf is not None and elf.state == "success" and not ctx.flutter.is_flutter:
        for path in elf.facts.get("libs_without_stack_chk", []):
            hits.append(Hit(
                record_id=record.item_id, detector="not_applicable", surface_id="elf",
                kind="unprotected_native_lib", location=path,
                evidence_ref="dynsym 无 __stack_chk_fail（checksec 语义，O5/D21）",
            ))
    return hits


def _none_317(record, surfaces, ctx) -> list[Hit]:
    """3.1.7 动态注入（proxy）：pack 六组字面量 → 只产 clues。

    Phase-1 skeleton: elf anti-debug strings 池里匹配 frida/xposed/substrate
    组字面量；smali/dart 池随对应面落地接入。
    """
    clues: list[Hit] = []
    groups = {k: v for k, v in record.detectors.items() if isinstance(v, list)}
    elf = surfaces.get("elf")
    if elf is not None and elf.state == "success":
        pool: list[str] = []
        for entry in elf.facts.get("anti_debug_hits", []):
            pool.extend(entry.get("symbols", []))
            pool.extend(entry.get("strings", []))
        for lib in elf.facts.get("libraries", []):
            pool.extend(lib.get("symbol_names_sample", []))
        for group, literals in groups.items():
            for literal in literals:
                needle = str(literal).lower()
                if any(needle in text.lower() for text in pool):
                    clues.append(Hit(
                        record_id=record.item_id, detector=group, surface_id="elf",
                        kind="injection_clue", location="elf strings/symbols",
                        evidence_ref=f"group={group} literal={literal}",
                    ))
    return clues


def _artifact(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """artifact 基础的记录级分派。3.7.6（apksigner）等随面落地补充。"""
    table: dict[str, Callable[..., list[Hit]]] = {
        "3.1.3": _artifact_313,
        "3.1.5": _artifact_315,
        "3.5.6": _artifact_356,
        "3.7.3": _artifact_generic_urls,
        "3.7.4": _artifact_generic_test_info,
        "3.7.6": _artifact_376,
    }
    fn = table.get(record.item_id)
    return _hits(record, "artifact", fn(record, surfaces, ctx, outcome) if fn else [])


def _not_applicable(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    return _hits(record, "not_applicable", _not_applicable_375(record, surfaces, ctx))


def _none(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    return _hits(record, "none", _none_317(record, surfaces, ctx))


def _config_372(record, surfaces, ctx) -> list[Hit]:
    """3.7.2 备份开关：allowBackup 未关死（true 或未声明——平台默认 true）= Hit。"""
    aapt2 = surfaces.get("aapt2")
    if aapt2 is None or aapt2.state != "success":
        return []
    allow_backup = aapt2.facts.get("allow_backup")
    if allow_backup is False:
        return []
    return [Hit(
        record_id=record.item_id, detector="config", surface_id="aapt2",
        kind="allow_backup_enabled", location="AndroidManifest.xml application",
        evidence_ref=("android:allowBackup=true" if allow_backup
                      else "allowBackup 未声明（平台默认 true）"),
        detail={"inferred_from_default": allow_backup is None},
    )]


def _config_343(record, surfaces, ctx) -> list[Hit]:
    """3.4.3 导出 Provider 无 permission 保护 = Hit（3.4.1/3.4.2 的 config 前置线索同源）。"""
    aapt2 = surfaces.get("aapt2")
    if aapt2 is None or aapt2.state != "success":
        return []
    hits = []
    for provider in aapt2.facts.get("exported_providers", []):
        protected = any(provider.get(key) for key in ("permission", "read_permission", "write_permission"))
        if not protected:
            hits.append(Hit(
                record_id=record.item_id, detector="config", surface_id="aapt2",
                kind="exported_provider_unprotected",
                location=provider.get("name", "?"),
                evidence_ref=f"authorities={provider.get('authorities', '?')} exported=true 无 permission",
            ))
    return hits


def _config_354(record, surfaces, ctx) -> list[Hit]:
    """3.5.4 不安全 HTTP —— 配置层三口径（默安假阴性的复现防线，A5）：
    ① NSC base-config cleartextTrafficPermitted=true（全局）
    ② manifest usesCleartextTraffic=true
    ③ 无 NSC ∧ minSdk<24 ∧ 未显式禁 → 平台默认允许明文（UT-02d 双向：
       minSdk≥24 无 NSC → 系统默认禁明文，不得产 Hit）
    另：NSC domain-config 局部允许 cleartext → Hit（附注局部性）。
    ⚠️ NSC 必须经资源 ID 解析（W5/R2）——解析失败时 nsc.resolved_by_resource_id
    =False，matrix 的 W5 会挡住负面结论；正面命中（①②③）不受阻（§6.7）。
    """
    aapt2 = surfaces.get("aapt2")
    if aapt2 is None or aapt2.state != "success":
        return []
    facts = aapt2.facts
    nsc = facts.get("nsc") or {}
    hits: list[Hit] = []
    if nsc.get("resolved_by_resource_id") and nsc.get("cleartext_global") is True:
        hits.append(Hit(
            record_id=record.item_id, detector="config", surface_id="aapt2",
            kind="nsc_cleartext_global", location=nsc.get("resolved_path") or "NSC",
            evidence_ref="base-config cleartextTrafficPermitted=true（经资源 ID 解析，W5）",
        ))
    if nsc.get("resolved_by_resource_id") and nsc.get("cleartext_domains"):
        hits.append(Hit(
            record_id=record.item_id, detector="config", surface_id="aapt2",
            kind="nsc_cleartext_domain", location=nsc.get("resolved_path") or "NSC",
            evidence_ref=f"domain-config 局部允许 cleartext × {len(nsc['cleartext_domains'])}",
        ))
    if facts.get("uses_cleartext_traffic") is True:
        hits.append(Hit(
            record_id=record.item_id, detector="config", surface_id="aapt2",
            kind="uses_cleartext_traffic", location="AndroidManifest.xml application",
            evidence_ref="android:usesCleartextTraffic=true",
        ))
    min_sdk = facts.get("min_sdk")
    if (nsc.get("absent") and isinstance(min_sdk, int) and min_sdk < 24
            and facts.get("uses_cleartext_traffic") is not False):
        hits.append(Hit(
            record_id=record.item_id, detector="config", surface_id="aapt2",
            kind="platform_default_cleartext", location="AndroidManifest.xml",
            evidence_ref=f"无 NSC 且 minSdk={min_sdk}<24 → 平台默认允许明文流量",
        ))
    return hits


_CONFIG_RULES: dict[str, Callable[..., list[Hit]]] = {
    "3.7.2": _config_372,
    "3.4.3": _config_343,
    "3.5.4": _config_354,
}


def _config(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """config 基础：aapt2 面事实直读。3.7.1 config_debuggable 在
    RECORD_DETECTORS 双 detector 特例里（A12 合一）。"""
    fn = _CONFIG_RULES.get(record.item_id)
    return _hits(record, "config", fn(record, surfaces, ctx) if fn else [])


def _artifact_376(record, surfaces, ctx, outcome) -> list[Hit]:
    """3.7.6 Janus（CVE-2017-13156）：minSdk≤26 ∧ 仅 V1（V2=V3=false）→ Hit。
    gpcclient 实测 V1✓V2✓ → 不成立（账本 expected=安全 的结构前提）。"""
    signer = surfaces.get("apksigner")
    if signer is None or signer.state != "success":
        return []
    facts = signer.facts
    if facts.get("v1") is not True:
        return []          # 连 V1 都没有 → 不是 Janus 形态（签名缺失是另一类问题）
    if facts.get("v2") or facts.get("v3"):
        return []          # V2/V3 任一启用 → CVE 不成立
    aapt2 = surfaces.get("aapt2")
    min_sdk = aapt2.facts.get("min_sdk") if aapt2 is not None and aapt2.state == "success" else None
    if not isinstance(min_sdk, int):
        return []          # minSdk 未知 → 无法定案条件成立，不产 Hit（matrix 负面门会挡）
    if min_sdk <= 26:
        return [Hit(
            record_id=record.item_id, detector="artifact", surface_id="apksigner",
            kind="janus_vulnerable", location="APK signature",
            evidence_ref=f"仅 V1 签名 ∧ minSdk={min_sdk}≤26 → CVE-2017-13156 成立",
            detail={"v1": True, "v2": False, "v3": False, "min_sdk": min_sdk},
        )]
    return []


def _pattern(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """pattern 基础（3.3.2/3.5.1）：pack 清单 × smali 字面量匹配 + 归属标注
    + 死代码标注（§6.6：标注而非过滤 —— 默安 3.3.2 假阳性成因的反面）。

    3.5.5 走 RECORD_DETECTORS 特例（文件级合取，非清单匹配）。
    jadx_semgrep 贡献（semgrep facts 对照 pack existing_rule）随后补。

    面声明门控（rev9 Step5 修，B1 红线 I5 实锤）：3.5.7 的 judgment_basis
    拆出 pattern base，但其 evidence_surfaces **不含 smali**（判据键
    network_sinks/sensitive_field_pattern 是 taint 面的场景注释词，不是
    smali 匹配清单）——`collect_literals` 无差别吃 list 值会给 3.5.7 产出
    smali 归因 hit，被 I5 拦（hit 只能落声明面）。修 = smali 匹配仅在
    记录声明该面时进行；期2 疏漏（测试从未喂过 smali 面给 3.5.7，先例：
    B1 的 OkHttpClient.newCall 字面量命中）。
    """
    hits: list[Hit] = []
    smali = surfaces.get("smali")
    if (smali is not None and smali.state == "success"
            and "smali" in record.evidence_surfaces):
        dead = set(smali.facts.get("dead_classes", []))
        matches = smali.facts.get("literal_matches", {})
        for literal in collect_literals(record.detectors):
            for match in matches.get(literal, [])[:3]:
                klass = _class_from_loc(match["loc"])
                hits.append(Hit(
                    record_id=record.item_id, detector="pattern", surface_id="smali",
                    kind="pattern_literal", location=match["loc"],
                    evidence_ref=f"literal={literal!r} domain={match.get('domain', '?')}",
                    ownership=match.get("ownership", "unknown"),
                    dead_code=bool(klass and klass in dead),
                ))
    return _hits(record, "pattern", hits)


def _class_from_loc(loc: str) -> str | None:
    """'smali_classes2/com/x/Y$a.smali:12' → 'com/x/Y$a'（死代码图 join 键）。

    ⚠️ 格式契约与 smali 面 `facts["dead_classes"]` 的条目格式**必须一致**
    （斜杠形态、无 smali 目录前缀、无后缀）——两处同改，见
    smali_ownership.py FACTS CONTRACT。
    """
    path_part = loc.split(":", 1)[0]
    if not path_part.endswith(".smali"):
        return None
    parts = Path(path_part).with_suffix("").parts
    if parts and parts[0].startswith("smali"):
        parts = parts[1:]
    return "/".join(parts) or None


def _pattern_355(record, surfaces, ctx) -> tuple[dict[str, list[Hit]], list[Hit]]:
    """3.5.5 特例：文件级合取（override onReceivedSslError ∧ SslErrorHandler;->proceed）。

    机制常量 = Android API 名（格式事实豁免，见 MECHANISM_LITERALS 注释）。
    死代码用于**标注**（dead_code=True 的 Hit 保留在行内），活代码命中定案
    —— gpcclient 真值形态：三方 HXWebViewClient（活）proceed → 风险，
    一方 ZcyWebView$a（死）仅标注（moan_failure 撤回口径）。
    """
    hits: list[Hit] = []
    smali = surfaces.get("smali")
    if smali is not None and smali.state == "success":
        matches = smali.facts.get("literal_matches", {})
        dead = set(smali.facts.get("dead_classes", []))
        by_file: dict[str, dict[str, Any]] = {}
        for literal in ("onReceivedSslError", "SslErrorHandler;->proceed"):
            for match in matches.get(literal, []):
                file_key = match["loc"].split(":", 1)[0]
                slot = by_file.setdefault(file_key, {"ownership": match.get("ownership", "unknown")})
                slot[literal] = match["loc"]
        for file_key, slot in sorted(by_file.items()):
            if "onReceivedSslError" in slot and "SslErrorHandler;->proceed" in slot:
                klass = _class_from_loc(file_key)
                hits.append(Hit(
                    record_id=record.item_id, detector="pattern", surface_id="smali",
                    kind="ssl_error_proceed", location=file_key,
                    evidence_ref="onReceivedSslError 内调用 SslErrorHandler.proceed()（同文件合取）",
                    ownership=slot["ownership"],
                    dead_code=bool(klass and klass in dead),
                ))
    return _hits(record, "pattern", hits), []


def _absence(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """absence 基础（3.2.3）：三条件合取（pack detectors.conjunction_rule）——
    敏感操作存在（risk_apis）∧ 敏感键出现（sensitive_keys，同文件联结）∧
    保护 API 缺失（safe_apis 0 命中）。保护 API 出现 → 空观察，matrix 走
    负面路径。同文件联结是精度下限（jadx 源级视图落地后细化到语句级）。"""
    smali = surfaces.get("smali")
    if smali is None or smali.state != "success":
        return {}
    matches = smali.facts.get("literal_matches", {})
    safe_apis = {str(s) for s in record.detectors.get("safe_apis", []) if isinstance(s, str)}
    risk_apis = {str(s) for s in record.detectors.get("risk_apis", []) if isinstance(s, str)}
    sensitive_keys = {str(s) for s in record.detectors.get("sensitive_keys", []) if isinstance(s, str)}
    for literal in sorted(safe_apis):
        if matches.get(literal):
            return {}          # 保护 API 存在 → 无命中，matrix 走负面路径（安全）

    def _files(literals: set[str]) -> dict[str, list[str]]:
        out: dict[str, list[str]] = {}
        for literal in sorted(literals):
            for match in matches.get(literal, []):
                out.setdefault(match["loc"].split(":", 1)[0], []).append(literal)
        return out

    risk_files = _files(risk_apis)
    sensitive_files = _files(sensitive_keys)
    hits: list[Hit] = []
    dead = set(smali.facts.get("dead_classes", []))

    def _file_ownership(file_key: str, literals: list[str]) -> str:
        """本文件匹配条目的 ownership —— 绝不取全局首条（2026-09-22 浙里报
        c9a7f6 实锤：一方 GPCClientApp.smali 被 androidx 文件里同字面量的
        首条匹配盖成 third_party:androidx，§6.6 标注指错整改主体）。"""
        for literal in literals:
            for match in matches.get(literal, []):
                if match["loc"].split(":", 1)[0] == file_key:
                    return match.get("ownership", "unknown")
        return "unknown"

    for file_key in sorted(set(risk_files) & set(sensitive_files)):
        klass = _class_from_loc(file_key)
        hits.append(Hit(
            record_id=record.item_id, detector="absence", surface_id="smali",
            kind="unprotected_sensitive_storage", location=file_key,
            evidence_ref=(
                f"risk_api={sorted(set(risk_files[file_key]))[:2]} ∧ "
                f"sensitive_key={sorted(set(sensitive_files[file_key]))[:2]} ∧ "
                f"safe_apis 0 命中（合取，§3.3 absence）"
            ),
            ownership=_file_ownership(file_key, risk_files[file_key]),
            dead_code=bool(klass and klass in dead),
        ))
    return _hits(record, "absence", hits)


def _taint(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """污点口径（期2）：taint 面的场景数据流路径 → Hit。

    数据源是 `ampkit scan` 产物（E1）：findings.json 的 taint_path（IFDS，
    judge 正典化后）优先，AppShark SecurityInfo 同格式次之。判据映射
    `taint.TAINT_SCENARIO_MAP`（pack detectors.existing_scenario 的机器化）。

    极性语义（与漏洞轨 judge 对齐）：
    - **有路径 = 命中** → hit_is_risk 记录判「风险」（3.4.1/3.4.2/3.5.7 全部
      hit_is_risk：污点路径存在即漏洞形态成立）。
    - **无路径不判安全**：本 detector 的求值范围限于「scan 是否跑过 taint 引擎
      且场景模型覆盖」——IFDS 默认关闭（web 跑法 enable_ifds=False）时 findings
      里只有 heuristic 级锚点，不构成污点证据；即使 IFDS 跑过，静态污点引擎
      的 0 路径也只是「模型内未见」（guard/反射/动态注册都可能绕过模型）。
      故负面结论（安全）恒由 INCOMPLETE_CRITERIA 挡住 —— 3.4.1/3.4.2/3.5.7
      的「安全」判定留待动态轨（DEC-013/020 域外），本轨诚实停在「未检测」。
    - heuristic_anchors 只进 notes（cha_reachable 级线索，never silent）。
    """
    taint = surfaces.get("taint")
    if taint is None or taint.state != "success":
        return {}
    from ampkit_static.baseline.surfaces.taint import TAINT_SCENARIO_MAP

    scenario_ids = TAINT_SCENARIO_MAP.get(record.item_id, ())
    paths_by_scenario: dict[str, list[dict[str, Any]]] = taint.facts.get(
        "taint_paths", {})

    hits: list[Hit] = []
    for sid in scenario_ids:
        for path in paths_by_scenario.get(sid, [])[:5]:
            sink = path.get("sink") or {}
            sink_repr = (
                sink.get("display", {}).get("path")
                if isinstance(sink, dict) else None
            ) or (path.get("location") or "?")
            hits.append(Hit(
                record_id=record.item_id, detector="taint", surface_id="taint",
                kind="taint_path",
                location=str(sink_repr),
                evidence_ref=(
                    f"[{sid}] entry={path.get('entry_method') or '?'} "
                    f"engines={','.join(path.get('engines') or ['?'])}"
                ),
            ))

    anchors = taint.facts.get("heuristic_anchors", {})
    anchor_count = sum(anchors.get(sid, 0) for sid in scenario_ids)
    if not hits and anchor_count:
        outcome.notes.append(
            f"heuristic 锚点 {anchor_count} 处（semgrep source/sink 共现，"
            "cha_reachable 级线索——非污点路径，不构成命中）")
    return _hits(record, "taint", hits)


def _branch(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """分支完备性口径（期3）：semantic 面的 LLM 审查意见 × jadx_semgrep
    entry 锚点**合取** → Hit（3.5.2/3.5.3）。

    DEC-021 纪律的 baseline 侧表达：LLM 判「branch_incomplete」单独不定案——
    必须同时有 jadx_semgrep 面（semgrep facts）里对应 entry 模式的源码锚点
    （证明该实现类真实存在于本 APK 的 java 源层，非 LLM 幻觉）。两证据
    不同源（LLM 语义审查 × semgrep 字面锚点）→ 合取即跨源验证。

    负面方向（判安全）恒由 INCOMPLETE_CRITERIA 挡住：LLM 说「branch_complete」
    不构成安全证明（上下文截断/反编译失真/动态注入均可骗过窄口）。
    """
    semantic = surfaces.get("semantic")
    if semantic is None or semantic.state != "success":
        return {}
    from ampkit_static.baseline.surfaces.semantic import SEMANTIC_TARGETS

    spec = SEMANTIC_TARGETS.get(record.item_id)
    if spec is None:
        return {}

    # 源码锚点：jadx_semgrep 的 semgrep facts 里含 entry 模式锚点（粗锚点，
    # 证明实现类存在；分支完备性由 LLM 审查意见承载）。
    # 匹配口径 = 去分隔符归一：pack entry「HostnameVerifier」与 semgrep
    # check_id「hostname-verifier」是同一概念的 camel/kebab 两种拼写——
    # 去掉所有非字母数字再小写后即对齐（裸子串/裸分词都会漏）。
    def _norm(text: str) -> str:
        return re.sub(r"[^a-z0-9]", "", text.lower())

    def _meaningful(entry_pattern: str) -> list[str]:
        # 只取含「类型名」的 entry 模式（接口/类名），丢弃语法性短语
        # （implements/override fun/括号块）——它们归一后是噪音。
        words = [w for w in re.split(r"[\s({\[]+", entry_pattern) if w]
        return [w for w in words
                if w not in ("implements", "override", "fun", "extends")
                and not w.startswith(("(", ")"))]

    anchor_keys: list[str] = []
    for pat in spec["entry"]:
        for word in _meaningful(pat):
            key = _norm(word)
            if len(key) >= 6 and key not in anchor_keys:   # HostnameVerifier/X509TrustManager 级
                anchor_keys.append(key)

    entry_anchored = False
    jadx = surfaces.get("jadx_semgrep")
    if jadx is not None and jadx.state == "success":
        for fact in jadx.facts.get("semgrep_facts", [])[:2000]:
            blob = _norm(f"{fact.get('check_id', '')} {fact.get('path', '')}")
            if any(key in blob for key in anchor_keys):
                entry_anchored = True
                break
    if not entry_anchored:
        # jadx_semgrep 不可用/无锚点 → LLM 意见悬空（无法跨源验证），不命中
        if semantic.facts.get("review_count"):
            outcome.notes.append(
                "semantic 面有审查意见但 jadx_semgrep 锚点缺失——跨源合取不成立，"
                "不构成命中（DEC-021）")
        return {}

    hits: list[Hit] = []
    for review in semantic.facts.get("review_items", []):
        if review.get("record_id") != record.item_id:
            continue
        if review.get("finding") != "branch_incomplete":
            continue
        hits.append(Hit(
            record_id=record.item_id, detector="branch", surface_id="semantic",
            kind="branch_incomplete", location=str(review.get("target_class", "?")),
            evidence_ref=(
                f"LLM 审查：{review.get('branches_summary', '')[:100]} ∧ "
                f"jadx_semgrep entry 锚点（合取，DEC-021 跨源验证）"),
        ))
        break       # 一个不完备实现即本记录定论
    return _hits(record, "branch", hits)


def _classify(record, surfaces, ctx, outcome) -> dict[str, list[Hit]]:
    """语义分类口径（期3，3.2.2 SQLite 加密，hit_is_safe）。

    pack conjunction_rule：无 safe_apis 命中 且 有 risk_apis 命中 且 存在
    敏感字段写入 → 风险。期3 实现前两级（safe/risk API 存在性——smali 面
    字面量匹配可工具化），第三级「敏感字段写入」已有 3.2.3 的 smali 合取
    先例但**本项不重复求值**：DB 内容需真机（pack notes），静态判「有无
    加密机制」——故本 detector 只做 safe/risk 合取，判词方向：

    - safe_apis 命中（SQLCipher/加密包装存在）→ Hit（hit_is_safe → 安全）
    - risk_apis 命中且 safe_apis 0 命中 → 风险线索，但「敏感字段写入」
      未验证 → 不单独定案，notes 声明（诚实停在未检测/由 INCOMPLETE 挡）
    """
    hits: list[Hit] = []
    smali = surfaces.get("smali")
    if smali is None or smali.state != "success":
        return {}
    matches = smali.facts.get("literal_matches", {})

    safe_apis = [k for k in (record.detectors.get("safe_apis") or [])
                 if matches.get(k)]
    risk_apis = [k for k in (record.detectors.get("risk_apis") or [])
                 if matches.get(k)]

    if safe_apis:
        for api in safe_apis[:3]:
            hits.append(Hit(
                record_id=record.item_id, detector="classify", surface_id="smali",
                kind="db_encryption_present", location="AndroidManifest/DEX",
                evidence_ref=f"safe_api={api!r} 命中（SQLite 加密机制存在）",
            ))
    elif risk_apis:
        outcome.notes.append(
            f"risk_apis 命中 {[a[:40] for a in risk_apis[:2]]} 且 safe_apis "
            "0 命中——但「敏感字段实际写入 DB」静态不可验（需真机，pack notes），"
            "不单独定案（conjunction_rule 第三级未满足）")
    return _hits(record, "classify", hits)


_DETECTORS: dict[str, Callable[..., dict[str, list[Hit]]]] = {
    "presence": _presence,
    "artifact": _artifact,
    "config": _config,
    "absence": _absence,
    "pattern": _pattern,
    "taint": _taint,
    "branch": _branch,
    "classify": _classify,
    "not_applicable": _not_applicable,
    "none": _none,
    # 期4 "structural"：注册即接入（AD-7）
}


def _dual_detector_371(record, surfaces, ctx) -> tuple[dict[str, list[Hit]], list[Hit]]:
    """3.7.1（A12 合一）：config_debuggable + artifact_sensitive_log 双 detector。

    ⚠️ **rev6（2026-09-21，用户拍板）：artifact_sensitive_log 目前无任何数据源。**
    原实现只在 pub_deps 面预筛的 `log_call_index` 上求值 —— 即「从内网 pub 镜像恢复
    依赖 Dart 源码再 grep」。内网镜像内容不作为产品判据，故该层已撤（pack 3.7.1
    `evidence_surfaces` 去 pub_deps、`scope_must_include` 四层→三层）。

    余下三层（assets 中的 JS / smali 中的 Log.x / libapp.so 字符串池）**均不依赖内网**，
    对应面 apk_zip / smali / dart_surface 都已可用；实现后本 detector 才重新有数据源、
    3.7.1 才能从 open 闭环。在此之前 `INCOMPLETE_CRITERIA` 挡住负面结论，3.7.1 恒为
    「未检测 + 缺口声明」，**不会误判安全**（失败方向是保守的）。

    能力净减已认领（pack rev6 / 3.7.1 ground_truth.note）：默安此项判「安全」
    （只跑 logcat、未读依赖源码）的假阴性纠正（V2）随 pub 层一并失去 —— 那条真实
    命中只存在于内网依赖源码里，无内网即不可复现。

    实现余下三层时仍须守脱敏红线（UT-14d）：`Hit.evidence_ref` 只引用命中的
    api/var token 与位置，**绝不复制日志行原文**（可能含 token 明文）。
    """
    hits: dict[str, list[Hit]] = {"config_debuggable": [], "artifact_sensitive_log": []}
    aapt2 = surfaces.get("aapt2")
    if aapt2 is not None and aapt2.state == "success":
        if aapt2.facts.get("debuggable") is True or aapt2.facts.get("test_only") is True:
            hits["config_debuggable"].append(Hit(
                record_id=record.item_id, detector="config_debuggable", surface_id="aapt2",
                kind="debuggable_true", location="AndroidManifest.xml",
                evidence_ref="android:debuggable/testOnly = true",
            ))
    # artifact_sensitive_log：rev6 起无数据源（见 docstring）。pack 的 log_apis ×
    # sensitive_vars 清单仍在，等余下三层任一面接入后在此求值。
    return hits, []


RECORD_DETECTORS: dict[str, Callable[..., tuple[dict[str, list[Hit]], list[Hit]]]] = {
    "3.7.1": _dual_detector_371,
    "3.5.5": _pattern_355,
}


#: 判据未完整求值的诚实申报（挡**负面**结论，不挡正面命中，§6.7 语义不变）。
#: 没有这张表，这些记录会在判据只搜了一部分时把「安全」在白名单里关掉 ——
#: 正是 §6.1 absence-witness 要防的「搜了一面没搜到就判安全」。
#: 条目随 detector 成熟逐个移除；移除即允许负面关闭。
INCOMPLETE_CRITERIA: dict[str, str] = {
    "3.4.6": "动态 registerReceiver（导出且无 permission）判据需 smali 调用参数分析，"
             "尚未实现——manifest 静态 receiver 不是本项判据（本项检测**动态注册**）",
    "3.7.1": "artifact_sensitive_log 判据 scope_must_include 列了三层（assets 中的 JS/"
             "smali 中的 Log.x/libapp.so 字符串池），期1 **一层都未实现**——原第四层"
             "「pub 依赖源码」已于 pack rev6 撤出（内网镜像内容不作产品判据），"
             "detector 随之失去唯一数据源。三层齐前负面结论（安全）不关闭",
    # 期2（2026-10-08）：taint 面已接（污点路径→风险命中），但**负面方向恒开**：
    # 静态污点引擎的 0 路径只是「模型内未见」（guard/反射/动态注册均可绕过），
    # 且 web 默认跑法 IFDS 关闭——「安全」判定属动态轨（DEC-013/020），本轨停未检测。
    "3.4.1": "taint 判据只实现了正面方向（污点路径→风险）；0 路径不判安全——"
             "静态污点引擎的模型内未见 ≠ 无漏洞（guard/反射/动态注册可绕过模型）",
    "3.4.2": "taint 判据只实现了正面方向（污点路径→风险）；0 路径不判安全——"
             "静态污点引擎的模型内未见 ≠ 无漏洞（guard/反射/动态注册可绕过模型）",
    "3.5.7": "taint+pattern 判据只实现了正面方向（污点路径→风险）；0 路径不判安全"
             "——静态污点引擎的模型内未见 ≠ 无漏洞；Dart 侧网络调用仅 surface 级"
             "线索（flutter_limitation），O4 的「敏感」分类口径以 pattern 侧为准",
    # 期3（2026-10-08）：branch/classify 已接（正面方向），负面恒开——LLM
    # 「branch_complete」不构成安全证明（窄口上下文截断/反编译失真可骗过）；
    # 3.2.2 的 conjunction_rule 第三级（敏感字段实际写入 DB）静态不可验。
    "3.5.2": "branch 判据只实现了正面方向（LLM 判不完备 × semgrep 锚点合取→风险）；"
             "LLM 判「branch_complete」不构成安全证明（窄口可被上下文截断/反编译"
             "失真骗过），负面方向恒开",
    "3.5.3": "branch 判据只实现了正面方向（LLM 判不完备 × semgrep 锚点合取→风险）；"
             "LLM 判「branch_complete」不构成安全证明（窄口可被上下文截断/反编译"
             "失真骗过），负面方向恒开",
    "3.2.2": "classify 判据只实现了 safe_apis 方向（加密机制存在→安全）；"
             "risk_apis 命中不单独定案——conjunction_rule 第三级「敏感字段实际"
             "写入 DB」静态不可验（需真机，pack notes），负面风险方向恒开",
}


# ── Entry point ──────────────────────────────────────────────────────────────

def detect(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
    ctx: "SampleContext",
) -> DetectorOutcome:
    """Run the record's detectors against the surface facts. Never raises for
    missing/failed surfaces — absence of observation is data the matrix reads
    (via surface states), not an error."""
    outcome = DetectorOutcome(record_id=record.item_id)

    override = RECORD_DETECTORS.get(record.item_id)
    if override is not None:
        outcome.hits_by_detector, extra_chapter2 = override(record, surfaces, ctx)
        outcome.chapter2.extend(extra_chapter2)
    elif record.item_id == "3.3.1":
        # caliber 分流需要 chapter2 出口，单列（A1/E9）
        crypto_hits = _artifact_331(record, surfaces, ctx, outcome)
        if crypto_hits:
            outcome.hits_by_detector["artifact"] = crypto_hits
    else:
        for basis in record.judgment_bases:
            evaluator = _DETECTORS.get(basis)
            if evaluator is None:
                outcome.notes.append(f"判定依据 '{basis}' 求值器未注册（期次未实现）")
                continue
            for detector_name, hits in evaluator(record, surfaces, ctx, outcome).items():
                outcome.hits_by_detector.setdefault(detector_name, []).extend(hits)

    if record.tier == "proxy":
        # proxy 记录的观察一律是线索，不进 hits_by_detector（matrix 只读 clues）
        outcome.clues = [h for hits in outcome.hits_by_detector.values() for h in hits]
        outcome.hits_by_detector = {}

    outcome.incomplete = INCOMPLETE_CRITERIA.get(record.item_id, "")
    outcome.searched = _searched_payload(record, surfaces)
    return outcome


def _searched_payload(record: "BaselineRecord", surfaces: dict[str, "SurfaceResult"]) -> dict[str, Any]:
    """R10②/W6 载荷：本记录 detector 实际搜过什么（清单条目数、面 scope 摘要）。"""
    literal_counts = {
        key: len(value) for key, value in record.detectors.items() if isinstance(value, list)
    }
    scope_digest = {}
    for sid in record.evidence_surfaces:
        result = surfaces.get(sid)
        if result is None:
            continue
        scope = result.scope or {}
        scope_digest[sid] = {
            key: scope[key] for key in (
                "entry_count", "text_files_scanned", "abis_seen", "cert_extensions_searched",
                "layers_searched", "all_abis_parsed", "skipped_oversize_count",
            ) if key in scope
        }
    return {
        "detector_literal_counts": literal_counts,
        "surface_scope_digest": scope_digest,
        "required_content_classes": sorted(required_content_classes(record)),
        "content_class_coverage": class_coverage(record, surfaces),
    }
