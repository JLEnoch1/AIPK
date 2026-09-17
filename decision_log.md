# Decision Log

## DEC-001 — 2026-07-22

### Status

accepted

### Decision

在阶段反证门中采用两个最小本地夹具和固定 `JUDGE-DL-WEBVIEW-001` v1.0.0；本次设备安装拒绝归类为环境失败，产品结论为 `inconclusive`，不进入完整产品文档或实现。

### Context

`00_idea_brief.md` 要求先证明同一证据准入规则能区分外部参数直达 `WebView.loadUrl` 与 allowlist 防护。静态路径已经可观测，但 Android 设备拒绝通过 ADB 安装两个夹具，且本机没有可用 AVD/system image。

### Options considered

将安装失败误判为产品失败；修改 MIUI 安全设置继续安装；保留环境失败并等待一个允许安装的受控设备或模拟器。选择第三项，以保持环境失败和产品失败分离，且不越权修改设备安全设置。

### Evidence

`prototype/falsification-001/evidence/20260722T164906+0800/`，尤其是 `result.json`、`runtime/*.install*.txt`、`static/*.path_hits.txt`、`static/*.manifest_xmltree.txt` 与 `environment/`。

### Consequences

双夹具、构建脚本、Judge 规则和静态证据可复用；在该决策时点，`ASM-FEAS-001`、`ASM-FEAS-002` 尚未通过，项目保持 `prototype`，尚不创建 `01_product_brief.md`。后续状态见 `DEC-002` 与 `DEC-005`。

### Invalidation condition

在受控 Android 环境中成功安装两个固定哈希 APK，使用唯一 marker 完成 source/sink 或 guard 的运行时观测，并由另一名安全工程师仅凭证据包复跑成功。

### Documents affected

`00_idea_brief.md`、`decision_log.md`。

## DEC-002 — 2026-07-22

### Status

superseded by DEC-005

### Decision

接受固定双夹具在 MI 5 上的静态与运行时区分证据，认定 `ASM-FEAS-001`、`ASM-FEAS-002` 在当前单场景范围内获得支持；在独立安全工程师复跑前继续保持 `prototype`，不提前进入产品文档或实现。

### Context

设备安装限制解除后，同一 `JUDGE-DL-WEBVIEW-001` v1.0.0 在修正 PoC 引用的 run 中观察到漏洞夹具的相同 marker 进入 source 与 sink，并观察到安全夹具的相同 marker 进入 source 与 `guard_reject`、sink 零命中。此前安装失败和参数引用错误均保留为环境/执行失败，没有改写成产品结论。

### Options considered

因技术区分已成功而立即升级为 `product candidate`；因中间参数错误而否定方案；接受技术证据但等待 brief 已约定的独立复跑。选择第三项。

### Evidence

`prototype/falsification-001/evidence/20260722T165800+0800/result.json`、`judge_checks.txt`、`runtime/*.logcat.txt`、`runtime/*.am_start.txt`；参数错误见 `evidence/20260722T165544+0800/result.json`。

### Consequences

静态路径门、运行时观测门和同规则区分门通过；新增并保留一个阻塞假设 `ASM-REPRO-001`；本轮不创建 `01_product_brief.md`。

### Invalidation condition

独立复跑无法再次观察到漏洞夹具 source/sink 同 marker，安全夹具出现同 marker sink，或发现当前日志事件不能真实代表对应调用/防护分支。

### Documents affected

`00_idea_brief.md`、`decision_log.md`。

## DEC-003 — 2026-07-22

### Status

superseded by DEC-006

### Decision

将原型的目标范围明确收敛为“审计本企业自有 Android 产品”，第三方产品和目标不在当前原型范围内；产品所有权仍不替代单次测试的目标、账号、设备、后端和允许动作授权。

### Context

用户明确说明正在为自己的产品设计安全审计原型。这是授权范围与产品定位澄清，不改变已选的 `DeepLink / exported Activity -> WebView.loadUrl` 最小反证场景。

### Options considered

保留泛化的“任何已授权 APK”；把原型扩展成第三方测评工具；收敛为本企业自有产品审计。选择第三项，以匹配真实使用场景并减少原型期不必要的授权复杂度。

### Evidence

用户于 2026-07-22 对目标范围的明确说明；既有本地双夹具和 MI 5 运行证据继续有效。

### Consequences

`00_idea_brief.md` 的目标用户、输入和安全边界改为自有产品审计；不改变 Judge 规则、夹具判定或当前 `prototype` 分类；不创建新的架构或产品文档。

### Invalidation condition

产品未来明确需要作为第三方授权测评工具交付，且相应合同授权、数据隔离、凭据管理和审计边界另行通过产品门禁。

### Documents affected

`00_idea_brief.md`、`decision_log.md`。

## DEC-004 — 2026-07-22

### Status

superseded by DEC-005

### Decision

接受 `20260722T171450+0800` 为一次通过的用户发起命令级复跑；在缺少独立操作者声明时，不把它表述为已完成“另一名安全工程师独立复跑”，项目继续保持 `prototype`。

### Context

用户再次提交既定证据采集命令。复跑产生新 marker 和新证据目录，并重复得到漏洞夹具 `confirmed`、安全夹具 `false_positive`。自动证据能验证运行结果，不能验证操作者身份、是否仅依赖产物包以及人工耗时。

### Options considered

直接将用户发起命令视为独立人工复核；忽略这次复现；接受技术复现但保留人员独立性门。选择第三项，避免把无法审计的身份假设写成事实。

### Evidence

`prototype/falsification-001/evidence/20260722T171450+0800/result.json`、`judge_checks.txt`、`runtime/*.logcat.txt`、`runtime/*.am_start.txt` 和 `artifact_sha256.txt`。

### Consequences

命令级可重复性获得第二次成功证据；`ASM-REPRO-001` 仅剩独立操作者声明和人工耗时记录未完成；不创建 `01_product_brief.md`。

### Invalidation condition

新 run 的 APK 哈希、marker、原始日志或 Judge 结果无法复核，或后续独立操作者报告无法仅凭产物包重现。

### Documents affected

`00_idea_brief.md`、`decision_log.md`。

## DEC-005 — 2026-07-22

### Status

accepted

### Decision

将阶段复现门收敛为命令级技术复现，`20260722T171450+0800` 成功 run 足以关闭 `ASM-REPRO-001`；将项目升级为 `product candidate`。产品定义为 AI 驱动的 Android 安全扫描器，核心输出是经补证和 Judge 准入优化后的审计报告，主报告只列 `confirmed` 漏洞。

### Context

用户明确人员独立声明不是必要门槛，技术复现成功即可；同时澄清旧产品输出是静态扫描器报告，新产品应由 AI 驱动候选补证，输出减少未证实命中的 confirmed 报告。

### Options considered

继续等待独立人员声明；把所有静态命中继续列为漏洞；主报告只列 confirmed，同时在附录保留 false positive、inconclusive 和环境/执行失败。选择第三项，并接受命令级复现作为当前阶段完成条件。

### Evidence

`prototype/falsification-001/evidence/20260722T165800+0800/` 与 `20260722T171450+0800/` 均使用固定 APK 哈希和 Judge v1.0.0 得到 `FIX-VULN-001=confirmed`、`FIX-SAFE-001=false_positive`；用户于 2026-07-22 明确调整产品门和报告定位。

### Consequences

关闭 `ASM-REPRO-001`；创建 `01_product_brief.md`；允许进入产品边界冻结阶段。AI 增益、真实产品误报改善和完整覆盖率仍不得从夹具结果外推。

### Invalidation condition

技术复跑无法再现相同结论；confirmed 主报告无法保持证据可追溯；或用户决定报告必须混列未经证实的扫描命中。

### Documents affected

`00_idea_brief.md`、`01_product_brief.md`、`decision_log.md`。

## DEC-006 — 2026-07-22

### Status

accepted

### Decision

将产品主要目标用户从安全工程师改为不要求具备专业安全知识的研发工程师；研发通过安全默认入口自行测试本企业 Android 产品，并获得可复现、可整改的 confirmed 报告。安全团队承担范围模板、场景规则和 Judge 的治理职责，不是每次运行的必要操作者。

### Context

用户明确产品目标是让研发在不懂安全的情况下自行使用工具测试。原有产品定位虽然能优化扫描报告，但仍假设安全工程师负责运行和解释，不满足自助使用目标。

### Options considered

继续面向安全工程师；让研发直接阅读原始安全证据；为研发提供自动编排、confirmed 主结论和整改导向报告，同时保留高级审计附录。选择第三项。

### Evidence

用户于 2026-07-22 对目标用户的明确说明；现有双夹具证明系统能够在不依赖操作者安全判断的情况下按固定 Judge 区分 confirmed 与 false positive，但尚未完成真实研发可用性演练。

### Consequences

更新 `00_idea_brief.md` 和 `01_product_brief.md` 的目标用户、使用场景、输出语言、MVP 能力和验收条件；新增 `ASM-PROD-003` 作为研发自助可用性的阻塞假设；不改变现有技术证据或 `product candidate` 分类。

### Invalidation condition

研发必须依赖安全人员选择工具、解释 finding 或编写复现步骤才能完成使用，或产品重新定位为专业安全团队工具。

### Documents affected

`00_idea_brief.md`、`01_product_brief.md`、`decision_log.md`。

## DEC-007 — 2026-07-22

### Status

superseded by DEC-013

### Decision

将 `SCN-001 研发提交 APK 到获得 confirmed 整改报告` 作为第一个可执行垂直切片。切片固定一个 DeepLink/WebView 场景，覆盖候选事实、AI 补证 Intent、范围校验、运行时证据、Judge、confirmed 主报告、非 confirmed 附录和研发理解验证。

### Context

`01_product_brief.md` 已冻结研发自助目标和 confirmed 报告输出，但 `ASM-PROD-001` 的 AI 增益与 `ASM-PROD-003` 的研发自助可用性尚未验证，需要一条端到端场景同时产生用户价值和证据。

### Options considered

先扩展完整检测清单；只复用已有固定脚本而不验证 AI 和研发体验；用一个 DeepLink/WebView 报告闭环承载全部当前阻塞假设。选择第三项。

### Evidence

`01_product_brief.md` 的 `CAP-001` 至 `CAP-006`、`PAC-001` 至 `PAC-006`；固定技术基线位于 `prototype/falsification-001/evidence/20260722T165800+0800/` 与 `20260722T171450+0800/`。

### Consequences

创建 `02_vertical_slice.md`；下一设计只允许引入可追溯到 `SCN-001` 步骤或质量属性的组件。执行切片前必须指定本企业自有代表 APK `FIX-DEV-001`。

### Invalidation condition

场景无法在不实现大部分通用平台的情况下生成一份真实 confirmed 报告；无法用同一场景区分环境失败与产品结论；或研发必须依赖安全人员完成核心流程。

### Documents affected

`02_vertical_slice.md`、`decision_log.md`。

## DEC-008 — 2026-07-22

### Status

accepted

### Decision

接受 SHA-256 为 `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63` 的自研产品 APK 为 `FIX-DEV-001` 静态代表夹具，用于验证研发自助安全产品原型；当前不把静态候选表述为漏洞，也不在动态范围未固定时安装或启动该 APK。

### Context

用户提供自研 Android 产品 APK，并明确这是一次针对自研产品安全产品的研发原型尝试。只读核验确认 APK 有有效签名、明确包版本，以及 DeepLink、URI 参数、host/后缀防护、H5 路由和 WebView sink 候选；同时文件名与配置显示 `prod/ONLINE`，动态启动可能自动触达生产服务。

### Options considered

直接把 APK 的静态命中判为漏洞；立即在 MI 5 安装并测试；仅接受为静态候选，并在网络、账号、URI 和生产交互边界明确后执行动态补证。选择第三项。

### Evidence

`prototype/scn-001/evidence/20260722T173919+0800/fixture_observation.json`、`static/manifest_xmltree.txt`、`static/candidate_path_hits.txt`、`static/signing.txt`、`static/apk.sha256` 和 JADX 输出。

### Consequences

`FIX-DEV-001` 的文件、哈希、包名、版本和静态候选已确定；新增并保留 `SCOPE-DEV-001` 动态范围阻塞。其他权限、组件或安全问题不自动进入 `SCN-001`。

### Invalidation condition

APK 哈希或包版本变化；该 APK 并非本企业自研/授权产品；静态候选无法从原始产物复核；或后续决定使用另一个代表版本。

### Documents affected

`02_vertical_slice.md`、`decision_log.md`。

