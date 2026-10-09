"""semantic — LLM 窄口：分支完备性审查 + 语义数据分类（期3，D19）。

设计依据 `docs/design-baseline-compliance.md` §3.3 + 需求文档 R5/期3 行：
- **禁复用** `flutter/agent_auditor` 的 LLM↔LLM 闭环（DEC-021/027——LLM
  永不验证 LLM）。本面只做**单次、有界、结构化输出**的窄口调用，复用
  `llm_adapter.call_llm`（同一个 LLM 客户端，不复用其多轮编排）。
- 消费 `ctx.scan_cache.jadx_sources`（E1：ampkit scan 的反编译源码树）——
  源码不在手（E1 miss）→ failed + hint，非对称规则照常（负面降未检测）。
- **LLM 输出永不单独定案**：本面产出的是「审查意见」（advisory），正面
  命中（风险方向）需 detector 侧与 jadx_semgrep 的 entry 锚点**合取**
  （有自定义 Verifier/TrustManager 的源码锚点 + LLM 判定分支不完备），
  呼应 DEC-021「LLM 是语义审查员不是引擎」；负面方向（判安全）恒由
  INCOMPLETE_CRITERIA 挡住——LLM 说「分支完备」不构成安全证明。
- 环境未配 LLM（AMPKIT_LLM_ENABLED=false 或无 key）→ not_applicable
  （与 dart_surface 非 Flutter 同款三态），对应项诚实降「未检测」。

FACTS CONTRACT (design §3.3):
    review_items: [{record_id, target_class, finding, branches_summary}]
    review_count: int
    llm: {model, api, status}          # 三态观测，不进判据
"""
from __future__ import annotations

import json
import re
from pathlib import Path
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import SurfaceResult

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "semantic"

__all__ = ["scan_semantic", "SURFACE_ID", "SEMANTIC_TARGETS"]

#: 记录 → 审查目标（pack detectors.entry_patterns 的机器化；branch 类判据
#: 的「窄口」= 找到实现类的方法体，问 LLM「所有分支是否都做了真实比对」）。
SEMANTIC_TARGETS: dict[str, dict[str, Any]] = {
    "3.5.2": {
        "entry": ["implements HostnameVerifier", "HostnameVerifier()",
                  "override fun verify("],
        "method": "verify",
        "question": (
            "这是 Android 反编译源码里的一个 HostnameVerifier 实现。请判断 "
            "verify(String, SSLSession) 的**所有**分支：是否每条返回 true 的"
            "路径都经过了 host 比对（endsWith 带前导点/equalsIgnoreCase/解析后"
            "比对）？若存在任一路径直接 return true 无比对、或比对方式可被"
            "evil-example.com 类前缀拼接绕过（endsWith 无前导点/正则 . 未转义），"
            "判定 branch_incomplete。"),
    },
    "3.5.3": {
        "entry": ["implements X509TrustManager", "X509ExtendedTrustManager",
                  "TrustManager[]"],
        "method": "checkServerTrusted",
        "question": (
            "这是 Android 反编译源码里的一个 X509TrustManager 实现。请判断 "
            "checkServerTrusted 的**所有**路径：是否都到达 throw "
            "CertificateException 或委托给系统 TrustManagerFactory？若存在"
            "空方法体、无条件 return（吞掉异常）、或 checkClientTrusted/"
            "getAcceptedIssuers 亦被绕过的形态，判定 branch_incomplete。"),
    },
}

#: 每类 entry 模式在 jadx 源码树里的最大收集文件数（有界：LLM 上下文预算）。
_MAX_FILES_PER_TARGET = 4
_MAX_METHOD_BYTES = 8_000

#: 方法**定义**形态（vs 调用点）：jadx 反编译 Java 的方法签名行特征。
#: `verify(` 孤立正则会命中 `verifier.verify(...)` 调用点（OPS-3②）——
#: 定义侧限定 = 行首缩进 2~4 空格 + 可见性/返回类型前缀 + 方法名（实测
#: jadx 输出恒 4 空格缩进、签名独占行）。`{method}` 在 _extract_method
#: 侧 format 注入（方法名是受控词表 SEMANTIC_TARGETS 的键，无注入面）。
_METHOD_DEF_TMPL = (
    r"^ +(?:public|protected|private|static|final|synchronized|native"
    r"|\w[\w.<>\[\], ?]*)*?\b{method}\s*\(")


def _find_target_files(sources: Path, entry_patterns: list[str]) -> list[Path]:
    """全树 grep entry 模式，取前 N 个命中文件（文件名级，无索引成本）。

    单遍扫全树（OPS-3③：pattern 在文件内容上求值，树只走一遍——rglob
    本身就是单遍，重复的是「每记录每 pattern 调用本函数」时的全树重读，
    由 scan_semantic 侧 memo 缓存文本兜住）。
    """
    hits: list[Path] = []
    for path in sources.rglob("*.java"):
        if len(hits) >= _MAX_FILES_PER_TARGET:
            break
        try:
            text = path.read_text(encoding="utf-8", errors="ignore")
        except OSError:
            continue
        if any(pat in text for pat in entry_patterns):
            hits.append(path)
    return hits


