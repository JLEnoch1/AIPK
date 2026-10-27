# HANDOFF —— rev8 判据改造车（2.1.6）**已收口**；下一车 = 挂账队列（2026-09-24）

> 只含后续工作需要的有效状态。历史讨论与已证伪推测不入档（更正/撤回记录见各 findings 文档与计划「红绿基线存档」节）。
> 上一份交棒（rev8 开工前）= git `4cbf2135`；其运维/部署/契约段仍有效部分已压缩并入本档 §3/§11。

## 1. 总目标（已达成状态）

AIPK 合规轨（`ampkit baseline`，37 项五档）**单样本过拟合治理收口车 rev8（=2.1.6）已全部落地并上线**：双向冲突修复（3.1.1/3.1.2 过宽假安全向 / 3.1.6 过严漏真防护向）+ R5 复合键 + E2E A/A2 双源常绿 + 容器发布 + W2R 对账 OK。**M5 治理终态：①③④达成，②（Phase 1 C4 独立探针）仍挂账——不得宣告「治理全闭环」**。下一车从 §9 挂账队列取件。

## 2. 本车完成结果（全部 push，回填后 HEAD=`8f2794a2`）

| 件 | 状态 |
|---|---|
| **#7 四件修复（`e595b7ec`）** | R1 形态过滤 · R2 frida 族三落点 · R3 elf count-cap 机制性消除 · R4 B-lite 共现；红基线 7 红同 commit 转绿；G0~G3 兼容绿 |
| **#8 pack rev8 全链（`d53848a5`）** | R5 复合键 45 条（26→71，作者化记录 `docs/findings/2026-09-24-r5-sensitive-keys-authoring.md`）· pack_revision=8+EXPECTED 同 commit · 夹具 A regen 恰一行 · **W-1 触发→用户重拍板=接受翻档，白名单扩 {3.1.1,3.1.2,3.1.6,3.2.3}** · **A2 夹具 3.2.3 副署重开 v1.1**（安全→风险，pin `86ddee4c`→`30aaab72`，附录 A v1.1）· deploy-verify/runbook/CLAUDE.md/memory 联动 |
| **#9 E2E 双源+R1 收紧（`1dac9a17`）** | A2 红线首跑抓到 R1 三条假认证通道（cert 日志文案名词 / checkSign⊂checkSignature B 域子串 / anet 验签日志标签动词自我合取）→ **认证集收紧**（pack `self_check_verbs` × A 域 string × 真 api 桶合取；**用户确认认证集**）；守护 R1e/f/g 先红后绿；E2E-02'/03' A2 解析链接线（独立 env/缓存目录/sha pin，G-A2-4 AST 断言）；**caps 口径更正如实申报**（W-1 15 文件=穷举视图；生产 caps 存活 1 命中 GPCClientApp，verdict 两口径一致） |
| **#10 发布轮** | GAP-9 gpcclient 补跑=**N27 检测实锤**（`e7160a13`，frida@0x1090d 唯一 xref=strstr 栈缓冲形态，PLT 32B 逐槽核验，🔴1 预设定语义机械适用→3.1.6 安全前置闭合）· 换号 2.1.6（`835a187b`）· part1 sha `8369c30b…` 两端比对 · 部署 DEPLOY_RC=OK（rev8 特征断言全过）· 重启 RESTART_RC=OK+PPID=1 · **deploy-verify 6/6 PASS @2.1.6/rev8**（显式 env——容器副本系旧版，坑速查「期望值过期」再现实证）· 公网 openapi=2.1.6 · **W2R TRUTH_RC=OK**（gpc `25ab9d`+zlb `e6554c`：diff 均恰好 4 项白名单、五档双样本 19/10/1/1/6、方向全过） |
| 验证总账 | 全量 812 passed/0 failed · pr_gate 全 5 段 · E2E-09 字节一致 · **发布字节本地双红线 9/9 绿（A 15/15 + A2 16/16 零特判 = M5④）** |
| off-car | §10.3 默安口径→分层条款（`ea69918f`，已授权 trivial doc） |

## 3. 已确认事实（后续要用的）

