# AIPK 污点追踪与 LLM 耦合排查报告

## 一、各阶段构建的数据结构

```mermaid
graph TD
    subgraph 长时间运行["🔴 长时间运行（分钟级）"]
        APK[APK 文件<br/>89MB] -->|JADX 反编译<br/>~3-5min| JAVA[Java 源码树<br/>27K .java 文件<br/>192MB on disk]
        APK -->|AppShark<br/>~2-5min| AS_JSON[results.json<br/>Jimple 污点路径<br/>~97KB]
        APK -->|FlowDroid<br/>~10-30min| FD_XML[flowdroid_results.xml<br/>Soot IFDS 污点路径<br/>+ PathElement 链]
    end

    subgraph 快速运行["🟢 快速运行（秒级）"]
        APK -->|aapt dump<br/>~5s| MANIFEST[manifest_xmltree.txt<br/>组件导出/权限/browsable]
        JAVA -->|Semgrep<br/>~10-30s| SG_JSON[results.json<br/>source/sink/guard facts]
        JAVA -->|LLM API<br/>~30-60s/scenario| LLM_JSON[response.json<br/>LLM findings]
    end

    style 长时间运行 fill:#ffcdd2
    style 快速运行 fill:#c8e6c9
```

### 各工具构建的内部数据结构

| 工具 | 内部构建 | 暴露给 Python 的 | 格式 |
|------|---------|-----------------|------|
| **JADX** | DEX → Smali → Java AST | `sources/` 目录（.java 文件） | 文件树 |
| **AppShark** (Soot) | Jimple body + CHA callgraph + IFDS data-flow | `results.json`（Jimple 字符串路径） | JSON |
| **FlowDroid** (Soot) | Jimple body + CHA/SPARK callgraph + IFDS solver | `flowdroid_results.xml`（PathElement 链） | XML |
| **Semgrep** | AST pattern matching | `results.json`（fact 列表） | JSON |
| **Manifest** | aapt XML tree parser | `manifest_facts` dict | Python dict |
| **LLM** | 无内部结构，纯文本 prompt→response | `response.json` + `llm-findings.json` | JSON |

**关键发现**：AppShark 和 FlowDroid 都基于 Soot，内部都构建了 **Jimple body + callgraph + IFDS data-flow**，但它们各自独立运行，**没有共享任何内部数据结构**。

---

## 二、运行次数：谁运行一次，谁运行 N 次

```mermaid
graph LR
    subgraph 运行一次_共享结果["运行一次 → 结果共享"]
        J[JADX<br/>1次] -->|源码树| S[Semgrep<br/>1次]
        J -->|源码树| L1[LLM<br/>N次/scenario]
        J -->|源码树| G[GuardEvaluator<br/>N次/scenario]
        A[AppShark<br/>1次<br/>所有规则批量] -->|按rule_name路由| A1[scenario 1 paths]
        A --> A2[scenario 2 paths]
        A --> A3[scenario N paths]
        F[FlowDroid<br/>1次<br/>所有sink合并] -->|按sink签名路由| F1[scenario 1 paths]
        F --> F2[scenario 2 paths]
        F --> F3[scenario N paths]
    end

    subgraph 运行N次["每 scenario 运行一次"]
        L1
        L2[LLM Gap<br/>N次/scenario]
        CV[Cross-validation<br/>N次/batch]
        G
    end

    style 运行一次_共享结果 fill:#c8e6c9
    style 运行N次 fill:#fff9c4
```

### 详细运行次数表