## DEC-009 — 2026-07-22

### Status

accepted

### Decision

接受用户手工启动 `FIX-DEV-001` 后的只读 ADB 观测为 `SCN-001` 运行时环境前检证据；网络隔离子门通过，但在测试账号/无登录态和准确 URI/marker 未固定前，不执行 DeepLink 探测，也不形成产品安全结论。本决定更新 DEC-008 中关于动态前检的处置，不改变其静态夹具结论。

### Context

用户报告 APK 已启动。ADB 观测确认 MI 5 在线，前台为 `cn.gov.zcy.gpcclient/.ui.activity.ZcyMainActivity`，版本为 4.80.1（48001000）；设备内 APK 哈希与提交夹具一致。飞行模式开启、Wi-Fi 关闭且移动数据未连接。

### Options considered

将应用启动视为完整动态授权并立即探测；忽略此次启动；保存只读环境证据并只关闭已证实的网络隔离子门。选择第三项。

### Evidence

`prototype/scn-001/evidence/20260722T174938+0800/environment_observation.json`、`environment/device_apk_sha256.txt`、`environment/foreground_activity.txt`、`environment/airplane_mode.txt`、`environment/wifi_state.txt` 和 `environment/mobile_data_state.txt`。

### Consequences

`SCOPE-DEV-001` 不再因网络隔离状态未知而阻塞；在该历史时点仍因账号状态及允许 URI/marker 未固定而保持阻塞，随后由 `DEC-010` 至 `DEC-012` 关闭或转化。没有安装、启动、DeepLink、插桩或联网动作由本次前检执行。

### Invalidation condition

后续观测显示网络已恢复、运行 APK 哈希变化、包版本变化，或当前设备状态文件无法复核。

### Documents affected

`02_vertical_slice.md`、`decision_log.md`。

## DEC-010 — 2026-07-22

### Status

accepted

### Decision

接受操作者关于 `FIX-DEV-001` 当前处于无登录态的声明，关闭 `SCOPE-DEV-001` 的账号状态子门；该声明不升级为独立设备侧证明，也不授权发送 DeepLink。

### Context

网络隔离和目标 APK 一致性已经通过只读 ADB 前检。用户随后明确当前应用为无登录态。

### Options considered

要求读取应用私有数据证明登录态；忽略操作者声明；以可审计操作者声明关闭账号状态子门并保留其证据等级。选择第三项，避免为范围前检引入越界的数据读取。

### Evidence

`prototype/scn-001/evidence/20260722T174938+0800/operator_declaration.json`；网络隔离前检见同目录 `environment_observation.json`。

### Consequences

`SCOPE-DEV-001` 当前只剩准确 URI 与唯一 marker 未批准；未执行运行时探测，未形成漏洞或安全结论。

### Invalidation condition

操作者更正声明、应用登录态发生变化，或后续探测要求登录后路径。

### Documents affected

`02_vertical_slice.md`、`decision_log.md`。

## DEC-011 — 2026-07-23

### Status

accepted

### Decision

接受操作者对准确 URI 与 marker 的批准，但因执行前网络隔离失效且 ADB 重连后设备不可见，将 attempt `20260723T091016+0800` 终止为 `BLOCKED_ENVIRONMENT`；不发送 DeepLink，不形成产品安全结论。

### Context

操作者批准了单次 `.invalid` DeepLink。首次 ADB 发现时目标 APK 哈希仍匹配，但飞行模式为关闭、Wi-Fi 为开启。按操作者要求执行 ADB 重连后，设备未重新出现在设备列表中。

### Options considered

在 Wi-Fi 开启时继续探测；由工具直接修改设备网络设置；保存环境失败并等待操作者恢复受控状态。选择第三项。

### Evidence

`prototype/scn-001/evidence/20260723T091016+0800/authorization.json`、`attempt_result.json`、`environment/adb_devices.txt`、`environment/airplane_mode.txt`、`environment/wifi_state.txt`、`environment/device_apk_sha256.txt` 和 `environment/adb_devices_after_reconnect.txt`。

### Consequences

URI/marker 授权子门通过；`SCOPE-DEV-001` 的唯一阻塞改为设备重新在线且网络隔离恢复。该失败计入环境恢复体验，不计为 AI、Judge 或产品路径失败。

### Invalidation condition

新前检确认设备在线、飞行模式开启、Wi-Fi 关闭且目标 APK 哈希仍匹配；届时以新 attempt 执行已批准的单次探测。

### Documents affected

`02_vertical_slice.md`、`decision_log.md`。

## DEC-012 — 2026-07-23

### Status

accepted

### Decision

接受 attempt `20260723T101039+0800` 为一次范围内的真实产品 AI 补证实验：关闭 `ASM-PROD-001`，但将 `PATH-DEV-001` 判为 `inconclusive`，主报告不准入 confirmed finding。

### Context

网络隔离恢复后，系统只执行一次获准 `.invalid` DeepLink。URI 解析到 `SchemaActivity`，执行完成；同一 marker 出现在 Flutter `onNotificationOpened` 的 `eurl` 中，证明外部输入到达应用路由层。现有日志既未观察到 `WebView.loadUrl` marker，也未观察到明确 guard rejection。

### Options considered

因 source 可控直接确认漏洞；因 sink 零命中直接判 false positive；按 Judge 证据门保留 `inconclusive`，同时承认 AI Intent 产生了 Judge 实际引用的新证据。选择第三项。

### Evidence

`prototype/scn-001/evidence/20260723T101039+0800/evidence_intent.json`、`execution_record.json`、`runtime/am_start.txt`、`runtime/logcat_filtered.txt`、`runtime/marker_counts.txt`、`judge_result.json` 和 `confirmed_report.json`。

### Consequences

`ASM-PROD-001` 通过；confirmed 报告保持零 finding，并在附录列出 `PATH-DEV-001` 的证据缺口。新增 `OBS-DEV-001` 作为 guard/sink observe-only 可见性的阻塞实验；`ASM-PROD-003` 仍未验证。

### Invalidation condition

Intent 字段被证明来自固定脚本而非候选分析；source 日志无法与本次 marker/run 对应；Judge 未实际使用该证据；或后续发现该日志不是应用路由层接收事件。

### Documents affected

`01_product_brief.md`、`02_vertical_slice.md`、`decision_log.md`。

## DEC-013 — 2026-07-23

### Status

accepted

### Decision

将本周交付范围收敛为 Android 静态扫描器 M0，并以 `SCN-STATIC-001 研发提交 APK 到获得剪枝后的静态报告` 取代 `DEC-007` 的动态场景作为当前实现入口。动态设备、AI Intent、ADB/Frida 和运行时 Judge 只保留兼容数据字段，本轮不设计。

### Context

用户要求当前完成扫描器组合与整体技术设计，本周落地静态扫描器，后续动态能力仅预留。原产品 brief 与切片仍把动态补证设为 MVP 主链路，与当前交付顺序冲突。

### Options considered

继续优先实现动态闭环；同时设计静态和动态平台；先冻结静态纵切并让数据契约可扩展。选择第三项，以获得本周可执行路径且不把未确定的动态控制流固化进架构。

### Evidence

用户 2026-07-23 的目标说明；现有 `DEC-008` 至 `DEC-012` 证明动态研究已有独立证据，但不要求它成为静态 M0 的运行依赖。

### Consequences

重写 `01_product_brief.md` 与 `02_vertical_slice.md` 的当前范围，创建 `03_system_design.md`、`04_acceptance_plan.md`；旧动态证据继续有效但被列为 deferred，不删除、不改写。

### Invalidation condition

用户明确要求本周静态交付必须同时包含真实设备补证，或静态 finding 契约无法向后兼容动态证据等级。

### Documents affected

`01_product_brief.md`、`02_vertical_slice.md`、`03_system_design.md`、`04_acceptance_plan.md`、`decision_log.md`。

## DEC-014 — 2026-07-23

### Status

accepted

### Decision

静态 M0 采用“Manifest 薄解析器 + JADX CLI + Semgrep CE + AppShark 隔离 Worker + 自研 Normalizer/Static Judge”的模块化组合；本周部署为模块化单体和 fast/deep 两类子进程池。MobSF 不进入运行主链路，也不复制其内部模块；不分叉三种上游核心引擎。

### Context

目标同时要求 Semgrep 级吞吐、AppShark 级污点路径和低维护成本。AppShark 更符合安全/平台团队使用的深扫引擎，而不是普通 Android 研发可直接理解的产品；研发需要统一入口、统一状态和修复导向报告。

### Options considered

MobSF + AppShark；JADX + Semgrep + AppShark；合并/分叉三者源码；只使用 AppShark。选择第二项，并用 adapter 隔离实现：MobSF 平台过重且 GPL-3.0；Semgrep CE 适合快扫但不提供跨函数 CE 污点；AppShark 适合深扫但原生规则/输出门槛高。

### Evidence

AppShark 官方规则/参数/结果文档；Semgrep 官方文档说明 CE 为单函数分析，跨函数/跨文件属于 Semgrep Code；JADX 官方说明反编译不能保证 100%；本地 `EXP-APPSHARK-001` 在 JDK 11 构建 commit `60ab8911eabd6b93c0967dbcf634468d274402b0` 并对双夹具产出路径。

### Consequences

研发只接触 `ampkit scan` 和统一 `FindingEnvelope`；AppShark 每 APK 一个进程、按规则批次执行。将来可替换任一引擎而不改变稳定契约。生产微服务拆分必须由实际并发/隔离证据触发。

### Invalidation condition

代表 APK 证明 AppShark 无法在可接受资源内稳定工作；Semgrep/JADX 快扫 coverage 不足；或经许可证审查后复用完整 MobSF 服务能显著降低总维护成本且不污染产品边界。

### Documents affected

`01_product_brief.md`、`02_vertical_slice.md`、`03_system_design.md`、`04_acceptance_plan.md`、`decision_log.md`。

## DEC-015 — 2026-07-23

### Status

accepted

### Decision

finding 身份和跨引擎联动使用 APK SHA-256、DEX/Jimple 类与方法语义锚点及引擎原生 anchor；JADX 文件/行号仅作展示。剪枝分成数据流可达性与 guard 有效性两道门，单纯出现 sanitizer/allowlist API 不得自动判安全；M0 使用 `actionable_static/needs_review/suppressed/inconclusive`，保留 `confirmed` 给未来动态证据。

### Context

原方案假设 Semgrep 文件行号可动态生成 AppShark 定向规则，且路径经过 sanitizer 调用即可丢弃。上游能力和本地实测均表明 AppShark 使用 Jimple 方法/SSA 变量，JADX 行会随反编译变化；未建模 guard 时漏洞/安全双夹具都会产生 taint path。

### Options considered

继续以行号为主键；只依赖 AppShark sanitizer；使用语义锚点并由独立 Static Judge 验证 guard 控制流。选择第三项。

### Evidence

`prototype/static-scanner/evidence/20260723T130938+0800/smoke_summary.json` 及双夹具 raw results。两次扫描都产生 `DeepLinkWebView` 路径；AppShark 还在 app-label 异常时返回 exit code 0，说明包装器必须执行完成性验证。

### Consequences

Semgrep 只选择预审场景规则，不按命中行启动 AppShark；Static Judge 需验证 tainted value、条件结果、分支方向、fail-closed 和 dominance；坐标映射失败只影响显示，不得丢失 finding。

### Invalidation condition

上游提供稳定、版本化且可跨工具验证的 DEX instruction/source map；或 guard evaluator 实验表明当前静态证据无法安全自动抑制，届时所有 guard 路径降级为 `needs_review` 而不是恢复不安全剪枝。

### Documents affected

`01_product_brief.md`、`02_vertical_slice.md`、`03_system_design.md`、`04_acceptance_plan.md`、`decision_log.md`。

## DEC-016 — 2026-07-23

### Status

accepted

### Decision

接受 `SCN-STATIC-001` 的首个可执行纵切作为 Static M0 基线：Semgrep 事实门控只选择预审的 `DeepLinkWebView` 批次，AppShark 每 APK 最多启动一个进程，Static Judge 独立验证 guard 后输出静态 verdict。门控召回的“100%”只适用于当前四夹具、4 条 always-on 有效路径；不得外推到其他 Android 形态。性能门与 coverage 门分开判定：时延可以 PASS，但任何 JADX/Semgrep 降级必须继续输出 `COMPLETED_PARTIAL`。

### Context

