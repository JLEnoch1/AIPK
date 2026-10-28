# AIPK 缓存策略（单一事实源）

> 2026-10-28 结构治理轮建立。本文件是缓存读/写/失效/清理口径的**唯一登记处**：
> 新增任何缓存必须在此登记（键构成 + 布局 + 失效方式），否则视为私设缓存。
> 背景审计：2026-10-28 缓存逻辑专项（A1-A7 全量盘点，见下表）。

## 0. 总原则

1. **缓存是纯可再生产物**——未命中 = 重跑，永不产生正确性依赖；任何缓存
   损坏/缺失都不允许让扫描失败（读取路径全部有 try/存在性守卫）。
2. **内容寻址键**：跨扫描缓存的 key 必须哈希全部语义输入（APK sha256、
   工具版本、规则内容、影响输出的参数）。工具升版/规则改动 ⇒ key 自动轮换
   ⇒ 旧条目自然失效（成为孤儿，等清理）。**没有 TTL、没有 LRU、没有任何
   淘汰逻辑**——这是现状也是刻意选择：单容器部署、磁盘压力用外置口和
   手动清理解决（§4），不引入淘汰复杂度。
3. **单一入口**：缓存根一律经 `stages/infra.cache_root()` 解析
   （默认仓内 `.ampkit-cache`；`$AMPKIT_CACHE_ROOT` 显式外置）。
   禁止硬编码 `.ampkit-cache` 字面量（`tests/test_paths_external_dirs.py`
   守护外部路径纪律）。
4. **缓存元数据不进扫描产物**：`run.json` / `findings.json` 被 E2E-09
   golden 字节钉死，`cache: {hit, key}` 字段只出现在 stage 结果对象里，
   任何新缓存不得向 golden 钉死的产物文件加键。

## 1. 缓存根与外置

| 项 | 值 |
|---|---|
| 默认根 | `<repo>/.ampkit-cache`（`infra.CACHE_DIR_NAME`） |
| 外置口 | `$AMPKIT_CACHE_ROOT`（`infra.externalized_cache_root()`；pipeline.py 的引入 hunk 经 IT-11 基准点 `d8ae59de` 追认） |
| 实测体积 | 1.37 GB / 179,715 文件（2026-10，`infra.py` cache_root 文档串）——与 `.tools`(1.1 GB)、`dist`(247 MB) 合计占仓库体积 98% |
| git 状态 | `.gitignore` 忽略，永不入库 |

`externalized_cache_root()` 与 `cache_root()` 的分工：前者给「本来有自己的
解析规则」的调用方（如 `scripts/render_static_html_report.py` 沿 bundle 父
目录找缓存）——只在运维显式外置时改变解析，未设置时逐字节保持原行为。

## 2. 缓存登记表（A1-A7）

### 跨扫描内容寻址缓存（cache_root() 之下）

| ID | 条目 | 模块 | 布局 | 键构成 | 写条件 | 状态 |
|----|------|------|------|--------|--------|------|
| A1 | jadx 反编译源 | `stages/jadx.py:63-158` | `<root>/jadx/<key>/{metadata.json, sources/}` | `stable_hash(artifact_sha, jadx_version, args_key)` | 反编译成功后原子提交（`tempfile.mkdtemp` 于缓存父目录 + rename，半成品不可见） | **live**——消费方：pipeline 扫描、A6 探针、报告源码内联 |
| A2 | semgrep 结果 | `stages/semgrep.py:365-445` | `<root>/semgrep/<key>/results.json` | `stable_hash(artifact_sha, semgrep_version, combined_rule_sha)` | 仅 `status == "complete"` 才写（部分失败不入缓存） | **live** |
| A3 | appshark 结果 | `stages/ifds.py:171-190,429-442` | `<root>/appshark/<key>/{results.json, completion.json, main.log}` | `stable_hash(artifact_sha, engine_sha, combined_rule_sha, "maxThread=1")` | complete 后写 | **dead**（DEC-031；`4c0c218d` 后 `find_appshark()` 恒 None ⇒ unavailable 分支先于缓存读取返回，命中分支不可达，**旧缓存不可能泄漏进产物**）。存量条目 = 孤儿，`clean.sh --cache` 可清 |

### 扫描内 memoization（stage 目录内，文件存在性判据）

