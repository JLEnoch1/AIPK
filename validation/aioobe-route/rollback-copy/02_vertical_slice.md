# SCN-STATIC-001：研发提交 APK 到获得剪枝后的静态报告

## 1. Scenario name and user value：场景名称与用户价值

**场景 ID：** `SCN-STATIC-001`

**场景名称：** 研发一键扫描 DeepLink 外部输入是否到达 `WebView.loadUrl`。

**用户价值：** 不具备安全分析经验的 Android 研发只提交企业自有 APK，即可在本地或 CI 获得按证据分层、带修复建议的静态报告；研发无需理解 Jimple、source/sink、Semgrep/AppShark 参数，也不会把单点 API 命中误当作已确认漏洞。

本切片覆盖 `CAP-001` 至 `CAP-006`。动态设备、AI Intent、ADB/Frida 和运行时 `confirmed` 全部延期。

## 2. Preconditions and fixture：前置条件与夹具

### 用户与授权

- `ACTOR-DEV-001`：负责企业自有 Android 产品开发交付、但不要求具备专业安全知识的研发。
- `SCOPE-STATIC-001`：只允许分析用户提交且明确授权的 APK；扫描器不访问应用后端，不执行 APK。
- 场景包由安全/平台团队维护，研发只能选择已批准版本，不能修改静态 Judge 或扩大扫描目标。

### 固定夹具

- `FIX-VULN-001`：exported/BROWSABLE Activity 读取 DeepLink `url`，无有效 guard 到达 `WebView.loadUrl`；本次静态 M0 重建产物 SHA-256 `342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`。
- `FIX-SAFE-001`：入口与 sink 形态相同，但只允许 `https://allowed.invalid` 且拒绝其他 scheme/host；本次静态 M0 重建产物 SHA-256 `159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`。
- `FIX-STD-001`：用于 5 分钟目标的企业自有代表 APK。固定 APK 哈希、文件大小、DEX/方法数和工具资源画像后才可用于性能验收；微型双夹具不得替代该基准。
- `FIX-FAULT-001`：损坏 ZIP、JADX 降级、Semgrep parse error、AppShark timeout/OOM/exit-0 异常的故障注入集合。

### 工具基线

- JADX 以锁定版本和固定反编译参数运行；当前环境已验证 `1.5.5` 可用。
- Semgrep CE 只承担单函数内模式/轻量 taint 和事实发现；跨函数、跨文件结论不在 CE 能力承诺内。
- AppShark 以固定 JDK 11、commit、Android platform、规则包和独立进程运行；`EXP-APPSHARK-001` 已验证 commit `60ab8911eabd6b93c0967dbcf634468d274402b0` 能构建并读取双夹具。

## 3. Trigger：触发

研发执行一个用户动作：

```text
ampkit scan app.apk --profile static-m0
```

CLI 是本周的唯一必要入口。CI 可调用同一命令和 JSON 产物；Web UI 不属于本切片。

## 4. Main flow：主流程

| 步骤 | 可观察行为 | 责任能力 |
|---|---|---|
| 1 | 接收 APK，生成 `scan_id`，校验 ZIP/大小/类型，计算 SHA-256，冻结工具与场景包版本 | `CAP-001` |
| 2 | Manifest/资源检查与 JADX 反编译并行开始；两者各自产生 `StageResult`，JADX 目录原子发布后才允许 Semgrep 读取 | `CAP-001`, `CAP-002` |
| 3 | Semgrep 对完整反编译目录运行 source/sink/guard/secret 规则；Normalizer 输出带覆盖状态的 `Fact` 和 `Candidate`，此时不判漏洞 | `CAP-003` |
| 4 | Scenario Selector 使用 Manifest 可外部触发性、sink 命中、JADX/Semgrep coverage 和规则策略选择一个 AppShark 规则批次；降级时不得因“无命中”跳过深扫 | `CAP-003`, `CAP-004` |
| 5 | AppShark Worker 以一个 APK 一个隔离进程运行选定批次，使用 `SliceMode`/`DirectMode`、超时和资源上限，输出原始 `results.json`、profile 和日志 | `CAP-004` |
| 6 | Static Judge 合并入口、快扫、污点路径和 guard 证据：完成去重、路径剪枝、guard 有效性校验和失败归因 | `CAP-005` |
| 7 | Report Builder 生成 `actionable_static`、`needs_review`、`suppressed`、`inconclusive` 分区报告、coverage 和 evidence index | `CAP-005`, `CAP-006` |
| 8 | 研发从报告读取问题位置、证据、修复建议与复测条件；无需打开 AppShark HTML 或理解 Jimple 变量 | `CAP-006` |

