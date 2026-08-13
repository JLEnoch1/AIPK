# AMPKIT 产品简报：Android 静态安全扫描器 M0

## 1. One-sentence product definition：一句话产品定义

AMPKIT Static M0 是面向企业内部 Android 研发的一键静态安全扫描器：输入本企业自有 APK，系统用 Manifest/资源事实、JADX 反编译、Semgrep 快速模式匹配和 AppShark 定向污点分析形成可追溯证据，再由版本化静态 Judge 剪枝并输出“可整改静态发现、需复核、已抑制、无法确定”的报告，为后续动态补证保留稳定数据契约。

## 2. Target user and use context：目标用户与使用场景

主要用户是负责企业自有 Android 产品开发与交付、但不要求具备专业安全经验的研发工程师。使用场景是本地自测、CI 发布前检查或安全评审前预检。

安全工程师是治理角色，负责审核场景、规则、sanitizer/guard 模型和准入策略；研发不需要选择 JADX、Semgrep 或 AppShark，也不需要把单个 API 命中自行解释成漏洞。

本周只交付静态扫描器的真实纵切：`exported/BROWSABLE DeepLink -> 外部 URI 参数 -> WebView.loadUrl`。动态设备验证、AI Intent、ADB/Frida、运行时 Judge 只属于后续阶段，本轮不设计。

## 3. Problem and current cost：问题与当前成本

单纯的 Manifest 或危险 API 规则会把“出现 exported Activity”“调用 loadUrl”直接升级为漏洞，误报高；只使用深度污点分析又会在大 APK 上消耗大量时间和内存。反编译源码行号、Jimple 变量和 DEX 指令也不是天然一致的坐标，直接用行号拼接不同引擎会产生错误关联。

本产品解决的当前问题是：在不牺牲基础覆盖可见性的前提下，用廉价事实筛选昂贵深扫范围，用深扫验证 source-to-sink 可达性，再以独立 guard 证据做保守剪枝；任何超时、解析降级或规则不完整都显式变成 `inconclusive`，不能伪装成“未发现风险”。

## 4. Inputs and prerequisites：输入与前置条件

- `IN-001`：本企业自有、明确授权审计的 APK；系统接收后计算 SHA-256。
- `IN-002`：版本化 `scenario-pack`，包含 Semgrep 规则、AppShark 规则、Manifest 条件、guard 模型、准入策略和测试夹具引用。
- `IN-003`：固定的工具镜像/锁文件，记录 JADX、Semgrep、AppShark commit、JDK、Android platform 和包装器版本。
- `IN-004`：资源策略，包括最大 APK/解压体积、超时、内存、并发和数据保留边界。

M0 不依赖源码、账号或 Android 设备。加壳、DEX 无法解析、Kotlin/Flutter/native 主导逻辑和反编译严重失败允许产生部分报告，但必须标记覆盖缺口。

## 5. User-visible outputs：用户可见输出

### 5.1 静态主报告

主报告只列 `actionable_static` 和 `needs_review`，二者必须分栏。每个 finding 至少包含：

- finding、scenario、rule-pack 和 schema 版本；
- APK SHA-256、包名、版本和实际覆盖范围；
- `verdict`、`evidence_level`、置信度、风险等级及其理由；
- 入口、source、sink、taint path、guard 证据和覆盖缺口；
- 稳定方法签名/DEX 锚点，以及仅供展示的 JADX 文件和行号；
- 修复建议、复测条件和所有原始证据引用。

`actionable_static` 表示静态证据达到该场景的整改准入门，不等价于动态可利用性已经确认。未来的运行时 `confirmed` 是更高证据等级，M0 不输出它。

### 5.2 审计附录与机器产物

- `suppressed`：由版本化策略抑制，必须记录抑制理由；
- `inconclusive`：解析、超时、规则能力或 guard 语义不足；
- `tool_error` / `degraded`：阶段故障或部分结果；
- JSON finding、coverage manifest、stage ledger、evidence index 和可选 SARIF 映射；
- “本次未产生 actionable finding”必须与“应用安全”明确区分。

