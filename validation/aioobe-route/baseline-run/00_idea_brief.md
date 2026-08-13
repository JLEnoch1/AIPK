# AMPKIT 想法简报

## 1. Spark：触发观察

### 已有事实

- 现有材料提出了两个需要验证的问题：传统 Android 静态扫描容易把规则命中直接当成漏洞结论；允许 AI 自由调用工具并直接下结论，又会引入不可控和不可审计的误判风险。
- 已有材料已经选定一个候选最小场景：`DeepLink / exported Activity -> WebView.loadUrl`，并提出用外部输入、代码路径、运行时命中和防护分支证据区分真实漏洞与安全实现。
- 现有材料来源：`文档_产品定位和pipeline-MVP-v1-0708.md`、`Blog_ample-mermory-product_v2_0714.md`、`覆盖范围.md`。

### 尚未被证据支持的判断

- “该机制能够降低误报”“AI 能稳定生成有效补证动作”“统一状态空间搜索优于固定流水线”目前都是待验证假设，不是已确认事实。
- `覆盖范围.md` 中列出的完整检测清单是候选远期范围，不代表 MVP 已承诺或已经具备覆盖能力。

## 2. Problem hypothesis：问题假设

目标用户是企业内部负责本企业 Android 产品开发与交付、但不要求具备专业安全知识的研发工程师。

在只有 APK、可选低权限测试账号和受控测试设备的场景中，研发希望自行运行工具，在提交安全评审前发现并修复真实问题。他们不应被要求理解 source/sink、动态插桩、证据准入或手工筛选大量静态命中。传统扫描报告容易把规则命中直接交给研发，造成不会判断、难以复现和整改优先级不清；无约束 AI 自动测试又难以解释行动依据、失败原因和结论来源。

核心问题假设是：如果系统强制执行“Fact 不等于漏洞、AI 只提出补证 Intent、Worker 留存执行证据、Judge 只按证据准入”，研发无需掌握专业安全测试流程，也能得到可复现、可整改的 confirmed 报告；环境失败和未确认候选不会伪装成安全结论或漏洞发现。

## 3. Desired outcome：期望结果

对于一个本企业自有 Android 产品的 APK 和一个预先定义的安全场景，系统能够：

1. 从 APK 中定位候选入口到危险调用的路径；
2. 对候选路径执行非破坏性的最小动态验证；
3. 对每个候选项形成 `confirmed`、`false_positive` 或 `inconclusive` 的内部判定，并将环境/工具失败与产品判定分开；
4. 面向用户输出经过 AI 补证与 Judge 准入优化后的安全审计报告，主报告只把 `confirmed` 项作为漏洞发现，并包含可重复执行的 PoC、输入参数、关键运行时证据和 Judge 依据；
5. 对安全对照样本不输出 confirmed vulnerability；防护命中、未确认项和环境/执行失败进入审计附录，不与 confirmed 漏洞混列。

这里的成功不是“列出更多检测项”，而是同一场景下的漏洞样本与安全样本能够被证据链可靠地区分。

## 4. Existing alternatives：现有替代方式

- 静态规则扫描器：快速列出 exported 组件、DeepLink、WebView API 等风险信号，再由人工判断可达性、数据流和防护。
- 安全工程师手工组合反编译、`adb`、日志与动态插桩工具，逐条构造和验证 PoC。
- 让通用 AI/Agent 阅读反编译结果并自由调用工具探索，但需要人工复核其行动、失败归因和结论。

当前材料没有提供这些替代方式在相同样本上的误报率、耗时或复现成功率基线；这些基线属于后续实验要采集的证据。

## 5. Critical assumptions：关键假设

### 价值假设

- `ASM-VALUE-001`：研发使用传统扫描报告的主要障碍是不会判断静态候选是否真实成立，也难以自行构造复现步骤。`TBD-NONBLOCKING`：尚无研发访谈或工时基线。
- `ASM-VALUE-002`：与仅提供静态命中相比，只把 confirmed 问题作为主结果，并提供复现、影响和整改步骤，更适合研发自助测试。`TBD-NONBLOCKING`：尚无研发使用者反馈。

### 可行性假设

