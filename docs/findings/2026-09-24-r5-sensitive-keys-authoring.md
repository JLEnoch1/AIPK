# R5 sensitive_keys 复合键清单作者化记录（rev8 / 2.1.6）

> **文档身份**：A2 作者化产物（守则 `_truth-authoring-protocol.md` §2：清单内容 = 判据，不经被测 scanner）。
> **裁决依据（唯一）**：`docs/test-plan-2.1.6-rev8-criteria.md` §1 R5 裁决细规则（2026-09-24 用户闭环）。
> **来源引用**：JR/T 0171-2020《个人金融信息保护技术规范》C2/C3 类目（设备信息/身份标识/账户鉴权类键名词干）+ 作者批准。
> **落点**：`baseline-pack.json` 3.2.3 `detectors.sensitive_keys`（26 基底原样保留 + 45 复合键 = 71 条，枚举固化，运行时不生成）。

## 1. 污染申报

起草人（会话）已接触双样本取证证据（A2 证据包 N1~N26、B3 普查）。**清单选键不采用任何样本扫描输出**——词干与后缀全部来自计划 §1 R5 裁决细规则（用户拍板）× JR/T 0171 类目引用；样本扫描仅用于 **W-1 回归验证**（命中数变化申报，见 §5），属守护而非选键来源。污染级申报：full（A2 工作单同款口径）。

## 2. 生成流程（机械生成 → 人工裁剪）

- **词干表（10）**：phone / mobile / imei / imsi / oaid / serial / deviceId / deviceToken / bankAccount / realName
  （子项1：具体设备标识入；子项2：realName 入、userName 不入；总原则：device/account 裸泛词不入）
- **连接形态（4）**：`_`（snake）/ camel / `-`（kebab）/ 直连
- **后缀（7）**：number / no / num / code / id / value / key
- 机械候选：638（v1 全叉乘，含混合约定形态）→ 裁决 J1~J6 裁剪 → **45 新键**（+26 基底 = 71）。

## 3. 裁决表（人工裁剪，逐项依据）

| # | 裁决 | 依据 |
|---|---|---|
| J1 | 后缀语义裁剪：phone/mobile/serial/bankAccount × {number,no,num}；imei/imsi × {number,no}；**code/id/value/key 全族裁剪** | code 多义（phone_code=区号/验证码、bank_account_code=机构号歧义）；id 冗余（词干已含标识语义）；value/key 非常惯例存储后缀 |
| J2 | oaid 后缀全裁（仅裸词）；imei/imsi 的 num 裁 | OAID 全称已含 Identifier，后缀冗余且实见罕用；imei_num 非惯例（imeiNumber/imei_no 是自然形态） |
| J3 | deviceId/deviceToken/realName 词干已含后缀词 → 不再加后缀，仅词干形态变体 | deviceIdNumber 类无意义组合 |
| J4 | kebab 连接全族裁剪（242 候选） | SP 键命名惯例 snake/camel 为主；且含 `-` token 落**子串语义**（非纯标识符，`\b` 防线不成立）= 弱防护形态，N18 同轴考虑 |
| J5 | 直连小写仅 `realname` 保留；`bankaccount`/`deviceid`/`phonenumber` 类直连裁剪；**键内混合约定裁剪**（`bankAccount_no`/`bank_accountNo` 类，v1 生成器缺陷，v2 以一致约定规则重生成） | 直连小写多词形态实见罕用（realname 例外，实见形态）；混合约定非自然命名 |
| J6 | 总原则复核：裸泛词 device/account/userName/user_name 不入；deviceName 留排除表（watch）；前缀形态（user_phone/contact_phone）与点号形态（Flutter "user.phone"）不在生成规则内 → watch，未来准入需重拍板 | 计划 §1 R5 总原则 + 子项2 + Watch 段原文 |

## 4. 最终清单（45 新键）

- **phone 族（6）**：phone_number phoneNumber phone_no phoneNo phone_num phoneNum
- **mobile 族（6）**：mobile_number mobileNumber mobile_no mobileNo mobile_num mobileNum
- **imei 族（5）**：imei imei_number imeiNumber imei_no imeiNo
- **imsi 族（5）**：imsi imsi_number imsiNumber imsi_no imsiNo
- **oaid（1）**：oaid
- **serial 族（7）**：serial serial_number serialNumber serial_no serialNo serial_num serialNum
- **deviceId 族（2）**：deviceId device_id
- **deviceToken 族（2）**：deviceToken device_token
- **bankAccount 族（8）**：bankAccount bank_account bankAccountNo bank_account_no bankAccountNum bank_account_num bankAccountNumber bank_account_number
- **realName 族（3）**：realName real_name realname

**排除表（考虑过并拒绝，永不静默）**：deviceName（borderline，用户 watch 在案——用户自设设备名可敏，key-name 启发式排除与 N2 一致；runtime 值判定层将来可降级处理）；device/account/userName/user_name 裸词（J6）；phone_code/phoneCode 族（J1 多义）；kebab 全族（J4）；直连族除 realname（J5）；混合约定族（J5）；前缀/点号形态（J6 watch）。

**Provenance 文案（已同步 pack 3.2.3 notes）**：来源 = JR/T 0171-2020 C2/C3 类目引用 + 作者裁决（设备标识/姓名子项 = 标准引用 + 作者批准），不经被测 scanner，AST 无政采云系字面量（C3 断言绿）。

