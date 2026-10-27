# 测试计划 —— A2 作者化闭环车（Phase 3 第一车）

> 状态：**v1.0 已冻结（2026-09-23，副署记录=附录 A）；v1.1 副署重开（2026-09-24，仅 3.2.3 expected 安全→风险，见附录 A 重开记录）**
> 依据：`docs/findings/_truth-authoring-protocol.md`（守则）· `docs/findings/2026-09-22-a2-authoring-worksheet-zhelibao.md`（工作单）· `docs/findings/2026-09-23-a2-evidence-zhelibao.md`（证据包）· HANDOFF §10.1/§12（验收标准）
> 纪律：本计划先于任何实现代码冻结（§4 决策 4）。**expected 值不在本计划内**——值只来自副署记录（附录 A 引用），本计划冻结的是**判据结构、守护与红绿基线**。放宽任何一条 = 需求变更，需重拍板。

## 0. 范围

**In**：A2 真值夹具生成与守护 · E2E-02/03 扩 A/A2 双源 · 冲突裁决记录入 findings · 证据包补缺（GAP-1~5）入库。
**Out（明确不做）**：不改任何 detector/surface/matrix 代码 · 不动 baseline-pack.json（rev7 不变，EXPECTED_PACK_REVISION=7 不变）· 不修 `elf.py::_strings` 截断（rev8 车，顺序纪律：先真值后提取，HANDOFF §4 决策 6）· 不做 B2/B6/Phase 1 C 地板（挂账队列独立车）。

## 1. 产物清单

| 产物 | 路径 | 性质 |
|---|---|---|
| A2 真值夹具 | `tests/fixtures/baseline-ground-truth-A2.json` | **手写入库**（非生成物；红线：不配 is_regenerable） |
| 副署记录 | 本计划附录 A（或独立 findings 文档，二选一，冻结时定） | 15 项 expected + 证据引文 + 9 项 hit_is_safe 副署（8 裁决 + 3.2.2 豁免确认）+ 政策判定点 P1~P3 裁决原文 |
| 证据包补缺 | `docs/findings/2026-09-23-a2-evidence-zhelibao.md` 追加「补缺输出」节（GAP-1~5 原始输出，操作员注记与原始输出分离） | 审计记录 |
| 冲突裁决记录 | `docs/findings/`（如出现 expected ≠ scanner 实得） | 守则 §2 三分证据归因 |
| E2E 扩展 | `tests/test_baseline_e2e.py`（A2 解析链 + 双源参数化）· 新守护测试文件 | 代码 |

## 2. A2 夹具 schema（冻结）

同 A schema（`baseline-fixture-a/v1` 结构），差异点**逐条枚举**：

```jsonc
{
  "schema": "baseline-fixture-a2/v1",          // 新 schema 名，不与 A 混用
  "generated_from": null,                       // ⚠️ 手写，无 pack 生成链（A 是 generated_from.pack_id）
  "provenance": {                               // 新增必填块（HANDOFF §12 A2 专项）
    "author": "<用户副署标识>",
    "contamination": "full",                    // 起草人污染级（工作单申报）
    "countersigned": ["3.1.1", "...", "3.2.2-exemption"],  // 9 项 hit_is_safe 逐项（8 记录 + 1 豁免）
    "evidence_pack": "docs/findings/2026-09-23-a2-evidence-zhelibao.md",
    "worksheet": "docs/findings/2026-09-22-a2-authoring-worksheet-zhelibao.md",
    "policy_rulings": {"P1": "...", "P2": "...", "P3": "..."}   // 政策判定点裁决原文引用
  },
  "primary_sample": {
    "package": "cn.gov.zcy.reimburse.client",
    "versionName": "3.0.3",
    "sha256": "cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a",
    "size_bytes": 99571088
  },
  "entries": [ /* kind ∈ {verdict, open, negative_assertion, methodology_reference}；
                   expected 值域封闭：verdict→{安全,风险,不适用}；open→未定；
                   每条 apk_sha256 == primary_sample.sha256；证据引文必填 */ ]
}
```

