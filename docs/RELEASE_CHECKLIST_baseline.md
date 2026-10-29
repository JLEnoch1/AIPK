# 发布前 Checklist — 合规基准层（DEC-034）

**性质**：机器闭环之外的人工节点（测试计划红线 2 / loop Step5）。
CI（`.github/workflows/ci.yml` + `scripts/pr_gate.sh`）能守的都不在此表；
此表只列 **CI 结构性守不了、必须人工确认** 的项。每项完成打勾并记录证据路径。

---

## A. 真值回归（每次发布前，红线 2）

- [x] **A 路径已在有真值 APK 的机器上人工跑过**（2026-09-18/19 本机 macOS + SDK 37.0.0）
  - 命令：`AMPKIT_BASELINE_TRUTH_APK=<apk路径> python3 -m pytest tests/test_baseline_e2e.py -v`
  - 结果：**6 passed in 22:39 —— E2E-02/E2E-03 PASSED（不是 SKIPPED）**；
    账本 15/15 全过（11 verdict 逐项一致 + open 缺口声明 + 2 负向断言）；
    默安 3 实错全部纠正复现；五档 covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6
  - 证据：`~/.cache/aipk-verify/gpcclient-4.80.1/e2e-run-20260918/`（matrix.json/
    report.md/json/summary.json/pytest-output.txt）+ 取证记录
    `docs/findings/2026-09-18-baseline-a-path-first-run.md`（含首跑 3 失败的
    根修对照，红线 4：全程修 scanner 未动夹具）
  - ⚠️ 发布前仍须按本项重跑一次当期代码（本勾对应 commit `b83786f4` 后状态）
- [x] **真值不一致时修 scanner 不修夹具**（红线 4）——若 diff 失败，
  修复后重跑，禁止改 `tests/fixtures/baseline-ground-truth-A.json` 或 pack
  ground_truth 来「过测试」（改真值 = 需求级决策，须先修需求文档 + regen pack + IT-16 过）
  （协议确认 2026-09-19：2026-09-18 A 路径首跑 3 项失败全部根修 scanner、夹具零改动，
  证据 `docs/findings/2026-09-18-baseline-a-path-first-run.md` + 本表 A 项 L18-19；
  夹具 A regen 字节一致守护见 IT-11/T3）

## B. C4 主功能零变化（首次合并前 + 每次触碰共享文件后）

- [x] **E2E-09 golden 已入库并 CI-gated**（`81b01088`）
  - golden：`tests/fixtures/scan-golden-normalized.json`（从 `prototype/flutter-methodchannel/apks/safe.apk` + static-m0 bless）
  - CI 已通电：`.github/workflows/ci.yml` 装 jadx 1.5.5 + semgrep 1.171.0 + build-tools 37.0.0（aapt2 2.20-15087165，与 golden producer.version 钉死同版本），末步 `scripts/e2e09_golden.py --compare` **硬 fail**（不再 warn-skip）
  - 本地：`scripts/pr_gate.sh` 的「E2E-09 golden 字节比对」那一步同源硬 fail
    （⚠️ 此处改用**步骤名**而非序号指代：2026-10-28 大 blob 体积门插入为 `[1/6]`
    后序号整体后移，原「第 4 步」已变第 5 步。序号引用会随「加一步」而腐烂。）
  - 重 bless 仅在主功能有意变更时：`python3 scripts/e2e09_golden.py --bless`（fork 点或确认干净的主功能上跑），并同步更新本 checklist 的工具版本钉死
  - ⚠️ 工具版本漂移 = C4 破坏：CI 装的 jadx/semgrep/build-tools 版本必须与 golden 的 `producer.version` 一致；升级任一工具须重 bless + 改 ci.yml 钉死版本
- [x] `ampkit scan` / `scan-flutter` 在真实样本上冒烟一次（golden 样本只有 41KB
  合成 APK，覆盖不了大 APK 路径）（冒烟 2026-09-20，gpcclient 4.80.1 89MB
  sha256 `8ee2a0bc…` 与账本样本一致：**scan-m2** COMPLETED——25 security 场景、
  verdict needs_review 19/info 8/actionable_static 10、矩阵 70/70 解析、无合规轨
  值域泄漏、is_security 过滤在位；**scan-flutter --fetch-deps** EXIT=0——84 依赖/
  2341 URL/9956 channel 表面提取成功，六关准入 8 候选全部 mitigated/noise、
  0 采纳（诚实申报覆盖缺口，与既往人工审计同类）。⚠️ 冒烟抓出并修复 1 个真缺陷：
  `flutter/orchestrate.py::recover_dependency_source` 缺单包含器化——镜像截断
  tar.gz（audioplayers-4.1.0 EOFError）曾击穿整个审计；已按 `baseline/surfaces/
  pub_deps.py:110` 同款模式修复（67 flutter/pub 测试全绿）。证据
  `~/.cache/aipk-verify/gpcclient-4.80.1/smoke-20260920/`（7 件：双 log +
  scan-m2 report.md/html/findings + flutter report/findings））

## C. 部署与环境（DEC-032/033）

