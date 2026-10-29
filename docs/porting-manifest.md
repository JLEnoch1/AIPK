# AIPK 移植清单 — 可运行最小集合 · GitHub 体积 · 目录注解

> 建立：2026-10-28（磁盘瘦身轮实测数据，容器 `f0bcb03e88e5` 清理后口径）。
> 用途：把 AIPK 移植到任何新机器/新容器/新仓库时的唯一核对清单。
> 数字会漂移：体积以 `du`/`git ls-files` 复测为准，结构以 `pack.sh` 分片边界为准。

---

## 0. 一句话结论

**自研代码 + 配置 + 数据 = 1.75MB（part1，102 文件）。**
运行还需三层外部件：必须打包携带 42MB（内网不可达）、部署时在线拉取 ~490MB（Maven/GitHub 内网可达）、系统前置（JDK 17 + Python ≥3.11）。
部署完成后的磁盘足迹实测 **~0.55G**（/workspace 183M + 系统 python 依赖 ~350M），与「代码几十 MB、依赖几百 MB」的预期一致；此前本地 2.9G / 容器 25G 均为缓存与 job 中间产物，已于本轮清除。

---

## 1. GitHub 体积（两种口径）

| 口径 | 大小 | 说明 |
|---|---|---|
| **仓库内容**（工作树，GitHub 文件页所见） | **14.3MB / 861 文件** | 全新空历史仓库首推后 `.git` ≈ 12MB |
| 当前仓库（含全部历史） | `.git` pack **1.39GiB** | 历史混入 ~960MB 的 >10M 死 blob（292M stderr 日志、~500M AppShark、19 个 android.jar ~350M、3×26M semgrep 结果） |
| filter-repo 重写后（待拍板） | 预计 **0.2~0.4G** | `--strip-blobs-bigger-than 10M` 零误伤：当前最大被追踪文件 = B1-flutter-clean.apk 6.2MB |

**被追踪内容按目录**（14.3MB 构成）：

| 目录 | 大小 | 内容 |
|---|---|---|
| tests/ | 7.03MB | 全量测试 + fixtures（大头 = synthetic/B1-flutter-clean.apk 6.2MB，CI 白名单入库） |
| validation/ | 2.03MB | 验证证据（deeplink 复现等） |
| docs/ | 1.52MB | 架构/测试计划/runbook/决策文档 |
| ampkit_static/ | 1.42MB | **全部运行时代码** |
| 根级 | 0.75MB | baseline-pack.json 128K、decision_log 92K、12_baseline 需求 84K、scenario-pack 60K、CLAUDE.md 28K、部署脚本等 |
| prototype/ | 0.60MB | 早期原型 |
| scripts/ | 0.42MB | pr_gate / deploy-verify / 基准脚本 |
| 其余 | ~0.5MB | tools/ specs/ .claude/ .specify/ rules/ .github/ci.yml |

---

## 2. 可运行最小清单（四层）

### Layer 0 — 系统前置（不在包内）

| 项 | 要求 | 依据 |
|---|---|---|
| OS/架构 | Linux x86_64（容器现状 Anolis OS） | deploy.sh 头注 |
| JDK | **17+**（FlowDroid 2.15.1 硬要求；jadx/apktool 共用） | `_find_java()` |
| Python | **≥3.11**（容器 3.11；本机 dev 3.13 亦可） | deploy.sh |
| 内存 | ≥6G（FlowDroid 堆自适应 `_jvm_xmx`，≥6G 给 6g 堆） | flowdroid_adapter |
| 磁盘 | ≥2G 空闲（运行时 0.55G + job 产物增长） | 本轮实测 |
| 工具 | curl、unzip | deploy.sh |

### Layer 1 — 仓内代码（part1 = 102 文件 / 1.75MB 解压 / 496KB tar.gz）

```
ampkit_static/          73 文件 1.42MB  流水线全部 + webapp/ + baseline/(老轨) + baseline_skill/(web 合规轨引擎 vendor)
rules/                   8 文件   52KB  Semgrep/AppShark 规则 json（scenario-pack 引用）
tools/                   5 文件  132KB  CallGraphExporter.java/.class/$Edge.class + soot-patches.jar(DEC-030 补丁)
scripts/render_html_report.py · tests/test_manifest.py
scenario-pack.json      60KB  漏洞轨 28 scenarios（static-m2@2.0.0）
baseline-pack.json     128KB  合规轨 37 记录 rev8（EXPECTED_PACK_REVISION 握手）
09_coverage_taxonomy.md 12KB  full_validation.py 运行时数据依赖
VERSION                 打包时由 __version__ 生成（merge-deploy 校验）
部署件: deploy.sh · run.sh · requirements-web.txt · platform-nginx.conf(DEC-033) ·
        Dockerfile · docker-compose.yml · .env.example · .dockerignore
```

仓内但 **不在 part1**、整仓移植时需要：`pack.sh`、`merge-deploy.sh`、`Makefile`、`ampkit`(CLI 入口)、`.github/workflows/ci.yml`、`tests/` 全量、`docs/ specs/ decision_log.md CLAUDE.md`。