**样本与环境（重要变化：双真样本均在本机）**
- gpcclient 4.80.1（A）：`~/Downloads/1__prod__ONLINE__testing_main_20260421__20260422174319.apk`，sha `8ee2a0bc…`；容器 `/data/uploads/baseline-20260921173645-fafed5.apk`。
- 浙里报 3.0.3（A2）：**`~/Downloads/5__test__GREY__master__20260901151555.apk`**，sha `cc3733ec…`（已验）；容器 `/data/uploads/baseline-20260922144053-c9a7f6.apk`；本机红线缓存目录 `~/.cache/aipk-verify/zhelibao-3.0.3/`（symlink 已建）。
- 本地红线跑法：`ANDROID_HOME=~/Library/Android/sdk`（aapt2/apksigner 必需）+ A 侧 `AMPKIT_BASELINE_TRUTH_APK`；A2 侧自动解析缓存目录。A 全程 ~35min（scan 前置 + baseline）、A2 ~7min（**rev8 起无需 scan 缓存**——3.2.3 正面命中单面定案）。
- 解码树（W-1/形态核验用，会话期有效）：`/tmp/w1-zhelibao`（51,058 smali）、`/tmp/w1-gpcclient`（50,644）；apktool 3.0.2。

**关键技术事实**
- **生产匹配 caps**：smali 面 `_MAX_MATCHES_PER_LITERAL=10 / _MAX_TOTAL_MATCHES=5000`（既有行为）。真值/回归核验必须**生产 caps 复算判决**，穷举 caps 只作证据枚举（本轮教训，Skill 候选；B3「全量 diff」教训同族）。
- **frida 族三落点**：pack 3.1.6 `detectors.strings` + `detectors.py FRIDA_FAMILY_INTENT/ANTI_DEBUG_INTENT`（:272 smali 门禁）+ `elf.py ANTI_DEBUG_STRINGS`（提取）——改一处必须同步三处。
- **R1 认证集**：pack `self_check_verbs`（checkSign/verifyApk/apkVerify/sign_check/tamper）；认证 = SDK 类名 ∨（verb **A 域 string** ∧ **真 api 桶**同文件）；名词/cert 类与 verb ref 命中永不认证。getSign=getter 排除（用户确认）。
- **B-lite**：`PTRACE_DEFENSE_CONTEXT`（ptrace 系 6 常量，D19 机制豁免）；TracerPid 需共现、PTRACE_TRACEME/frida 族豁免；双排除类 notes（无意图/无共现）分文案。
- **elf 提取**：`_strings` 已退役为诊断工具（生产路径 = `_ANTI_DEBUG_BOUNDED_RE/_SUBSTR_RE` 直接正则，词边界机制在 `surfaces/__init__` 单一事实源，bytes 载体经 `_as_bytes_pattern` 迁移）。
- ⚠️ **detector `outcome.notes` 无 matrix/report 消费方**（2.1.4 起既有债，非本轮引入）——notes 仅单测可观测，报告读者看不到排除明细；「报告可见性」入挂账。
- GAP-9 工具：`work/gap9-gpcclient-xref.py`（本地，work/ gitignored）——frida vaddr 自动定位 + PLT header 双假设字节核验（该库 32B resolver 头，16B 假设全败，N25 纪律）。

**部署/运维（承接压缩）**
- 容器 `f0bcb03e88e5`（`ssh -tt -p 2222 snow@lingji.cai-inc.com` 菜单[1]；代码 `/workspace`；数据 `/data`）；**容器访问自身公网域名=发夹 502，一律 `127.0.0.1:8000`**；线上现值 **2.1.6/rev8**（job 产物 `/data/baselines/baseline-20260924145027-25ab9d`〔gpc〕、`baseline-20260924150046-e6554c`〔zlb〕）。
- 发布轮 = Skill `lingji-release-round`（八步全过）；本轮再实证坑：「deploy-verify 期望值过期」（容器副本旧版→显式 env 解）；for 循环批量 pty 上传会**静默漏件**（必须逐件 sha 比对）。
- **会话分类器间歇故障**（本轮频发）：远端命令被拦→sleep 60~180 重试（波次性）；等窗期做本地 Read/Write/Edit（不走分类器）；长任务 `run_in_background`+通知。

## 4. 已采用决策（本车新增；前代全录见各计划文档）

