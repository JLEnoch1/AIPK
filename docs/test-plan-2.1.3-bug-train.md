# 2.1.3 Bug 车测试计划（B1 + B5/rev7 + 报告头 code_version）

**文档身份**：测试计划（先行冻结的验收标准 —— 写码前定案，实现后自跑，红则调试-修复循环直到全绿）
**依据**：2026-09-22 小队排查报告（B1/B5/B6 三项，证据 file:line 在案）· 用户拍板方案 B（平衡版）· `docs/test-plan-baseline-compliance.md`（编号与三层架构惯例沿用）
**日期**：2026-09-22
**状态**：已冻结（实现过程中新增用例只能加严，不得放宽或删除既有用例；放宽 = 需求变更需重新拍板）
**关联**：CLAUDE.md「I5 嵌合体事故与三道防线」· runbook 步骤 6/7 · `scripts/deploy-verify.sh`

---

## 0. 需求（被测变更的定义）

| # | 变更 | 缺陷/需求陈述 | 行为边界 |
|---|---|---|---|
| R1 | **B1**：`detectors.py:806` `_absence` 归属修正 | 现取 `matches[literal][0]`（该字面量**全局**第一条匹配）的 ownership 盖到命中文件上 → 浙里报 c9a7f6 实锤：一方 `GPCClientApp.smali` 被标 `third_party:androidx`。修正为：取**本文件**（`loc` 前缀 == `file_key`）匹配条目的 ownership | 只改标注，**不得改任何裁决/档位/计数**（§6.6 归属是标注不是过滤）；匹配列表内找不到本文件条目时回退 `unknown`（防御性，正常不可达） |
| R2 | **B5**：pack rev7 数据卫生 | rev6 撤 3.7.1 出 G4 `degraded_records`，但 `action` 文本仍写「→ 3.7.1 降未检测」——附录 B 自相矛盾。重写 G4 action 使其与 rev6+ 现实一致；`pack_revision` 6→7 | **判据/真值/枚举/账本零变化**（rev3 先例）；全联动链一个不落：`EXPECTED_PACK_REVISION`=7、夹具 A regen+sha pin、deploy-verify 默认值、runbook 目标值、CLAUDE.md、memory |
| R3 | **报告头 code_version** | 四格式报告只落 pack rev 不落代码版本 → 09-22「时光机报告」误读事故的取证缺口。md/html 头部、json meta、sarif driver 落 `code_version` | sarif 遵循规范语义：`driver.version` = 工具（代码）版本，pack rev 移入 `driver.properties`；渲染保持字节确定（E2E-10 不破） |

**不在范围**（防止范围蠕变）：B2（归属前缀表扩充）、B3（A 域子串语义）、B4（3.1.6 归属过滤）、M3 根因（`_deploy_tree`）——均已单独立项，本车不得顺带修改；漏洞轨任何文件（E2E-09 字节一致是门禁）。

---

## 1. 三层测试架构

```
E2E（用户路径级）  run_baseline 全产物 · A 路径账本红线 · 真样本对账 · 发布断言 A1~A6
──────────────────────────────────────────────
集成（模块协作级）  detect→matrix→report 数据流 · 夹具 A regen 守护 · 握手常量联动
──────────────────────────────────────────────
单元（函数级）      _absence 归属 · pack G4 文本/账本计数 · 四格式头部渲染 · sarif 字段
```

**红线（沿用既有测试计划 §7.3 + 本仓纪律）**：
- 每条新守护测试**必须先反证**：在未修复代码上跑出预期失败（贴证据），再实现修复。空跑守护 = 未完成。
- 修复不得改裁决：B1/B5/R3 全程 `counts` 断言钉死（夹具路径逐项一致）。
- 与工具版本无关的结构断言优先（0b 纪律③）。

---

## 2. 单元测试（函数/模块行为）

| ID | 文件::用例 | 断言 | 修复前预期 |
|---|---|---|---|
| BT-UT-01 | `test_baseline_matrix.py::test_absence_ownership_is_per_file` | 合成 `literal_matches`：文件 A（`smali/androidx/.../X.smali`，own=`third_party:androidx`）与文件 B（`smali/cn/gov/zcy/app/App.smali`，own=`unknown`）都命中同一 risk 字面量与 sensitive_key → `_absence` 产出的两条 Hit 各自 ownership == 本文件条目值 | **红**（两条都拿全局首条 = androidx） |
| BT-UT-02 | `test_baseline_matrix.py::test_absence_ownership_fallback_unknown` | 构造 matches 中本文件条目缺失 ownership 键 → Hit.ownership == `unknown`（防御回退） | 红/绿均记录（新行为） |
| BT-UT-03 | `test_baseline_pack.py::test_g4_action_matches_degraded_records` | G4 `action` 不含「3.7.1」；`degraded_records` 不含 3.7.1（文本与清单一致） | **红**（action 含 3.7.1） |
| BT-UT-04 | `test_baseline_pack.py::test_real_pack_revision_matches_code_expectation`（既有） | `pack_revision == EXPECTED_PACK_REVISION == 7` | 红（rev6）→ 联动后绿 |
| BT-UT-05 | `test_baseline_pack.py::test_ledger_counts_frozen_at_rev7` | `counts.ground_truth_ledger == {total:15, records:14, verdict_entries:10, open_entries:2}`（数据卫生零变化的机器化） | 绿（钉现状，防 rev7 手滑） |
| BT-UT-06 | `test_baseline_report.py::test_md_html_header_carries_code_version` | md 头部行匹配 `code {__version__}`；html 头部同 | **红** |
| BT-UT-07 | `test_baseline_report.py::test_json_meta_carries_code_version` | report.json meta `code_version == __version__` | **红** |
| BT-UT-08 | `test_baseline_report.py::test_sarif_driver_version_semantics` | `driver.version == __version__`；`driver.properties.pack_revision == matrix.pack_revision` | **红**（现为 `pack-rev{N}` 混装） |

