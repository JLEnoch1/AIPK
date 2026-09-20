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
  - ⚠️ 发布前仍须按本项重跑一次当期代码（本勾对应 commit `098535f3` 后状态）
- [ ] **真值不一致时修 scanner 不修夹具**（红线 4）——若 diff 失败，
  修复后重跑，禁止改 `tests/fixtures/baseline-ground-truth-A.json` 或 pack
  ground_truth 来「过测试」（改真值 = 需求级决策，须先修需求文档 + regen pack + IT-16 过）

## B. C4 主功能零变化（首次合并前 + 每次触碰共享文件后）

- [ ] **E2E-09 golden 已在部署树生成并入库**
  - 命令：`python3 scripts/e2e09_golden.py --bless`（fork 点或确认干净的主功能上跑）
  - 产物：`tests/fixtures/scan-golden-normalized.json` 入库
  - 之后每次 PR：`--compare` 字节级一致（归一化清单 = E2E-09 L5，入库即规范）
- [ ] `ampkit scan` / `scan-flutter` 在真实样本上冒烟一次（golden 样本只有 41KB
  合成 APK，覆盖不了大 APK 路径）

## C. 部署与环境（DEC-032/033）

- [ ] **E2E-12 部署树工具解析**：Linux 部署树上 `ampkit baseline <apk>` 全工具经
  `find_*()` 解析成功；`pack.sh --verify` 通过（部署漂移护栏）
- [ ] 部署树 `.tools/` 含合规轨工具片：**part5 分片**（aapt2+apksigner Linux
  三件套 + apktool jar，`bash pack.sh --all` 或 `--fetch-tools && --part5` 产出；
  merge-deploy 自动解压 + chmod）。缺失时 baseline 对应面按三态 failed 降级，
  主功能不受影响——但 3.7.6/presence 六项/3.3.2/3.5.5 将全部未检测
- [ ] （若 webapp 接入 baseline）E2E-14：93MB 上传经 nginx 256m/600s 配置正常

## D. 治理与文档

- [ ] DEC-034 已入 `decision_log.md`（期0 已完成，复核即可）
- [ ] CLAUDE.md「Two Product Tracks」状态与实况一致（每次发布刷新）
- [ ] ~~**O6：字面量清单维护责任人与更新周期已指定**~~（2026-09-19 拍板关闭：
  不设责任人，新鲜度靠 R10②④ 报告呈现——判「防护缺失」必附清单版本+条目数、
  0 命中降未检测；更新走 pack rev 递增 + IT-16 常规流程）
- [ ] pack 若有改动：`pack_revision` 已递增 + `test_baseline_pack_doc_sync.py`
  全绿 + 夹具 A 已 regen（`scripts/gen_baseline_fixture_a.py`）

## E. 已知局限（发布说明必须如实携带）

- 真值仅 12/37 项、1 样本、跨 4 年版本（R6）——夹具是**下限不是验收全集**
- **夹具 B1/B2（2026-09-19 降级为可选增强）**：构建合成 Flutter APK 需要
  Flutter SDK + AndResGuard 机器——这是**夹具构建期**依赖，不是分析期依赖
  （扫描器恒纯静态，C2 不破）。G1 混淆退化旅程在 matrix/UT 层已由合成
  SurfaceResult 覆盖（test_g1_obfuscation_declared…），B2 缺位的真实代价 =
  E2E 层少一个实样本复证 + W5/R2 的 CI 常绿覆盖（AndResGuard 步骤）缺位。
  有 SDK 机器时跑 `tests/fixtures/build_synthetic_apk.sh --flutter` 即补
- pub_deps 归属到 dep#L<line> 而非文件（PubFetcher 拼接文本，只读库局限）
- 期2（taint）/期3（semantic）/期4（structural）记录出「未检测 + 期N 实现」，
  属诚实降级不是缺陷；对外沟通用五档计数，**不出 % KPI**（A8/A9）
