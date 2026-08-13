# DEC-028 — Callgraph-Verified LLM Taint Trace

## Status

proposed

## Decision

引入 `callgraph_verified_llm` 证据级别：LLM 产出结构化方法签名，用已有的 Callgraph/Jimple 数据验证可达性，验证通过的 finding 获得 `dataflow=1`（而非 0），从而打破"引擎不可靠 → LLM 填补 → LLM 不可靠 → 降级 LLM"的循环。

## 1. 问题陈述

### 1.1 循环

当前 pipeline 对 LLM 的态度在左半边和右半边自相矛盾：

| 阶段 | 对 LLM 的态度 | 代码位置 |
|---|---|---|
| FlowDroid solver 崩溃 → LLM 读 Jimple+Callgraph 产出 finding | LLM 是**填补者** | `llm_adapter.py` → `attach_llm_semantic_reviews()` → `evidence_level=llm_semantic_analysis` |
| LLM finding 的 evidence 评分 | dataflow=0, completeness=1 | `evidence_chain.py:191-192` |
| LLM guard 评估 | 强制 `seen_not_proven`, `formal_evaluator_required=True` | `llm_adapter.py:172-173, 190` |
| LLM finding 的 cross-validation | 判为 `unconfirmed` | `pipeline.py:3851-3854` |
| LLM→FlowDroid 反馈 | superseded，不重跑 | `pipeline.py:3401-3419` |
| DEC-028 amendment（旧） | callgraph_only=True 时 LLM finding 不降级 | `pipeline.py:3775-3779` |
| DEC-028 demotion（旧） | 非 callgraph_only 时 LLM finding 在 taint_required 场景降级为 `info` | `pipeline.py:3771-3789` |

**矛盾本质**：pipeline 左半边说"LLM 是唯一的 taint evidence"，右半边说"LLM 的 evidence 不算数"。

### 1.2 为什么这个矛盾很难解决

1. **LLM 确实不是形式化证明**。LLM 产出的是语义推理，不是 IFDS solver 的形式化输出。给它 dataflow=2，它就能达到 `proven`，违反"LLM 不能单独产生 proven"的规则（DEC-021）。

2. **引擎确实不可靠**。FlowDroid 的 IFDS solver 在大 APK 上会 NPE/超时（DEC-022），AppShark 的 exit 249 批量失败。这些是客观事实。

3. **LLM 也确实不可靠**。LLM 会产生幻觉，产出不存在的 taint path。如果完全信任它，误报率会飙升。

4. **所以 pipeline 在两端都设了天花板**——引擎不给力时 LLM 顶上，但 LLM 的产出被限死在 `needs_review`（dataflow=0）以下。**结果是：LLM 永远无法升级为独立信号**。

### 1.3 核心洞察

不是"填不填"的问题，是"信什么"的问题。

当前的思路是：**LLM 的产出要么是 taint path（可信），要么不是（不可信）**。这是一个二值判断，导致 LLM 永远处于"填补但不可信"的位置。

正确的思路是：**LLM 的产出是一个概率性信号，它有程度之分。关键在于区分 LLM 在什么条件下产出可信的信号。**

LLM 在以下条件下的可靠性完全不同：

| 条件 | LLM 可靠性 | 例子 |
|---|---|---|
| LLM 读 Jimple+Callgraph，看到 `getIntent()` → `startActivity()` 的直接调用链 | **高** | intent-redirect，最简单的 dataflow |
| LLM 读 Jimple+Callgraph，看到 `getIntent()` → `Bundle.getString()` → `Uri.parse()` → `loadUrl()` | **中** | deeplink-webview，需要多步推理 |
| LLM 读 Jimple+Callgraph，看到 `getIntent()` → `Parcelable` → `startActivity()` | **低** | intent-redirect with Parcelable，需要跨组件推理 |
| LLM 没有读 Jimple+Callgraph，只读 Java source | **很低** | 旧路径，512KB source |

## 2. 解决方案

### 2.1 核心思想

**LLM 的 taint trace 不直接升级为 evidence，而是通过 Callgraph/Jimple 结构验证来间接升级。**

具体来说：
1. LLM 产出 taint trace 时，同时产出**结构化方法签名**（`source_method_signature`, `sink_method_signature`, `intermediate_method_signatures`）
2. 用已有的 Callgraph/Jimple 数据验证这些签名之间的可达性
3. 验证结果影响 `score_dataflow()` 的评分

