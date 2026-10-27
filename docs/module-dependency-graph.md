# AIPK 模块依赖图（不含 LLM）

## 阶段分区依赖图

```mermaid
flowchart TB
  subgraph P0["Phase 0: Preflight"]
    CLI["cli.py"]
    Pipeline["pipeline.py"]
    Preflight["preflight()"]
  end

  subgraph P1["Phase 1: Static Analysis"]
    Manifest["inspect_manifest()"]
    JADX["run_jadx()"]
    Semgrep["run_semgrep()"]
    ScenarioPack["scenario_pack.py"]
  end

  subgraph P2["Phase 2: Deep Analysis"]
    Selector["select_deep()"]
    SigDiscovery["signature_discovery.py"]
    AppShark["run_appshark()"]
    FlowDroid["flowdroid_adapter.py"]
  end

  subgraph P3["Phase 3: Judge & Aggregation"]
    GuardEval["guard_evaluators.py"]
    SourceMapper["source_mapper.py"]
    UnionAgg["union_aggregator.py"]
    EvidenceChain["evidence_chain.py"]
    CrossVal["cross_validation.py"]
  end

  subgraph P4["Phase 4: Reporting"]
    ReportFields["report_fields.py"]
    FullValidation["full_validation.py"]
  end

  %% Phase 0 internal
  CLI --> Pipeline
  Pipeline --> Preflight

  %% Phase 0 → Phase 1
  Pipeline --> Manifest
  Pipeline --> JADX
  Pipeline --> Semgrep
  Semgrep --> ScenarioPack

  %% Phase 1 → Phase 2
  Pipeline --> Selector
  Selector --> ScenarioPack
  Pipeline --> SigDiscovery
  SigDiscovery --> ScenarioPack
  Pipeline --> AppShark
  AppShark --> ScenarioPack
  Pipeline --> FlowDroid
  FlowDroid --> ScenarioPack

  %% Phase 2 cross-deps
  SigDiscovery -.->|JADX sources| JADX
  FlowDroid -.->|source/sink models| SigDiscovery
  AppShark -.->|JADX sources| JADX

  %% Phase 2 → Phase 3
  Pipeline --> GuardEval
  GuardEval --> ScenarioPack
  Pipeline --> SourceMapper
  SourceMapper -.->|JADX sources| JADX
  Pipeline --> UnionAgg
  Pipeline --> EvidenceChain
  Pipeline --> CrossVal

  %% Phase 3 cross-deps
  GuardEval -.->|source file| SourceMapper
  EvidenceChain -.->|verdict grading| UnionAgg
  CrossVal -.->|advisory review| EvidenceChain

  %% Phase 3 → Phase 4
  Pipeline --> ReportFields
  Pipeline --> FullValidation
  ReportFields -.->|OWASP/CVSS| EvidenceChain
  FullValidation -.->|detection matrix| ScenarioPack

  %% Phase styles
  style P0 fill:#e8f5e9,stroke:#4caf50,stroke-dasharray:5 5
  style P1 fill:#e3f2fd,stroke:#2196f3,stroke-dasharray:5 5
  style P2 fill:#fff3e0,stroke:#ff9800,stroke-dasharray:5 5
  style P3 fill:#f3e5f5,stroke:#9c27b0,stroke-dasharray:5 5
  style P4 fill:#fce4ec,stroke:#e91e63,stroke-dasharray:5 5
```

## 模块一览（按阶段）

| 阶段 | 模块 | 职责 | 依赖 |
|------|------|------|------|
| **P0 Preflight** | `cli.py` | CLI 入口 | `pipeline.scan_apk` |
| | `pipeline.py` | 编排器 + 通用工具 | `scenario_pack`, `signature_discovery`, `flowdroid_adapter`, `union_aggregator`, `evidence_chain`, `cross_validation`, `guard_evaluators`, `source_mapper`, `report_fields`, `full_validation` |
| **P1 Static** | `scenario_pack.py` | 场景配置加载 | `scenario-pack.json` |
| | `inspect_manifest()` | aapt2 解析 Manifest | — |
| | `run_jadx()` | JADX 反编译 | — |
| | `run_semgrep()` | Semgrep 模式匹配 | `scenario_pack` |
| **P2 Deep** | `select_deep()` | 场景选择器 | `scenario_pack` |
| | `signature_discovery.py` | Semgrep→Soot 签名转换 | JADX sources |
| | `run_appshark()` | AppShark 污点分析 | `scenario_pack` |
| | `flowdroid_adapter.py` | FlowDroid 污点分析 | `scenario_pack`, `pipeline.run_process` |
| **P3 Judge** | `guard_evaluators.py` | Guard 证明义务评估 | `scenario_pack` |
| | `source_mapper.py` | Jimple→JADX 源码行映射 | JADX sources |
| | `union_aggregator.py` | UNION 多引擎去重合并 | — |
| | `evidence_chain.py` | 4维证据评分 + verdict 定级 | — |
| | `cross_validation.py` | LLM 交叉验证（advisory） | `llm_adapter` |
| **P4 Report** | `report_fields.py` | OWASP/CVSS/报告字段 | — |
| | `full_validation.py` | 70项检测矩阵 | `scenario_pack`, `report_fields` |

## 数据流方向

```
APK ──→ Preflight ──→ Manifest ──┐
                      JADX ───────┤
                      Semgrep ────┤
                      ScenarioPack─┤
                                   ↓
                      Selector ──→ [AppShark + FlowDroid]
                      SigDiscovery ↗        ↘
                                   ↓
                      GuardEval ──→ SourceMapper ──→ UNION Aggregator
                                   ↓
                      EvidenceChain ──→ CrossValidation
                                   ↓
                      ReportFields ──→ FullValidation ──→ Report
```

## 关键设计约束

- **pipeline.py 是唯一编排者**：所有模块只被 pipeline.py 调用，模块间无直接调用（除 `flowdroid_adapter` 调用 `pipeline.run_process`/`write_json`）
- **ScenarioPack 是配置中心**：所有阶段通过 `ScenarioConfig` 获取规则、选择器、guard 策略、dataflow 模型
- **JADX sources 是共享资源**：P1 产出，P2/P3 消费（签名发现、源码映射、Guard 评估）
- **UNION 铁律**：`union_aggregator` 只合并不删除，`evidence_chain` 只降级不删除