## 6. MVP capabilities：MVP 能力

| ID | 能力 | 解决的问题 |
|---|---|---|
| `CAP-001` | 安全接收 APK，校验 ZIP 边界，提取 Manifest/资源/签名/DEX 清单并记录覆盖 | 防止恶意或异常产物破坏扫描环境，并建立入口事实 |
| `CAP-002` | 用固定参数运行 JADX，记录反编译错误率和生成源码；源码行号只作展示坐标 | 为 Semgrep 和研发阅读提供材料，又不把不稳定行号当跨引擎主键 |
| `CAP-003` | 用 Semgrep CE 和资源扫描规则快速产出 source、sink、配置、secret 等 `Fact` | 以高吞吐定位候选，不声称跨函数污点结论 |
| `CAP-004` | 根据版本化场景策略选择 AppShark 规则，并在独立进程中一次分析一个 APK/规则批次 | 用 SliceMode/DirectMode 验证深层数据流，同时限制资源和故障影响 |
| `CAP-005` | 静态 Judge 合并 Manifest、Semgrep、AppShark 和 guard 证据，去重、归因和保守剪枝 | 阻止“API 命中即漏洞”和“看见 sanitizer 调用即安全” |
| `CAP-006` | 一条命令生成报告、部分结果、证据索引、缓存命中和可恢复阶段状态 | 让研发无需选择底层工具，并为后续流水线解耦 |

## 7. Explicit non-goals：明确非目标

- M0 不设计或实现动态设备、ADB/Frida、AI Intent、运行时 Judge、自动登录和动态 fuzzing。
- M0 不承诺覆盖 `覆盖范围.md` 全部条目；本周只闭环一个 DeepLink/WebView 场景和必要的通用框架。
- M0 不把所有上游源码揉成单一引擎，不 fork Semgrep/JADX/AppShark 核心算法，也不剥离复制 MobSF 的 Django 内部模块。
- M0 不建设 Kubernetes、消息中间件、多租户 Web 平台、RBAC 或多 Agent 调度。
- M0 不把 `.so` native 数据流、Flutter AOT、强壳和反射/动态加载完整求解作为通过条件。
- M0 不因第三方包名而直接删除结果；第三方归属只用于标注、缓存和优先级，除非证据证明该路径与应用入口无关。

## 8. Constraints：约束

### 法律、安全与隐私

- 只扫描本企业自有或明确授权 APK；扫描不意味着获得测试第三方后端的授权。
- APK、反编译源码、secret 命中和路径证据均按内部敏感资料处理；报告中的 secret 默认遮罩。
- 上游依赖必须经过许可证与供应链审查。MobSF 为 GPL-3.0，M0 不复制其内部实现；如需对比，只通过隔离容器/API 作为基线工具。

### 平台与时间

- 本周以“模块化单体 + 隔离子进程”交付：逻辑接口稳定，部署不提前拆成多个微服务。
- AppShark 固定 JDK 11、commit、规则和单作业进程；不得把其全局配置 JVM 当并发常驻服务。
- 5 分钟是标准 APK 基准目标，不是未经测量的事实；超出目标时仍必须产出快速层 partial report 与明确深扫状态。

## 9. Success metrics：成功指标

