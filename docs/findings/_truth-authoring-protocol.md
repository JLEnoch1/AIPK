# 真值作者守则（Truth-Authoring Protocol）

> 合规轨真值的**作者纪律**。`12_baseline_compliance_requirements.md` §10.5 指向本文件。
> 建立日期：2026-09-22
> 起因：A 路径回归 15/15 全绿只建立在 gpcclient 4.80.1 单样本上，首跑 3 失败全部按"修 scanner 不修夹具"处置——典型单样本过拟合。本协议把"修 scanner 不修夹具"从默认政策降级为有条件适用，并规定真值作者的独立性纪律。

## 范围

本协议约束**合规轨（`ampkit baseline`）所有真值账本的作者行为**：夹具 A（真实样本指针式）、夹具 A2（第二真实样本）、夹具 B2（构造式合成），以及 pack 的 `ground_truth` / `counts.ground_truth_ledger` 字段。

漏洞轨（`ampkit scan`）的真值不在本协议范围。

## 1. 独立性纪律（不可降级）

**真值必须由独立于被测 scanner 的方法得出。**

- ✅ 合法独立来源：aapt2/apksigner/apktool 解包后**肉眼或脚本独立判定**、一手人工验证（如 `2026-09-15-gpcclient-4.80.1-verification.md` 的取证方法）、构造规约（夹具 B2，真值 = 构造时写入的 spec，不经过 scanner）。
- ❌ 禁止：把 `ampkit baseline <apk>` 的输出当作该 APK 真值的来源。scanner 不能验证自己——这会把 scanner 的当前缺陷固化成"真值"，闭环。
- ❌ 禁止：用默安或任何第三方厂商报告作为真值（§10.3 已定，默安抽查错误率 25%+）。
- ⚠️ 真值可以**引用** scanner 的中间事实（如 aapt2 dump 的原始文本）作为证据指针，但**判定**必须由独立方法得出。

## 2. 冲突裁决规则（破"修 scanner 不修夹具"默认）

当某项在回归中实得 verdict 与真值 expected 不一致时：

1. **先查真值来源是否独立**：
   - 真值来源独立（人工一手验证 / 构造 spec）→ 默认修 scanner，夹具不动。
   - 真值来源**非独立**（曾以 scanner 输出为依据，或未经独立验证）→ **重审两份真值**，不默认修 scanner。
2. **第二样本失败时**：若第一样本真值非独立来源，冲突优先按"重审真值"处置，不沿用"修 scanner"。
3. **降级条款**："修 scanner 不修夹具"政策（见 `docs/test-plan-baseline-compliance.md:293`、`docs/RELEASE_CHECKLIST_baseline.md:21`）**仅当真值已被独立第三方/独立方法确认时适用**。夹具 A 真值源头是 `2026-09-15-gpcclient-4.80.1-verification.md` 的一手人工验证，属独立来源——该项内冲突可沿用原政策；**但跨样本冲突不适用**，因为单样本独立性不能外推到第二样本。

## 3. 单样本过拟合的已知缺口

- 夹具 A 真值源头 = gpcclient 4.80.1 一个 APK 的人工验证。所有 37 项真值、五档分布、E2E-02/03 全绿**只证明 scanner 在这一个样本上自洽**。
- 夹具 B1 从 pack 账本生成（`ground_truth.py` 自承"禁止从 findings 反向回填"），pack 账本真值源头仍是 gpcclient 单样本——存在"scanner→真值→夹具→验 scanner"的闭环风险。
- **结构性缓解**：夹具 B2（构造式，真值 = 构造 spec，不经 scanner）破可构造项的闭环；夹具 A2（同系不同版本真实样本）证跨版本鲁棒。

## 4. 跨版本 vs 跨系列鲁棒（已知缺口）

- ✅ **跨版本鲁棒**：夹具 A + A2 在两个政采云系 APK（不同 version/app）上全过即证。
- ❌ **跨系列鲁棒**：永久已知缺口——无授权的非政采云系样本。不得宣称"跨系列鲁棒已证"。
- 标注义务：任何声称"合规轨鲁棒性"的文档（含 `CLAUDE.md` 合规轨段）必须明写本缺口边界。

## 5. 守则执行

- 新真值账本入库前，作者须在本文件或账本头部声明"真值来源 = 独立方法 X"，附取证方法。
- CI 来源断言（`tests/test_baseline_provenance_assertion.py`，C3）守的是代码侧：detector/surface 不得依赖包名/文件 hash 作 verdict 输入——这是独立性的**代码层兜底**，不替代作者纪律。