**结构不变式**（守护断言，全部先红后绿）：
- S1：`schema == "baseline-fixture-a2/v1"`；`generated_from` 为 null（**手写红线**——出现 pack 生成链即红）
- S2：`provenance` 五字段齐（author/contamination/countersigned/evidence_pack/worksheet）；`contamination == "full"`；`countersigned` 长度 = 9（8 记录项 + `"3.2.2-exemption"`）
- S3：entries 每条 `item` ∈ pack 37 记录 ID 集合；`kind`/`expected` 值域封闭；`evidence_ref` 非空；`apk_sha256` 恒等 primary_sample
- S4：文件字节 sha256 pin 入测试常量（同 E2E-09 golden / 夹具 B1 同型守护）——**手写字节防篡改**；改一个字节 → 红，红文案指向「真值变更须走副署流程 + 更新 pin」

## 3. E2E-02/03 双源扩展（冻结设计）

- **A2 样本解析链**（镜像 `_resolve_truth_apk`）：`AMPKIT_BASELINE_TRUTH_APK_A2` env → `~/.cache/aipk-verify/zhelibao-3.0.3/*.apk` glob → sha256 比对 pin → 不符/不在 = allowed-skip（skip 理由带样本名，不静默）。**A 与 A2 解析互不复用**（两 env、两缓存目录、两 sha pin）。
- **扫描缓存独立**：A2 的 `truth_scan_cache` 用 A2 样本独立跑 `scan_apk`（E1 前置）——3.2.3 负面关闭依赖 jadx_semgrep success，无缓存则 A2 侧 3.2.3 预期落「未检测」（诚实降级），**diff 判据须按副署记录的 expected 与档位口径写**（若 expected=安全 而实得=未检测：属覆盖缺口非真值冲突，断言文案须区分这两种失败，指向 B6/E1 挂账而不是「修 scanner」）。
- **`diff_ledger` 复用**：纯函数不改语义，A2 entries 直接喂入；新增 A2 版 E2E-02（账本 diff）+ E2E-03'（A2 专项断言集，内容 = 副署记录中政策裁决的可执行化，例如 P2 裁「不算防护」→ 断言 3.1.6 result=风险 且 absence_witness/缺口声明合规）。
- **双源常绿规则**（沿用 B1 兜底模式）：A 人工红线优先，A2 独立 skip-gate；**两者都 skip 时 CI 必须有 B1 兜底绿**（现有机制不动）。
- **冲突处置钩子**：A2 diff 失败 → 断言消息引用守则 §2（三分证据归因），**禁止**直接改夹具或直接改 detector——失败即停，裁决记录入 findings 后才允许下一步。

## 4. 守护清单与红绿基线（先红后绿，红必须源于缺陷/缺失而非测试写错）

| 守护 | 断言 | 修复前预期（红基线） | 转绿条件 |
|---|---|---|---|
| G-A2-1 schema | S1~S3 | 🔴 夹具文件不存在 | 夹具入库 |
| G-A2-2 sha pin | S4 | 🔴 同上 | 夹具入库 + pin 一致 |
| G-A2-3 手写红线 | `generated_from is null` 且 `ground_truth.py` 无任何 A2 构建函数（AST/grep 断言 `build_fixture_a2` 不存在） | 🔴 文件不存在时按缺失红 | 夹具入库 |
| G-A2-4 双源隔离 | A/A2 解析链常量不交叉（env 名、缓存目录、sha pin 三处互异） | 🟢 结构断言可先行绿（对测试代码自身） | — |
| G-A2-5 E2E-02' | A2 账本 diff 全过 | ⏭️ skip-gated（本机无样本时 allowed-skip） | 红线机/容器实跑绿 |
| G-A2-6 E2E-03' | A2 专项断言（政策裁决可执行化） | ⏭️ 同上 | 同上 |