def _extract_method(text: str, method: str) -> str:
    """粗切方法体（定位**定义**行，向下收集到括号平衡）——LLM 窄口的输入。

    定义/调用消歧（OPS-3②）：`verify(` 裸正则会命中 `verifier.verify()`
    调用点。取**最后一个**定义形态命中（子类重写/接口实现常在文件尾），
    无定义形态命中时回退裸匹配（宁可给调用点上下文也不给文件头）。
    """
    match = None
    for m in re.finditer(_METHOD_DEF_TMPL.format(method=re.escape(method)), text, re.M):
        pattern = m.group(0)
        if re.search(rf"\b{method}\s*\($", pattern.strip()) or pattern.strip().endswith(
                f"{method}("):
            match = m
    if match is None:
        match = re.search(rf"\b{method}\s*\(", text)
    if not match:
        return text[:_MAX_METHOD_BYTES]
    start = text.rfind("\n", 0, match.start())
    depth = 0
    for i in range(match.start(), min(len(text), match.start() + _MAX_METHOD_BYTES * 4)):
        if text[i] == "{":
            depth += 1
        elif text[i] == "}":
            depth -= 1
            if depth == 0:
                return text[start:i + 1][:_MAX_METHOD_BYTES]
    return text[start:start + _MAX_METHOD_BYTES]


def _ask_llm(question: str, code: str, ctx: "SampleContext") -> dict[str, Any] | None:
    """单次有界 LLM 调用。返回 {finding, branches_summary} 或 None（不可用）。"""
    try:
        from ampkit_static.llm_adapter import LLMConfig, call_llm
    except ImportError:
        return None
    config = LLMConfig.from_env()
    if not config.enabled or not (config.api_key or config.api_base):
        return None
    prompt = (
        f"{question}\n\n请只输出 JSON："
        '{"finding": "branch_incomplete" | "branch_complete" | "no_target", '
        '"branches_summary": "≤120字，必须引用源码锚点（行号或方法签名'
        '原文片段）作为判定依据"}\n\n'
        f"```java\n{code}\n```")
    result = call_llm(prompt, config, timeout_seconds=60)
    # call_llm 的成功状态码是 "complete"（llm_adapter 四个 caller 一致），
    # 非 "ok"——mock 必须按生产契约打桩，否则永假比对静默吞命中。
    if result.get("status") != "complete" or not result.get("response"):
        return None
    raw = result["response"].strip()
    match = re.search(r"\{[^{}]*\"finding\"[^{}]*\}", raw, re.S)
    if not match:
        return None
    try:
        parsed = json.loads(match.group(0))
    except json.JSONDecodeError:
        return None
    finding = str(parsed.get("finding", ""))
    if finding not in ("branch_incomplete", "branch_complete", "no_target"):
        return None
    return {"finding": finding,
            # R78 grounded（OPS-4）：摘要须带源码锚点（行号/签名原文），
            # 报告层据此复核 LLM 结论；空摘要如实透传（不做过重校验，
            # detector 侧消费时以 finding 为准）
            "branches_summary": str(parsed.get("branches_summary", ""))[:200]}


def scan_semantic(ctx: "SampleContext") -> SurfaceResult:
    probe = ctx.scan_cache
    if not probe.found or probe.jadx_sources is None:
        return SurfaceResult.failed(
            SURFACE_ID, probe.hint or "jadx 源码树不可用（E1/R12，semantic 面）")
    sources = Path(probe.jadx_sources)

    try:
        from ampkit_static.llm_adapter import LLMConfig
        config = LLMConfig.from_env()
    except ImportError:
        return SurfaceResult.not_applicable(
            SURFACE_ID, "llm_adapter 不可用（semantic 面，期3）")
    if not config.enabled:
        return SurfaceResult.not_applicable(
            SURFACE_ID, "AMPKIT_LLM_ENABLED=false（semantic 面未启用，期3）")
    if not (config.api_key or config.api_base):
        return SurfaceResult.not_applicable(
            SURFACE_ID, "LLM API key 未配置（semantic 面未启用，期3）")

    review_items: list[dict[str, Any]] = []
    llm_status = {"model": config.model, "api": config.api, "status": "ok"}
    # OPS-3③：全树文本只读一遍（两记录 × 若干 pattern 的 _find_target_files
    # 共享该缓存——rglob+read_text 是面的主要成本，重复 6 遍不可接受）
    _file_texts: dict[Path, str] = {}

    def _cached_text(path: Path) -> str | None:
        if path not in _file_texts:
            try:
                _file_texts[path] = path.read_text(
                    encoding="utf-8", errors="ignore")
            except OSError:  # OPS-3④：主循环同 _find_target_files 的防护
                return None
        return _file_texts[path]

    for record_id, spec in SEMANTIC_TARGETS.items():
        for path in _find_target_files(sources, spec["entry"]):
            text = _cached_text(path)
            if text is None:
                continue
            code = _extract_method(text, spec["method"])
            verdict = _ask_llm(spec["question"], code, ctx)
            if verdict is None:
                # 单文件 LLM 失败不炸面：其余文件的结论照常，失败如实计数
                review_items.append({
                    "record_id": record_id, "target_class": str(path),
                    "finding": "llm_unavailable", "branches_summary": ""})
                llm_status["status"] = "partial"
                continue
            review_items.append({
                # OPS-3①：AD-10——产物零绝对路径。sources 内相对路径，
                # 与 smali 面 location 语义一致（_redact_volatile 只替换
                # apk/输出目录，E1 缓存树路径不在其替换表，须源头相对化）
                "record_id": record_id,
                "target_class": path.relative_to(sources).as_posix(),
                **verdict})
            if verdict["finding"] == "branch_incomplete":
                break        # 一处分支不完备即本记录定论，省 LLM 预算

    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts={
            "review_items": review_items,
            "review_count": len(review_items),
            "llm": llm_status,
        },
        scope={
            "applicable": True,
            "source": "ampkit scan jadx sources (E1) + bounded LLM review",
            "targets": sorted(SEMANTIC_TARGETS),
            "files_cap": _MAX_FILES_PER_TARGET,
            # 与 taint 面同源（jadx 源码树）→ java_source_patterns
            "truncated_classes": [],
        },
    )