实现后的四夹具回归正确区分漏洞、有效 allowlist、忽略 guard 返回值和错误分支；代表 APK 的 5 次冷缓存和 5 次热缓存均在 5 分钟内完成 AppShark，但同一 APK 暴露了真实反编译与解析 coverage gap。如果把时延达标等同于完整扫描，研发会误读降级结果；如果因局部 parse warning 否定已经完成的性能测量，又会混淆两个独立质量门。

### Options considered

用双微型夹具声称 5 分钟达标；遇到 fast coverage 降级直接跳过 deep；分别记录时延 PASS 与 coverage PARTIAL，并强制 deep。选择第三项。

### Evidence

- `evidence/e2e/20260723T163107+0800/`：双夹具 E2E、契约与自包含 guard 源码证据；
- `evidence/e2e/runtime-smoke-20260723T164133+0800/`：项目内固定 AppShark 运行时在独立空缓存下完成 path=1；
- `evidence/e2e/static-slice-20260723T160045+0800/summary.json`：always-on 4 条路径、gated 召回 4 条，四类 verdict 正确且每 APK 一个 AppShark 进程；
- `evidence/faults/faults-20260723T160828+0800/summary.json`：JADX、Semgrep、timeout、损坏结果四类故障无静默安全结论；
- `evidence/perf/perf-20260723T160916+0800/metrics.json`：代表 APK 冷 partial/full P95 为 54.757/193.688 秒，5 冷 + 5 热、AppShark 均完整；JADX 85 个错误和 Semgrep 11 个 parse warning 被保留为 coverage gap。

本次静态夹具重建后，当前 APK SHA-256 已冻结在 `02_vertical_slice.md` 和 `04_acceptance_plan.md`；`00_idea_brief.md` 中旧哈希属于先前动态实验的历史证据，不改写。

### Consequences

本次请求的门控召回、guard 剪枝和 5 分钟目标可以标为 PASS。总验收 Exit 仍保持未满足：OOM/恶意 ZIP、双 JADX 参数位置稳定性、全维度 cache invalidation、SBOM/license 与扩展回归集尚未完成。标准 APK 报告不得从 `COMPLETED_PARTIAL` 提升为完整或安全。

### Invalidation condition

新增回归夹具出现 always-on 路径而 gated 漏掉；guard 反例被 `suppressed`；代表硬件上的冷 P95 超过阈值；或发现 AppShark completion marker 不能证明所选规则实际完成。

### Documents affected

`02_vertical_slice.md`、`04_acceptance_plan.md`、`decision_log.md`。

## DEC-017 — 2026-07-24

### Status

accepted

### Decision

将 `Intent 注入 / Intent 重定向` 定义为 Static M0 主干上的下一场景 `android.intent-redirect`，而不是替换已有 `android.deeplink-webview` 纵切。主干继续采用 APK-only、Manifest/JADX/Semgrep heuristic/AppShark/Static Judge 的证据链；JADX 的调用上下文或未来 CFG/call graph 进入 AMPKIT Context Graph/Anchor Store，用于关联、解释和 AI 复核，不作为 AppShark 的外部 IR。AI 不构建或拥有底层图谱事实，只做受控查询、误报裁剪说明和修复建议。

### Context

用户要求只做 APK，并提出 JADX 提供反编译代码、类/方法索引、调用点上下文，AppShark 做深度跨函数污点，Semgrep 作为可选 heuristic，Anchor 以 class/method/api/engine anchor 为核心。同时用户希望把需求1与本地博客中解决的问题拼接，确定主干逻辑和可选功能。

### Options considered

用 Intent 重定向替换当前 M0；把 AI/JADX 全量 CFG 作为 AppShark 前置图谱；把 Intent 重定向作为同一静态主干的新 scenario-pack。选择第三项，因为它复用已验证的一键扫描、证据准入、失败语义和报告契约，同时避免魔改 AppShark IR 与把 AI 放进事实源。

### Evidence

`01_product_brief.md`、`02_vertical_slice.md`、`03_system_design.md` 和 `04_acceptance_plan.md` 已冻结并部分验证 `android.deeplink-webview` 静态纵切；`Blog_ample-mermory-product_v2_0714.md` 证明长期问题是“Fact 不等于漏洞、Agent 不直接行动、Judge 做证据准入”；当前代码 `ampkit_static/pipeline.py` 已实现单场景静态流水线但硬编码 scenario/rule/guard，需要先泛化 scenario-pack。

### Consequences

需求1的落地顺序是先抽象 scenario-pack，再新增 `IntentRedirect` AppShark 规则、Semgrep heuristic、Intent guard evaluator 和四夹具验收。动态设备、AI Intent、Blackboard Scheduler 与运行时 `confirmed` 仍为可选后续层。任何 Intent 重定向 finding 必须保留稳定 semantic/engine anchor；JADX line 只能展示。

### Invalidation condition

如果 AppShark 无法表达 Intent 对象跨函数 source-to-sink，或 guard evaluator 无法安全证明 package/component/permission 防护，则该场景只能输出 `needs_review/inconclusive`，不得升级为 actionable 或 suppressed 自动结论；若未来实验证明外部图谱能稳定增强 AppShark 且不破坏其语义，再重新评估图谱接入。

### Documents affected

`01_product_brief.md`、`03_system_design.md`、`04_acceptance_plan.md`、`decision_log.md`。

## DEC-018 — 2026-07-28

### Status

accepted

### Decision

接受 AppShark 对混淆 APK 污点分析失效为已知限制，采用三层降级策略：补丁后的 AppShark（secondary）+ heuristic fallback（现有）+ 未来 FlowDroid/LLM 引擎（primary）。补丁代码位于 `appshark-patches/`，三处修改：ExitTrap 抛异常不取消 coroutine、newFunctionSignature 容错返回 placeholder、AnalysisLoop per-method 错误隔离。

### Context

两个实测 APK 的 AppShark 污点分析均产出 0 taint paths。根因是 HelperKt.newFunctionSignature() 遇格式异常 Jimple 签名触发 System.exit(-7)，ExitTrap 拦截后取消整个分析 coroutine，导致 analyzers:0 → SecurityInfo 空。3 个 taint-path 场景（deeplink-webview、intent-redirect、provider-risk）全部退化为 heuristic-only。

### Options considered

放弃 AppShark 换用 FlowDroid；不修 AppShark 只靠 heuristic；补丁 AppShark 降级为 secondary 并引入新引擎。选择第三项，保留已有投资同时开放替代路径。

### Evidence

`security-assessment-report.md` §2.1 根因链分析；`appshark-patches/ExitTrap.patch.kt`、`newFunctionSignature.patch.kt`、`AnalysisLoop.patch.kt`。

### Consequences

AppShark 补丁后可恢复基础能力但定位为 secondary；primary taint 分析能力需引入 FlowDroid 或 LLM 引擎；heuristic fallback 继续作为最后手段。taint-path 场景的 findings 在补丁前全部标注 `evidence_type: static_heuristic_no_taint_path`。

### Invalidation condition

补丁后 AppShark 在混淆 APK 上仍产出 0 taint paths，或补丁引入新的安全分析错误。

### Documents affected

`decision_log.md`、`06_m1_acceptance.md`（待创建）。

## DEC-019 — 2026-07-28

### Status

accepted

### Decision

采用三层文档治理模型：冻结层（00-05，不改）、活文档层（decision_log.md / scenario-pack.json / skills-lock.json，只追加/版本递增）、新里程碑层（06_m1_acceptance.md / 07_m2_spec.md / 08_m3_spec.md / 09_coverage_taxonomy.md，新建引用冻结文档）。新架构设计文档（security-assessment-report.md 等）不直接成为项目文档，而是作为 spec 的输入素材。

### Context

用户提出新设计如何进入原有 idea-spec-implement-check 工作流。原有文档 00-05 已冻结为 M0 历史记录，新设计需要进入但不破坏已有结构。

### Options considered

修改冻结文档加入新设计；新建设计文档替代旧文档；三层分离，冻结不变、追加决策、新建里程碑。选择第三项。

### Evidence

`closed-loop-dev-playbook.md` §0 文档分层模型；现有 00-05 文档的 frozen 标记。

### Consequences

00-05 永远是 M0 基线；新能力从 06 开始编号；decision_log 持续追加；scenario-pack 版本递增。

### Invalidation condition

冻结文档需要因新架构做实质性修改（非追加），或三层模型导致文档碎片化无法追踪。

### Documents affected

`decision_log.md`、后续所有新里程碑文档。

## DEC-020 — 2026-07-29

### Status

accepted

### Decision

去掉真机运行（Frida/ADB/设备），全量静态。两个后果：(1) FlowDroid 从后期可选升级为 Phase 1 必选——没有 Frida 做运行时 taint，FlowDroid 就是唯一的自动化 taint 引擎，LLM 做手动 taint 追踪互补；(2) Verdict 最高级别为 `proven`（static taint path 确认），不再保留 `confirmed`（runtime PoC 验证），Guard 验证由 LLM 读代码判断而非 Frida 运行时绕过测试。

### Context

19 个 spec 中 95% 本来就是纯静态。唯一涉及真机的部分是 Frida 动态验证（Spec-006 中原计划用于高风险 finding 的运行时确认）和 `confirmed` verdict（需要 runtime PoC）。去掉真机后：FlowDroid 成为唯一自动化 taint 引擎（LLM 互补），Guard 验证改用 LLM 读代码（准确率 90%+，覆盖率 100%——所有 guard 代码都能读，Frida 只能 hook 约 70%）。

### Options considered

保留 Frida 作为可选验证层；完全去掉真机，FlowDroid 必选 + LLM Guard 验证；用模拟器替代真机。选择第二项，因为去掉真机后唯一的变化是 FlowDroid 升为必选和 verdict 去掉 confirmed，工作量不变，准确率不降反升（LLM 读代码覆盖率 > Frida hook 覆盖率）。

### Evidence

`full-capture-strategy.md` §场景覆盖矩阵和 §Guard 验证设计；现有 pipeline 全部基于 APK-only 静态分析（DEC-013 冻结）；Frida hook 覆盖率约 70%（受限于混淆和 native code），LLM 代码阅读覆盖率 100%（所有 Java 代码都能读）。

### Consequences

FlowDroid 集成从 Phase 4（Spec-019 可选）提前到 Phase 1（与 AppShark 补丁并行），工作量不变（3-5 天）；Verdict 四级：proven / suppressed / needs_review / heuristic_only / not_seen（无 confirmed）；Guard 验证改为 LLM 读代码判断，不再需要 Frida 运行时绕过测试；所有涉及 Frida/ADB/设备 的代码和文档标记为 excluded。

### Invalidation condition

需要运行时验证才能区分的 finding（如 native code 中的 taint path）无法通过纯静态手段确认，且占比超过 10%。

### Documents affected

`specs/00-master-pipeline.md`、`08_m3_spec.md`、`06_m1_acceptance.md`。

## DEC-021 — 2026-07-31

### Status

accepted; supersedes DEC-020 中关于 LLM taint/guard 准确率与覆盖率的推断

### Decision

LLM 输出只能作为 `static_llm_analysis` / gap 线索，不能计入形式化 taint
path，也不能仅凭 `guard_found` 产生 `proven` 或 `suppressed`。Guard 使用与
结构化 evaluator 对齐的逐项证明义务；LLM 即使声称全部满足，状态仍为
`seen_not_proven`。真实 APK 召回、taint coverage 和 guard coverage 在建立
人工真值分母前不得发布为实测百分比。

FlowDroid source/sink 定义优先使用不可被业务混淆影响的 Android/Java SDK
API，并按选中 scenario 收窄 sink 集。`0 path` 必须区分：未命中
source/sink、完整无流、callgraph/propagation timeout、OOM、type error 和
IFDS solver exception；任何未完成状态均不得解释为安全。

### Context and evidence

2026-07-31 对 BeautyBox 5.1.5 的定向 WebView 复验中，配置为 16 个 SDK
source 和 1 个 SDK sink，运行时命中 123 个 source、1 个 sink，callgraph
为 288,881 edges。FlowDroid 2.15.1 的 CHA IFDS worker 抛出
`NullPointerException`，但进程仍返回 exit code 0 并打印 0 leaks。由此证明
仅依赖 exit code 或 path count 会制造错误负结论，且“混淆导致定义完全无法
匹配”不是这次失败的原因。

### Consequences

- LLM guard 响应改为 scenario-specific structured obligations，并强制需要
  formal evaluator。
- FlowDroid stage 输出定义清单、运行时命中数、callgraph 指标、
  `zero_path_reason` 和逐算法 attempt 摘要。
