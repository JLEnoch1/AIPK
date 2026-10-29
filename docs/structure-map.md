# AIPK 目录结构地图（structure map）

> 2026-10-28 结构治理轮建立。CLAUDE.md 是**时间态**（当前版本/决策/口径）的
> 单一事实源；本文件是**空间态**（目录/文件放哪、为什么、谁守护）的单一
> 事实源。目录级增删改之前先读本文件 §4 保护矩阵。

## 1. 两个主功能与调用链

### 漏洞轨（主功能，`ampkit scan`）

```
ampkit（可执行入口）→ ampkit_static/cli.py（argparse: scan / scan-flutter / baseline）
  → pipeline.scan_apk()（编排器，3063 行）
      ├─ stages/manifest.py    aapt2 组件/导出面提取
      ├─ stages/jadx.py        反编译 + 内容寻址缓存（cache-policy A1）
      ├─ stages/semgrep.py     模式匹配 + source/sink 锚点（缓存 A2）
      ├─ stages/ifds.py        FlowDroid IFDS（--enable-ifds；AppShark 槽位已 DEC-031 移除）
      ├─ flowdroid_adapter.py / cha_exporter.py   CHA 默认路径（PLAN-008）
      ├─ scenario_pack.py ← scenario-pack.json（static-m2@2.0.0，28 scenarios）
      ├─ judge → union_aggregator → cross_validation → evidence_chain → report_fields
      ├─ llm_adapter.py        LLM 语义复核（opt-in --llm；advisory 不推翻 formal）
      └─ stages/report.py      Markdown + HTML 报告
```

### 合规轨 web（2.1.9 起现行，`POST /api/baseline`）

```
ampkit_static/webapp/server.py（FastAPI；uvicorn 常驻，lingji 容器 /data/start-aipk-web.sh）
  → _baseline_skill_script()（env → reverse-skill checkout → vendor 三级解析）
  → baseline_skill/scan_baseline.py run()（1477 行；六阶段
      decode/decompile/faces/detect/review/report；25 项三态 风险/安全/未检测）
  → findings.json + report-baseline.html → report.html
```

### 合规轨 CLI（老轨，`ampkit baseline`，未下线）

```
cli.py → baseline/runner.py → baseline/{pack,context,detectors,matrix,report}.py
  ← baseline-pack.json（rev 9，37 记录五档）→ matrix.json + md/html/json/sarif
```

三轨红线：合规轨把漏洞轨模块当**只读库**；`ampkit scan` 输出字节级不受
合规轨影响（CLAUDE.md「两轨互不干扰」）。

## 2. 目录分区（现状即目标态）

| 区 | 路径 | 性质 | 说明 |
|---|------|------|------|
| **核心运行时** | `ampkit_static/`（含 `stages/` `baseline/` `baseline_skill/` `flutter/` `webapp/`）、`ampkit` | 源码 | 两主功能全部代码；模块行数/角色见 CLAUDE.md Module Map |
| **数据资产** | `scenario-pack.json`、`baseline-pack.json`、`rules/semgrep/`、`soot/jimple/` | 源码级数据 | 版本化递增，改动=判据变更须走发布流程；`rules/appshark/` = DEC-031 休眠（Stage C 候选） |
| **工程支撑** | `tests/`（~990 项）、`scripts/`（gate/clean/pack 辅助/graph 工具）、`Makefile`、`docs/`、`specs/` | 源码 | scripts 里的 dashboard/graph-*.py 消费 `project-state.yaml`（SSOT，clean 永不删） |
| **部署面** | `deploy.sh`、`run.sh`、`pack.sh`、`merge-deploy.sh`、`Dockerfile`、`docker-compose.yml`、`platform-nginx.conf`、`requirements-web.txt`、`.env.example`、`.dockerignore` | 源码 | 大部分在 part1 发布清单内（§4）——改动 ⇒ `pack.sh --verify` 漂移，下轮发布重打包 |
| **状态/交接** | `CLAUDE.md`、`decision_log.md`、`project-state.yaml`、`CHANGELOG.md`、`HANDOFF.md` | 源码 | decision_log append-only；CLAUDE.md 有钉死字面量（§4） |
| **历史冻结** | `00_~05_*.md`（M0 史实，never modify）、`06_~12_*.md`（里程碑）、`prototype/`（1.5M 证伪/实验存档）、`validation/`（4.7M 事故取证快照，含 5 份 .env.example 冻结副本）、`appshark-patches/`（DEC-031 遗产）、`Blog_*.md`、`文档_*.md`、`覆盖范围.md`、`docs/CLAUDE.md.archive-*.md` | 源码（只读） | 证据价值>整洁价值；删除属 Stage C 拍板项 |
| **外部作者源** | `reverse-skill/`（**untracked**，独立仓库 checkout） | 非本仓 | baseline_skill vendor 副本的作者源；**永不 git add**（test_baseline_skill_sync 守护字节同步） |
| **生成区** | `dist/`、`out/`、`.ampkit-cache/`、`.tools/`、`work/`、根级 graph*.html/svg、`__pycache__` 等 | gitignore | 全部可再生；清理口 = `scripts/clean.sh`（--all/--cache/--dist，见 docs/cache-policy.md §4）。`work/` = 发布轮人工暂存区（pty-*.exp 驱动器已入库），clean 不删 |
| **工具链** | `.tools/`（298M：jadx/apktool/aapt2/semgrep 部署树） | gitignore | DEC-032 解析惯例的落点；`.tools/appshark/config/tools/platforms/android-30` 是**活路径常量**（cha_exporter.py:103、flowdroid_adapter.py），DEC-031 完全切除时也不可删 |