**红线跑验收**：容器或红线机（有浙里报样本 + ANDROID_HOME）实跑 E2E-02'/03' **不许 skip**，全绿后才算 A2 闭环；skip 状态的「全绿」只表述为回归保证（HANDOFF §12 治理终态条款）。

## 5. 全车验收（对齐 HANDOFF §12「每车通用」+「A2 专项」）

1. 本计划冻结（副署记录落定 → v1.0，附录 A 填实）
2. 守护红绿基线逐条吻合上表（红必须来自「夹具缺失」而非断言写错——用空夹具/畸形夹具反证 G-A2-1~3 会红）
3. 全量 pytest 0 failed；pr_gate 全 5 段（[5] C3 来源断言对 A2 新测试文件同样生效：**测试代码不得把包名/样本 stem 写进 verdict 逻辑**——A2 断言引用 record_id 与 expected 值合法，引用 `zhelibao`/`reimburse` 字面量做 verdict 分支不合法）
4. E2E-09 golden 字节一致（漏洞轨不受触碰的字节级证明）
5. A2 专项五条：15 项 expected 全填+证据引文 ✅ 9 项副署 ✅ provenance 完整 ✅ 双源绿 ✅ 无 is_regenerable ✅（G-A2-3 负断言形式）
6. 冲突项（如有）三分证据归因记录入 findings
7. 版本号递增（2.1.6，part1 字节变化必换号）+ 包内自检 + 部署 sha 比对 + deploy-verify A1~A6 + **双样本对账**（期望值 = 副署记录重新导出，不拿 HANDOFF §3 旧数硬套）+ CLAUDE.md/memory/runbook/deploy-verify 四处联动 + commit 分账（夹具+守护 / E2E 扩展 / 发布 分开）

## 6. 风险与开放点（冻结前须关闭）

- **R1 冲突候选 #1（3.1.6）**：P2 裁「算防护」→ expected=安全 ≠ scanner 实得（风险）→ 2.1.4 判据重开，且 `_strings` 截断修复从 rev8「诚实化」升级为「判据修复」——本车范围会膨胀，须重新拍板拆车。
- **R2 3.2.3 覆盖缺口**：expected=安全 时 A2 红线跑必须先建 scan 缓存，否则实得=未检测（合法降级但 diff 红）——G-A2-5 的前置步骤写入红线 runbook。
- **R3 混淆类归属（fq2/gq2/iq2/kq2、aw4、a74、fq）**：GAP-2 原始输出取回后作者判读；判不出 → 按 U5 同型走 negative_assertion（未验项，不得默认判安全），**不许**硬裁。
- **R4 本机样本可得性**：E2E A2 红线跑需浙里报 APK（99.5MB，不入库）。容器有（`/data/uploads/baseline-20260922144053-c9a7f6.apk`）；本机待确认（Downloads/缓存目录）。红线跑放容器或先取回样本。
- **R5 Agent 通道**：上一会话持续 403（HANDOFF §3），本会话分类器间歇不可用——小队模式降级为单线程内联，工期估算按单线程。

## 7. 拍板记录（2026-09-23 副署材料交换期，用户裁决；随到随录，冻结时并入附录 A）

- **D-A2-1（3.1.x 静态语义学说）**：防护类真值 = 找「**检测标识**」（反 frida/反调试器/反注入类检测代码标记）。**有一个就是有，都没有就是都没有（非对称：正面命中一面即可，负面须全面成功）**。**归属不是判据维度**——「看第三方」方向性错误。裸 API 触碰（崩溃库 ptrace，2.1.4 已排除）与平台鉴权用途（sharesdk/baidu 签名转发）不是检测标识。
  - 推导（待逐项副署确认）：3.1.4/3.1.8/3.1.9 草案 **风险→安全**（isDebuggerConnected / goldfish-ranchu / su-path 检测标识存在）；3.1.1/3.1.2 待形态拍板（baidu SignUtils「verify」/WXAPI checkSignature 等**平台鉴权 verify 形态**算不算检测标识——宽读=安全、自保护语义窄读=风险）；3.1.6 悬于 GAP-8（libtiny_magic frida 串上下文）。
