# B6 设计方案：E1 缓存 miss 时自动补扫（jadx_semgrep 面）

> 状态：**待拍板**。2026-10-08「6 份同族报告」事件导出（jadx_semgrep 面 5/6 样本 failed，
> 15 声明项里 11 项降未检测——那次事件判词未失真，但缺口是结构性的）。
> 拍板后按本方案落码，非零变化申报见 §5。

## 1. 问题

`jadx_semgrep` 面**不自跑** jadx/semgrep（A6），只读 `ampkit scan` 产物（E1/R12）：
`build_context → probe_scan_cache` 按 `run.json.artifact.sha256` **全串匹配**探测。

用户只跑 baseline（不先跑 scan）时：probe miss → 整面 failed →
**15 个声明 jadx_semgrep 的记录里，依赖它的负面结论全部降「未检测」**
（3.4.6/3.7.1 等 11 项）。失败方向保守（绝不误判安全），但 37 项的定案率
对「使用姿势」有隐性依赖——产品缺口不是误判，是**白白丢掉 11 项定案能力**。

web 场景下这是主路径：双卡设计里 baseline 卡是独立入口，用户没有理由
知道「先去 scan 卡跑一遍」。线上 6 个 job 里 5 个踩中。

## 2. 三个候选触发层（选定：webapp 层）

| 层 | 方案 | 评估 |
|---|---|---|
| **surface 层** | `scan_jadx_semgrep` miss 时现场调 `scan_apk` | ❌ 违反分层：surfaces 是观察层，不得反向驱动管线；且 catch-all 会吞超时 |
| **runner 层** | `run_baseline` 在 surfaces 前检查 probe，miss 则先 `scan_apk` | ⚠️ 破坏「runner 只做编排」的 §11.3 纪律，且把 10-20 分钟成本藏进 API 黑盒 |
| **webapp 层（选定）** | `submit_baseline` 前置探测：miss 且开启补扫 → 先入队一个 scan job，完成后自动接 baseline job | ✅ 编排问题留在编排层；复用 ScanManager 单信号量天然串行（scan→baseline 顺序由队列保证）；CLI 用户本来就有两步的显式控制权，不加自动行为 |

**webapp 层细节**：
- `_submit_baseline_job` 之前（`server.py:654`）跑一次轻量 probe（sha256 现算 +
  `probe_scan_cache`，毫秒级——只读 run.json 头，不碰 APK 内容）。
- miss 时：`_emit("scan","running — E1 miss, backfilling via ampkit scan")` 进度先行，
  同一 job 内串行执行 `scan_apk(profile=PROFILE, use_cache=True, output=DATA_DIR/scans/<backfill-id>)`
  → 完成后把该目录作为 cache hint 传给 `run_baseline(cache_dir=...)`。
- 补扫产物落在 `DATA_DIR/scans/`（与 scan 卡同目录）→ **副产品可直接服务后续
  漏洞轨查询**，一次成本两轨受益；下次同 sha 再跑 baseline 直接命中，幂等。
- CLI 侧不动（`ampkit baseline` 保持 A6 只读语义）；仅 webapp 的隐性依赖场景补。

## 3. 补扫口径：全量 static-m2，不是最小子集

`scan_apk` 的 jadx/semgrep 是共享前置阶段（pipeline.py:1432 起），但判据消费的
`stage/semgrep/results.json` 由 scenario pack 全量驱动，抽子集要改 pipeline 的
pack 加载——为省几分钟给 pipeline 开旁路，不值。补扫参数就用 webapp scan 卡
同款：`PROFILE="static-m2"`、`use_cache=True`（jadx 树按 sha 缓存，同 APK
二次零成本）、LLM 关、IFDS 关（baseline 只消费 semgrep results，不需要重引擎）。

时长代价：JVM 重工具（jadx+semgrep）10-20 分钟，job 总时长约翻倍。
单信号量下用户体验 = 「前面 N 个任务」多等一个 scan 的时长——诚实呈现
（进度面板先显示「E1 补扫」阶段），不静默。

## 4. 失败兜底（不破「报告恒 37 行」）

- 补扫抛异常/超时 → **不重试、不炸 job**：`job.notes` 记 `backfill_failed: <原因>`，
  `run_baseline` 照常跑（jadx_semgrep 面 failed，hint 文案改为
  「E1 补扫已尝试：`<原因>`；可先跑 `ampkit scan` 再重试」）。
- 兜底测试：monkeypatch `scan_apk` 抛 `ScanError` → job done、37 行齐、
  11 项未检测、notes 带原因。

## 5. 非零变化申报

- **判据零变化**（pack/判据/真值不动）。变的只是「面失败原因」从「用户没先跑 scan」
  变为「服务端补扫失败/未启用」——W2R 白名单空集不受扰。
- 报告变化：补扫成功后，5 份同 sha 重跑时 **11 项未检测 → 可能翻为定案**
  （方向取决于 java 源层证据）——这正是「验证 java 源层判词是否漂移」的
  实验本身，属补扫的目的而非副作用。
- 新增配置：`AMPKIT_WEB_BACKFILL_SCAN`（默认 on？待拍板——on 改变现有 job
  时长预期，off 则本方案形同虚设；建议 on + 文档声明）。

## 6. 落码清单（拍板后）

1. `server.py`：`_probe_scan_cache_for(upload: Path) -> bool`（sha256 + probe）
   + `_submit_baseline_job` 前置调用 + miss 分支的 backfill 编排 + notes。
2. `jadx_semgrep.py`：hint 文案分支（backfill 失败 vs 未尝试）。
3. `tests/test_webapp.py`：+3——miss 触发补扫、补扫成功后面 success、
   补扫失败兜底 37 行恒出。
4. `docs/runbook-lingji-deploy.md`：新 env 开关 + 时长预期变化。

## 7. 与既有决策的关系

- A6（baseline 不自跑重引擎）：**不违反**——补扫走的是 scan 自己的管线入口，
  baseline 仍是只读消费者。
- IT-11（只读断言）：probe/补扫都只新增 webapp 层编排，surfaces/IT-11 范围不动。
- B6 挂账出处：CLAUDE.md 2.1.3 段「遗留待拍板」清单；本方案即该项的落地设计。
