# 2.1.6 测试计划：rev8 判据改造（三件同车 + 双向冲突）

**文档身份**：测试计划（写码前冻结；红则调试-修复循环；放宽=需求变更需重拍板）
**依据**：`docs/findings/2026-09-24-a2-conflict-register.md`（A2 车与 rev8 车之间的**唯一范围契约**）· A2 取证证据包 GAP-1~9e（N1~N26）· `_truth-authoring-protocol.md` §2 三分证据归因
**状态**：已冻结（2026-09-24）

> **范围铁律**：本计划红绿基线逐条对冲突登记册负责；范围外判据变动 = 需求变更需重拍板。冲突双向性是本车形态——scanner 在 3.1.1/3.1.2 **过宽**（假安全方向）、在 3.1.6 **过严**（漏认真防护），同一「存在性宽判据」两方向同时出错（D-A2-1）。

---

## 0. 变更定义

| 项 | 内容 | 落点 | 登记册条目 |
|---|---|---|---|
| **3.1.6 frida 族入判据** | `detectors.strings` 增 frida 族（frida / frida-server / frida-agent / frida-gadget / gum-js-loop / linjector / re.frida.server），**词边界 + 排除表**（`blackfriday` 教训 N18，`evidence-grep-hygiene` Skill 铁律2） | pack（判据变化 → rev8 版本号联动全链） | D-A2-5 / N26 |
| **3.1.6 TracerPid 标签形态排除** | `TracerPid:` 报告标签形态排除，**或**绑定代码路径判定——**两候选规则，红绿基线须先择一**（见 §1 R4） | pack / code（视择定规则） | D-A2-2 / N3·N13 |
| **3.1.6 `_strings` 截断诚实化** | `elf.py::_strings(limit=20000)` 触顶落 `errors`/`truncated`，不再静默截断；评估 gate A 传导（非零变化） | code | D-A2-5 / N3·N13 |
| **3.1.1/3.1.2 窄读形态过滤** | 自校验比对形态（Signature 摘要 + 硬编码常量邻近 / `checkSign·verifyApk·tamper` 关键词 / 完整性 SDK 类名）**计入**；平台鉴权转发形态（`toCharsString` 外送 / AK 鉴权 hashCode）**排除**。设计难度最高——静态形态判别 | code（+pack 若触及 criteria 文本，同 rev8） | D-A2-6 |
| **sensitive_keys 复合形态** | `phone_number`/`phoneNumber` 等复合键（裸词 `\b` 后不再兜住，2.1.5 召回缺口）补全；**清单内容 = 判据 = A2 作者化产物**（不经被测 scanner，守则 §2） | pack | rev8 队列③ |
| **E2E-02'/03' 双源扩展** | A2 解析链（`AMPKIT_BASELINE_TRUTH_APK_A2` env + sha pin）与 A 互不复用；**与判据修复同 commit 落**（CI 常绿约束） | test | 登记册 §3 |
| 不改 | 漏洞轨（`is_security` 过滤不动）；3.2.3 E2E 口径（覆盖缺口 ≠ 真值冲突，指向 B6/E1 挂账）；dart_surface 匹配语义（挂账） | — | — |
| 权衡记录 | 纯提取修复**禁止**——「串命中→代码路径判定」须与 frida 族入判据、截断诚实化**同 commit**（D-A2-5 用户已确认）；TracerPid 的「标签排除 vs 路径绑定」择一后也入同车。**frida 族耦合**：`detectors.py:272` 门禁滤 pack literals→ANTI_DEBUG_INTENT，故 frida 族须**同时**入 pack detectors.strings **和** `detectors.py:350 ANTI_DEBUG_INTENT`，单动 pack 无效（R2 红基线实证） | — | D-A2-5 |

## 1. 守护测试（先写先跑，红绿基线存档）

> 顺序铁律：**R1（3.1.1/3.1.2 形态过滤）为全车第一道门**，红绿基线最先冻、最先跑；其露出设计问题可早发现、早解耦 3.1.6 单独发，避免到 release 才卡死整条 2.1.6。

