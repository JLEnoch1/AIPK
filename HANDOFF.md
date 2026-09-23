# HANDOFF —— 合规轨过拟合治理 & 缺陷修复（2026-09-23 交棒）

> 只含后续工作需要的有效状态。历史讨论与已证伪推测不入档（更正记录见各 findings 文档）。
> 命名约定：本档「B1 缺陷」= `_absence` 归属错标修复；「B1 夹具」= 合成 Flutter APK（`tests/fixtures/synthetic/B1-flutter-clean.apk`）——两者无关。

## 1. 总目标

AIPK 合规轨（`ampkit baseline`，37 项五档裁决）的**单样本过拟合治理**：真值来源不再经过被测 scanner（方案 B 平衡版已拍板：C 地板 + B 构造夹具 + A 双真样本，顺序 C→B→A）；同时清剿治理过程中实锤的扫描器缺陷。终态判据（M5 四指标）：① A 账本溯源标注 100% ② 首跑 3 失败项有 scanner-independent 探针 ③ verdict 子串依赖=0 或逐条认领 ④ A/A2 双样本对各自**独立**真值零特判一致。

## 2. 当前阶段已完成结果

| 版本 | 内容 | 状态 |
|---|---|---|
| 2.1.2 | I5 嵌合体三道防线：`EXPECTED_PACK_REVISION` 加载期握手（现=7）/ I5 分病灶文案 / matrix+summary 落 `code_version` | ✅ 上线（09-22 14:16） |
| 2.1.3 | B1 缺陷（归属按文件 join）+ pack **rev7**（G4 文本卫生，零判据变化）+ R3 四格式报告头 `code_version`（sarif：driver.version=代码版本，pack rev 入 properties） | ✅ 上线（09-22 16:29） |
| 2.1.4 | 3.1.6 意图信号过滤（拍板判据，见 §4）；两真样本活体假安全翻正为风险 | ✅ 上线（09-22 17:43） |
| 2.1.5 | B3 词边界（A 域纯标识符 token `\b` 匹配；路径/标点 token 保持子串）；3.2.3 子串伪影出清（非零变化，拍板在案） | ✅ 上线（09-23 10:00），**当前线上版本** |
| Phase 0 | 真值作者守则 + C3 来源断言（pr_gate [5/5]）+ seed_fixture_b 裸路径修复 | ✅ 合流（`882b47f2`） |
| A2 取证 | 浙里报 15 项独立取证执行完毕，证据包入库（裁决列留白） | ✅ 取证完，**待用户副署** |

测试基线：**794 passed / 13 skipped**；pr_gate 全 5 段绿；E2E-09（漏洞轨 golden）字节一致。

## 3. 已确认事实

**样本与期望值（当前 2.1.5/rev7 口径，真值对账用）**