- **D-A2-2（TracerPid 裁决）**：NIM SDK 的 `TracerPid:`（带冒号）= aws-c-common **崩溃报告输出标签**（N9 上下文实锤），非检测标识——原 P2「监控 SDK 诊断性 TracerPid 算不算防护」问题形状立错。**2.1.4「TracerPid 裸串=意图信号」判据被双样本字节证伪**（gpcclient 同库、同位次 39,957——截断修复后两样本都会翻「安全」）。
- **D-A2-3（默安分层处置）**：①审计纠偏保留=事实源（3.5.4 NSC 假安全、3.7.5 方法失效、**3.1.1 证据伪影〔全本解析新发现：「重打包安装失败」=系统签名校验，与其 3.1.2「重签名正常运行」自相矛盾〕**）②动态分析判定不入账（3.1.2/4/6/7/8/9、3.2.1、3.5.7、3.6.x、3.7.1——只抽方法论原则，不预设单项结论）③确认正确升格事实源（3.3.2/3.5.5 方向成立、3.5.6 碰巧同向、3.3.1 caliber 内成立、3.1.3/3.1.5/3.7.2/3.7.6/3.4.x 判对）④**原则抽取、禁止判定硬编码**。已落：守则 §1 分层条款 + memory `gpcclient-4801-verified-findings` 重写。
- **D-A2-4（A/B/C 方法论框架，OWASP MASTG 0x04c 背书的外部队研，用户转发采纳）**：A「枚举+动态绕过」=有效性评估——**域外**（DEC-013/020），留作动态轨启用时的验收门；B「判据区分度」=rev8 扫描器工程；C「人+静态确认命中是否真防护（活体/意图/非诊断/非死码）」=GAP 取证。**string/artifact 命中不是强证据**（MASVS-RESILIENCE：缺失不构成漏洞→坐实 hit_is_safe 口径；设备含安全/开发/监控工具时假阳性→B3/Friday 噪音与 N9 的法理依据）；**区分键=代码路径**（防御型 fork+ptrace+自杀 vs 崩溃回溯诊断），不是字符串位次——位次 39,957 是红鲱鱼，只作截断机制证据。
- **D-A2-5（rev8 形态钉死，✅ 2026-09-23 用户确认生效）**：③ `_strings` 截断诚实化必须与「串命中→**代码路径判定**」**同车**（提取+路径判定两段绑定），纯提取修复禁止——否则诊断性 TracerPid 可见后 3.1.6 翻**活体假安全**。①判据改造方向随 D-A2-2：意图信号从「TracerPid 裸串」改为「防御路径确认的检测标识」（反 frida 族/调试器进程名/PTRACE_TRACEME 自占）。pack `detectors.strings` 缺 frida 族标记 = 判据文本落后于项目语义，rev8 补（**pattern 必须带词边界/排除表设计**，N18 blackfriday 教训）。
- **D-A2-6（🔴1/🔴3 裁决，2026-09-23）**：① **3.1.6 真值 = 先 GAP-9 路径确证再裁**（字符串 vaddr 反汇编 xref：被扫描/比较例程引用=检测实锤→安全；孤立数据=弱信号→风险）——用户采纳操作员推荐，「形态提示」升「路径确证」，C 路径本意。② **3.1.1/3.1.2 = 窄读（自保护语义）**：平台鉴权 verify 形态（baidu SignUtils AK 鉴权 / WXAPI checkSignature 验微信真伪 / nq2·r65 SDK 鉴权转发）检测的是「对方是否可信」不是「自己是否被魔改」，**不算检测标识** → 两项 expected=风险（与草案一致，GAP-7 形态之争关闭）。
- **小队模式两约束（若多读者启用）**：每读者**独立拉一手字节**（不共享摘要复述，对应守则独立性+C3）；GAP 产出=**取证含义**（操作员注记 N12+），裁决列留白待作者副署。顺序：先取证含义，再谈 P1/P2/P3 形状，不倒置。
- **GAP-6/7 自查教训**：case-insensitive `frida` 命中 `Friday`（几十处假命中，明细区被刷屏致 F2 丢失）——B3 同款子串坑第二次踩；再次确认「全局结论只能由改造前后全量 diff 产生」，GAP-8 大小写敏感重扫。
- **D-A2-7（3.1.6 证据闭合，GAP-9d/9e）**：frida 串唯一代码 xref = `strstr(栈行缓冲, "frida")`，位于装载 `daemonsu`/`--daemon`/odex 路径/`-1:jdwp:*java` 的同一检测例程簇（39 xref）——**被扫描例程引用 = 检测实锤**（🔴1 预设定判定语义触发）→ 3.1.6 expected = **安全**（待正式副署）。PLT 映射初版错位已撤回更正（N25，槽位字节核验实锤 32B resolver 头）。**scanner 冲突入账 rev8**：现值=风险（hits=0）≠ 真值安全 → 守则 §2「真值独立确认 → 修 scanner 不修夹具」：frida 族入判据（带词边界）+ 截断诚实化 + 路径判定同车（D-A2-5）。覆盖申报：分析针对浙里报副本；gpcclient 副本同串不同 sha，rev8 判据验证时补跑同脚本。
- **P3（测试渠道语义）**：仍留白待裁（open / 风险）。