### 为什么不做大目录搬迁（目标结构 = 现结构 + 本地图）

搬迁收益（观感）< 成本（守护断裂）：IT-11 按**文件路径**钉死保护对象；
golden 按路径钉死产物；part1 清单按**根级文件名**打包；数十个测试文件
硬编码相对路径；`pipeline.py` 的 IT-11 基准是 commit 区间（路径改名=
历史断裂）。分区职责已由本文件 + .gitignore/artifacts.txt 三分清单
（clean 清单 ⊆ gitignore 超集）显式化，物理布局保持稳定。

## 3. 根级文件清点（36 项，不含点文件/点目录，2026-10-28）

- **编号文档 13**：00-05 冻结史实；06-08 里程碑验收；09 覆盖分类学
  （part1 成员）；10/11 taint-LLM 目标与编排；12 合规需求（DEC-034）。
- **配置/数据 5**：scenario-pack.json（part1）、baseline-pack.json（part1）、
  project-state.yaml、skills-lock.json、docker-compose.yml（part1）。
- **部署/构建 8**：Dockerfile、deploy.sh、run.sh、pack.sh、merge-deploy.sh、
  platform-nginx.conf、requirements-web.txt、.env.example（除 pack.sh/
  merge-deploy.sh 外均 part1）。
- **状态/说明 6**：CLAUDE.md、README.md、CHANGELOG.md、HANDOFF.md、
  decision_log.md、Makefile。
- **历史杂项 4**：Blog_ample-mermory-product_v2_0714.md、文档_产品定位和
  pipeline-MVP-v1-0708.md、覆盖范围.md（早期产品文稿；Stage C 归档候选）
  + ampkit（可执行入口，非杂项——归核心运行时）。
- **点目录**：`.github/`（CI workflow，钉版互指认一端）、`.claude/`/`.agents/`/
  `.specify/`（agent 工作流配置；.specify 属 Stage C 清点候选）、`.idea/`（IDE）。
  `.env` 为真密钥（gitignore，永不入库；`.env.example` 是模板且根锚定反忽略）。

## 4. 保护矩阵（改动前必查）

| 保护 | 对象 | 守护 | 违反后果 |
|------|------|------|----------|
| **IT-11 只读文件** | `flowdroid_adapter.py`、`flutter/**`（除 orchestrate.py 白名单）、`full_validation.py`、`scenario-pack.json`（fork 区间）；`pipeline.py`（d8ae59de..HEAD 基准点钉死） | `scripts/gate_it11.sh`（pr_gate step 3） | CI 红；检测语义保护区 |
| **golden 字节钉死** | E2E-09 run.json/findings.json（含 stage 顺序、producer 版本、cache 字段） | pr_gate step 5（**本地不可跑**——semgrep/aapt2/apksigner 缺失，仅 CI） | 产物新增字段/顺序变化 = 红 |
| **R1 禁字面量** | baseline 源（含 tests/test_baseline*.py）禁 `Library/Android/sdk`、`/usr/local/(bin|opt)/` | `scripts/gate_r1.sh`（step 4） | 绝对路径泄漏 |
| **part1 清单** | PART1_ROOT_FILES 11 文件 + `ampkit_static/`（cp -R）+ VERSION（包内生成） | `tests/test_part1_clone_completeness.py` + `pack.sh --verify` | clone 断链/部署漂移 |
| **vendor 字节同步** | `baseline_skill/{scan_baseline.py,SKILL.md,references/criteria-notes.md}` ↔ `reverse-skill/` 作者源 | `tests/test_baseline_skill_sync.py`（整目录结构 + read_bytes） | 只改单侧 = 守护红；`__init__.py` 是唯一 vendor-extra |
| **CLAUDE.md 钉死字面量** | 「9 项是 `polarity: hit_is_safe`」必须在；「7 项是…」「39 条记录…」「covered/partial/…」禁在 | `tests/test_baseline_pack_doc_sync.py::test_claude_md_no_stale_counts` | pr_gate 红 |
| **工具链钉版互指认** | semgrep==1.171.0（deploy.sh/ci.yml/bootstrap+golden+SBOM）；jadx 1.5.5（deploy.sh/ci.yml，golden 由 run.json stages 见证）；apktool 3.0.2（pack.sh/ci.yml/账本） | `tests/test_toolchain_pin_sync.py` | 版本漂移 = 轴2 事故（12/37 项失能先例） |
| **冻结文档** | 00-05；decision_log append-only | 惯例 + review | 史实篡改 |
| **blob 尺寸** | 单文件 ≤10MiB | `scripts/gate_blob_size.sh`（step 1） | 仓库膨胀 |
| **缓存纪律** | 新缓存必须过 `cache_root()` + 登记 docs/cache-policy.md | 惯例（cache-policy §0） | 私设缓存/键漂移 |