| ID | 用例 | 断言 | 修复前预期 |
|---|---|---|---|
| **R1** | `test_311_312_form_filter_self_check_vs_auth_forward` | 合成形态：自校验（`Signature` 摘要 + 邻近硬编码常量 / `checkSign`/`verifyApkSign`/`tamper` 关键词 / `IntegritySDK` 类名）**计入**；鉴权转发（`toCharsString` 外送 / 百度 AK `hashCode` 鉴权 / `sharesdk` 转发）**排除** | **红**（全计入 = 过宽 = 安全假象，D-A2-6） |
| R1b | `test_311_312_no_over_count_after_filter`（不回归对照） | 现有夹具命中数下降但不归零；鉴权形态不再替 App 垫「有防护」 | 绿→保持绿 |
| **R2** | `test_316_frida_family_detected_with_word_boundary` | 合成 ELF/smali：`strstr(栈缓冲,"frida")` 检测例程 + `frida-server`/`gum-js-loop` 串 → 命中；`blackfriday`/`Friday`/`systrace` 排除表生效 | **红**（`detectors.strings` 无 frida 族 = 漏认真防护，N26） |
| R2b | `test_316_frida_exclusion_table_blackfriday` | `blackfriday`、日历/locale `Friday` 不命中（B3 同款子串防线，N18） | 绿→保持绿 |
| **R3** | `test_elf_strings_truncation_honest` | 合成 ELF：TracerPid@位次 > 20000 → 提取到或落 `errors`/`truncated`，**不静默丢** | **红**（`_strings(limit=20000)` 静默截断，N3·N13） |
| R3b | `test_elf_strings_gate_A_propagation` | 截断诚实化后 gate A 不误拦（评估传导，非零变化须实证） | 待实证 |
| **R4** | `test_316_tracerpid_discrimination`（**设计择一，红绿基线决定规则**） | 候选 A：`TracerPid:` 报告标签形态（状态串上下文）排除，防御调用形态（fork+ptrace+自杀路径）计入；候选 B：绑定代码路径判定（调用点 xref 在防御例程内才计）。**红绿基线须先择一规则再跑**——择一前 R4 不定色 | **红**（D-A2-2：标签形态未被排除 = 误计） |
| **R5** | `test_sensitive_keys_compound_forms` | `phone_number`/`phoneNumber`/`mobile_number` 等复合键命中；裸词 `phone`/`mobile`/`cookie` 不再兜住复合（2.1.5 召回缺口） | **红**（复合形态 FN，清单未作者化） |
| R5b | `test_sensitive_keys_list_author_sourced` | 清单内容经 A2 作者化产生（守则 §2 断言：不经被测 scanner），AST 无政采云系字面量（C3 来源断言） | 绿→保持绿 |

> R4 设计择一、R5 清单内容 = **需业务拍板**项（升用户）。

### 红绿基线存档（先红后绿纪律）

