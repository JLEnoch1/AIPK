# AIPK 结构（骨架 · C4 架构图 + 依赖图）

> 认知顺序第 2 层：认清结构。先有「肉身」（数据模型），再看「骨架」（模块边界 + 依赖方向）。
> 本文档分两部分：① C4 四层架构图（Context → Container → Component）；② IDE 依赖图（模块 import 与引擎调用边界）。
>
> ⚠️ **诚实标注**：当前 checkout（branch `fix/flowdroid-alias-null-abstraction`，仅 2 个 commit）实际实现的是
> **static-m0 单场景 vertical slice**（4 引擎，无 LLM/无 callgraph_only/无 merge）。
> `project-state.yaml` 描述的 7-stage 完整管线（含 FlowDroid/LLM/merge/cross-validation/双源 callgraph）是**目标态**，
> 其代码**不在当前 checkout**。本文档以「当前实现态」为主，§5 单独列出「实现态 vs 目标态」的差距。

---

## 1. C4 Level 1 —— Context（系统边界）

```mermaid
flowchart LR
    Dev["开发者 / 安全工程师<br/>(非安全专家)"]
    AIPK["AIPK<br/>Android 应用静态安全扫描<br/>[系统: 纯静态, 无真机 DEC-013]"]

    Dev -- "提交 APK" --> AIPK
    AIPK -- "返回报告<br/>(finding + evidence chain + verdict)" --> Dev

    subgraph Ext["外部工具链 (引擎)"]
        AAPT2["aapt2<br/>(manifest 解析)"]
        JADX["jadx<br/>(反编译 Java)"]
        SEM["semgrep<br/>(source/sink/guard 事实)"]
        AS["AppShark<br/>(污点路径深扫)"]
    end

    subgraph Dep["运行时依赖"]
        SDK["Android SDK<br/>(build-tools)"]
        JDK["JDK 11<br/>(AppShark 运行)"]
    end

    AIPK -- "调用" --> Ext
    Ext -- "依赖" --> Dep
    AIPK -- "读写缓存" --> Cache[".ampkit-cache/"]
```

**边界说明**：
- **输入**：单个 APK（≤2GB，ZIP 条目 ≤200k，解压后 ≤8GB，比例校验防 zip-bomb）
- **输出**：`output/` 证据包（见数据模型文档 §0）
- **系统属性**：纯静态、无真机/模拟器（DEC-013），单场景授权扫描（审计本企业自有 App）
- **外部系统**：4 个引擎全部通过子进程调用（`run_process`），非库内嵌

---

## 2. C4 Level 2 —— Container（容器视图）

```mermaid
flowchart TB
    subgraph Entry["入口层"]
        SH["ampkit<br/>(shell 脚本)"]
        CLI["ampkit_static/cli.py<br/>argparse + scan_apk 调度"]
    end

    subgraph Core["编排核心 (Python 包 ampkit_static)"]
        PIPE["pipeline.py<br/>(1379 行, 编排 + 各引擎适配 + judge)"]
        SCEN["scenario_pack.py<br/>(场景配置加载)"]
        GUARD["guard_evaluators.py<br/>(guard 证据评估)"]
    end

    subgraph Config["配置 / 规则"]
        PACK["scenario-pack.json<br/>(场景包)"]
        RULES["rules/<br/>semgrep/*.yml + appshark/*.json"]
    end

    subgraph Engines["外部引擎 (子进程)"]
        AAPT2["aapt2"]
        JADX["jadx"]
        SEM["semgrep"]
        AS["AppShark (JDK11)"]
    end

    SH --> CLI
    CLI --> PIPE
    PIPE --> SCEN
    PIPE --> GUARD
    PIPE --> PACK
    PIPE --> RULES
    PIPE -- "subprocess" --> AAPT2
    PIPE -- "subprocess" --> JADX
    PIPE -- "subprocess" --> SEM
    PIPE -- "subprocess" --> AS
    PIPE -- "读写" --> Cache[".ampkit-cache/{jadx,semgrep,appshark}"]
```

**容器清单**：