### 2.2 验证层级

```
验证层级（从强到弱）：

Level 2: callgraph_verified
  - LLM 产出的每条边 (A→B) 都在 Callgraph 中找到
  - dataflow = 1
  - 依据：Callgraph 是 CHA 构建的，CHA over-approximates，所以如果边存在，方法 A 确实可能调用方法 B

Level 1: jimple_verified
  - LLM 产出的源方法和汇方法都在 Jimple 中找到
  - 源方法的返回值通过变量赋值传递到汇方法的参数
  - 但无法验证中间调用的可达性（跨方法）
  - dataflow = 1（降级，因为只有 intra-procedural 证据）

Level 0: unverified
  - LLM 产出的方法签名无法在 Jimple/Callgraph 中找到
  - dataflow = 0（与当前 llm_semantic_analysis 相同）
```

### 2.3 为什么 Callgraph 验证不依赖 FlowDroid 的 taint solver

这是最关键的一点：**Callgraph 是 FlowDroid 的 CHA 构建阶段产出的，不需要 taint solver 运行**。

即使 FlowDroid 的 IFDS solver NPE/超时（DEC-022 的场景），Callgraph 仍然可用。这意味着：
- **引擎不可靠时（solver 崩溃）**：Callgraph 仍然可用 → LLM trace 可以被 Callgraph 验证 → LLM 产出有结构化支撑的 finding
- **引擎可靠时（solver 正常）**：FlowDroid 产出 `static_taint_path` → LLM 退居 guard 评估角色

这打破了循环——LLM 不再是"填补但不可信"，而是"填补且被 Callgraph 验证"。

### 2.4 Evidence Level 体系

```
evidence_level hierarchy（从强到弱）：

  static_taint_path           → dataflow=2 (IFDS solver proven)
  callgraph_verified_llm      → dataflow=1 (CHA graph confirms reachability + LLM semantic trace)
  llm_semantic_analysis       → dataflow=0 (LLM trace without callgraph verification)
  static_heuristic            → dataflow=0-1 (Semgrep source+sink pair)
  llm_gap_analysis            → dataflow=0 (gap, always heuristic_only)
```

### 2.5 Verdict 影响

| evidence_level | dataflow | guard | completeness | exposure | total range | verdict |
|---|---|---|---|---|---|---|
| static_taint_path | 2 | 2 | 2 | 2 | 8 | proven |
| callgraph_verified_llm | 1 | 2 | 1 | 2 | 6 | needs_review |
| callgraph_verified_llm | 1 | 1 | 1 | 1 | 4 | needs_review |
| llm_semantic_analysis | 0 | 2 | 1 | 2 | 5 | needs_review |
| llm_semantic_analysis | 0 | 1 | 1 | 1 | 3 | needs_review |

**关键变化**：`callgraph_verified_llm` 的 dataflow 从 0 升级到 1，但不会到 2。这保持了"LLM 不能单独产生 proven"的规则（DEC-021）。

### 2.6 DEC-028 Demotion 修正

当前 DEC-028 的 demotion 逻辑是：`taint_required` 场景下 `evidence_level != "static_taint_path"` → 降级为 `info`。

DEC-028 amendment（旧）是：callgraph_only=True 时 `llm_semantic_analysis` 不降级。

新方案：**`callgraph_verified_llm` 在 taint_required 场景下不降级**，无论 callgraph_only 是否为 True。理由：
- Callgraph 验证提供了独立于 LLM 的结构化证据
- 验证通过意味着 LLM 的 trace 不是幻觉——方法签名确实存在于 Callgraph 中
- dataflow=1 已经正确反映了"有可达性证据但没有 taint 传播证据"

## 3. 实施计划

### 3.1 新增文件

#### `ampkit_static/callgraph_verifier.py`

