# AIPK 流程（血液 · 时序图 + 链路追踪）

> 认知顺序第 3 层：认清流程。先有「肉身」（数据）与「骨架」（结构），再看「血液」（一次请求的完整调用链）。
> 本文档描述 **一次 `scan_apk()` 从 APK 进到证据包出的完整调用链**，重点标注状态翻转点、缓存分流、selector 快速门、guard 证明义务链。
> 对象 = 当前 checkout 的 static-m0 单场景 slice（`ampkit_static/pipeline.py`），非目标态 7-stage 管线。

---

## 1. 顶层时序图（一次扫描的生命周期）

```mermaid
sequenceDiagram
    autonumber
    actor Dev as 开发者/安全工程师
    participant CLI as cli.py
    participant P as pipeline.scan_apk
    participant A2 as aapt2
    participant JX as jadx
    participant SG as semgrep
    participant AS as AppShark
    participant C as .ampkit-cache
    participant OUT as output/

    Dev->>CLI: ./ampkit scan <apk> --output <dir>
    CLI->>P: scan_apk(apk, output, profile, cache_dir, use_cache, ...)

    Note over P: ① 前置校验 + 目录准备
    P->>P: output 必须为空/不存在<br/>cache_dir.mkdir<br/>scan_id = new_scan_id()

    Note over P: ② preflight —— 生成 artifact.sha256（全链路 ID 的盐）
    P->>P: preflight(apk) → artifact{sha256, dex, ...}

    Note over P: ③ 共享阶段（全 APK 一次）
    P->>A2: inspect_manifest() → aapt2 dump xmltree
    A2-->>P: manifest{status, coverage, facts}
    P->>JX: run_jadx() → 反编译
    JX-->>P: jadx{status, coverage} + sources 路径
    P->>C: jadx 缓存读写 (cache_key)
    P->>SG: run_semgrep(sources) → 规则匹配
    SG-->>P: semgrep{status, coverage} + facts[]
    P->>C: semgrep 缓存读写 (cache_key)

    Note over P: ④ 每场景循环（selector → appshark → judge）
    loop 每个 scenario in scenario_pack
        P->>P: select_deep() → selector{selected, reason}
        P->>AS: run_appshark() (仅 selected=true)
        AS-->>P: appshark{status, coverage} + paths[]
        P->>C: appshark 缓存读写 (cache_key)
        P->>P: judge() → findings[] + guard_traces[]
    end

    Note over P: ⑤ 聚合落盘
    P->>OUT: facts.jsonl + candidates.jsonl + findings.json<br/>+ coverage.json + run.json + report.md<br/>+ manifest.json + evidence-index.json

    P-->>CLI: summary{scan_id, state, verdict_counts}
    CLI-->>Dev: stdout: scan_id=... state=... actionable=... report=...
```

**关键顺序约束**（数据依赖链）：
- `artifact.sha256` 在 preflight 生成，是**后续所有 `fact_/cand_/fnd_` ID 与缓存 key 的盐**，因此 preflight 必须先于一切
- `sources`（jadx 产出）是 `run_semgrep` 的**输入**——jadx 先于 semgrep
- `facts[]`（semgrep 产出）是 `select_deep` 的**输入**——semgrep 先于 selector
- `paths[]`（appshark 产出）是 `judge` 的**输入**——appshark 先于 judge

---

## 2. `run_process()` 子进程生命周期（放大）

这是所有引擎调用的底层公共设施，含 RSS 峰值监控与超时杀进程：

```mermaid
flowchart TB
    S["run_process(cmd, timeout_seconds)"] --> POP["Popen(cmd, stdout=PIPE, stderr=PIPE,<br/>start_new_session=True)"]
    POP --> LOOP{"communicate(timeout=0.2)<br/>是否返回?"}
    LOOP -- "完成" --> DONE["返回 {exit_code, timed_out=False,<br/>elapsed_ms, peak_rss_kb, stdout, stderr}"]
    LOOP -- "TimeoutExpired" --> PS["ps -o rss= -p <pid><br/>采样峰值 RSS"]
    PS --> CHECK{"elapsed >= timeout_seconds?"}
    CHECK -- "否" --> LOOP
    CHECK -- "是" --> TERM["timed_out=True<br/>killpg(SIGTERM)"]
    TERM --> WAIT{"5s 内退出?"}
    WAIT -- "否" --> KILL["killpg(SIGKILL)"]
    WAIT -- "是" --> DONE
    KILL --> DONE
```