| 容器 | 类型 | 技术 | 职责 |
|---|---|---|---|
| `ampkit` + `cli.py` | 入口 | shell + Python | CLI 解析、`scan_apk` 调度、退出码 |
| `pipeline.py` | 编排核心 | Python | 全流水线 + 5 个引擎适配函数 + judge + 报告 |
| `scenario_pack.py` | 配置层 | Python | 解析 `scenario-pack.json` → `ScenarioConfig` |
| `guard_evaluators.py` | 评估层 | Python | 场景化 guard 证明义务评估（注册表模式） |
| `aapt2` | 引擎 | Android SDK 工具 | dump manifest xmltree → 导出事实 |
| `jadx` | 引擎 | Java CLI | APK → Java 源码（`--no-res --show-bad-code`） |
| `semgrep` | 引擎 | Python venv | 规则匹配 → source/sink/guard 事实 |
| `AppShark` | 引擎 | Java (JDK11) | 污点路径深扫 → vulners[] |

---

## 3. C4 Level 3 —— Component（pipeline 内部组件）

`pipeline.py` 内部按职责可切分为 5 组组件（对应函数簇）：

```mermaid
flowchart TB
    subgraph Orchestrator["编排器"]
        SCAN["scan_apk()<br/>主流程编排"]
    end

    subgraph Utility["通用工具"]
        PROC["run_process()<br/>子进程 + RSS 监控 + 超时"]
        HASH["stable_hash() / sha256_file()<br/>ID 与哈希"]
        IO["write_json() / write_jsonl()<br/>原子落盘"]
    end

    subgraph Stages["阶段适配器 (每个对应一个引擎)"]
        PF["preflight()<br/>APK 校验 + DEX profile"]
        MF["inspect_manifest()<br/>→ aapt2"]
        JX["run_jadx()<br/>→ jadx"]
        SG["run_semgrep() + normalize_semgrep()<br/>→ semgrep → FACT[]"]
        SEL["select_deep()<br/>selector 判定"]
        ASH["run_appshark() + appshark_paths()<br/>→ AppShark → APPSHARK_PATH[]"]
    end

    subgraph Judge["判定层"]
        JDG["judge()<br/>path → FINDING + GUARD_TRACE"]
        EVAL["evaluate_guard()<br/>→ guard_evaluators"]
        LOC["locate_source_for_path() / fact_for_path()<br/>源定位"]
    end

    subgraph Output["输出层"]
        RPT["render_report()<br/>report.md"]
        EVI["build_evidence_index()<br/>evidence-index.json"]
        MAN["manifest.json 打包"]
    end

    SCAN --> PF --> MF --> JX --> SG
    SG --> SEL
    SEL -->|"selected=true"| ASH
    ASH --> JDG
    JDG --> EVAL
    JDG --> LOC
    SCAN --> RPT
    SCAN --> EVI
    SCAN --> MAN
    PROC -.->|"被所有阶段适配器复用"| Stages
    HASH -.->|"ID 生成"| Stages
    HASH -.->|"ID 生成"| Judge
    IO -.->|"落盘"| SCAN
```

**组件关键交互**（对应数据模型 §5 血缘）：
1. `scan_apk` 串起 preflight → manifest → jadx → semgrep 四个**共享阶段**（全 APK 一次）
2. 然后对 `scenario_pack` 里**每个场景**循环：`select_deep` → `run_appshark` → `judge`
3. `select_deep` 是「快速门」：manifest 事实 + semgrep 事实计数决定是否进入昂贵的 AppShark 深扫
4. `judge` 把 AppShark 的每条 path 交给 `evaluate_guard`（`guard_evaluators` 注册表按 `scenario_id` 分派）
5. 最后 `render_report` + `manifest` + `evidence-index` 打包证据链

---

## 4. IDE 依赖图（模块 import + 文件依赖）

### 4.1 Python 模块 import 依赖

```mermaid
flowchart LR
    CLI["cli.py"] --> PIPE["pipeline.py"]
    PIPE --> SCEN["scenario_pack.py"]
    PIPE --> GUARD["guard_evaluators.py"]
    PIPE --> PACK["scenario-pack.json<br/>(数据, 非 import)"]
    PIPE --> RULES["rules/<br/>(数据)"]
    PIPE --> TOOLS[".tools/<br/>(引擎二进制)"]
```

**依赖方向很干净**：`cli → pipeline → {scenario_pack, guard_evaluators}`，单向、无环。
- `pipeline.py` 只 **import** 两个自研模块：`scenario_pack`（`ScenarioPack`）和 `guard_evaluators`（`GuardEvaluator`，且在 `evaluate_guard` 内**延迟 import**）
- `guard_evaluators.py` 不依赖 `pipeline.py`（纯函数 + 注册表），可独立测试
- `scenario_pack.py` 零内部依赖（只读 JSON）

