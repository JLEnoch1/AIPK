# AMPKIT Static M1 验收与增强计划

**Created**: 2026-07-28

**Status**: Draft

**Milestone**: M1 — Intent Redirect + 报告增强 + AppShark 补丁

---

## 1. M1 当前状态

| 维度 | 状态 | 证据 |
|------|------|------|
| Intent Redirect 4 夹具验收 | ✅ PASS | `evidence/ir-acceptance/.../summary.json` status=PASS |
| M0 回归 | ✅ PASS | `evidence/e2e/` |
| 验收文档 | ❌ 缺失 | 无 06 文档 |
| 报告格式 | ❌ 只有 scenario + severity + remediation | 无 location / evidence_type / confidence |
| AppShark 污点分析 | ❌ 完全失效 | 0 taint paths，heuristic-only fallback |

**M1 验收缺口**：功能正确但缺少开发者可用的报告格式和 AppShark 污点分析能力。

---

## 2. Spec-M1-001: 报告格式增强 — 增加 location + evidence_type + confidence

### 目标

让每个 finding 包含精确的代码位置、证据类型和置信度，使研发能定位问题。

### 上下文

- 基线: `04_acceptance_plan.md` PAC-001..008（M0 已通过）
- 设计来源: `security-assessment-report.md` §3 报告格式问题
- 当前状态: findings.json 只有 scenario + verdict + remediation，无 location
- DEC: DEC-018（AppShark 降级，evidence_type 需区分 taint_path vs heuristic）

### 约束

- FindingEnvelope v1 schema 向后兼容（新增字段不破坏旧字段）
- location.file + location.line 来自 JADX 展示坐标，不参与 finding_id
- evidence_type 枚举: `static_taint_path` / `static_heuristic_no_taint_path` / `static_pattern` / `static_absence`
- confidence 枚举: `high` / `medium` / `low`
- M0 回归必须全 PASS

### 完成条件

- [ ] `./scripts/verify_static_slice.sh evidence/e2e/vulnerable evidence/e2e/safe` → exit 0
- [ ] findings.json 每个 finding 有 `location.file` + `location.line` + `evidence_type` + `confidence`
- [ ] evidence_type 值与实际证据一致（有 AppShark path → `static_taint_path`；fallback → `static_heuristic_no_taint_path`）
- [ ] 新增字段不影响 finding_id 计算（finding_id 仍不含 file/line）

### 实现要点

- **关键文件**: `ampkit_static/pipeline.py` — `render_report()` + `judge()`
- **FindingEnvelope 扩展**:

```python
# 当前有
{
  "finding_id": ...,
  "scenario_id": ...,
  "verdict": ...,
  "evidence_level": ...,
}

# 增加到
{
  "finding_id": ...,
  "scenario_id": ...,
  "verdict": ...,
  "evidence_level": ...,
  "location": {              # ← 新增
    "file": "dev/.../MainActivity.java",
    "line": 27,
    "method_signature": "<dev...: void onCreate(...)>"
  },
  "evidence_type": "static_taint_path",  # ← 新增
  "confidence": "high",                  # ← 新增
  "data_flow": {            # ← 新增（taint 场景可选）
    "source": {...},
    "sink": {...},
    "path": [...]
  },
}
```

---

## 3. Spec-M1-002: AppShark 补丁验收

### 目标

恢复 AppShark 对混淆 APK 的污点分析能力，使其不再 System.exit(-7)。

### 上下文

- 设计来源: `appshark-patches/README.md`
- DEC: DEC-018（AppShark 降级为 secondary taint engine）
- 当前状态: AppShark 遇到格式异常 Jimple 签名时 System.exit(-7)，导致 taint path 产出为 0

### 约束

- 不修改 AppShark 核心分析逻辑，只改错误处理
- 补丁后 AppShark 降级为 secondary taint engine（不再是 primary）
- 如果补丁后仍然无法分析混淆 APK，不阻塞后续工作（LLM 引擎会补上）
- 补丁代码位于 `appshark-patches/` 目录，三处修改