- 冻结夹具召回与真实 APK 指标分开发布；前者不能外推后者。
- DEC-020 的“LLM 准确率 90%+、覆盖率 100%、准确率不降反升”不再作为
  产品或验收承诺。

### Invalidation condition

建立了覆盖主要混淆/反射/多 DEX 形态的公开真值语料，并通过可复现实验获得
显著不同的真实 APK 指标；或引入了能够形式化验证 guard 的新分析器。

### Documents affected

`08_m3_spec.md`、`09_coverage_taxonomy.md`、
`specs/00-master-pipeline.md`、LLM/FlowDroid adapters。

## DEC-022 — 2026-07-31

### Status

accepted; extends DEC-021 with solver fallback strategy

### Decision

FlowDroid 2.15.1 的 IFDS solver 在多个真实 APK 上存在系统性 bug：
`FastSolverLinkedNode.getPathLength()` 的 `targetVal=null` NPE、
`FlowInsensitiveSolver.processExit()` 的 `targets=null` NPE、以及
`constructCallgraph()` 的 `ArrayIndexOutOfBoundsException`。三种 bug
均属于同一根因：IFDS solver 对特定 APK 结构（混淆、多 DEX、大量回调）
缺少 null guard。

应对策略：
1. **solver_exception 触发 break**：当 CHA 检测到 solver exception 时，不再
   继续尝试 RTA/SPARK（同一 solver 代码会出同一 bug），而是直接 break 到
   fallback。
2. **nocallbacks + onecomponentatatime fallback**：跳过回调分析并逐组件
   分析，可减少 IFDS 问题规模，在部分 APK 上规避 NPE。代价是遗漏跨组件
   flow（对 deeplink 场景影响较小）。
3. **fixture APK 验证**：FlowDroid 在小 APK（≤12K）上可产出完整 taint
   path，已验证 deeplink-webview（2 paths）和 intent-redirect（1 path）
   两个 scenario。
4. **大 APK 仍为 inconclusive**：BeautyBox、Magisk 等大 APK 在所有
   solver 配置下均有 exception，需升级 FlowDroid 至 3.x（含 NPE fix）。

### Context and evidence

- `ampkit-double-branch-sample.apk`：12K，CHA，2 leaks，8s
- `intent-redirect/vulnerable.apk`：8K，CHA，1 leak，6s
- `BeautyBox_5.1.5.apk`：46M，CHA solver NPE，nocallbacks 仍 AIOOB
- `Magisk-v30.7.apk`：11M，CHA solver NPE，nocallbacks 仍 AIOOB
- `android-orgsandrobdrony-0.apk`：8M，809K edges，>10min 未完成

### Consequences

- FlowDroid adapter 新增 `--nocallbacks --onecomponentatatime` fallback
- `flowdroid_runtime_diagnostics` 新增 `ArrayIndexOutOfBoundsException`
  检测
- solver_exception 不再触发 RTA/SPARK 重试（无效）
- 31/31 测试通过

### Invalidation condition

FlowDroid 3.x 或补丁版本修复 IFDS solver NPE，使大 APK 可正常完成分析。

### Documents affected

`ampkit_static/flowdroid_adapter.py`、`tests/test_llm_guard_and_flowdroid.py`

## DEC-023 — 2026-07-31

### Status

accepted

### Decision

FlowDroid XML 中每个 `<Source>` 独立生成一条 taint path，而非每个 `<Result>` 只取第一个 Source。`parse_flowdroid_xml()` 解析每个 `<Source>` 内的 `<TaintPath>/<PathElement>` 子元素作为传播步骤，不再将 `path` 设为空列表。`normalize_flowdroid_results()` 的 `target` 字段使用 PathElement 的 `method->access_path` 格式，并新增 `path_nodes` 字段保留完整的结构化 PathElement 数据（statement、method、access_path）。

### Context

FlowDroid 的 XML 输出格式中，一个 `<Result>` 包含一个 `<Sink>` 和多个 `<Source>`。旧代码仅取 `sources[0]`，丢弃同一 Sink 的其他 Source。实测 `verify-fix8` 的 deeplink-webview 结果有 4 个 `<Result>` 和 10 个 `<Source>`，旧代码只产出 5 条路径（丢失 50%），新代码产出 10 条。同时，旧代码将 `path` 设为空列表（注释称"FlowDroid XML doesn't include intermediate steps"），但实际 XML 中每个 `<Source>` 包含 `<TaintPath>` 及其 `<PathElement>` 子元素，描述了完整的污点传播链。

### Options considered

1. 继续每个 Result 只取第一个 Source，并忽略 TaintPath 子元素
2. 将所有 Source 合并为一条聚合路径
3. 每个 Source 独立生成一条路径，解析 TaintPath 子元素作为传播步骤

选择第三项。理由：每个 Source 代表独立的污点入口，合并会丢失 Source 维度的区分性；TaintPath 是 FlowDroid 提供的精确传播信息，不应丢弃。

### Evidence

- `tmp/verify-fix8/stage/android.deeplink-webview/flowdroid_results.xml`：4 个 Result，10 个 Source，每个 Source 有 2-8 个 PathElement
- `tmp/flowdroid-adapter-intent-redirect-20260731/flowdroid_results.xml`：1 个 Result，1 个 Source，2 个 PathElement（getIntent → startActivity）
- `tmp/verify-fix9/stage/android.deeplink-webview/flowdroid_results.xml`：5 个 Result，13 个 Source（旧代码丢失 8 个 Source）

### Consequences

- `parse_flowdroid_xml()` 为每个 Source 生成独立 result dict，包含完整的 TaintPath PathElement 数据
- `normalize_flowdroid_results()` 的 `target` 字段包含实际传播步骤（不再是空列表或 [source, sink] 占位符）
- `path_nodes` 字段保留结构化 PathElement 数据，供下游 JADX 映射和 LLM prompt 使用
- 31/31 测试通过

### Invalidation condition

FlowDroid XML 格式变更导致 PathElement 不再嵌套在 Source 内，或同一 Source 的 TaintPath 不再代表从该 Source 到 Sink 的完整传播链。

### Documents affected

`ampkit_static/flowdroid_adapter.py`、`decision_log.md`

## DEC-024 — 2026-07-31

### Status

accepted

### Decision

Taint path 节点映射到 JADX 反编译源码上下文：每个节点从 Jimple 方法签名中提取类名、方法名，定位对应的 JADX `.java` 文件，并在源文件中查找方法行号。映射结果通过 `taint_path_mapped` 字段写入 finding dict，同时通过 `path_nodes` 字段写入 evidence chain 的 `taint_propagation` 步骤。`_build_path_node_context()` 为每个节点生成短标签（如 `Uri.getQueryParameter()`、`Activity.startActivity()`、`[branch]`）。

### Context

旧代码中 `taint_path` 字段存储原始 Jimple 字符串（如 `<ClassName: void method(Args)>->$local_var`），evidence chain 的 `taint_propagation` 步骤仅传递原始列表，无任何源码上下文。LLM 和人工审查者无法从 Jimple 字符串直接理解数据流语义，需要将 Jimple 节点映射到人类可读的 JADX 源码位置。

### Options considered

1. 保持 taint_path 为原始 Jimple 字符串，不做映射
2. 仅在 report 渲染时做映射，不写入 finding dict
3. 在 finding dict 和 evidence chain 中都写入映射结果

选择第三项。理由：finding dict 中的结构化映射数据可供下游所有消费者（report、LLM、cross-validation）使用；evidence chain 中的 `path_nodes` 带短标签使得审计追溯链更可读。

### Evidence

- `map_taint_path_to_source()` 对 `verify-fix8` 的 10 条路径均正确映射：class_name、method_name、source_file、line_number 全部填充
- `verify-fix8` Path 0 的 6 个节点映射结果：`MainActivity.onCreate():14`，操作标签为 `← Uri.getQueryParameter()` → `← StringBuilder.append()` → `← StringBuilder.toString()`
- `flowdroid-adapter-intent-redirect` 的 2 个节点映射结果：`JumpActivity.onCreate():9`，操作标签为 `← JumpActivity.getIntent()` → `→ JumpActivity.startActivity()`

### Consequences

- `pipeline.py` 新增 `map_taint_path_to_source()` 函数，带源文件缓存避免重复 I/O
- `judge()` 在 finding dict 中写入 `taint_path_mapped` 和 `path_nodes` 字段
- `evidence_chain.py` 的 `taint_propagation` 步骤包含 `path_nodes` 结构化数据
- `_build_path_node_context()` 生成短标签，用于 evidence chain 和 LLM prompt

### Invalidation condition

JADX 反编译输出格式变更导致方法行号映射不可靠，或 Jimple 方法签名中不再包含可解析的类名和方法名。

### Documents affected

`ampkit_static/pipeline.py`、`ampkit_static/evidence_chain.py`、`decision_log.md`

## DEC-025 — 2026-07-31

### Status

accepted

### Decision

LLM prompt 包含 taint analysis paths 作为结构化数据流证据。`build_scenario_prompt()` 新增可选 `taint_paths` 参数，`_build_taint_path_section()` 将每条路径渲染为传播链（含类名、方法名、源文件、行号、taint 变量和操作标签）。`run_llm_analysis()` 和 `run_llm_multi_scenario()` 通过 `taint_paths_per_scenario` 参数传递 FlowDroid + AppShark 路径。Pipeline 在 LLM 调用前收集 taint paths 并传入。

### Context

DEC-020 将 LLM 定位为 taint 互补引擎和 guard 验证器，但旧 prompt 仅提供源码文件和漏洞模式描述，不包含任何数据流证据。LLM 需要在没有 taint path 的情况下从源码中搜索 source→sink 链，容易产生误判和遗漏。提供结构化 taint path 证据后，LLM 可以直接在已知数据流上验证 guard 有效性，而非搜索可能不存在的数据流。

### Options considered

1. 不在 LLM prompt 中提供 taint path，LLM 纯粹从源码分析
2. 仅提供原始 Jimple 字符串作为 taint path
3. 提供结构化 taint path 映射和操作标签

选择第三项。理由：原始 Jimple 字符串对 LLM 不可读；结构化映射（类名.方法名():行号 + 操作标签）让 LLM 能直接定位代码位置并理解数据流语义。注意：LLM 的 guard 分析结论仍受 DEC-021 约束——LLM 声称 guard 存在时状态仍为 `seen_not_proven`，不能仅凭 LLM 产生 `proven` 或 `suppressed`。

### Evidence

- `_build_taint_path_section()` 对 `verify-fix8` 的路径渲染示例：
  ```
  Path 1 (engine: FlowDroid):
  Propagation chain:
    → dev.ampkit.fixture.vulnerable.MainActivity.onCreate():14 (...) [taint: $r6] ← Uri.getQueryParameter()
    → dev.ampkit.fixture.vulnerable.MainActivity.onCreate():14 (...) [taint: $r7] ← StringBuilder.append()
    → dev.ampkit.fixture.vulnerable.MainActivity.onCreate():14 (...) [taint: $r6] ← StringBuilder.toString()
    → dev.ampkit.fixture.vulnerable.MainActivity.onCreate():14 (...) [taint: $r6] → Activity.startActivity()
  ```
- `flowdroid-adapter-intent-redirect` 的路径渲染示例：
  ```
  Path 1 (engine: FlowDroid):
  Propagation chain:
    → dev.ampkit.fixture.vulnerable.JumpActivity.onCreate():9 (...) [taint: $r0] ← JumpActivity.getIntent()
    → dev.ampkit.fixture.vulnerable.JumpActivity.onCreate():9 (...) [taint: $r0] → JumpActivity.startActivity()
  ```
- `taint_paths_per_scenario` 从 FlowDroid + AppShark 合并结果中收集，在 LLM 调用前构建

### Consequences

- `build_scenario_prompt()` 新增 `taint_paths` 参数，向后兼容（None 时不添加 taint section）
- `_build_taint_path_section()` 最多渲染 10 条路径，每条最多显示 30 个节点
- `_short_operation_label()` 从 Jimple statement 生成可读标签（`←` 表示赋值/读取，`→` 表示调用/写入，`[branch]` 表示分支）
- `run_llm_analysis()` 和 `run_llm_multi_scenario()` 新增 `taint_paths`/`taint_paths_per_scenario` 参数
- Pipeline 在 LLM 调用前从 `flowdroid_combined_paths` 和 `appshark_combined_raw` 构建 `taint_paths_per_scenario`
- LLM 的 guard 分析仍受 DEC-021 约束，taint path 证据仅作为分析辅助，不改变 verdict 准入规则

