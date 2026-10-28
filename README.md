# AMPKIT

**Android Mobile Platform Kit — 企业自有 APK 静态安全审计工具**

AMPKIT 对企业自有 Android APK 执行一次扫描，自动覆盖多个安全场景，输出聚合整改报告。研发无需为每个场景单独触发扫描或理解底层工具差异。

## 快速开始

### 前置依赖

| 依赖 | 版本要求 | 用途 |
|------|---------|------|
| Python | 3.11+ | 主程序 |
| JDK | 17 | FlowDroid/Soot 子进程（deploy.sh 与 CI 均装 17；AppShark 已按 DEC-031 移除） |
| aapt2 | Android SDK Build Tools | Manifest 解析 |
| JADX | 1.5.5 | DEX → Java 反编译 |
| Semgrep | 1.171.0 | 模式匹配检测 |
| FlowDroid | 2.9.0 | 污点分析（primary；IFDS 可选增强，默认走 CHA 调用图） |

### 安装

```bash
# 1. 克隆仓库
git clone <repo-url> && cd AIPK

# 2. 安装工具链（JADX, Semgrep, Android platform JARs）
./scripts/bootstrap_static_m0.sh

# 3. （可选）配置 LLM 引擎
cp .env.example .env
# 编辑 .env，填入 API Key
```

### 扫描 APK

```bash
# 基础扫描 — 仅 deeplink-webview 场景
./ampkit scan <apk> --profile static-m0 --output evidence/scan-1

# 增强扫描 — deeplink-webview + intent-redirect
./ampkit scan <apk> --profile static-m1 --output evidence/scan-2

# 扩展扫描 — 11 层 70 项目录；证据覆盖与目录 resolution 分开报告
./ampkit scan <apk> --profile static-m2 --output evidence/scan-3

# 启用 LLM 引擎
./ampkit scan <apk> --profile static-m2 --llm --output evidence/scan-4
```

## Profile 说明

| Profile | 场景 | 版本 | 说明 |
|---------|------|------|------|
| `static-m0` | deeplink-webview | `1.0.0` | 最小可行切片，仅检测 DeepLink → WebView.loadUrl 数据流 |
| `static-m1` | deeplink-webview + intent-redirect | `1.1.0` | 新增 Intent 重定向场景，5 个 guard 证明义务 |
| `static-m2` | 11 层 70 项目录 | `2.0.0` | 输出逐项目录结论；14 个 taint-required 项均有 FlowDroid source/sink 模型（`--enable-ifds` 启用 IFDS 求解器；默认 CHA 调用图路径，PLAN-008。AppShark 已按 DEC-031 移除） |

`70/70 resolved` 表示目录项都有 `hit/not_seen/inconclusive`，不表示 70 项漏洞
均已由对应强度的证据确认，也不表示真实漏洞召回率 100%。目标、37 项用户清单
与 70 项内部 taxonomy 的关系、14 个必须污点分析的项目及 LLM 证据边界见
[`10_goal_scope_taint_llm.md`](10_goal_scope_taint_llm.md)；工具输入/输出/依赖和
新编排见 [`11_tool_llm_orchestration.md`](11_tool_llm_orchestration.md)。

## 输出格式

每次扫描在 `--output` 目录下生成：

| 文件 | 说明 |
|------|------|
| `findings.json` | 所有 finding 的 JSON 数组，包含 verdict、source、sink、逐节点 taint path、guard、confidence、证据链和修复建议 |
| `report.md` | 人类可读的 Markdown 报告，展示 source/sink 代码定位、source→sink 传播路径、guard 分析和整改建议；可用渲染脚本生成 HTML |
| `run.json` | 运行元数据（scan_id、APK SHA-256、profile、耗时） |
| `facts.jsonl` | 原始检测事实流（Manifest + Semgrep + FlowDroid + LLM；appshark stage 槽位仅为产物 schema 兼容保留，引擎已按 DEC-031 移除） |

### Finding 结构

```json
{
  "finding_id": "AMPKIT-DLW-xxxxxxxxxxxxxxxx",
  "scenario_id": "android.deeplink-webview",
  "verdict": "actionable_static",
  "guard": { "status": "not_seen", "policy": "deeplink-webview-allowlist/v1" },
  "evidence_type": "static_taint_path",
  "confidence": "high",
  "source": {
    "method_signature": "<android.content.Intent: android.net.Uri getData()>",
    "display": { "path": "com/example/MainActivity.java", "line": 18, "precision": "statement" }
  },
  "sink": {
    "method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    "display": { "path": "com/example/MainActivity.java", "line": 26, "precision": "statement" }
  },
  "taint_path_mapped": [
    { "line_number": 18, "statement": "Intent.getData()", "precision": "statement" },
    { "line_number": 20, "statement": "Uri.getQueryParameter(\"url\")", "precision": "statement" },
    { "line_number": 26, "statement": "WebView.loadUrl(value)", "precision": "statement" }
  ],
  "evidence_chain": { ... },
  "remediation": "仅允许业务需要的 https host；校验失败立即返回。"
}
```

### Verdict 分级

| Verdict | 含义 | 证据要求 |
|---------|------|---------|
| `actionable_static` | 静态确认漏洞，无有效 guard | taint path + guard 评估 |
| `needs_review` | 有 source/sink 但 guard 未完全证明 | ≥1 引擎发现 + guard seen_not_proven |
| `suppressed` | taint path 存在但 guard 有效阻断 | taint path + 结构化控制流证明 |
| `inconclusive` | 分析不完整或工具失败 | 覆盖缺口列出 |
| `not_seen` | 未检测到相关代码 | — |

