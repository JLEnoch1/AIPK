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