- **R1（2026-09-24 首跑，实现前）**：`3 failed, 2 passed` —— 红=R1-a（sharesdk 转发形态被计入）/R1-b（AK 鉴权形态被计入）/R1b（混合语料中鉴权文件出现在命中+无 notes）；绿=R1-c 自校验正对照/R1-d 完整性 SDK 正对照。**红全部源于过宽缺陷（断言消息即缺陷本体），非测试写错** ✓。用例落 `tests/test_baseline_matrix.py`（2.1.4 G0~G3 同文件同模式；字面量全部取自 pack 真实判据清单）。⚠️ 红基线用例**不单独 commit**（CI 常绿约束）——与实现同 commit 落。
- **R2/R3（2026-09-24 首跑，实现前）**：`2 failed / 1 passed / 1 skipped` —— 红=R2（frida 检测串 frida-server/gum-js-loop/frida-agent 未计防护：`ANTI_DEBUG_INTENT` 缺 frida 族→`_presence` :294 `intent=set(strings)&ANTI_DEBUG_INTENT` 为空→排除）/R3（TracerPid@20001 既未提取也未落 errors：`_strings(limit=20000)` 命中上限静默返回，byte-cap 才落 error、count-cap 无信号）；绿=R2b（`_compile_bounded(["frida"])` 的 `\bfrida\b` 已挡 blackfriday/Friday，regression guard）；skip=R3b（实证型，实现后以 A 路径红线 gate A 状态断言）。**红全部源于缺陷本体（断言消息即缺陷）** ✓。用例落 `tests/test_baseline_matrix.py`（R1 块之后）。⚠️ 红基线用例**不单独 commit**——与实现同 commit 落。
- **关键耦合（R2 实现须记）**：`detectors.py:272` `literals=[l for l in literals if l in ANTI_DEBUG_INTENT]`——frida 族入 pack detectors.strings 后仍被这行**门禁**滤掉，故 rev8 须**同时**动 pack detectors.strings **和** `detectors.py:350 ANTI_DEBUG_INTENT`，单动 pack 无效。
- **R4（2026-09-24 首跑，实现前）**：`2 failed / 2 passed`（另 2.1.4 G0~G3 旧守护 4/4 保持绿 = **B-lite 向后兼容实证**：G1 的 TracerPid+ptrace 共现条目在新规则下仍计入）——红=R4-a（NIM 形态：TracerPid 零防御符号被计防护=假安全向量）/R4-d（排除未落 notes）；绿=R4-b 防御共现正对照/R4-c PTRACE_TRACEME 独立正对照。**红源于缺陷本体** ✓。
- **拍板记录（2026-09-24，用户）**：**① R4 = 候选 B**，实现形态 = **库级防御上下文共现**（TracerPid 仅当同 .so 含 ptrace 系防御符号/串才计；串形态不作判别键；PTRACE_TRACEME 自占与 frida 族不受共现约束）。已知局限入账：库粒度代理——「同库既有崩溃 ptrace 又打印 TracerPid」第三形态会误计，指令级 xref（GAP-9d 工具链已沉淀）留作人工裁决增强。**② R5 = 来源 (a) JR/T 0171 引用 + 混合形态规则**（词干=JR/T 0171-2020 个人金融信息 C2/C3 类目对应键名词干 × 连接形态〔snake/camel/kebab〕× 后缀〔number/no/num/code/id〕生成复合键；排除表=设备属性/技术组件词缀〔phoneModel 类，N2 实锤〕；清单定稿须作者确认后入 pack，provenance 记「来源=JR/T 0171 类目引用，作者化方式=标准引用+作者批准」）。
- **R1 活体收紧（2026-09-24，E2E-02' A2 红线首跑实证，用户确认认证集）**：首跑 3.1.2=安全≠真值风险（唯一账本红；3.1.1/3.1.6/3.2.3 及其余 15 条全绿）——#7 初版形态过滤认证集过宽，**三条假认证通道**：① 通用名词认证：androidx `PackageInfoCompat.smali` 日志文案 `"SHA256 cert checking"` 的 `\bcert\b` A 域命中 + 同文件签名 API → plumbing 借名词复活假安全（=N8「fq2 族 R8 androidx 桥」非混淆孪生）；② B 域子串认证：`checkSign`⊂`checkSignature`（WXAPI 平台鉴权，P1 明文排除；N18/B3 同族）；③ 动词自我合取：anet `dispatch/b.smali` 的 `"checkSign"` 是 `ALog.e` 日志标签（网络响应验签=「检测对方可信」鉴权类，P1），零真签名 API 文件靠动词自身 string+ref 两侧凑合取。**收紧规则（对齐冻结 §11 契约「摘要/签名 API × checkSign·verifyApk·tamper 类关键词合取」，无新判据）**：pack 新键 `self_check_verbs`（checkSign/verifyApk/apkVerify/sign_check/tamper，两记录同集，用户确认；getSign=getter 排除）；认证 = protection（SDK 类名，无条件）∨（verb **A 域 string** 命中 ∧ **真 api 桶**同文件）；通用名词/动词 ref 命中一律不认证、只在已认证文件内计入。方向 = 更窄（假阴性=假风险保守，plan §7 入账）。守护 R1e（名词不认证）/R1f（ref 子串不认证）/R1g（动词自我合取禁止+notes）先红后绿；两真样本 3.1.1/3.1.2 全部 hits=0→风险（analyze_tree 真实机制实证，truncated=False）。
- R5：**裁决细规则（2026-09-24 用户闭环，#8 生成唯一依据）**：
  - **总原则（入表原则，N2 教训从排除表上提到源头）**：新加词干以**具体敏感标识**入，**不立裸泛词**——`device`/`account`/`userName` 裸词不入；`imei`/`oaid`/`imsi`/`serial`/`deviceId`/`bankAccount`/`realName` 入。
  - **子项1 设备标识类（JR/T 0171 C2 设备信息）= 入**：具体标识符 `imei/imsi/oaid/serial/deviceId/deviceToken` 入词干；bare `device` 不入（兜住 deviceModel/deviceInfo/deviceConfig 假阳）。排除表「设备属性后缀（Model/Brand/Type/OS/…）不产出」规则自洽放行 deviceId(device+Id)、挡住 deviceModel(device+Model)。与 N2 不冲突（N2 只判设备**型号**非敏感，未覆盖设备标识）。
  - **子项2 姓名**：`realName` **入**（真实姓名，C2 明确敏感）；`userName` **不入**（登录账号名歧义，裸词 flag 几乎所有 app = 噪音方向，损信号质量）；复合 `userName_*` 无意义，一并不入。
  - **子项3 基底**：现行 26 条**原样保留**（裸词 phone/cookie/token 继续服役 3.7.1 判据；3.2.3 侧 B3 `\b` 已防 phoneModel 类假阳）。R5 = 基底上**补复合键**（phone_number 等），非删裸词——与 2.1.5 召回缺口口径一致。
  - **Watch（不阻塞）**：`deviceName` 留在排除表——borderline（用户自设设备名可敏），作 key-name 启发式排除与 N2 一致，保持；将来 runtime 值判定层可降级处理。
  - **provenance 文案（入 pack notes / R5b 守护）**：来源 = JR/T 0171-2020 C2/C3 类目引用 + 作者裁决（设备标识/姓名子项 = 标准引用 + 作者批准），不经被测 scanner，AST 无政采云系字面量（C3 断言绿）。
  - 生成流程：词干表 × 连接（`_`/camel/`-`/直连）× 后缀（number/no/num/code/id/value/key）→ 候选 ~300 → 人工裁剪无意义组合 → **枚举清单固化入 pack**（运行时不生成）→ R5/R5b 红绿 + **W-1 回归断言（双样本 3.2.3 命中数不变，保 §5 白名单）**。
  - **W-1 执行结果与重拍板（2026-09-24，#8 实录）**：机械生成 638 候选 → 裁决 J1~J6 裁剪 → **45 新键**（+26 基底=71；作者化记录 `docs/findings/2026-09-24-r5-sensitive-keys-authoring.md`）。双样本实测（apktool 3.0.2 全量解码 + `analyze_tree` 真实机制，truncated=False）：**W-1 触发**——device 族键（子项1 拍板明示入）双样本各 **15 文件级合取命中**（旧键 0）：11 文件为三方 SDK 真 const-string 写入（umeng×6/小米 push/agoo/网易云信/cntrust/hisign 明文 SP 写 device_id/oaid/serial）+ 4 文件 B 域标识符 ref（文件级合取=判据明言精度下限）；safe_apis 双样本 0 命中。phone/mobile/imei/imsi/bankAccount/realName 族 **0 合取**。**用户重拍板=接受翻档扩白名单**：45 键全量入 pack（清单不裁剪——按样本命中反向裁剪=单样本过拟合方向）；**W2R 白名单 {3.1.1,3.1.2,3.1.6} → {3.1.1,3.1.2,3.1.6,3.2.3}**；gpcclient 3.2.3 安全→风险、浙里报 未检测→风险（五档 18/11→**19/10**，正面命中单面定案，不再依赖 scan 缓存前置）；**A2 夹具 3.2.3 expected 安全→风险 = 副署重开 v1.1**（附录 A 重开记录 + provenance.countersign_reopens + G-A2-2 pin 86ddee4c→30aaab72 同 commit）。