## 3. 集成测试（模块协作）

| ID | 文件::用例 | 断言 | 修复前预期 |
|---|---|---|---|
| BT-IT-01 | `test_baseline_integration.py::test_run_baseline_counts_invariant_under_bugtrain` | 微夹具 APK 跑 `run_baseline`：counts 与本计划冻结值逐项一致（修复前后**同一份**期望 —— B1/B5/R3 零裁决变化的端到端钉死）；3.2.3 若有 absence 命中，ownership ∈ {first_party, unknown, third_party:*} 且与命中文件路径前缀一致 | 绿（钉现状；ownership 子断言红） |
| BT-IT-02 | `test_baseline_e2e.py::test_fixture_a_is_regenerable`（既有，随 rev7 regen） | 夹具 A 再生成字节一致；`generated_from.pack_revision == 7`；**sha pin 同步更新**（regen 后重新入库 pin） | 红（pin=rev6 字节）→ 联动后绿 |
| BT-IT-03 | `test_baseline_integration.py::test_artifacts_self_report_code_version`（既有，扩展） | summary.json + matrix.json + **四格式报告**全部落 `code_version == __version__` | 红（报告三格式缺）→ 绿 |
| BT-IT-04 | `test_baseline_pack.py::test_pack_revision_mismatch_fails_fast_as_chimera`（既有） | 握手在 rev7 下依旧双向拦截（±1 都红） | 绿（常量联动自证） |

## 4. E2E 功能测试（真实用户路径）

| ID | 载体 | 断言 | 门槛 |
|---|---|---|---|
| BT-E2E-01 | 全量 `pytest tests/` | 0 failed；skipped 数 ≤ 现基线 13 | 本地必跑 |
| BT-E2E-02 | `scripts/pr_gate.sh` | PASS，含 E2E-09 扫描 golden **字节一致**（漏洞轨零变化） | 本地必跑 |
| BT-E2E-03 | A 路径账本红线（env-gated：`AMPKIT_BASELINE_TRUTH_APK`，本地） | gpcclient 15/15 全过；五档 covered 19｜未检测 10｜proxy 1｜NA 1｜floor 6 **逐项与 rev6 一致**（rev7 = 数据卫生的实证） | 发布前必跑 |
| BT-E2E-04 | 发布断言 `deploy-verify.sh`（容器） | A1~A6 全 PASS @ `EXPECT_VERSION=2.1.3 EXPECT_PACK_REV=7` | 部署后必跑 |
| BT-E2E-05 | 真样本对账（容器回环，gpcclient） | counts 19/10/1/1/6；matrix.json `code_version=2.1.3`；report.md 头部含 `code 2.1.3`；3.2.3 若有命中其 ownership 不再是跨文件错标 | 部署后必跑 |
| BT-E2E-06 | 公网入口（外网视角） | `/healthz` 200 且 openapi `info.version == 2.1.3` | 部署后必跑 |

---

## 5. 验收循环（执行协议）

1. **先写全部 BT-UT/BT-IT 用例** → 跑一遍，逐条记录红/绿与本计划「修复前预期」比对（不符 = 计划或代码理解有误，先停下来对齐，不许硬改测试）。
2. 实现 R1→R2→R3（顺序固定：R2 的 rev7 联动会触碰夹具字节，放中间避免反复 regen）。
3. 调试-修复循环直至 BT-UT/BT-IT 全绿 → BT-E2E-01/02 绿。
4. 换号 2.1.3 → commit（按 R1/R2/R3 分三个 commit，blame 可分）→ push → pack.sh + 包内自检。
5. 容器部署（runbook 步骤 2~5）→ BT-E2E-03~06。
6. 任何一步红：修实现，**不修测试**（放宽测试 = 需求变更，回到拍板）。

## 6. 已知局限

- BT-UT-01/02 的合成 matches 绕过 apktool（结构断言，工具无关 —— 0b 纪律③）；真 apktool 端到端由 BT-E2E-03/05 在 3.0.2 下覆盖。
- B2 盲区（`cn.gov.zcy.*` 兄弟包 → unknown）在本车**不修**：BT-E2E-05 对 GPCClientApp 的期望 ownership 是 `unknown`（如实），不是 `first_party`。
- sarif driver.version 语义变更对下游消费者（若有 SARIF 平台接入）是破坏性变更 —— 当前无消费者，记录在案。
