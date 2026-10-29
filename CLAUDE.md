# AIPK — Current State Document

> **This is the single source of truth for every new Claude session.**
> Read this first, then branch into specific files as needed.
> 历史轮次全文归档：`docs/CLAUDE.md.archive-20261013.md`（2026-09-28 版 45k 全量）；git log 有各轮 commit 细目。
> Last updated: 2026-10-29

## What This Project Is

AIPK Static is an **AI-augmented Android security scanner** for internal enterprise apps.
Developer submits APK → pipeline runs static analysis → produces a vulnerability report with evidence chain and verdict grading.

**Target user**: Developers who are NOT security experts. They self-serve via `ampkit scan`.

## Current Version

- **Code version**: `2.1.14`（已上线容器 2026-10-13 09:26，PID 14130/PPID=1；A1~A6 6/6 PASS；公网 openapi=2.1.14；云端浙里报复验 安全9/风险16/未检测0 = 首轮口径）。**2.1.14 = GREY 判据硬化回退（用户拍板）**：五处恢复首轮机器轨口径——3.1.4 API 命中即安全（撤 Stetho 反向证据）/3.2.3 SP 使用即安全（撤敏感键合取）/3.4.6 带旗标即安全（撤同文件合取）/3.7.5 canary 占比即安全（撤核心 so 判据）/3.1.6 frida 命中即安全（撤扫描上下文强证据）；skill 源+vendor 同步，浙里报机器轨 安全10/风险15（首轮 9/16 中 3.4.6 差异系当时人工复核收紧非机器轨）。
- **Web 合规轨引擎（2.1.9 起换管）**：`/api/baseline` 从老 37 项 `ampkit_static.baseline.run_baseline` 整体切到 **baseline-compliance-detect skill scanner**（25 项用户指定清单；vendor 运行源 `ampkit_static/baseline_skill/` **整目录三份入库** = 引擎 `scan_baseline.py` + `SKILL.md`（工作流/判据口径）+ `references/criteria-notes.md`（防坑笔记）；`reverse-skill/` checkout 只是作者源——独立仓库、上游对该 skill 目录长期 untracked、不进 AIPK 包，所以 vendor 副本是唯一入库/进容器的来源；同步守护 `test_baseline_skill_sync` = 整目录结构比对（映射表 + 孤儿门 + 未 vendor 门 + 内容锚）+ 逐文件字节一致）；六阶段 decode/decompile/faces/detect/review/report；产物 findings.json + report-baseline.html→report.html（`/report` 路由零改动）；三态值域 风险/安全/未检测；review = LLM 形态复核（单向棘轮：LLM 只能收紧，放松一律拒绝留痕）。容器 LLM 通路坑（已修）：容器默认网关无资源分配（biz_error 400），`/data/aipk-web.env` 钉 `AMPKIT_LLM_API_KEY`+`ANTHROPIC_BASE_URL`+`AMPKIT_LLM_MODEL` 修复。**注意**：CLI `ampkit baseline`（老 37 项轨）未动，仅 web 接口换管。
- **Scenario pack**: `static-m2@2.0.0`（28 scenarios，漏洞轨）
- **Baseline pack**: `baseline-37` rev 9（仓内现行 CLI 老轨口径；`pack.py` `EXPECTED_PACK_REVISION=9` 加载期握手。rev9 = 10-09 双证据晋级通则车（判「安全」需 ≥2 独立证据线或 1 条强证据，详下）——web skill 轨的 GREY 硬化部分已按 2.1.14 回退（见上），CLI pack 维持 rev9；rev8 = 2.1.6 判据改造车：3.1.6 frida 族入判据 + TracerPid B-lite 共现 + 3.1.1/3.1.2 窄读形态过滤 + sensitive_keys 26→71；W2R 白名单 {3.1.1,3.1.2,3.1.6,3.2.3}）
- **Active branch**: `004-baseline-phase1`（合规轨期1；fork 点 `a8df4421`；与 origin 同步）
- **Main branch**: `main`