### Invalidation condition

LLM 在有 taint path 证据时产生比无证据时更多的误判（guard 误判为有效），或 taint path 证据的 token 开销超过 LLM 上下文窗口的 50%。

### Documents affected

`ampkit_static/llm_adapter.py`、`ampkit_static/pipeline.py`、`decision_log.md`

## DEC-026 — 2026-07-31

### Status

accepted; supersedes DEC-020 中关于 proven 需要 ≥2 引擎的规则

### Decision

`proven` 判定不再依赖引擎票数（≥2 engines），改为按四个独立证据维度计分：

1. **暴露面 (exposure)**：入口点是否可达？（exported、browsable、component_exported）
2. **数据流 witness (dataflow)**：是否存在从 source 到 sink 的污点路径？传播步骤数是否足够？
3. **Guard 证明 (guard)**：漏洞是否未被缓解？no guard = 2，proven guard = 0
4. **分析完整性 (completeness)**：分析是否完整完成？无错误/超时

每个维度 0-2 分，总分 0-8。`proven` 要求：dataflow ≥ 2、guard ≥ 2、completeness ≥ 2、exposure ≥ 1、total ≥ 6。

### Context

旧规则 `len(engines) >= 2` 作为 proven 的必要条件，存在根本缺陷：两个引擎（FlowDroid + AppShark）可能共享相同的调用图、SDK stub 或 Android 生命周期建模缺陷。例如，两者都使用 Soot 的 CHA/SPARK 调用图，都依赖相同的 Android SDK 桩代码，都无法正确处理混淆后的反射调用。在这种共享缺陷下，两个引擎的"一致"并不比一个引擎提供更多独立证据。

正确的做法是按独立证据维度计分：暴露面（manifest 分析）、数据流（taint engine）、guard 证明（源码分析）和分析完整性（运行时诊断）是真正独立的维度，不共享底层建模缺陷。

### Options considered

1. 保留 ≥2 引擎规则，增加维度补充
2. 完全去掉引擎计数，改为纯维度计分
3. 维度计分 + 引擎计数作为额外加分项

选择第二项。理由：引擎计数在维度计分中不再提供独立信息——如果两个引擎共享调用图缺陷，它们在 dataflow 维度上的得分应该相同（因为底层证据相同），维度计分已经正确反映了证据质量。加入引擎计数作为额外加分反而会引入虚假独立性。

### Evidence

- 单引擎 FlowDroid 在意图重定向场景中产出完整的 taint path（5 步传播），暴露面=2、数据流=2、guard=2、完整性=2，总分=8/8 → 旧规则判 needs_review（1 引擎），新规则判 proven
- 未导出组件的 taint path：暴露面=0，总分=6/8 → needs_review（正确降级：即使有 taint path，入口不可达则不应判 proven）
- 31/31 测试通过

### Consequences

- `grade_verdict()` 不再使用 `len(engines)` 作为 proven 判定条件
- 新增 `compute_evidence_dimensions()`、`score_exposure()`、`score_dataflow()`、`score_guard()`、`score_completeness()` 函数
- `verdict_grading` 元数据包含 `evidence_dimensions`（四维分数和理由）和 `total_score`
- `confidence` 根据总分自动调整：≥7=high、≥4=medium、<4=low
- 单引擎 finding 在所有维度满足时可达 proven（之前永远 needs_review）
- 旧 DEC-020 的"proven 需要 ≥2 引擎"规则被本决策取代

### Invalidation condition

实验证明单一维度的高分之间存在系统性关联（例如，taint engine 的数据流得分与调用图质量强相关，导致 dataflow=2 与 completeness=2 并不独立），需要引入额外的独立性度量或修正。

### Documents affected

`ampkit_static/evidence_chain.py`、`decision_log.md`

## DEC-027 — 2026-07-31

### Status

accepted; clarifies coverage semantics and extends DEC-021/DEC-025

### Decision

目录解析、detector 配置、分析完成和证据确认分开计量。`70/70 resolved`
只表示 taxonomy 的 70 行均有目录状态，不表示污点覆盖、证据覆盖或真实漏洞
召回率 100%。完整覆盖门改用 `coverage_contract_pass`，并单独输出
`configured_taint_engine_gaps` 与 `taint_evidence`。

Layer B/C/H 的 19 项不再一律视为强制 taint：

- 14 项要求 source-to-sink witness：B01/B02/B03/B05、C01-C04、H01-H06；
- B04/B06/C06/C07 是结构/能力暴露类，taint 只用于增强；
- C05 是 Manifest 暴露类。

LLM 定位为机器证据的语义 reviewer，而不是与 FlowDroid 同证据等级的形式化
污点引擎。即使 0 path，也向 prompt 注入 selector、Semgrep
source/sink/guard facts、FlowDroid/AppShark 完成诊断和精确源码锚点。LLM
可以提供 path review、no-path triage 和 gap hypothesis，但 LLM-only 输出
不能产生 `static_taint_path`、`proven` 或 `suppressed`。

### Context

当前 scenario-pack 仅 B01、B02、C01 三个粗粒度场景具有 AppShark rule 和
FlowDroid sink signature；其余 11 个 taint-required 项仍为 pattern/heuristic
候选。旧 detection matrix 仅检查 Manifest/Semgrep 完成性，仍会将所有 70 项
标为 resolved，因此无法证明相应证据强度已经覆盖。

旧 LLM prompt 已注入非空机器路径，但路径为 0 时只剩 Manifest 和按正则挑选
的源码，不包含 Semgrep anchors、selector 原因或 FlowDroid solver
diagnostics，无法可靠区分“完整无流”和“传播失败”。

### Consequences

- `full_validation.py` 输出 item-level `analysis_requirement`、
  `evidence_status`、`observed_evidence_types` 和四层覆盖汇总；
- `verify_full_static.py` 对新证据包校验 `coverage_contract_pass`；
- LLM prompt 在有路径和无路径两种状态下都包含 bounded intermediate
  evidence，并优先读取事实锚点文件；
- 报告明确区分目录解析和污点证据；
- 用户 37 项清单与内部 70 项 taxonomy 仍需建立 crosswalk，未建立前不得称
  用户清单全覆盖。

### Invalidation condition

引入能够为结构类项目提供等价形式化 witness 的分析器，或 37 项清单/70 项
taxonomy 被统一为新的版本化检测契约。

### Documents affected

`10_goal_scope_taint_llm.md`、`README.md`、
`ampkit_static/full_validation.py`、`ampkit_static/llm_adapter.py`、
`ampkit_static/pipeline.py`、`scripts/verify_full_static.py`、
`scripts/render_static_html_report.py`。

## DEC-028 — 2026-08-11

### Status

proposed

### Decision

引入 `callgraph_verified_llm` 证据级别：LLM 产出结构化方法签名，用已有的 Callgraph/Jimple 数据验证可达性，验证通过的 finding 获得 `dataflow=1`（而非 0），从而打破"引擎不可靠 → LLM 填补 → LLM 不可靠 → 降级 LLM"的循环。

核心思想：LLM 的 taint trace 不直接升级为 evidence，而是通过 Callgraph 结构验证来间接升级。验证层级：
- `callgraph_verified`：LLM 产出的每条边 (A→B) 都在 Callgraph 中找到 → dataflow=1
- `jimple_verified`：源方法和汇方法在 Jimple 中找到，有 intra-procedural 数据流 → dataflow=1
- `unverified`：无法确认 → dataflow=0

关键特性：Callgraph 是 FlowDroid 的 CHA 构建阶段产出的，不需要 taint solver 运行。即使 IFDS solver NPE/超时（DEC-022），Callgraph 仍然可用。`callgraph_verified_llm` 在 taint_required 场景下不降级（Callgraph 验证提供独立于 LLM 的结构化证据）。

### Context

当前 pipeline 对 LLM 的态度在左半边和右半边自相矛盾：左半边说"LLM 是唯一的 taint evidence"（引擎不可靠时 LLM 填补），右半边说"LLM 的 evidence 不算数"（dataflow=0、guard 强制 seen_not_proven、cross-validation 判 unconfirmed、taint_required 场景降级为 info）。结果是 LLM 永远无法升级为独立信号，形成"引擎不可靠 → LLM 填补 → LLM 不可靠 → 降级 LLM → 引擎仍不可靠 → 再次用 LLM 填补"的循环。

### Options considered

1. 保持现状，LLM finding 永远 dataflow=0
2. 直接给 LLM finding dataflow=1，不验证
3. 用 Callgraph/Jimple 验证 LLM trace，验证通过给 dataflow=1

选择第三项。理由：选项 1 不打破循环；选项 2 违反 DEC-021（LLM 不能单独产生 proven 的精神）；选项 3 通过独立于 LLM 的结构化验证提供部分证据，既不违反 DEC-021，又打破了循环。

### Evidence

- `evidence_chain.py:191-192`：`llm_semantic_analysis` dataflow=0，completeness=1
- `pipeline.py:3771-3789`：taint_required 场景下非 `static_taint_path` 降级为 `info`
- `pipeline.py:3401-3419`：LLM→FlowDroid 反馈被 superseded
- `flowdroid_adapter.py:286-390`：Callgraph 数据可从 FlowDroid 输出提取
- FlowDroid 的 CHA 构建阶段产出的 Callgraph 不依赖 IFDS solver 运行

### Consequences

- 新增 `ampkit_static/callgraph_verifier.py`（验证逻辑）
- `evidence_chain.py` 新增 `callgraph_verified_llm` 的评分规则（dataflow=1）
- `llm_adapter.py` prompt 要求产出结构化方法签名
- `pipeline.py` 在 LLM 产出 finding 后调用 callgraph verifier，根据验证结果设置 evidence_level
- DEC-028 demotion 逻辑修正：`callgraph_verified_llm` 在 taint_required 场景下不降级
- LLM finding 的天花板从 dataflow=0 提升到 dataflow=1，但不会到 dataflow=2（保持 DEC-021 约束）

### Invalidation condition

1. Callgraph 边提取的假阳性率超过 20% 且无法通过模糊匹配阈值调整解决
2. LLM 产出 Jimple 方法签名的能力不足（< 50% 的 LLM finding 能产出结构化签名）
3. Callgraph 验证通过但 taint 传播实际不存在的比例超过 30%

### Documents affected

`docs/DEC-028-callgraph-verified-llm-taint-trace.md`、`ampkit_static/callgraph_verifier.py`（新增）、`ampkit_static/evidence_chain.py`、`ampkit_static/llm_adapter.py`、`ampkit_static/pipeline.py`、`decision_log.md`

## DEC-029 — 2026-08-13

### Status

accepted

### Decision

FlowDroid 异常后的 "0 leaks" 不是真阴性——修正失败分类，让 AIOOBE/OOM/timeout/TerminationState≠Success 全部标为 PARTIAL/ERROR，使下游 evidence_chain 正确降级 completeness 评分。

### Context

实验证据（business APK, 89MB, 7 DEX）：
- FlowDroid exit_code=0 但 stderr 有 ArrayIndexOutOfBoundsException
- XML 中 TerminationState="DataFlowOutOfMemory"，但包含部分 taint paths
- 当前代码将 exit_code=0 且无 XML 视为 "complete with no paths"，导致 completeness=2

两个 Soot 4.7.1 bug：
1. `SimpleLocalDefs.init:589` — local type inference 数组越界
2. `AbstractHost.getOrComputeTag:186` — 并发 tag list 修改（IFDS 并行 worker）

### Options considered

1. 不修改，继续将 exit_code=0 作为完成判定 → 违反 "异常后的 0 leaks 不是阴性" 原则
2. 只检查 solver_exception 关键字 → 已有但不够（TerminationState 不在 stderr 中）
3. 解析 TerminationState + 检查 solver_exception + 传递到 evidence_chain → 选择此项

### Evidence

`business-m2-full-20260731-retry/stderr.txt` 两种 AIOOBE stack trace
`business-m2-full-20260731-retry4/flowdroid_results.xml` TerminationState="DataFlowOutOfMemory" 含部分 paths

### Consequences

- AIOOBE 后的 "0 leaks" 结果不再标为 complete → completeness=0, verdict=inconclusive
- TerminationState≠Success + 部分 paths → completeness=1, verdict=needs_review
- 新增 AbstractHost 同步补丁（`tools/soot-patches.jar`）通过 bootclasspath 覆盖
- 新增 AIOOBE 诊断解析（site/message/count）
- 新增实验脚本（单线程、程序切片、验收）

