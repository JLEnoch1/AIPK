# Spec-019 — 全量静态验证记录

**Date**: 2026-07-29  
**Profile**: `static-m2@2.0.0`  
**Scope**: `specs/00-master-pipeline.md` Step 20

> **Historical-result clarification (DEC-027)**：下文的 70/70 和“100%”
> 只代表当时 detection catalog 的 `hit/not_seen` resolution，不证明 70 项
> 达到各自要求的证据强度。新 coverage contract 已识别 14 个
> taint-required 项，其中 11 个尚无可执行 sink/deep 配置；因此这份历史记录
> 不能作为当前 evidence coverage 全通过的证明。

## 结论

Spec-019 的六项完成条件全部通过。验证全程为静态分析，没有使用
Frida、ADB、模拟器或真机。可复验的总结果位于
`evidence/e2e/spec-019-full-20260729/summary.json`。

## 两个实测 APK

| APK | SHA-256 | 状态 | 70 项矩阵 | Findings |
|---|---|---|---|---:|
| 业务 APK | `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63` | COMPLETED | 54 hit / 16 not_seen | 33 |
| BeautyBox 5.1.5 | `39161ffa49cb22d334e8899a2727467de7cee94af74c953fcd9a1746f22dbcac` | COMPLETED | 32 hit / 38 not_seen | 16 |

两个矩阵均为 70/70 resolved，且 `configured_detector_gaps=[]`。每条
finding 均包含 `location`、`evidence_type`、`confidence`、`verdict` 和
`evidence_chain`。`confirmed` 数量为 0，静态 verdict 上限为 `proven`。

## 召回与误报

- 冻结人工真值由 M0 四条 gate path 与 M1 五个 intent-redirect 夹具组成。
- 9/9 真值路径被召回，召回率 100%，通过 ≥90% 门槛。
- 对两个实测 APK 的 49 条 finding 做分层 20% 抽样：10 条样本中 2 条误报，
  样本误报率 20%，通过 ≤20% 门槛。
- taxonomy 目录 resolution 从改造前 20/70 提升至 70/70；按 DEC-027
  重新审计后，该数字不代表 detector execution 或 evidence coverage。

人工标签、代码理由和抽样方法见
`evidence/e2e/spec-019-full-20260729/manual-audit.json`。

## 回归

| Gate | 结果 | 证据 |
|---|---|---|
| Unit | 21/21 PASS | `python3 -m pytest -q` |
| M0 | PASS，gate recall 100% | `evidence/e2e/static-slice-static-m0-20260729T142905+0800/summary.json` |
| M1 | PASS，5/5 fixtures | `evidence/ir-acceptance/intent-redirect-static-m1-20260729T143440+0800/summary.json` |
| M2 | PASS，两个 APK 均 70/70 | 两个 `detection-matrix.json` |
| Contract smoke | PASS | `tmp/spec019-final-smoke` |

## 已修复的验证缺口

1. 新增 70 项 `detection-matrix.json`，支持逐项 `hit` / `not_seen` /
   `inconclusive`，工具失败时禁止伪造负结论。
2. 修复 FlowDroid 相对路径导致 SourcesAndSinks 文件找不到的问题。
3. 按 sink 方法子签名把共享 FlowDroid 路径路由到正确 scenario。
4. 把 Semgrep 大型 M2 扫描上限从 120 秒调整为 600 秒；零匹配现在是完整
   negative result，不再误判为工具失败。
5. heuristic taint finding 改为同文件 source/sink 配对，并排除同文件 guard，
   不再跨 SDK/包任意拼接证据。
6. M2 使用五级静态 verdict；M0/M1 保持冻结 legacy verdict，回归契约不漂移。

## LLM 限制

验证环境未配置 Anthropic/OpenAI API 凭据，因此两次扫描的 LLM finding 均为
0，LLM 专项 20% 抽样为 `NOT_APPLICABLE`。为避免把缺少凭据伪装成 LLM 验证，
本次明确记录该限制，并对全部静态 finding population 做了 20.41% 分层人工
抽样。LLM adapter、gap 和 cross-validation 的启用验证需在提供 API 凭据后
另行执行，不影响本次纯静态 detector/taint/回归门禁结论。