## 附录 A：副署记录（v1.0 冻结，2026-09-23）

**副署人**：用户（zcy）。**起草人/操作员污染级**：full（已申报）。**作者裁决前已审阅材料**：默安报告全本（操作员摘录，按 D-A2-3 分层——判定值不入 expected，仅 note 对照）+ 证据包 GAP-1~9e（N1~N26）。**副署方式**：会话内逐项裁决（学说拍板 D-A2-1/2/6 + 终版表单「全部确认」+ P3 单独选定），本附录为固化载体。

### 政策裁决原文

- **P1（=D-A2-1 学说 + D-A2-6 窄读）**：3.1.x 防护类静态真值 = 找「检测标识」（反 frida/反调试器/反注入类**检测代码**标记）。**有一个就是有，都没有就是都没有（非对称）**。**归属不是判据维度**——「看第三方」方向性错误。裸 API 触碰（崩溃库 ptrace）与平台鉴权 verify 形态（检测「对方是否可信」而非「自己是否被魔改」：sharesdk 转发/baidu SignUtils AK 鉴权/WXAPI checkSignature/nq2·r65）**不是**检测标识。
- **P2（=D-A2-2 + D-A2-7）**：「3.1.6 和 TracerPid 有毛关系——3.1.6 是去看有没有反 frida 这类标识」。NIM SDK `TracerPid:`（带冒号）=崩溃报告输出标签，非检测标识；libtiny_magic.so（百度 mshield）`strstr(栈缓冲,"frida")` 扫描例程（N26 指令级实锤）=检测标识 → **3.1.6=安全**。
- **P3（选定裁决）**：**风险（按生产包标准）**——测试渠道包亦按生产包标准执行判据，渠道自称不豁免；**后续所有非生产渠道样本同此口径**。

### 15 项 expected 与副署（9 项 hit_is_safe 逐项 ✓）