## 5. 清理台账

### 已执行（结构治理轮，2026-10-28）

- **13 项 SAFE 删除**（`91742773`，−4470 行）：`ampkit_static/skeleton.py`（零 importer 死模块）、`prototype/webview-file-access-poc/`（5 文件，已 untrack 的 PoC 残留）、`scripts/verify_plan_d{,_v2}.py`、`scripts/verify_cache_invalidation.{py,sh}`（一次性验证脚本，结论已沉淀进 findings 文档）、`tools/analyze_reachability.py`、`tools/measure_simplelocaldefs_corpus.py`——删除标准：零 importer/零调用方 + 非证据存档 + 非 part1。
- **untrack + gitignore**（`32b9ab57`）：根级 graph*.html/svg（scripts/graph-*.py 现场再生）；`work/pty-*.exp` 反忽略入库（runbook 依赖）。
- **dist 清陈**（`2f564e40`）：2.1.1 时代 part4/part5 分片（37M，被 2.1.14 三轮重打取代）→ `clean.sh --dist` 口径化。
- **clean.sh 治理**（`32b9ab57`）：project-state.yaml 移出误删路径；work/ 移出 artifacts.txt。

### Stage C（需用户拍板，本轮仅登记不动）

| 候选 | 体量 | 阻塞点 |
|------|------|--------|
| AppShark 完全切除（stages/appshark 槽位、rules/appshark/、appshark-patches/、taint.py:97-122 消费段、pipeline.py:259 具名导入） | ~100K 源 + 3 文件保护区 | golden re-bless（CI）+ IT-11 pipeline.py 触碰授权 |
| 老合规轨 CLI（baseline/ 8012 行 + `ampkit baseline`）下线 | 8K 行 | web 轨 25 项 ≠ CLI 轨 37 项五档——能力面不同，下线=产品决策 |
| `scan-flutter` 子命令产品化或废弃 | flutter/ 大部 | IT-11 保护区 |
| validation/ 4.7M、prototype/ 1.5M、根级历史文稿归档到 docs/archive/ | ~6M | 证据引用散见 findings 文档；搬动=引用断裂，需全量 grep 核对 |
| evidence_manifest 簇退役、.specify/+speckit skills 清点 | 小 | 与外部工作流耦合未审计完 |
| `render_html_report.py`（scripts/）迁入包内 | 小 | 消费者路径核对 |
| `.git` 历史重写（filter-repo：>10MiB blob strip + tmp/output/evidence/.tools 死路径删除；2026-10-28 磁盘瘦身轮提出） | 1.39GiB → 预计 0.2~0.4G | 零误伤依据 = 现行最大被追踪文件 6.2M（B1-flutter-clean.apk）；需 force push 协调 + 全部 clone 重建 + 用户拍板；增量已由大 blob 体积门堵住（`af867620`，>10MiB 拒入，pr_gate+CI 共用 `scripts/gate_blob_size.sh` 单一源） |
| Web 产物 retention 产品化（漏洞轨 `/data/scans/*/stage` ~1.1G/次、`/data/uploads` ~95M/次，均无清理；2026-10-29 审计登记） | 容器磁盘唯一活体增长源（2026-10-28 清理轮实证：清前 baselines 15G/scans 2.6G/uploads 4.6G，清后共 ~0.4G） | `_disk_scan_job`（`b54bb282`）只依赖顶层文件 → stage 在 done 后即死重；baseline 轨已有 `_baseline_keep_decode` done-即清先例可对称复刻（留 `AMPKIT_SCAN_KEEP_STAGE` 调试口）；retention 口径（即清 vs 留最近 N）= 产品拍板 + 发布轮；手动兜底 = `work/size-cleanup-remote.sh`（实证 −24G，历史 50 条零损失） |
