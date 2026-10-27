# AMPKIT 目标分解树

> 根节点是整体目标，逐层展开为子目标和具体操作。每个叶子节点都可追溯到代码、文档和验收条件。

---

## 树形结构

```
AMPKIT
│
├── G1: 对企业自有 APK 输出可整改的安全审计报告
│   │
│   ├── G1.1: 采集事实——从 APK 中提取安全相关信息
│   │   │
│   │   ├── G1.1.1: 提取 Manifest 攻击面
│   │   │   ├── O: aapt2 解析 AndroidManifest.xml → 组件/权限/intent-filter facts
│   │   │   ├── O: 识别 exported Activity/Service/Receiver/Provider
│   │   │   ├── O: 检查 debuggable、allowBackup、usesCleartextTraffic
│   │   │   └── 假设: aapt2 能正确解析所有 Manifest 变体
│   │   │       文档: 03_system_design.md C03, DES-001
│   │   │       代码: ampkit_static/pipeline.py (preflight)
│   │   │
│   │   ├── G1.1.2: 反编译为 Java 源码
│   │   │   ├── O: JADX CLI 固定参数反编译 DEX → Java
│   │   │   ├── O: 记录反编译错误率和 bad-code 数量
│   │   │   ├── O: 建立展示位置索引 (file → method → line)
│   │   │   └── 假设: JADX 不保证 100% 反编译成功；行号只用于展示
│   │   │       文档: 03_system_design.md C04, DES-002
│   │   │       代码: ampkit_static/pipeline.py (jadx stage)
│   │   │
│   │   └── G1.1.3: 快速模式匹配定位候选
│   │       ├── O: Semgrep 运行 96 条规则 → source/sink/guard/config 锚点
│   │       ├── O: 方法声明行 source → 可追溯 app source signature
│   │       ├── O: 记录 parse coverage (parsed files / parse errors)
│   │       └── 假设: Semgrep CE 只做单函数分析，不能声称跨函数可达性
│   │           文档: 03_system_design.md C05, DES-003
│   │           代码: rules/semgrep/, ampkit_static/signature_discovery.py
│   │
│   ├── G1.2: 验证可达性——确认 source 到 sink 是否真的存在数据流
│   │   │
│   │   ├── G1.2.1: 主污点引擎全覆盖
│   │   │   ├── O: 对 14 个 taint-required 场景全部调度 FlowDroid
│   │   │   ├── O: IFDS 数据流分析 → source→sink 路径 / analyzed_no_path / inconclusive
│   │   │   ├── O: solver NPE 时自动 nocallbacks fallback
│   │   │   ├── O: 记录完成诊断 (path_count, zero_path_reason, solver status)
│   │   │   └── 假设: 生命周期/库模型不完整可能漏报；反射/native/动态加载不覆盖
│   │   │       文档: 10_goal_scope_taint_llm.md §4.5, 11_tool_llm_orchestration.md §2
│   │   │       代码: ampkit_static/flowdroid_adapter.py
│   │   │
│   │   ├── G1.2.2: Secondary 引擎交叉验证
│   │   │   ├── O: AppShark 对 B01/B02/C01 运行已支持规则
│   │   │   ├── O: completion gate 验证 (results_json_valid, completed_rules, no timeout)
│   │   │   └── 假设: AppShark 只覆盖 3 个场景；exit-code-0 异常需 completion gate 防御
│   │   │       文档: 03_system_design.md §2.3, DES-004, 11_tool_llm_orchestration.md §2
│   │   │       代码: ampkit_static/pipeline.py (appshark stage), appshark-patches/
│   │   │
│   │   └── G1.2.3: 路径路由与映射
│   │       ├── O: 按 source+sink 双端路由匹配回各场景（防止共享 sink 串场）
│   │       ├── O: Jimple 路径节点 → JADX 文件/方法/行/语句定位
│   │       ├── O: 内部类/重载/多字面量消歧
│   │       └── 假设: 正则猜行不能标 statement 精度；不同引擎坐标体系必须确定性映射
│   │           文档: 11_tool_llm_orchestration.md §3 变化 2, 03_system_design.md §4.2
│   │           代码: ampkit_static/source_mapper.py
│   │
│   ├── G1.3: 保守裁决——基于证据准入规则输出 verdict
│   │   │
│   │   ├── G1.3.1: Guard 评估（核心防线）
│   │   │   ├── O: 验证 5 项证明义务（缺一不可）:
│   │   │   │   1. 受污染值进入校验
│   │   │   │   2. 校验结果控制分支
│   │   │   │   3. 拒绝分支 fail-closed
│   │   │   │   4. 允许列表非攻击者可控
│   │   │   │   5. guard 支配 sink
│   │   │   ├── O: 输出 guard status: not_seen / seen_not_proven / proven
│   │   │   └── 假设: 看到 sanitizer 调用 ≠ 防护有效；通用 pattern 只允许 not_seen/seen_not_proven
│   │   │       文档: 03_system_design.md §5.3 guard 剪枝, 01_product_brief.md RISK-003
│   │   │       代码: ampkit_static/guard_evaluators.py
│   │   │
│   │   ├── G1.3.2: 证据准入与剪枝
│   │   │   ├── O: 身份去重 (同 scenario + semantic anchors 合并)
│   │   │   ├── O: 入口剪枝 (仅 Manifest 完整且组件不可外部触发时抑制)
│   │   │   ├── O: 数据流剪枝 (完整分析无路径可抑制；timeout/OOM 不可抑制)
│   │   │   ├── O: 多引擎 UNION 聚合 (嵌套路径保留最长 witness + corroborating_engines)
│   │   │   └── 铁律: 永远不删真阳性；未知不能抑制；失败不能伪装成安全
│   │   │       文档: 03_system_design.md §5.3, 10_goal_scope_taint_llm.md §7
│   │   │       代码: ampkit_static/union_aggregator.py, ampkit_static/pipeline.py (judge)
│   │   │
│   │   └── G1.3.3: Verdict 分级
│   │       ├── O: proven — 完整机器路径 + 无有效 guard
│   │       ├── O: suppressed — 路径存在 + 正式 guard 证明有效
│   │       ├── O: needs_review — 有嫌疑但证据不足
│   │       ├── O: heuristic_only — 仅有启发式证据
│   │       ├── O: not_seen — 未检测到相关代码
│   │       └── 铁律: 无 confirmed（纯静态）；inconclusive 不等于安全
│   │           文档: 03_system_design.md §5.2, 11_tool_llm_orchestration.md §5
│   │           代码: ampkit_static/evidence_chain.py
│   │
│   ├── G1.4: 输出报告——让研发可读、可整改、可追溯
│   │   │
│   │   ├── G1.4.1: 结构化报告
│   │   │   ├── O: findings.json — 所有 finding 的 JSON 数组
│   │   │   ├── O: report.md — 人类可读 Markdown (source/sink 定位 + taint path + guard + 修复建议)
│   │   │   ├── O: run.json — 运行元数据 (scan_id, SHA-256, profile, 耗时)
│   │   │   ├── O: facts.jsonl — 原始检测事实流
│   │   │   └── 铁律: "未产生 actionable finding" ≠ "应用安全"
│   │   │       文档: 01_product_brief.md §5, 03_system_design.md C09
│   │   │       代码: ampkit_static/pipeline.py (report stage)
│   │   │
│   │   └── G1.4.2: 可选 LLM 旁注复核
│   │       ├── O: 消费有界 evidence bundle + 锚点源码
│   │       ├── O: 输出语义意见 → 挂到 finding 的 llm_semantic_reviews
│   │       └── 铁律: 不创建 finding、不改 verdict/confidence、不进入 UNION
│   │           文档: 10_goal_scope_taint_llm.md §5, 11_tool_llm_orchestration.md §3 变化 6
│   │           代码: ampkit_static/llm_adapter.py
│   │
│   └── G1.5: 覆盖范围管理——确保检测能力可审计
│       │
│       ├── G1.5.1: 检测目录配置
│       │   ├── O: 11 层 70 项 taxonomy → 28 个 scenario 配置
│       │   ├── O: 14 个 taint-required 项映射 13 个 scenario，均有 FlowDroid source/sink
│       │   └── 注意: "70/70 resolved" 只表示目录项有配置，不表示证据覆盖完成
│       │       文档: 09_coverage_taxonomy.md, 10_goal_scope_taint_llm.md §4
│       │       代码: scenario-pack.json
│       │
│       ├── G1.5.2: 四口径分开报告
│       │   ├── O: Catalog resolution — 目录项是否有配置
│       │   ├── O: Detector configuration — 检测器/source/sink 模型是否存在
│       │   ├── O: Analysis completion — 本次 APK 上分析是否完整结束
│       │   ├── O: Evidence confirmation — 候选是否达到证据门
│       │   └── 铁律: 每个口径独立计数，不能把配置完成当证据覆盖
│       │           文档: 10_goal_scope_taint_llm.md §3
│       │
│       └── G1.5.3: 用户清单 crosswalk
│           ├── O: 37 项用户清单 vs 70 项内部 taxonomy 的映射
│           ├── O: 每项标记 covered / partial / unsupported / dynamic_required
│           └── 注意: 4 项 unsupported, 4 项 dynamic/business_required, 多项 partial
│               文档: 10_goal_scope_taint_llm.md §2.1
│
├── G2: 确保系统自身可信——不误删真阳性、不伪装安全
│   │
│   ├── G2.1: 失败语义正确
│   │   ├── O: timeout/OOM/parse error → inconclusive (不是 "安全")
│   │   ├── O: AppShark exit-code-0 异常 → completion gate 拦截
│   │   ├── O: JADX 降级 → force_deep 或 inconclusive
│   │   └── 验收: 04_acceptance_plan.md PAC-003, PAC-005
│   │
│   ├── G2.2: Guard 评估不可绕过
│   │   ├── O: 5 项证明义务缺一不可
│   │   ├── O: 通用 pattern 只允许 not_seen/seen_not_proven
│   │   ├── O: 4 夹具验证 (vulnerable/safe/guard-ignored/wrong-branch)
│   │   └── 验收: 03_system_design.md EXP-002
│   │
│   ├── G2.3: Finding identity 可复现
│   │   ├── O: 稳定坐标用方法签名，不用行号
│   │   ├── O: cache key 包含 APK SHA-256 + engine/version + config/rule hash
│   │   ├── O: 换 JADX 参数 → finding_id 不变
│   │   └── 验收: 03_system_design.md EXP-004, QA-006
│   │
│   └── G2.4: LLM 不改变工具结论
│       ├── O: LLM 输出不进入 UNION 聚合
│       ├── O: LLM 不改 verdict/confidence/source/sink
│       ├── O: LLM worker 失败不影响工具结果
│       └── 验收: 10_goal_scope_taint_llm.md §7, 11_tool_llm_orchestration.md §5
│
└── G3: 确保覆盖可扩展——新场景接入不破坏已有能力
    │
    ├── G3.1: Scenario-pack 版本化
    │   ├── O: 规则、guard policy、准入策略、remediation 文案从 pipeline.py 抽出
    │   ├── O: 新场景通过 scenario-pack.json 声明式接入
    │   └── 代码: ampkit_static/scenario_pack.py, scenario-pack.json
    │
    ├── G3.2: 回归保护
    │   ├── O: 新场景接入后旧场景 verdict 不变
    │   ├── O: 夹具 APK 持续验证
    │   └── 代码: scripts/verify_static_slice.sh, scripts/verify_intent_redirect.sh
    │
    └── G3.3: 引擎可替换
        ├── O: FlowDroid/AppShark 通过 adapter 接入，不侵入主流程
        ├── O: DeepAnalysisRequest/Result 契约不变，替换引擎只改 adapter
        └── 文档: 03_system_design.md DES-004 失效条件
```