**要点**：
- 用 `start_new_session=True` + `killpg`（而非 `proc.kill`）确保杀掉**整个进程组**（引擎可能 fork 子进程）
- RSS 采样在每次 0.2s 超时轮询间隙进行，`peak_rss_kb` 是历史最大值（用于 OOM/AIOOBE 诊断，对应记忆里的 DEC-029）
- 超时用 SIGTERM 优雅退出，5s 宽限后 SIGKILL 强杀

---

## 3. 缓存三分支（三引擎各自不同）

缓存命中时**跳过引擎执行**，但**产出等价的 stage 摘要**。三引擎的缓存语义差异：

```mermaid
flowchart TB
    subgraph JADX["jadx 缓存（元数据型）"]
        J1["cache_key = hash(artifact_sha, version, args_key)"] --> J2{"ampkit-cache.json 存在<br/>且 sources/ 目录存在?"}
        J2 -- "命中" --> J3["读元数据 → 返回<br/>status=metadata.status, cache.hit=True,<br/>source_files, elapsed_ms=0"]
        J2 -- "未命中" --> J4["跑 jadx → 写 ampkit-cache.json<br/>+ sources/ 目录"]
    end

    subgraph SEM["semgrep 缓存（结果型）"]
        S1["cache_key = hash(artifact_sha, version, rule_sha)"] --> S2{"results.json 存在?"}
        S2 -- "命中" --> S3["读 raw → normalize_semgrep<br/>→ 返回 facts[], cache.hit=True"]
        S2 -- "未命中" --> S4["跑 semgrep → status==complete 才写缓存"]
    end

    subgraph APP["appshark 缓存（结果+完成度型）"]
        A1["cache_key = hash(artifact_sha, engine_sha(jar), rule_sha, 'maxThread=1')"] --> A2{"results.json + completion.json 都存在?"}
        A2 -- "命中" --> A3["读两者 + main.log → appshark_paths<br/>→ 返回 paths[], cache.hit=True,<br/>process_start_count=0"]
        A2 -- "未命中" --> A4["跑 AppShark → complete 才写缓存"]
    end
```

**差异归纳**：

| 维度 | jadx | semgrep | appshark |
|---|---|---|---|
| 缓存载体 | `ampkit-cache.json`（元数据）+ `sources/` | `results.json`（完整原始结果） | `results.json` + `completion.json` + `main.log` |
| 命中判定 | 元数据 + 源码目录 | 结果文件存在 | 结果 + 完成度文件都存在 |
| 命中后 elapsed | 0 | 0 | 0 |
| 命中后 process_start_count | — | — | **0**（未真正起进程） |
| 写缓存条件 | 无条件 | `status==complete` | `complete==True` |
| 缓存盐差异 | args_key | rule_sha | jar 的 sha256 + maxThread |

> **诊断要点**：`process_start_count=0` + `cache.hit=True` 是「AppShark 没真正跑」的信号，在 `process_events[]` 里可区分真运行与缓存复用（对应 DEC-030 的进程事件审计）。

---

## 4. selector 快速门（`select_deep` 决策树）

selector 决定「是否进入昂贵的 AppShark 深扫」，是快/慢路径的分流点：