```python
"""Callgraph verifier for LLM taint traces.

Verifies LLM's structured method signatures against the actual Callgraph
and Jimple IR produced by FlowDroid. This provides a deterministic,
independent verification layer that gives LLM findings partial dataflow
credit when the callgraph confirms reachability.

Verification levels:
  - callgraph_verified: Every edge in LLM's trace exists in the callgraph
  - jimple_verified: Source and sink methods exist in Jimple, intra-procedural
    data flow visible
  - unverified: Cannot confirm LLM's trace against available data
"""

def verify_llm_trace(
    llm_trace: dict,
    callgraph_edges: set[tuple[str, str]],
    jimple_methods: dict[str, list[str]],
) -> dict:
    """Verify LLM's taint trace against callgraph and Jimple data.

    Args:
        llm_trace: LLM's structured trace with method signatures.
            {
                "source_method_signature": "<com.example.A: Intent getIntent()>",
                "sink_method_signature": "<com.example.A: void startActivity(Intent)>",
                "intermediate_method_signatures": [...],
                "taint_trace_description": "getIntent() → startActivity()",
            }
        callgraph_edges: Set of (caller, callee) method signature pairs.
        jimple_methods: Dict of method_signature → list of Jimple statements.

    Returns:
        {
            "verification_level": "callgraph_verified" | "jimple_verified" | "unverified",
            "verified_edges": [(caller, callee), ...],
            "missing_edges": [(caller, callee), ...],
            "jimple_evidence": {...},
            "rationale": "..."
        }
    """
```

核心验证逻辑：

```python
def _verify_callgraph_edges(
    path: list[str],
    callgraph_edges: set[tuple[str, str]],
) -> tuple[list[tuple[str, str]], list[tuple[str, str]]]:
    """Verify each consecutive edge in the LLM's trace against the callgraph.

    Returns (verified_edges, missing_edges).
    """
    verified = []
    missing = []
    for i in range(len(path) - 1):
        caller = path[i]
        callee = path[i + 1]
        # Exact match
        if (caller, callee) in callgraph_edges:
            verified.append((caller, callee))
            continue
        # Fuzzy match: class.method() match (ignore return type and params)
        caller_short = _short_sig(caller)
        callee_short = _short_sig(callee)
        if any(
            _short_sig(e[0]) == caller_short and _short_sig(e[1]) == callee_short
            for e in callgraph_edges
        ):
            verified.append((caller, callee))
        else:
            missing.append((caller, callee))
    return verified, missing
```

```python
def _verify_jimple_flow(
    source_sig: str,
    sink_sig: str,
    jimple_methods: dict[str, list[str]],
) -> dict:
    """Verify intra-procedural data flow from source to sink in Jimple.

    Checks:
    1. Both methods exist in the Jimple IR
    2. The source method's return value is assigned to a local variable
    3. That local variable is used as an argument to the sink method

    This is a best-effort intra-procedural check — it cannot verify
    inter-procedural data flow.
    """
```

### 3.2 修改文件

#### `ampkit_static/evidence_chain.py`

1. 新增 `DATAFLOW_SCORES` 条目：

```python
DATAFLOW_SCORES = {
    # ... existing entries ...
    "callgraph_verified_llm": 1,  # Callgraph confirms reachability of LLM's trace
}
```

2. `score_dataflow()` 新增规则：

```python
# Callgraph-verified LLM trace: callgraph confirms reachability
if evidence_level == "callgraph_verified_llm":
    return (1, "callgraph-verified LLM trace: method reachability confirmed by CHA callgraph")
```

3. `score_completeness()` 新增规则：

```python
# Callgraph-verified LLM analysis: more complete than plain LLM
if evidence_level == "callgraph_verified_llm":
    return (1, "degraded: callgraph-verified LLM analysis (no automated taint path)")
```

4. `grade_verdict()` 新增规则（在 Rule 6a 之后）：

```python
# Rule 6b: Callgraph-verified LLM trace → needs_review
# LLM's trace was verified against the callgraph, giving partial dataflow
# credit. This is stronger than llm_semantic_analysis but weaker than
# static_taint_path. The finding can be upgraded if a tool later confirms
# the full taint path.
elif evidence_level == "callgraph_verified_llm":
    graded_verdict = "needs_review"
```

#### `ampkit_static/llm_adapter.py`

1. LLM prompt 改为要求产出结构化方法签名：

```json
{
  "source_method_signature": "<com.example.Activity: android.content.Intent getIntent()>",
  "sink_method_signature": "<com.example.Activity: void startActivity(android.content.Intent)>",
  "intermediate_method_signatures": [],
  "taint_trace_description": "getIntent() → startActivity()"
}
```

2. `parse_llm_response()` 解析新字段，存入 finding dict。

3. 新增 `collect_callgraph_data()` 函数，从 FlowDroid 的输出中提取 Callgraph 边集合和 Jimple 方法体。