AppShark 不按每个 Semgrep 行号命中启动。Semgrep 只选择预先评审的场景规则；AppShark 自身按 Jimple 方法签名和变量执行 source/sink 分析。

## 5. Alternative and failure flows：替代与失败流程

### `ALT-001`：无候选且 coverage 完整

Manifest、JADX 和 Semgrep 均成功，场景策略判定无入口或无 sink，则跳过 AppShark，输出“本场景无候选”和实际覆盖；不得写成“APK 安全”。

### `ALT-002`：有效 guard

污点路径存在，但 guard evaluator 证明受污染值经过已版本化、fail-closed 且支配 sink 的 allowlist/sanitizer，结果为 `suppressed`。仅出现 `isWhiteUrl(url)` 调用或 AppShark sanitizer 命中而无法证明返回值控制 sink 时，只能为 `needs_review`。

### `ALT-003`：缓存命中

只有完整 cache key 命中才复用阶段产物；报告仍记录原始 scan、producer 版本和 cache provenance。

### `FAIL-001`：JADX 或 Semgrep 降级

JADX 报错、bad-code 或 Semgrep parse error 超过场景阈值时，相关“无命中”不具备剪枝权。系统强制深扫或输出 `inconclusive`，并提供 partial report。

### `FAIL-002`：AppShark 超时、OOM 或不完整

Worker 被资源控制器终止，或缺少预期 rule/profile 完成标记，结果为 `inconclusive`。退出码 0 不是充分成功条件；日志异常和结果字段必须共同校验。

### `FAIL-003`：坐标映射失败

AppShark 方法签名可用但无法映射到 JADX 文件行号时，finding 保留稳定引擎锚点并标记 `display_location_unavailable`，不得丢弃路径或伪造行号。

## 6. Data examples and external dependencies：数据样例与外部依赖

### 输入样例：`ScanRequest v1`

```json
{
  "schema_version": "scan-request/v1",
  "scan_id": "scn-static-001-20260723-001",
  "artifact": {
    "type": "apk",
    "sha256": "342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b"
  },
  "scenario_pack": "static-m0@1.0.0",
  "resource_profile": "local-standard@1"
}
```

### 快扫样例：`Candidate v1`

```json
{
  "schema_version": "candidate/v1",
  "candidate_id": "cand-dlwv-001",
  "scenario_id": "android.deeplink-webview",
  "facts": [
    "manifest:exported-browsable:dev.ampkit.fixture.vulnerable.MainActivity",
    "semgrep:android-uri-query-source:MainActivity.java:18",
    "semgrep:webview-loadurl-sink:MainActivity.java:27"
  ],
  "coverage": {
    "jadx": "complete",
    "semgrep": "complete"
  },
  "deep_rule_ids": ["DeepLinkWebView"]
}
```

### 输出样例：`FindingEnvelope v1`

