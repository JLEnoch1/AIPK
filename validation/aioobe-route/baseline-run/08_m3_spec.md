# AMPKIT Static M3 多引擎 UNION + LLM 语义复核架构规格

**Created**: 2026-07-28

**Status**: Draft

**Milestone**: M3 — 多引擎并行 + LLM reviewer + 证据链

**Depends on**: M1 Exit 全 PASS + Spec-002（报告格式增强）+ Spec-003（LLM 引擎集成）

---

> **Clarification (DEC-021/DEC-027)**：本文早期把 LLM 描述为与
> FlowDroid/AppShark 同级的“第四污点引擎”，该证据定位已废止。LLM 当前是
> path reviewer、no-path triager 和 gap scout；LLM-only 输出不计形式化
> taint path，不能单独产生 `proven` / `suppressed`。详见
> `10_goal_scope_taint_llm.md`。

## 1. 上下文

- 引用: `full-capture-strategy.md` §核心洞察
- 当前: AppShark 失效，heuristic-only，3/5 场景退化
- 目标: 多引擎并行 UNION，LLM 作为受约束的语义 reviewer
- DEC: DEC-018（AppShark 降级为 secondary）
- 参考实现: `llm-engine/llm_analysis_engine.py` + `llm-engine/scenario_prompts.py`

### 核心洞察

LLM 是独立可审计的语义复核阶段，但不与 FlowDroid/AppShark 共享形式化
taint 证据等级。它提供三类补充能力：

1. **语义可达性复核** — 阅读锚点与调用上下文，给出 supported/contradicted/unknown hypothesis
2. **Guard 义务评估** — 逐项判断 allowlist / permission check 的代码依据，但正式结论仍由 evaluator 给出
3. **Gap 分析** — 拿到其他引擎的 findings 后，提出可能遗漏的候选

---

## 2. 架构设计

来源: `full-capture-strategy.md` §五引擎并行架构

```
APK
 │
 ├─ aapt2 ──→ manifest facts ──────────────────────────────────────┐
 │                                                                   │
 ├─ jadx ──→ Java sources                                            │
 │              │                                                    │
 │              ├─ Engine 1: semgrep ──→ pattern findings             │
 │              │                                                    │
 │              ├─ Engine 2: FlowDroid ──→ taint findings (primary)   │
 │              │                                                    │
 │              ├─ Engine 3: AppShark ──→ taint findings (secondary)  │
 │              │    (patched)                                       │
 │              │                                                    │
 │              └─ LLM reviewer ──→ semantic hypotheses               │
 │                   ├─ Code analysis (语义模式)                      │
 │                   ├─ Taint tracing (手动数据流追踪)                 │
 │                   ├─ Guard verification (有效性判断)                │
 │                   └─ Gap analysis (补漏)                          │
 │                                                                   │
 │              Engine 5: manifest facts (aapt2) ──→ config findings  │
 │                                                                   │
 └─────────────→ UNION (并集) ──→ Judge ──→ Evidence chain ──→ Report ┘
```

### 全覆盖原则

```
检测阶段: 多引擎 UNION（并集）—— 最大化召回率，宁可多报不漏报
Judge 阶段: 版本化剪枝 —— 去误报，但永远不删真阳性
证据阶段: 每条 finding 必须有完整证据链
```

**铁律：Judge 可以降级一个 finding 的 verdict，但不能删除它。**

---

## 3. 数据契约

来源: `full-capture-strategy.md` §证据链规范

### Evidence Chain 结构

每条 finding 的 evidence_chain 必须包含：

```json
{
  "finding_id": "AMPKIT-DLW-001",
  "scenario": "android.deeplink-webview",
  "verdict": "proven",
  "confidence": "HIGH",

  "evidence_chain": {
    "detection": {
      "engines_triggered": ["semgrep", "flowdroid", "llm"],
      "consensus": "all_3_agree",
      "semgrep": { "rule_id": "...", "match_line": 142 },
      "flowdroid": { "source": "...", "sink": "...", "path": [...] },
      "llm": {
        "analysis": "...",
        "guard_assessment": "ineffective",
        "cross_validation": { "semgrep_finding": "agree", "flowdroid_finding": "agree" }
      }
    },
    "guard_analysis": {
      "guards_found": [{ "location": "...", "type": "...", "effectiveness": "..." }],
      "attack_path_confirmed": true
    },
    "data_flow": {
      "source": { "type": "DeepLink", "entry": "...", "location": "..." },
      "sink": { "type": "WebView.loadUrl", "location": "..." },
      "intermediate": [...],
      "verified_by": ["flowdroid", "llm"]
    }
  }
}
```

