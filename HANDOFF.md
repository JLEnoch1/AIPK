# HANDOFF —— rev8 判据改造车（2.1.6）交棒（2026-09-24）

> 只含后续工作需要的有效状态。历史讨论与已证伪推测不入档（更正/撤回记录见各 findings 文档与计划「红绿基线存档」节）。
> 上一份交棒（A2 取证阶段）= git `b650b973`；其运维/部署/契约段仍有效的部分已压缩并入本档 §3/§11。

## 1. 总目标

AIPK 合规轨（`ampkit baseline`，37 项五档）**单样本过拟合治理的收口车**：A2 真值已副署入库，本车（rev8 = 2.1.6）按**冲突登记册**逐条修复双向冲突——scanner 在 3.1.1/3.1.2 **过宽**（鉴权转发被计防护 = 假安全方向）、在 3.1.6 **过严**（frida 检测例程漏认 + TracerPid 截断/误信号）——并落 E2E A/A2 双源常绿。治理终态 M5 指标④（A/A2 对各自独立真值零特判一致）**随本车达成**；达成前一切「全绿」只表述为回归保证。

## 2. 当前阶段已完成结果

| 件 | 状态 |
|---|---|
| **A2 车收口（已 push，HEAD=`aa1b9317`）** | 证据包六轮 GAP-1~9e（N1~N26，1,327 行，撤回自申报 ×3 在案）· 冲突登记册（3⚡+1⏳+11✅）· A2 真值夹具（手写 16 条，provenance 完整，sha pin `86ddee4c…`，无 is_regenerable）· 守护 G-A2-1~4（红绿+反证实证）· 测试计划 v1.0 冻结（附录 A=副署记录）· 守则 §1 默安分层条款 · CLAUDE.md 拍板段 |
| **rev8 测试计划冻结** | `docs/test-plan-2.1.6-rev8-criteria.md`：R1~R5 守护定义 + 红绿基线存档 + 两拍板全录 + R5 裁决细规则（#8 生成唯一依据） |
| **红绿基线（实现前，全部冻结核跑）** | R1=3红/2绿 · R2/R3=2红/1绿/1skip（并行会话产）· R4=2红/2绿 · **累计 7 红**，红全部源于缺陷本体；2.1.4 G0~G3 旧守护 4/4 保持绿（**B-lite 向后兼容实证**） |
| **拍板闭环** | ①R4=候选 B（库级防御上下文共现）②R5=(a) JR/T 0171 引用+混合形态规则+总原则「新加词干以具体敏感标识入，不立裸泛词」 |
| 全量基线 | 798 passed / 13 skipped（红基线用例注入**前**；当前工作树含 7 红 = 预期状态） |

## 3. 已确认事实

**样本与真值**
- 浙里报 3.0.3（A2）：sha256 `cc3733ecc1af…adbc6432a`（99,571,088 B），容器 `/data/uploads/baseline-20260922144053-c9a7f6.apk`；真值=夹具 A2（15 记录 16 条：verdict 14+open 1+负断言 1；3.1.4/3.1.6/3.1.8/3.1.9/3.2.3/3.7.2=安全，3.1.1/3.1.2/3.1.3/3.1.5/3.3.2/3.5.4/3.5.5/3.7.4=风险，3.7.1=open）。
- gpcclient 4.80.1（A）：sha256 `8ee2a0bc…e50c7e63`，容器 `/data/uploads/baseline-20260921173645-fafed5.apk`，本机 `~/Downloads/1__prod__ONLINE__….apk`；真值=夹具 A（rev7 账本 15 条）。
- scanner 实得（浙里报 @2.1.5/rev7，`84862b`）：15 项逐项值在**冲突登记册** §冲突面/一致面——3 冲突（3.1.1 安全71hits/3.1.2 安全27hits/3.1.6 风险0hits）+1 覆盖缺口（3.2.3 未检测，无 scan 缓存）+11 一致；五档 18/11/1/1/6。
- **gpcclient libtiny_magic.so 与浙里报不同 sha**（N21）：frida 串存在已证（GAP-8.2），**路径确证未跑**——GAP-9 补跑是 gpcclient 3.1.6 翻档前置。