## 2. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-1 | 全量 pytest | 0 failed；A 账本 diff 15/15 不变（A 路径无此三项条目，不受阻） |
| IT-2 | pr_gate | 全 5 段绿；E2E-09 字节一致（漏洞轨零变化）；C3 来源断言（AST 扫判定路径无政采云系字面量）绿 |
| **E2E-02'/03'** | A2 双源红线（`AMPKIT_BASELINE_TRUTH_APK_A2` + sha pin，与 A 互不复用） | 修复前 A2 账本 diff 预期红（3.1.1/3.1.2 安全→风险、3.1.6 风险→安全）→ 修复后转绿；**与判据修复同 commit 落**（CI 常绿） |
| E2E-rev8-A | A 路径红线（本地 env-gated） | 账本 15/15；五档基线不动（A 账本无 3.1.1/3.1.2/3.1.6 条目） |
| E2E-rev8-W | 容器双样本（2.1.6 部署后） | gpcclient + 浙里报 diff 白名单**恰好** = {3.1.1, 3.1.2, 3.1.6, **3.2.3**}（W-1 重拍板 2026-09-24 扩容）；浙里报 3.1.6 风险→安全（frida 例程 N26 实锤）；3.1.1/3.1.2 安全→风险（形态过滤后鉴权转发排除）；**3.2.3 双样本→风险**（gpcclient 安全→风险、浙里报 未检测→风险，五档 18/11→19/10）；五档其余逐位一致 |

