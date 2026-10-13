# AIPK — Current State Document

> **This is the single source of truth for every new Claude session.**
> Read this first, then branch into specific files as needed.
> Last updated: 2026-09-28

## What This Project Is

AIPK Static is an **AI-augmented Android security scanner** for internal enterprise apps.
Developer submits APK → pipeline runs static analysis → produces a vulnerability report with evidence chain and verdict grading.

**Target user**: Developers who are NOT security experts. They self-serve via `ampkit scan`.

## Current Version

- **Code version**: `2.1.14`——**2.1.14 已上线容器**（部署+重启 2026-10-13 09:26:11，PID 14130/PPID=1；A1~A6 6/6 PASS；公网 openapi=2.1.14；云端浙里报复验 counts 安全9/风险16/未检测0〔LLM 复核收紧 3.4.6 安全→风险〕= 首轮报告口径。**2.1.14 = GREY 判据硬化回退（用户拍板）**：五处回退恢复首轮机器轨口径——3.1.4 API 命中即安全（撤 Stetho 反向证据）/3.2.3 SP 使用即安全（撤敏感键合取）/3.4.6 带旗标即安全（撤同文件合取）/3.7.5 canary 占比即安全（撤核心 so 判据）/3.1.6 frida 命中即安全（撤扫描上下文强证据）；skill 源+vendor 同步，浙里报机器轨 安全10/风险15（首轮 9/16 中的 3.4.6 差异系当时人工复核收紧非机器轨）。**前史 2.1.13（10-12 14:51）**：历史列表前端 slice(0,5) 只呈现最近 5 份报告（服务端全量返回）；hint「最近 5 份报告 · 刷新」；老轨 31 行应用名恢复拍板不做。**2.1.12（14:32）**：apk_name 改用 findings.app_label + 刷新链接 + 聚焦自动重拉。**2.1.11（14:10）**：重启持久化（_disk_baseline_job 磁盘重建，38 行恢复）+ 返回平台入口（新模板 nav-home + 旧报告服务时注入 _RETURN_HOME_BANNER）。**2.1.10（14:04）**：持久化+新模板按钮。**2.1.9（10-12 12:28，web 合规轨换水管轮）**，PID 13176/PPID=1；A1~A6 6/6 PASS；公网 openapi=2.1.13 + 前端「最近 5 份报告」已下发。**2.1.13 = 历史列表截断（用户拍板）**：前端 slice(0,5) 只呈现最近 5 份报告（服务端仍全量返回，磁盘恢复/报告 URL 不受影响）；hint 改「最近 5 份报告 · 刷新」；老轨 31 行应用名恢复**拍板不做**。**前史 2.1.12（14:32）**：apk_name 改用 findings.app_label（浙里报测试/政采云）+ 刷新链接 + 窗口聚焦自动重拉。**前史 2.1.11（14:10 上线，两报障修复车）**：①重启持久化（manager 内存表重启丢空→_disk_baseline_job 磁盘重建，历史/报告/artifact 路由复活，38 行恢复）②返回平台入口（新模板 nav-home + 旧报告服务时注入 _RETURN_HOME_BANNER，报障 URL 公网 200+按钮在位）；**2.1.10（14:04）= 持久化+新模板按钮（历史字节无按钮→2.1.11 补注入）**；用户报障 URL baseline-20261012133934-d30c55 公网 200+返回按钮；SSE 终态短路收流；tests/test_webapp_restart_persistence.py 6 例。**再前史 2.1.9（12:28 上线，web 合规轨换水管轮）**，PID 12254/PPID=1；deploy-verify A1~A6 6/6 PASS @2.1.11/rev9；公网 openapi=2.1.11；**两报障修复实证**：用户报障 URL `baseline-20261012133934-d30c55` 公网 200 + 返回按钮在位、`/api/scans` 磁盘恢复 38 行历史）。**2.1.10/2.1.11 = 报障修复车**：①**重启持久化**——manager 内存表重启丢空 → `_disk_baseline_job/_disk_baseline_ids` 从 `/data/baselines/<id>/` 产物重建 done 态 job，`manager.get/list` 磁盘兜底（历史/报告/artifact/status 路由全部复活），SSE 对终态短路收流；②**返回平台入口**——新模板 nav 加 nav-home（`href=/` 相对路径本地/云端通用）+ **旧报告服务时注入**（`_RETURN_HOME_BANNER`：`/report` 路由读出无「返回平台首页」字样 → body 前插角标，历史产物立即获得入口）。新增 `tests/test_webapp_restart_persistence.py` 5 例；880 passed + pr_gate 全绿。**前史 2.1.9（2026-10-12 12:28 上线，web 合规轨换水管轮）**，PID 12609/PPID=1；A1~A6 6/6 PASS；公网 openapi=2.1.12；历史 API 38 行全部显示应用名〔浙里报测试/政采云〕。**2.1.12 = 历史行体验修复**：apk_name 改用 findings.app_label（回退上传文件名）；历史卡加「刷新」链接 + 窗口聚焦自动重拉。**前史 2.1.11（14:10 上线，两报障修复车）**：①重启持久化（manager 内存表重启丢空→_disk_baseline_job 磁盘重建，历史/报告/artifact 路由复活，38 行恢复）②返回平台入口（新模板 nav-home + 旧报告服务时注入 _RETURN_HOME_BANNER，报障 URL 公网 200+按钮在位）；**2.1.10（14:04）= 持久化+新模板按钮（历史字节无按钮→2.1.11 补注入）**；用户报障 URL baseline-20261012133934-d30c55 公网 200+返回按钮；SSE 终态短路收流；tests/test_webapp_restart_persistence.py 6 例。**再前史 2.1.9（12:28 上线，web 合规轨换水管轮）**，PID 12254/PPID=1；deploy-verify A1~A6 6/6 PASS @2.1.11/rev9；公网 openapi=2.1.11；**两报障修复实证**：用户报障 URL `baseline-20261012133934-d30c55` 公网 200 + 返回按钮在位、`/api/scans` 磁盘恢复 38 行历史）。**2.1.10/2.1.11 = 报障修复车**：①**重启持久化**——manager 内存表重启丢空 → `_disk_baseline_job/_disk_baseline_ids` 从 `/data/baselines/<id>/` 产物重建 done 态 job，`manager.get/list` 磁盘兜底（历史/报告/artifact/status 路由全部复活），SSE 对终态短路收流；②**返回平台入口**——新模板 nav 加 nav-home（`href=/` 相对路径本地/云端通用）+ **旧报告服务时注入**（`_RETURN_HOME_BANNER`：`/report` 路由读出无「返回平台首页」字样 → body 前插角标，历史产物立即获得入口）。新增 `tests/test_webapp_restart_persistence.py` 5 例；880 passed + pr_gate 全绿。**前史 2.1.9（2026-10-12 12:28 上线，web 合规轨换水管轮）**：`/api/baseline` 引擎从 `ampkit_static.baseline.run_baseline`（37 项 pack 判据，**web 侧整体抛弃**）切到 **baseline-compliance-detect skill scanner**（25 项用户指定清单；vendor 运行源 `ampkit_static/baseline_skill/`，reverse-skill checkout 是作者源不进包，同步守护 `test_baseline_skill_sync`）；六阶段 decode/decompile/faces/detect/review/report；产物 findings.json + report-baseline.html→report.html（`/report` 路由零改动）；三态值域 风险/安全/未检测；**review = LLM 形态复核（单向棘轮：LLM 只能收紧，向安全放松一律拒绝留痕）**；判据按 GREY 人工核验口径硬化（3.1.4 Stetho 反向证据/3.2.3 敏感键×putString 合取/3.4.6 同文件旗标合取/3.7.5 核心 so canary）；报告 GREY 同构（清单第四列=判定形态短语、详情卡左侧色条、剔除总览检测对象面板+报告信息段）；双样本 `ACCEPT_RC=OK`（gpc 政采云 4.80.1 + zlb 浙里报 3.0.3：安全6/风险19/未检测0，GREY 25/25 对齐）——**容器 LLM 复核通路坑（已修）**：容器默认网关 `ai-platform` 无资源分配（biz_error 400），`/data/aipk-web.env` 钉 `AMPKIT_LLM_API_KEY`+`ANTHROPIC_BASE_URL=ai-gateway.prod.cai-inc.com`+`AMPKIT_LLM_MODEL=Bailian-Qwen3.7-Max` 修复；复核 never-silent 兜机器轨。**注意**：CLI `ampkit baseline`（老 37 项轨）未动，仅 web 接口换管。
- **Scenario pack**: `static-m2@2.0.0` (28 scenarios，漏洞轨)
- **Baseline pack**: `baseline-37` **rev 8**（合规轨；rev6 = 3.7.1 撤出 pub 判据；rev7 = G4 action 文本卫生（判据/真值/账本零变化）；**rev8 = 判据改造车（2.1.6）非零变化**：3.1.6 frida 族入判据 + TracerPid 改 B-lite 库级防御上下文共现（D-A2-2/拍板①，裸串=意图信号被字节证伪）+ 3.1.1/3.1.2 窄读形态过滤（D-A2-6，鉴权转发排除）+ 3.2.3 sensitive_keys 26→71（R5 复合键，JR/T 0171 C2/C3 引用+作者裁决，`docs/findings/2026-09-24-r5-sensitive-keys-authoring.md`）。**W2R 白名单扩为 {3.1.1,3.1.2,3.1.6,3.2.3}**（3.2.3 W-1 重拍板 2026-09-24：device 族键双样本合取命中〔穷举核验 15 文件/11 三方 SDK 真写入；**生产 caps 下存活 1 命中** = GPCClientApp device_id——caps 口径更正如实申报，verdict=风险两口径一致〕 → gpcclient 安全→风险、浙里报 未检测→风险 19/10；A2 夹具 3.2.3 副署重开 v1.1）。账本计数零变化，BT-UT-05 仍钉死。**已随 2.1.6 上线（2026-09-24）；2.1.7 = 呈现轮，pack/判据/真值/账本零变化，rev8 仍为在线口径**）
- **Active branch**: `004-baseline-phase1`（合规轨期1；fork 点 `c178b8c8`；截至 2026-09-24 已 push 到 2.1.6 发布 commit + 回填，与 origin 同步）
- **Main branch**: `main`