| # | 项 | expected | hit_is_safe 副署 | 证据引文（证据包指针） |
|---|---|---|---|---|
| 1 | 3.1.6 Native 反调试 | **安全**（⚡冲突项→rev8） | ✓ | N26：`strstr(buf,"frida")`@0xac4c，同例程装载 daemonsu/--daemon/jdwp 格式串；N17 归属=百度 mshield |
| 2 | 3.1.1 应用完整性 | **风险** | ✓ | ITEM 2：一方 MessageDigest=0；N16 窄读：鉴权转发非自校验；默安「安全」=证据伪影（D-A2-3①，不翻案） |
| 3 | 3.1.2 签名自校验 | **风险**+注记 | ✓ | N8：fq2 族=R8 androidx 桥；N16：SignUtils/WXAPI/nq2/r65=鉴权形态；注记：nq2→Dart 侧用途未定，不得据此翻安全 |
| 4 | 3.1.3 DEX 加密 | **风险** | ✓ | N6：root dex×6 全合法 + A3AEECD8=OAID 非壳 + lib 无壳厂商特征 |
| 5 | 3.1.4 DEX 反调试 | **安全** | ✓ | GAP-4/N10：isDebuggerConnected 检测标识存在（mshield 带日志形态/beizi/sentry）；D-A2-1 归属非判据 |
| 6 | 3.1.5 Native 加固 | **风险** | ✓ | ITEM 6：libapp.so 41MB 符号 9/_kDart 5=未混淆 |
| 7 | 3.1.8 模拟器检测 | **安全** | ✓ | GAP-4/N8：goldfish/ranchu/Genymotion 检测串（beizi/umeng/fq=sentry） |
| 8 | 3.1.9 Root 检测 | **安全** | ✓ | GAP-4/N20/N23：多层检测（mshield native su 路径表+s35 完整检测类+cntrust/icinfo/umeng/beizi）；注记：s35/ry4 归属与深层可达性未定（一跳已证），never silent |
| 9 | 3.2.3 SP 敏感键 | **安全** | — | N2：phoneModel/network_cookie_monitor 均子串假阳性，无真敏感键；E2E 前置=scan 缓存（R2） |
| 10 | 3.5.4 明文 HTTP | **风险** | — | N7：res/4u.xml `cleartextTrafficPermitted=true` + manifest `usesCleartextTraffic=true`；默安「安全」=①类确认实错（双样本字节证伪） |
| 11 | 3.5.5 SSL proceed | **风险** | — | N11：ZcyWebView$a 活代码（ZcyWebViewFragment 引用，非孤立环）+ HXWebViewClient 三方活命中 |
| 12 | 3.7.2 备份开关 | **安全** | — | ITEM 12：allowBackup=false |
| 13 | 3.7.1 调试+敏感日志 | **open（未定）** | — | ITEM 13：debuggable/testOnly 未声明；rev6 三层判据未实现，恒保守 |
| 14 | 3.3.2 加密算法 | **风险**+负断言 | — | N4：真 DES 整值×4 三方活代码（baidu/aw4/huawei/BouncyCastle）；负断言：aw4/a74 混淆类归属未定、MD5 用途未读，不得默认判安全 |
| 15 | 3.7.4 测试信息 | **风险** | — | P3 裁决（生产包标准）；ITEM 15：vconsole×2 + runtimeConfig.json + label「浙里报测试」 |

**3.2.2 豁免**：✓ 确认（期3 门控不产 verdict，A2 不设条目；理由在工作单「已知局限」）。

### 账本计数（夹具 ledger_counts，G-A2-1 自洽断言）

15 记录 / **16 条** = verdict 14 + open 1（3.7.1）+ negative_assertion 1（3.3.2 U5 同型）。

### D-A2-8（落地顺序，v1.0 冻结时定）

**两段落地保 CI 常绿**：**A2 车（分支级，不单独部署）**= 夹具 + G-A2-1~4 守护 + 冲突登记册（`docs/findings/2026-09-24-a2-conflict-register.md`，**已建成**：3 ⚡ 冲突〔3.1.1/3.1.2 过宽假安全向 + 3.1.6 过严漏真防护〕+ 1 ⏳ 覆盖缺口〔3.2.3 无缓存〕+ 11 ✅ 一致；rev8 范围冻结输入五条）；**rev8 车（2.1.6 部署）**= scanner 修复（3.1.6 frida 族判据+词边界+截断诚实化+路径判定；3.1.1/3.1.2 窄读形态过滤——精确范围以冲突登记册实得为准）+ E2E-02'/03' 双源扩展 + 双样本对账。A2 专项验收「双源绿」在 rev8 车收口（守则 §2 顺序正当：真值独立确认在先，修 scanner 在后，夹具不动）。