**关键技术事实（实现要用的）**
- `detectors.py:272` 门禁耦合：3.1.6 smali 路径 `literals=[l for l in literals if l in ANTI_DEBUG_INTENT]`——frida 族须**同时**入 pack `detectors.strings` 和 `detectors.py` 的 `ANTI_DEBUG_INTENT`（约 :350），单动 pack 无效（R2 红基线实证）。
- `_presence`（detectors.py:257）= 通用字面量计数；3.1.6 已有意图过滤专路（2.1.4）；**R1 落点 = 同款专路加 3.1.1/3.1.2 形态过滤**（同文件自校验比对形态计入/鉴权转发排除/排除落 notes）。
- 词边界机制 = `surfaces/smali_ownership.py::_compile_bounded`（2.1.5，R2b 已验 `\bfrida\b` 挡 blackfriday/Friday）。
- `elf.py::_strings(limit=20000)`：count-cap 静默截断（byte-cap 才落 error）——R3 落点；R3b gate A 传导=实证型（实现后 A 路径红线断言）。
- NIM 形态锚：`libhigh_available_android.so` TracerPid@39,957（双样本同位次）+反调试符号=0 → B-lite 排除 ✓；防御形态锚：TracerPid+ptrace 共现 → 计入 ✓；`PTRACE_TRACEME` 自占与 frida 族**不受共现约束**。
- 3.2.3 现行 `sensitive_keys` = 26 条字面量（基底保留）；生成规则/词干/后缀/排除表/总原则 = 计划 §1 R5 裁决细规则（**#8 唯一依据，勿凭记忆重derive**）。

**部署/运维（压缩承接，机制详见 `docs/runbook-lingji-deploy.md` + skill `lingji-release-round`）**
- 容器 `f0bcb03e88e5`（跳板 `ssh -tt -p 2222 snow@lingji.cai-inc.com` 菜单[1]；代码 `/workspace`；数据卷 `/data`；重启=`pkill -f "uvicorn ampkit_static.webapp"` + `setsid bash /data/start-aipk-web.sh`）；**容器访问自身公网域名=发夹 502，容器内一律 `127.0.0.1:8000`**；线上现值 2.1.5/rev7。
- 驱动器：`work/pty-run.exp '<cmd>'` / `work/pty-upload-test.exp <local> <remote>`（sha 回显比对）；大文件取回=`gzip -c | base64 -w0` 通道+会话边界切片（本地解码验 sha）。取证工作区：容器 `/tmp/a2-work/`（浙里报 smali 51,058+so 47）、`/tmp/a6-so/`（gpcclient so 45）。
- **会话分类器间歇故障对策（本阶段实证有效）**：远端命令被拦→sleep 60~120 重试（波次性）；等窗期做本地只读/Write 工作；复杂分析改「取回字节+本地纯 Python」路径（GAP-9d 先例：手写 AArch64 解码器零依赖）。
- 工具链：apktool 3.0.2（pack.sh/ci.yml/账本三处互指）；aapt2 r34；A 路径红线需 `ANDROID_HOME`+`AMPKIT_BASELINE_TRUTH_APK`（A2 将增 `AMPKIT_BASELINE_TRUTH_APK_A2`）。

## 4. 已采用决策（本阶段新增；A2 期全录见 test-plan-a2-authoring.md §7 D-A2-1~8）

