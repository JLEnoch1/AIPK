# A2 冲突登记册 —— 浙里报 3.0.3 真值（已副署）× scanner @2.1.5 实得

> 依据：`_truth-authoring-protocol.md` §2（三分证据归因：APK 字节 / 独立工具输出 / pack 判据文本）。
> 真值 = `tests/fixtures/baseline-ground-truth-A2.json`（副署记录：`docs/test-plan-a2-authoring.md` 附录 A，独立确认）。
> **冲突处置 = 修 scanner，不改夹具**（守则 §2：真值来源独立 → 默认修 scanner）。
> 实得来源：容器 `/data/baselines/baseline-20260923100933-84862b/matrix.json`（code_version 2.1.5 / pack rev7；样本 sha256 `cc3733ec…` 先行校验吻合）。取证链：证据包 GAP-1~9e（N1~N26）。

## 冲突面（3 ⚡）+ 覆盖缺口（1 ⏳）

| 项 | 真值 | 实得 | hits | 三分证据归因 | 处置 |
|---|---|---|---|---|---|
| **3.1.1 应用完整性** | 风险 | **安全** | 71 | 判据文本：pack `detectors.apis` 宽清单（getPackageInfo/MessageDigest/ZipFile/PathClassLoader 任一触碰即计防护）× APK 字节：命中全为鉴权/plumbing 形态（N16：sharesdk 转发、baidu AK 鉴权、R8 androidx 桥），无「自校验比对」形态 → **判据缺形态区分**（scanner 过宽 = hit_is_safe 致死方向） | rev8：窄读形态过滤（D-A2-6） |
| **3.1.2 签名自校验** | 风险 | **安全** | 27 | 同上：apis 清单含 `PackageInfo.signatures`/`getPackageInfo`，鉴权形态全命中；真值窄读=「检测对方可信」≠「检测自己被魔改」 | rev8：与 3.1.1 同车 |
| **3.1.6 Native 反调试** | **安全** | 风险 | 0 | APK 字节：`strstr(栈缓冲,"frida")` 检测例程实锤（N26 指令级 xref，百度 mshield libtiny_magic.so）× 判据文本：`detectors.strings` **无 frida 族** × 提取缺陷：`_strings(limit=20000)` 截断（TracerPid@39,957，N3/N13）且 TracerPid 意图信号本身被证伪（D-A2-2：报告标签形态）→ **三重缺陷叠加**（scanner 过严 = 漏认真防护） | rev8：frida 族入判据（带词边界）+ 截断诚实化 + 「串命中→代码路径判定」同车（D-A2-5 已确认） |
| ⏳ 3.2.3 SP 敏感键 | 安全 | 未检测 | 0 | **非真值冲突**：web 提交无 `ampkit scan` 缓存 → jadx_semgrep failed 拦负面关闭（诚实降级，§6.1 正确方向）。E2E A2 红线跑带 scan 缓存前置后预期关闭为安全（方向待实测，计划 R2） | E2E 前置 scan 缓存；产品侧 = B6/E1 挂账（自动补扫或文档明示）。**【rev8 追记 2026-09-24】**本行被 W-1 重拍板超越：R5 复合键（device 族，子项1 拍板入）在本样本产生 15 文件合取命中（11 为三方 SDK 真 const-string 写入）→ 正面命中 smali 单面即定案（§6.7），**不再依赖 scan 缓存前置**；A2 夹具 3.2.3 expected 安全→**风险**（副署重开 v1.1，附录 A 重开记录 + `2026-09-24-r5-sensitive-keys-authoring.md` §5）；白名单扩为 {3.1.1,3.1.2,3.1.6,3.2.3} |

## 一致面（11 ✅ + 1 open 合法）

3.1.3 风险(wit) · 3.1.4 安全(20) · 3.1.5 风险(wit) · 3.1.8 安全(86) · 3.1.9 安全(66) · 3.3.2 风险(44) · 3.5.4 风险(2) · 3.5.5 风险(2) · 3.7.2 安全(wit) · 3.7.4 风险(74) · 3.7.1 open≡未检测（缺口声明含 rev6 字样，合法方向）。
五档实得 18/11/1/1/6 与 HANDOFF §3 对账值吻合（matrix 自身一致性 ✓）。

## rev8 范围冻结输入（源自本册，写 rev8 测试计划时引用）

1. **3.1.6 判据改造**：`detectors.strings` 增 frida 族（frida / frida-server / frida-agent / frida-gadget / gum-js-loop / linjector / re.frida.server，**词边界+排除表**——`blackfriday` 教训 N18，`evidence-grep-hygiene` Skill 铁律2）；TracerPid 意图信号改造（`TracerPid:` 报告标签形态排除，或绑定代码路径判定）；`elf.py::_strings` 截断诚实化（触顶落 errors/truncated，评估 gate A 传导）。**三件同车（D-A2-5 用户已确认），纯提取修复禁止。**
2. **3.1.1/3.1.2 窄读形态过滤**：自校验比对形态（Signature 摘要+硬编码常量邻近 / checkSign·verifyApk·tamper 关键词 / 完整性 SDK 类名）计入；平台鉴权转发形态（toCharsString 外送 / AK 鉴权 hashCode）排除。设计难点=静态形态判别，红绿基线先行。
3. **E2E-02'/03' 双源扩展**：本册 = 断言期望值来源；A2 解析链（`AMPKIT_BASELINE_TRUTH_APK_A2` env + sha pin）与 A 互不复用；3.1.6/3.1.1/3.1.2 修复前 A2 账本 diff 预期红 → **E2E 扩展与判据修复必须同 commit 落**（CI 常绿约束）。
4. **非零变化预告（对账白名单候选）**：3.1.1/3.1.2 安全→风险、3.1.6 风险→安全（**两样本同判据联动**）。⚠️ gpcclient 侧 libtiny_magic.so 与浙里报**不同 sha**（N21）——frida 串存在已证（GAP-8.2）但路径确证未跑，**rev8 验证时必须补跑 GAP-9 同脚本**再信 gpcclient 3.1.6 翻档；3.1.1/3.1.2 翻档同理需 gpcclient 侧形态抽查。A 账本无此三项条目 → A 路径红线不受阻，但 W2R 对账 diff 白名单须含 {3.1.1, 3.1.2, 3.1.6}。
5. **3.2.3 E2E 口径**：diff 断言区分「真值冲突」与「覆盖缺口」（expected=安全 实得=未检测 → 指向 B6/E1 挂账文案，不指向修 scanner）。

## 方法论备注

- 本册是 A2 车与 rev8 车之间的**唯一范围契约**：rev8 测试计划的红绿基线逐条对本册负责；范围外的判据变动 = 需求变更需重拍板。
- 冲突双向性是本册最有价值的形态：scanner 在 3.1.1/3.1.2 过宽（假安全方向）、在 3.1.6 过严（漏认真防护）——**同一「存在性宽判据」在两个方向同时出错**，佐证 D-A2-1 学说（判据需要的是「检测形态」语义而非命中计数）。
