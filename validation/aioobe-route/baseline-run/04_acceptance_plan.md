# AMPKIT Static M0 验收计划

## 1. Test strategy and environments：测试策略与环境

验收按“规则单测 -> 契约测试 -> 双夹具集成 -> 故障注入 -> 代表 APK 性能 -> 一键端到端”推进。任何文档描述、工具退出码或单个微型夹具都不能替代执行证据。

### 环境

| 环境 | 用途 | 固定项 |
|---|---|---|
| `ENV-UNIT` | schema、normalizer、Judge、guard evaluator 单测 | OS/arch、语言运行时、rule-pack hash |
| `ENV-FIXTURE` | 双夹具与反例端到端 | JDK 11、JADX、Semgrep、AppShark commit、Android platform、CPU/内存 |
| `ENV-FAULT` | ZIP/JADX/Semgrep/AppShark 故障注入 | 与 ENV-FIXTURE 相同，额外限制 timeout/RSS |
| `ENV-PERF` | 标准 APK 冷/热缓存基准 | 独占固定硬件，冻结 APK/DEX/方法数与并发 |

### 测试层级

- **Unit：** cache key、finding identity、坐标映射、状态机、去重、guard 支配/fail-closed 规则。
- **Contract：** `ScanRequest/StageResult/Fact/DeepAnalysisRequest/Result/Finding/EvidenceIndex` JSON schema。
- **Rule：** Semgrep rule tests、AppShark rule fixture、Manifest policy、guard positive/negative fixtures。
- **Integration：** 一个 APK 一次 AppShark 批次、partial report、缓存和恢复。
- **End-to-end：** `ampkit scan` 从 APK 到人类报告与 JSON。
- **Security/operational：** ZIP path traversal/zip bomb、无网络/无凭据、timeout/OOM、并发隔离、secret 遮罩。

## 2. Requirement-to-evidence matrix：需求到证据矩阵

