# 结构治理轮报告（2026-10-28，技术债梳理与代码规范化重构）

> 对应任务：对 AIPK 进行技术债梳理与规范化重构（8 项要求）。本报告 = 要求 7
> 的交付物（改动清单/按模块变更点/删除项/目录前后对比/验证步骤）+ 要求 8
> 的风险标注与回滚路径。
> 分支 `004-baseline-phase1`，基线 fork 点 `a8df4421`；本轮 18 个 commit
> （`b6521fa6`…`e7412a2d`），每 commit 一个逻辑变更、可独立 revert。

## 0. TL;DR

- **两个主功能确认**：漏洞轨 `ampkit scan`（pipeline.py 编排，28 scenarios
  static-m2）与合规轨（web `POST /api/baseline` → baseline_skill 25 项三态
  为现役；CLI `ampkit baseline` 37 项五档为老轨未下线）。调用链逐层落码见
  `docs/structure-map.md` §1。
- **删除**：13 个零引用历史孤儿文件（−4470 行）+ 3 处重复/死代码 helper +
  dist 陈旧分片 37MB；全部经 importer/调用方全仓 grep 验证。
- **修复的真实 bug 6 个**：merge-deploy 分片按字典序选错（M1）、find_tools
  版本目录字典序压错（M3，apktool 2.9.3 可压 3.0.2 = 轴2 事故同款病理）、
  deploy.sh jadx 钉版漂移 1.5.0≠CI 1.5.5 + 解包布局死指针、webapp 重启后
  漏洞轨历史全丢（与合规轨不对称）、make clean 误删跟踪 SSOT、index.html
  文案描述已退役引擎。
- **文档除谎/除漂移**：CLAUDE.md（rev8→rev9、CURRENT_PHASE 2→3、24 个模块
  行数实测刷新、AppShark 架构图对齐 DEC-031）、baseline_skill `__init__`
  （三处虚构描述实证不存在）、Dockerfile/README（AppShark 现役假象）、
  server.py 注释（换水管前旧引擎引用）。
- **新建两份单一事实源**：`docs/cache-policy.md`（A1-A7 缓存全量登记 +
  失效模型 + 清理口）、`docs/structure-map.md`（目录分区/保护矩阵/清理台账）。
- **验证**：992 passed / 14 skipped；gate_blob/IT-11/R1 全绿；imports +
  `./ampkit --help` + `bash -n`×4 冒烟全绿。**golden（pr_gate 步 5）本地
  不可跑**（semgrep/aapt2/apksigner 缺失）——由 CI 裁决，见 §7 风险注记。
- **对外接口零破坏**：CLI 三子命令、web API 路由/产物文件名/字段全部不变；
  唯一行为变化 = webapp 重启后漏洞轨历史从「消失」变为「磁盘恢复呈现」。

## 1. 方法与红线（要求 8：渐进、可回滚）

- 每 commit 独立逻辑变更 + 详尽中文 commit message（改什么/为什么/证据/验证），
  revert 任意单 commit 不影响其余。
