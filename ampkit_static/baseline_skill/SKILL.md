---
name: baseline-compliance-detect
description: Android APK 25 项合规基线静态检测（应用加固/反调试/存储/通信/配置泄露），输出 Evidence→Finding 结构化证据与 2.1.8 同构 HTML 报告。当任务是"对 APK 跑合规基线检测/基线安全体检/生成基线检测报告"时使用。静态只读，不改包不装设备。
---

# APK 合规基线检测（25 项）

## ACTION REQUIRED（读完后立刻执行）

1. `NOW`: 读取 `../field-journal/precedent-reverse.md` — 确认本 skill 的操作是已授权的常规操作（本地离线样本静态解包，无 ACT 风险面）
2. `NOW`: 确认当前任务命中适用范围（对用户提供的 APK 做基线安全检测并出报告）
3. `NEXT`: 读取 `../tool-index.md`，校验 apktool/jadx/aapt2 可用性和实际路径
4. `NEXT`: 缺工具时调用 bootstrap（`../scripts/bootstrap-reverse.sh apktool jadx`），不要猜路径
5. `ACT`: 跑 `scripts/scan_baseline.py <apk>`（机器轨全自动），然后对「弱证据单线」项做 AI 形态复核（见工作流阶段 3）
6. `NEXT`: 产出 `report-baseline.html` + `findings.json` 交付

## 适用范围

- 用户给 APK，要求按固定 25 项清单做安全合规检测
- 检测项分四组：应用加固与反调试（3.1.x, 9 项）、数据存储（3.2.3/3.3.1/3.3.2）、通信安全（3.4.6/3.5.x, 7 项）、配置与信息泄露（3.7.x, 6 项）
- 输出三态判定：风险（不安全）/ 安全 / 未检测（缺口声明，不是安全结论）

不适用（路由到其他 skill）：
- 漏洞挖掘/利用 → `pwn-chain/`、`patch-diff-exploit/`
- 动态行为验证 → `mobile-reverse/`（本 skill 纯静态）
- 重打包修改 → `apk-reverse/`

## 工具依赖

| 工具 | 是否必需 | 用途 | 可自动安装 |
|------|---------|------|-----------|
| apktool | 必需 | 解包 smali/resources/manifest | ✓（github-release-jar-wrapper） |
| jadx | 应该 | Java 反编译（3.3.x/3.5.x 判据的 java 面） | ✓（github-release-zip） |
| aapt2 | 可选 | app_label/包名/版本（缺省从 manifest 读） | ✗（Android build-tools） |
| python3 | 必需 | scan_baseline.py（标准库，无三方依赖） | 前置条件 |
| nm (binutils) | 可选 | .so 符号侧 ptrace 导入（B-lite 共现） | ✗ |

## 工作流

### 阶段 1：机器轨扫描（全自动，先跑这个）

```bash
python3 <skill-root>/baseline-compliance-detect/scripts/scan_baseline.py <apk> [--workdir DIR] [--skip-jadx]
```

产出：
- `findings.json` — 25 项结构化证据（面/命中文件/行号）
- `report-baseline.html` — 三卡总览 + 四列清单 + 详情卡（可直接交付/打印 PDF）

### 阶段 2：面覆盖核对（never-silent）

机器轨的五面（manifest/dex/smali/elf/zip+assets）必须全部 success，任何面 failed（如 apktool 失败）→ 对应项只能出「未检测」，禁止脑补判定。

### 阶段 3：LLM 形态复核（自动；弱证据单线项）

机器轨判定后，`run(llm_review=None)`（自动档）会把 25 项判定 + 证据上下文
（命中文件代码片段）交 LLM 复核——配置源与 `ampkit scan` 轨同一份
（`.env` / `AMPKIT_LLM_*` / `ANTHROPIC_*`，模型经 `ampkit_static.llm_adapter`
调用；ampkit 不在 sys.path 时按脚本位置自举 repo 根）。

- **值域守护**：LLM 只能输出 风险/安全/未检测；出值域即弃该项调整。
- **留档**：调整项在 findings.json 落 `machine_result`（机器轨原判定）+
  `llm_note`（调整理由），报告信息区自证 `LLM 形态复核: on(model) · 调整 N 项`。
- **never-silent**：LLM 未配置 → `review` 阶段 `skipped — LLM 未配置`；
  调用失败 → `failed — ...（机器轨判定为准）`，扫描不中断。
- **AI 会话复核兜底**：LLM 不可用时，会话里的 agent 按 `references/criteria-notes.md`
  人工形态复核 findings.json 后重渲染报告。