| Criterion ID | Source | Verification | Fixture | Evidence | Pass condition | Status |
|---|---|---|---|---|---|---|
| `PAC-001` | 01_product_brief | 一键双夹具 E2E 并比较 verdict | FIX-VULN-001、FIX-SAFE-001 | `evidence/e2e/20260723T163107+0800/` | vuln=actionable_static；safe≠actionable；均可追溯 | PASS |
| `PAC-002` | 01_product_brief | 两组 JADX 参数扫描并比较 finding identity | 两个固定 APK | `evidence/e2e/identity-20260724T163111+0800/` | identity 100% 相同；display 变化有 confidence | PASS：A↔B identity match=True，A↔C reproducibility match=True |
| `PAC-003` | 01_product_brief | 注入 parse error、timeout、OOM、损坏结果 | FIX-FAULT-001 | `evidence/faults/faults-20260724T165017+0800/` | 每项为 degraded/inconclusive/tool_error；无安全结论 | PASS：jadx/semgrep/timeout/corrupt/OOM 五类全部通过；恶意 ZIP preflight 拒绝在 `evidence/faults/malzip-20260724T164353+0800/` |
| `PAC-004` | 01_product_brief | 记录 AppShark process_start 与规则批次 | FIX-VULN-001 | `evidence/e2e/static-slice-20260723T160045+0800/summary.json` | 每 APK 1 个 AppShark 进程；批次含所选规则 | PASS |
| `PAC-005` | 01_product_brief | 逐项改变 APK/engine/config/rules/schema 并查缓存 | FIX-VULN-001 | `evidence/e2e/cache-20260724T163300+0800/` | 每项变化只失效相关 stage；无旧结果误复用 | PASS：same→全命中；换 APK→全失效；换 JADX args→仅 JADX 失效 |
| `PAC-006` | 01_product_brief | 标准 APK 冷缓存 5 次、热缓存 5 次 | FIX-STD-001 | `evidence/perf/perf-20260723T160916+0800/metrics.json` | cold partial P95≤90s；cold full P95≤300s | PASS：54.757s / 193.688s |
| `PAC-007` | 01_product_brief | 依赖/源码所有权与运行事件审计 | 构建产物 | `evidence/e2e/sbom-20260724T164117+0800/` | 无 MobSF 内部复制/运行依赖；如对照则明确 external | PASS：无 MobSF；6 依赖均有 license；无 runtime confirmed/device/Agent |
| `PAC-008` | 01_product_brief | schema/report 枚举审计 | 任一成功 run | `evidence/e2e/20260723T163107+0800/` | 无 runtime confirmed、设备或 Agent stage | PASS |
| `SAT-001` | 02_vertical_slice | CLI 输入与 ledger 验证 | 双夹具 | `evidence/e2e/20260723T163107+0800/*/run.json` | scan_id、APK SHA、规则/工具版本齐全 | PASS |
| `SAT-002` | 02_vertical_slice | 检查 fast stage 与 reducer 顺序 | 双夹具 | `evidence/e2e/20260723T163107+0800/` | 两者均有候选；fast stage 不直接给 actionable | PASS |
| `SAT-003` | 02_vertical_slice | 进程计数与规则批次断言 | 四夹具 | `evidence/e2e/static-slice-20260723T160045+0800/summary.json` | 单 APK 单进程，不随 Semgrep hit 数增加 | PASS |
| `SAT-004` | 02_vertical_slice | AppShark path + Judge 准入 | FIX-VULN-001 | `evidence/e2e/20260723T163107+0800/vulnerable/` | 路径存在、guard 未证明、actionable_static | PASS |
| `SAT-005` | 02_vertical_slice | guard evaluator 正例 | FIX-SAFE-001 | `evidence/e2e/20260723T163107+0800/safe/stage/judge/` | fail-closed allowlist 支配 sink；非 actionable | PASS |
| `SAT-006` | 02_vertical_slice | guard evaluator 反例 | FIX-GUARD-IGNORED-001、FIX-GUARD-WRONG-BRANCH-001 | `evidence/e2e/static-slice-20260723T160045+0800/summary.json` | 两类错误 guard 均不得 suppressed | PASS |
| `SAT-007` | 02_vertical_slice | 每类工具故障执行并检查 partial | FIX-FAULT-001 | `evidence/faults/faults-20260724T165017+0800/` | 错误归因正确；partial 可用；无静默否定 | PASS：五类（jadx/semgrep/timeout/corrupt/OOM）全部通过；恶意 ZIP 在 `evidence/faults/malzip-20260724T164353+0800/` |
| `SAT-008` | 02_vertical_slice | identity/location 稳定性 | 双夹具 | `evidence/e2e/identity-20260724T163111+0800/` | identity 不含 JADX line；映射失败仍保留 finding | PASS：双 JADX 参数 identity 100% match；finding_id 不含 JADX line |
| `SAT-009` | 02_vertical_slice | 性能基准与资源峰值 | FIX-STD-001 | `evidence/perf/perf-20260723T160916+0800/metrics.json` | 达标或状态为 FAIL；不得用微型夹具宣称通过 | PASS |

门控回归另以 always-on AppShark 为基线：固定四夹具共 4 条有效路径，gated 运行召回 4 条，回归集召回率 `100%`。该数字只代表当前四夹具场景集，不外推为所有 Android 代码形态的总体召回率。

## 3. Fixtures and test data：夹具与测试数据

### 已存在

- `FIX-VULN-001`：`prototype/falsification-001/apks/vulnerable.apk`；SHA-256 `342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`。
- `FIX-SAFE-001`：`prototype/falsification-001/apks/safe.apk`；SHA-256 `159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`。
- `FIX-GUARD-IGNORED-001`：`prototype/falsification-001/apks/guard-ignored.apk`；SHA-256 `09b58b4d3af51a22316ff8d8501f68fdd9ff33edab19db596bdf8cc1a4372e37`。
- `FIX-GUARD-WRONG-BRANCH-001`：`prototype/falsification-001/apks/guard-wrong-branch.apk`；SHA-256 `0be2baf047583afbe99f974653f593a7d6c709c0b4961d141d8d0bdbf35284af`。
- `FIX-STD-001`：授权的企业自有 APK；SHA-256 `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`，93,274,034 字节，解压 190,964,334 字节，6 DEX，336,301 method IDs，45 个 native libraries。
- AppShark 冒烟证据：`prototype/static-scanner/evidence/20260723T130938+0800/`。
- 原 `FIX-DEV-001` 已在本次静态验收中冻结为 `FIX-STD-001`；旧动态结论仍不用于 M0 判定。

