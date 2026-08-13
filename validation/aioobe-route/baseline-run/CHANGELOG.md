# Changelog

All notable changes to AMPKIT will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [2.0.0] — 2026-07-29

### Added

- **11 层 70 项检测覆盖** — 从 5 个粗粒度场景重构为 11 层漏洞分类矩阵
  - Layer A: Manifest Attack Surface (10 项，扩充 A08-A10)
  - Layer B: Inter-Component Communication (6 项，含 deeplink-webview + intent-redirect)
  - Layer C: Content Provider (7 项，含 SQL 注入、path traversal)
  - Layer D: WebView Security (6 项，含 URL 校验绕过、mixed content)
  - Layer E: Cryptography (9 项，含 ECB 模式、硬编码 IV、弱密钥派生)
  - Layer F: Network Security (6 项，含 TrustManager、HostnameVerifier、cert pinning)
  - Layer G: Data Storage (7 项，全新：SharedPreferences、外部存储、日志泄露)
  - Layer H: Code Injection (6 项，全新：命令注入、反射注入、反序列化、XXE、zip slip)
  - Layer I: Runtime Protection (5 项，全新：root/debug 检测、截图防护、模拟器检测)
  - Layer J: Third-Party SDK (4 项，全新：漏洞版本、过度权限、数据采集)
  - Layer K: Privacy Compliance (4 项，全新：敏感权限、设备指纹、过度采集)
- **`static-m2` profile** — 全量检测配置，scenario-pack 升级至 `static-m2@2.0.0`
- **FlowDroid 集成** (`ampkit_static/flowdroid_adapter.py`) — primary taint engine
  - IFDS 数据流分析，source/sink 从 scenario-pack 映射
  - nocallbacks fallback：solver NPE 时自动降级
  - 与 AppShark(patched) taint path 取并集
- **LLM 语义复核层** (`ampkit_static/llm_adapter.py`) — 独立运行，但不作为
  FlowDroid/AppShark 同证据等级的第四污点引擎
  - 语义级 taint 追踪、guard 有效性验证、gap 分析
  - 支持 Anthropic / OpenAI / OpenAI-compatible API
  - 通过 `.env` 配置 API Key、模型、超时
  - CLI `--llm` / `--no-llm` 开关
- **多引擎 UNION 聚合器** (`ampkit_static/union_aggregator.py`) — 并集聚合
  - 同位置多引擎 finding 合并，engines 字段记录来源
  - 不同引擎 severity 取最高
  - 聚合器不删除任何 finding（Judge 铁律）
- **交叉验证模块** (`ampkit_static/cross_validation.py`)
  - LLM 审查其他引擎的 finding，标记 agree/disagree/needs_context
  - disagree 的 finding 保留但 confidence 降级
- **Evidence chain 构建器** (`ampkit_static/evidence_chain.py`)
  - 每条 finding 包含完整证据链：detection → guard_analysis → data_flow
  - Verdict 五级分级：proven / suppressed / needs_review / heuristic_only / not_seen
  - 无 confirmed（纯静态，无运行时 PoC）
- **报告格式增强** — FindingEnvelope v2
  - 新增 `location` (file:line:method_signature)
  - 新增 `evidence_type` (static_taint_path / static_heuristic_no_taint_path / static_pattern / static_absence)
  - 新增 `confidence` (high / medium / low)
  - 新增 `evidence_chain` 结构
  - 向后兼容：v1 字段不变，新增字段为 additive-only
- **AppShark 补丁** (`appshark-patches/`)
  - 01-ExitTrap: RuntimeException 替代 System.exit
  - 02-newFunctionSignature: try-catch 容错返回 placeholder
  - 03-AnalysisLoop: per-method 错误隔离
  - AppShark 降级为 secondary taint engine（DEC-018）

### Changed

