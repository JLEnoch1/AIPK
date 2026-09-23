# B3 子串鉴别力普查（方案B Phase 0.5，只读审计）

**日期**：2026-09-22 · **执行环境**：容器 2.1.3/rev7 新鲜产物（非历史数据）
**样本**：gpcclient 4.80.1（`8ee2a0bc…`，job `baseline-20260922163136-d8a9ce`）+ 浙里报 3.0.3（`cc3733ec…`，job `baseline-20260922164110-cac943`）
**方法**：对两份 matrix.json 全部 positive_hit 记录，把「`literal='X' domain=string` 且 X 为 ≤6 字符纯字母」的命中计为子串嫌疑（A 域是无边界 `finditer`，`smali_ownership.py:112-116`；pack 内此类 token 共 69 个）。逐记录统计：撤掉全部嫌疑命中后正面定案是否塌掉。
**脚本**：`work/b3-substring-audit.sh`（可重放）

## 结论

1. **子串依赖 = 0 条（两样本一致）**：没有任何记录的 verdict 仅靠短 token 子串命中支撑——「撤嫌疑则翻转」的最坏情形在两份真样本上都未出现。B3 从「裁决污染」降级为「证据清单污染」。
2. **证据污染 = 每样本 7 条**（两样本同一集合，形态高度稳定）：

| 记录 | 极性 | 嫌疑/总命中 | 嫌疑 token | 人工判读 |
|---|---|---|---|---|
| 3.1.2 签名自校验 | hit_is_safe | 6/29 | sign, cert | 大概率子串（design/signature）；但有 `PackageInfo.signatures` ref 等 23 条独立证据 |
| 3.1.4 DEX 反调试 | hit_is_safe | 3/21 | eng | 大概率子串（length/engine） |
| 3.1.6 Native 反调试 | hit_is_safe | 4/18 | fork, wait | 混合；B4（三方 .so 计防护）是独立问题 |
| 3.1.8 模拟器检测 | hit_is_safe | 15/90 | amd, cesium, intel, nox, ranchu, sdk | **多数是合法整值**（nox/ranchu 等本来就是模拟器指示串），真实嫌疑仅 sdk 类 |
| 3.1.9 Root 检测 | hit_is_safe | 6/66 | mount, which | 大概率子串 |
| 3.3.2 加密算法配置 | hit_is_risk | 3/43 | DES | **实锤子串**（MediaMetadataCompat 的 DESCRIPTION，c9a7f6 已核）；风险 verdict 另有 MD5 等 40 条支撑 |
| 3.7.4 测试信息泄露 | hit_is_risk | 32/78~80 | alpha, beta, daily, debug, demo, dev, mock, pre | 混合（debug/mock 常为整值真命中）；需 token 级复核 |

3. **对 B3 修法拍板的含义**：词边界/整值匹配改造**不会翻转任何已祝圣 verdict**（账本安全），属证据卫生改进；收益是报告噪音下降（默安 DES 式误读不再可能）与 hit_is_safe 项证据可信度上升。风险集中在 3.7.4（32 条嫌疑命中里真/假混杂，改造后命中数会变，报告字节变化，相关守护测试需同步）。

## 局限（如实申报）

- 嫌疑判定是**形态学**的（短 token + string 域），未逐条取 const-string 原值复核——3.1.8 的例子说明短 token 也可能是合法整值。精确 FP 率需要 A 域匹配加词边界后 diff 命中集（改造时顺手产出）。
- 样本仅政采云系两枚（跨系列缺口按方案 B 已显式认领）。
- B 域（ref）长 token（≥8 字符）理论上也可子串误报，本次未纳入普查范围（无实锤案例）。

## ⚠️ 更正（2026-09-23，A2 取证触发）

**「0 条 verdict 子串依赖」结论被证伪，存在方法盲区**：本普查的嫌疑识别正则只认
`literal='X' domain=string` 形态的 evidence_ref——**absence detector（3.2.3）的
evidence_ref 是 `risk_api=[…] ∧ sensitive_key=[…]` 合取形态，整体逃过了普查**。
A2 独立取证实锤：浙里报 3.2.3 的两条命中**都是子串产物**（`phone`⊂`"phoneModel"`
设备型号、`cookie`⊂`"network_cookie_monitor"` 配置键）——词边界改造后该项
covered/风险 → 未检测（负面被 jadx_semgrep failed 拦，诚实降级），五档
19/10 → 18/11。教训入档：**普查的探测器必须覆盖全部 evidence_ref 形态**，
「0 依赖」类全局结论只能由改造前后的全量 diff 产生，不能由形态学抽查产生。
其余 6 条污染记录的定性不受影响（它们确有独立证据支撑，verdict 不翻转）。