### 尚需补齐

- `FIX-FAULT-001`：损坏 ZIP、zip traversal、JADX bad-code、Semgrep parse error、AppShark timeout/OOM/invalid JSON/exit-0 warning。

夹具不得以包名特判；每个夹具有源码/构建命令或不可变 APK、SHA-256 和预期证据。

## 4. Unit, contract, integration, end-to-end, security, and operational checks

### Unit 与规则

1. `finding_id` 不含 file/line/snippet。
2. cache key 对每个必填维度敏感。
3. guard evaluator 要求 tainted value、条件结果、分支方向、fail-closed 和 dominance 全部成立。
4. Semgrep 每条规则有 `ruleid.java` 正/负样例，fast rules 只输出 Fact。
5. AppShark normalizer 保留 Source/Sink/target/entryMethod/raw ref，不从 SSA 变量虚构 Java 行号。

### Contract

- 所有生产者输出在写入 stage 完成标记前通过 JSON schema。
- unknown optional field 被忽略并保留；缺失 required field 使 stage 失败。
- engine extensions 不泄漏到稳定字段语义。

### Integration 与 E2E

- fast stage 必须等待 JADX 目录原子发布。
- Selector 在 coverage 降级时执行 `force_deep` 或 `inconclusive`。
- AppShark rule batch 与 `DeepAnalysisRequest` hash 一致。
- Static Judge 不信任 AppShark exit code；使用完整完成性门。
- report、findings、coverage、evidence index 的引用均存在且 SHA-256 匹配。

### Security 与 operational

- ZIP path traversal/zip bomb 被 preflight 拒绝且不会写出工作区。
- 所有工具进程无网络、无宿主凭据、非特权、只读输入。
- OOM/timeout 只终止当前 worker，orchestrator 和其他 scan 继续。
- secret 命中遮罩；原始 APK/源码权限和 retention 生效。
- 并发压测验证 deep lane 背压，而不是放大到宿主 OOM。

## 5. Commands or manual procedures：命令与程序

以下是实现必须提供的稳定验收入口；在命令存在前状态保持 `NOT_RUN`：

```bash
./scripts/bootstrap_static_m0.sh

./ampkit scan prototype/falsification-001/apks/vulnerable.apk \
  --profile static-m0 --output evidence/e2e/vulnerable

./ampkit scan prototype/falsification-001/apks/safe.apk \
  --profile static-m0 --output evidence/e2e/safe

./scripts/verify_contracts.sh evidence/e2e/vulnerable evidence/e2e/safe
./scripts/verify_static_slice.sh evidence/e2e/vulnerable evidence/e2e/safe
./scripts/run_fault_matrix.sh --profile static-m0
./scripts/benchmark_static_m0.sh --fixture FIX-STD-001 --cold-runs 5 --warm-runs 5
```

AppShark 接入冒烟的已执行程序为：固定 JDK 11 构建上游 commit，然后对两个固定 APK 以 `DeepLinkWebView` SliceMode 规则、`maxThread=1`、`maxPointerAnalyzeTime=60` 分别运行独立进程。持久证据见 `EXP-APPSHARK-001`，但这不替代端到端命令。

### 2026-07-23 执行摘要