## DEC-030 — 2026-08-13

### Status

accepted

### Decision

三处阻塞修复：1) Soot 补丁从 `-Xbootclasspath/p` 改为 classpath-first 加载；2) 统一结果分类函数 `_classify_flowdroid_result()`；3) AIOOBE 解析器改为两阶段扫描以支持真实 JDK 17+ 堆栈。

### Context

实际执行发现三个 P0/P1 阻塞：

1. **P0 (JVM crash)**: `-Xbootclasspath/p` 在 JDK 9+ 已移除，JDK 17 上所有 FlowDroid 调用因 JVM 启动失败 (exit=1) 而完全无法运行。
2. **P0 (Wrong verdicts)**: 三个提前返回块硬编码 `status="complete"`，即使 `TerminationState=DataFlowOutOfMemory`。绕过了 `partial_results` 标记和 `result_reliability` 分类。
3. **P1 (AIOOBE blind spot)**: `_parse_aioobe_stack_traces()` 的正则要求 Soot frame 紧跟异常头部，真实 JDK 17 堆栈有 `ArrayList.add` 帧插入，解析结果为 `[]`。两个重叠正则可能重复计数。

### Options considered

**P0 bootclasspath**:
1. 保留 `-Xbootclasspath/p` + 强制 JDK 8 → 环境约束过大
2. 改用 classpath-first（prepend patches JAR）→ 选择此项，JDK 9+ 可靠
3. 拆包修改 Soot JAR → 不可维护

**P0 统一分类**:
1. 在每个提前返回处添加 TerminationState 检查 → 重复、易遗漏
2. 提取 `_classify_flowdroid_result()` 函数 → 选择此项，单点分类

**P1 AIOOBE 解析**:
1. 修改正则允许 `(.*?)` 跨帧 → 脆弱、难维护
2. 两阶段：先找异常头，再扫描后续 20 行找 Soot frame → 选择此项，稳健

### Evidence

- `java -Xbootclasspath/p:...` 在 JDK 17 上返回 exit=1 + "no longer a supported option"
- 真实 AIOOBE 堆栈包含 `ArrayList.add` 帧，当前正则匹配数为 0
- TerminationState=DataFlowOutOfMemory + paths > 0 的结果被标为 complete（应标 partial）

### Consequences

- soot-patches.jar 现在通过 classpath-first 加载（prepend），不再依赖 bootclasspath
- 补丁检测改为 zipfile 验证（检查 AbstractHost.class 存在），不启动 JVM
- 所有 FlowDroid 返回路径（含三个提前返回 + 最终返回）使用 `_classify_flowdroid_result()`
- AIOOBE 解析器改为两阶段扫描，每个异常实例只计一次，无 Soot frame 的 AIOOBE 记为 `_unknown_`
- 新增 8 个 `_classify_flowdroid_result` 单元测试 + 6 个 AIOOBE 解析器单元测试
- pytest 219 passed, 6 skipped, 3 errors（3 errors 来自 test_llm_real.py 缺少 fixture，非本次修改）

### Invalidation condition

1. Soot 4.7.1 修复后 AIOOBE 不再发生
2. AbstractHost synchronized 补丁导致 IFDS solver 性能退化超过 10%

### Documents affected

`ampkit_static/flowdroid_adapter.py`、`ampkit_static/evidence_chain.py`、`ampkit_static/pipeline.py`、`tools/soot-patches/`、`tools/experiment_aioobe_single_thread.py`、`tools/ProgramSlicer.java`、`tools/experiment_program_slice.py`、`tools/acceptance_loadurl.py`、`decision_log.md`

## DEC-031 — 2026-09-02

### Status

accepted

### Decision

AppShark 彻底删除（不部署、不打包、不拉取，`--enable-ifds` 不再走 AppShark）；FlowDroid 改为部署时从 Maven Central 在线拉取（不打包兜底片）；android.jar 因 Google 在政采云内网被墙、无法 sdkmanager 拉取，回退为打包进 part4，且只留 android-30（生产政采云 targetSdk）。分片最终收敛为「part1（代码，必选）+ part4（android-30，必选）」。

### Context

内网容器**部分**可访问外网（政采云 lingji 实测）：Maven、GitHub 通（HTTP/2 200），但 **Google `dl.google.com` 被墙**（curl 超时）。此前 `pack.sh` 把二进制引擎打成 4 个分片：part3=AppShark(41MB)、part4=android.jar(37MB)，占部署包绝对大头，但都是开源第三方二进制，与自研代码无关。用户要求「把开源包移出项目打包」。

验证发现：
- android.jar 官方来源是 Google sdkmanager（非 Maven），能精确落盘到代码期望路径 `.tools/appshark/config/tools/platforms/android-{28,30}/android.jar`（`flowdroid_adapter.py` / `cha_exporter.py` 硬编码读此处）。但 Google 源被墙 → 只能打包，不能在线拉。
- android.jar 是 Soot 的「不可约」硬依赖：Maven 唯一替代品 Robolectric `android-all` 是完整实现而非 stub，API30 版 142MB（比原生 21MB 大 7 倍），得不偿失。
- AppShark（字节开源）**无 Maven 中央仓库、无 GitHub Release 预编译 jar**，官方仅源码 `./gradlew build -x test` 且需 JDK 11，不适合部署容器现场构建；且默认 CHA 路径本就不用 AppShark（`--enable-ifds` 才需要）→ 最终彻底删除。

### Options considered

1. 保留 part3/part4 打包 → 拒绝，二进制不进代码包
2. android.jar 走 sdkmanager + AppShark 走内网制品库 → 初选，但 Google 被墙证伪 sdkmanager 路径
3. AppShark 彻底删除，仅保留 FlowDroid 的 IFDS 能力 → 采纳
4. android.jar 走 Maven Robolectric android-all → 拒绝，142MB 更大
5. android.jar 恢复打包 part4 且只留 android-30 → 最终采纳（路径 R）
6. AppShark 部署时源码 gradle 构建 → 拒绝，需 JDK 11 与容器 JDK 17 冲突、构建慢且脆弱

### Evidence

- `deploy.sh` 此前已在线优先拉取 semgrep/JADX/FlowDroid，证明「部署时拉取」模式在 lingji 可行
- AppShark jar 内嵌 `soot/jimple/infoflow/android/...`（字节 merge 了 FlowDroid Soot 内核），与 FlowDroid 共用同一套 `platforms/android-X/android.jar` 解析

### Consequences

- `pack.sh`：删 part3(AppShark)/part2(FlowDroid 兜底) 打包；`--all` 出 part1 + part4（只含 android-30）
- `deploy.sh`：[5/7] FlowDroid 从 Maven Central 拉取；[6/7] 校验 part4 解压的 android-30（不再 sdkmanager）；移除 AppShark/exit-trap/android-28 校验
- `merge-deploy.sh`：part1 必选、part4 必选；解压循环 part1+part4
- `dist/` 旧 part2/part3/part4 产物已删除；新 part4=19MB（37MB→19MB，砍 android-28）
- 部署包最终 = part1(293KB) + part4(19MB)

### Open verification (部署后冒烟确认，脚本 scripts/smoke-toolchain.sh)

1. **android-28 砍掉的兼容性**：自研 fixture targetSdk=28，用 android-30 stub 扫（30 向后兼容 28）通常仍工作，但未实测验证。
2. **裸 `platforms/android.jar`(27MB, 15069 类) 是否多余**：判断为历史遗留，Soot 实际读 `android-*/android.jar` 子目录；需用真实 APK 扫一遍确认 FlowDroid/Soot 不报 platform 缺失。

### Documents affected

`pack.sh`、`deploy.sh`、`merge-deploy.sh`、`scripts/smoke-toolchain.sh`、`decision_log.md`

## DEC-032 — 2026-09-02

### Status

accepted

### Decision

修复两个部署后暴露的代码 bug：(1) `ScanManager.submit` 重复生成 `scan_id`，导致返回给浏览器的 id 与磁盘 `uploads/`、`scans/` 目录名不一致；(2) `find_jadx()` 漏查部署树 `.tools/bin/jadx`，导致 Linux 容器里 jadx 判定为 `unavailable`，JADX 产出 0 源文件、Semgrep 无源可扫，整个扫描退化为全 inconclusive。工具链二进制查找统一为「`*_BIN` 环境变量 → 部署树 `.tools/...` → PATH → mac 开发机 fallback」这一约定。

### Context

BeautyBox_5.1.5.apk（4.7MB）走 lingji 公网域名 `snow.lingji.cai-inc.com` 上传扫描时暴露：

- **bug 1（scan_id）**：`server.py:create_scan` 先生成一个 `scan_id`（用于 `upload_path`/`output_dir` 落盘），随后 `manager.submit` 又生成第二个 `scan_id`（`job.scan_id`），而 `create_scan` 返回的是 `job.scan_id`。结果磁盘目录是 `scan-...-063f9c`、返回给前端/日志的是 `scan-...-ad6e39`，按 id 审计磁盘会错位。报告仍能读出来，因为 `job.output_dir` 是 create_scan 传入的正确路径，但它是隐患。
- **bug 2（jadx 路径）**：`find_jadx()` 只查 `[JADX_BIN, "jadx", "/opt/homebrew/bin/jadx"]`，漏了部署树。容器里 jadx 实际在 `/workspace/.tools/bin/jadx`（v1.5.0，可执行），但 `JADX_BIN` 为空、`jadx` 不在 PATH，于是 `find_jadx()` 返回 None → jadx completion 报 `"jadx unavailable"` → `source_files=0` → semgrep 报 `"JADX source tree unavailable"` → `fact_count=0` → 13 场景全 inconclusive。对比 `find_semgrep()` 早已包含 `ROOT / ".tools/semgrep-venv/bin/semgrep"`，jadx 的查找逻辑与之不一致。

### Options considered

1. 在启动脚本 `start.sh`/`run.sh` 里注入 `JADX_BIN=/workspace/.tools/bin/jadx` → 能解 bug 2，但只修启动层，任何其它入口（CLI、测试、其它部署路径）仍会踩同一个坑，且 `JADX_BIN` 是「显式覆盖」语义，用它来兜默认路径是语义错位。
2. `find_jadx()` 补 `.tools/bin/jadx` + `.tools/jadx-*/bin/jadx`，与 `find_semgrep()` 对齐 → 采纳，代码层持久修复，所有入口受益。
3. `submit` 复用 `create_scan` 传入的 `scan_id`（删除内部重复生成）→ 采纳，改动最小，`scan_id` 成为单一来源。

### Evidence

- 容器内 `find_jadx()` 修复前返回 None（completion.json `status=unavailable`），修复后返回 `/workspace/.tools/bin/jadx`。
- BeautyBox 重扫对照：修复前 `source_files=0`/`fact_count=0`/`verdict_counts={"inconclusive":13}`；修复后 `source_files=3267`/`fact_count=2587`/`verdict_counts={"info":11,"needs_review":8,"actionable_static":2,"inconclusive":1}`。
- `tests/test_webapp.py` 32 passed（修复前后均通过；`fail_submit(*args, **kwargs)` 兼容 submit 新增的 `scan_id` 关键字参数）。

### Consequences

- `ampkit_static/webapp/server.py`：`ScanManager.submit` 签名新增 `scan_id: str` 首位参数，`create_scan` 调用点传 `scan_id=scan_id`；删除 `submit` 内 `scan_id = f"scan-{...}"` 重复生成。
- `ampkit_static/stages/jadx.py`：`find_jadx()` 候选改为 `[JADX_BIN, ROOT/.tools/bin/jadx, ROOT/.tools/jadx-*/bin/jadx(glob), "jadx", "/opt/homebrew/bin/jadx"]`，并 import `ROOT`。
- 约定沉淀（与 CLAUDE.md 模块说明一致）：所有工具链二进制查找必须含部署树候选，不能只依赖 mac 开发机硬编码路径或裸 PATH。

### Open verification

- 89 MiB 上传 502 与这两个 bug 无关，仍是平台公网入口 body-size / 读超时未配置（`client_max_body_size 256m` + `proxy_read_timeout/send_timeout/client_body_timeout 600s`），需平台侧配置后重测。
- `needs_review` 8 个场景未跑 IFDS（`enable_ifds=false`），无 `proven`/`suppressed`；若要流级确认需 `--enable-ifds`（但 IFDS 有 DEC-029/030 记录的 AIOOBE 历史风险）。

### Documents affected

`ampkit_static/webapp/server.py`、`ampkit_static/stages/jadx.py`、`decision_log.md`

