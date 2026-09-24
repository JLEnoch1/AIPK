# 2.1.7 测试计划：合规基准报告采用漏洞扫描报告模板（呈现轮）

**文档身份**：测试计划（写码前冻结；红则调试-修复循环；放宽=需求变更需重拍板）
**依据**：用户需求「合规基准报告采用漏洞扫描报告模板」+ 四项拍板（深度 B / 危险等级三态 / 去 CVSS / 证据小节无动态段）+ HTML 全模板对等（AskUserQuestion 2026-09-24）
**状态**：已冻结

---

## 0. 变更定义

| 项 | 内容 |
|---|---|
| 改什么 | `baseline/report.py`（md 逐项明细 finding 块化 + toolchain 版本-only + schema v1.1）+ 新增 `baseline/report_html.py`（全模板对等 HTML）|
| 模板来源 | 漏洞轨 `stages/report.py::_render_finding_block`（md 块结构）+ `scripts/render_html_report.py`（HTML 结构/样式/print CSS）——**只取结构，不复制动态段** |
| 不改 | pack / 真值 / 账本 / `EXPECTED_PACK_REVISION` / matrix.py / detectors.py / surfaces / matrix.json 序列化 / 漏洞轨全部文件 / webapp |
| 深度 B | 37 项逐项明细 = `### 编号 · 名称` finding 块（危险等级 bullet + 描述与影响/证据/修复建议三小节）；37 行矩阵表**保留**为总览；章节②/附录A/B/C 保留 |
| 危险等级三态 | 风险→不安全、安全→安全、无法确定/未检测/不适用→未判定（**呈现别名**，单一映射，无独立数据源，不得反向影响裁决）|
| 去 CVSS | 合规轨无 CVSS 数据，模板的 CVSS 面板/评分小节不引入（防回归锚定 W2）|
| 无动态段 | 漏洞模板证据节的 代码片段/Source→Sink/API 追踪/运行时截图 四小节不进合规轨——期1 无对应数据；合规轨证据 = 取证面三态 + hit 引用 + absence witness（防回归锚定 W3）|
| 顺手修 | AD-10：报告头与逐行 `工具输出摘要` toolchain 由 `{path, version}` 改 `{version}`（matrix.json 的 path+version 序列化不动——E2E diff 输入）|
| 预期变化 | 四格式报告字节变化（预期）；**verdict / 五档计数 / matrix.json 零变化**；part1 字节变化 → 换号 2.1.6→2.1.7 |

## 1. 守护测试（先写先跑，红绿基线存档）

新文件 `tests/test_baseline_report_template.py`（micro_run 夹具复用 test_baseline_report.py 形态）：

| ID | 断言 | 修复前预期 |
|---|---|---|
| W1 | md 恰 37 个 `### 3.` finding 块；每块含 `**危险等级**` 行且值 ∈ {安全, 不安全, 未判定}，与该块 检测结果 满足映射 `_DANGER_BY_RESULT` | **红**（现为 `#### 3.` bullet 明细） |
| W2 | 四产物 + md/html 无 `CVSS` 子串（防回归：锚定「不引入」） | 绿（现状无——保持绿） |
| W3 | md/html 无动态段小节标题（`运行时截图` / `API 追踪` / `Source → Sink` / `代码片段`） | 绿（现状无——保持绿） |
| W4 | `report.json` 逐行 `工具输出摘要["toolchain"]` 各工具值 **无 path 键**（结构断言，环境无关）；md/html 无工具绝对路径 | **红**（现渲染 path） |
| W5 | html 含模板结构锚点：cover（kicker）、`id="overview"`、五档分布条、`id="item-list"`、`id="details"`、`id="traceability"`、档位筛选 select、`window.print`、print CSS media 块 | **红**（现 html 无此结构） |
| W6 | md finding 块结构序：`#### 描述与影响` → `#### 证据` → `#### 修复建议`（37 块每块三小节齐） | **红** |
| W7 | 五档计数行 / 37 行矩阵表 / 附录A/B/C / 章节② 仍在；`md.count("### 3.") == 37` 与矩阵表 37 数据行并存 | 部分红 |

既有断言更新：`test_baseline_report.py:66` `#### 3.` → `### 3.`。其余既有测试（UT-14a 契约字段 / UT-14c 四格式一致 / UT-14d 脱敏 / UT-14e 退化 / BT-UT-06~08 code_version / 重跑字节一致）目标**全绿不动**。

## 2. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-1 | 全量 pytest | 0 failed（812 passed 基线不降） |
| IT-2 | pr_gate.sh | 全 5 段绿（E2E-09 漏洞轨字节一致 = C4 自动验证） |
| IT-3 | B1 夹具活体 | 改前/改后 `ampkit baseline` 各一次：matrix.json **字节一致** + 五档计数一致 + 新报告 37 块渲染正常 |
| E2E-R1 | A/A2 红线 | **不需要重跑**（verdict 零变化，呈现轮） |
| E2E-R2 | W2R 容器对账（发布后） | 预期 diff = **∅**——本车不进 W2R 白名单，任何 verdict 漂移都算失败 |

## 3. 红线

- 漏洞轨 `ampkit scan` 输出字节不动（C4）——本车不触碰 `stages/report.py` / `scripts/render_html_report.py`
- matrix.json 字节不动（E2E-02/03 diff 输入）
- 双章节豁免/severity 门结构不动（§8.3 防沉默错误拍板）
- 危险等级不得成为独立数据源或反向影响裁决（呈现别名纪律）