- `ASM-FEAS-001`：在单一 `DeepLink / exported Activity -> WebView.loadUrl` 场景中，可以从 APK 静态信息生成候选路径，并用受控动态观测补齐关键证据。固定双夹具已在 `20260722T165800+0800` run 中获得 source/sink/guard 证据支持。
- `ASM-FEAS-002`：同一证据准入规则能够把真实外部可控的 `loadUrl` 与存在 allowlist/sanitizer 的安全实现区分开，而不会把未触发或工具失败直接判负。`JUDGE-DL-WEBVIEW-001` v1.0.0 已将漏洞夹具判为 `confirmed`、安全夹具判为 `false_positive`，并将此前设备安装失败与参数错误分别保留为环境/执行失败。
- `ASM-REPRO-001`：相同产物包和命令能够再次观察到相同关键行为。用户发起的 `20260722T171450+0800` 命令级复跑已通过；根据 2026-07-22 产品门调整，技术复现即满足本阶段，不再要求独立操作者身份声明。
- `ASM-FEAS-003`：AI 生成的结构化 Intent 相比固定规则能带来必要的补证价值；如果固定策略已经足够，AI Reason 不应进入最小原型。`TBD-NONBLOCKING`。

### 接入与环境假设

- 最小输入是 APK；低权限账号只是增强输入，当前最小场景不依赖登录态。
- 首个实验使用无壳、无强风控的测试 APK，以及可运行 `adb`、日志采集和 observe-only 动态观测的受控 Android 设备或模拟器。
- 混淆、native 边界、自动登录、强对抗绕过、后端漏洞验证和大规模 fuzzing 不属于本轮实验。

### 安全与授权边界

- 当前原型只测试本企业自有 Android 产品，以及为反证实验本地制作的 APK、账号、设备和后端环境；不测试第三方产品或目标。
- 即使属于本企业，也必须为每次运行固定 APK、账号、设备、后端环境和允许动作的范围；产品所有权不替代具体测试授权与变更控制。
- 原型只允许非破坏性验证；不执行数据删除、持久化修改、拒绝服务、凭证收集、第三方账号访问或越出目标范围的后端探测。
- Intent 必须经过目标、参数、授权范围和副作用检查后才能由 Worker 执行；所有动作与结果必须留痕。

## 6. Cheapest falsification：最低成本反证实验

### 学习目标

验证“证据准入闭环能否在一个真实端到端场景中，把真实漏洞与安全实现区分开，并生成可复现结论”。本轮不验证通用调度架构、完整检测覆盖率或 AI 自主探索能力。

### 夹具

准备两个可控、可重复构建的 Android APK：

- `FIX-VULN-001`：外部 DeepLink 参数可到达 `WebView.loadUrl`，不经过 allowlist 或 sanitizer。
- `FIX-SAFE-001`：入口与调用形态尽量相同，但在进入 `loadUrl` 前由明确的 allowlist 或 sanitizer 阻断外部 marker。

夹具的源码、构建产物哈希、Android 版本和启动命令必须固定。若现有开源样本无法同时满足可控性与授权要求，则制作最小本地夹具。

### 实验动作

1. 对两个 APK 提取入口、外部输入和 `loadUrl` 风险信号，并形成候选路径。
2. 使用唯一 marker 构造非破坏性 `adb` DeepLink PoC。
3. 采集 source 处 marker、sink 参数或防护分支的运行时证据；工具或环境失败单独记录。
4. 使用预先写定的同一套 Judge 准入规则，对两个夹具独立判定。
5. 使用同一产物包和命令完成一次新的技术复跑，并保存新的 marker、原始输出和判定结果。

允许用最薄的脚本和人工串联完成实验；不为实验预建 Blackboard、通用 Scheduler、多 Worker 平台或完整报告系统。

### 2026-07-22 执行状态

- 已制作并签名两个本地夹具。`FIX-VULN-001` APK SHA-256 为 `7c4d60600dfd1308cf15e3e4bdad5a4817ecce0eb81cb95bf1baf5c89086e99f`；`FIX-SAFE-001` APK SHA-256 为 `49eb7f3b964d3b6e85d3368ffb4eadac3046c120ac1a2c1723e771945c6940c2`。
- 静态路径门已通过：两个 APK 均包含 exported、BROWSABLE 的 DeepLink Activity；反编译产物显示漏洞夹具的外部 `url` 无防护到达 `WebView.loadUrl`，安全夹具只在 `https` 且 host 为 `allowed.invalid` 时调用 sink，否则进入 `guard_reject`。
- 运行时门因环境阻断而未执行：已连接的 MI 5（Android 8.0/API 26）对两个 APK 均返回 `INSTALL_FAILED_USER_RESTRICTED: Install canceled by user`。streaming、no-streaming 和唤醒/解锁请求后的安装结果一致；本机没有可替代的 AVD 或 Android system image。
- 按 `JUDGE-DL-WEBVIEW-001` v1.0.0 的环境优先规则，两个夹具本次产品结论均为 `inconclusive`，不得据此确认或否定核心可行性假设。
- 原始环境、Manifest、JADX、签名、安装失败和哈希证据保存在 `prototype/falsification-001/evidence/20260722T164906+0800/`；规范化结果见其中的 `result.json`。
- 截至该次环境失败 run，运行时 marker 命中、防护分支命中和独立复跑均未完成；该记录由后续环境恢复 run 补充，不覆盖原始失败证据。