1. **D-A2-1 学说**：3.1.x 静态真值=找「检测标识」；有一个就是有/都没有就是都没有（非对称）；**归属非判据维度**；裸 API 触碰与平台鉴权形态不算。
2. **D-A2-2**：`TracerPid:`（带冒号）=崩溃报告输出标签非检测标识；2.1.4「TracerPid 裸串=意图信号」被字节证伪。
3. **D-A2-3 默安分层**：纠偏保留=事实源（3.5.4/3.7.5/3.1.1 证据伪影）/动态判定不入账（只抽原则）/确认正确升格 note 对照/**原则抽取禁判定硬编码**（守则 §1 已修订）。
4. **D-A2-5 rev8 形态钉死（已确认）**：截断诚实化与「串命中→代码路径判定」**同车**，纯提取修复禁止；frida 族入判据带词边界（blackfriday 教训）。
5. **D-A2-6/7**：🔴1=先 GAP-9 路径确证（已执行：strstr("frida") 实锤→3.1.6=安全）；🔴3=窄读（3.1.1/3.1.2=风险）。
6. **R4 拍板=候选 B（B-lite 库级防御上下文共现）**：TracerPid 仅当同 .so 含 ptrace 系防御符号才计；串形态不作判别键；PTRACE_TRACEME/frida 族豁免共现；排除落 notes。
7. **R5 拍板=(a) JR/T 0171-2020 C2/C3 引用+混合形态规则**：总原则「新加词干以具体敏感标识入，不立裸泛词」；imei/imsi/oaid/serial/deviceId/deviceToken 入、bare device/userName 不入、realName 入；26 条基底原样保留；deviceName 排除表 watch 在案。细规则全文=计划 §1 R5 段。
8. **D-A2-8 两段落地**：A2 车分支级不单独部署（已完成）；E2E-02'/03' 与判据修复**同 commit**（CI 常绿）。
9. **测试计划先行/红绿基线/版本纪律/commit 分账**：承接不变（旧 HANDOFF §4）。

## 5. 已否决方案及原因

| 方案 | 否决原因 |
|---|---|
| R4 候选 A（TracerPid: 标签形态排除） | 语义反例：真检测解析 /proc/self/status 的标准 token 恰是 `TracerPid:` 带冒号——A 连真防护一起排除 |
| R4 指令级 xref 产品化 | GAP-9 实证三坑（objdump 对加固库失效 5 行、PLT 32B resolver 假设错位、混淆间接引用）——人工裁决工具链已沉淀（/tmp/gap9d_local_xref.py 形态），不进 scanner |
| 默安报告作真值源 | §10.3+守则 §1 分层条款；其实错恰在致死方向（3.5.4 假安全，双样本字节证伪） |
| 3.1.1/3.1.2 宽读（鉴权 verify 形态计防护） | 检测「对方可信」≠检测「自己被魔改」；宽读=假安全方向（冲突登记册 ⚡ 实证 hits=71/27 全鉴权形态） |
| bare 词干 device/account/userName | 过广兜住 deviceModel/deviceInfo/deviceConfig；userName 裸词 flag 几乎所有 app（用户裁决，总原则入表） |
| 纯提取修复（只修 _strings 截断） | D-A2-5：诊断性 TracerPid 可见后 3.1.6 翻活体假安全——必须与路径判定同车 |
| 红基线用例单独 commit | CI 常绿约束——与实现同 commit 落（2.1.4 先例同） |

## 6. 已生成文件（绝对路径）

**已入库（pushed）**
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-23-a2-evidence-zhelibao.md` — 证据包六轮全量（N1~N26）
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-24-a2-conflict-register.md` — **冲突登记册（rev8 唯一范围契约）**
- `/Users/zcy/Documents/AIPK/docs/findings/_truth-authoring-protocol.md` — 守则（§1 默安分层条款已修订）
- `/Users/zcy/Documents/AIPK/tests/fixtures/baseline-ground-truth-A2.json` — A2 真值夹具（pin `86ddee4c…`）
- `/Users/zcy/Documents/AIPK/tests/test_baseline_ground_truth_a2.py` — G-A2-1~4 守护
- `/Users/zcy/Documents/AIPK/docs/test-plan-a2-authoring.md` — A2 计划 v1.0（附录 A=副署记录）

**工作树未提交（本档随车提交）**
- `/Users/zcy/Documents/AIPK/docs/test-plan-2.1.6-rev8-criteria.md` — rev8 计划（冻结，含 R5 裁决细规则）
- `/Users/zcy/Documents/AIPK/tests/test_baseline_matrix.py` — **+224 行红基线（R1×5/R2×2/R3×2/R4×4）⚠️ 含 7 红，禁单独 commit，与实现同 commit 落**

**本地运维/工具（未入库）**
- `work/a2-gap{,-6,-8,-9,-9b,-9c,-9d}-*.sh`（取证脚本全集，可复用于 gpcclient GAP-9 补跑）· `/tmp/libtiny_magic.so`（浙里报副本，sha 已验）· `/tmp/gap9d_local_xref.py` `/tmp/gap9e_plt_verify.py`（本地 xref 工具，会话易失——重写按证据包 N24~N26 方法）
- Skill：`.claude/skills/evidence-grep-hygiene/`（子串坑防线 6 铁律）· `lingji-release-round`（发布轮）——`.claude/skills/` gitignored，本机留存

## 7. 当前代码分支和提交

- 分支 `004-baseline-phase1`，HEAD=`aa1b9317`（与 origin 同步）+ 本档 docs commit（plan rev8 + HANDOFF，见下）。
- 里程碑链：`b650b973`(旧HANDOFF) → `2c8e3208`(findings/登记册/守则) → `eb99861c`(夹具+守护) → `aa1b9317`(计划v1.0+CLAUDE.md)。
- **工作树**：`tests/test_baseline_matrix.py` M（+224 红基线）；`docs/test-plan-2.1.6-rev8-criteria.md` ??（本档 commit 带入）。
- 线上容器 = 2.1.5/rev7（本车发布前不动）。

## 8. 已执行测试及结果

| 层 | 结果 |
|---|---|
| 红绿基线（实现前） | **7 红全数与计划吻合**：R1-a/b+R1b（鉴权形态被计入=缺陷本体）· R2（frida 串未计=ANTI_DEBUG_INTENT 缺族）· R3（TracerPid@20001 静默丢）· R4-a/d（NIM 形态被计+未落 notes）；对照绿：R1-c/d · R2b · R4-b/c |
| 向后兼容 | 2.1.4 G0~G3 4/4 绿（B-lite 共现规则不破坏既有意图过滤）；A2 守护 G-A2-1~4 4/4 绿+反证（篡改→红/生成链注入→3红）实证 |
| 全量 | 798 passed / 13 skipped（红基线注入前快照）；pr_gate 全 5 段绿（同快照） |
| E2E | E2E-09 golden 字节一致（2.1.5 后未动漏洞轨）；A 路径红线**未在 rev7 后重跑**（旧账，rev8 发布前须跑：IT-1/E2E-rev8-A） |

## 9. 未解决问题

**rev8 任务链（已建 task #7~#10，顺序执行）**
1. **#7 实现四件循环至绿**：R1 形态过滤（`_presence` 3.1.1/3.1.2 专路）· R2 frida 族**双落点**（pack strings+ANTI_DEBUG_INTENT）· R4 B-lite 共现 · R3 截断诚实化。升级条件（用户明示）：**跑出 🔴 或露设计问题（R1 形态边界含糊等）才升，其余无需动作**。
2. **#8 R5 清单+pack rev8 全链**：按计划 §1 R5 细规则机械生成→人工裁剪→枚举固化入 pack；R5/R5b 守护红绿；**W-1 断言（双样本 3.2.3 命中数不变）**保 §5 白名单；EXPECTED_PACK_REVISION=8/夹具 A regen（diff 恰 pack_revision 行）/deploy-verify 默认值/runbook/CLAUDE.md/memory 全链。
3. **#9 E2E-02'/03' 双源**与修复同 commit（A2 解析链 env+缓存目录+sha pin 与 A 互不复用；3.2.3 断言区分真值冲突 vs 覆盖缺口）。
4. **#10 发布轮**：**GAP-9 gpcclient 补跑前置**（`work/a2-gap9*.sh` 改指向 `/tmp/a6-so` 副本）+ gpcclient 3.1.1/3.1.2 形态抽查 → 2.1.6 发布（lingji-release-round skill）→ E2E-rev8-W 对账 diff **恰={3.1.1,3.1.2,3.1.6}** → 四处回填。

**Watch/挂账（不阻塞）**
- R3b gate A 传导=实证型（实现后 A 路径红线断言）；R5 生成后若双样本 3.2.3 命中数变化→白名单需重拍板（W-1）。
- deviceName 排除 borderline（用户 watch 在案，runtime 值判定层将来降级）。
- §10.3 需求文档旧口径同步=off-car trivial doc commit（**已授权**，随时走，保 release diff 纯净）。
- 挂账队列承接（旧 HANDOFF §9）：②(b) keystore 不对称 → ④ W4 → B2 归属前缀 → B6/E1 缓存补扫 → Phase 1 C 地板 → Phase 2 B 构造夹具 → M3/M2 → E2E-14。dart_surface 字面量匹配语义未核查（scope 外）。
- A 路径红线在 rev7+2.1.3~2.1.5 变更后一直未重跑（账本零变化预期）——rev8 发布前必须跑（届时判据已变，正好一并验证）。

## 10. 下一阶段目标

按 rev8 计划 §3 执行协议：**#7 实现循环（7 红→绿）→ #8 R5+rev8 全链 → #9 E2E 双源同 commit → #10 GAP-9 补跑+2.1.6 发布轮 → M5④ 达成宣告**。全程纪律：守护先红后绿（红须源于缺陷）；纯提取修复禁止；frida 族+截断诚实化+路径判定+E2E **同 commit**；放宽测试=需求变更重拍板；#7 露 🔴/设计问题才升用户。

## 11. 输入与输出契约

- **rev8 判据契约**：3.1.6 计入=frida 族（词边界）∪ PTRACE_TRACEME ∪ (TracerPid ∧ 同 .so ptrace 系防御符号)；排除一律落 notes（never silent）。3.1.1/3.1.2 计入=同文件自校验比对形态（Signature 摘要+checkSign/verifyApk/tamper 类关键词/完整性 SDK 类名/硬编码摘要常量邻近）；排除=鉴权转发形态（toCharsString 外送/AK hashCode/纯 plumbing 桥）。3.2.3 sensitive_keys=26 基底∪JR/T 0171 复合生成集−排除表。
- **pack rev8 联动链**（版本纪律承接）：pack_revision=8 与 EXPECTED_PACK_REVISION 同 commit；夹具 A regen diff 可解释；part1 字节变化必换号（2.1.6）；deploy-verify 默认值/runbook 目标值/CLAUDE.md/memory 四处同步。
- **A2 夹具契约**：任何 expected 变更=重开副署流程（计划附录 A）+更新 G-A2-2 pin；generated_from 永为 null；provenance 永含 contamination=full。
- **发布/对账契约**：承接旧 HANDOFF §11（pack.sh 自检→pty 上传 sha 比对→部署断言→重启验活→deploy-verify A1~A6→双样本对账 `*_RC=OK|FAIL|MISMATCH` 机器可读→容器内回环 127.0.0.1:8000）；**W2R diff 白名单={3.1.1,3.1.2,3.1.6}，期望值按 A2 夹具+rev8 判据重新导出，不拿旧数硬套**。
- **真值契约**：守则（分层条款版）不动——真值只来自证据三类；默安仅 note 对照；scanner 输出禁作真值。

## 12. 验收标准

- **每车通用**（承接）：计划冻结→守护红绿基线逐条吻合→全量 pytest 0 failed→pr_gate 全 5 段→换号+包内自检→部署 sha 逐字节比对→deploy-verify A1~A6→双样本对账（diff ⊆ 白名单、方向合法）→四处回填→commit 分账+push。
- **rev8 专项**（计划 §2）：IT-1 全量 0 failed 且 A 账本 15/15 不变；IT-2 pr_gate 全绿+E2E-09 字节一致+C3 绿；**E2E-02'/03' A/A2 双源绿（修复前 A2 diff 预期红→修复后转绿，同 commit）**；E2E-rev8-A 红线 15/15+五档不动；E2E-rev8-W diff 恰={3.1.1,3.1.2,3.1.6} 且浙里报 3.1.6 风险→安全、3.1.1/3.1.2 安全→风险、gpcclient 侧以 GAP-9 补跑通过为前置。
- **R5 专项**：清单 provenance=JR/T 0171 引用+作者裁决；C3 断言绿（AST 无政采云系字面量）；W-1 双样本 3.2.3 命中数不变。
- **治理终态（M5 四指标）**：①账本溯源 100%（A+A2 provenance 齐）②首跑 3 失败项独立探针（Phase 1 C4，**未做，挂账**）③verdict 子串依赖=0 或逐条认领（B3 已落，R5 复合形态收口后复核）④**A/A2 双样本对各自独立真值零特判一致（本车 E2E-rev8-A/W 达成）**——②未闭合前不得宣告「治理闭环」，只能宣告①③④达成+②挂账。