### Web 端功能演进速查（2.1.0→2.1.14，细节见归档）

| 版本 | 轮次 | 要点 |
|---|---|---|
| 2.1.0 | web 接入 | 双卡拆分（scan/baseline 两独立卡）；`pack.sh` PART1_ROOT_FILES 补 baseline-pack.json |
| 2.1.1 | 报障修复 | 重启持久化（_disk_baseline_job 磁盘重建 done 态 job，路由复活）+ 返回平台入口（nav-home + 旧报告注入 _RETURN_HOME_BANNER） |
| 2.1.2 | 历史行 | apk_name 改用 findings.app_label + 刷新链接 + 聚焦自动重拉 |
| 2.1.13 | 历史截断 | 前端 slice(0,5) 只呈现最近 5 份（服务端全量）；老轨 31 行应用名恢复拍板不做 |
| 2.1.9 | 换水管 | `/api/baseline` 引擎切 skill scanner（25 项，见上） |
| 2.1.14 | 判据回退 | GREY 硬化回退恢复首轮机器轨口径（见上） |

## Pipeline Architecture (Current — As Implemented)

```
APK → preflight → manifest → JADX → Semgrep
                                     ↓
                              ┌─ selector (per scenario)
                              ├─ AppShark stage slot (DEC-031 引擎已移除——恒
                              │   unavailable/skipped；槽位留于产物 schema/golden)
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

**Key invariant**: FlowDroid runs 1 process per APK. LLM is opt-in.（原「AppShark runs 1 process per APK」不变式随 DEC-031 引擎移除退役——`find_appshark()` 恒 None、stage 槽位恒 unavailable，代码级兑现见 `92d7abb7` + `tests/test_ifds_dec031.py`。）

## Module Map

行数 = 2026-10-28 `wc -l` 快照（结构治理轮实测刷新；此前手写数字已漂移
数百行——**以实测为准**，改大块代码后顺手刷新本表）：

| Module | Lines | Role |
|--------|-------|------|
| `pipeline.py` | 3063 | Orchestrator — scan_apk() entry point, judge, evidence chain |
| `stages/infra.py` | 224 | Shared utilities — ScanError, write_json, run_process, cache_root, stable_hash/sha256_file（哈希单一事实源） |
| `stages/manifest.py` | 496 | aapt2 XML tree parsing, component export extraction |
| `stages/jadx.py` | 165 | JADX decompilation, source tree caching; find_jadx resolves deploy-tree `.tools` (DEC-032) |
| `stages/semgrep.py` | 452 | Semgrep pattern analysis, source/sink anchors |
| `stages/ifds.py` | 457 | IFDS path — FlowDroid（gated by --enable-ifds）。AppShark 按 DEC-031 移除：find_appshark() 恒 None、run_appshark 恒 unavailable/skipped（槽位兼容层，golden schema 保留；守护 tests/test_ifds_dec031.py） |
| `stages/report.py` | 383 | Markdown + HTML report, evidence index, checkpoints |
| `llm_adapter.py` | 3486 | LLM integration — multi-scenario review, guard assessment, prompt construction |
| `flowdroid_adapter.py` | 2955 | FlowDroid subprocess — taint analysis, Jimple/Callgraph export, TerminationState parsing, Soot classpath-first patches (DEC-030) |
| `cha_exporter.py` | 402 | CHA callgraph edge export — JSONL format, caching, ChaExportResult |
| `graph_gate.py` | 187 | Graph integrity gate — entry coverage ≥80% blocks LLM if incomplete |
| `callgraph_verifier.py` | 631 | Callgraph-verified LLM trace (DEC-028) |
| `scenario_reachability.py` | 539 | Callgraph-first scenario triage — P0/P1/P2, solver budget (Plan B) |
| `guard_evaluators.py` | 823 | Guard proof obligations — per-scenario formal evaluators + LLM semantic |
| `evidence_chain.py` | 1051 | 4-dimension scoring → verdict; solver_exception/OOM/timeout → completeness=0 (DEC-029) |
| `report_fields.py` | 832 | Per-finding report contract — severity, OWASP, CVSS, remediation |
| `full_validation.py` | 608 | Detection matrix — coverage taxonomy, item-level evidence status |
| `cross_validation.py` | 479 | Tool↔Tool and LLM→Tool validation (no LLM↔LLM) |
| `union_aggregator.py` | 335 | Multi-engine dedup by scenario+source+sink |
| `source_mapper.py` | 253 | Jimple→JADX source mapping |
| `scenario_pack.py` | 273 | Scenario-pack.json loader |
| `signature_discovery.py` | 179 | Semgrep source anchors → Soot signatures |
| `cli.py` | 260 | CLI entry — argparse, subparsers（scan / scan-flutter / baseline） |
| `baseline/`（9 模块 + surfaces×10） | 8012 | 合规轨老轨全部代码 — pack/context/detectors/matrix(五档+不变式)/report(四格式)/runner/find_tools/ground_truth；架构与落码守则 `docs/design-baseline-compliance.md`（§11 判定指南 + AD-1~11） |
| `baseline_skill/scan_baseline.py` | 1477 | **web 合规轨引擎**（vendor 副本，与作者源逐字节一致，`test_baseline_skill_sync` 守护；运行解析顺序 env → reverse-skill → vendor） |
| `webapp/server.py` | 1269 | FastAPI 服务 — 双轨提交/SSE/历史/报告路由；重启持久化磁盘兜底两轨对称（_disk_baseline_job + _disk_scan_job） |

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

1. **LLM is a semantic reviewer, not a taint engine.** Its output is `evidence_level: llm_semantic_analysis` (dataflow=0 by default)
2. **LLM reads CHA callgraph + JADX source** (merged view, PLAN-005)
3. **LLM never validates LLM** — cross-validation is tool↔tool and LLM→tool only
4. **LLM guard assessment is advisory** — never overrides formal_evaluator proofs
5. **LLM findings are attached to deterministic findings** as reviews, not independent findings
6. **Exception (DEC-028)**: FlowDroid `callgraph_only=True` 时 LLM semantic findings 不降级 `info`——它们是唯一污点证据；`callgraph_verified_llm` 已实现（`callgraph_verifier.py`，verified→dataflow=1）
7. LLM Gap pass / LLM→FlowDroid 反馈环均被 superseded

## Active Decision Log (Effective DECs)

Superseded DECs are struck through. Only the **effective** decision matters:

| DEC | Effective Decision | Supersedes |
|-----|-------------------|------------|
| DEC-001 | Fixed fixture + JUDGE-DL-WEBVIEW-001 v1.0.0 accepted | — |
| ~~DEC-002/003/004~~ | — | → DEC-005/006 |
| DEC-005 | Command-level repro sufficient; project → product candidate | DEC-002,004 |
| DEC-006 | Target user = developers (not security engineers) | DEC-003 |
| ~~DEC-007~~ | — | → DEC-013 |
| DEC-008 | Self-owned APK accepted as FIX-DEV-001 | — |
| DEC-009 | Network isolation verified; no dynamic probe yet | — |
| DEC-010 | Operator declaration closes account-status gate | — |
| DEC-011 | Environment blocked (Wi-Fi on, device offline) | — |
| DEC-012 | AI Intent produced evidence; PATH-DEV-001 = inconclusive | — |
| DEC-013 | Scope → static scanner M0; dynamic deferred | DEC-007 |
| DEC-014 | Module stack: Manifest + JADX + Semgrep + AppShark + Static Judge（AppShark 组件已按 DEC-031 移除，余者现行） | — |
| DEC-015 | Semantic anchors (not line numbers); guard = independent verification | — |
| DEC-016 | M0 baseline accepted: 4 fixtures, 5-min AppShark, gated recall | — |
| DEC-017 | Intent-redirect as next scenario on same static trunk | — |
| ~~DEC-018~~ | — | → DEC-031 |
| DEC-019 | 3-layer doc governance: frozen (00-05) / living (DEC, scenario-pack) / milestone (06+) | — |
| DEC-020 | No real device; FlowDroid mandatory; verdict max=proven (no confirmed) | — |
| DEC-021 | LLM output ≠ formal taint path; guard = structured proof obligations; LLM "90%+" claim revoked | DEC-020 |
| DEC-022 | FlowDroid IFDS solver NPE: nocallbacks fallback; solver_exception → break | — |
| DEC-023 | Each FlowDroid Source → independent taint path (was sources[0] only) | — |
| DEC-024 | Taint path nodes → JADX source mapping + short labels | — |
| DEC-025 | LLM prompt includes structured taint paths as evidence | — |
| DEC-026 | 4-dimension scoring (exposure/dataflow/guard/completeness) replaces engine-count | DEC-020 |
| DEC-027 | LLM = semantic reviewer; coverage ≠ taint coverage; 14 taint-required items | — |
| DEC-028 | `callgraph_verified_llm` evidence level — implemented | — |
| DEC-029 | AIOOBE/OOM/timeout/TerminationState≠Success → PARTIAL/ERROR; completeness=0 | DEC-022 |
| DEC-030 | Classpath-first patch loading; unified _classify_flowdroid_result(); two-pass AIOOBE parser; callgraph-only classification | DEC-029 |
| DEC-031 | AppShark 彻底删除; FlowDroid 改 Maven 在线拉取; android.jar 打包 part4 只留 android-30。**代码级已兑现**（2026-10-28 `92d7abb7`）：find_appshark() 恒 None、run_appshark 恒 unavailable/skipped、守护 tests/test_ifds_dec031.py；stage/appshark/* 槽位与 rules/appshark/ 保留（golden schema + ifds 兼容层），**完全切除属 Stage C**（需 golden re-bless + 用户签核） | DEC-018 |
| DEC-032 | scan_id 单一来源(修复 submit 重复生成); find_jadx() 补部署树 .tools 路径(与 find_semgrep 对齐) | — |
| DEC-033 | 公网入口大文件上传策略固化 `platform-nginx.conf`：`client_max_body_size 256m` + 四个 600s 超时；`pack.sh` 纳入 part1 | — |
| DEC-034 | **通用合规基准层（新功能轨）**：37 项基线自动化；双轨（漏洞轨 `is_security` 过滤不动 / `ampkit baseline` 独立入口+pack+值域+报告）；3.1.x 按「防护代码存在性」判定；取证面**非对称规则**（负面结论需全面成功/正面命中只需一面）+ 三态 `success\|failed\|not_applicable`；pack 37 记录 = 对外 37 项（A12）；polarity 记录级（A14），9 项 `hit_is_safe`（3.2.3 = hit_is_risk，A13）；五档 `covered/未检测/proxy/not_applicable/floor`（A10）；**A17 真值合成函数**（真值 = findings 裸观察 × A1 scope × §6.6 归属 × §6.7 合成；账本 14 记录 15 条 = 唯一机器可消费真值；验收门 = 账本口径，D22）；**A18** 3.7.5 polarity=hit_is_risk（D21）。需求 `12_baseline_compliance_requirements.md` | 10_goal_scope §2.1 |

## Known Issues & Open Questions

0. **Toolchain binary lookup convention (DEC-032)** — `find_*()` must resolve via `*_BIN` env → deploy tree `.tools/...` → `PATH` → mac dev fallback. Do NOT rely on a bare hardcoded macOS path or bare `PATH`; `stages/jadx.py` `find_jadx()` 是范式。scan_baseline.py（skill）同款惯例。

0b. **部署漂移三轴，`pack.sh --verify` 只覆盖轴1（2026-09-21 实证）** — 轴1 = 代码漂移（旧包→502）；轴2 = **工具版本漂移**（apktool 2.9.3 vs 3.0.2 对 `assets/*.dex` 行为差——2.9.3 枚举归档内任意 `*.dex`，3.0.2 只解 root `classes*.dex`；加密 blob `assets/A3AEECD8.dex` 令 2.9.3 整体 abort → smali 面 failed → 12/37 项失负面结论能力）；轴3 = **进程/文件嵌合体**（part1 解包未重启：pack 是数据每 job 重读，代码在进程启动时冻结，**重启是唯一同步点**——I5 嵌合体事故实证）。✅ 轴2 已修（pack.sh/ci.yml/账本三处互指认同步钉 3.0.2；部署侧需重出 part5 才生效）。**纪律**：① 产物必须落 resolved 工具版本（matrix `toolchain {path, version}`）② 祝圣真值写明工具版本 ③ 守护测试写成与版本无关的结构断言 ④ 外部工具失败能归因到主体。详见 memory `deploy-drift-guardrail`。

1. **pipeline.py is 3063 lines** — decomposed into 7 stage modules (PLAN-011); further reduction possible
5. **FlowDroid solver AIOOBE on large APKs** — DEC-029/030 fixes applied; CHA-only default path (PLAN-008) bypasses IFDS solver entirely
6. **磁盘/漂移审计残余（2026-10-29，三项均已登记单一事实源）** — ① **jadx 解析漂移活体**：容器实跑平铺 `.tools/bin/jadx`=1.5.0（进程 `JADX_BIN=` 空），仓内钉版已是 1.5.5（`70eab7ac`）；`find_jadx()` 平铺优先+字典序 glob 是 M3 同款未修形态，deploy-verify 无 jadx 断言 → 下个发布轮三件套处置，详 runbook 遗留 4。② **Web 产物 retention 未产品化**：漏洞轨 `stage/` ~1.1G/次、`uploads/` ~95M/次无清理（baseline 轨已有 done-即清先例；`_disk_scan_job` 只依赖顶层文件）→ Stage C 台账待拍板。③ ~~`.git` 1.39GiB 历史债~~ **已销账（2026-10-29）**：filter-repo `--strip-blobs-bigger-than 10M`（与体积门同口径）全历史重写 + force-push GitHub——`.git` 1.39GiB→47M；162/162 commit 守恒（origin/main 独有 2 commit 经 `rescue/origin-main` 收编；main 已快进复位至 `6f210d14`=Merge PR #3，rescue 分支使命完成后已删）、工作区 tree 逐字节一致（`20c20519`）、4 个旧分支 tip 仅失去 >10M 历史 blob 28 个（.tools jar/tmp/output/evidence）；活文档/脚本/CI 旧 SHA 已按 commit-map 批量替换（132 处/22 文件，含 ci.yml `BASELINE_FORK_REF`、gate_it11.sh `FORK_REF`/`PIPELINE_GRANDFATHER_REF` 等功能性引用），翻译表入库 `docs/git-rewrite-sha-map-20261029.txt`；冻结档（docs/CLAUDE.md.archive-20261013.md、validation/**）保持原文、凭翻译表换算；旧史 bundle `tmp/aipk-pre-rewrite-20261029.bundle`（278M）+ 旧 `.git` 完整克隆 `tmp/git-backup-20261029/` 待移机归档后可删。增量仍由大 blob 体积门堵住（`a294b37d`，>10MiB 拒入）。

### PLAN-001~011 Progress

| Plan | Status | Description |
|------|--------|-------------|
| PLAN-001~010 | ✅ | CHA export / merged view / graph gate / schema freeze / verdict state machine / CHA default / IFDS optional / comparison framework（细节见归档） |
| PLAN-011 | ⏳ | Delete legacy — audit complete, blocked on user confirmation |

## How to Work Here

### Running the pipeline
```bash
ampkit scan <apk> --profile static-m2 --output out/scan-1          # 默认 CHA+LLM
ampkit scan <apk> --profile static-m2 --llm --output out/scan-2    # LLM 语义复核
ampkit scan <apk> --profile static-m2 --enable-ifds --output out/scan-3  # IFDS（proven/suppressed 可用）
ampkit baseline <apk>   # 合规轨 CLI（老 37 项；web 端已换 skill scanner 25 项）
```

### Running tests
```bash
pytest tests/ -v
```

### Key files to read first
1. This file (CLAUDE.md)
2. `decision_log.md` — for the full reasoning behind any DEC
3. `scenario-pack.json` / `baseline-pack.json` — scenario & baseline definitions
4. `ampkit_static/pipeline.py` — actual pipeline flow
5. `ampkit_static/baseline_skill/SKILL.md` — web 合规轨引擎（25 项判据与人工轨道工作流）。**包内 vendor 副本是唯一入库来源**；作者源 `reverse-skill/skills/baseline-compliance-detect/`（本机 checkout，独立仓库且上游 untracked）与之逐字节一致，由 `test_baseline_skill_sync` 整目录守护。判据防坑笔记见同目录 `references/criteria-notes.md`。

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
5. **同类低优问题出现 ≥3 次 → 写进项目 Skill**（Skill 库随项目生长；首例：`audit-shared-vocabulary`）

元检查必答题：「最简的正确解法是什么？为什么没用？」自审结论全绿时主动加深一轮对抗性扫描再交。

## Document Hierarchy

```
00-05 (frozen, M0 history)  ← never modify
06-11 (milestone specs)     ← new milestones only
12_baseline_compliance_requirements.md ← 合规基准层需求（DEC-034）
decision_log.md             ← append-only, each DEC has status
scenario-pack.json          ← version-incremented (漏洞轨, 28 scenarios)
baseline-pack.json          ← version-incremented (合规轨, 37 记录)
docs/CLAUDE.md.archive-20261013.md ← 2026-09-28 版全文归档（45k，历史轮次细节）
docs/cache-policy.md      ← 缓存读/写/失效/清理单一事实源（A1-A7 登记表）
docs/structure-map.md     ← 目录分区/调用链/保护矩阵/清理台账单一事实源
specs/00-master-pipeline.md ← 19 spec execution plan
docs/                       ← architecture docs, findings, runbooks
```

## Two Product Tracks (DEC-034)

| 轨 | 入口 | 配置 | 值域 | 产物 |
|---|---|---|---|---|
| **漏洞轨**（主功能） | `ampkit scan` | `scenario-pack.json`（28 scenarios，跑 `domain: security` 的 25 个） | 6 级 verdict | 漏洞报告 |
| **合规轨 CLI**（老） | `ampkit baseline` | `baseline-pack.json` rev9（37 记录；A17 账本 14 记录 15 条） | 5 档（covered/未检测/proxy/not_applicable/floor） | matrix.json + md/html/json/sarif |
| **合规轨 web**（2.1.9 起） | `POST /api/baseline` | baseline-compliance-detect skill scanner（25 项清单） | 三态（风险/安全/未检测） | findings.json + report-baseline.html |

**合规轨老轨（CLI/`ampkit_static/baseline/`）关键口径**：

- **A 路径真值**：gpcclient 4.80.1 账本 15/15 祝圣（2026-09-18，五档 covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6）；夹具 A 入库可再生成；B1 已建成（E2E-02/03 双源常绿）；A2 夹具（浙里报）16/16 零特判。
- **pub 判据撤出（rev6，用户拍板）**：内网 pub 镜像不作产品真值来源。3.7.1 恢复路径不依赖内网（assets JS/smali Log.x/libapp.so strings 三层）；在此之前恒「未检测+缺口声明」，**绝不误判安全**（`test_371_negative_blocked_until_scope_complete` 锁死）。能力净减已认领：默安 3.7.1 假阴性纠正（V2）永久失去，实错纠正 3 项→2 项。
- **`pub_deps` 整体 90s daemon-线程 deadline**（`578079de`）：`PubFetcher(timeout=4.0)` 挡不住 TCP 建立后对端静默，daemon 线程强制到点 break（`daemon=True` 必须——防 atexit join 卡退出）；未尝试依赖数如实进 scope。
- **未修设计债（独立排期）**：① 内容类机制半接线（`_SCOPE_CLASS_HINTS` 只映射 6 种 scope 串形态，12 内容类里 6 个永不被要求 → `SURFACE_COVERS` 登记装饰性、截断走钝刀阻塞；补它属非零变化）② AD-10 工具绝对路径泄漏（`_redact_volatile` 未覆盖 runner 的 render_report 对象；两次跑同机守护查不出）③ 内网引用散落非合规轨（`flutter/pub_fetcher.py:35` 功能性常量/`report_admission.py` 注释——rev6 授权范围档 A 未触碰，清需先定档 C）。
- **判据演进史（rev6→rev8）**：rev6=3.7.1 撤 pub；rev7=G4 文本卫生（零变化）；**rev8=判据改造车（2.1.6）**——3.1.6 frida 族三落点 + TracerPid B-lite 库级共现 + 3.1.1/3.1.2 窄读合取（认证键 `self_check_verbs` × A 域 string × 真 api 桶同文件，SDK 类名豁免）+ sensitive_keys 26→71（R5 复合键，作者化记录 `docs/findings/2026-09-24-r5-sensitive-keys-authoring.md`）；elf `_strings` count-cap 机制性消除（ANTI_DEBUG_STRINGS 直接正则，TracerPid@39,957 活体恢复）。W2R 白名单 {3.1.1,3.1.2,3.1.6,3.2.3}，双样本 19/10/1/1/6。
- **B3 子串坑与词边界**：`blackfriday`⊃frida、`DESCRIPTION`⊃DES、`phoneModel`⊃phone——字符串命中必须 `\b` 词边界（2.1.5 落码，A 域纯标识符 token）；教训=全局结论只能由改造前后全量 diff 产生。
- **I5 嵌合体三道防线**：① `pack.py` EXPECTED_PACK_REVISION 加载期握手（与 rev 同 commit 递增）② I5 分病灶文案 ③ 产物落 code_version 自证。
- **期2 taint 面 + 期3 semantic 面（2026-10-08 落码未发布）**：`surfaces/taint.py` 只读消费 `ampkit scan` 产物（三源：taint_path > appshark results > semgrep 锚点仅观测）；3.4.1/3.4.2/3.5.7 负面恒「未检测」（静态 0 路径=模型内未见，「安全」属动态轨）；期3 `surfaces/semantic.py` LLM 窄口（3.5.2/3.5.3 branch 合取 + 3.2.2 classify 转 detector 求值）；`matrix.CURRENT_PHASE=3`；未发布（需 lingji-release-round 流程 + B6 补扫联动）。
- **2.1.8 模板简化轮（未独立发布，经验被 2.1.9 承接）**：总览三卡+四列清单「依据」机械合成+瘦身卡；数据不裁剪红线（W6：report.json 21 契约字段全保留，schema v1.2）。

**合规轨判据学说（A2 副署拍板，2026-09-23，详录 `docs/test-plan-a2-authoring.md` §6b）**：

- **D-A2-1**：3.1.x 防护类静态真值 = 找「检测标识」，**有一个就是有，都没有就是没有（非对称）**；**归属不是判据维度**（三方安全 SDK 命中照计）；裸 API 触碰与平台鉴权转发不是检测标识。
- **D-A2-2**：NIM `TracerPid:`（带冒号）= aws-c-common 崩溃报告输出标签，非检测标识；裸串=意图信号被双样本字节证伪。
- **D-A2-3**：默安分层处置——审计纠偏保留/动态判定不入账/确认正确升格事实源/原则抽取禁判定硬编码。
- **GAP-8/9 实锤**：libtiny_magic.so = 百度 mshield native 库，全 APK 唯一真小写 frida 串（odex/dalvik-cache 扫描形态上下文）；s35.smali = 完整检测代码（root+xposed+substrate+/proc/*/maps，ry4 一跳可达）；gpcclient frida@0x1090d 指令级 xref 恰 1 处 strstr@plt = 检测实锤。
- **rev9 双证据晋级通则（10-09 拍板）**：判「安全」需 ≥2 独立证据线或 1 条强证据（形态合取/高特异性字面量/形态判据）；弱证据单线 → 只能「风险」或「未检测」。