#### `ampkit_static/pipeline.py`

1. 在 LLM 产出 finding 后、evidence chain 之前，调用 callgraph verifier：

```python
# ─── Callgraph verification of LLM traces ───
if llm_findings and flowdroid_primary_stage_dir:
    from ampkit_static.callgraph_verifier import verify_llm_trace
    from ampkit_static.callgraph_verifier import load_callgraph_edges, load_jimple_methods

    callgraph_edges = load_callgraph_edges(flowdroid_primary_stage_dir / "callgraph")
    jimple_methods = load_jimple_methods(flowdroid_primary_stage_dir / "jimple")

    for finding in llm_findings:
        llm_trace = finding.get("llm_trace") or {}
        if not llm_trace.get("source_method_signature"):
            continue
        verification = verify_llm_trace(llm_trace, callgraph_edges, jimple_methods)
        finding["callgraph_verification"] = verification
        if verification["verification_level"] in ("callgraph_verified", "jimple_verified"):
            finding["evidence_level"] = "callgraph_verified_llm"
            finding["evidence_type"] = "callgraph_verified_llm"
```

2. DEC-028 demotion 逻辑修正：

```python
# DEC-028 amendment: callgraph_verified_llm findings are NOT demoted
# in taint_required scenarios. The callgraph verification provides
# independent structural evidence.
if (
    finding.get("evidence_level") == "callgraph_verified_llm"
):
    pass  # Preserve verdict (needs_review from grade_verdict)
```

### 3.3 Callgraph 数据提取

当前 `_extract_callgraph_edges_from_serialized()` 是启发式的（从 Java 序列化对象中扫描 Jimple 签名）。需要改进：

**方案 A：改进现有提取逻辑**

当前代码从二进制文件中正则提取 Jimple 签名，然后按顺序构建邻接表。这不够可靠，因为：
- 连续签名不一定是调用关系
- 签名可能不完整或被截断

**方案 B：从 FlowDroid 的 taint path XML 中提取边**

FlowDroid 的 taint path XML 包含 `<PathElement>` 节点，每个节点有 `method` 属性。这些是已经过 callgraph 验证的边。但这只在 solver 成功时可用。

**方案 C：新增 Soot SceneTransformer 输出 Callgraph 为 JSON**

修改 FlowDroid 的 Java 代码，添加一个自定义 SceneTransformer，在 callgraph 构建完成后将其输出为 JSON 文件。这是最可靠的方法，但需要修改 FlowDroid。

**推荐**：先实施方案 A（改进现有提取逻辑），同时实施方案 B（从 taint path XML 提取边作为补充）。方案 C 作为后续优化。

### 3.4 Callgraph 边提取改进

```python
def load_callgraph_edges(callgraph_dir: Path) -> set[tuple[str, str]]:
    """Load callgraph edges from FlowDroid's output.

    Sources (in priority order):
    1. Text-based callgraph export (.txt, .json, .csv)
    2. Serialized Java callgraph (heuristic extraction)
    3. FlowDroid stderr log (callgraph statistics)

    Returns set of (caller_sig, callee_sig) pairs.
    """
    edges = set()

    # Try text-based export first
    for cf in sorted(callgraph_dir.iterdir()):
        if cf.suffix == ".json":
            try:
                data = json.loads(cf.read_text())
                for edge in data.get("edges", []):
                    edges.add((edge["caller"], edge["callee"]))
                return edges
            except (json.JSONDecodeError, KeyError):
                continue

    # Fallback: heuristic extraction from serialized Java objects
    heuristic_edges = _extract_callgraph_edges_from_serialized(callgraph_dir)
    if heuristic_edges:
        edges.update(heuristic_edges)

    # Fallback: extract from FlowDroid stderr
    stderr_path = callgraph_dir.parent / "stderr.txt"
    if stderr_path.is_file():
        stderr_edges = _extract_edges_from_stderr(stderr_path.read_text())
        edges.update(stderr_edges)

    return edges
```

### 3.5 Jimple 方法提取

