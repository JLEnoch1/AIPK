# 2.1.5 测试计划：B3 A 域词边界改造（证据卫生）

**文档身份**：测试计划（写码前冻结；红则调试-修复循环；放宽=需求变更需重拍板）
**依据**：B3 子串普查（`docs/findings/2026-09-22-b3-substring-audit.md`：两样本 0 条 verdict 子串依赖 → **账本安全已证**，本改造为证据卫生）· 用户拍板队列第 1 位
**状态**：已冻结

---

## 0. 变更定义

| 项 | 内容 |
|---|---|
| 缺陷 | A 域（const-string 内容）是无边界 `finditer` 子串匹配：`DES`⊂`DESCRIPTION`、`sign`⊂`design/assign/signature`、`eng`⊂`length/engine`——短 token 判据吃子串噪音（`literal_match_forms` docstring 明知 B 域子串危险所以短 token 只进 A 域，**但 A 域同样子串**） |
| 修法 | **纯标识符 token**（`[A-Za-z_][A-Za-z0-9_]*` 全匹配，任意长度）的 A 域形态改用 `\b…\b` 词边界；**含标点/路径/数字开头的 token**（`/system/bin/su`、`.setString(`、`test-keys`、版本号）保持子串语义（路径与代码形状 token 在 const-string 里就是以子串形态出现，这是合法命中） |
| 不改 | B 域（ref）语义；dart_surface/pub 的字面量匹配（scope 注记：同型问题存在与否待独立核查，不混车）；pack（清单原样）；`_compile` 的 len≥3 门 |
| 权衡记录 | `\bMMKV\b` 不再命中 `MMKVStorage` 这类连写 const-string——与 DESCRIPTION 同类的歧义形态，FN 方向（hit_is_safe 存在性判据 → 噪音方向保守），如实申报 |
| 预期变化 | 命中清单收缩（噪音出清）；**verdict/五档零变化**（普查结论的 E2E 兑现）；报告字节变化属预期 |

## 1. 守护测试（先写先跑，红绿基线存档）

| ID | 用例（test_baseline_surface_smali.py） | 断言 | 修复前预期 |
|---|---|---|---|
| W1 | `test_a_domain_identifier_tokens_use_word_boundary` | 合成 Noise.smali（const-string：`android.media.metadata.DESCRIPTION` / `assign design signature` / `length engine` / `DES/CBC/PKCS5Padding` / `sign`）：`DES` 仅命中第 4 条（cipher spec，`/` 是边界）；`sign` 仅命中第 5 条整值；`eng` 零命中 | **红**（DESCRIPTION/design/length 全中） |
| W2 | `test_a_domain_exact_and_cipher_forms_still_match`（正对照） | `DES` 命中 `DES/CBC/PKCS5Padding` 与整值 `"DES"`——词边界不得过杀真命中 | 绿→保持绿 |
| W3 | `test_a_domain_punctuation_tokens_keep_substring`（不回归对照） | `/system/bin/su` 在 const-string `"/system/bin/su_backup"` 中仍子串命中；`test-keys` 语义不变 | 绿→保持绿 |
| W4 | 既有 `test_literal_matches_both_domains` / `test_ownership_annotation_not_filtering` 等 | 全绿（现夹具 const-string 恰为整值 `"DES"`，词边界下不变——已核） | 绿 |

## 2. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-W1 | 全量 pytest | 0 failed；B1 夹具账本 diff 15/15 不变 |
| IT-W2 | pr_gate | 全 5 段绿；E2E-09 字节一致（漏洞轨零变化） |
| E2E-W1 | A 路径红线（本地 env-gated） | 账本 15/15；五档 19/10/1/1/6 不变 |
| E2E-W2 | 容器双样本（2.1.5 部署后） | **修正版（附录A）**：gpcclient counts 待实证导出；浙里报 counts **18/11/1/1/6**（3.2.3 covered/风险→未检测，两条命中均子串产物：phone⊂phoneModel、cookie⊂network_cookie_monitor；负面被 jadx_semgrep failed 拦=诚实降级）； delta 必须**恰好**限于 3.2.3 且方向不得为→安全；3.3.2 的 DES@MediaMetadataCompat 形态命中消失、真 DES 整值命中保留；3.1.8 命中数下降（amd/intel/nox 整值保留）；3.1.6 维持 2.1.4 结果（风险/hits=0） |

## 附录 A：E2E-W2 原断言的证伪记录（2026-09-23）

原计划断言「两样本 counts 均 19/10/1/1/6 不变」，依据是 B3 普查「0 条 verdict
子串依赖」——该普查有方法盲区（absence detector 的 evidence_ref 形态逃过嫌疑
正则），A2 独立取证实锤 3.2.3 两条命中均为子串产物（见 b3-substring-audit.md
更正节）。本修正**不是放宽测试**：原断言基于被证伪的前提；修正后断言更严
（delta 白名单化：只许 3.2.3 变、方向锁定、其余逐位一致）。

## 附录 B：方向断言的拍板修订（2026-09-23，用户）

实跑发现 gpcclient 3.2.3 走的是第三条路径：子串伪影出清后负面结论**正常关闭**
（其 jadx_semgrep 有缓存=success，门 A 通过）→ covered/安全（带完整
absence-witness）——非浙里报的「未检测」形态。取证核实两条旧命中均子串伪影
（`cookie`⊂network_cookie_monitor、`phone`⊂phoneModel）后，用户拍板：
**接受 →安全 为 §6.1 设计语义的正确后果**；方向断言修订为「→安全必须带完整
absence_witness」。配套申报的召回缺口（裸词 phone/mobile/cookie 不再兜住
phone_number 等复合键）入 rev8 拍板队列（清单内容 = 判据 = A2 作者化产物，
与 3.1.6 TracerPid 判据、elf `_strings` 静默截断修复同车）。修订版断言重跑
**W2R_RC=OK**（两样本 diff 均恰 {3.2.3}；zlb 18/11/1/1/6；3.3.2 DES=3/
MediaMetadata=0/风险维持；3.1.6 风险维持）。

## 3. 执行协议

守护先写先跑（W1 必须红）→ 实现（`analyze_tree` 双 A 模式：plain/bounded）→ 循环至绿 → IT-W1/W2 → 换号 2.1.5 → commit/push → pack + 包内自检 → 容器部署（runbook 2~5）→ deploy-verify @2.1.5/rev7 → E2E-W2 → CLAUDE.md/memory 回填。

## 4. 已知局限

- 词边界只治 A 域标识符类；**语义松判据**（'unknown'/'which' 整值命中但非防护语义、3.1.8 的 androidx Build.* 读取）不在本车——那是判据内容问题（pack 层），归 Phase 2/3 真值作者化后按冲突裁决处理
- dart_surface 匹配语义未核查（scope 外，挂账）