| ID | 指标 | 初始目标 | 成功 | 失败/证据不足 |
|---|---|---|---|---|
| `MET-001` | 双夹具静态区分 | 1 个漏洞夹具 + 1 个安全夹具 | 漏洞夹具为 `actionable_static`；安全夹具的有效 allowlist 不进入 actionable | 两者同判 actionable，或靠包名特判 |
| `MET-002` | 深扫门控召回 | 固定回归集 100% | 与“对同集始终运行 AppShark”相比，门控没有遗漏其有效路径 | 任一有效路径因 Semgrep/JADX 降级被静默跳过 |
| `MET-003` | 标准 APK 时延 | 冷缓存 P95 ≤ 300 秒；快速 partial P95 ≤ 90 秒 | 固定硬件/夹具连续运行达到目标 | 未运行基准或只用微型夹具外推均为证据不足 |
| `MET-004` | 证据完整率 | 100% | 每个 finding 有 APK、规则、引擎、坐标、coverage 与 evidence refs | 任一 finding 无法重放或归因 |
| `MET-005` | 失败语义 | 100% 已知故障正确归因 | timeout/OOM/parse error/exit-0 异常均不变成“无风险” | 任一故障静默丢失或判安全 |
| `MET-006` | 维护边界 | 0 个上游核心源码 fork | 仅维护 adapter、normalizer、scenario-pack 和必要补丁清单 | 为基本升级长期维护三个工具的核心分叉 |

## 10. Risks and critical assumptions：风险与关键假设

- `RISK-001`：JADX 不能 100% 反编译，Semgrep 可能解析失败。缓解：coverage gate；降级时禁止以“无命中”剪枝，并可强制进入深扫。
- `RISK-002`：AppShark 规则/指针分析可能超时、漏报或给出不完整路径。缓解：资源隔离、完成性校验、`inconclusive`、与 always-on 基线对照。
- `RISK-003`：sanitizer API 出现不代表返回值被使用或 guard 支配 sink。缓解：guard 模型必须验证控制流、分支方向与 fail-closed 行为；否则只降级为 `needs_review`。
- `RISK-004`：不同引擎坐标不一致。缓解：以 APK SHA-256 + DEX 类/方法签名 + 引擎原生锚点作为身份，JADX 行号只用于显示。
- `RISK-005`：按第三方 SDK 白名单跳过会漏掉可利用路径。缓解：只做 provenance 标注和内容哈希缓存；涉及应用导出入口的数据流不得跳过。
- `ASM-STATIC-001`：目标场景能由 Manifest/Semgrep 快速事实安全地选择 AppShark 规则。状态：待 `MET-002` 回归验证。
- `ASM-STATIC-002`：AppShark 可作为隔离子进程接入。状态：`SUPPORTED`；`EXP-APPSHARK-001` 已证明当前主分支在 JDK 11 构建并对双夹具产出路径，同时暴露 exit-code 与 guard 建模限制。

## 11. Product acceptance criteria：产品验收条件

- `PAC-001`：给定固定漏洞/安全双夹具，一条命令完成 M0 静态扫描；漏洞夹具进入 `actionable_static`，安全夹具的有效 allowlist 不进入 actionable，且二者证据可追溯。
- `PAC-002`：每个 finding 的稳定身份不依赖 JADX 文件行号；切换展示参数后可重新映射显示位置而不改变 finding identity。
- `PAC-003`：当 JADX 解析降级、Semgrep parse error 超阈值或 AppShark 超时/OOM 时，报告产生 `degraded`/`inconclusive` 与 coverage gap，不得输出“未发现风险”作为替代。
- `PAC-004`：AppShark 每个 APK 只启动一个隔离作业进程并接收规则批次；不得因每个 Semgrep 命中重复启动指针分析。
- `PAC-005`：缓存键至少包含 APK SHA-256、engine/version、config hash、rule-pack hash 和 schema version；任一变化必须失效对应阶段缓存。
- `PAC-006`：标准 APK 在固定资源画像下快速 partial P95 ≤ 90 秒、完整冷缓存 P95 ≤ 300 秒；若深扫超时，partial report 仍可用且状态明确。
- `PAC-007`：MobSF 不在 M0 运行主链路，也不复制其内部模块；其输出如被使用，只作为带版本的外部基线证据。
- `PAC-008`：报告只使用 M0 静态 verdict，不出现运行时 `confirmed`；动态扩展仅通过向后兼容字段保留，不引入设备或 Agent 组件。