```python
def load_jimple_methods(jimple_dir: Path) -> dict[str, list[str]]:
    """Load Jimple method bodies from FlowDroid's output.

    Returns dict of method_signature → list of Jimple statements.
    """
    methods = {}
    if not jimple_dir.is_dir():
        return methods

    for jf in sorted(jimple_dir.rglob("*.jimple")):
        try:
            content = jf.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue

        # Parse Jimple method declarations
        # Pattern: method_signature { ... statements ... }
        for match in re.finditer(
            r"(<[^>]+>)\s*\{([^}]*)\}",
            content,
        ):
            sig = match.group(1)
            body = match.group(2)
            statements = [line.strip() for line in body.split("\n") if line.strip()]
            methods[sig] = statements

    return methods
```

## 4. 打破循环的机制

### 4.1 循环描述

```
引擎不可靠 → 用 LLM 填补 → LLM 不可靠 → 降级 LLM → 引擎仍不可靠 → 再次用 LLM 填补
```

### 4.2 如何打破

| 阶段 | 旧行为 | 新行为 |
|---|---|---|
| 引擎不可靠（solver 崩溃） | LLM 产出 `llm_semantic_analysis`，dataflow=0 | LLM 产出 `callgraph_verified_llm`，dataflow=1 |
| LLM 不可靠 | 直接降级为 `info`（taint_required） | Callgraph 验证通过 → 不降级，保持 `needs_review` |
| 引擎仍不可靠 | 回到 LLM，但 LLM 产出仍然被降级 | LLM 产出有结构化支撑，不再被降级 |
| LLM 产出幻觉 | 无法区分 | Callgraph 验证失败 → `unverified` → dataflow=0 → 仍然被降级 |

**关键**：Callgraph 验证是一个**确定性、独立于 LLM 的**验证层。它不依赖 LLM 的判断，而是依赖 FlowDroid 的 CHA 构建阶段产出的结构化数据。这意味着：

1. LLM 的幻觉会被 Callgraph 验证拒绝（方法签名不存在于 Callgraph 中）
2. LLM 的正确推理会被 Callgraph 验证确认（方法签名存在且可达）
3. 验证结果不影响引擎的可靠性（Callgraph 是 CHA 构建的，比 IFDS solver 可靠得多）

### 4.3 反馈循环

```
旧循环（单向降级）：
  引擎失败 → LLM 填补 → LLM 被降级 → 无有效 finding → 下一轮又用 LLM → 又被降级

新循环（双向验证）：
  引擎失败 → LLM 填补 → Callgraph 验证 →
    ├─ 验证通过 → dataflow=1 → needs_review → 有效 finding
    └─ 验证失败 → dataflow=0 → heuristic_only → 仍然被降级，但原因明确
```

## 5. 风险分析

### 5.1 Callgraph 边提取的可靠性

当前 `_extract_callgraph_edges_from_serialized()` 是启发式的。如果提取不准确，可能导致：
- **假阳性**：LLM 产出的错误边被启发式提取误认为存在
- **假阴性**：LLM 产出的正确边被启发式提取遗漏

**缓解措施**：
- 方案 A：使用模糊匹配（`_short_sig`），允许签名格式不完全匹配
- 方案 B：从 taint path XML 中提取已验证的边作为补充
- 方案 C：长期方案——添加 Soot SceneTransformer 输出 Callgraph 为 JSON

### 5.2 CHA over-approximation

CHA 构建的 Callgraph 是 over-approximate 的。这意味着：
- 如果边在 Callgraph 中存在，方法 A **可能**调用方法 B（但不一定）
- 如果边在 Callgraph 中不存在，方法 A **一定不**调用方法 B

所以 Callgraph 验证通过只能说明"可达性"，不能说明"taint 传播"。这已经反映在 dataflow=1 的评分中。

### 5.3 LLM 产出结构化签名的能力

LLM 能否可靠地产出 Jimple 方法签名？这取决于 LLM 的 prompt 和输入。

**当前 LLM 已经读 Jimple+Callgraph**，所以它看到的方法签名格式是 Jimple 格式。要求它产出 Jimple 方法签名是合理的。

**缓解措施**：如果 LLM 产出的签名格式不标准，使用模糊匹配（`_short_sig`）进行验证。

### 5.4 对现有 verdict 的影响

| 现有 evidence_level | 现有 verdict | 新 verdict | 变化 |
|---|---|---|---|
| static_taint_path | proven | proven | 无变化 |
| llm_semantic_analysis | needs_review | needs_review | 无变化 |
| llm_semantic_analysis (taint_required, not callgraph_only) | info (demoted) | info (demoted) | 无变化 |
| llm_semantic_analysis (taint_required, callgraph_only) | needs_review | needs_review | 无变化 |
| **callgraph_verified_llm** (新) | N/A | needs_review | **新增** |
| **callgraph_verified_llm** (taint_required) | N/A | needs_review | **不降级** |