### Layer 2 — 必须打包携带（政采云内网不可达 → part4+part5 = 36MB 压缩 / 42MB 落盘）

| 分片 | 落盘路径 | 内容 | 为什么不能在线拉 |
|---|---|---|---|
| part4 (19M gz / 20.5M) | `.tools/appshark/config/tools/platforms/android-30/android.jar` | Soot framework 类库（只留 android-30，生产 targetSdk；路径带历史 appshark 前缀，实为 FlowDroid/CHA 消费） | Google `dl.google.com` 内网被墙（DEC-031） |
| part5 (17M gz / 21.5M) | `.tools/android-build-tools-34.0.0/{aapt2,apksigner,lib/apksigner.jar}` + `.tools/apktool-3.0.2/{apktool,apktool_3.0.2.jar}` | 合规轨取证工具链（Linux 版） | 同上；**apktool 钉死 3.0.2**（2.9.3 撞 `assets/*.dex` 加密 blob 整体 abort，见 pack.sh 注释） |

重打源：`dist/tools-cache/`（extracted 6.8M + apktool jar 15M；build-tools zip 已删，重下需代理）。

### Layer 3 — 部署时在线拉取（deploy.sh；内网实测 Maven/GitHub 通）

| 件 | 来源 | 体积 |
|---|---|---|
| fastapi/uvicorn[standard]/python-multipart/pyyaml/androguard/starlette<1.8/httpx | pip（requirements-web.txt，版本钉死防 starlette 1.8 漂移） | ~100M 安装后 |
| semgrep（实证 1.171.0） | pip | **~250M 安装后**（最大单项依赖） |
| jadx-1.5.5.zip | GitHub Releases | 100M 下载 → 解进 `.tools/jadx-1.5.5/`，入口 `.tools/jadx-1.5.5/bin/jadx`（`find_jadx()` 的 DEC-032 第二级 glob 命中点）。**版本与 CI / golden `producer.version` / SBOM 三处互指认，守护 = `tests/test_toolchain_pin_sync.py` §6**。`945cffdc` 起；此前 deploy.sh 是 1.5.0 且平铺解到 `.tools/`，导出的 `JADX_BIN` 是死指针（实际靠 `.tools/bin/jadx` 平铺兜底偶然命中） |
| soot-infoflow-cmd-2.15.1-jar-with-dependencies.jar | Maven Central | 27M → `.tools/flowdroid/` |

已彻底移除、**不需要**携带：AppShark（DEC-031）、FlowDroid 源码树（补丁固化于 tools/soot-patches.jar）、android-14~33 其余平台 jar。

### Layer 4 — 运行时配置（env，不进包）

```
AMPKIT_DATA_DIR=/data            # job 产物根（uploads/baselines/scans）
AMPKIT_WEB_TOKEN=…               # 可选鉴权（middleware 全局）
AMPKIT_LLM_API_KEY / ANTHROPIC_BASE_URL / AMPKIT_LLM_MODEL
                                 # LLM 复核通路；容器默认网关无资源分配，必须钉 /data/aipk-web.env
AMPKIT_MAX_APK_MIB=200           # 上传上限（nginx 侧 client_max_body_size 256m 对齐）
AMPKIT_CACHE_ROOT                # 可选：jadx 缓存外置（默认仓内 .ampkit-cache，可长到 GB 级）
AMPKIT_BASELINE_KEEP_DECODE=1    # 可选：保留 baseline stage/ 调试（默认 done 即清）
*_BIN（JADX_BIN/AAPT2/…）        # DEC-032 工具解析惯例：env → .tools/ → PATH → dev fallback
```

---

## 3. 移植步骤（新机器 / 新容器）

1. 取代码：`git clone`（或新仓库：推 14.3MB 被追踪内容，历史清零）。
2. 传分片：`dist/aipk-<VER>-part{1,4,5}-*.tar.gz`（共 38.2MB，2026-10-28 起三片统一 2.1.14 命名）；或 `bash pack.sh --all` 现打（part5 源缺 build-tools zip 时需代理 `--fetch-tools`）。
3. 部署：`merge-deploy.sh` → `bash deploy.sh`（在线拉 Layer 3）。⚠️ runbook 的 M1/M3/M4 三个「部署了但没生效」机制**已于 2026-10-28 代码级修复**（`d6ff0464`/`b67b337c`，随 part1/merge-deploy.sh 实传生效）；**M2（无 supervisor 静默成功）仍未修**——步骤 4 的手动重启 + lstart 断言不可省。
4. 配置：写 `/data/aipk-web.env`（Layer 4）→ `bash /data/start-aipk-web.sh`（nohup，无 supervisor；重启是唯一代码同步点）。⚠️ 若容器残留旧平铺 `.tools/bin/jadx`，此手动重启路径（env 无 `JADX_BIN`）会解析到旧版——发布轮先挪走，详 runbook 遗留 4。
5. 验证：容器内 `127.0.0.1:8000/healthz`（公网域名发夹 502）+ `describe_toolchain()` 判 apktool=3.0.2 + A1~A6（`deploy-verify.sh`，不在 part1，每轮重传）。已知缺口：A 断言只覆盖 apktool 解析版本，**无 jadx 版本断言**（runbook 遗留 4 ②）。