---

## 紧凑列表视图

> 同一棵树，按深度优先遍历展开为缩进列表，方便搜索。

```
G1: 对企业自有 APK 输出可整改的安全审计报告
  G1.1: 采集事实
    G1.1.1: 提取 Manifest 攻击面 → aapt2, pipeline.py, 03_system_design C03
    G1.1.2: 反编译为 Java 源码 → JADX, pipeline.py, 03_system_design C04
    G1.1.3: 快速模式匹配定位候选 → Semgrep, rules/semgrep/, 03_system_design C05
  G1.2: 验证可达性
    G1.2.1: 主污点引擎全覆盖 → FlowDroid, flowdroid_adapter.py, 10_goal_scope §4.5
    G1.2.2: Secondary 引擎交叉验证 → AppShark, pipeline.py, 03_system_design §2.3
    G1.2.3: 路由与映射 → source_mapper.py, 11_tool_llm §3 变化2
  G1.3: 保守裁决
    G1.3.1: Guard 评估 → guard_evaluators.py, 03_system_design §5.3
    G1.3.2: 证据准入与剪枝 → union_aggregator.py, 10_goal_scope §7
    G1.3.3: Verdict 分级 → evidence_chain.py, 03_system_design §5.2
  G1.4: 输出报告
    G1.4.1: 结构化报告 → pipeline.py, 01_product_brief §5
    G1.4.2: 可选 LLM 旁注复核 → llm_adapter.py, 10_goal_scope §5
  G1.5: 覆盖范围管理
    G1.5.1: 检测目录配置 → scenario-pack.json, 09_coverage_taxonomy
    G1.5.2: 四口径分开报告 → 10_goal_scope §3
    G1.5.3: 用户清单 crosswalk → 10_goal_scope §2.1
G2: 确保系统自身可信
  G2.1: 失败语义正确 → 04_acceptance PAC-003/005
  G2.2: Guard 评估不可绕过 → 03_system_design EXP-002
  G2.3: Finding identity 可复现 → 03_system_design EXP-004, QA-006
  G2.4: LLM 不改变工具结论 → 10_goal_scope §7
G3: 确保覆盖可扩展
  G3.1: Scenario-pack 版本化 → scenario_pack.py
  G3.2: 回归保护 → scripts/verify_*.sh
  G3.3: 引擎可替换 → 03_system_design DES-004
```

---

## 树的导航说明

| 想了解... | 看哪个子树 |
|-----------|-----------|
| APK 扫进去后每步做什么 | G1.1 → G1.2 → G1.3 → G1.4 |
| 为什么不用 Semgrep 做污点分析 | G1.1.3 的假设 |
| 为什么需要 FlowDroid + AppShark 两个引擎 | G1.2.1 vs G1.2.2 |
| guard 为什么这么严格 | G1.3.1 的 5 项证明义务 |
| LLM 到底能做什么不能做什么 | G1.4.2 + G2.4 |
| "70/70 resolved" 到底意味着什么 | G1.5.1 + G1.5.2 |
| 为什么行号不能当 ID | G2.3 |
| 新场景怎么接入 | G3.1 + G3.2 |
| 引擎能不能换 | G3.3 |

---

*文档版本：2026-08-04 | 基于 AMPKIT v2.0.0 / static-m2@2.0.0*
