# AMPKIT Static M2 覆盖范围扩展规格

**Created**: 2026-07-28

**Status**: Draft

**Milestone**: M2 — 5 场景 → 11 层 70 项

**Depends on**: M1 Exit 全 PASS

---

> **Clarification (DEC-027)**：本 Draft 中“B+C+H 19 项全部 taint”和
> “70/70 = 覆盖 100%”已被澄清。当前权威划分为 14 个 taint-required 项；
> 70/70 只表示 catalog resolution。证据覆盖使用
> `coverage_contract_pass`，详见 `10_goal_scope_taint_llm.md`。

## 1. 上下文

- 引用: `coverage-redefinition.md` §变更总览（当前 5 场景 → 目标 11 层 70 项）
- 引用: `security-assessment-report.md` §4 覆盖范围评估
- 当前覆盖率: ~30% (21/70)
- 详细分类: `09_coverage_taxonomy.md`
- DEC: DEC-018（AppShark 降级为 secondary）

### 当前 vs 目标

| 维度 | 当前 | 重新定义后 |
|------|------|-----------|
| 场景数 | 5 | 11 |
| 具体项数 | ~20 | 70 |
| 抽象层级 | 混合（数据流+组件+大杂烩） | 统一（漏洞类） |
| 覆盖完整度 | ~30% (20/70) | 目标 100% |
| 新增覆盖 | — | 5 个全新层（35 项） |

### 当前 → 新 映射关系

```
android.config-risk (5项)
  → Layer A: Manifest Attack Surface (10项, +5新)
  → Layer K: Privacy Compliance (4项, 全新)

android.deeplink-webview (1项)
android.intent-redirect (1项)
  → Layer B: Inter-Component Communication (6项, +4新)

android.provider-risk (1项)
  → Layer C: Content Provider (7项, +6新)

android.code-security (8项)
  → Layer D: WebView Security (6项, +3新)
  → Layer E: Cryptography (9项, +5新)
  → Layer F: Network Security (6项, +5新)
  → Layer G: Data Storage (7项, 全新)
  → Layer H: Code Injection (6项, 全新)

(无对应)
  → Layer I: Runtime Protection (5项, 全新)
  → Layer J: Third-Party SDK (4项, 全新)
```

---

## 2. 目标

将 5 个粗粒度场景重构为 11 层 70 项漏洞分类。每层独立 spec，按依赖顺序实现。每项有:
- 固定的 detection method（哪些引擎能检测）
- 固定的 evidence type（需要什么证据）
- 固定的 severity baseline
- 独立的 LLM scenario prompt

---

## 3. 约束

- 不破坏 M0/M1 已通过的验收
- 每层独立 spec，按依赖顺序实现
- 新增检测项必须有对应 semgrep 规则或 LLM prompt
- scenario-pack 版本递增（MAJOR: 2.0.0，因场景结构变化）
- 每项证据类型按 `09_coverage_taxonomy.md` 的模板

---

## 4. 完成条件

- [ ] 11 层 70 项全部有检测结果（hit 或 not_seen）
- [ ] 每项有: scenario_id + severity + evidence_type + location
- [ ] M0/M1 回归全 PASS
- [ ] scenario-pack 版本递增到 `static-m2@2.0.0`
- [ ] 报告按 11 层分组，每层有对应检测项

---

## 5. 实施优先级

| 优先级 | 范围 | 项数 | Spec 编号 | 理由 |
|--------|------|------|-----------|------|
| P0 | B01/B02/B03/B05 + C01-C04 + H01-H06 | 14 | Spec-008~010 | 强制 source-to-sink witness；当前 11 项尚无深扫配置 |
| P0 | B04/B06/C06/C07 + C05 | 5 | Spec-008~010 | 结构/能力/Manifest witness，taint 只作增强 |
| P0 | Layer A (扩充) | 10 | Spec-008 | manifest 是攻击面入口，成本低 |
| P1 | Layer D + E + F (拆分类) | 21 | Spec-011~013 | 从 code-security 拆出，规则已部分存在 |
| P1 | Layer G (Data Storage) | 7 | Spec-014 | 全新但风险高，semgrep 可快速覆盖 |
| P2 | Layer I + J + K (新增) | 13 | Spec-015~018 | 需要新检测逻辑，但风险相对可控 |

---

## 6. 每层检测引擎分配

| Layer | aapt2 | semgrep | FlowDroid | AppShark | LLM | Taint 必须 |
|-------|-------|---------|-----------|----------|-----|-----------|
| A: Manifest | ✅ primary | — | — | — | ✅ 交互分析 | 否 |
| B: ICC | ✅ source | ✅ source/sink | 4 项 primary | B01/B02 secondary | ✅ path/no-path review | 按项：4/6 |
| C: Provider | ✅ exported | ✅ source/sink | C01-C04 primary | C01 secondary | ✅ path/no-path review | 按项：4/7 |
| D: WebView | — | ✅ primary | — | — | ✅ 上下文 | 否 |
| E: Crypto | — | ✅ primary | — | — | ✅ 语义组合 | 否 |
| F: Network | ✅ cleartext | ✅ primary | — | — | ✅ 语义 | 否 |
| G: Storage | — | ✅ primary | ✅ taint | — | ✅ 语义 | 否 |
| H: Injection | — | ✅ source/sink | ✅ primary（目标；当前未配置） | — | ✅ path/no-path review | 是，6/6 |
| I: Runtime | ✅ manifest | ✅ absence | — | — | ✅ 缺失检测 | 否 |
| J: SDK | ✅ manifest | ✅ fingerprint | — | — | ✅ 语义 | 否 |
| K: Privacy | ✅ permissions | ✅ API usage | ✅ taint | — | ✅ 语义 | 否 |