**⚠️ hit_is_safe 致死方向 = 误报防护→假安全**（漏报实为假风险/噪音方向）——白名单扩容类提案须先过归属/意图过滤。10-08 三 App 假安全报障（App 无防护但 3.1.4/3.1.8/3.1.9 判安全）→ rev9 通则+窄读修复 → **2.1.14 已回退**（用户拍板恢复机器轨口径）。

**发布通路坑（09-28 事故，入 Skill M5）**：`defaultMode: auto` 下未命中 allow 表的命令必须经网关模型裁决，网关不可用时等恢复没有上界；**heredoc/多行命令永远升级到模型**（allow 前缀规则只匹配单行）⇒ 发布轮命令一律单行，多行逻辑写脚本文件再 `bash work/x.sh`；发布轮命令面已按窄口径写入 `.claude/settings.local.json`。故障期 `Edit`/`Write` 到 `.claude/**` 会拖死或触发护栏——文档类改动走 `Write` 整体重写。

**部署纪律（lingji 容器）**：雪球 nohup 无 supervisor，部署后必须 `pkill -f "uvicorn ampkit_static.webapp"` + `bash /data/start-aipk-web.sh` 重启才生效；容器内验证一律走 `127.0.0.1:8000`（公网域名发夹 502）；`deploy-verify.sh` 不在 part1 包内每轮重传；truth-check 轮询会被用户 web job 抢信号量（两轨单信号量串行）。标准流程 = Skill `lingji-release-round`；运维沉淀 `docs/runbook-lingji-deploy.md`。中断轮「哪一步没做」只能由容器证据判定（VERSION+回环 openapi+ps lstart），不由上一会话文档判定（Skill M6）。