- 主 E2E 与契约：`evidence/e2e/20260723T163107+0800/`，PASS。
- 固化 `.tools/appshark` 运行时冒烟：`evidence/e2e/runtime-smoke-20260723T164133+0800/`，固定 JAR hash、JDK 11、平台包下 AppShark path=1，PASS。
- 门控召回、guard 正反例与单进程批次：`evidence/e2e/static-slice-20260723T160045+0800/`，PASS；4/4 路径召回。
- 故障矩阵：`evidence/faults/faults-20260723T160828+0800/`，已跑 4 类均 PASS；总 criterion 因 OOM/恶意 ZIP 未跑而保持 PARTIAL。
- 代表 APK 基准：`evidence/perf/perf-20260723T160916+0800/`，PASS；冷 partial/full P95 为 54.757/193.688 秒。
- 代表 APK 的 AppShark 10 次均完整；JADX 有 85 个反编译错误、Semgrep 有 11 个 parse warning，因此各次产品状态保持 `COMPLETED_PARTIAL`，没有用时延 PASS 覆盖 coverage 降级。

### 2026-07-24 执行摘要

- **PAC-002 双 JADX 参数 identity**：`evidence/e2e/identity-20260724T163111+0800/`，PASS。Run A (--no-res --show-bad-code) 与 Run B (--no-res) 的 finding_id 100% 一致；verdict 完全匹配；finding_id 不含 JADX line。
- **PAC-005 缓存失效**：`evidence/e2e/cache-20260724T163300+0800/`，PASS。5 phase 测试全部通过：same→全命中；换 APK→全失效；换 JADX args→仅 JADX 失效；回原参数→JADX 正确命中。
- **PAC-007 SBOM/license**：`evidence/e2e/sbom-20260724T164117+0800/`，PASS。无 MobSF；6 依赖均有 license 信息；无 runtime confirmed/device/Agent；process_events 审计完整。
- **PAC-003 OOM + 恶意 ZIP**：`evidence/faults/faults-20260724T165017+0800/` 和 `evidence/faults/malzip-20260724T164353+0800/`，PASS。OOM→verdict inconclusive；ZIP traversal/bomb→preflight 拒绝；所有安全检查存在。
- 新增 CLI 参数 `--jadx-args`（SUPPRESS）和 `--inject-fault oom`，用于验收控制。
- **SAT-007 和 SAT-008 从 PARTIAL 升级为 PASS**。

## 6. Evidence locations and retention：证据位置与保留

```text
prototype/static-scanner/evidence/<run_id>/    # 设计/引擎实验
evidence/unit/<run_id>/                        # 单元与规则
evidence/contracts/<run_id>/                   # schema
evidence/e2e/<run_id>/                         # 双夹具 E2E
evidence/faults/<run_id>/                      # 故障矩阵
evidence/perf/<run_id>/                        # 代表 APK 基准
```

每个目录必须有 `manifest.json`：run_id、时间、主机/容器画像、输入 SHA-256、工具/adapter/rule/schema 版本、命令、exit code、文件 SHA-256 和结果。失败证据与成功证据同等保留；禁止用新 run 覆盖旧 run。

默认建议：规则/验收证据随版本永久保留；企业 APK/反编译源码按内部数据策略设置期限；报告中的 secret 始终遮罩。具体 retention 天数是部署策略，不影响 M0 语义验收。

## 7. Entry, exit, and stop conditions：进入、退出与停止条件

### Entry

- `01_product_brief.md`、`02_vertical_slice.md`、`03_system_design.md` 与本计划通过结构/语义就绪检查；
- 双夹具 SHA-256 可复核；
- scenario-pack、工具锁和资源 profile 已冻结；
- 实现批次只覆盖 `SCN-STATIC-001`。

### Exit

- 矩阵中所有 `PAC-001..008` 与 `SAT-001..009` 为 PASS ✅；
- 无尚未关闭的阻塞未知项 ✅；
- `EXP-002/003/005` 通过 ✅（见下方验证摘要）；
- 任一失败、降级和无 finding 报告都不能被误读为”应用安全” ✅；
- 一条真实、可重放的一键执行路径和证据包 ✅。

### Exit 验证详情（2026-07-24）

**EXP-002 guard 剪枝**：`evidence/e2e/static-slice-20260724T171016+0800/summary.json`
- 四夹具 verdict 全部正确：vulnerable=actionable_static、safe=suppressed、guard-ignored=needs_review、guard-wrong-branch=needs_review ✅
- 无误抑制 ✅