```mermaid
flowchart TB
    START["select_deep(manifest, jadx, semgrep, facts, always_deep, scenario)"] --> CALC["计算三输入：<br/>exported = ∀ manifest_required<br/>semgrep_matched = ∀ required_kinds 计数>0<br/>coverage_complete = 三阶段全 complete"]
    CALC --> D1{"always_deep?"}
    D1 -- "是" --> R1["selected=True<br/>reason=always_on_baseline"]
    D1 -- "否" --> D2{"exported AND semgrep_matched?"}
    D2 -- "是" --> R2["selected=True<br/>reason=fast_gate_match"]
    D2 -- "否" --> D3{"force_deep_on_degraded<br/>AND NOT coverage_complete<br/>AND (exported OR source>0 OR sink>0)?"}
    D3 -- "是" --> R3["selected=True<br/>reason=coverage_degraded_force_deep"]
    D3 -- "否" --> R4["selected=False<br/>reason=complete_coverage_no_candidate"]
    R1 --> OUT["返回 selector{selected, reason, rule_ids, fact_counts, coverage_complete}"]
    R2 --> OUT
    R3 --> OUT
    R4 --> OUT
```

**语义解读**（`always_deep` 优先级最高，其次是「门槛命中」，再次是「覆盖降级兜底」）：
- `fast_gate_match`：manifest 事实 + semgrep 事实**双重门槛**都命中 → 正常深扫
- `coverage_degraded_force_deep`：工具链覆盖降级但**有 source/sink 迹象** → 宁可多扫（保守，不漏报）
- `complete_coverage_no_candidate`：覆盖完整但无门槛命中 → 跳过深扫（省资源）
- 若 `selected=False`，`run_appshark` 直接返回 `{status:skipped, coverage:not_applicable, paths:[]}`，不启动进程

---

## 5. AppShark 完成度判定（`run_appshark` 内）

AppShark 跑完≠结果可信，需过 5 条件完成度判定（对应数据模型 §3.2 APPSHARK_COMPLETION）：

```mermaid
flowchart TB
    RUN["运行 java -jar AppShark (Xmx4g, maxThread=1)"] --> READ{"out/results.json 可读?"}
    READ -- "否" --> BAD["parse_error = 'results.json missing'"]
    READ -- "是" --> PARSE{"JSON 解析成功?"}
    PARSE -- "否" --> BAD
    PARSE -- "是" --> MARKERS{"日志含 'process rule <name>'<br/>AND 'write json to'<br/>AND 无 'dropped'?"}
    MARKERS -- "否" --> ERR["errors += 'missing markers or dropped'"]
    MARKERS -- "是" --> PKG{"expected_package 为空<br/>OR actual == expected?"}
    PKG -- "否" --> ERR2["errors += 'package mismatch'"]
    PKG -- "是" --> CMP["complete = not timed_out AND raw AND<br/>parse_error None AND markers AND package_ok"]
    CMP --> FIN{"complete?"}
    FIN -- "是" --> OK["status=complete, coverage=complete<br/>→ appshark_paths()"]
    FIN -- "否" --> INC["status=inconclusive, coverage=incomplete<br/>→ paths=[]，写 completion.json"]
```

**状态翻转链**：`complete=True` → `status=complete` → 进入 judge 正常 path；`complete=False` → `status=inconclusive` → judge 走「incomplete 兜底分支」（见 §6）。

---

## 6. judge 判定链（`judge` + guard 证明义务）

```mermaid
flowchart TB
    J["judge(artifact_sha, package, manifest, facts, appshark, paths, sources, selected)"] --> C1{"selected AND appshark.status != complete?"}
    C1 -- "是" --> INC["产 1 条 inconclusive finding<br/>verdict=inconclusive, evidence_level=static_incomplete,<br/>coverage_gaps=appshark.errors"]
    C1 -- "否" --> LOOP["对每个 path:"]

    LOOP --> LOC["locate_source_for_path(sources, path)<br/>→ source_file（可能 None）"]
    LOC --> EVAL["evaluate_guard(source_file)<br/>→ guard{status, policy, proof_obligations, trace}"]
    EVAL --> VERD["verdict = scenario.verdict_for_guard(guard.status)"]
    VERD --> FND["finding_id = fnd_hash(artifact_sha, scenario_id,<br/>position, json.dumps(source), json.dumps(sink))"]
    FND --> NEXT["追加 finding + guard_trace"]
    NEXT --> LOOP
    INC --> RET["返回 findings[], guard_traces[]"]
```

**guard 证明义务链**（`DeeplinkWebViewGuardEvaluator.evaluate`，6 项布尔全真才 `proven`）：