| 样本 | sha256 | 位置（容器） | 五档 | 关键行 |
|---|---|---|---|---|
| gpcclient 4.80.1 | `8ee2a0bcf24c…e50c7e63`（93,274,034 B） | `/data/uploads/baseline-20260921173645-fafed5.apk` | covered **19**｜未检测 10｜proxy 1｜NA 1｜floor 6 | 3.1.6=风险/hits=0；3.2.3=covered/**安全**（带 absence-witness，拍板接受） |
| 浙里报 3.0.3（`cn.gov.zcy.reimburse.client`，label「浙里报测试」，与 gpcclient 同 `cn.gov.zcy.gpcclient` 代码库家族=「同库家族不同App」档） | `cc3733ecc1af…adbc6432a`（99,571,088 B） | `/data/uploads/baseline-20260922144053-c9a7f6.apk` | covered **18**｜未检测 **11**｜proxy 1｜NA 1｜floor 6 | 3.1.6=风险/hits=0；3.2.3=未检测（jadx_semgrep failed 拦负面）；3.3.2 DES=3（真整值，cap）/MediaMetadata=0 |

两样本 3.2.3 落点差异根因 = gpcclient 有 `ampkit scan` 缓存（jadx_semgrep success→负面关闭），浙里报没有（failed→未检测）。**若给浙里报跑一次 `ampkit scan`，其 3.2.3 会回 covered（方向待实测）**。

**缺陷实锤（已修 / 待修）**
- 已修：`_absence` 归属取全局首条（浙里报 GPCClientApp 被标 third_party:androidx）；A 域子串匹配（DES⊂DESCRIPTION、phone⊂phoneModel、cookie⊂network_cookie_monitor）；3.1.6 裸 ptrace 计防护（两样本「安全」全由崩溃库垫出）。
- **待修（rev8 队列）**：① `elf.py::_strings(limit=20000)` 静默截断——libhigh_available_android.so 40,480 条 strings，`TracerPid:` 在第 **39,957** 位被漏（触顶不落 error，违反 never-truncate-silently）② sensitive_keys 裸词缺口：`\b` 后 `phone` 不再兜 `phone_number/phoneNumber`（`_` 是词字符；两样本暂无实锤 FN，理论缺口）③ 3.1.6 判据本身待 A2 作者裁。
- **不销案（审计确认，逻辑级样本塑形）**：②(b) `_artifact_331` keystore 处置不对称（同一 .bks：3.5.6 路由缺口→open，3.3.1 只注记→负面照常关闭；宽松侧恰是 gpcclient 账本需要的）；④ `matrix.py` W4 削弱（注释自认「否则 3.3.1 expected=安全 被误挡」；根治=内容类接线〔设计债①〕或 rev8 剪面）。

**无 oracle 拆账（23 项，自洽 6+1+6+10）**：floor 6（3.4.4/3.4.5/3.6.1~4，合法）+ proxy 1（3.1.7，合法）+ future_phase 6（3.2.1@p4；3.2.2/3.5.3@p3；3.4.1/3.4.2/3.5.7@p2）+ **covered_no_oracle 10**：🔴 6 项 hit_is_safe presence 集群（3.1.1/3.1.2/3.1.4/3.1.6/3.1.8/3.1.9，假安全无兜底）+ 🟠 3 项 hit_is_risk（3.2.3/3.4.3/3.5.1，保守方向）+ 3.4.6（detector 未落码，诚实空转）。有真值的 14 记录：verdict 10（3.1.3/3.1.5/3.3.1/3.3.2/3.5.4/3.5.5/3.7.2/3.7.3/3.7.5/3.7.6）+ open 2（3.5.6/3.7.1）+ negative_assertion 2（U5→3.3.2、U3→3.7.4）+ methodology 1（3.5.2）。

**部署环境**：容器 `f0bcb03e88e5`（跳板 `ssh -tt -p 2222 snow@lingji.cai-inc.com` 菜单[1]；代码 `/workspace`；数据卷 `/data`；uvicorn 无 supervisor，`setsid bash /data/start-aipk-web.sh` 重启；旧分片归档 `/data/deploy-archive/`）。**容器访问自身公网域名=发夹 502，容器内一律 `127.0.0.1:8000`**；外网视角 `https://snow.lingji.cai-inc.com` 健康。上传/执行驱动器：`work/pty-upload-test.exp`（sha256 回显比对）/ `work/pty-run.exp`（timeout 600；长任务复制改时限，`setsid` 起 + 第二次独立调用验活）。M1~M4 机制与对策见 runbook。

**工具链**：apktool 3.0.2（唯一目录，`.tools/apktool-3.0.2`）；aapt2 r34；本地 A 路径红线需 `ANDROID_HOME` + `AMPKIT_BASELINE_TRUTH_APK`。

**通道限制**：Agent/子代理通道本会话持续 403（AUTH_RESOURCE_FORBIDDEN）——小队模式需降级为单线程内联，接手方先试再规划。

## 4. 已采用决策

1. **方案 B 平衡版**（过拟合治理整包）：证据三类规则（APK 字节/独立工具输出/pack 判据文本；scanner 输出与作者记忆不算证据）；三档样本分类学；四指标完成判据；A2=浙里报。
2. **3.1.6 判据 = 意图信号过滤**：`TracerPid`/`PTRACE_TRACEME` 才计防护；裸 ptrace 符号与 `/proc/self/*` 通用内省串不计；**归属不过滤**（采购的三方安全 SDK 凭意图信号照计）；内核 ABI 格式事实 → D19 MECHANISM 豁免（提取清单仍在 pack，零 pack 变化）。
3. **B3 词边界接受为非零变化**：3.2.3 gpcclient →安全（带 witness）经用户拍板为 §6.1 正确后果；E2E 方向断言修订为「→安全必带完整 absence-witness」。
4. **测试计划先行纪律**：写码前冻结验收标准（`docs/test-plan-*.md`）→ 守护先写先跑（红绿基线与「修复前预期」逐条比对，红必须来自缺陷不是测试写错）→ 实现 → 循环至绿；**放宽测试=需求变更需重拍板**。
5. **版本纪律**：part1 任何字节变化必须换号（同版本号不同字节=漂移轴）；`EXPECTED_PACK_REVISION` 与 `pack_revision` 同 commit 递增；rev 变更全联动链=夹具 A regen+sha pin / deploy-verify 默认值 / runbook 目标值 / CLAUDE.md / memory。
6. **冲突处置顺序**：先 A2 作者裁真值，再修提取/判据（顺序不能反——先修 `_strings` 截断会在真值落地前把 3.1.6 翻回「安全」）。
7. **hit_is_safe 方向铁律**：致死方向=误报防护→假安全；漏报=假风险（噪音方向）。任何「扩命中」类提案先过这条。

## 5. 已否决方案及原因

| 方案 | 否决原因 |
|---|---|
| 3.1.6 白名单扩容（getppid/waitpid/tgkill/SIGCHLD/SIGSTOP） | 治错方向：崩溃处理器大量使用这些符号，扩容在归属/意图过滤之前会**扩大假安全面**；缓议，若重启须先过意图过滤 |
| 3.1.6 一方归属过滤（三方 .so 一律不计） | 会把采购型加固（三方安全 SDK）误判无防护→假风险面扩大；改用意图信号 |
| getppid-only 反调试守护（原审计守护①） | 意图判据下不可满足（getppid 符号无意图）；由 G1 TracerPid 正对照替代 |
| 3.2.3 豁免 B3 回子串语义 | phoneModel/network_cookie_monitor 假阳性回归（默安式误报形态）；双轨语义不一致 |
| 「overfit_count=0」作为 #3 结案依据 | 扫描面只覆盖 detectors 17 函数；②(b)/④ 在逻辑级、不在其扫描面——不销案 |
| 每份用户报告尾注「跨系列缺口」 | 工具验证元结论与样本结论混淆，目标用户（开发者）会误读为本次扫描不可信；改工具文档层 |
| 跨系列真实样本 | 用户无授权样本；永久已知缺口，显式标注于工具文档层 |
| A2 配 is_regenerable 守护 | 从 pack 再生成=真值再经被测系统=再闭环；A2 守护=schema+sha pin+手写来源声明 |

## 6. 已生成文件（绝对路径）

**治理/计划/证据（入库）**
- `/Users/zcy/Documents/AIPK/docs/findings/_truth-authoring-protocol.md` — 真值作者守则（独立性纪律+冲突裁决）
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-22-a2-authoring-worksheet-zhelibao.md` — A2 工作单（15 项，**裁决列留白待副署**）
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-23-a2-evidence-zhelibao.md` — A2 取证证据包（原始输出+操作员注记 N1~N6）
- `/Users/zcy/Documents/AIPK/docs/findings/2026-09-22-b3-substring-audit.md` — B3 普查+更正声明
- `/Users/zcy/Documents/AIPK/docs/test-plan-2.1.3-bug-train.md` / `test-plan-2.1.4-intent-filter.md` / `test-plan-2.1.5-b3-word-boundary.md`（含附录 A/B 拍板修订记录）
- `/Users/zcy/Documents/AIPK/docs/runbook-lingji-deploy.md` — 部署 runbook（M1~M4、免传法、断言、对账；当前目标值 2.1.5/rev7 需随下次发布更新）
- `/Users/zcy/Documents/AIPK/scripts/deploy-verify.sh` — A1~A6 可执行断言（默认 EXPECT_VERSION=2.1.5 / EXPECT_PACK_REV=7 / EXPECT_APKTOOL=3.0.2）
- `/Users/zcy/Documents/AIPK/tests/test_baseline_provenance_assertion.py` — C3 来源断言

**运维脚本（work/，未入库，可复用模板）**
- `/Users/zcy/Documents/AIPK/work/`：`deploy-21{3,4,5}.sh`（部署模板：挪旧分片/sha 校验/解包/磁盘断言）、`restart-aipk.sh`、`truth-check-21{3,4,5}.sh`、`w2-revised-check.sh`、`a2-evidence.sh`（15 项取证批跑）、`b3-substring-audit.sh`、`dump-c9a7f6.sh`、`forensic-two-runs.sh`、`pty-run.exp`/`pty-upload-test.exp`（驱动器，入库）

**容器侧关键产物**
- `/data/baselines/baseline-20260923100030-603f55/`（gpc @2.1.5）、`/data/baselines/baseline-20260923100933-84862b/`（浙里报 @2.1.5）
- `/tmp/m214-{gpc,zlb}.json`、`/tmp/m215-{gpc,zlb}.json`（diff 基线）、`/tmp/a2-work/`（浙里报解包树：smali+lib，重跑取证可复用）、`/tmp/a2-evidence.txt`

## 7. 当前代码分支和提交

- 分支 `004-baseline-phase1`（fork 点 `c178b8c8`），**与 origin 同步，工作树干净**
- HEAD = `d39260ba`；里程碑：`9d929809` 三道防线 → `882b47f2` Phase 0 → `e1f357ca` B1 缺陷 → `9b73d599` rev7 → `d8395cd2` R3 → `4ea3c2a8` 2.1.3 → `a9dc8c8c` 3.1.6 意图过滤 → `d179411a` 2.1.4 → `057c1151` B3 → `53ab110b` 2.1.5 → `d39260ba` 收尾
- 线上容器 = 2.1.5 字节（part1 sha256 `0613113a0f39…9421cb`，dist/ 与容器 `/workspace` 各一份）

## 8. 已执行测试及结果

| 层 | 结果 |
|---|---|
| 全量 pytest | **794 passed / 13 skipped**（2.1.5 后） |
| pr_gate.sh | 全 5 段 PASS（[1]全量 [2]IT-11 只读库 [3]R1 裸路径 [4]E2E-09 golden 字节一致 [5]C3 来源断言） |
| 守护红绿基线 | 2.1.3 车 6红/3绿、2.1.4 车 G0~G3 3红/1绿、2.1.5 车 W1 红/W2 W3 绿——均与计划「修复前预期」逐条吻合后实现转绿 |
| deploy-verify | A1~A6 **6/6 PASS** @ 2.1.5/rev7（容器内+公网 openapi=2.1.5） |
| 双样本对账 | **W2R_RC=OK**：diff 均恰 {3.2.3}；gpc →安全带 witness；zlb →未检测；3.3.2 DES=3/MediaMetadata=0/风险维持；3.1.6 两样本风险/hits=0 维持 |
| A 路径红线（本地） | 最近一次全量跑在 09-21（rev6，7 passed/15m32s）；**rev7+2.1.3~2.1.5 变更后未重跑**（账本零变化预期，接手后建议补跑：`ANDROID_HOME=… AMPKIT_BASELINE_TRUTH_APK=~/Downloads/1__prod__ONLINE__….apk pytest` 对应红线集） |

## 9. 未解决问题

**待用户动作（阻塞 rev8）**
1. A2 工作单 15 项 expected 填写 + 9 个 hit_is_safe 逐项副署（证据包已备；起草人污染级 full 已申报）；**ITEM 1（3.1.6：三方监控 SDK 读 TracerPid 算不算防护）优先**——决定 rev8 方向。
2. 3.1.2 关键分歧点：根级混淆类 `fq2/gq2/iq2/kq2` 是否一方代码（证据包 N5）。

**rev8 拍板队列（三件同车，等 A2 裁决解锁）**：① 3.1.6 判据落地 ② sensitive_keys 复合形态补全（清单内容=判据=A2 作者化产物，不得由 scanner 作者代拟）③ elf `_strings` 截断诚实化（触顶落 errors；需评估 truncated 语义对 gate A 的传导，非零变化）。

**挂账队列（已排序，无需新拍板即可开工的标注 ▶）**：②(b) keystore 不对称（需小拍板：深检 or 缺口路由——后者翻 gpcclient 3.3.1 账本，非零）→ ④ W4（根治=设计债① 内容类接线或剪面）→ ▶ B2 归属前缀（缺 anet/兄弟包 `cn.gov.zcy.gpcclient`；跨轨清单需隔离设计）→ ▶ B6/E1（新 APK 独立提交 jadx_semgrep 必败→3.4.6/3.7.1 恒未检测；选项=自动补扫/UI 选项/文档明示）→ ▶ Phase 1 C 地板（C1 元变测试需变换×记录豁免矩阵；C2 差分 aapt2 需三平台工具策略〔part5 是 Linux 二进制，mac 跑不了〕；C4 探针——**3.7.1 探针须按 rev6 现实写**〔pub 判据已删〕）→ Phase 2 B 构造夹具（命名避撞：真值账本用 `baseline-ground-truth-SYN.json`，不叫 B2）→ Phase 3 A2 账本+E2E 双源 → ▶ M3（`_deploy_tree()` 字典序取最低版）/M2（merge-deploy 无 supervisor 假成功）→ E2E-14（93MB 经公网 nginx，外网侧提交）。

**已知局限（申报在案）**：跨系列鲁棒=永久缺口（无授权样本）；3.1.6 静态可见性 FN（getppid-only/偏移解析形态）；B3 词边界对 snake/camel 复合键的召回缺口（见 rev8 ②）；dart_surface 字面量匹配语义未核查（B3 同型问题是否存在，scope 外挂账）。

## 10. 下一阶段目标

1. **A2 作者化闭环**（用户副署完成 → 生成 `tests/fixtures/baseline-ground-truth-A2.json`〔指针式，含 `provenance:{author,contamination,countersigned}` 字段，**不配 is_regenerable**〕→ E2E-02/03 扩 A/A2 双源）。预期首个冲突裁决点=3.1.6。
2. **rev8 三件车**（A2 裁决解锁后）：测试计划先行 → 守护反证 → 实现 → 2.1.6 发布 → 双样本对账（期望值按裁决重新导出，不许拿本档 §3 旧数硬套）。
3. 挂账队列按 §9 顺序推进；每车独立测试计划+版本号。
4. 治理 Phase 1（C 地板）与 rev8 可并行（互不触碰同一文件面）。

## 11. 输入与输出契约

**产品契约**：输入 APK + `baseline-pack.json`（rev7）→ `DATA_DIR/baselines/<id>/`：`matrix.json`（`baseline-matrix/v1`：apk_sha256/pack_revision/**code_version**/toolchain{path,version}/counts/items[37]/vulnerability_feed；零时间戳零绝对路径=AD-10）+ `summary.json`（volatile 收敛处）+ `report.{md,html,json,sarif}`（头部两轴自证：`pack … revision N · code X.Y.Z`；sarif driver.version=代码版本）。加载期握手：pack_revision ≠ EXPECTED_PACK_REVISION → PackError 点名嵌合体。五档值域与 verdict 值域绝不混用（AD-6）；恒 37 行。