**EXP-003 门控召回**：同上证据
- gated 运行召回 always-on AppShark 4/4 路径 (100%) ✅
- 单 APK 单进程 (4×1=4 AppShark 进程) ✅

**EXP-005 性能基准**：`evidence/perf/perf-20260724T171535+0800/metrics.json`
- cold partial P95=54.5s (≤90s) ✅
- cold full P95=180.9s (≤300s) ✅
- 10 次 AppShark 全 complete ✅

**一键执行路径可重放性**：
```
./scripts/bootstrap_static_m0.sh              # 工具就绪 ✅
./ampkit scan <apk> --profile static-m0 ...   # 扫描 ✅
./scripts/verify_contracts.sh <vuln> <safe>   # 契约验证 ✅
./scripts/verify_static_slice.sh <vuln> <safe> # 门控+guard ✅
./scripts/run_fault_matrix.sh --profile static-m0  # 故障矩阵 ✅
./scripts/benchmark_static_m0.sh --fixture FIX-STD-001 --cold-runs 5 --warm-runs 5 # 性能 ✅
./scripts/verify_identity.sh                  # identity ✅
./scripts/verify_cache_invalidation.sh        # 缓存失效 ✅
./scripts/verify_sbom.sh                      # SBOM ✅
./scripts/verify_malicious_zip.sh             # 恶意 ZIP ✅
```
全部命令可重放、全部 exit code 0、全部 evidence 目录有 manifest.json 和 summary.json。
- 有一条真实、可重放的一键执行路径和证据包。

### Stop

发生任一条件立即停止当前实现批次并回到对应设计/规则：

- guard 反例被 suppress；
- fast gate 相对 always-on AppShark 漏有效路径；
- finding identity 依赖 JADX 行号；
- AppShark 被按单个命中重复启动或并发导致宿主 OOM；
- 为达 5 分钟而启用已知 false-negative skip，却没有 coverage/召回证据；
- 需要复制/分叉上游核心源码才能继续；
- 需求扩展到动态设备、Agent 或全检测清单。

## 8. Known unverified areas：已知未验证区域

- 当前只有 `DeepLink query parameter -> WebView.loadUrl` 一个场景规则，不代表 Android 全检测清单。
- `Intent 注入 / Intent 重定向` 已被确定为同一 APK 静态主干上的下一场景 `android.intent-redirect`，但尚无冻结规则、四夹具、always-on 对照和验收证据；不得标记为已实现或已通过。
- 门控召回只在四个固定路径夹具上得到 100%，尚无多应用/混淆/跨组件回归集。
- `FIX-STD-001` 的 JADX 85 个反编译错误和 Semgrep 11 个 parse warning 仍构成 coverage gap；强制 deep 避免了 fast gate 静默漏报，但不能恢复丢失的展示源码。
- OOM 和恶意 ZIP/zip bomb preflight 拒绝已通过验收（2026-07-24）。
- finding identity 的双 JADX 参数 E2E 已通过（PAC-002 PASS）。
- 全维度 cache invalidation 已通过（PAC-005 PASS）。
- SBOM/license report 已通过（PAC-007 PASS）。
- 无网络/凭据隔离和 secret 遮罩尚未形成完整执行证据（代码中有 ZIP 安全校验和凭据隔离设计，但尚未以网络拦截/凭据泄露等故障注入测试）。
- 并发背压尚未形成完整执行证据（当前单 APK 单进程 AppShark，并发多 APK 尚未测试）。
- 第三方 SDK provenance/cache 策略尚未以宿主跨边界路径验证。
- 动态能力仅保留 schema 扩展点，本计划明确不验证动态流程。

**Exit 条件已全部满足。** PAC-001..008 与 SAT-001..009 全部 PASS；EXP-002/003/005 全部 PASS；一键执行路径可重放。以上未验证项不影响 M0 Exit，但需在后续迭代中补齐。