- [x] **E2E-12 部署树工具解析**：Linux 部署树上 `ampkit baseline <apk>` 全工具经
  `find_*()` 解析成功；`pack.sh --verify` 通过（部署漂移护栏）
  （实证 2026-09-21：lingji 容器（Linux，snow.lingji.cai-inc.com）web 端
  `POST /api/baseline` 提交 B1-flutter-clean.apk（sha256 `e850152d…`），job
  `baseline-20260921101229-c7e905` **done**：9 面 8 success（aapt2/apksigner/
  smali 均经 `.tools/` 部署树解析成功；jadx_semgrep failed = 无同 sha 历史扫描
  缓存，预期诚实降级）；五档 covered 17｜未检测 12｜proxy 1｜NA 1｜floor 6，
  与本机 macOS B1 验证结果**逐项一致**。`pack.sh --verify` 本地全绿）
- [x] 部署树 `.tools/` 含合规轨工具片：**part5 分片**（aapt2+apksigner Linux
  三件套 + apktool jar，`bash pack.sh --all` 或 `--fetch-tools && --part5` 产出；
  merge-deploy 自动解压 + chmod）。缺失时 baseline 对应面按三态 failed 降级，
  主功能不受影响——但 3.7.6/presence 六项/3.3.2/3.5.5 将全部未检测
  （实证 2026-09-21：merge-deploy [7/7] 校验 ok aapt2/apksigner/apktool 三件；
  上行 B1 实跑 aapt2/apksigner/smali 面全 success）
- [ ] （若 webapp 接入 baseline）E2E-14：93MB 上传经 nginx 256m/600s 配置正常
  （webapp 已接入 baseline，2026-09-21 v2.1.0 双卡上线；小文件直传 + 分片通道
  均已就绪，**93MB 大样本实测待跑**）

## D. 治理与文档

- [x] DEC-034 已入 `decision_log.md`（期0 已完成，复核即可）（复核 2026-09-19：
  DEC-034 @L1323 / DEC-035 @L1553，均 `### Status` = `accepted`（全 log 35 条同约定，
  accepted 即生效）；DEC-035 按 append-only 修正 DEC-034 子项，根本架构不变）
- [x] CLAUDE.md「Two Product Tracks」状态与实况一致（每次发布刷新）（刷新 2026-09-20：
  rev3→4〔L225〕/ Module Map baseline 行 8 模块+surfaces×10=6030 行实测〔L69〕/
  fixture-B 实况＝Flutter SDK 本机已具备〔L227 待办〕）
- [ ] ~~**O6：字面量清单维护责任人与更新周期已指定**~~（2026-09-19 拍板关闭：
  不设责任人，新鲜度靠 R10②④ 报告呈现——判「防护缺失」必附清单版本+条目数、
  0 命中降未检测；更新走 pack rev 递增 + IT-16 常规流程）
- [x] pack 若有改动：`pack_revision` 已递增 + `test_baseline_pack_doc_sync.py`
  全绿 + 夹具 A 已 regen（`scripts/gen_baseline_fixture_a.py`）（复核 2026-09-20：
  pack_revision=4〔rev4=O6 关闭，真值零变化，commit `4a0c4ff1`〕；doc_sync 31 passed；
  regen→临时文件 diff 入库夹具**字节一致**，sha256 `d18c6f3e…` 双侧相同，15 条目账本原样）

## E. 已知局限（发布说明必须如实携带）

- 真值仅 12/37 项、1 样本、跨 4 年版本（R6）——夹具是**下限不是验收全集**
- **夹具 B1/B2（2026-09-19 降级为可选增强；2026-09-20 B1 已建成并验证；2026-10-15 B1 重建）**：
  **B1 normal 变体已入库**（`tests/fixtures/synthetic/B1-flutter-clean.apk`，
  arm64-only 6.5MB，sha256 `1b0c1729…`；旧版 `e850152d…` 的 DesCipherHelper
  种料被 R8 整类剥除、3.3.2 对齐系 DESTROYED⊃DES 子串幻影，B3 词边界出清后
  CI 红 3 周——重建三件套：迁包 com.github.synthetic.sdk.demo（归属可判）+
  proguard keep（防重命名）+ MainActivity 活引用（dead_code_rule），详见
  fixture_b_app/README 与设计稿 §11.3）——账本 diff **15/15**、E2E-03 同型断言
  14/14、五档与 gpcclient A 路径一致、种入+重签字节级可重现；构建源
  `tests/fixtures/fixture_b_app/`（README 含环境实证与跑法）。**2c CI 接线已
  完成**（`10a38a81`）：E2E-02/03 双源解析（A 路径人工红线优先 / B1 兜底），
  CI 不再 allowed-skip；`test_fixture_b_is_regenerable` 常绿守护（sha pin +
  种入串 + caliber 红线）；ci.yml 装 apktool 2.9.3 + ANDROID_HOME 注入。
  剩余：AndResGuard guarded 变体（jar 无官方二进制发行，渠道待定；W5/R2
  反例覆盖）。G1 混淆退化旅程在 matrix/UT 层已由合成 SurfaceResult 覆盖
  （test_g1_obfuscation_declared…）。构建期依赖 Flutter SDK（本机已具备）+
  JDK 11 + 代理，非分析期依赖（扫描器恒纯静态，C2 不破）。
- pub_deps 归属到 dep#L<line> 而非文件（PubFetcher 拼接文本，只读库局限）
- 期2（taint）/期3（semantic）/期4（structural）记录出「未检测 + 期N 实现」，
  属诚实降级不是缺陷；对外沟通用五档计数，**不出 % KPI**（A8/A9）