| 工具 | 运行次数 | 共享方式 | 共享粒度 |
|------|---------|---------|---------|
| **JADX** | 1 次 | 源码树写入磁盘，所有下游读取 | 整个 APK |
| **Semgrep** | 1 次 | facts 列表按 scenario_id 分组 | 按 scenario_id |
| **AppShark** | 1 次 | 一次运行所有规则，结果按 `rule_name` 路由到各 scenario | 按 rule_name |
| **FlowDroid** | 1 次 | 一次运行（所有 sink 签名合并），结果按 `sink_method_signature` 路由 | 按 sink 签名 |
| **LLM 分析** | **N 次**（每 scenario 一次） | 无共享，独立调用 | 每 scenario |
| **LLM Gap** | **N 次**（每 scenario 一次） | 无共享，独立调用 | 每 scenario |
| **Cross-validation** | **N/batch_size 次** | 批量处理，每批 5 个 finding | 按 finding 批次 |
| **GuardEvaluator** | **N 次**（每 taint path 一次） | 无共享 | 每 taint path |

---

## 三、污点追踪与 LLM 的耦合方式

```mermaid
flowchart TD
    subgraph 污点引擎["污点追踪引擎"]
        AS[AppShark<br/>1次运行]
        FD[FlowDroid<br/>1次运行]
    end

    subgraph 共享数据["共享数据层"]
        TPS["taint_paths_per_scenario<br/>dict[scenario_id → list[taint_path]]"]
        IC["intermediate_contexts<br/>dict[scenario_id → context]"]
    end

    subgraph LLM["LLM 消费"]
        L1["run_llm_analysis()<br/>每 scenario 1 次"]
        L2["build_scenario_prompt()"]
        L3["_build_taint_path_section()"]
        L4["_build_intermediate_analysis_section()"]
    end

    AS -->|appshark_paths()| TPS
    FD -->|按sink路由| TPS
    TPS -->|scenario_taint_paths| L1
    IC --> L1

    L1 --> L2
    L2 --> L3
    L2 --> L4

    L3 -->|"taint_path → prompt 文本<br/>source→propagation→sink"| LLM_API[LLM API]
    L4 -->|"selector + semgrep_facts +<br/>flowdroid diagnostics +<br/>appshark status"| LLM_API

    style TPS fill:#fff9c4,stroke:#f9a825,stroke-width:2px
    style IC fill:#fff9c4,stroke:#f9a825,stroke-width:2px
```

### 耦合数据流详解

**LLM 从污点追踪获取两种数据：**

| 数据 | 类型 | 传递方式 | LLM 如何使用 |
|------|------|---------|-------------|
| `taint_paths` | 具体污点路径（source→propagation→sink） | 函数参数 | 写入 prompt 的 taint path section，帮助 LLM 定位数据流 |
| `intermediate_context` | 污点引擎的元信息（selector 决策、semgrep facts、flowdroid/appshark 诊断） | 函数参数 | 写入 prompt 的 intermediate section，告诉 LLM 引擎完成了什么 |

**LLM 反向影响污点追踪：无。** LLM 的输出是 `evidence_level=static_llm_analysis` 的 findings，通过 UNION 合并到污点追踪的 findings 中，但**不影响污点追踪的执行**。

---

## 四、长时间运行内容的共享压缩分析

### 当前共享情况

```mermaid
graph TD
    subgraph 已共享["✅ 已共享（避免重复计算）"]
        J1["JADX 源码树<br/>~3-5min<br/>Semgrep + LLM + GuardEvaluator 共享"]
        AS1["AppShark 单次运行<br/>~2-5min<br/>所有 scenario 共享结果"]
        FD1["FlowDroid 单次运行<br/>~10-30min<br/>所有 scenario 共享结果"]
    end

    subgraph 未共享_可压缩["🔴 未共享（可压缩）"]
        AS2["AppShark 的 Soot callgraph<br/>~2min 构建<br/>FlowDroid 重新构建一次"]
        FD2["FlowDroid 的 Soot callgraph<br/>~3min 构建<br/>AppShark 重新构建一次"]
        SS["SourcesAndSinks.txt<br/>同一份 source/sink 定义<br/>AppShark 和 FlowDroid 各自内置"]
    end

    subgraph 无法共享["🟡 无法共享（本质不同）"]
        LLM1["LLM API 调用<br/>每 scenario 需要不同 prompt<br/>无法共享"]
        GE1["GuardEvaluator<br/>每 taint path 读不同源文件<br/>无法共享"]
    end

    style 已共享 fill:#c8e6c9
    style 未共享_可压缩 fill:#ffcdd2
    style 无法共享 fill:#fff9c4
```