## 5. W-1 回归验证（双样本实测）与重拍板记录

**方法**：apktool 3.0.2 全量解码双样本（浙里报 51,058 smali / gpcclient 50,644 smali，`matches_truncated=False`），`analyze_tree` 真实机制（A 域 `\b` + B 域 ≥8 字符标识符子串——与产品路径同构，非字符串比对）跑 45 新键 ∪ risk_apis ∪ safe_apis，按 `_absence` 文件级合取口径比对。

> ⚠️ **caps 口径更正（2026-09-24 追加，如实申报）**：本节「15 文件/11 三方 SDK」是**解除生产 caps 的穷举核验视图**（`_Limits(max_total_matches=5e6, max_matches_per_literal=1e5)`），目的是枚举所有潜在合取以判 verdict 方向。**生产 caps = `_MAX_MATCHES_PER_LITERAL=10 / _MAX_TOTAL_MATCHES=5000`**（smali 面既有行为，非 rev8 引入）：`device_id` 有 129 处匹配但 per-literal 只留 rglob 序前 10 → 生产实际每样本 **1 个存活合取命中 = `GPCClientApp.smali`**（`smali/` 靠前存活；`smali_classes3+` 的 SDK 文件被 cap 截断）。**判决不受影响**：3.2.3 = 风险（≥1 合取 ∧ safe_apis=0）在两 caps 下都成立 → 翻档真实、白名单扩容有效、重拍板结论不变。生产报表只呈现 1 命中（欠报）= 报告完备性观察，属既有 caps 行为、非本车判据缺陷；E2E-03' 断言据此改锁 §6.6「命中未被归属门吃掉」（verdict=风险 即证）而非脆弱的 third_party 标签。**教训（入 Skill 候选）**：真值/回归核验必须用**生产 caps** 复算一遍判决，穷举 caps 只作证据枚举——两者结论一致才算实证（与 B3「全局结论只能由改造前后全量 diff 产生」同源）。

**结果（两样本同形态，同代码库家族；下表 = 穷举核验视图，生产 caps 见上更正）**：

| 口径 | 浙里报 A2 | gpcclient A |
|---|---|---|
| 旧键（26 基底）合取命中 | 0 | 0 |
| **新键合取命中** | **15 文件** | **15 文件（同一批）** |
| 其中 A 域 const-string 真键写入 | 11 文件 | 11 文件 |
| 其中仅 B 域标识符 ref | 4 文件 | 4 文件 |
| safe_apis 命中（加密 SP 保护） | 0 | 0 |

**11 个真写入文件归属全部为三方 SDK**：umeng commonsdk ×6（oaid/device_id/serial）、小米 push（device_id ×3 键）、agoo（deviceId）、网易云信 artemis（device_id）、cntrust securecore（device_id）、hisign LiveDetect（deviceId/device_id）——明文 SP 写设备标识，工信部通报常见形态。4 个 ref-only：GPCClientApp（一方，device_id 标识符 ref）、nimlib ×2（device_token）、umeng DeviceConfig（device_id）——文件级合取 = 判据文档明言的「精度下限」（`_absence` docstring），属判据既定容忍。phone/mobile/imei/imsi/bankAccount/realName 族双样本 **0 合取**（2.1.5 召回缺口在两样本无实锤 FN 的原判断维持）。

**🔴 W-1 触发 → 用户重拍板（2026-09-24，会话内裁决）**：**接受翻档，扩白名单**——
1. 45 键全量入 pack（不裁剪：裁 device 族 = 样本命中反向裁剪清单 = 单样本过拟合方向，与本车治理目标相悖；且 device_id/oaid/serial 正是子项1 拍板明示入的具体敏感标识）；
2. W2R 对账白名单 {3.1.1, 3.1.2, 3.1.6} → **{3.1.1, 3.1.2, 3.1.6, 3.2.3}**；
3. 非零变化：gpcclient 3.2.3 安全→风险（2.1.5 W2R 拍板的「安全」是 rev7 26 键判据下的正确后果，rev8 判据演进后按新判据重判）；浙里报 3.2.3 未检测→风险，五档 18/11 → **19/10**（正面命中 smali 单面即定案，§6.7）；
4. **A2 夹具 3.2.3 expected 安全→风险 = 副署重开**（夹具契约）：重开记录入 `docs/test-plan-a2-authoring.md` 附录 A；G-A2-2 pin 同 commit 更新；
5. §6.6 归属标注不过滤：15 个命中全部带 ownership 标注（三方 SDK 指向 SDK 治理，一方文件指向整改）。

## 6. 守护

- `test_sensitive_keys_compound_forms`（R5，红→绿：phone_number/phoneNumber/mobile_number 合取命中）
- `test_sensitive_keys_base_26_retained`（子项3 基底原样，绿→绿）
- `test_sensitive_keys_bare_generic_words_not_admitted`（总原则防回退，绿→绿）
- `test_sensitive_keys_list_author_sourced`（R5b：形态语法闭包 + 无单样本特征 + 词干×后缀语法 derive，绿→绿）
- W-1 终证 = E2E-rev8-W 容器双样本对账（#10，diff 恰 = 白名单四项）