```json
{
  "schema_version": "finding/v1",
  "finding_id": "fnd_8b0f...",
  "scenario_id": "android.deeplink-webview",
  "verdict": "actionable_static",
  "evidence_level": "static_taint_path",
  "artifact_sha256": "342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b",
  "entry": {
    "component": "dev.ampkit.fixture.vulnerable.MainActivity",
    "exported": true,
    "browsable": true
  },
  "source": {
    "engine_anchor": "<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>->$r5_2",
    "display": {"file": "dev/ampkit/fixture/vulnerable/MainActivity.java", "line": 18}
  },
  "sink": {
    "method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    "display": {"file": "dev/ampkit/fixture/vulnerable/MainActivity.java", "line": 27}
  },
  "guard": {"status": "not_proven"},
  "coverage_gaps": [],
  "evidence_refs": ["stage/appshark/results.json", "stage/semgrep/results.json"]
}
```

### 外部依赖

- JADX CLI；
- Semgrep CE CLI；
- AppShark 可执行 JAR、JDK 11 和 Android platform；
- 本地文件系统与进程资源控制；M0 不需要数据库、消息队列或网络服务；
- MobSF 只可作为外部对照工具，不是运行依赖。

## 7. State changes：状态变化

```text
RECEIVED
  -> PREFLIGHT
  -> FAST_ANALYZING
  -> FAST_COMPLETE
  -> DEEP_SKIPPED | DEEP_QUEUED
  -> DEEP_ANALYZING
  -> REDUCING
  -> COMPLETED | COMPLETED_PARTIAL
```

任一阶段可进入 `FAILED_INPUT`、`DEGRADED` 或 `INCONCLUSIVE`，但已完成的不可变产物和 ledger 保留。Candidate 状态为 `observed -> selected -> path_found/path_absent/inconclusive -> actionable_static/needs_review/suppressed`。

## 8. Outputs and evidence：输出与证据

每次运行至少保存：

- `run.json`：输入哈希、版本锁、状态、阶段耗时和资源峰值；
- `stage/*/raw`：工具原始 JSON、profile、stderr/stdout 摘要；
- `facts.jsonl`、`candidates.jsonl`、`findings.json`；
- `coverage.json`：DEX/JADX/Semgrep/AppShark 实际覆盖和降级原因；
- `evidence-index.json`：文件 SHA-256、producer、schema 和 retention；
- 人可读静态报告。

## 9. Scenario acceptance tests：场景验收测试

- `SAT-001`：给定两个固定 APK，运行单一 CLI 后均产生可追溯 `scan_id`、APK SHA-256 和版本锁。
- `SAT-002`：快扫对两个夹具都产出入口/source/sink 候选，但不会直接产生 actionable verdict。
- `SAT-003`：每个 APK 的 AppShark 只启动一次规则批次，而不是每个 Semgrep 命中一次。
- `SAT-004`：漏洞夹具形成无已证明 guard 的 taint path，并进入 `actionable_static`。
- `SAT-005`：安全夹具的 allowlist 被证明为 fail-closed 且支配 sink，结果不进入 actionable。
- `SAT-006`：添加“调用 guard 但忽略返回值”的反例后，不得被错误抑制。
- `SAT-007`：JADX/Semgrep/AppShark 故障注入分别产生 `degraded`/`inconclusive` 和 coverage gap，不产生安全结论。
- `SAT-008`：关闭或改变 JADX 展示参数后，finding identity 不变；只有 display location 可以变化。
- `SAT-009`：标准 APK 在固定资源画像下达到 partial/完整时延目标，或明确记录失败证据而不宣称达标。

## 10. Deferred scenarios：延期场景

- 动态设备补证、AI Intent、ADB/Frida、运行时 `confirmed`；
- 其他漏洞家族、完整合规清单、native/Flutter AOT、强壳；
- 批量扫描服务、多租户队列、Web UI、RBAC；
- MobSF 结果对照自动化。

数据契约只预留 `evidence_level` 与扩展 `evidence_refs`，不预设动态组件、控制流或工具。

## Slice disposition：切片处置

`SCN-STATIC-001` 是本周唯一实现切片，并取代原 `SCN-001` 作为当前开发入口。原动态实验和 `DEC-008` 至 `DEC-012` 的证据保持有效，但属于延期能力的研究证据，不再决定 M0 的实现结构。
