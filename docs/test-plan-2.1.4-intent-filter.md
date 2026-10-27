# 2.1.4 测试计划：3.1.6 意图信号过滤（判据修复，已拍板）

**文档身份**：测试计划（写码前冻结的验收标准；红则调试-修复循环，放宽=需求变更需重拍板）
**依据**：2026-09-22 小队审计（3.1.6 = 全场唯一两重失效：mixed 检测器 × 无 oracle）+ 方向纠偏（hit_is_safe 致死方向 = 误报防护→假安全，非漏报）+ 用户拍板「意图信号过滤」
**状态**：已冻结
**判据决定（拍板记录）**：3.1.6 防护命中须携带**反调试意图信号**——`TracerPid`（Linux 内核 /proc/<pid>/status 字段名，解析它几乎专用于反调试）或 `PTRACE_TRACEME`（自附加请求常量）。裸 `ptrace` 符号、`/proc/self/{maps,status,cmdline,mem,task}` 通用内省串**不计**（崩溃/监控库常态）。归属不过滤（采购的三方安全 SDK 凭意图信号照计——与 3.1.5 壳清单机制一致）。
**D19 定位**：意图信号 = 内核 ABI 格式事实（同 DEX 魔数/PEM 标记类），代码级 MECHANISM 豁免；**提取范围清单仍在 pack**（3.1.6 detectors.elf_symbols/strings 原样不动）→ 零 pack 变化、零账本变化、零 rev。

---

## 0. 变更定义与影响面

| 项 | 内容 |
|---|---|
| 改 | `detectors.py::_presence` 的 3.1.6 两条路径：elf 分支（intent 条件替换 strong_symbol/strings 条件）+ smali 分支（仅 intent 字面量计命中——`fork/wait` 等短 token 噪音不再垫「安全」）；被排除的条目落 `outcome.notes`（诚实呈现「有相关符号但无意图信号」） |
| 不改 | pack（判据清单原样）、elf 面提取（ANTI_DEBUG_STRINGS 已含 TracerPid）、其余 8 个 hit_is_safe 记录的行为（意图过滤仅 3.1.6；其余记录的 smali 噪音问题归 B3 词边界项，不混车） |
| 预期 verdict 变化 | 浙里报 + gpcclient 的 3.1.6：安全 → **风险**（防护缺失，负面结论）——**这是拍板的目的本身**，活体假安全被纠正 |
| 预期计数变化 | 五档不变（3.1.6 保持 covered，前提：负面门 A/B 通过；若被 witness 拦截降未检测，如实申报并重核期望值——不许硬凑） |
| 账本 | 3.1.6 无真值条目 → E2E-02 diff 零影响 |

## 1. 守护测试（全部先跑红绿基线，与「修复前预期」逐条比对）

| ID | 用例 | 断言 | 修复前预期 |
|---|---|---|---|
| G0 | `test_316_crashlib_symbols_do_not_count_as_protection` | 合成 elf facts：`libcrashsdk.so` 形态（symbols=[ptrace, dl_iterate_phdr, fork, kill], strings=[/proc/self/cmdline, /proc/self/maps, /proc/self/status]）→ `_presence` 对 3.1.6 **零命中**（浙里报活体假安全的合成等价物） | **红**（ptrace 前缀即命中） |
| G1 | `test_316_intent_signal_counts`（正对照，防过滤空洞化） | 条目 strings 含 `TracerPid` → 必产 Hit（kind=native_anti_debug，evidence 标 intent） | 绿（现状 strings 非空即中）→ 修复后必须**保持绿** |
| G2 | `test_316_smali_noise_tokens_do_not_count` | smali literal_matches 只有 `fork`/`wait` 命中 → 3.1.6 零命中；只有 `TracerPid` const-string → 必命中 | **红**（fork/wait 现计入） |
| G3 | `test_316_excluded_entries_are_noted` | G0 形态下 `outcome.notes` 含「无意图信号」类注记（排除必须可见，不许静默——「never truncate silently」同款纪律） | **红**（无注记机制） |

## 2. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-G1 | 全量 pytest | 0 failed（B1 夹具 E2E-02 账本 diff 15/15 不变；B1 五档如有移动必须可归因于 3.1.6 且方向诚实） |
| IT-G2 | pr_gate | 全 5 段绿，E2E-09 字节一致（漏洞轨零变化） |
| E2E-G1 | A 路径红线（本地 env-gated） | 账本 15/15（3.1.6 无条目，应零扰动）；五档 covered 19｜未检测 10 不变 |
| E2E-G2 | 容器双样本（2.1.4 部署后） | 两样本 3.1.6 result=**风险**、tier=covered；counts 均 19/10/1/1/6；`code_version=2.1.4`；3.1.6 行 notes 含排除注记 |
| E2E-G3 | deploy-verify | A1~A6 @ EXPECT_VERSION=2.1.4 / rev7 不变 |

## 3. 已知局限（如实申报，写进代码注释与报告注记）

- **静态可见性 FN**：getppid-only、偏移解析 TracerPid（不留字面量）等形态静态不可见 → 判「风险」= 噪音方向（保守可接受）；小队审计原守护①「getppid-only 必产 Hit」在意图判据下**不可满足**，撤销并由 G1（TracerPid 正对照）替代防空洞化。
- 意图集仅两 token，扩集（如 anti-frida 串）属判据变更，走 D19 另行拍板。
- 3.1.6 仍无 oracle——本修复的正确性锚是「拍板的判据原则 + G0~G3」，最终真值待 A2 作者化（浙里报 3.1.6 = 工作单首项，预期冲突裁决验证本修复方向）。

## 4. 执行协议

守护先写先跑（红绿基线存档）→ 实现 → 循环至绿 → IT-G1/G2 → 换号 2.1.4（同 commit 更新 deploy-verify 默认值）→ commit/push → pack.sh + 包内自检 → 容器部署（runbook 2~5）→ E2E-G1~G3 → CLAUDE.md/memory 回填。任何一步红：修实现不修测试。