### 状态

**v1.0 已冻结（2026-09-23）**——本附录即夹具 `provenance` 的裁决来源；改任何 expected = 重开副署流程 + 更新 G-A2-2 pin。

**v1.1 副署重开记录（2026-09-24，rev8 车）**：**3.2.3 expected 安全 → 风险**（15 项中仅此一条更新，其余 14 项不动）。

- **触发**：rev8 R5 复合键清单落地（45 条，JR/T 0171-2020 C2/C3 引用+作者裁决，词干×连接×后缀机械生成→人工裁剪→枚举固化）触发 W-1 申报条款（rev8 计划 §9：双样本 3.2.3 命中数变化 → 白名单重拍板）。
- **证据**（`docs/findings/2026-09-24-r5-sensitive-keys-authoring.md` §5；apktool 3.0.2 全量解码 + `analyze_tree` 真实机制，`matches_truncated=False`）：device 族键在本样本产生 **15 个文件级合取命中**——11 文件为三方 SDK **真 const-string 键写入**（umeng×6：oaid/device_id/serial；小米 push：device_id；agoo：deviceId；网易云信：device_id；cntrust：device_id；hisign：deviceId/device_id），4 文件 B 域标识符 ref（文件级合取 = `_absence` 判据明言「精度下限」）；safe_apis 全树 0 命中（无加密 SP 保护）。phone/mobile/imei/imsi/bankAccount/realName 族 0 合取——N1/N2 子串假阳出清结论**维持不变**（phoneModel/network_cookie_monitor 仍不命中）。**【caps 口径更正，同日追加】**15/11 = 解除 caps 的穷举核验视图；**生产 caps（per-literal=10/total=5000，smali 面既有行为）下存活合取 = 1 文件（GPCClientApp.smali，device_id ref × getSharedPreferences）**——verdict=风险在两口径下不变（翻档与白名单结论不受影响），生产报表欠报属既有 caps 行为、E2E-03' 断言已按生产口径校准（锁 §6.6 命中不被归属门吃掉，不锁 third_party 标签）。
- **裁决要旨**（用户，2026-09-24 会话内 W-1 重拍板 =「接受翻档，扩白名单」）：45 键全量入 pack；**清单不裁剪**——裁 device 族 = 按样本命中反向裁剪清单 = 单样本过拟合方向，与本车治理目标相悖，且 device_id/oaid/serial 正是子项1 拍板明示入的具体敏感标识；W2R 对账白名单 {3.1.1,3.1.2,3.1.6} → **{3.1.1,3.1.2,3.1.6,3.2.3}**；浙里报五档 18/11 → **19/10**（3.2.3 未检测→covered/风险：正面命中 smali 单面即定案，§6.7，不再依赖 scan 缓存前置）；§6.6 归属标注不过滤（三方命中指向 SDK 治理）。
- **与既裁决的关系**：rev7「安全」是 26 键判据下的正确后果（2.1.5 W2R 拍板在案，**非翻案**）；本重开 = 判据演进后的真值重判（真值是判据相对量——v1.0 冻结纪律「改 expected = 重开副署」正是为此场景设立）。原证据引文 N2 事实全部保留（rev7 判据层记录），rev8 证据叠加其上。
- **联动**：夹具 3.2.3 条目更新 + `provenance.countersign_reopens` 新增 + G-A2-2 pin 同 commit 更新（旧值 `86ddee4c…`，新值见 `tests/test_baseline_ground_truth_a2.py`）。