## 6. 与现有决策的关系

| 决策 | 关系 |
|---|---|
| DEC-020 | 本方案不改变"去掉真机，全量静态"的决策 |
| DEC-021 | 本方案严格遵守"LLM 不能单独产生 proven"——dataflow=1 不足以达到 proven |
| DEC-022 | 本方案直接应对 FlowDroid solver NPE 的问题——Callgraph 验证不依赖 solver |
| DEC-026 | 本方案扩展了 DEC-026 的四维评分体系，新增 `callgraph_verified_llm` 的评分规则 |
| DEC-027 | 本方案与 DEC-027 的"LLM 定位为语义 reviewer"一致——Callgraph 验证是结构化验证，不是语义验证 |

## 7. 验证计划

### 7.1 单元测试

1. `test_callgraph_verifier.py`：
   - 测试 `_verify_callgraph_edges()` 的精确匹配和模糊匹配
   - 测试 `_verify_jimple_flow()` 的 intra-procedural 数据流检查
   - 测试 `verify_llm_trace()` 的三个验证级别
   - 测试边界情况（空 Callgraph、空 Jimple、不匹配的签名）

2. `test_evidence_chain.py` 扩展：
   - 测试 `callgraph_verified_llm` 的 dataflow=1 评分
   - 测试 `grade_verdict()` 的 Rule 6b
   - 测试 total score 在 `callgraph_verified_llm` 下的正确计算

### 7.2 集成测试

1. 使用 fixture APK（`verify-fix8`、`intent-redirect`）跑一次完整扫描
2. 验证 LLM 产出的 trace 是否被 Callgraph 验证
3. 验证 `callgraph_verified_llm` finding 的 verdict 是否为 `needs_review`
4. 验证 DEC-028 demotion 不会降级 `callgraph_verified_llm` finding

### 7.3 对比测试

1. 同一 APK，两次扫描：
   - `callgraph_only=False`（solver 成功）→ `static_taint_path` → `proven`
   - `callgraph_only=True`（solver 不运行）→ `callgraph_verified_llm` → `needs_review`
2. 验证 `needs_review` 的 finding 数量和质量是否合理

## 8. 不确定性

| # | 不确定性 | 风险 | 缓解 |
|---|---|---|---|
| 1 | Callgraph 边提取的准确性 | 高 | 方案 A（改进启发式）+ 方案 B（从 taint path XML 提取）+ 方案 C（长期 Soot SceneTransformer） |
| 2 | LLM 产出 Jimple 方法签名的能力 | 中 | 模糊匹配 + prompt engineering |
| 3 | CHA over-approximation 导致假阳性 | 低 | dataflow=1 已经正确反映了"可达性但不保证 taint 传播" |
| 4 | Jimple 方法提取的准确性 | 中 | Jimple 格式是标准化的，正则提取应该可靠 |

## 9. 里程碑

| Phase | 内容 | 预估时间 |
|---|---|---|
| Phase 1 | `callgraph_verifier.py` + `evidence_chain.py` 修改 + 单元测试 | 2-3 天 |
| Phase 2 | `llm_adapter.py` prompt 修改 + `pipeline.py` 集成 | 1-2 天 |
| Phase 3 | 集成测试 + 对比测试 | 1 天 |
| Phase 4 | 方案 C（Soot SceneTransformer 输出 Callgraph 为 JSON） | 2-3 天（可选） |

## Invalidation condition

1. 实验证明 Callgraph 边提取的假阳性率超过 20%（LLM 的错误 trace 被误认为验证通过），且无法通过模糊匹配阈值调整解决。
2. LLM 产出 Jimple 方法签名的能力不足（< 50% 的 LLM finding 能产出结构化签名），导致大多数 LLM finding 无法被验证。
3. Callgraph 验证通过但 taint 传播实际不存在的比例超过 30%（CHA over-approximation 导致的假阳性），使得 `callgraph_verified_llm` 的 `needs_review` verdict 不再可信。

## Documents affected

`ampkit_static/callgraph_verifier.py`（新增）、`ampkit_static/evidence_chain.py`、`ampkit_static/llm_adapter.py`、`ampkit_static/pipeline.py`、`decision_log.md`