- `scenario-pack.json` 版本: `static-m0@1.0.0` → `static-m2@2.0.0` (MAJOR: 场景结构变化)
- `ampkit_static/__version__`: `1.0.0` → `2.0.0`
- `--profile` 新增 `static-m2` 选项
- pipeline 从串行 fallback 改为多引擎并行 UNION

### Verified

- Spec-019 全量验证：两个实测 APK 70/70 resolved
- M0 gate recall: 4/4
- M1 intent-redirect: 5/5 fixtures
- 单元测试: 21/21
- 人工抽样误报率: 20% (小样本 10/49)
- LLM finding: 0 (本机未配置 API 凭据，记为 NOT_APPLICABLE)

## [1.1.0] — 2026-07-27

### Added

- **Intent Redirect 场景** (`android.intent-redirect`) — 第二个安全场景
  - AppShark IntentRedirect 规则 (`rules/appshark/IntentRedirect.json`)
  - Semgrep intent-redirect heuristic 规则 (source/sink/guard)
  - IntentRedirectGuardEvaluator — `intent-target-allowlist/v1` policy
    - 6 项证明义务: same_tainted_value, guard_seen, guard_result_controls_branch, fail_closed, allowlist_not_attacker_controlled, guard_dominates_sink
  - `extensions.intent_redirect` additive layer in FindingEnvelope
- **`static-m1` profile** — 双场景扫描 (deeplink-webview + intent-redirect)
- **5 个 intent-redirect 夹具 APK**
  - vulnerable: getIntent() → startActivity() 无 guard → actionable_static
  - safe: setPackage + fail-closed guard → suppressed
  - guard-ignored: guard 返回值未使用 → needs_review
  - attacker-allowlist: setPackage 参数来自外部输入 → needs_review
  - wrong-branch: allow 分支到达 sink → needs_review
- **验收脚本** `scripts/verify_intent_redirect.sh`
- **multi-scenario pipeline** — selector/appshark/judge 独立 per-scenario
  - `normalize_semgrep()` 新增 `scenario_id` 字段
  - `run_appshark()` 多规则批处理
  - `render_report()` 按场景分组展示

### Changed

- `scenario-pack.json` 版本: `static-m0@1.0.0` → `static-m0@1.1.0` (MINOR: 新增场景)
- `--profile` 新增 `static-m1` 选项
- `verify_static_slice.sh` / `verify_contracts.sh` / `run_fault_matrix.sh` / `benchmark_static_m0.sh` 扩展支持 `--profile static-m1`

### Verified

- M1 四夹具验收: 5/5 PASS
- M0 回归: 全 PASS（deeplink-webview verdict 不变）

## [1.0.0] — 2026-07-23

### Added

- **DeepLink WebView 场景** (`android.deeplink-webview`) — 首个安全场景
  - AppShark DeepLinkWebView 规则
  - Semgrep deeplink-webview source/sink/guard heuristic 规则
  - DeepLinkWebViewGuardEvaluator — `deeplink-webview-allowlist/v1` policy
- **`static-m0` profile** — 最小可行切片
- **扫描主流程** (`ampkit_static/pipeline.py`)
  - aapt2 → JADX → Semgrep → AppShark → heuristic fallback → Judge → Report
  - AppShark 失败时 heuristic fallback（evidence_type = `static_heuristic_no_taint_path`）
- **2 个 deeplink-webview 夹具 APK**
  - vulnerable: DeepLink → WebView.loadUrl 无 guard → actionable_static
  - safe: host allowlist + fail-closed → suppressed
- **验收脚本** `scripts/verify_static_slice.sh`
- **CLI 入口** `./ampkit scan <apk> --profile static-m0 --output <dir>`
- **HTML 报告渲染** (`scripts/render_static_html_report.py`)
- **Scenario pack 加载器** (`ampkit_static/scenario_pack.py`)
- **Constitution** — 五项原则: Role Separation, Regression Baseline, Data Contract, Scenario Pack Governance, Decision Integrity

### Verified

- M0 双夹具验收: 2/2 PASS
- 证明可行性: 静态分析可区分 vulnerable vs safe