## Pipeline Architecture (Current — As Implemented)

```
APK → preflight → manifest → JADX → Semgrep
                                     ↓
                              ┌─ selector (per scenario)
                              ├─ AppShark (1 process, all rules)
                              ├─ FlowDroid (1 process, shared source/sink model)
                              ├─ LLM semantic reviewer (opt-in, --llm)
                              ├─ Judge (per scenario)
                              ├─ UNION merge (dedup by scenario+source+sink)
                              ├─ DEC-028 demotion (taint_required w/o taint path → info)
                              ├─ Cross-validation (tool↔tool, LLM→tool, never LLM↔LLM)
                              ├─ LLM guard assessment (advisory, never overrides formal evaluator)
                              ├─ Evidence chain + Verdict grading (4-dimension scoring)
                              ├─ Report fields enrichment
                              └─ Report (Markdown + HTML)
```

**Key invariant**: AppShark runs 1 process per APK. FlowDroid runs 1 process per APK. LLM is opt-in.

## Module Map

| Module | Lines | Role |
|--------|-------|------|
| `pipeline.py` | 2857 | Orchestrator — scan_apk() entry point, judge, evidence chain |
| `stages/infra.py` | 174 | Shared utilities — ScanError, write_json, run_process |
| `stages/manifest.py` | 258 | aapt2 XML tree parsing, component export extraction |
| `stages/jadx.py` | 165 | JADX decompilation, source tree caching; find_jadx resolves deploy-tree `.tools` (DEC-032) |
| `stages/semgrep.py` | 338 | Semgrep pattern analysis, source/sink anchors |
| `stages/ifds.py` | 474 | IFDS path — AppShark + FlowDroid (gated by --enable-ifds) |
| `stages/report.py` | 402 | Markdown + HTML report, evidence index, checkpoints |
| `llm_adapter.py` | 2622 | LLM integration — multi-scenario review, guard assessment, prompt construction |
| `flowdroid_adapter.py` | 2660 | FlowDroid subprocess — taint analysis, Jimple/Callgraph export, CallGraph edge export, TerminationState parsing, AIOOBE diagnostics, Soot classpath-first patches (DEC-030) |
| `cha_exporter.py` | 280 | CHA callgraph edge export — JSONL format, caching, ChaExportResult |
| `graph_gate.py` | 187 | Graph integrity gate — entry coverage ≥80% blocks LLM if incomplete |
| `callgraph_verifier.py` | 280 | Callgraph-verified LLM trace — verifies LLM method signatures against CHA callgraph (DEC-028) |
| `scenario_reachability.py` | 260 | Callgraph-first scenario triage — P0/P1/P2 reachability, solver budget allocation (Plan B) |
| `guard_evaluators.py` | 804 | Guard proof obligations — per-scenario formal evaluators + LLM semantic |
| `evidence_chain.py` | 791 | 4-dimension scoring (exposure, dataflow, guard, completeness) → verdict; solver_exception/OOM/timeout → completeness=0 (DEC-029) |
| `report_fields.py` | 532 | Per-finding report contract — severity, OWASP, CVSS, remediation |
| `full_validation.py` | 514 | Detection matrix — coverage taxonomy, item-level evidence status |
| `cross_validation.py` | 481 | Tool↔Tool and LLM→Tool validation (no LLM↔LLM) |
| `union_aggregator.py` | 327 | Multi-engine dedup by scenario+source+sink |
| `source_mapper.py` | 253 | Jimple→JADX source mapping |
| `scenario_pack.py` | 241 | Scenario-pack.json loader — scenarios, profiles, selectors |
| `signature_discovery.py` | 179 | Semgrep source anchors → Soot signatures |
| `cli.py` | 207 | CLI entry point — argparse, subparsers（scan / scan-flutter / baseline）, profile selection |
| `baseline/`（9 模块 + surfaces×10） | 6632 | 合规轨全部代码 — pack(加载即校验)/context/detectors(观察)/matrix(裁决,五档+不变式+app_identity)/report(四格式；2.1.8 简化模板=总览三卡+清单四列「依据」机械合成+瘦身卡+只留报告信息；数据不裁剪红线：report.json 21 契约字段/vulns/degradations/witness 全保留)/report_html(2.1.8 同构 HTML：三卡/三段条/结果筛选/print)/runner/find_tools(DEC-032 工具解析)/ground_truth(A17 账本→夹具)；架构与落码守则见 `docs/design-baseline-compliance.md`（§11 判定指南 + AD-1~11） |

## Verdict Levels

| Verdict | Meaning | Evidence Required |
|---------|---------|-------------------|
| `proven` | Static taint path confirmed, no guard | dataflow≥2, guard≥2, completeness≥2, exposure≥1, total≥6 |
| `suppressed` | Taint path + guard proven | Same as proven but guard=0 |
| `needs_review` | Single engine / heuristic / LLM semantic | Partial evidence |
| `info` | Demoted (DEC-028) — taint_required scenario without real taint path | Evidence insufficient |
| `heuristic_only` | Semgrep source+sink pair only | No taint path |
| `not_seen` | No evidence | — |

## LLM Positioning (Final — 7 iterations resolved)

The LLM's role in the pipeline went through 7 revisions (DEC-020→021→026→027→028). Current state:

1. **LLM is a semantic reviewer, not a taint engine.** Its output is `evidence_level: llm_semantic_analysis` (dataflow=0 by default)
2. **LLM reads CHA callgraph + JADX source** (merged view, PLAN-005) — replaces old Jimple+Callgraph approach
3. **LLM never validates LLM** — cross-validation is tool↔tool and LLM→tool only
4. **LLM guard assessment is advisory** — never overrides formal_evaluator proofs
5. **LLM findings are attached to deterministic findings** as reviews, not as independent findings
6. **Exception (DEC-028)**: When FlowDroid ran `callgraph_only=True` (solver didn't execute), LLM semantic findings are NOT demoted to `info` — they are the only taint evidence available
7. **LLM Gap pass is superseded** — the single bounded reviewer already consumes path/no-path diagnostics
8. **LLM→FlowDroid feedback loop is superseded** — LLM-discovered sources/sinks are persisted as declarative extensions for future scans

### DEC-028 `callgraph_verified_llm` (implemented)

- LLM produces structured method signatures → Callgraph verifies reachability
- Verified → `dataflow=1` (not 0), verdict=needs_review, confidence=medium
- Not verified → dataflow=0 (same as current llm_semantic_analysis)
- Key files: `callgraph_verifier.py`, `tools/CallGraphExporter.java`, modified `evidence_chain.py`, `llm_adapter.py`, `pipeline.py`, `flowdroid_adapter.py`
- Status: **implemented** — 39 unit tests passing

## Active Decision Log (Effective DECs)

Superseded DECs are struck through. Only the **effective** decision matters:

| DEC | Effective Decision | Supersedes |
|-----|-------------------|------------|
| DEC-001 | Fixed fixture + JUDGE-DL-WEBVIEW-001 v1.0.0 accepted | — |
| ~~DEC-002~~ | — | → DEC-005 |
| ~~DEC-003~~ | — | → DEC-006 |
| ~~DEC-004~~ | — | → DEC-005 |
| DEC-005 | Command-level repro sufficient; project → product candidate | DEC-002,004 |
| DEC-006 | Target user = developers (not security engineers) | DEC-003 |
| ~~DEC-007~~ | — | → DEC-013 |
| DEC-008 | Self-owned APK accepted as FIX-DEV-001 | — |
| DEC-009 | Network isolation verified; no dynamic probe yet | — |
| DEC-010 | Operator declaration closes account-status gate | — |
| DEC-011 | Environment blocked (Wi-Fi on, device offline) | — |
| DEC-012 | AI Intent produced evidence; PATH-DEV-001 = inconclusive | — |
| DEC-013 | Scope → static scanner M0; dynamic deferred | DEC-007 |
| DEC-014 | Module stack: Manifest + JADX + Semgrep + AppShark + Static Judge | — |
| DEC-015 | Semantic anchors (not line numbers); guard = independent verification | — |
| DEC-016 | M0 baseline accepted: 4 fixtures, 5-min AppShark, gated recall | — |
| DEC-017 | Intent-redirect as next scenario on same static trunk | — |
| DEC-018 | AppShark → secondary; 3-layer degradation (AppShark + heuristic + FlowDroid/LLM) | — |
| DEC-019 | 3-layer doc governance: frozen (00-05) / living (DEC, scenario-pack) / milestone (06+) | — |
| DEC-020 | No real device; FlowDroid mandatory; verdict max=proven (no confirmed) | — |
| DEC-021 | LLM output ≠ formal taint path; guard = structured proof obligations; LLM "90%+" claim revoked | DEC-020 (LLM claims) |
| DEC-022 | FlowDroid IFDS solver NPE: nocallbacks fallback; solver_exception → break | — |
| DEC-023 | Each FlowDroid Source → independent taint path (was sources[0] only) | — |
| DEC-024 | Taint path nodes → JADX source mapping + short labels | — |
| DEC-025 | LLM prompt includes structured taint paths as evidence | — |
| DEC-026 | 4-dimension scoring (exposure/dataflow/guard/completeness) replaces engine-count | DEC-020 (≥2 engines) |
| DEC-027 | LLM = semantic reviewer; coverage ≠ taint coverage; 14 taint-required items | — |
| DEC-028 | `callgraph_verified_llm` evidence level — implemented | — |
| DEC-029 | AIOOBE/OOM/timeout/TerminationState≠Success → PARTIAL/ERROR; completeness=0; AbstractHost sync patch; Soot bootclasspath override | DEC-022 (solver_exception handling) |
| DEC-030 | Classpath-first patch loading (no -Xbootclasspath/p); unified _classify_flowdroid_result(); two-pass AIOOBE parser; callgraph-only classification; result_reliability check; AMPKIT_VERIFY_SOOT_PATCH gate | DEC-029 (bootclasspath on JDK 17+) |
| DEC-031 | AppShark 彻底删除; FlowDroid 改 Maven 在线拉取; android.jar 打包 part4 只留 android-30 | — |
| DEC-032 | scan_id 单一来源(修复 submit 重复生成); find_jadx() 补部署树 .tools 路径(与 find_semgrep 对齐) | — |
| DEC-033 | 公网入口大文件上传策略固化为 `platform-nginx.conf`：`client_max_body_size 256m` + 四个 600s 超时；`pack.sh` 纳入 part1 | — |
| DEC-034 | **通用合规基准层（新功能轨）**：37 项基线用扫描器自动化；双轨（漏洞报告保持 `is_security` 过滤不动 / `ampkit baseline` 独立入口+pack+值域+报告，不经 scenario-pack）；追认并修正 `pipeline.py:1509` 的 DEC-028 误引；3.1.x 按「防护代码存在性」判定；3.1.7 例外保持 proxy(中)；取证面**非对称规则**（负面结论需全面成功 / 正面命中只需一面）+ **三态** `success\|failed\|not_applicable`；pack 37 条记录 = 对外 37 项（A12 撤 a/b 拆分）；polarity 记录级（A14 撤字段级），9 项 `hit_is_safe`（3.2.3 = hit_is_risk，A13）；五档 `covered/未检测/proxy/not_applicable/floor`（A10 砍 partial 并入未检测）；判据混合粒度（确定性类存字面量清单）；**A17 真值合成函数**（真值 = findings 裸观察 × A1 scope × §6.6 归属 × §6.7 合成；pack `counts.ground_truth_ledger` 14 记录 15 条 = 唯一机器可消费账本；验收门1 = 账本口径，D22）；**A18** 3.7.5 polarity=hit_is_risk（null 7 / risk 21 / safe 9，D21）。需求文档 `12_baseline_compliance_requirements.md` | 10_goal_scope §2.1 crosswalk |

## Known Issues & Open Questions

0. **Toolchain binary lookup convention (DEC-032)** — `find_*()` must resolve via `*_BIN` env → deploy tree `.tools/...` → `PATH` → mac dev fallback. Do NOT rely on a bare hardcoded macOS path (`/opt/homebrew/bin/...`) or bare `PATH`; see `stages/jadx.py` `find_jadx()` as the canonical pattern.

0b. **部署漂移有两个轴，`pack.sh --verify` 只覆盖第一个（2026-09-21 实证）** — 轴1 = 代码漂移（旧包，09-03 的 502 事故）；**轴2 = 工具版本漂移**：代码完全同步、`--verify` 全绿，产出照样从 covered 20 掉到 8。实例：`pack.sh:53` 给部署 part5 钉 **apktool 2.9.3**、`ci.yml:60` 同版本，而 dev mac 是 **3.0.2**；**2.9.3 会枚举归档内任意 `*.dex` 去解码，3.0.2 只解 root `classes*.dex`**。真样本 gpcclient 4.80.1 里 MSA OAID SDK 的 `assets/A3AEECD8.dex` 是魔数 `cf77 4cc7` 的加密 blob（配对 `libA3AEECD8.so` 自身被娜迦保护、内含 `com/bun/miitmdid`，故长得像壳但**不是**壳）→ 2.9.3 rc=1 整体 abort → smali 面 failed → 12/37 项失去负面结论能力，账本 15 条里 5 条回归。
    **盲区形状（最该记住的）**：09-18 的 A 路径账本用 `3.0.2 × 真样本` 祝圣，CI 用 `2.9.3 × 夹具`，而 11 个夹具 APK **全部 `assets_dex=0`** —— 两条门禁各覆盖一个轴，唯一会炸的组合无人测；且 part5 版本钉死（`d6fbca44`）与账本祝圣发生在**同一天**。
    **纪律**：① 报告/matrix.json 必须落 resolved 工具版本（`matrix.py` 的 `toolchain` 现为 `{path, version}`；数据本来就有，`context.resolve_toolchain()` 早已填 `versions`，此前只序列化了 `paths`）② 祝圣真值时把工具版本写进 findings 文档 ③ 守护测试优先写成**与工具版本无关**的结构断言（如捕获 argv 断言「apktool 绝不拿到原包」；真 apktool 端到端在 dev 的 3.0.2 下**不具鉴别力**，旧代码也会过）④ 外部工具失败必须能归因到**主体**（apktool 的 `NotADexFile` 只给魔数不给路径）。详见 memory `deploy-drift-guardrail`。
    **✅ 已消除（2026-09-21）**：`pack.sh:53-54` 与 `ci.yml:60-68` 的钉版已由 2.9.3 → **3.0.2**，与 A 路径账本祝圣环境同版本，三处（pack.sh / ci.yml / 账本）已在注释里互相指认「改一处必须同步三处」。对齐后的账本验证**已在手**：本机 `find_apktool()` 解析到的就是 3.0.2，故 rev6 那次 A 路径红线跑（7 passed / 15m32s / covered 19）即是对齐版本的实证，无需重跑。⚠️ **部署侧仍需重出 part5**（`pack.sh --fetch-tools && --all`）才能让容器里的 `.tools/apktool-*` 换版——`_deploy_tree` 走 `.tools/apktool-*/` 通配，目录改名不需动代码。结构修复（`smali_ownership._build_dex_only_apk`）仍保留作纵深防御：它让「下一个异形 blob 形态」不再能击穿本面，与版本对齐是两条独立的保险。

1. **pipeline.py is 2857 lines** — decomposed into 7 stage modules (PLAN-011); further reduction possible by extracting judge/evidence-chain
2. ~~**implementation-run.json is stale**~~ — superseded by PLAN-001~011 tracking
3. ~~**No CLAUDE.md existed**~~ — this file exists and is maintained
4. ~~**callgraph_verifier.py not implemented**~~ — DEC-028 is now implemented (callgraph_verifier.py + CallGraphExporter.java)
5. **FlowDroid solver AIOOBE on large APKs** — DEC-029/030: all runtime validation fixes applied; CHA-only default path (PLAN-008) bypasses IFDS solver entirely
6. **Memory files consolidated** — 23 files indexed in MEMORY.md

### PLAN-001~011 Progress

| Plan | Status | Description |
|------|--------|-------------|
| PLAN-001 | ✅ | CHA edge export (cha_exporter.py, JSONL, CallGraphExporter.java) |
| PLAN-002 | ✅ | JADX path slice (implemented via build_merged_view) |
| PLAN-003 | ✅ | Jimple optional bypass (merged_view priority chain) |
| PLAN-004 | ✅ | Graph integrity gate (graph_gate.py, entry coverage ≥80%) |
| PLAN-005 | ✅ | Text merged view (build_merged_view, guard_assessment) |
| PLAN-006 | ✅ | LLM schema freeze (docs/schemas/llm-output-schema.md v1.0.0) |
| PLAN-007 | ✅ | Verdict state machine (default path: no proven/suppressed) |
| PLAN-008 | ✅ | Default CHA path (enable_ifds=False, --enable-ifds switch) |
| PLAN-009 | ✅ | IFDS optional path (--enable-ifds enables proven/suppressed) |
| PLAN-010 | ✅ | Comparison framework (tools/compare_paths.py, 7 APKs tested) |
| PLAN-011 | ⏳ | Delete legacy — audit complete, blocked on user confirmation |

## How to Work Here

### Running the pipeline
```bash
# Default scan (CHA callgraph + LLM + verify)
ampkit scan <apk> --profile static-m2 --output out/scan-1

# With LLM semantic review
ampkit scan <apk> --profile static-m2 --llm --output out/scan-2

# With IFDS taint solver (proven/suppressed verdicts available)
ampkit scan <apk> --profile static-m2 --enable-ifds --output out/scan-3

# Specific profile
ampkit scan <apk> --profile static-m0  # deeplink-webview only
ampkit scan <apk> --profile static-m1  # + intent-redirect
ampkit scan <apk> --profile static-m2  # all 28 scenarios
```

### Running tests
```bash
pytest tests/ -v
```

### Key files to read first
1. This file (CLAUDE.md)
2. `decision_log.md` — for the full reasoning behind any DEC
3. `scenario-pack.json` — for scenario definitions and guard configs
4. `ampkit_static/pipeline.py` — for the actual pipeline flow

### Before making changes
- Check `decision_log.md` for relevant DECs
- If you find a design flaw, **stop and critique** before implementing (per `dont-execute-bad-design` feedback)
- New scenarios go through `scenario-pack.json`, not hardcoded
- LLM findings are never equivalent to tool findings — they are advisory/semantic

### Agent 产出协议（报告分诊，2026-09-23 固化）
用户注意力是稀缺资源，所有产出（审计/实现/调研/子 Agent 报告）按固定头部交付，用户只扫头部不读正文：

1. **每个发现一条头部**：摘要（≤3 行）+ 严重程度（🔴🟠🟡🔵）+ 建议动作（修/缓/忽略 + 一句理由）
2. **只有 🔴 和「需要业务拍板」的条目升级到用户面前**，其余按建议动作自行消化或执行
3. **每天固定一个时间块批量读**——不要把产出碎片化成多条消息
4. **派出的每个子 Agent 在 spawn prompt 里必须写明此头部格式**；主会话只扫头部，转述时原样传头部、不展开正文
5. **同类低优问题出现 ≥3 次 → 写进项目 Skill** 让 Agent 以后自己消化（Skill 库随项目生长；首例：`audit-shared-vocabulary`，2026-09-19 共享词汇类命中 4 次触发）

元检查必答题：「最简的正确解法是什么？为什么没用？」自审结论全绿时主动加深一轮对抗性扫描再交。

## Document Hierarchy

```
00-05 (frozen, M0 history)  ← never modify
06-11 (milestone specs)     ← new milestones only
12_baseline_compliance_requirements.md ← 合规基准层需求（DEC-034）
decision_log.md             ← append-only, each DEC has status
scenario-pack.json          ← version-incremented (漏洞轨, 28 scenarios)
baseline-pack.json          ← version-incremented (合规轨, 37 记录 = 对外 37 项, A12 撤 a/b)
specs/00-master-pipeline.md ← 19 spec execution plan
docs/                       ← architecture docs, diagrams, onboarding
```

## Two Product Tracks (DEC-034)

| 轨 | 入口 | 配置 | 值域 | 产物 |
|---|---|---|---|---|
| **漏洞轨**（现有主功能） | `ampkit scan` | `scenario-pack.json`（28 scenarios，只跑 `domain: security` 的 25 个） | 6 级 verdict（proven/suppressed/…/not_seen） | 漏洞报告 |
| **合规轨**（DEC-034） | `ampkit baseline` ✅ **期1 已落码**（分支 `004-baseline-phase1`） | `baseline-pack.json`（37 条记录 = 对外 37 项，A12 撤 a/b；A17 账本 14 记录 15 条；revision 6〔rev3=数据卫生：删 aggregates_to 残留/修 4 处过期 a/b 引用/status active；rev4=O6 关闭：不设清单维护责任人，新鲜度靠 R10①②④ 报告呈现；rev5=G4 契约校准：`failed_surfaces ["pub_deps"]→[]` + detect 按实际触发条件重写（消除报告附录A「pub_deps = success」与附录B「failed 面: pub_deps」自相矛盾）；**rev6=3.7.1 撤出 pub 判据**（内网镜像内容不作产品真值，用户拍板）→ `evidence_surfaces` 去 pub_deps、`scope_must_include` 四层→三层、`ground_truth` verdict(风险)→**open**、G4 `degraded_records` 10→9、清 pack 内全部内网主机名/包名/源码路径；账本 verdict_entries 11→10、open_entries 1→2。⚠️ **非零变化**：默安 3.7.1 假阴性纠正能力永久失去，详见下「pub 判据撤出」段〕，rev3~5 真值/判据/枚举零变化、rev6 非零） | 5 档（covered/未检测/proxy/not_applicable/floor，A10 砍 partial）✅ `not_applicable` 已入共享 verdict 链（special，不参与 max 归并） | ✅ 37 项矩阵：matrix.json + md/html/json/sarif 四格式（期2 taint / 期3 semantic = 注册位） |

**当前实现状态（2026-09-20）**：合规轨**期1 已落码**（分支 `004-baseline-phase1`，fork 点 `c178b8c8`）：`ampkit baseline <apk>` 单命令产出 `matrix.json` + 四格式报告（md/html/json/sarif）。模块齐：`pack.py`（加载即校验）· `context.py`（SampleContext/E1 缓存探测）· `surfaces/`×10（apk_zip/dex/elf/aapt2/apksigner/smali/dart/pub/jadx_semgrep + regex_eval 工具模块；taint/semantic 是期2/3 注册位）· `detectors.py`（Hit/内容类模型/A1 caliber 分流）· `matrix.py`（非对称规则×极性×W1~W6×不变式 I1~I6）· `report.py`（双章节四格式）· `runner.py` · `find_tools.py`（DEC-032 工具解析）· `ground_truth.py`（A17 账本→夹具 A 生成器）。架构设计 `docs/design-baseline-compliance.md`（§11 落码判定指南）。夹具 A 已入库（从 pack 账本生成 + 再生成守护）；CI 门禁 `.github/workflows/ci.yml` + `scripts/pr_gate.sh`（IT-11 只读断言/R1 grep/E2E-09 golden **已入库且字节一致实证**）；部署 part5 工具片（aapt2/apksigner Linux + apktool，`pack.sh --fetch-tools && --all`）。⭐ **A 路径真值回归已跑通（2026-09-18，gpcclient 4.80.1 真样本）：账本 15/15 全过、E2E-02/03 PASSED、默安 3 实错全部纠正复现、五档 covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6**——证据 `~/.cache/aipk-verify/gpcclient-4.80.1/e2e-run-20260918/` + `docs/findings/2026-09-18-baseline-a-path-first-run.md`。全量测试 743 passed。**待办**：夹具 B——**B1 已建成入库 + 2c CI 接线完成**（2026-09-20：账本 15/15、E2E-02/03 双源常绿〔A 人工红线优先/B1 兜底〕、`test_fixture_b_is_regenerable` 守护、pr_gate 全绿 746 passed；构建源 `tests/fixtures/fixture_b_app/`）；剩 AndResGuard guarded 变体（jar 无官方二进制发行，渠道待定）· 部署树 E2E-12 实机验证 part5（需 Linux 部署树，本机仅可跑 `pack.sh --verify` 子集）。✅ pack rev4 已完成（commit `f02475d6`，O6 已关闭）。

**部署树产出回归 → 根因修复（2026-09-21）**：一份部署树产出的合规报告出现 **covered 8｜未检测 21**（09-18 祝圣值是 covered 20｜未检测 9），同一样本（gpcclient 4.80.1，sha256 `8ee2a0bc…`）账本 15 条里 5 条回归（3.1.3/3.3.1/3.3.2/3.5.5/3.7.1）。根因见 Known Issue **0b**（apktool 2.9.3 vs 3.0.2 对 `assets/*.dex` 的行为差异）。四个 commit：

| commit | 内容 |
|---|---|
| `1e406c2d` | **F1+F5**：smali 面重建 dex-only 最小 APK 再喂 apktool（只解 root `classes*.dex`）；喂前纯 Python 校验 root dex 魔数 → root 自身非法才是壳信号，且错误串带**条目名+魔数**；scope 落 `root_dex_count`/`non_root_dex_skipped`（跳过项列名）。**F2**：`matrix.py` toolchain 落 `{path, version}`。**N1**：`CONTENT_CLASSES` 提到词汇层 `surfaces/__init__.py`（单一事实源），修 smali 自报 `smali_literals`→`dex_text`、jadx_semgrep 自报 `semgrep_facts`→`java_source_patterns`（两者都不在词汇表 → 截断在裁决层**静默失效**：非空列表绕过「无类细分→保守阻塞」，而 `klass in truncated_classes` 又永不命中）。**F3=C 方案**：pub_deps 落 `deps_unrecovered_count`（只加观测不动裁决） |
| `b65fa564` | pack **rev5**：G4 `failed_surfaces→[]` + detect 校准；夹具 A regen（diff 恰一行 `pack_revision 4→5`） |
| `0f804343` | `deps_unrecovered_count` 改按**依赖**粒度（原按 `len(fetch_errors)`，1 依赖级联 3 镜像会虚报 3 倍）；拆出 `mirror_error_count` |
| `ad7fbf26` | webapp v2.1.0 双卡（独立功能轨，分开落避免混 blame） |

守护 +15 条（`test_baseline_surface_smali.py` +6 / `test_baseline_vocabulary.py` +7 AST 闭包 / `test_baseline_surface_dart.py` +2），三条关键守护都**实证过会失败**（不是空跑）。**验证**：771 passed / 13 skipped；pr_gate PASS；**A 路径真样本账本重跑 7 passed / 0 skipped（16m37s，需 `ANDROID_HOME` + `AMPKIT_BASELINE_TRUTH_APK`），五档 covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6 与 09-18 逐项一致、九面全 success**；真样本 F1 实测 root dex 6 个全解 + `non_root_dex_skipped=['assets/A3AEECD8.dex']`。

**pub 判据撤出（2026-09-21，pack rev6，用户拍板）**：内网 pub 镜像内容**不作为产品真值来源**。3.7.1 的 `artifact_sensitive_log` 原本只有一个数据源——「从内网镜像恢复依赖 Dart 源码再 grep `log_apis × sensitive_vars`」（`detectors.py` 旧 `_dual_detector_371`）。rev6 撤掉该层后：

- pack：3.7.1 `evidence_surfaces` 去 `pub_deps`；`scope_must_include` 四层→三层；`ground_truth` 由 `verdict(风险)` 改 **`open`**；G4 `degraded_records` 去 3.7.1；`pub_deps` surface spec 与 3.7.1 `notes`/`moan_reference` 里的**内网镜像主机名、内网包名、源码路径行号全部清除**（一手验证过程只留在 `docs/findings/`，那是审计记录不是判据来源）。账本口径 `verdict_entries 11→10`、`open_entries 1→2`（total 15 / records 14 不变），夹具 A 已 regen。
- code：`_dual_detector_371` 的 pub 分支删除（判据清单 `log_apis`/`sensitive_vars` **原样留在 pack**，撤的是数据源不是判据）；`INCOMPLETE_CRITERIA["3.7.1"]` 改三层文案。
- ⚠️ **能力净减已认领**（不是技术债，是取舍）：默安此项判「安全」（只跑 logcat、未读依赖源码）的**假阴性纠正（V2）永久失去**——那条真实命中只存在于内网依赖源码里，无内网即不可复现。「默安 3 实错纠正」由 3 项变 **2 项**（3.7.5 不适用 + 3.5.4 NSC），E2E-03 已同步。
- ✅ **恢复路径不依赖内网**：余下三层（assets 中的 JS / smali 中的 Log.x / libapp.so 字符串池）对应面 `apk_zip`/`smali`/`dart_surface` **都已可用**，实现后 3.7.1 可从 open 重新闭环。在此之前失败方向是保守的：恒为「未检测 + 缺口声明」，**绝不会误判安全**（`test_371_negative_blocked_until_scope_complete` 锁死；该测试原断言 `"四层"`，因新文案含「原第四层」字样会**假绿**，已收紧为断言 `"三层"` + `"rev6"`）。
- 正向副作用：账本**不再有任何一条依赖 pub 拉取成功** → A 路径红线跑从「看镜像脸色」变成确定性可跑（pub_deps 面仍跑，因为 13 条记录声明它作 gate A/W4 范围门，但拉到与否都返回 success）。

**`pub_deps` 整体 wall-clock deadline（`23ef75e8`）**：per-request 的 `PubFetcher(timeout=4.0)` **挡不住「TCP 已建立但对端静默不返回」**——实测内网镜像挂 24 分钟只耗 44 秒 CPU，而 40 dep × 3 镜像 × 4s 理论上限才 8 分钟，说明某些 socket 阶段超时未生效。`PubFetcher` 只读（IT-11）不能改，故 deadline 在调用侧用 **daemon 线程**强制（`daemon=True` 是必须的：`ThreadPoolExecutor` 的 worker 非 daemon 且经 atexit join，一个挂死 worker 能卡住整个进程退出）。到点 break + 未尝试依赖数如实进 scope/`fetch_errors`（G4 照常申报）。守护测试：睡 30s 的 fetcher + 0.3s deadline → `22 passed in 0.43s`。

**未修的设计债（独立排期）**：① **内容类机制半接线** —— `_SCOPE_CLASS_HINTS` 只映射 6 种 pack scope 串形态，12 个内容类里 **6 个永不会被任何记录要求**（`dart_strings`/`dep_source_text`/`java_source_patterns`/`manifest_config`/`resource_config`/`signature_schemes`）→ 这些面的 `SURFACE_COVERS` 登记是**装饰性的**，截断只能走钝刀保守阻塞。这正是 `matrix.py:452-456` 不得不故意削弱 W4 的根因（「若 W4 重复拦截，gpcclient 形态下 3.3.1 expected=安全 会被误挡 —— 首跑教训」）。补它属 DEC-034 判据粒度口径变化，**非零变化**。② **AD-10 工具绝对路径泄漏** —— `_redact_volatile` 只替换样本路径与输出目录，`runner.py:137` 的 `render_report` 拿的是未脱敏对象 → 工具绝对路径进 matrix.json 与 report.md/html/json/sarif，与 `report.py:15` 自称的 "no absolute paths" 矛盾；守护测试查不出（两次跑同机）。③ ~~**pub_deps 无整体超时**~~ —— **已修**（90s daemon-线程 deadline，见上）。④ **内网引用仍散落在非合规轨** —— `flutter/pub_fetcher.py:35` 的 `_PUB_MIRROR_HOSTS` 是**功能性常量**（含内网镜像主机名，删了会断依赖恢复）、`report_admission.py:400-401` 注释与 `test_report_admission.py:194`（拿它当 first-party 分类样本）。这些属 Flutter / 漏洞轨，且 `pub_fetcher` 是 IT-11 只读库 —— rev6 的授权范围是档 A（只摸 3.7.1），**未触碰**；要清需先定档 C（连 Flutter 轨的 pub 恢复能力一起下线）。另有 `decision_log.md` / `12_baseline_compliance_requirements.md` / `docs/findings/*` 等治理与审计文档含内网包名，属历史记录，按「只改当前版本、不重写已推送历史」的拍板保留。

**Web 端接入（2026-09-21，v2.1.0）**：合规轨已接入 webapp —— **双卡拆分**（用户拍板：两个独立功能，不共用一张上传卡）：`#upload-section` 下 `.duo` 网格并列两张完整卡片——`#scan-card` 安全扫描（漏洞轨，原拖放区/LLM/IFDS/进度面板/按钮全部原样）+ `#baseline-card` 合规基线检测（合规轨，独立拖放区 `#drop-b`、独立进度面板 `#upload-progress-b`、独立消息框 `#submit-msg-b`、独立文件槽 `selectedFileB`、无 llm/ifds 选项）。后端 `webapp/server.py`：`BaseJob` 抽取 + `BaselineJob`（5 合成阶段 pack/context/surfaces/matrix/report，经 `run_baseline(progress=…)` 回调驱动；`run_surfaces(on_surface=…)` 逐面进度）；新路由 `POST /api/baseline`（小文件）、`UploadCompleteRequest.mode="baseline"`（分片）、`GET /api/scan/{id}/artifact/{name}`（matrix.json/summary.json/report.md/json/sarif 白名单）；共用 ScanManager 单信号量（两轨串行）；输出在 `DATA_DIR/baselines/<id>/`（scans 目录保持纯净供 E1 缓存探测，`cache_dir=DATA_DIR/scans` 作 jadx_semgrep 提示）。前端五档徽章（covered/未检测/proxy/not_applicable/floor + 需人工跟进）与 verdict 值域绝不混用（AD-6）；历史行「基线」标签。`pack.sh` PART1_ROOT_FILES 已补 `baseline-pack.json`（此前缺失 = 部署树 baseline 加载即败）；顺带修 3 处 `$VAR（` 全角括号粘连变量名的 unbound-variable bug。测试 755 passed + pr_gate 全绿（E2E-09 golden 字节一致）+ 本机 uvicorn 冒烟（B1 真样本 9 面 8 success、双卡结构 8 项断言全过）。⭐ **已上线（2026-09-21）：snow.lingji.cai-inc.com 无口令双卡运行中**——容器 VERSION 2.1.0、part5 工具片校验 ok、公网 `POST /api/baseline` B1 真样本实跑 done（五档 covered 17｜未检测 12｜proxy 1｜NA 1｜floor 6，与本机逐项一致，E2E-12 已勾）；`/data/aipk-web.env` 已删 AMPKIT_WEB_TOKEN（无口令直传）。**部署注意**：旧 2.0.0 part1 分片必须挪走（`shard()` 按字母序 head -1 会选中旧包）；服务是无 supervisor 的 nohup 进程，部署后必须 `pkill -f "uvicorn ampkit_static.webapp"` + `bash /data/start-aipk-web.sh` 重启才生效。剩余：E2E-14（93MB 大样本经 nginx 256m/600s 实测）。

**I5 嵌合体事故与三道防线（2026-09-22，`9d929809`）**：线上 web 提交 gpcclient 合规基线，matrix 阶段炸 `MatrixInvariantError: I5: 3.7.1 hit attributed to non-success surface pub_deps=None`。根因 = **代码/pack 嵌合体（runbook M2 形态）**：part1 已解包（磁盘 pack=rev6，3.7.1 已撤 pub_deps），但 uvicorn 进程未重启（内存代码=2.1.0 pre-rev6，旧 `_dual_detector_371` 仍按 pub 判据给 3.7.1 产出 pub_deps 命中）——pack 是**数据**每 job 从磁盘重读，代码在**进程启动时冻结**，重启是唯一同步点；`_surfaces_used` 只登记记录声明过的面 → 查表 None → I5 天书报错。gpcclient 是唯一 pub 层真命中样本（默安 V2 那条），故 B1 能过、真样本必炸。三道防线：① `pack.py` `EXPECTED_PACK_REVISION=6` 加载期握手（rev 不匹配 → PackError 点名嵌合体+处置路径，**与 pack_revision 同 commit 递增**）② `matrix.py` I5 分病灶文案（「面 failed」vs「面不在声明内=嵌合体/归因 bug」）③ 产物自证版本：matrix.json/summary.json 落 `code_version`，runner pack 阶段进度带 worker 版本（UI 日志两轴可见）。守护 +6 全部反证过会触发；777 passed / pr_gate PASS / E2E-09 字节一致。处置：容器 12:13 已重启（deploy-verify.sh A1~A6 6/6 PASS，公网 openapi=2.1.1），**真样本对账已闭环**（job `baseline-20260922134213-6d2188`，gpcclient sha256 `8ee2a0bc…` 吻合：五档 covered 19｜未检测 10｜proxy 1｜NA 1｜floor 6 与 rev6 口径逐项一致；3.7.1 = 未检测/no_verdict、surfaces_used 无 pub_deps；matrix.json 落 apktool 3.0.2；产物在 `/data/baselines/baseline-20260922134213-6d2188/`）。⚠️ 容器自身经公网域名访问自己是**发夹路由 502**（0.16s 速败；外网视角 `/healthz` 200 健康）——容器内验证一律走 `127.0.0.1:8000`。运维沉淀 `docs/runbook-lingji-deploy.md` + `scripts/deploy-verify.sh`（`bada4b74`）。

**2.1.3 bug 车 + 过拟合治理 Phase 0（2026-09-22，测试计划先行冻结 `docs/test-plan-2.1.3-bug-train.md`）**：浙里报 3.0.3（`cn.gov.zcy.reimburse.client`，sha256 `cc3733ec…`，99.5MB，**与 gpcclient 同 `cn.gov.zcy.gpcclient` 代码库家族的第二真样本**，c9a7f6 首扫）报告暴露三项扫描器缺陷，全部修复上线：**B1** `_absence` 归属取全局首条匹配错标（一方 GPCClientApp 被盖 third_party:androidx）→ 按文件 join（BT-UT-01/02 反证后修复，E2E 实证 ownership→unknown）；**B5** pack rev6 的 G4 action 文本残留 3.7.1（附录 B 自相矛盾）→ **rev7** 数据卫生（账本零变化，全联动链：EXPECTED_PACK_REVISION=7 / 夹具A regen 恰一行 diff / deploy-verify / runbook）；**R3** 四格式报告头落 code_version（sarif 归位规范语义：driver.version=代码版本、pack rev 入 properties）——「时光机报告」误读事故（09-22 上午用户把 70b759 的 rev4 旧报告当成新 APK 结果）的取证闭环。787 passed / pr_gate 全 5 段绿 / E2E-09 字节一致。**Phase 0（并行会话产出，`882b47f2`）**：真值作者守则 `docs/findings/_truth-authoring-protocol.md`（真值不经被测 scanner；「修 scanner 不修夹具」降级为有条件适用）+ C3 来源断言（AST 扫判定路径禁政采云系字面量/禁 apk.stem 入 verdict）入 pr_gate [5/5] + seed_fixture_b 裸 mac 路径修复。**B3 子串普查结论（`docs/findings/2026-09-22-b3-substring-audit.md`）**：两样本「verdict 子串依赖」均 **0 条**（撤掉全部短 token string 域嫌疑命中无一翻案）——B3 降级为证据卫生改进（词边界改造不动账本），污染面 7 条/样本（3.1.2/4/6/8/9 + 3.3.2 DES 实锤 + 3.7.4 混合）。**遗留待拍板**：B3 词边界改造、B4（3.1.6 三方 .so 计防护）、B2（归属前缀表缺 anet/兄弟包）、B6（E1 无缓存自动补扫）、M3/M2 根因、治理计划 Phase 1~3（A2=浙里报已解锁，靶向 15 项选样理由需按 M6 去锚定重写）。

**2.1.4 = 3.1.6 意图信号过滤（2026-09-22 拍板判据，`docs/test-plan-2.1.4-intent-filter.md`）**：小队审计（用户侧 3 agent）两轴合成排序 🔴1 = 3.1.6「mixed 检测器 × 无 oracle」两重失效，且假安全是**活体**（两真样本判「安全」的 18 个命中全是三方 .so——libsentry/libcrashsdk 的 ptrace 是崩溃处理副产品）。**方向纠偏在案**：hit_is_safe 致死方向 = 误报防护→假安全（审计原文「漏报→假安全」系笔误；漏报实为假风险/噪音方向），故其「白名单扩容 getppid/waitpid/tgkill」提案**否决**（会扩大假安全面，缓议且须先有归属/意图过滤）。拍板判据：防护命中须携带**意图信号**（`TracerPid`=内核 /proc/status 字段名、`PTRACE_TRACEME`；内核 ABI 格式事实 → D19 MECHANISM 豁免，提取清单仍在 pack → **零 pack/零账本/零 rev 变化**）；归属不过滤（采购的三方安全 SDK 凭意图信号照计）；smali 路径同受约束（fork/wait 短 token 噪音不再垫安全）；排除项落 notes（never silent）。守护 G0~G3 先红后绿（3红/1绿基线与计划吻合）；791 passed / pr_gate 全绿；双样本实证 3.1.6 安全→风险、五档不变。**审计其余结论入账**：23 项无 oracle 拆账（6 floor+1 proxy+6 future_phase+10 covered_no_oracle，其中 9 项真危险）；「overfit_count=0」仅覆盖 detectors——②(b) `_artifact_331` keystore 处置不对称与 ④ W4 削弱**不销案**。**Phase 3 已启动**：A2 作者化工作单入库（`docs/findings/2026-09-22-a2-authoring-worksheet-zhelibao.md`，15 项靶向、M6 去锚定理由、独立取证命令、起草人污染级 full 申报、9 个 hit_is_safe 项逐项副署位；3.1.6 为首项——若作者独立结论=风险则 2.1.4 方向被真值确认）。A2 红线：**不配 is_regenerable**（从 pack 再生成=再闭环）。

**2.1.5 = B3 词边界 + A2 取证启动（2026-09-23，`docs/test-plan-2.1.5-b3-word-boundary.md`）**：A 域（const-string）纯标识符 token 改 `\b` 词边界（`_compile_bounded`），路径/标点 token 保持子串——DES⊂DESCRIPTION、sign⊂design、eng⊂length、**phone⊂phoneModel、cookie⊂network_cookie_monitor**（后两条由 A2 独立取证实锤，均 3.2.3 absence 命中）出清。**非零变化（拍板在案）**：3.2.3 两真样本各翻一档——gpcclient 风险→**安全**（jadx_semgrep 有缓存→负面正常关闭，带 absence-witness，用户拍板接受为 §6.1 正确后果）、浙里报 风险→**未检测**（jadx_semgrep failed 拦负面，诚实降级，五档 19/10→**18/11**）。**B3 普查更正**：「0 条 verdict 子串依赖」被证伪——absence evidence_ref 形态逃过普查正则；教训=全局结论只能由改造前后全量 diff 产生（audit 文档更正节）。**A2 取证证据包入库**（`docs/findings/2026-09-23-a2-evidence-zhelibao.md`：15 项原始输出+操作员注记 N1~N6，裁决列留白待用户副署）；**冲突候选 #1 根因实锤**：libhigh_available_android.so 40,480 条 strings、TracerPid 在第 39,957 位 → `elf.py::_strings(limit=20000)` 静默截断（触顶不落 error，违反 never-truncate-silently）。**rev8 拍板队列（三件同车）**：① 3.1.6 判据——三方监控 SDK 读 TracerPid 算不算防护（A2 作者裁决）② sensitive_keys 复合形态补全（phone_number/phoneNumber 等——`\b` 后裸词不再兜住复合键，两样本暂无实锤 FN，属理论缺口）③ elf `_strings` 截断诚实化（触顶落 errors/truncated；需评估对 gate A 的传导，非零变化）。**守护 W1~W3**（旧语义 DES=2/sign=4/eng=2 直证）+ 794 passed + pr_gate 全绿 + E2E-09 字节一致。

**2.1.6 = rev8 判据改造车（2026-09-24，测试计划 `docs/test-plan-2.1.6-rev8-criteria.md`，冲突登记册逐条修复）**：单样本过拟合治理**收口车**——双向冲突同车修复：3.1.1/3.1.2 **过宽**（假安全向）+ 3.1.6 **过严**（漏认真防护）。**四件修复（红基线 7 红同 commit 转绿，`e595b7ec`）**：R1 3.1.1/3.1.2 `_self_check_form_hits` per-file 合取形态过滤；R2 frida 族**三落点**（pack strings + `ANTI_DEBUG_INTENT` + elf `ANTI_DEBUG_STRINGS`，缺一无效）；R3 elf `_strings(limit=20000)` count-cap **机制性消除**（改 ANTI_DEBUG_STRINGS 直接正则匹配，词边界机制提至 `surfaces/__init__` 单一事实源；活体实证 TracerPid@39,957 恢复）；R4=B-lite（TracerPid 须同 .so ptrace 系防御符号/串共现，PTRACE_TRACEME/frida 族豁免，双排除类 notes）。**双样本活体实证**：libtiny_magic.so bare "frida" 双样本提取成功（豁免共现→3.1.6 安全向）；NIM libhigh_available TracerPid 无共现→排除（假安全向量封死）；gate A 不受扰（all_abis_parsed=True/errors=[]）。**R5（`d53848a5`）**：sensitive_keys 26→71（45 复合键，JR/T 0171-2020 C2/C3 引用+作者裁决，机械生成 638→裁决 J1~J6 裁剪；作者化记录 `docs/findings/2026-09-24-r5-sensitive-keys-authoring.md`）；**W-1 触发→用户重拍板=接受翻档扩白名单** {3.1.1,3.1.2,3.1.6,**3.2.3**}；**A2 夹具 3.2.3 副署重开 v1.1**（安全→风险，G-A2-2 pin `86ddee4c`→`30aaab72`，附录 A v1.1 重开记录）。⚠️ **caps 口径更正（如实申报）**：W-1「15 文件/11 三方 SDK」= 解除 caps 穷举核验视图；生产 caps（per-literal=10/total=5000，既有行为）下存活合取 = 1 文件（GPCClientApp device_id ref，两样本同）——**verdict=风险两口径一致**，翻档/白名单/拍板不变；教训=真值核验必须生产 caps 复算判决（Skill 候选）。**A2 红线首跑抓到 R1 假安全缺陷并收紧（`1dac9a17`，用户确认认证集）**：三条假认证通道——① 通用名词（androidx PackageInfoCompat 日志文案 `\bcert\b`）② B 域子串（checkSign⊂checkSignature=WXAPI 鉴权，P1 排除类）③ 动词自我合取（anet 验签日志标签 "checkSign"，零 API 文件）；收紧 = pack `self_check_verbs` 认证键（checkSign/verifyApk/apkVerify/sign_check/tamper，getSign=getter 排除）× **A 域 string 命中** × **真 api 桶**同文件合取，或 SDK 类名；守护 R1e/f/g 先红后绿。**E2E-02'/03' A2 双源接线**（独立 env `AMPKIT_BASELINE_TRUTH_APK_A2` + 缓存目录 zhelibao-3.0.3 + sha pin，G-A2-4 AST 接线断言）。**GAP-9 gpcclient 补跑=检测实锤（N27，`e7160a13`）**：libtiny_magic.so（sha `31703ac3…`≠浙里报 `94cde61f…`）frida@0x1090d 唯一词边界命中，指令级 xref 恰 1 处 = `adrp+add(栈缓冲)+bl strstr@plt`（PLT 32B 头逐槽核验 40/40），与 N26 同形态——按 🔴1 预设定拍板语义机械适用 → gpcclient 3.1.6=安全前置闭合；工具 `work/gap9-gpcclient-xref.py`（本地，work/ gitignored）。**验证**：全量 812 passed/0 failed + pr_gate 全 5 段 + 发布字节本地双红线 **9/9 绿**（A 账本 15/15=E2E-rev8-A rev7 后旧账清偿 + A2 账本 **16/16 零特判**=**M5④ 达成**〔①③④达成，②C4 探针仍挂账，不宣告治理全闭环〕）。**部署（2026-09-24 14:36）**：deploy-verify A1~A6 6/6 PASS @2.1.6/rev8（显式 env——容器副本系 2.1.5 轮旧版，坑速查「期望值过期」再现实证）、公网 openapi=2.1.6、PPID=1；**W2R 双样本对账 TRUTH_RC=OK**：gpcclient `25ab9d` + 浙里报 `e6554c`（job `baseline-20260924145027/150046`）diff **均恰好 = {3.1.1,3.1.2,3.1.6,3.2.3}**（白名单外零漂移），方向全过（3.1.1/3.1.2 安全→风险、3.1.6 风险→安全=libtiny_magic frida 正面命中支撑〔GAP-9/N27 前置已闭合〕、3.2.3 →风险=合取命中），五档双样本 **19/10/1/1/6**（浙里报 18/11→19/10：3.2.3 未检测→covered，正面命中单面定案不再依赖 scan 缓存）。**M5 治理终态：①账本溯源 100%（A provenance + A2 手写副署）③verdict 子串依赖出清（B3+R5 复合形态收口）④A/A2 双样本对各自独立真值零特判一致（A 15/15 + A2 16/16）达成；②首跑 3 失败项独立探针（Phase 1 C4）仍挂账——不宣告「治理全闭环」**。off-car：§10.3 默安口径同步分层条款（`ea69918f`）。

**2.1.7 = 模板轮（纯呈现轮）+ 发布轮续跑收口（2026-09-24 落码并上线，2026-09-28 验证收口）**：合规轨报告改用**漏洞轨报告模板**——`report.py` finding 块化（恰 37 个 `### 3.x` 块）+ 危险等级**三态呈现别名**（`_DANGER_BY_RESULT` 5 键 → {不安全, 安全, 未判定}：风险→不安全；安全→安全；未检测/无法确定/不适用→未判定）+ 工具链**版本-only**（AD-10：产物内不落工具绝对路径）+ schema `baseline-report/v1.1`；新增 `report_html.py` = 漏洞轨模板全对等 HTML（cover / `#overview` / `#item-list` 筛选 / `#details` 卡 / `#traceability` / `window.print`）。**verdict / pack / 账本零变化**（W2R 白名单为**空集**，任何漂移即 FAIL）。

**部署实况纠正（重要）**：容器 **9/24 17:58:51 就已部署+重启上线 2.1.7**（归档目录 `20260924-175757`，健康服务 4 天），而 09-28 的续跑计划 `work/fix-plan-217-release-resume.md` v1 断言「上传一步从未执行、容器仍 2.1.6/rev8」——**前提被容器实况证伪**，照 v1 盲跑会白重启一次线上。教训入 Skill **M6**：中断轮「哪一步没做」只能由容器证据判定（`VERSION` + 回环 openapi + `ps lstart`），不由上一会话的文档判定；该文件已改写为 v2 保留纠正过程。

**09-28 复核动作与断言**：part1 重传（两端 sha `29dd809b…cd48b` 逐字节一致）→ 四脚本重传（`deploy-217.sh` / `restart-aipk.sh` / `truth-check-217.sh` / **`deploy-verify.sh`**——第 4 个是临时发现的必需项：它**不在 part1 包内**，`tar tzf | grep -c deploy-verify` = 0，容器上那份是 9/24 副本）→ `deploy-217.sh` 幂等重跑 **DEPLOY_RC=OK**（sha pin / VERSION / import 2.1.7 / handshake rev8 / `_DANGER_BY_RESULT` 三态 / `render_html` 可导入 / schema v1.1 / apktool 目录唯一；GNU tar 保留归档内 mtime，故重复解包不会误伤 A6）→ **重启有据跳过** → deploy-verify **A1~A6 6/6 PASS**（显式 env）→ 公网 openapi=2.1.7。

**W2R 双样本对账 `TRUTH2_RC=OK`（diff-only 路径）**：gpcclient job `4706c6`（apk_sha `8ee2a0bc…`）+ 浙里报 job `33cc6a`（apk_sha `cc3733ec…`，**系用户 web 端提交的独立观测，非本 harness 提交**）。双样本 code=2.1.7 / rev=8、counts **19/10/1/1/6**、**vs 2.1.6 基线 diff=∅**、**hits 总数逐项相等（367→367 / 355→355）**——不只判词零变化，证据量也零变化。容器侧模板断言（37 finding 块 / 37 危险等级行 / HTML 五锚点齐 / 无 CVSS / 无 `/workspace`·`/opt/homebrew`·`/usr/local/` 泄漏）在**三个 job 上全过**（含下述第三样本）。⚠️ 原 `truth-check-217.sh` 因**信号量被用户 web job 抢占**（两轨共用单信号量串行；zlb 到 poll#75 才起跑）撞 110×15s 轮询上限，会打出 `TRUTH_RC=FAIL(zlb_RC=JOB_running)` —— **harness 超时，非产品失败**；判定改由 `work/w217-diff-only.sh`（不提交不轮询，直接吃容器上已有 job 矩阵）完成。两脚本并存，**后人别把那条 FAIL 当 verdict 漂移**。

**第三样本观察（无 oracle，仅描述，不入真值）**：用户 09-28 提交 `10300__test__ONLINE__master__20260901151454.apk`（92 MiB，sha `e71151f8…`，job `048019`）——2.1.7/rev8、counts 同为 **19/10/1/1/6**、37 项 tier+result **与浙里报逐项相同**，但 report.md **91 行不同**（APK sha 头、`hardcoded_url` 明细/CDN UUID、隐私政策 URL 形态、`credential_appsecret` 字段集：ONLINE 多 `baseInfo.authorization`、少 7 条 thirdSdkInfo 系）。容器内两 job 的 `report.html`/`matrix.json` sha 各不相同 ⇒ **「两份报告一模一样」= 模板+判词同形，非串档**。🟡 **待拍板（产品呈现）**：五档矩阵对同族 App 在判词层完全收敛、差异只活在证据层 → 总览层是否呈现「命中数 / 证据条数 / 新增-缺失」以恢复同族样本间的可辨识度。

**期2 落码（2026-10-08，本地已实现未发布）：taint 面接入，3.4.1/3.4.2/3.5.7 从期次门控转 detector 求值**。`surfaces/taint.py`（新模块）只读消费 `ampkit scan` 产物（E1 同款 sha256 匹配探测，A6 只读纪律不破——连 flowdroid_adapter 都不调，只读落盘 JSON）：三源优先级 = findings.json `taint_path`（IFDS 正典化路径，最强）→ `stage/appshark/results.json` SecurityInfo（同格式次之）→ semgrep source/sink 锚点（**仅观测**，`heuristic_anchors` 计数，cha_reachable 级线索进 notes 不产 Hit）。判据映射 `TAINT_SCENARIO_MAP`（3.4.1→provider-path-traversal/C04；3.4.2→provider-risk+provider-sql/C01~C03；3.5.7→network-risk）。`detectors._taint` 注册入 `_DETECTORS`（AD-7 一行接入）；**负面方向恒开**：3.4.1/3.4.2/3.5.7 入 `INCOMPLETE_CRITERIA`——静态污点 0 路径 = 模型内未见（guard/反射/动态注册可绕过），「安全」判定属动态轨（DEC-013/020），本轨诚实停「未检测」；heuristic 锚点 never-silent 进 notes。`matrix.CURRENT_PHASE = 1→2`；`SURFACE_COVERS["taint"]` 从空集改 `{java_source_patterns}`（taint 面读的是 scan 的 java 源层产物，与 jadx_semgrep 同源能力口径——词汇守护测试 `test_self_reported_classes_actually_covered_by_that_surface` 先红后绿实证）。**真数据冒烟**：`~/.ampkit/out/baseline-20260911/10766-zcycaiyunxueyuan`（IFDS 关闭跑）→ 面 success + 0 路径 + 1828 锚点计数，无假命中。**验证**：全量 833 passed（+9 新测试 `test_baseline_phase2_taint.py`：面层三源消费/E1 miss 诚实 failed、detector 正面命中风险/双场景映射/0 路径绝不判安全/面 failed 降级、期次门控回归期3/期4 仍门控）+ pr_gate 全 5 段 PASS + E2E-09 golden 字节一致（主功能轨零变化）+ A 账本零影响（15 条里无期2 项，24 集成测试全过）。**注**：matrix 测试的 `run()` helper 硬编码 `current_phase=1`（测门控机制本身），新测试直接调 `evaluate_all` 继承 `CURRENT_PHASE=2`——两套互补非冲突。**W2R 影响**：taint 面 success 且有路径时 3.4.1/3.4.2 可翻「风险」——但 web 默认跑法 IFDS 关闭 + E1 miss → 面恒 failed → 档位不变；**未发布**（发布轮需按 lingji-release-round 流程 + B6 补扫方案联动考虑）。

**2.1.8 = 合规报告模板简化轮（2026-10-10 落码；本地验证完成、未独立发布——其模板经验被 2.1.9 web 换水管轮吸收落地；测试计划 `docs/test-plan-2.1.8-report-simplify.md`，纯呈现轮）**：用户四拍板（引文现状出自 reverse-skill GREY 人工核验报告 `report-baseline-style.html`，工具链串 = 机械轨 `tool_version()` 原始 banner）——①两轨同形态 ②「依据」列机械合成（零 pack 变化）③总览三卡+注记 ④章节只留「报告信息」。**机械轨**：`report.py`/`report_html.py` 重排——总览 =「本次核验 37 项基准（分母恒 37）形成 安全 x 项，不安全 y 项」+ 三卡（检测项总数/安全/不安全，x/y=行级 result 聚合，恒等式 x+y+z=37）+ z 注记 + 检测对象面板（**新「应用」字段**：aapt2 badging app_label/versionName，matrix 增 `app_identity` additive 键，面 failed 落 "—"）；✂ 七个检测域/逐面三态/退化计数/章节②计数四面板。清单 = 四列（序号/检测项/检测结果/**依据**）——依据=`_basis_line` 机械合成（hits→`{kind} @ {location}`+计数；clues→线索；reason→缺口文本；表格截 80 字符，完整文本在详情卡）。卡 = 危险等级+证据+修复建议（✂ 描述与影响/meta 行/取证面三态）。尾段只留「报告信息」traceability（✂ 章节②/附录A/B/C）；**never-silent 迁移**：退化→逐项「命中退化」行、witness→逐项内联 JSON（截 500 字符）。**数据不裁剪红线（W6）**：report.json 21 契约字段+依据+vulns+degradations+witness 全保留（schema `baseline-report/v1.2`）——呈现裁剪 ≠ 数据裁剪。**GREY 人工核验报告同步**：json+应用/依据（3.1.1 用用户给定文本「全树 27,851 类零 first-party 校验；…」）→ `restructure_v2.py` 再生成 md/html（安全 6｜不安全 19｜未判定 12）。**验证**：守护 W1~W8 红基线 8 红/2 绿→10/10 绿；全量 863 passed；pr_gate 全 5 段 + E2E-09 字节一致；sarif 37 results 不变。**未独立发布**——rev9 窄读车模板需求由 2.1.9 web 换水管轮承接（见上）。

**发布通路事故（本地侧，与 lingji 零关系）**：09-28 续跑被卡的 root cause = `defaultMode: auto` 下**未命中 allow 表的命令必须经网关模型裁决**，而公司网关（`ai-gateway.prod.cai-inc.com`）本轮不可用；裁决模型**跟随会话模型别名**（opus→`Bailian-Qwen3.8-Max`、sonnet→`Tencent-GLM5.3`，两个别名在不同轮次都挂过 ⇒ 网关级不稳，**等恢复没有上界**）。机制三层 + 四对策已入 Skill **M5**，其中最易再踩的一条：**heredoc / 多行命令无法被 allow 前缀规则命中，永远升级到模型**（实证 `python3 - <<'PY'` 被拒而 `Bash(python3:*)` 在表里）⇒ 发布轮本地命令一律单行，多行逻辑写进脚本文件再 `bash work/x.sh`。处置：经用户授权把发布轮命令面写入 `.claude/settings.local.json`（窄口径，不含裸 `bash`/`ssh`/`curl`/`pkill`；远端执行一律经两个 pty 包装器），**改完当场生效不必重启 CLI**。另：故障期 `Edit`/`Write` 到 `.claude/**` 会被拖死或触发 [Self-Modification] 护栏（正确行为，别绕），文档类改动改走 `Write` 整体重写。

**A2 副署交换期拍板（2026-09-23 下午，用户；详录 `docs/test-plan-a2-authoring.md` §6b）**：**D-A2-1 学说**——3.1.x 防护类静态真值 = 找「检测标识」（反 frida/反调试器类检测代码标记），**有一个就是有，都没有就是都没有（非对称）**；**归属不是判据维度**（「看第三方」方向性错误）；裸 API 触碰（崩溃库 ptrace）与平台鉴权用途（sharesdk/baidu 签名转发）不是检测标识。**D-A2-2**——NIM SDK 的 `TracerPid:`（带冒号）= aws-c-common 崩溃报告**输出标签**，非检测标识；2.1.4「TracerPid 裸串=意图信号」被双样本字节证伪（gpcclient 同库同位次 39,957）。**D-A2-3 默安分层处置**（守则 §1 已修订）：审计纠偏保留（3.5.4/3.7.5/3.1.1 证据伪影——全本解析新发现其「重打包安装失败」与 3.1.2「重签名正常运行」自相矛盾）/动态分析判定不入账（只抽方法论原则）/确认正确升格事实源（3.3.2/3.5.5/3.5.6/3.3.1）/**原则抽取禁判定硬编码**。**A/B/C 方法论框架**（OWASP MASTG 0x04c 背书）：A 动态绕过=有效性评估，域外（DEC-013/020）留作动态轨验收门；B 判据区分度=rev8；C 人导静态上下文确认「命中是否真防护」=GAP 取证。**⚠️ rev8 形态钉死（✅ 2026-09-23 用户确认生效）**：③ 截断诚实化必须与「串命中→代码路径判定」**同车**（提取+路径判定两段），纯提取修复禁止——否则诊断性 TracerPid 可见后 3.1.6 翻活体假安全；位次是红鲱鱼（只证截断机制，意图由代码路径决定）。**GAP-6/7 已扫**（检测标识双样本+3.1.1/3.1.2 形态；自查 lesson：case-insensitive `frida` 命中 `Friday` = B3 同款子串坑，GAP-8 大小写敏感重扫）；**GAP-8 已完（N17~N20）**：libtiny_magic.so=百度 mshield native 库（JNI 串实锤），含**全 APK 唯一真小写 frida 串**（上下文=odex/dalvik-cache 路径扫描形态）；DEX 层命中全为 `blackfriday` TLD 子串假阳（第三踩，已立 `evidence-grep-hygiene` Skill 草案）；F2 明细全假阳（systrace/c-ares）；s35.smali=完整检测代码（root+xposed+substrate+/proc/*/maps 扫描，引用者 ry4 一跳可达）。**🔴1 已裁=先 GAP-9**（frida 串 vaddr 反汇编 xref：扫描例程引用=检测实锤→安全；孤立数据→风险）；**🔴3 已裁=窄读**（平台鉴权 verify 形态检测「对方可信」非「自己被魔改」，不算检测标识 → 3.1.1/3.1.2=**风险**）。推导翻案（待副署确认）：3.1.4/3.1.8/3.1.9 草案风险→**安全**（检测标识存在，归属非判据）。

**两轨互不干扰**：合规轨**不反转** `pipeline.py:1509-1515` 的 `is_security` 过滤，不经 scenario-pack，只把 `flowdroid_adapter` / `flutter/pub_fetcher` / `flutter/surface_extract` / `flutter/flutter_detect` 当**只读库**调用。`ampkit scan` 的输出在合规轨合并前后必须字节级一致。

⚠️ **命名**：`compliance` 一词已被占用（`scenario_pack.py:115 is_compliance`、`domain: "compliance"`、`union_aggregator.py:32` 的 `fact` 注释），合规轨一律用 **`baseline`**。禁止出现 `ampkit_static/compliance/`。

⚠️ **极性**：合规轨有 **9 项是 `polarity: hit_is_safe`**（3.1.1、3.1.2、3.1.3、3.1.4、3.1.5、3.1.6、3.1.8、3.1.9、3.2.2）——命中防护代码 = 安全，缺失 = 风险。3.2.3 = hit_is_risk（默安缺陷口径，A13）。polarity 是**记录级**（A14 撤字段级，3.1.2b 砍后无实例）。

⚠️ **归属规则相反**：漏洞轨的 `report_admission.py` ownership 门把第三方 SDK 命中**排除出报告**；合规矩阵必须**标注而非过滤**（否则 3.3.2「DES 命中全在三方 SDK」会被吃成「安全」，正是默安假阳性的成因）。合规矩阵豁免 severity 门与 ownership 门。