## 两轨互不干扰（红线）

合规轨**不反转** `pipeline.py:1509-1515` 的 `is_security` 过滤，不经 scenario-pack，只把 `flowdroid_adapter` / `flutter/pub_fetcher` / `flutter/surface_extract` / `flutter/flutter_detect` 当**只读库**调用。`ampkit scan` 的输出在合规轨合并前后必须字节级一致。

⚠️ **命名**：`compliance` 一词已被占用（`scenario_pack.py:115`、`domain: "compliance"`、`union_aggregator.py:32`），合规轨一律用 **`baseline`**。禁止出现 `ampkit_static/compliance/`。

⚠️ **极性**：合规轨有 **9 项是 `polarity: hit_is_safe`**（3.1.1~3.1.6、3.1.8、3.1.9、3.2.2）——命中防护代码 = 安全，缺失 = 风险。3.2.3 = hit_is_risk（默安缺陷口径，A13）。polarity 记录级（A14）。**「9 项是 `polarity: hit_is_safe`」这个字面量被 `test_baseline_pack_doc_sync.py::test_claude_md_no_stale_counts` 钉死**——精简/改写本文件措辞前先看该守护（2.1.14 后的精简轮曾改丢它，pr_gate 红）。

⚠️ **归属规则相反**：漏洞轨 `report_admission.py` ownership 门把第三方 SDK 命中**排除出报告**；合规矩阵必须**标注而非过滤**（否则 3.3.2「DES 命中全在三方 SDK」被吃成「安全」= 默安假阳性成因）。合规矩阵豁免 severity 门与 ownership 门。