### 4.2 引擎调用边界（进程边界）

```mermaid
flowchart TB
    PIPE["pipeline.py"] -->|"find_aapt2() → subprocess"| AAPT2["aapt2"]
    PIPE -->|"find_jadx() → subprocess"| JADX["jadx"]
    PIPE -->|"find_semgrep() → subprocess"| SEM["semgrep"]
    PIPE -->|"find_appshark() → java -jar"| AS["AppShark"]
    PIPE -->|"cache 读写"| CACHE[".ampkit-cache/"]
```

**引擎定位与查找策略**（`find_*` 函数，都是「候选列表 + `executable()`」模式）：

| 引擎 | 查找优先级 | 运行方式 | 关键约束 |
|---|---|---|---|
| aapt2 | env `AAPT2` → SDK build-tools `*/aapt2` → PATH | 子进程 | 缺则 `status=unavailable` |
| jadx | env `JADX_BIN` → PATH → `/opt/homebrew/bin/jadx` | 子进程 | `--no-res --show-bad-code` |
| semgrep | env `SEMGREP_BIN` → `.tools/semgrep-venv/bin` → PATH | 子进程 | 规则 `rules/semgrep/static-m0.yml` |
| AppShark | env `APPSHARK_HOME` → `.tools/appshark` → `/tmp/aipk-appshark` | `java -Xmx4g -jar AppShark-*-all.jar` (JDK11) | `maxThread=1`，超时默认 240s |

### 4.3 规则与场景的配置依赖（结构上的「变化轴」）

```
scenario-pack.json ──(scenario_id 关联)──▶ rules/appshark/DeepLinkWebView.json
      │                                        │
      │ appshark_rules.rule_name ──────────────┘ (category=WebViewRisk)
      │ semgrep_rules ──────────────────────▶ rules/semgrep/static-m0.yml
      │ guard.sink_method_signature ────────▶ guard_evaluators.DeeplinkWebViewGuardEvaluator
      │ verdicts{status→verdict} ───────────▶ judge() 的 verdict 映射
```

> 这条「配置→规则→评估器」的三角依赖是**扩展新场景的唯一变化轴**：新增一个 scenario 需要同时动
> `scenario-pack.json`、一条 AppShark rule、一条 semgrep rule、一个 `GuardEvaluator` 子类（注册到 `_registry`）。

---

## 5. 实现态 vs 目标态（骨架的真实 gap）

| 维度 | 当前实现态（此 checkout） | 目标态（project-state.yaml G2/G3） |
|---|---|---|
| 引擎集 | aapt2 + jadx + semgrep + AppShark（4 个） | + FlowDroid 2.15.1-patched（3 处自改）、LLM (glm-5.1) |
| 污点路径 | AppShark 深扫（单规则） | + CHA callgraph_only + callgraph_verifier |
| LLM | **无** | 语义评审（DEC-027）、per-method 污点推理（H7, 80%） |
| callgraph | **无** | 双源合并（Jimple + JADX, PLAN-001 cha_exporter） |
| 判定 | judge()（guard 评估 → verdict） | + merge + cross-validation（多引擎融合） |
| 场景数 | 1（android.deeplink-webview） | P0/P1/P2 分级多场景 |
| 代码量 | pipeline.py 1379 行 | 7 stage 模块，pipeline.py 2857 行（PLAN-011 后） |

**`scripts/` 目录的补充认知**（当前 checkout 里的「认知/可视化层」，非运行时产品）：

| 脚本 | 用途 |
|---|---|
| `route-map.py` | 渲染已验证 vs 已否决的实现路线 |
| `dashboard.py` | 三维进度可视化 |
| `determined-state.py` | 五视角「已确定/已否决/待定」报告 |
| `graph-*.py`（force/dag/html/state） | 把 `project-state.yaml` 渲染成知识图谱（graph.html/svg 等） |
| `verify_*.py`（contracts/identity/sbom/cache_invalidation/static_slice/malicious_zip） | 契约/身份/SBOM/缓存/切片/恶意 zip 验证 |
| `benchmark_static_m0.py` / `run_fault_matrix.py` | 性能基准 / 故障注入矩阵 |

这些脚本围绕 `project-state.yaml`（认知知识图谱）+ `evidence/`（实验证据）运作，是**决策沉淀与验证层**，与 `ampkit_static/`（产品运行时）形成两条平行结构线。