**发布契约**：`bash pack.sh` → `dist/aipk-<VER>-part1-code.tar.gz`（包内自检：VERSION/`__version__`/pack rev/关键常量）→ `pty-upload-test.exp` 上传（sha256 两端比对）→ 部署脚本（挪旧分片 M1/sha 再验/解包/磁盘断言）→ `restart-aipk.sh`（M2：pkill+setsid+独立验活）→ `deploy-verify.sh`（A1~A6）→ 双样本对账（diff 白名单化断言）→ CLAUDE.md/memory 回填。

**真值契约（守则）**：真值只来自证据三类；A2 账本手写+sha pin；冲突→三分证据归因（APK 字节/独立工具输出/pack 判据文本），不默认修 scanner 也不默认改真值；「修 scanner 不修夹具」仅当真值已被独立确认时适用。

**对账脚本契约**：容器内回环 `127.0.0.1:8000`（发夹 502）；`POST /api/baseline`（异步，返回 scan_id）→ 轮询 `GET /api/scan/{id}` → `GET /api/scan/{id}/artifact/matrix.json`；样本 sha256 先行校验；判定输出机器可读（`*_RC=OK|FAIL|MISMATCH`）。

## 12. 验收标准

**每车通用**：测试计划先冻结（红绿基线与「修复前预期」逐条吻合，红必须源于缺陷）→ 守护反证实证 → 全量 pytest 0 failed → pr_gate 全 5 段 → 版本号递增+包内自检 → 容器部署 sha 逐字节比对 → deploy-verify A1~A6 全 PASS → 双样本对账（diff ⊆ 拍板白名单、方向合法、counts 与重新导出的期望逐项一致）→ CLAUDE.md/memory/runbook/deploy-verify 默认值四处联动回填 → commit 分账（修复/数据/发布分开）+ push。

**A2 专项**：15 项 expected 全填+证据引文；9 个 hit_is_safe 逐项副署；`provenance` 字段完整；E2E-02/03 A/A2 双源绿；A2 文件无 is_regenerable 守护；冲突项有三方证据归因记录入 findings。

**rev8 专项**：3.1.6 真值（A2）与 scanner 实得一致或冲突已裁决；`_strings` 触顶在 facts.errors/scope 可见（never silent）；sensitive_keys 新清单经作者化产生（非 scanner 作者代拟）；账本影响=零或逐条拍板。

**治理终态（M5 四指标）**：见 §1——四指标全绿才可宣布「闭环已合」；在此之前一切「全绿」表述必须限定为回归保证，不得表述为正确性背书。