1. **W-1 重拍板（2026-09-24，用户）**：R5 device 族命中触发 → **接受翻档扩白名单** {3.1.1,3.1.2,3.1.6,3.2.3}；**清单不裁剪**（按样本命中反向裁剪=单样本过拟合方向）；A2 夹具 3.2.3 副署重开 v1.1（判据演进后真值重判，非翻案——rev7「安全」是 26 键判据下正确后果）。
2. **R1 认证集确认（2026-09-24，用户）**：self_check_verbs={checkSign,verifyApk,apkVerify,sign_check,tamper}，getSign 排除；通用名词不认证；verb 仅 A 域 string 认证；合取须真 api 桶（动词自我合取禁止）。
3. **caps 口径更正申报纪律**：穷举视图与生产视图并记，verdict 以生产口径为准；更正落 authoring §5 + 附录 A v1.1（不静默改口）。
4. 承接不变：D-A2-1~8、R4=B-lite、R5=(a)、测试计划先行/红绿基线/版本纪律/commit 分账/真值守则（分层条款版）。

## 5. 已否决方案及原因（本车新增）

| 方案 | 否决原因 |
|---|---|
| 裁剪 device/oaid/serial 族保 W-1 | 按样本命中反向裁剪清单 = 单样本过拟合方向，与治理目标相悖；且系子项1 拍板明示入 |
| getSign 入认证动词 | getter 非 checker——鉴权转发形态同样用 getSign 取签名外送（P1 排除类），会重开假安全通道 |
| 通用名词（cert/sign/signature/integrity/checksum）认证 | A2 红线活体证伪：androidx PackageInfoCompat 日志文案即翻车 |
| verb B 域 ref 命中认证 | checkSign⊂checkSignature 子串（WXAPI=P1 排除）；N18/B3 同族 |
| E2E-03' 锁 third_party 标签 | 依赖生产 caps 命中组成 + B2 前缀表缺口——改锁 §6.6 实义（命中不被归属门吃掉）+ ownership 值域 |
| 用旧 deploy-verify 容器副本默认值 | 期望值过期坑（2.1.4 轮假警报根因再现）——显式 env 或每轮重传 |

## 6. 已生成文件（绝对路径，全部已 push）

- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-24-r5-sensitive-keys-authoring.md` — R5 作者化记录（生成/裁决表/排除表/W-1+caps 更正）
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-23-a2-evidence-zhelibao.md` — 证据包（第七轮追加 = N27 GAP-9 gpcclient 补跑）
- `/Users/zcy/Documents/AIPK/docs/test-plan-2.1.6-rev8-criteria.md` — rev8 计划（含 W-1 实录 + R1 活体收紧存档）
- `/Users/zcy/Documents/AIPK/docs/test-plan-a2-authoring.md` — A2 计划 **v1.1**（附录 A 重开记录 + caps 更正）
- `/Users/zcy/Documents/AIPK/tests/fixtures/baseline-ground-truth-A2.json` — A2 夹具 v1.1（pin `30aaab72…`）
- `/Users/zcy/Documents/AIPK/tests/test_baseline_e2e.py` — E2E-02/03 + **02'/03' A2 双源**
- `/Users/zcy/Documents/AIPK/tests/test_baseline_matrix.py` — 红基线 13 + R1e/f/g + R5 族 4（共 +17 用例）
- `/Users/zcy/Documents/AIPK/baseline-pack.json` — **rev8**（frida 族/self_check_verbs/sensitive_keys 71/intent·notes·history）
- `/Users/zcy/Documents/AIPK/work/gap9-gpcclient-xref.py`、`work/deploy-216.sh`、`work/truth-check-216.sh` — 本地运维（work/ gitignored，**不入库**）

## 7. 当前代码分支和提交