部署后足迹（实测）：`/workspace` **183M** = 代码 3.2M + jadx 110M + flowdroid 27M + android-30 21M + apktool 15M + build-tools 6.8M；另系统 python 依赖 ~350M。合计 **~0.55G**。

---

## 4. 项目目录注解（本机 1.8G，2026-10-28 清理后）

```
AIPK/
├── .git            1.4G   ⚠️ 历史债（960M >10M 死 blob）——filter-repo 重写待拍板；新仓库口径 ≈12M
├── .tools          298M   本地工具链(gitignored)：semgrep-venv 250M + flowdroid jar 27M + android-30 21M
├── dist             58M   部署分片(gitignored, pack.sh 可重建)：part1/4/5-2.1.14 (38M) + tools-cache 22M（build-tools zip 已删，重下需代理）
├── reverse-skill    16M   skill 作者源(独立仓 checkout, untracked)——vendor 副本已入库 ampkit_static/baseline_skill/
├── tests            11M   测试全量 + fixtures（B1 apk 6.2M 入库；build/.dart_tool 中间产物已清）
├── validation      4.7M   验证证据（2.0M 入库）
├── ampkit_static   3.0M   ★ 运行时代码全部（webapp/ baseline/ baseline_skill/ flutter/ stages/）
├── work            2.1M   会话脚本与证据(gitignored)，含本轮 size-probe/size-cleanup 脚本
├── docs            1.7M   架构/测试计划/runbook/flowdroid-patches(含本轮抢救的 FIX-HANDOFF/ROOT-CAUSE-EVIDENCE)
├── prototype       1.6M   早期原型（0.6M 入库）
├── scripts         0.6M   pr_gate / deploy-verify / 基准 / 图生成
├── tools           0.2M   ★ CallGraphExporter + soot-patches.jar
├── rules            72K   ★ Semgrep/AppShark 规则
├── specs           0.2M   19 个 spec 执行计划
├── scenario-pack.json  60K ★   baseline-pack.json 128K ★   09_coverage_taxonomy.md 12K ★
├── decision_log.md  92K   DEC-001~034（append-only）
├── CLAUDE.md        28K   会话入口（单一事实源）
├── pack.sh / merge-deploy.sh / deploy.sh / run.sh / Makefile / ampkit   部署与入口
├── Dockerfile / docker-compose.yml / platform-nginx.conf / requirements-web.txt
└── 00~12_*.md             冻结文档(00-05) / 里程碑规格(06-11) / 合规需求(12)
```

★ = part1 运行时必需（合计 1.75MB）。

---

## 5. 已知增长源与漂移（移植后防复肥；2026-10-29 审计刷新）

| 源 | 增速 | 现状 |
|---|---|---|
| `/data/scans/<id>/stage/` | **~1.1G/次漏洞轨扫描**（jadx 源树 + cha-export 400M+），无清理 | 🟠 **未修，已登记 Stage C 待拍板**（structure-map 清理台账）。`_disk_scan_job`（`b54bb282`）只依赖顶层文件 → stage 在 done 后即死重；建议对称复刻 baseline 轨 `_baseline_keep_decode` done-即清 + `AMPKIT_SCAN_KEEP_STAGE` 调试口。手动兜底 = `work/size-cleanup-remote.sh`（2026-10-28 实证 −24G，历史 50 条零损失） |
| `.ampkit-cache/` | jadx/semgrep 内容寻址缓存，无淘汰，可达 GB 级 | ✅ **登记制闭环**（`docs/cache-policy.md`）：无 TTL/LRU 是**登记的刻意选择**（禁区：加淘汰逻辑）；磁盘问题走 `AMPKIT_CACHE_ROOT` 外置口 + `clean.sh --cache` 手动清理；生产水位检查（>80%）已写入 runbook §1 事实采集 |
| `/data/uploads/` | ~95M/次上传（大 APK），不删 | 🟠 未修，与 scans stage 同车登记 Stage C（retention 口径 = 产品拍板） |
| `.git` | 大文件再入库即永久膨胀 | ✅ **增量已堵**：大 blob 体积门 `af867620`（>10MiB 拒入；pr_gate 第 1 步 + CI 第一步，单一源 `scripts/gate_blob_size.sh`）。存量 1.39GiB 历史债 filter-repo 重写**待拍板**（已登记 Stage C；零误伤依据 = 最大被追踪文件 6.2M） |
| jadx 解析漂移（新增） | 一次性（发布轮触发） | 🟠 **活体**：容器实跑平铺 `.tools/bin/jadx`=1.5.0，仓内钉版 1.5.5（`945cffdc`）；`find_jadx()` 平铺优先 + 字典序 glob = M3 同款未修形态，deploy-verify 无 jadx 断言。下个发布轮三件套处置，详 runbook 遗留 4 |