### 最大的重复计算：AppShark 与 FlowDroid 的 Soot callgraph

| | AppShark | FlowDroid | 重复? |
|---|---------|---------|------|
| **Soot 初始化** | ✅ 独立 | ✅ 独立 | 🔴 重复 |
| **DEX → Jimple** | ✅ 独立 | ✅ 独立 | 🔴 重复 |
| **Callgraph 构建** | CHA | CHA/RTA/SPARK | 🔴 重复（算法不同但数据相同） |
| **IFDS solver** | AppShark 自有 | FlowDroid 自有 | 🟡 不同实现 |
| **Source/Sink 定义** | 内置规则 | SourcesAndSinks.txt | 🟡 部分重叠 |
| **运行时间** | ~2-5min | ~10-30min | — |

**AppShark 和 FlowDroid 都独立运行 Soot，各自构建 Jimple body + callgraph。** 对于同一个 89MB 的 APK，这相当于重复了 ~5min 的 callgraph 构建。

---

## 五、当前崩溃原因分析

```
FlowDroid CHA: OOM, skipping remaining algorithms
→ 进入 nocallbacks+onecomponentatatime fallback
→ run_process() 超时后尝试 os.killpg(SIGKILL)
→ PermissionError: [Errno 1] Operation not permitted
→ 进程崩溃，未捕获异常
```

**根因**：`run_process()` 第 145 行的 `os.killpg(proc.pid, signal.SIGKILL)` 在 macOS 上对 `start_new_session=True` 启动的进程组可能没有权限。需要添加 `try/except PermissionError` 处理。

---

## 六、运行一次、按场景读取分析 — 当前实现 vs 可优化

### 当前已实现"运行一次、按场景路由"

```mermaid
flowchart LR
    subgraph FlowDroid["FlowDroid: 运行 1 次"]
        FD_RUN["单次运行<br/>所有 sink 合并到一个<br/>SourcesAndSinks.txt"]
        FD_XML["flowdroid_results.xml<br/>所有 source→sink 路径"]
        FD_PARSE["parse_flowdroid_xml()"]
        FD_NORM["normalize_flowdroid_results()"]
    end

    FD_RUN --> FD_XML --> FD_PARSE --> FD_NORM

    subgraph 路由["按 sink 签名路由"]
        R1["sink 含 loadUrl →<br/>android.deeplink-webview"]
        R2["sink 含 startActivity →<br/>android.intent-redirect"]
        R3["sink 含 rawQuery →<br/>android.provider-sql"]
        R4["sink 含 exec →<br/>android.injection-command"]
    end

    FD_NORM --> R1
    FD_NORM --> R2
    FD_NORM --> R3
    FD_NORM --> R4

    style FlowDroid fill:#c8e6c9
    style 路由 fill:#e1f5fe
```

### LLM 的"运行一次"优化空间

**当前**：LLM 每 scenario 独立调用，每次都重新收集源码、构建 prompt。

**可优化**：LLM 可以合并 scenarios，一次调用覆盖多个 pattern：

| 方案 | 优点 | 缺点 |
|------|------|------|
| **当前：每 scenario 1 次** | prompt 精准，每 scenario 独立调优 | API 调用多，token 浪费在重复的源码上 |
| **合并同层 scenario** | 减少源码重复传输 | prompt 过长，LLM 可能遗漏 |
| **源码共享 + scenario 分开** | 源码只传一次，scenario prompt 轻量 | 需要改 LLM API 调用方式（如 Anthropic 的 multi-turn） |
| **两阶段：先扫描后精读** | 先快速扫描所有 scenario，再精读有发现的 | 增加复杂度，两次 API 调用 |

**推荐**：源码共享 + scenario 分开。当前 `collect_source_files()` 每次都重新扫描文件系统，可以缓存源码列表，只替换 scenario-specific 的 prompt 部分。