### 完成条件

- [ ] 三个补丁文件应用到 AppShark 源码
- [ ] AppShark 能正常 exit（不再 System.exit(-7)）
- [ ] 对 2 个实测 APK 运行，记录 taint path 产出数量
- [ ] 即使产出仍为 0，也标记为完成（后续用 FlowDroid + LLM 补偿）

### 实现要点

- **补丁 1**: ExitTrap — 抛 RuntimeException 而非取消 coroutine
- **补丁 2**: newFunctionSignature — try-catch 容错返回 placeholder
- **补丁 3**: AnalysisLoop — per-method 错误隔离
- **应用顺序**: 按 `appshark-patches/README.md` 的顺序

---

## 4. Spec-M1-003: M1 完整验收

### 目标

完成 M1 里程碑验收，确认 M1 + M0 回归全 PASS。

### 上下文

- 依赖: Spec-M1-001 PASS + Spec-M1-002 PASS
- 基线: `04_acceptance_plan.md`（M0 Exit 条件）

### 约束

- M0 回归必须全 PASS（不能因 M1 增强破坏 M0）
- M1 四夹具 verdict 全部正确
- 每个 finding 有 location + evidence_type + confidence

### 完成条件

- [ ] M1 四夹具 verdict 全部正确（vulnerable=actionable_static, safe=suppressed, guard-ignored=needs_review, wrong-branch=needs_review）
- [ ] M0 回归全 PASS
- [ ] 每个 finding 有 location + evidence_type + confidence
- [ ] AppShark 补丁后 taint_path > 0（或记录为 inconclusive + 原因）
- [ ] 有一键可重放的验收命令
- [ ] `06_m1_acceptance.md` §6 标记为 `✅ M1 READY`

### 验收脚本

```bash
# M1 四夹具验收
./scripts/verify_intent_redirect.sh --profile static-m1

# M0 回归
./scripts/verify_static_slice.sh evidence/e2e/vulnerable evidence/e2e/safe
./scripts/verify_contracts.sh evidence/e2e/vulnerable evidence/e2e/safe
./scripts/run_fault_matrix.sh --profile static-m0
```

---

## 5. 后续路线图

来源: `implementation-roadmap.md` §Spec 依赖图

### Phase 1: 止血 + Taint 恢复（3-5 天）

- Spec-001: AppShark 补丁应用 → **对应 Spec-M1-002**
- Spec-001a: FlowDroid 集成（必选）→ **DEC-020: 从可选升级为必选**
- Spec-002: 报告格式增强 → **对应 Spec-M1-001**

### Phase 2: 引入 LLM 引擎（3-5 天）

- Spec-003: LLM 引擎适配器集成
- Spec-004: 多引擎 UNION 聚合器
- Spec-005: LLM Gap 分析模块
- Spec-006: 交叉验证模块
- Spec-007: Evidence chain + Verdict 五级分级

### Phase 3: 覆盖范围扩充（2-3 周）

- Spec-008~018: 11 层 70 项逐层实现

### Phase 4: 全量验证（3-5 天）

- Spec-019: 全量验证

---

## 6. Exit 验证结果

> 待 Spec-M1-001 ~ Spec-M1-003 完成后填写

| 检查项 | 命令 | 预期结果 | 实际结果 |
|--------|------|---------|---------|
| M0 回归 | `./scripts/verify_static_slice.sh ...` | exit 0，verdict 不变 | — |
| M1 四夹具 | `./scripts/verify_intent_redirect.sh ...` | 4/4 PASS | — |
| 报告格式 | findings.json 检查 | 每条有 location + evidence_type + confidence | — |
| AppShark | results.json 检查 | analyzers > 0（或 inconclusive + 原因） | — |
| 决策 | decision_log.md | DEC-018 + DEC-019 accepted | ✅ |