| ID | 条目 | 模块 | 布局 | 失效方式 | 状态 |
|----|------|------|------|----------|------|
| A4 | CHA 调用图 JSONL | `cha_exporter.py:127-143` | `<scan_out>/stage/.../callgraph_edges.jsonl` | 非空文件存在即复用；空文件重导 | **live**（PLAN-008 默认路径） |
| A4c | CHA 调用图 JSON | `flowdroid_adapter.py:2872-2880`（CallGraphExporter） | `<scan_out>/stage/.../callgraph_edges.json` | 文件存在即复用 | **live 但与 A4 重复**——两套 CHA 导出实现各自缓存。**统一被 IT-11 阻塞**（flowdroid_adapter.py 受保护），登记为 deferred；两者输出格式不同（JSONL vs JSON），合并需 golden 评审 |
| A5 | flowdroid IFDS 结果缓存 | `flowdroid_adapter.py:1796-1797` | — | — | **不存在**：`cache_dir`/`use_cache` 形参只穿透签名，IFDS 结果从不缓存（所有 stage 输出 `"cache": {"hit": False}`）。形参保留是为调用方签名稳定，**不是**待接线的能力 |

注意：A4/A4c 在**同一次扫描输出目录内**生效（断点续跑/重复调用受益），
跨扫描不共享——跨扫描复用由 A1/A2 的内容寻址层承担。

### 只读探针（不写缓存）

| ID | 条目 | 模块 | 行为 |
|----|------|------|------|
| A6 | baseline 轨复用漏洞轨反编译 | `baseline/context.py:142-175`（`probe_scan_cache`） | 按 `apk_sha256` 探测 A1 的 jadx sources（顺序：显式 hint 目录 → `cache_root()`）；**只读**——合规轨对漏洞轨产物的唯一消费点，符合两轨红线（不反转、不写入） |
| A7 | 报告渲染源码内联 | `scripts/render_static_html_report.py` | 沿 bundle 父目录/`externalized_cache_root()` 找 A1 sources 做源码内联；找不到则报告不带源码（降级不失败） |

## 3. 失效模型（汇总）

| 变化 | 后果 |
|------|------|
| APK 内容变 | `artifact_sha` 变 ⇒ A1/A2 键轮换，旧条目孤儿化 |
| 工具升版（jadx/semgrep） | 版本串参与哈希 ⇒ 键轮换。**这也是钉版纪律的缓存侧理由**：版本漂移不仅改检测语义，还会令全量缓存静默失效（性能悬崖） |
| 规则改动（semgrep rules / appshark rules） | `combined_rule_sha` 变 ⇒ 键轮换 |
| 参数改动（jadx args） | `args_key` 参与哈希 ⇒ 键轮换 |
| 缓存条目损坏 | 读取守卫（存在性 + JSON 解析 try）⇒ 视为未命中重跑 |
| 时间流逝 | **无影响**（无 TTL）——唯一清理途径是显式删除 |

## 4. 清理入口

| 命令 | 作用 | 代价 |
|------|------|------|
| `bash scripts/clean.sh` | 仓内运行时产物 + Python 缓存（**不动**分析缓存/dist） | 无 |
| `bash scripts/clean.sh --cache` | 删整个缓存根（`.ampkit-cache` 或 `$AMPKIT_CACHE_ROOT`） | 下次扫描全量重跑（jadx/semgrep 每 APK 分钟级） |
| `bash scripts/clean.sh --dist` | 删 `dist/` 里非当前 VERSION 的 `aipk-*-part*.tar.gz` | 旧分片需要时 `pack.sh` 重打 |
| `bash scripts/clean.sh --all` | 另删外部 `~/.ampkit/out` | 历史扫描输出丢失 |

生产容器（lingji）：缓存根随 `AMPKIT_DATA_DIR=/data` 同盘增长，无自动回收
——发布轮 runbook 应包含磁盘水位检查（>80% 时 `--cache` 清理 + 重跑冒烟）。

## 5. 已知债与禁区（登记制）

- **deferred：A4/A4c 双 CHA 缓存统一**——被 IT-11（flowdroid_adapter.py）
  阻塞；且 cha_exporter 是 PLAN-008 默认路径、CallGraphExporter 服务 IFDS
  路径，合并涉及 golden 记录的 stage 产物结构，须走发布轮 + 用户签核。
- **禁区：给缓存加淘汰逻辑**——在键轮换模型下淘汰只省磁盘不省正确性，
  引入的复杂度（并发、半删状态）与单容器串行执行模型不匹配；磁盘问题
  走外置口 + `--cache` 手动清理。若未来多租户化再议。
- **禁区：把 `use_cache=False` 当语义开关**——缓存命中与重跑必须产出
  等价结果（golden 的 `cache.hit` 字段差异除外）；任何「缓存改变结论」
  的 bug 按 C4（检测语义破坏）处理。