### Verdict 四级分级（纯静态，无 confirmed）

DEC-020: 去掉真机运行，Verdict 最高级别 = proven（static taint path 确认），无 `confirmed`（runtime PoC）。

| Verdict | 含义 | 证据要求 | Judge 可降级到 |
|---------|------|---------|---------------|
| `proven` | static taint path 确认，guard 无效或不存在 | 可复现 taint path + 结构化 guard evaluator；LLM 不能单独升级证据 | suppressed |
| `suppressed` | taint path 存在，但 guard 有效阻断 | taint path + 结构化控制流证明义务全部满足 | — |
| `needs_review` | 有 source/sink，taint path 未完全确认 | ≥1 引擎发现 | heuristic_only |
| `heuristic_only` | 仅模式匹配，无数据流证据 | semgrep/heuristic only | — |
| `not_seen` | 未检测到相关代码 | — | — |

**Guard 验证方式**：结构化 evaluator 逐项检查 `same_tainted_value`、
allowlist、fail-closed、dominates-sink、not-reassigned 等证明义务。LLM
可以对同一组义务给出语义评估和代码依据，但输出固定为
`seen_not_proven`，不能单独产生 `proven` / `suppressed`。在没有带真值的
guard 语料前，不声明“准确率 90%+”或“覆盖率 100%”。

---

## 4. 完成条件

- [ ] FlowDroid 集成到 pipeline 作为 primary taint engine（Spec-001a）
- [ ] LLM 引擎集成到 pipeline（Spec-003）
- [ ] 多引擎 UNION 聚合器工作（Spec-004）
- [ ] LLM Gap 分析模块工作（Spec-005）
- [ ] 交叉验证模块工作（Spec-006）
- [ ] Evidence chain 构建器 + Verdict 四级分级（Spec-007）
- [ ] 对 2 个实测 APK 运行，多引擎 UNION 召回 > 单引擎
- [ ] M0/M1 回归全 PASS
- [ ] Verdict 最高 = proven，无 confirmed（DEC-020）

---

## 5. 场景覆盖矩阵

| 场景 | semgrep | FlowDroid | AppShark | LLM | LLM 独有价值 |
|------|---------|-----------|----------|-----|-------------|
| deeplink-webview | source+sink | taint path | taint path | 语义 gap + guard assessment | guard 候选、跨文件线索 |
| intent-redirect | source+sink | taint path | taint path | 语义 gap + guard assessment | 转发链路候选 |
| provider-risk | source only | taint path | taint path | 语义 gap + guard assessment | sink 候选、SQL 注入判断 |
| code-security | ✅ 完整 | — | — | 语义补充 | 弱加密模式、API 滥用 |
| config-risk | ✅ 完整 | — | — | 交互分析 | 组件间权限配置冲突 |

---

## 6. 预期效果（按证据口径拆分）

| 指标 | 已验证基线 | 近期工程目标 | 口径限制 |
|------|------------|--------------|----------|
| 冻结夹具召回 | M0+M1 为 9/9 | 保持 ≥90% | 只代表冻结夹具，不外推真实 APK |
| 真实 APK 召回 | 未建立完整人工真值 | 规划估算 40-60% | 有 ground-truth corpus 后才能发布实测值 |
| 真实 APK taint path 覆盖 | 场景相关；存在 0 path / solver inconclusive | 规划估算 10-30%，先保证失败可观测 | LLM 线索不计为 taint path |
| Guard 评估 | 仅已实现 evaluator 场景可证明 | 有 taint finding 时逐项评估 60-80% | LLM assessment 不计 proven |
| 证据链 | 可生成，但 taint/guard 步骤可能为空 | 明示断点 + 多引擎交叉验证 | 0 结果不等于多引擎共识 |
| 误报率 | Spec-019 小样本 2/10 | 扩大分层人工审计 | 20% 小样本不能证明总体误报率 |

上述百分比中的“规划估算”不是验收结果。真实 APK 指标必须同时发布分母、
真值构建方法、工具失败数和置信区间。