## Product brief disposition：产品简报处置

当前分类为 `product candidate / static M0`。产品边界已冻结到一个可执行静态纵切，可以进入系统设计、验收计划和实现任务拆分。当前阻塞不在需求定义，而在实现证据：Semgrep 规则、guard evaluator、端到端包装器与标准 APK 性能尚未完成，必须由 `04_acceptance_plan.md` 逐项验证。

## 12. Demand 1 stitching：需求1接入业务事实源

`需求1` 指 APK-only 的 `Intent 注入 / Intent 重定向` 场景。它不替换已经验证过的 `android.deeplink-webview` 静态 M0 主干，而是作为同一主干上的下一个版本化 scenario-pack：`android.intent-redirect`。

业务主干保持不变：扫描器只产事实与候选，不直接产漏洞；AppShark 产跨函数 source-to-sink 路径事实；JADX 产反编译代码、展示位置、类/方法索引和可选调用上下文；Static Judge 才负责证据准入；AI 只作为可选解释、复核和修复建议层，不作为底层图谱事实源。

### 主干逻辑

1. 输入仍然是明确授权的 APK，不要求源码、账号或设备。
2. Manifest/资源事实判断组件是否外部可达，尤其是 exported Activity/Service/Receiver、intent-filter、permission 与签名级保护。
3. JADX 固定参数反编译并建立展示位置索引；未来可追加方法级 CFG/call graph 产物，但这些产物进入 AMPKIT 的 Context Graph/Anchor Store，不直接改写 AppShark 的原生分析输入。
4. Semgrep 只作为反编译 Java 上的轻量 heuristic，用于发现 `getIntent`、`getParcelableExtra`、`startActivity`、`setPackage`、`setComponent`、guard-like API 等事实；它不能替代跨函数污点分析。
5. AppShark 作为深扫 Worker 执行预审规则批次，负责判断外部可控 Intent 或嵌套 Intent 是否跨函数到达组件启动/转发 sink。
6. Anchor 使用 `APK SHA-256 + scenario_id + class/method signature + engine native anchor + api signature` 形成 finding identity；`JADX file/line` 仅用于展示。
7. Static Judge 合并入口可达性、AppShark 路径、JADX/Semgrep 上下文和 guard 证据，输出 `actionable_static`、`needs_review`、`suppressed` 或 `inconclusive`。

### 需求1最小准入

- Source：`getIntent()`、`Intent.getParcelableExtra()`、`getSerializableExtra()`、`getExtras()` 中取出的外部可控 `Intent` 或可构造目标 Intent 的外部参数。
- Sink：`startActivity(Intent)`、`startActivityForResult(Intent, ...)`、`startService(Intent)`、`bindService(Intent, ...)`、`sendBroadcast(Intent)` 等跨组件启动/转发 API。
- 可整改条件：外部可达入口 + tainted Intent/target 到达 sink + 未证明存在 package/component allowlist、签名级权限或等价 fail-closed 防护。
- 抑制条件：组件不可外部触发已证明，或目标 Intent 在 sink 前被证明固定到可信 package/component allowlist，或入口由签名级权限保护且证据完整。
- 不确定条件：AppShark 超时/OOM、混淆/反射导致路径不完整、JADX 展示源码缺失、guard API 出现但不能证明控制了 sink。

### 可选功能

- Semgrep 对反编译 Java 的快速候选排序和 guard fact 补充。
- JADX-MCP/AI 查询相关方法、调用点和防御函数，用于解释与人工复核；不改变原始 finding identity。
- aapt2/MobSF 类工具作为 Manifest/配置外部基线证据；不复制其内部平台代码。
- 动态设备、ADB/Frida、AI Intent、运行时 `confirmed` 和 Blackboard Scheduler 保持为后续层，不能进入当前 APK 静态主干的验收条件。