- 分支 `004-baseline-phase1`，与 origin 同步。里程碑链：`4cbf2135`(rev8 计划+旧HANDOFF) → `e595b7ec`(#7 四件修复) → `d53848a5`(#8 pack rev8) → `ea69918f`(§10.3 off-car) → `e7160a13`(N27 GAP-9) → `1dac9a17`(#9 R1 收紧+E2E 双源) → `835a187b`(2.1.6 换号) → `8f2794a2`(发布轮回填：CLAUDE.md 2.1.6 段+本档收口重写) → 本档定稿 commit。工作树干净（`/tmp/w1-*` 解码树与 work/ 脚本均不入库）。
- 线上容器 = **2.1.6/rev8**（deploy-verify 6/6 + W2R OK + 公网 openapi 2.1.6）。

## 8. 已执行测试及结果

| 层 | 结果 |
|---|---|
| 全量 | 812 passed / 0 failed（发布字节）；pr_gate 全 5 段；E2E-09 golden 字节一致 |
| 本地双红线（发布字节） | **9/9 绿**：A 账本 15/15 + E2E-03（A 侧）；A2 账本 **16/16 零特判** + E2E-03'（3⚡ 修复实证 + 3.2.3 方向语义 + 3.7.1 保守） |
| 容器 W2R | **TRUTH_RC=OK**：diff 双样本恰好 4 项白名单；五档 19/10/1/1/6 ×2；code/rev 断言过 |
| 部署断言 | DEPLOY_RC=OK（含 rev8 特征 python 断言）· RESTART_RC=OK · VERIFY_RC=0（6/6，显式 env）· PPID=1 · 公网 openapi=2.1.6 |

## 9. 未解决问题（下一车取件队列）

**治理终态缺口**
1. **② M5 指标②**：首跑 3 失败项独立探针（Phase 1 C4）——未做，挂账；②闭合前禁宣告「治理全闭环」。
2. **detector notes 报告可见性**：`outcome.notes`（3.1.6 双排除类 / 3.1.1/3.1.2 排除明细）无 matrix/report 消费方——「never silent」目前只到单测层；接线 = matrix 行 schema 增量（`detector_notes`）+ 四格式渲染，独立小车。

**旧挂账承接（顺序建议）**：②(b) `_artifact_331` keystore 处置不对称 → ④ W4 削弱（内容类机制半接线，`_SCOPE_CLASS_HINTS` 6/12）→ **B2 归属前缀表**（缺 anet/兄弟包——本轮再实证：浙里报 GPCClientApp 判 unknown；B 域 ref 归属精度）→ B6/E1 无缓存自动补扫（3.2.3 负面场景文案已留）→ Phase 1 C 地板 → Phase 2 B 构造夹具（AndResGuard 变体渠道待定）→ M3/M2 根因 → E2E-14（93MB nginx 实测）→ dart_surface 字面量匹配语义核查。
**Watch（不阻塞）**：deviceName 排除表 borderline（runtime 值判定层将来降级）；R5 前缀形态（user_phone）/点号形态（Flutter "user.phone"）不在生成规则——未来准入需重拍板；生产 caps 下 3.2.3 报表欠报（1/15 命中呈现）——若要求报表完备需 caps/采样策略专项；A 路径红线每发布轮必跑（红线 2）。

## 10. 下一阶段目标

无强制下一车——rev8 已收口上线。取件原则：§9 队列按「致死方向优先」（假安全向量 > 报表诚实性 > 便利项）；任何判据内容变化 = 新测试计划先行冻结 + 红绿基线 + 白名单重拍板；动 pack 必同 rev + 全链联动（EXPECTED/夹具 A regen/deploy-verify/runbook/CLAUDE.md/memory）。

## 11. 输入与输出契约（承接有效）

- **rev8 判据契约（已上线版）**：3.1.6 计入 = frida 族（词边界）∪ PTRACE_TRACEME ∪（TracerPid ∧ 同 .so ptrace 系共现）；3.1.1/3.1.2 认证 = SDK 类名 ∨（self_check_verbs A 域 ∧ 真 api 同文件）；3.2.3 sensitive_keys = 71 条枚举（26 基底 + 45 复合）。排除一律落 notes（报告可见性待接线，§9.2）。
- **pack 联动链**：pack_revision ↔ EXPECTED_PACK_REVISION 同 commit；夹具 A regen diff 可解释；part1 字节变化必换号；A2 夹具改 expected = 重开副署（附录 A）+ pin 同 commit。
- **发布/对账契约**：Skill `lingji-release-round` 八步 + W2R 白名单制（当前基线 = 2.1.6 双样本 matrix 在 `/data/baselines/baseline-20260924*`，下轮 diff 基线用之）；容器内回环 127.0.0.1:8000；pty 上传逐件 sha 比对。
- **真值契约**：守则分层条款版不动；真值只来自证据三类；默安仅 note 对照；scanner 输出禁作真值；**生产 caps 复算判决**（本轮新增）。

## 12. 验收标准（下一车通用，承接）

计划冻结 → 守护红绿基线逐条吻合（红须源于缺陷本体）→ 全量 pytest 0 failed → pr_gate 全 5 段 → 换号+包内自检 → 部署 sha 逐字节比对 → deploy-verify A1~A6（显式 env）→ 双样本对账（diff ⊆ 当期白名单、方向合法、→安全须有支撑）→ 四处回填 → commit 分账+push。红线 2：发布前 A（+A2）红线路人工实跑，skip≠绿。