## DEC-033 — 2026-09-03

### Status

accepted

### Decision

将公网入口的大文件上传策略固化为根目录 `platform-nginx.conf`：请求体上限
`256m`，`client_body_timeout`、`proxy_send_timeout`、`proxy_read_timeout` 和
`send_timeout` 均为 `600s`。`pack.sh` 将该文件纳入 part1；`deploy.sh` 和
`merge-deploy.sh` 输出完整配置，避免只调整应用层 `AMPKIT_MAX_APK_MIB`
却遗漏托管入口。

### Evidence

- 公网入口对 `104857600` 字节返回 `100 Continue`，对 `104857601` 字节
  返回 `413`，证明原入口硬限制为 100 MiB。
- 89 MiB 请求已通过大小门禁，但完整发送后由 `nginx/1.14.1` 返回 502；
  同一文件直连 ASGI 应用返回 200，故失败边界位于平台入口到上游链路。
- `tests/test_platform_ingress_config.py` 固定校验 256 MiB、四个 600 秒指令
  及部署分片包含关系。

### Documents affected

`platform-nginx.conf`、`deploy.sh`、`merge-deploy.sh`、`docker-compose.yml`、
`.env.example`、`pack.sh`、`tests/test_platform_ingress_config.py`、
`decision_log.md`

## DEC-034 — 2026-09-17

### Status

accepted

### Decision

新增「通用合规基准层」功能轨，把 `覆盖范围.md` 的 37 项客户端安全测试基准（原由
商业机构人工渗透测试完成）用扫描器自动化。五条决定：

1. **双轨，互不干扰。** 漏洞报告（`ampkit scan`）保持 `pipeline.py:1509-1515`
   的 `is_security` 过滤**不动**；合规基准走独立入口 `ampkit baseline`、独立
   `baseline-pack.json`、独立五档值域、独立报告，**不经 scenario-pack**。
   独立性强度为「入口独立 + 取证库只读复用」：`flowdroid_adapter`、
   `flutter/pub_fetcher`、`flutter/surface_extract`、`flutter/flutter_detect`
   当只读库调用，不改一行。3 个 dormant 场景（`android.sdk-risk`、
   `android.privacy-risk`、`android.runtime-protection`）措辞为「暂不纳入漏洞
   报告，其 pattern 资产由 baseline 层复用」。

2. **追认并修正一处 DEC 编号误引。** `pipeline.py:1509-1515` 的代码注释写
   「DEC-028: The security scanner only covers security vulnerabilities.
   Compliance and security_info scenarios are excluded from scanning」，但本
   决策日志中 grep `compliance` / `security_info` / `不进报告` **0 命中**，且
   DEC-028 的实际内容是 `callgraph_verified_llm`，与场景域过滤无关。这是一条
   从未进入决策日志、且引用了错误编号的决策。本条 DEC 追认该排除（`pack` 实测
   security 25 / compliance 2 / security_info 1），并把代码注释改指 DEC-034。
   **只改注释，不改行为。**

3. **3.1.x 判定目标为「防护代码存在性」，不是「防护有效性」。** 适用于
   3.1.1、3.1.2a、3.1.4、3.1.6、3.1.8、3.1.9 六项，使它们在「单 APK + 纯静态」
   下可定案。**3.2.3（SP 加密存储，`absence` 依据）与这六项极性同向**，故
   `polarity: hit_is_safe` 实际适用 **7 项**。因极性反转，polarity 必须是
   **字段级**：3.1.2a「App 有无自校验」是 `hit_is_safe`（presence），
   3.1.2b「APK 签名方案是否完整」是 `hit_is_risk`（artifact）。
   **3.1.7 动态注入检测例外**：不进入 presence 类，保持 `proxy(中)`，只出线索
   不出定案——其判定目标是有效性，静态不可定案。

4. **取证面采用非对称规则 + 三态。**
   > 负面结论需要全部取证面成功；正面命中只需一面。

   即：判「风险」（正向命中）任一取证面命中即定案；判「安全」或「防护缺失」
   （负向结论）需全部 applicable 面 success 且 0 命中。取证面结果三态
   `success | failed | not_applicable`，「全部 applicable 面成功」= 全部
   `not_applicable` 之外的面都是 `success`。

5. **pack 存 39 条记录，对外报告 37 项。** 3.1.2 → a/b、3.7.1 → a/b；聚合规则
   （`aggregates_to` + `aggregation_rule`）写进 pack，不藏在代码里；覆盖率分母
   恒为 37。判据粒度为**混合**：`presence`/`artifact`/`pattern`/`config`/
   `absence` 类存数据驱动的字面量清单（su 路径、管理 APK 包名、Build 字段、
   模拟器路径、证书扩展名全集、ELF/Dart 快照符号、壳特征、凭据字段正则、弱算法
   清单）；`branch`/`classify`/`structural`/`taint` 类只存意图 + 提示。

### Context

**需求来源**：37 项清单谱系为 JR/T 0092-2019《移动金融客户端应用软件安全管理
规范》+ OWASP MASTG 的国内金融行业落地版。当前由商业机构人工渗透测试完成，
交付物是「37 项每项一行」的报告。

**一手对标数据**（`docs/findings/2026-09-15-gpcclient-4.80.1-verification.md`）：
杭州默安科技《政采云 APP Android 客户端安全测试报告 V1.0》声称 37 项全覆盖，
抽查 12 项 → **7 项判错（58%）**，3 个假阳性 + 4 个假阴性。报告在两个方向上
同时错：报出来的不成立，判「安全」的反而是真的。纠正这 7 项只需 **8 个确定性
动作，0 LLM / 0 真机 / 0 FlowDroid**。

因此「37 项全覆盖」是**出表率**（默安 100%）而非**有效判定率**（默安 42%）。
本功能的指标是后者。

**目标技术栈**：当前待扫描 APK 全部为 Flutter。实测 `cn.gov.zcy.gpcclient`
4.80.1 是三层混合：`libapp.so` 37 MB（ELF 符号表仅 5 个符号且全为
`_kDart*Snapshot*`）+ 45 MB 正常 DEX（未加固，apktool 出 50,644 个 smali）+
内嵌 H5（WebView + 37 个 JS bridge 方法）。**Flutter APK 的宿主层恰恰是
Java**，故本功能是通用合规层，Flutter 只是取证面之一；37 项中真正
Flutter-specific 的只有 5~6 项（约 16%）。

**既有资产**：`fact` verdict 全链路已铺但从未被产出
（`union_aggregator.py:32`、`evidence_chain.py:37`、
`SCHEMA_VERSIONS["fact"]="fact/v1"` 见 `pipeline.py:42` / `skeleton.py:44` /
`infra.py:23`、`report_admission.py:57,103`、`report_fields.py:634,677`）；
`static_absence` 证据级已实现（`full_validation.py:322` 产出）。前者是合规矩阵
config/artifact/presence 类结论的天然落点，后者是 absence-witness 制的现成
底座。`not_applicable` 档不存在（仅 `skeleton.py:269` 有同名 stage coverage
值），需新增。

### Options considered

**决定 1（双轨 vs 并入）**

1. 反转 `is_security` 过滤，把 compliance/security_info 场景放回主 pipeline →
   否决。违反「基准测试与主功能相互独立」的约束，且会改变现有漏洞报告与
   `tests/test_report_structure.py` 的行为。
2. **入口独立 + 取证库只读复用** → 采纳。主功能行为零变化，可单独关闭
   baseline，又不重复造轮子。
3. 严格独立（零代码复用，baseline 自己起 FlowDroid 子进程）→ 否决。
   `flowdroid_adapter.py`（2660 行）承载 DEC-029/030 全部修复（两遍 AIOOBE
   解析、classpath-first 补丁加载、TerminationState 解析、AbstractHost 同步
   补丁、`AMPKIT_VERIFY_SOOT_PATCH` 门），重写等于重踩全部坑。

**决定 4（取证面失败时的规则）**

1. **非对称：负面结论需全面成功，正面命中只需一面** → 采纳。
2. 全部必需，一面失败整项 `未检测` → 否决。22 个期1 covered 项中有 10 项依赖
   `dart_surface`、10 项依赖 `pub_deps`（11 项两者都不依赖）。该规则下：Dart
   混淆样本或离线跑 CI，covered 从 22/37 掉到 12/37 = 32.4%；两者同时失败掉到
   11/37 = 29.7%。更致命的是会吞掉 V1 —— `assets/appBuildConfig_android.json`
   里 10+ 组明文 appSecret，findings 标注为「本次唯一无前置条件成立的发现：
   解包即得」，其取证面是 `apk_zip`，**完全不依赖 Dart 面**；混淆样本上
   `dart_surface` 失败会让 3.3.1 整项判「未检测」，把已到手的漏洞级证据丢弃。
   这是假阴性，只是比默安那种更响：默安是搜了一面没搜到就判「安全」，本规则是
   搜到了、证据在手、却因另一面失败而不许报。
3. 每项手工指定 `required_for_risk` / `required_for_safe` 两个面子集 → 否决。
   39 条记录要逐项判断，两个列表会随时间漂移；而非对称规则可由
   `surfaces` + `polarity` 自动推导，schema 更简单。

**决定 3（3.1.x 判定目标）**

1. **防护代码存在性** → 采纳。基线条目名为「XX 检测」，语义指 App 有没有做这个
   检测；且 Flutter 上 Dart 层做不了这些事（读 `/proc/self/status`、`ptrace`、
   枚举 `su` 路径、调 `getPackageInfo(GET_SIGNATURES)`、扫 `/proc/self/maps`
   都需原生能力），任何实现必然经过 pub 插件 / MethodChannel / 纯原生三条可观测
   瓶颈之一，**不存在「防护藏在不可见的一方 Dart 逻辑里」这个盲区**。
2. 防护有效性 → 否决。需真机重打包 / jdb attach / gdbserver / frida-trace /
   模拟器 / root 机，违反 DEC-013/020（无真机）。这是默安采用的口径，也是它把
   这 6 项归为需真机的原因。价值差 16.2pp。

**决定 5（子项拆分）**

1. **拆到 39 条记录，对外报 37 项** → 采纳。3.7.1 的一手实证是默安此项名实错位
   （项名指 `android:debuggable`，实测方法是 logcat）；3.1.2 的两个字段极性
   相反，不拆则无法表达。
2. 37 条 + `sub_items` 数组 → 否决。聚合规则会藏在 `matrix.py` 代码里。
3. 不拆，37 条单字段 → 否决。会直接丢掉 V2（生产包 logcat 打 access_token）
   这个已验证的默安假阴性。

**命名**：`compliance` 一词已被占用且含义不同（`scenario_pack.py:115`
`is_compliance`、`domain: "compliance"`、`union_aggregator.py:32` 的 `fact`
注释），故本功能一律用 `baseline`：`ampkit baseline` / `baseline-pack.json` /
`ampkit_static/baseline/`。

### Evidence

- `decision_log.md` grep `compliance` / `security_info` / `只覆盖安全漏洞` /
  `不进报告` → 0 命中；`scenario-pack.json` 实测 domain 分布 security 25 /
  compliance 2 / security_info 1；`pipeline.py:1509-1515` 注释引用 DEC-028。
  三者共同证明该排除决策从未入日志且编号误引。
- 发现 DEC-033 已被 2026-09-03 的 nginx 上传策略占用，故本条为 DEC-034；同时
  发现 **CLAUDE.md 的 Active Decision Log 表漏记 DEC-033**（只列到 DEC-032），
  与 CLAUDE.md 自称「single source of truth for every new session」矛盾。
- 3.7.5 检查方法对 Flutter 无效：`libapp.so` ELF 符号表仅 5 个符号且全为
  `_kDart*Snapshot*`，是 Dart AOT 快照容器而非 C/C++ 编译产物；对照
  `libflutter.so` 457 个符号亦无 `stack_chk`。外部背书一致：MASTG-TEST-0229
  「The Flutter framework does not use stack canaries」；flutter.dev
  `reference/security-false-positives` 说明 MobSF 因搜 `_chk` 后缀在 Flutter
  上误报。默安缺「不适用」档位，被迫判「不安全(低)」——方法错误。
- 3.2.3 极性同向的发现来自推演 pack schema：`absence` 依据（命中
  `EncryptedSharedPreferences` / `flutter_secure_storage` = 安全，缺失 + 有敏感
  键写入 = 风险）与 presence 六项同向，故 `hit_is_safe` 是 7 项不是 6 项。
  该洞在写任何代码前暴露。