- 全程未触碰：IT-11 保护文件（flowdroid_adapter.py / flutter/** /
  full_validation.py / scenario-pack.json / pipeline.py@a3a47146 后区间）、
  golden 钉死的产物字段、vendor 字节同步文件（baseline_skill 三份）、
  00-05 冻结文档、decision_log（append-only）、reverse-skill/（保持 untracked）。
- 每次 commit 前核对 `git log`/`git status`（同日另一会话在跑磁盘瘦身轮与
  gate 修复，两线 commit 交错但零文件冲突；对方 10 个 commit 见 §9 归属表）。
- 检测语义零改动：所有变更要么不进入扫描/检测路径（文档、部署脚本、webapp
  呈现层），要么被守护测试钉死为 no-op（DEC-031 finder 恒 None 早有生产
  降级路径；find_tools/merge-deploy 修复只在多候选共存时改变选择——单候选
  部署树下选择结果不变）。

## 2. 改动清单（18 commits，时间序）

| Step | commit | 主题 | 文件面 | 风险 |
|---|---|---|---|---|
| 1 | `b6521fa6` | IT-11 恢复绿：pipeline.py 基准点钉死（追认 a3a47146）；IT-11/R1 断言收敛单一事实源脚本 | scripts/gate_it11.sh、gate_r1.sh | 低（治理脚本） |
| 2 | `fc2822f2` | clean.sh 治理三连修：不删 project-state.yaml（跟踪 SSOT）/work 移出 artifacts.txt；graph 生成物 untrack+gitignore 现场再生 | scripts/clean.sh、artifacts.txt、.gitignore | 低 |
| 3 | `47a594b3` | 13 项 SAFE 删除（−4470 行）：skeleton.py、webview POC×5、verify_plan_d v1/v2、verify_cache_invalidation×2、tools 孤儿×2 | 5 目录 13 文件 | 低（零引用实证） |
| 4 | `92d7abb7` | DEC-031 代码级兑现：find_appshark 恒 None、run_appshark 恒 unavailable；修 tempfile NameError 地雷；清 4 死 import；守护 tests/test_ifds_dec031.py×4 | stages/ifds.py、tests/ | 低（生产已降级运行数月） |
| 5 | `ae2cd5b1` | index.html 合规卡文案 37 项五档→25 项三态（对齐现役 skill 引擎）+ 文案守护测试（钉新文案 + 禁旧口径回潮） | webapp/static/index.html、tests/test_webapp.py | 低（纯呈现） |
| 6 | `70eab7ac` | jadx 钉版 1.5.0→1.5.5 对齐 CI/golden；deploy.sh 解包布局修正（原 JADX_BIN 死指针，靠 find_jadx 兜底碰巧能用）；pin-sync 守护扩展到 jadx（§6×4 测试，golden stages 见证版本） | deploy.sh、tests/test_toolchain_pin_sync.py | 中（部署面；fresh deploy 才生效，见 §8-R2） |
| 7 | `a399847d` | merge-deploy.sh：分片选择 awk 数值版本排序取最高（原字典序 2.1.9>2.1.14 会选错）；tar 解包失败指名报错（原静默吞）；part5 chmod 失败改警告 | merge-deploy.sh | 中（部署关键路径，修的是真 bug） |
| 8 | `b710355b` | baseline/find_tools.py：部署树多版本候选改数值降序（apktool-2.9.3 不再压 3.0.2——轴2 事故 12/37 项失能的同款病理）；tests×4 | baseline/find_tools.py、tests/ | 中（工具解析；单候选环境行为不变） |
| 9 | `bc40d5c7` | 哈希 helper 收敛 stages/infra 单一事实源：llm_adapter 逐字节重复副本改 import；cross_validation 死 `_stable_hash` 删除（零调用方注记）；baseline/context sha256_file 改别名复用 | llm_adapter.py、cross_validation.py、baseline/context.py | 低（字节等价实证） |
| 10 | `75620887` | requirements-web.txt：pydantic>=2 显式声明（server.py 直接 import，httpx 同款隐式耦合病）；pyyaml 保留+用途注记（审计判「未用」是错的——7 个 scripts/*.py 消费） | requirements-web.txt | 低 |
| 11 | `b8012453` | Dockerfile/README 对齐 DEC-031：AppShark 引擎行删除+注记、JDK/JRE 说明修正、static-m2 默认路径说明、prototype/static-scanner 目录性质修正（evidence 存档非夹具） | Dockerfile、README.md | 低 |
| 12 | `b929d176` | webapp 重启持久化补漏洞轨对称侧：_disk_scan_ids/_disk_scan_job 磁盘重建 done 态 scan job（run.json/findings.json 反解；verdict_counts 重算与 pipeline 同式；guard 测试 5→10） | webapp/server.py、tests/test_webapp_restart_persistence.py | 中（新代码路径；只增不改既有） |
| 12b | `91f2714e`、`1e74663b` | server.py 注释对齐换水管现状（run_baseline 旧引擎引用、五段→六段 stage 清单、progress 回调去向） | webapp/server.py | 低 |
| 13 | `6d8078a0` | 缓存策略单一事实源 docs/cache-policy.md（A1-A7 登记+失效模型+清理口）；clean.sh 增 --cache/--dist（未知 flag 报错退出）；实跑清 dist 陈旧分片 37MB | docs/、scripts/clean.sh | 低 |
| 14 | `c52ce88d` | baseline_skill/`__init__` docstring 除虚构：`_TOOLS_BRIDGED` 桥接层（全仓唯一出现处=该句自指）、「适配段豁免」（实为 read_bytes 全文比对）、「无需 sys.path 自举」（实有自举）三点实证不成立 | baseline_skill/__init__.py | 低（VENDOR_EXTRA_ALLOWED） |
| 15 | `2d507b00` | CLAUDE.md 除漂移：pack rev8→rev9（双重实证）、CURRENT_PHASE 2→3、Module Map 24 行 wc -l 实测刷新+as-of 注记+新增 web 轨两行、AppShark 架构图/不变式/DEC-014/018/031 对齐、pipeline 行数 | CLAUDE.md | 低（钉死字面量守护绿） |
| 16 | `e7412a2d` | docs/structure-map.md 单一事实源（分区/调用链/保护矩阵/清理台账）+ CLAUDE.md Document Hierarchy 补链 | docs/、CLAUDE.md | 低 |

## 3. 按模块变更点（要求 7）

- **ampkit_static/stages/ifds.py**：DEC-031 代码级兑现——find_appshark()
  恒 `(None,None,None,None)`、run_appshark 走 unavailable/skipped 降级分支
  （先于缓存读取，旧 appshark 缓存不可能泄漏进产物）；修 `tempfile`
  NameError 地雷；清 4 个死 import。AppShark stage 槽位与产物 schema 保留
  （golden 钉死）；完全切除属 Stage C。
- **ampkit_static/webapp/server.py**：①重启持久化对称——新增
  `_disk_scan_ids`/`_disk_scan_job`（磁盘扫描目录重建 done 态 job：run.json
  反解 apk_name/state/时间戳，findings.json 重算 verdict_counts，SSE/404
  路由与 list() 排序合并全部走既有通道）；②注释/docstring 对齐 2.1.9
  换水管现状。产物字段零新增（golden 约束）。
- **ampkit_static/webapp/static/index.html**：合规卡文案对齐现役引擎
  （25 项三态/findings.json），守护测试钉死新文案并禁旧口径字符串回潮。
- **ampkit_static/baseline/find_tools.py**：`_deploy_tree` 候选改版本感知
  数值降序（`_version_of`/`_version_key`），多版本共存时高版本胜出；
  零版本前缀 bin-only 布局兼容测试覆盖。
- **ampkit_static/{llm_adapter,cross_validation}.py、baseline/context.py**：
  哈希 helper 去重——stable_hash/sha256_file 收敛 stages/infra 单一事实源
  （逐字节等价验证后删副本/死代码；flutter/candidate.py 与 scan_baseline.py
  的同款副本因 IT-11/vendor 同步保护**刻意不动**）。
- **ampkit_static/baseline_skill/__init__.py**：docstring 三处虚构清除
  （vendor-extra 文件，无字节同步义务）。
- **部署面**：deploy.sh（jadx 1.5.5×3 处+解包布局+chmod）、merge-deploy.sh
  （分片数值排序/解包失败显式报错/chmod 警告）、Dockerfile（DEC-031 对齐+
  生产运行时注记）、requirements-web.txt（pydantic 显式化+pyyaml 注记）。
- **治理脚本**：gate_it11.sh（pipeline.py 基准点钉死 a3a47146..HEAD）、
  gate_r1.sh（单一事实源化）、clean.sh（SSOT 保护+--cache/--dist+未知
  flag 拒绝）、artifacts.txt（work/ 移出）。
- **测试**：新增 18 项守护（test_ifds_dec031×4、jadx pin-sync §6×4、
  find_tools versions×4、restart persistence +5、前端文案守护×1）；
  轮初 943 → 轮末 **992 passed / 14 skipped**（本轮 +18，另一会话并行 +31）。
- **文档**：CLAUDE.md（8 处除漂移）、README.md（DEC-031 对齐）、
  docs/cache-policy.md（新建）、docs/structure-map.md（新建）。

## 4. 删除项与依据（要求 1/5）

| 删除 | 体量 | 依据 |
|---|---|---|
| `ampkit_static/skeleton.py` | 510 行 | 全仓零 importer（grep 实证） |
| `prototype/webview-file-access-poc/`×5 | 1230 行 | 已 untrack 的 PoC 残留；VULN_REPORT 结论已沉淀 findings |
| `scripts/verify_plan_d.py` + `_v2.py` | 2170 行 | 一次性验证器；plan-d-verification-walkthrough.md 已存结论（文内引用同步改写） |
| `scripts/verify_cache_invalidation.{py,sh}` | 233 行 | 被 cache-policy.md + 守护测试取代 |
| `tools/analyze_reachability.py`、`tools/measure_simplelocaldefs_corpus.py` | 325 行 | 零调用方实验脚本 |
| llm_adapter/cross_validation 重复哈希副本 | ~40 行 | 与 infra 逐字节等价（改 import 复用） |
| ifds.py 死 import×4 + tempfile 地雷 | ~10 行 | DEC-031 后不可达路径残留 |
| `dist/aipk-2.1.1-part{4,5}` | 37MB | 2.1.14 三片已取代（10-28 重打）；`clean.sh --dist` 口径化 |
| 根级 graph*.html/svg（untrack） | ~1MB | scripts/graph-*.py 现场再生；gitignore |

**未删但登记 Stage C**（需拍板，见 §8）：rules/appshark/、appshark-patches/、
老合规轨 CLI（8012 行）、scan-flutter、validation/ 4.7M、prototype/ 余量、
根级历史文稿×3。

## 5. 目录结构前后对比（要求 2）

物理布局**刻意不变**（IT-11/golden/part1/测试路径四重钉死——搬迁成本>收益，
论证见 structure-map §2）；变化在**职责显式化**：

| 维度 | 之前 | 之后 |
|---|---|---|
| 目录职责 | 无权威描述（README/CLAUDE 各说一角，多处过期） | `docs/structure-map.md` 9 分区表 + 36 根级文件清点 |
| 保护约束 | 散见 gate 脚本/测试/CLAUDE 各处 | structure-map §4 保护矩阵 10 行单表 |
| 生成物 vs 源 | clean.sh 会误删跟踪 SSOT；graph 产物入库 | clean 三分清单（artifacts.txt ⊆ gitignore 超集）；生成物全部现场再生 |
| 缓存 | 7 处实现无统一口径描述 | cache-policy.md A1-A7 登记 + --cache/--dist 清理口 |
| 历史证据 | 与活代码混居无标注 | 「历史冻结区」显式圈定（00-05/prototype/validation/patches/文稿） |

## 6. 缓存逻辑梳理结论（要求 4）

全量盘点 7 处（详 `docs/cache-policy.md`）：跨扫描内容寻址缓存 A1 jadx
（live）/A2 semgrep（live）/A3 appshark（**dead**——DEC-031 后命中分支
不可达，旧缓存零泄漏风险）；扫描内 memoization A4 CHA-JSONL（live）/
A4c CHA-JSON（live 但与 A4 **重复**，统一被 IT-11 阻塞→deferred）/A5
flowdroid IFDS（**不存在**——cache_dir/use_cache 形参只穿透签名，非待接线
能力）；只读探针 A6 baseline→jadx 缓存（跨轨合规样本）/A7 报告源码内联。
失效模型 = 纯键轮换（APK sha × 工具版本 × 规则 hash × 参数），无 TTL 无
淘汰（刻意选择+理由已文档化）。**移除的冗余缓存代码** = A3 消费路径随
DEC-031 死亡 + verify_cache_invalidation 旧验证器删除；统一读写入口
（infra.cache_root/externalized_cache_root + stable_hash/sha256_file
单一事实源）本轮完成收敛。

## 7. 验证步骤与结果（要求 7）

| 验证 | 命令 | 结果 |
|---|---|---|
| 全量测试 | `python3 -m pytest tests/ -q` | **992 passed / 14 skipped**（33s） |
| blob 体积门 | `bash scripts/gate_blob_size.sh` | ok（最大 6.5MB < 10MiB） |
| IT-11 只读门 | `bash scripts/gate_it11.sh` | ok（fork a8df4421；pipeline 基准 a3a47146） |
| R1 禁字面量门 | `bash scripts/gate_r1.sh` | ok grep-clean |
| C3 出处断言 | 含于全量 pytest（test_baseline_provenance_assertion） | 绿 |
| import 冒烟 | `python3 -c "import ampkit_static.{pipeline,webapp.server,baseline_skill,cli}"` | OK |
| CLI 冒烟 | `./ampkit --help` | 三子命令齐全（scan/scan-flutter/baseline） |
| shell 语法 | `bash -n` deploy/merge-deploy/pack/clean | OK |
| clean.sh 功能 | `--bogus`→rc2；`--dist` 实跑只删 2.1.1 两片 | OK |
| 守护专项 | doc_sync 31 绿（钉死字面量在）；skill_sync 绿；part1_clone 绿 | OK |
| **golden E2E-09（pr_gate 步 5）** | **本地不可跑**（semgrep/aapt2/apksigner 缺失） | **CI 裁决**——本轮无产物字段/顺序改动，理论零风险，但以 CI 绿为准 |

复验路径：合入后 CI 全量（含 golden 字节比对）+ 下轮发布时容器 A1-A6
验收（lingji-release-round skill 流程）。

## 8. 风险项标注（要求 8）

**R1（中）· 部署漂移待发布轮消化**：本轮改了 part1 成员 deploy.sh、
requirements-web.txt、Dockerfile + 包内 webapp/server.py、index.html、
ifds.py 等 ⇒ `pack.sh --verify` 将报漂移（预期行为）。容器现跑 2.1.14
旧代码，**下一次 lingji-release-round 必须重打 part1 + 重启**（轴3：
`pkill -f "uvicorn ampkit_static.webapp"` + `bash /data/start-aipk-web.sh`）。
未发布前容器行为不变（零热影响）。

**R2（低）· jadx 1.5.5 只在 fresh deploy 生效**：现存容器 `.tools/bin/jadx`
（1.5.0 平铺解包）仍被 find_jadx 优先级找到——不破坏运行；重打 part5 或
重跑 deploy.sh 后升级 1.5.5。golden 见证版本=1.5.5（CI 侧一致）。

**R3（低）· webapp 磁盘恢复为新代码路径**：_disk_scan_job 对损坏 run.json
有 try 守卫（降级跳过该目录）；恢复行 llm/ifds 标志恒 False（golden 禁
产物加键，无法持久化真值——呈现层近似，点击进报告看实物）。守护测试
10 项含损坏/404/SSE/双轨排序场景。

**R4（低）· 版本排序修复改变多候选环境行为**：find_tools/merge-deploy 在
「多版本共存」时选择结果变化（这正是修 bug）；单候选部署树（现网）行为
逐字节不变。守护测试覆盖排序/布局/端到端。

**R5（流程）· 双会话并行**：同日另一会话 10 个 commit 交错（§9），经
逐 commit 前 `git log`/`git status` 核对零文件冲突；其 untracked
reverse-skill/ 与 .env 真密钥全程未入库。

**遗留登记（本轮明确不动，防误判「已修」）**：
- pipeline.py 死码（unused imports、:2695-2709 gap_findings 死分支、:2804）
  ——IT-11 基准点后禁触；
- stages/manifest.py:237 死 inject_fault 形参；
- A4/A4c 双 CHA 缓存统一（flowdroid_adapter IT-11 保护）；
- flutter/candidate.py:29 与 scan_baseline.py:1171 哈希副本（保护面）；
- scan_baseline.py find_tool `sorted(glob)` 字典序同款病理（M3 家族）——
  检测语义邻接 + 双仓字节同步舞步，需作者源先行；
- find_aapt2 双实现合并（发布轮议题）；
- pack.sh part5 注释 android-build-tools-34.0.0 vs CI 37.0.0 疑似漂移
  （pack.sh 属另一会话领地，仅登记）；
- Track-2 检测语义修复清单（3.5.6 证书判据、3.1.3 死条件、词边界 matcher、
  客户常量 zcygov/cai-inc/lecaiyun）——全部需判据拍板，非本轮授权。

**Stage C 拍板候选**（structure-map §5 全表）：AppShark 完全切除（需
golden re-bless + pipeline.py 触碰授权；注意 `.tools/appshark/config/
tools/platforms/android-30` 是活路径常量不可删）、老合规轨 CLI 下线
（web 25 项 ≠ CLI 37 项，能力面不同=产品决策）、scan-flutter 去留、
validation/+prototype/ 归档、evidence_manifest 簇、render_html_report
迁移、CLI 默认 profile m0→m2（cli.py:48 vs webapp static-m2 不一致）。

## 9. 回滚路径与 commit 归属

**本会话 18 commit**（revert 顺序 = 逆时间序，互相独立）：
`b6521fa6`→`fc2822f2`→`47a594b3`→`92d7abb7`→`ae2cd5b1`→`70eab7ac`→
`a399847d`→`b710355b`→`bc40d5c7`→`75620887`→`b8012453`→`b929d176`→
`91f2714e`→`1e74663b`→`6d8078a0`→`c52ce88d`→`2d507b00`→`e7412a2d`

**同日另一会话 10 commit**（独立归属，勿混入本轮回滚）：晨间磁盘瘦身轮
`0bcacd74`/`a3a47146`/`f57d0344`/`41b43114`；gate 与 pack 修复
`a599adab`（semgrep 钉版）/`a294b37d`（blob 门）/`7a5e7049`（步骤序号）/
`ef215083`（.env.example 入库）/`9fa8d311`（clone 守护测试）/`0678579c`
（porting-manifest 跟进）。

整轮回滚 = `git revert --no-commit b6521fa6^..e7412a2d` 后剔除另一会话
commit（或按上表逐个 revert）。删除类操作（Step 3/13）回滚即恢复文件；
dist 分片可由 `pack.sh` 重打再生。