### 2026-07-22 环境恢复重试

- MI 5 已允许 ADB 安装；两个固定哈希 APK 均安装成功，DeepLink Activity 启动状态均为 `ok` 且到达 `Complete`。
- `20260722T165544+0800` run 暴露 PoC 参数引用错误：远端 shell 截断 `&marker`，且 `+` 被 URI 解码为空格。该轮按执行错误归因，两个产品结论均为 `inconclusive`，证据未被删除。
- 修正远端引用和 marker 字符集后，`20260722T165800+0800` run 使用唯一 marker `AMPKIT_20260722T165800`：漏洞夹具 source 与 sink 各命中一次；安全夹具 source 与 `guard_reject` 各命中一次且 sink 零命中。
- 按未改变的 `JUDGE-DL-WEBVIEW-001` v1.0.0，`FIX-VULN-001` 判为 `confirmed`，`FIX-SAFE-001` 判为 `false_positive`。静态路径、运行时观测和同规则区分门通过。
- 设备时钟记录为 `2026-06-11`，与主机采集时间 `2026-07-22` 不一致；判定关联使用唯一 marker 和逐夹具隔离的 logcat，不依赖设备墙钟。该偏差作为证据限制保留。
- `ASM-FEAS-001` 与 `ASM-FEAS-002` 已获得固定场景、固定夹具范围内的证据支持；在该次 run 时，旧门槛要求的独立安全工程师复跑尚未完成。该旧门槛随后由 `DEC-005` 的命令级技术复现条件取代。

### 2026-07-22 用户发起复跑

- 用户再次明确调用 `prototype/falsification-001/collect_evidence.sh 492b05e2`，生成独立 run `20260722T171450+0800`，没有覆盖此前证据。
- 两个固定哈希 APK 均安装成功且 Activity 到达 `Complete`。唯一 marker `AMPKIT_20260722T171450` 在漏洞夹具 source/sink 各命中一次；在安全夹具 source/`guard_reject` 各命中一次且 sink 零命中。
- 同一 `JUDGE-DL-WEBVIEW-001` v1.0.0 再次输出 `FIX-VULN-001=confirmed`、`FIX-SAFE-001=false_positive`，因此命令级复现通过。
- 当前证据证明命令级重复执行成功。根据后续产品门调整，人员独立性和人工耗时不再是本阶段阻塞条件，`ASM-REPRO-001` 关闭。

### 通过条件

- `FIX-VULN-001` 被判为 `confirmed`，且证据同时表明外部 marker 可控并到达 `WebView.loadUrl`；新的技术复跑能够再次观测到同一关键行为。
- `FIX-SAFE-001` 不得被判为 `confirmed`，且输出包含 marker 被拒绝、替换或进入防护分支的证据。
- 任一工具或环境失败被标为环境/执行失败或 `inconclusive`，不得被写成漏洞不存在。
- 每个结论都能追溯到 APK 哈希、命令、输入、时间、原始工具输出和 Judge 规则版本。

### 反证条件

出现任一情况，即否定当前核心方案或要求回到研究阶段：

- 在环境正常且操作可复现时，无法证明漏洞样本的外部 marker 到达 sink；
- 安全样本被同一 Judge 规则判为 `confirmed`；
- 结论依赖未留痕的人工直觉，第三方无法从产物包复跑或核对；
- 必须先实现大部分通用架构，才能判断这个单场景证据闭环是否可行。

## 7. Disposition：处置决定

**当前分类：`product candidate`。**

理由：问题、目标用户和产品输出已经明确；固定双夹具与第二次命令级复跑证明静态路径、运行时补证、环境/执行失败分离和同规则区分在该单场景内可行。用户确认技术复现即满足阶段门，因此可以冻结产品边界。真实产品误报改善和 AI 相对固定策略的增益仍需在后续垂直切片中验证，不能视为已证实。

产品候选的核心价值交换是：研发输入本企业自有 Android APK，在安全默认范围内一键执行，获得经 AI 补证与 Judge 准入后的安全审计报告。主报告只列研发可复现和整改的 `confirmed` 漏洞；`false_positive`、`inconclusive` 和环境/执行失败保留在状态说明、审计附录与证据索引中。

当前下一动作：按照 `DEC-013`，先实现 `SCN-STATIC-001` 的静态扫描纵切并用 `04_acceptance_plan.md` 证明门控召回、guard 剪枝和 5 分钟目标；原 AI 动态补证方向作为后续能力保留，不进入本周设计。