```mermaid
flowchart TB
    E0["evaluate(source_file)"] --> E1{"source_file 存在?"}
    E1 -- "否" --> NP["status=not_proven"]
    E1 -- "是" --> E2["读文本，找 loadUrl(tainted_var) sink"]
    E2 --> E3{"找到 sink?"}
    E3 -- "否" --> NS["status=not_seen (或 seen_not_proven)"]
    E3 -- "是" --> E4["找 Uri.parse(tainted_var) → uri_var<br/>→ same_tainted_value=True"]
    E4 --> E5["遍历 if-blocks: allow_predicate<br/>解析 scheme/host 白名单"]
    E5 --> E6["判定 5 项证明义务：<br/>https_allowlist / host_allowlist /<br/>fail_closed / dominates_sink / not_reassigned"]
    E6 --> E7{"6 项全真 AND sink 不在拒绝分支?"}
    E7 -- "是" --> P["status=proven, proven=True"]
    E7 -- "否" --> SNP["status=seen_not_proven"]
```

**证明义务语义**（6 项，对应数据模型 GUARD_TRACE.proof_obligations）：
1. `same_tainted_value`：sink 变量确实由 `Uri.parse(tainted)` 得到
2. `https_allowlist`：白名单 scheme == https
3. `host_allowlist`：白名单 host 非空
4. `fail_closed`：校验失败有显式 `return/throw`，或隐式方法尾拒绝
5. `dominates_sink`：sink 在允许分支内，或 early-return 形状
6. `not_reassigned`：tainted 变量在 guard 之后、sink 之前未被重赋值

---

## 7. 状态翻转全景表（血液的「脉搏」）

一次扫描中，各字段在哪些环节被翻转：

| 字段 | 初始 | 翻转点 | 终值 |
|---|---|---|---|
| `run.state` | — | 落盘前：`any inconclusive OR gaps` | `COMPLETED` / `COMPLETED_PARTIAL` |
| `stage.status` | 各阶段独立 | 见各引擎完成度 | `complete/degraded/unavailable/skipped/inconclusive` |
| `stage.coverage` | — | 同上 | `complete/degraded/incomplete/not_applicable` |
| `appshark.status` | — | `run_appshark` 完成度 5 条件 | `complete` / `inconclusive` |
| `selector.selected` | — | `select_deep` 决策树 | bool |
| `guard.status` | `not_seen` | `evaluate_guard` 6 项证明义务 | `proven/seen_not_proven/not_seen/not_proven` |
| `finding.verdict` | — | `verdict_for_guard(guard.status)` | `suppressed/needs_review/actionable_static/inconclusive` |
| `process_start_count` | 0 | 缓存命中→0 / 真运行→1 | 0 或 1 |

---

## 8. 链路追踪锚点（如何追踪一条 finding 的完整血路）

从 `findings.json` 里任取一条 `finding_id`，可回溯的完整证据链（结合数据模型 §5）：

```
finding_id (fnd_<hash>)
  └─ artifact_sha256 ──────▶ run.artifact.sha256（哪个 APK）
  └─ scenario_id ──────────▶ scenario-pack.json（哪套规则/verdict 映射）
  └─ entry.method ─────────▶ APPSHARK_PATH.entry_method
  └─ source/sink ──────────▶ APPSHARK_PATH.source/sink（AppShark 定位）
  └─ source.display/sink.display ▶ FACT.anchor（semgrep 归一化定位）
  └─ guard.evidence_ref ───▶ stage/{scenario}/judge/guard-traces.json
        └─ path_identity ──▶ 该 path 的 proof_obligations + trace[]
        └─ source_evidence_ref ▶ stage/{scenario}/judge/source/<path_identity>-*.java
  └─ evidence_refs[] ──────▶ appshark/results.json + completion.json + semgrep/results.json
```

**可验证性闭环**：`finding_id` 的盐（artifact_sha + scenario + position + source + sink）保证「同一 APK + 同一规则 → 同一 finding_id」，而 `evidence_refs[]` 把 finding 锚定到可独立审计的文件证据——这正是「证据链」的含义，也是之前记忆里反复验证的确定性根基。