## 项目结构

```
ampkit_static/           # 主程序
├── __init__.py          # 版本号
├── cli.py               # CLI 入口 (ampkit scan)
├── pipeline.py          # 扫描主流程 (aapt2 → jadx → semgrep → taint → judge → report)
├── scenario_pack.py     # 场景包加载器
├── guard_evaluators.py  # Guard 评估器 (deeplink-webview + intent-redirect)
├── flowdroid_adapter.py # FlowDroid 污点分析适配器 (primary taint engine)
├── signature_discovery.py # 方法声明锚点 → 可追溯 Soot source
├── source_mapper.py     # Jimple 路径节点 → JADX 文件/方法/语句
├── llm_adapter.py       # 可选、受约束的 LLM 语义复核器
├── union_aggregator.py  # 多引擎 UNION 聚合器
├── cross_validation.py  # 兼容模块；主流程已由单次复核取代
├── evidence_chain.py    # 证据链构建器 + Verdict 分级
└── full_validation.py   # 全量验证

rules/                   # 检测规则
├── semgrep/             # Semgrep YAML 规则
└── appshark/            # AppShark JSON 规则（引擎已按 DEC-031 移除；目录随
                         #   ifds.py 兼容层与 golden schema 保留，运行时休眠）

prototype/               # 夹具 APK
├── falsification-001/   # deeplink-webview 夹具 (vulnerable / safe)
├── flutter-methodchannel/ # Flutter MethodChannel 夹具（scan-flutter 轨）
├── intent-redirect/     # intent-redirect 夹具 (5 个)
└── static-scanner/      # M0 时代扫描证据存档（evidence/，非夹具；历史快照）

scripts/                 # 验收/验证脚本
├── bootstrap_static_m0.sh    # 工具链安装
├── verify_static_slice.sh    # M0 回归验证
├── verify_intent_redirect.sh # M1 intent-redirect 验证
├── verify_contracts.sh       # 数据契约验证
├── run_fault_matrix.sh       # 故障注入测试
├── benchmark_static_m0.sh    # 性能基准
└── render_static_html_report.py  # HTML 报告渲染

specs/                   # 规格文档
├── 00-master-pipeline.md           # 19 Spec 可执行流水线
└── 001-intent-redirect-scenario/   # Intent Redirect 场景 spec

tests/                   # 单元测试
scenario-pack.json       # 场景包配置 (当前: static-m2@2.0.0)
appshark-patches/        # AppShark 补丁 (ExitTrap / newFunctionSignature / AnalysisLoop)
                         #   —— 历史遗留：引擎已按 DEC-031 移除，目录待清理轮删除
```

## LLM 引擎配置

LLM 是显式 opt-in 的受约束语义复核层，只消费工具已定位的路径或无路径诊断。
它不进入 finding UNION，不生成 source/sink signature，不改变 verdict/confidence，
也不计为形式化污点路径。旧的第二次 Gap 扫描和 LLM 交叉验证已由这一次复核取代。
只有传入 `--llm` 且配置 API Key 时才启用；`.env` 不会静默打开 LLM。

```bash
cp .env.example .env
```

编辑 `.env`：

```bash
# API 提供方: anthropic | openai | openai-compatible
AMPKIT_LLM_API=anthropic

# API Key
AMPKIT_LLM_API_KEY=sk-ant-api03-...

# 模型（默认: claude-haiku-4-5-20251001）
AMPKIT_LLM_MODEL=claude-haiku-4-5-20251001

# 可选: 代理地址
# AMPKIT_LLM_API_BASE=https://your-proxy.example.com/v1
```

运行时启用：

```bash
./ampkit scan <apk> --profile static-m2 --llm --output evidence/scan-llm
```

## 验证与回归

```bash
# M0 回归（deeplink-webview）
./scripts/verify_static_slice.sh evidence/e2e/vulnerable evidence/e2e/safe

# M1 验收（intent-redirect 5 夹具）
./scripts/verify_intent_redirect.sh

# 数据契约验证
./scripts/verify_contracts.sh evidence/e2e/vulnerable evidence/e2e/safe

# 故障注入测试
./scripts/run_fault_matrix.sh

# 性能基准
./scripts/benchmark_static_m0.sh --profile static-m2

# 单元测试
python3 -m pytest -q
```

## 架构概览

```
APK
 │
 ├─ aapt2 ──→ manifest/component facts
 ├─ JADX ──→ Java sources ──→ Semgrep source/sink/guard anchors
 ├─ versioned source/sink models + deterministic app-source discovery
 ├─ FlowDroid ──→ machine paths + completion diagnostics（IFDS，--enable-ifds）
 └─ FlowDroid CHA ──→ callgraph export（默认路径，PLAN-008）
                  │
                  └─ source/sink routing → source mapping → path canonicalization
                     └─ tool UNION → Judge → Evidence chain → Report
                                       └─ optional LLM advisory review
```

核心原则：
- **检测阶段**: 14 类 taint 场景全部执行主污点引擎；Semgrep 只做定位和优先级，不是 allow-list
- **聚合阶段**: 只有确定性工具路径进入 UNION；嵌套路径保留最长 witness 并记录佐证引擎
- **Judge 阶段**: 版本化剪枝 —— 去误报，但永远不删真阳性
- **证据阶段**: 每条 finding 必须有完整证据链
- **覆盖口径**: 目录解析、detector 配置、运行完成、证据确认分别计数
- **LLM 边界**: 只提供旁注式语义意见；不能创建 finding 或改写工具结论

## License

Internal use only.