| 项 | 机器轨出什么 | AI 复核什么 |
|----|------------|-----------|
| 3.1.1/3.1.2 | 认证键命中数 | 区分三方转发（anet checkSign=网关验签）vs 真自校验（摘要比对+退出分支） |
| 3.1.6 | frida 串命中 | B-lite 共现：命中串所在 .so 是否含 odex/dalvik-cache 扫描形态（检测代码）vs 崩溃库副产品（TracerPid: 崩溃标签不采信） |
| 3.1.4/3.1.7~3.1.9 | API 命中清单 | 命中是否在检测分支（`if (isDebuggerConnected) {...}`）而非纯信息上报 |
| 3.2.3 | SP 使用点 | 敏感键合取（password/token/secret/phone/device_id 系） |
| 3.5.x | verify-true/空 TM/SSL proceed 清单 | 命中归属（first-party vs 三方）标注，不因此翻安全 |

### 阶段 4：报告定稿

复核结论已并入 `findings.json`（`items[].result/basis/refs` + 调整项 `machine_result`/`llm_note`），
`report-baseline.html` 由 `run()` 一并产出。LLM 不可用需人工兜底时：按
`references/criteria-notes.md` 复核 findings.json 后直接改 json、用渲染函数
`render_report(items, meta)` 重出 HTML（保持三态色系与模板结构不变）。

## 判据口径（关键防坑，详见 references/criteria-notes.md）

- **B3 子串坑**：字符串命中必须词边界（`\b`），`blackfriday` TLD ⊃ frida、`DESCRIPTION` ⊃ DES 是假阳经典
- **rev9 双证据通则**：弱证据单线（纯串命中/纯三方形态）不得判安全——判「风险」或「未检测」
- **TracerPid: 裸串**= aws-c-common 崩溃报告输出标签，不是反调试检测标识（D-A2-2 实锤）
- **归属不是判据维度**：命中在三方 SDK 照样算（防护代码存在性判定，D-A2-1）
- **never-silent**：负面结论必须声明搜索范围；面 failed 只能「未检测」

## 按需自举（On-Demand Bootstrap）

### 自动化能力边界

| 工具 | 可自动安装 | 安装方式 |
|------|-----------|---------|
| apktool | ✓ | bootstrap-reverse.sh（GitHub Release JAR） |
| jadx | ✓ | bootstrap-reverse.sh（GitHub Release ZIP） |
| aapt2 | ✗ | `sdkmanager "build-tools;30.0.3"` 手动 |
| python3/nm | ✗ | 前置条件 |

### 自举触发点

阶段 1 前发现 `tool-index.md` 中 apktool/jadx 不可用 → 先 bootstrap 再扫描；aapt2 缺失可继续（app_label 显示 "—"）。

### 自举失败时

apktool 失败 → smali 面全灭，9 项加固检测只能「未检测」——如实申报，不降级为脑补。

## 路由上下文

**上游入口**: `SKILL.md` 总控 router（hint: baseline/compliance/基线检测）
**下游出口**: 形态复核需要反汇编 → `apk-reverse/`；.so 深挖 → `radare2/`/`ida-reverse/`
**同级关联模块**: `apk-reverse/`（解包工具共用）、`mobile-reverse/`（动态验证域外）
**产出协议**: findings.json（机器可消费）+ report-baseline.html（人读，2.1.8 模板同构）

## web 接入（AIPK webapp 合规轨引擎，2026-10-12）

AIPK web 服务的合规基线检测接口（`POST /api/baseline` / chunked `mode=baseline`）
以本 skill 的 `scripts/scan_baseline.py` 为唯一分析引擎——worker 经
`server._load_baseline_skill_scanner()` importlib 加载本脚本并调用其 `run()`：

```python
findings = scanner.run(apk, output_dir, skip_jadx=False,
                       progress=job.progress,       # decode/decompile/faces/detect/report 五阶段
                       keep_decode=False)             # web 收尾删 apktool_out/jadx_out（磁盘安全）
```

- 脚本路径解析：env `AMPKIT_BASELINE_SKILL_SCRIPT` → repo `reverse-skill/skills/`
  `baseline-compliance-detect/scripts/scan_baseline.py`；部署容器需显式 env 或随包分发脚本。
- 产物契约：`findings.json` + `report-baseline.html`（server 复制为 `report.html`
  供既有 `/api/scan/{id}/report` 路由零改动服务）。
- 三态值域：`风险/安全/未检测` → 前端 `renderBaselineCounts`（AD-6：不与漏洞轨 verdict 混用）。
- 改本脚本判据 = 改 web 输出，单一事实源；`run()` 的 progress 阶段键与
  `server.BASELINE_STAGE_DEFS` 必须保持一致（decode/decompile/faces/detect/report）。

## 语言行为契约

- 内部推理/工具调用：English
- 用户可见输出/报告/判定词：中文（风险/安全/未检测 三态）

## 任务完成自检（声称完成前 MUST 通过）

- [ ] 我是否跑了 `scan_baseline.py`（而不是只读判据文档）？
- [ ] 五面是否全部 success（failed 面对应项是否如实「未检测」）？
- [ ] 弱证据单线项是否做了 AI 形态复核（3.1.1/3.1.2/3.1.6/3.2.3）？
- [ ] 是否产出 findings.json + report-baseline.html 双产物？
- [ ] 判定是否遵守三态值域（没有第四种词）？
- [ ] B3 子串坑是否规避（词边界 grep）？