## 3. 执行协议（顺序）

1. **R1 红绿基线先行**（3.1.1/3.1.2 形态过滤，全车第一道门）→ 露设计问题即早解耦 3.1.6 单独发
2. R4 设计择一拍板（TracerPid 标签排除 vs 路径绑定）+ R5 清单作者化产生——**两件需业务拍板，升用户**
3. R2/R3 红绿基线（frida 族 + 截断诚实化，不依赖拍板，可同期冻）
4. 守护先写先跑（R1/R2/R3/R4/R5 必须红）→ 实现 → 循环至绿
5. **纯提取修复禁止**：frida 族入判据 + 截断诚实化 + 串命中→代码路径判定**同 commit**
6. E2E-02'/03' 双源扩展**与判据修复同 commit**（CI 常绿）
7. **GAP-9 补跑**（gpcclient 副本，同 GAP-8 脚本）= gpcclient 3.1.6 翻档**前置**（N21 不同 sha，frida 串存在已证 GAP-8.2 但路径确证未跑）；3.1.1/3.1.2 翻档同理需 gpcclient 侧形态抽查
8. 换号 2.1.6 → commit/push → pack rev8 全链联动（见 §4）→ 容器部署（runbook）→ deploy-verify @2.1.6/rev8 → E2E-rev8-W → CLAUDE.md/memory 回填

## 4. pack rev8 版本号联动全链（frida族入判据 + sensitive_keys 清单 = pack 判据变化）

`EXPECTED_PACK_REVISION=8`（`pack.py` 加载期握手）→ 夹具 A regen（diff 须可解释）→ deploy part5 重出（`pack.sh --fetch-tools && --all`）→ runbook → CLAUDE.md → memory。
3.1.1/3.1.2 形态过滤若触及 pack criteria 文本则同 rev8，否则纯 code（红绿基线 R1 决定落点）。

## 5. 非零变化预告（对账白名单）

3.1.1/3.1.2 安全→风险（两样本同判据联动）· 3.1.6 风险→安全（两样本联动，gpcclient 待 GAP-9）· **3.2.3 双样本→风险（W-1 重拍板 2026-09-24 追加：gpcclient 安全→风险、浙里报 未检测→风险，五档 18/11→19/10）** · W2R 对账 diff 白名单 = **{3.1.1, 3.1.2, 3.1.6, 3.2.3}**。
N21 申报：gpcclient libtiny_magic.so 与浙里报**不同 sha**——frida 串存在已证、路径确证待 GAP-9，**GAP-9 跑通前不信 gpcclient 3.1.6 翻档**。

## 6. §10.3 需求文档口径同步（**off-car，单独 trivial doc commit**）

§10.3 旧口径（「3 项实错(25%)」+ 一刀切禁止句）改写为分层条款引用——**不上 2.1.6 发布车**，保 release diff 白名单严格 = {3.1.1, 3.1.2, 3.1.6}。已授权（2026-09-24），随时可走，不阻塞 rev8。

## 7. 已知局限

- 3.1.1/3.1.2 静态形态判别是设计难点——红绿基线 R1 本身可能露出判据内容问题（如形态边界含糊），露出则按「需求变更需重拍板」升级，不在本车硬塞
- TracerPid R4 两候选规则择一前不定色；择一可能引入第三种形态歧义，须实证两样本后不留单点
- `_strings` 截断诚实化的 gate A 传导（R3b）为非零变化，须实证不误拦
- sensitive_keys 清单作者化（R5）在清单定稿前红绿基线为空壳，待 A2 作者产出后填
- dart_surface 匹配语义未核查（scope 外，挂账）