- 非对称规则的量化依据：22 个期1 covered 项按取证面依赖分类为「不依赖
  dart_surface/pub_deps」11 项、「依赖两者」9 项、「仅 dart_surface」1 项
  （3.5.4）、「仅 pub_deps」1 项（3.2.3）。
- `flutter/pub_fetcher.py:34-38` 的 `_PUB_MIRROR_HOSTS` 含 `pub.cai-inc.com` /
  `pub.flutter-io.cn` / `pub.dev`，`:56-65` 按序 fallback，`:116-128` 发真实
  HTTP。故依赖源码恢复**不限于政采云系**，任何未混淆 Flutter APK 的开源依赖都
  能拉。（memory `flutter-agentic-audit-subsystem` 记载「fetcher 未接真实拉取」
  已过期。）

### Consequences

**覆盖率阶梯**（37 为分母）：期1 = 22/37 = **59.5%**（0 LLM / 0 FlowDroid，
全部有一手验证背书）→ 期2 +taint = 25/37 = 67.6% → 期3 +LLM 窄口 = 28/37 =
75.7% → 期4 +structural = 31/37 = 83.8%（**不计入对外 covered 率**）。机器可
定案上限 32/37 = 86.5%（含 3.7.5 `not_applicable`），实质判定 33/37 = 89.2%，
**仍需人工 5 项 = 13.5%**（3.1.7 + 3.6.1~3.6.4）。

**新增**：`baseline-pack.json`（39 条记录）· `ampkit_static/baseline/`
（与 `flutter/` 平级，含 `pack.py` / `matrix.py` / `report.py` / `find_tools.py`
/ `surfaces/{apk_zip, aapt2_nsc, dex_pack, elf, smali_ownership, dart_surface,
pub_deps, regex_eval, taint, semantic}.py`）· `ampkit baseline` CLI 子命令 ·
`not_applicable` 档。

**改动**：`cli.py`（新增子命令）· `evidence_chain.py` + `union_aggregator.py`
（新增 `not_applicable`；⚠️ `VERDICT_ORDER` 的 index = 严重度且被
`union_aggregator` 用于 dedup 取 max，故 `not_applicable` 必须与
`inconclusive` 同级标为 special、**不参与 max 归并**）· `report_admission.py`
（新增 `not_applicable` 中文标签；显式声明 severity / ownership 门**只管漏洞
清单章节**，不管合规矩阵——否则 3.3.2「DES 命中全在三方 SDK」会被归属门吃成
「安全」，正是默安假阳性的成因）· `pipeline.py:1509` 注释 DEC-028 → DEC-034 ·
`CLAUDE.md`（补 DEC-033 + DEC-034 两行、Module Map 加 baseline、文档层级加
12_）。

**不改动**：`pipeline.py` 行为 · `scenario-pack.json` · `flowdroid_adapter.py` ·
`flutter/*` · `full_validation.py`。

**新增风险**：字面量清单（su 路径 / 包名 / Build 字段 / 壳特征）是穷举式判据，
新 root 管理器 / 新模拟器 / 新壳出现后清单落后 → `hit_is_safe` 七项会产生假阳性
（App 用了清单外的新手段却判「无防护 = 风险」）。缓解：清单全进 pack（非开发者
可改、不需发版）· 报告附「已搜清单版本 + 条目数」· 清单 0 命中时降 `partial`
而非直接判「风险」（除非 §6.2 四前置全满足）· 需明确清单维护责任人（记为
需求文档 O6）。

**Supersedes**：`10_goal_scope_taint_llm.md` §2.1「用户 37 项清单 crosswalk」
（写于 2026-08-03，其 3.1.3 / 3.5.6 / 3.7.5 / 3.7.6 四行已被 2026-09-15 一手
验证推翻或补齐，且未含 Flutter 取证面）。

### Invalidation condition

以下任一成立时本决策需重开：

1. 引入真机 / 模拟器 / adb / 抓包能力（推翻 DEC-013/020）→ 3.6.1~3.6.4 与
   3.1.7 从 `floor`/`proxy` 升为可定案，决定 3 的存在性口径失去必要性，
   覆盖率天花板从 83.8% 上移。
2. 甲方要求「重打包抵抗性」实验（需求文档 O1，已关闭）→ 需新增 `3.1.1b` /
   `3.1.2c` 两条 `floor` 记录，分母从 37 变化。
3. 引入 blutter 级 Dart AOT 反编译（O3）→ 一方主工程 Dart 逻辑可读，
   3.2.1 / 3.6.x 档位需重评，决定 3 中「不存在一方 Dart 盲区」的论证前提改变。
4. 目标样本域变为「Dart 混淆开启」或「加固壳」为主 → `dart_surface` /
   `pub_deps` / `dex` / `smali` 四面长期 `failed`，期1 的 22 项中约 10 项退化，
   59.5% 不成立，需重新测算并可能推翻决定 4 的非对称规则（届时「正面命中只需
   一面」的收益大幅缩水）。
5. 真值夹具扩充后证明 LLM 窄口（期3）增量 < 2 项 → 期3 应撤销（需求文档 R5）。

### Documents affected

`decision_log.md`、`12_baseline_compliance_requirements.md`、`CLAUDE.md`、
`ampkit_static/pipeline.py`（仅注释）、`baseline-pack.json`（新增）、
`ampkit_static/baseline/`（新增）、`ampkit_static/cli.py`、
`ampkit_static/evidence_chain.py`、`ampkit_static/union_aggregator.py`、
`ampkit_static/report_admission.py`

## DEC-035 — 2026-09-17

### Status

accepted

### Decision

`12_baseline_compliance_requirements.md` 三批 audit（A1–A16 / B1–B3 / C1–C9 /
D1–D8 / E1–E22）对 DEC-034 的若干子决定做证据驱动修正。本条**仅记录修正**，
不改变 DEC-034 的根本架构（双轨 / 合规层 / 独立入口 / 不经 scenario-pack 仍成立）。
**Supersedes DEC-034 的以下子项**（DEC-034 原文保留不动，按 append-only 约定）：

1. **记录数（DEC-034 决定 5）**：39 → **37**。砍 3.1.2b（V1-only Janus 风险归
   3.7.6、签名方案完整性是镀金）；3.7.1 a/b 合一（两 detector 同向，按 §6.7
   非对称合成）。撤 D17（39/37）、D14（3.7.1 拆）。`baseline-pack.json` 已 regen
   到 37（G1）。**pack↔doc↔CLAUDE.md 三方一致**（9 hit_is_safe / 37 记录 / 五档）。

2. **polarity（DEC-034 决定 3）**：
   - **撤字段级**（A14）：3.1.2b 砍后无相反极性实例，polarity 回**记录级**（每条
     记录一个 polarity）。
   - **hit_is_safe 10 → 9 条**（A13 余）：去 3.2.3。3.2.3 = `hit_is_risk`（默安
     判「安全」via「无敏感数据」= 缺陷口径，与 3.2.1 同向、与 3.2.2 相反）。
   - 经验规则改：3.2 章仅 **3.2.2** = hit_is_safe；3.2.1 / 3.2.3 = hit_is_risk。
   - 9 条 hit_is_safe：3.1.1 / 3.1.2 / 3.1.3 / 3.1.4 / 3.1.5 / 3.1.6 / 3.1.8 /
     3.1.9 / 3.2.2。

3. **值域（DEC-034 决定 4 同档）**：五档砍 `partial`，并入**未检测**（A10）。
   原 partial「限定范围后可出安全」与 §6.7 非对称（负面需全部面）**直接打架**，
   是默安式「搜一面没搜到就判安全」的复现。五档 = `covered / 未检测 / proxy /
   not_applicable / floor`。

4. **3.3.1 scope（A1 / C1）**：3.3.1 = **crypto 密钥窄口径**（JR/T 0092 §5.4）。
   V1（assets 明文 appSecret）是真漏洞但**非 crypto 密钥、不属 3.3.1 scope** →
   V1 入**漏洞清单第②章**，不作为 3.3.1 矩阵行真值。默安 3.3.1 判「安全」在其
   scope 内对。§5.1 / §6.8 / §10.1 / §14.1 四处对齐此口径。

5. **默安错判数（A1–A3）**：原「7 错 / 58%」含 2 项过度纠正。执行取证后实错
   **3 项（25%）**：3.7.1b（print access_token 假阴）+ 3.7.5（方法错→不适用）
   + 3.5.4（NSC 配置层假阴）。3.3.2 / 3.5.5 实为默安对（加归属标注同向，非假阳）。
   3.3.1 V1 与 3.5.6 单 `.cer` 公钥根 CA safe 未定 / 未闭环。

6. **指标内部化（A8 / A9）**：出表率 / covered 率 / 自动化率 / 上限 83.8% 均
   **不进报告作 KPI**，仅作内部规划参考（定分期覆盖、判前置满足自动化）。报告
   只输出五档计数。删 pp 表述（C5）。

7. **3.5.7（C2）**：`taint + classify` → `taint + pattern`（敏感字段清单），
   期2，**砍 LLM classify**。3.7.4 同（classify → pattern）。O4 关闭。

8. **3.4.4 / 3.4.5（D5）**：`structural` → `floor`（静态确认不了崩溃，需 drozer）。
   structural 档只剩 3.2.1。§9.1 structural 3→1、floor 4→6。

9. **3.5.6 证书（C4 / A5.6 闭环）**：openssl → python（apk_zip 面内 PEM 头 /
   PRIVATE KEY 段检查）。区分公钥证书（`.cer`/`.crt`/`.der`/`.pem` 无私钥 = safe）
   vs 私钥材料（`.p12`/`.pfx`/`.key`/`.jks` 或 PEM 含 PRIVATE KEY = 风险）。
   `ag_sdk_cbg_root.cer` = 华为 CBG 自签根 CA、公钥无私钥 → safe（默安 3.5.6 判
   「安全」对此文件对；全 APK 私钥面因 APK 缺失未闭环）。

10. **3.7.5 非 Flutter（C3 / D3）**：elf 面条件判定（Flutter→`_kDart*`不适用 /
    非 Flutter→`__stack_chk_fail` covered），期1 实现，无新工具。O5 关闭。

11. **§3.6 断言（A16）**：「纯 Dart 实现 root/反调试技术上不成立」**错**。Dart
    可经 `dart:io` 读 `/proc`、`Process` 调 `su`、MethodChannel/FFI 转 native。
    改为「root/反调试可静态发现，三路均留痕」。

12. **W 前置裁剪（D2）**：W1–W6 不一刀切，每条 hit_is_safe 记录在 pack 声明适用
    witness 子集（3.2.2 不需 W1/W5；3.1.3/3.1.5 不需 W5）。

13. **APKiD 砍（B3）**：默安用 apktool + readelf、不用 APKiD；dex 魔数 + apktool
    反编译失败双源判壳。砍 APKiD 面 + finder。

### Evidence

- 三批 audit 全程证据驱动：3.5.6 openssl 实测 `ag_sdk_cbg_root.cer` = 华为 CBG
  根 CA；3.7.1b dart 源码 `print(access_token)` 闭环；3.7.5 libapp.so 5 符号全
  `_kDart*`；3.3.2 DES grep 一方 0 命中；3.5.5 proceed 一方死代码 + 三方活；
  3.5.4 NSC `cleartextTrafficPermitted=true` aapt2 dump；3.3.1 V1 死形参测试
  （b64 字面量 1 命中、解码 0）。
- 默安 3.3.1 描述原文「密码学相关代码……加密密钥」= crypto 窄口径（JR/T 0092
  §5.4）；MASTG MASWE-0004 宽口径覆盖 API key/secret，但报告 3.3.1 跟 JR/T。
- 「只有执行出证据、闭环，才纠正；否则过度纠正」原则贯穿全程。
- `baseline-pack.json` G1 regen 验证：JSON valid、37 项、五档含未检测、9
  hit_is_safe、3.2.3=hit_is_risk、degradations refs clean。

### Documents affected

`12_baseline_compliance_requirements.md`（三批落档）、`baseline-pack.json`
（G1 regen 37）、`CLAUDE.md`（cli.py 207 + DEC-034/两轨/极性 stale 修正）、
`decision_log.md`（本条 DEC-035）。

### Invalidation condition

任一 audit 修正被新证据推翻（如 3.3.1 scope 重定为宽口径含 appSecret、或 partial
恢复）→ 重开相应子项。DEC-034 根本架构（双轨/合规层）的 invalidation 见 DEC-034。
