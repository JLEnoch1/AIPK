# 2.1.8 测试计划：合规基线报告模板简化（呈现轮）

**文档身份**：测试计划（写码前冻结；红则调试-修复循环；放宽=需求变更需重拍板）
**依据**：2026-10-10 用户拍板（报告模板修改四决策：两轨都改 / 依据机械合成 / 三卡+注记 / 只留「报告信息」）· 2.1.7 模板轮先例（`docs/test-plan-2.1.7-report-template.md`，本车是其续篇）
**状态**：已冻结（2026-10-10）；**v6 增量写回**（同日，GREY 人工核验报告迭代结论回写机械轨，见 §6）

> **范围铁律**：本车 = **纯呈现轮**。ReportModel/report.json/matrix.json/sarif 的数据不裁剪（21 契约字段、vulnerabilities、degradations、witness 全保留在机器格式）；只有 MD/HTML 渲染裁剪。verdict / pack / 账本 / 真值零变化（W2R 判词层零漂移）。pack 零触碰。

---

## 0. 变更定义

| 项 | 内容 | 落点 | 依据 |
|---|---|---|---|
| **报告总览重排** | 「本次核验 37 项基准（分母恒 37）形成 安全 x 项，不安全 y 项。」+ 三卡（检测项总数 37 / 安全 x / 不安全 y）+ 注记行（其余 z 项未判定——未检测是缺口声明，不代表安全；仍需人工 N 项）+ 三段分布条 + 检测对象面板（APK sha256 / 应用 / 基准包 / 工具链）。**去除**：基准覆盖范围·七个检测域、取证面与工具（逐面三态）、退化条件命中、章节② 漏洞条目 | report.py `_to_markdown` + report_html.py `_overview` | 用户拍板决策 ③ |
| **检测项清单四列** | 列 = 序号 \| 检测项 \| 检测结果 \| 依据（去除档位列、原因/缺口列；检测项列前移） | report.py + report_html.py `_item_list` | 用户引文清单形态 |
| **依据列机械合成** | `_basis_line(item)`：hits→`{kind} @ {location}`（+N 处命中）；仅 clues→`线索：…`；reason→reason 文本；fallback uncovered_note→判定依据→"—"。表格截断 ~80 字符（完整文本在详情卡，行内链接跳转——非静默截断） | report.py（契约外呈现字段，同 2.1.7 危险等级先例，零 pack 变化） | 用户拍板决策 ② |
| **详情卡瘦身** | 卡 = kicker（编号·检测项）+ 名称 + 检测结果徽章 + 危险等级 + 证据 + 修复建议。**去除**：档位/判定依据/polarity/结论方向/风险等级(pack) meta 行、描述与影响节、method_variant。证据节保留：证据引用/未检测原因/已搜清单/归属标注/命中退化/absence_witness 内联；**去除**取证面（三态）行 | report.py `_render_item_block` + report_html.py `_item_card` | 用户引文卡形态 |
| **章节裁剪** | 删 章节② 漏洞清单、附录A 逐面三态、附录B 退化声明、附录C 负面结论搜索范围；只留「报告信息」traceability 四行（APK SHA-256/基准包/代码版本/工具链）。**never-silent 落点迁移**：退化→逐项证据节「命中退化」行；witness→逐项证据节内联 JSON | 两渲染器 | 用户拍板决策 ④；§6.3/验收门 2 的机器侧载体仍在 matrix.json/report.json |
| **应用字段（新数据）** | aapt2 parse_badging +`version_name`/`app_label`；MatrixResult +app_identity（additive 键进 matrix.json）；header 增「应用」= `{label} {version}` or "—"（面 failed 诚实缺省） | aapt2_nsc.py + matrix.py + report.py | 用户引文总览「应用 浙里报测试 3.0.3（GREY）」 |
| **schema v1.2** | baseline-report/v1.1→v1.2（row +依据、header +应用/cover_summary；行字段形状变化如实申报） | report.py | 2.1.7 先例 |
| **HTML 筛选器** | tier-filter→result-filter（data-tier→data-result）；搜索框保留 | report_html.py | 档位列移除后语义对齐 |
| **GREY 人工核验报告** | reverse-skill/work/grey-31x-guard-detect/report/ 三文件同形态改造（json +应用/依据；restructure_v2.py 确定性手术脚本；md/html 再生成） | reverse-skill work（非 AIPK git） | 用户拍板决策 ① |

### 恒等式（W1 锚）

x = count(result=安全)，y = count(result=风险)，z = 37−x−y（未检测/无法确定/不适用）；x+y+z=37；x/y 与行级 result 计数一致（三卡数字必须是行级聚合，非独立数据源）。

## 1. 真值锚（双向红线）

| 样本 | 断言 | 说明 |
|---|---|---|
| 微夹具（run_baseline 全链） | 37 卡/37 行/恒等式成立/四产物可解析 | 结构不变量 |
| 微夹具 report.json | 21 契约字段 + 依据 + vulnerabilities/degradations/witness_appendix 仍在 | **数据不裁剪**红线：呈现裁剪 ≠ 数据裁剪 |
| E2E-09 golden | 字节一致（漏洞轨零变化） | 主功能轨隔离 |
| 重放 | 两次 run_baseline 产物字节一致 | AD-10/验收门 4 |
| GREY 人工报告 | 安全 6｜不安全 19｜未判定 12；脚本重跑幂等 | 人工轨对齐 |

## 2. 守护测试（先写先跑，红绿基线存档）

> 载体：`tests/test_baseline_report_template.py` 重写（2.1.7 的 W1~W7 同文件换代）。微夹具模块级 fixture 跑全链一次（同 2.1.7 形态）。

| ID | 用例 | 断言 | 修复前预期 |
|---|---|---|---|
| **W1** | `test_w1_overview_three_cards_and_identity` | md/html 总览含「本次核验 37 项基准（分母恒 37）形成 安全 x 项，不安全 y 项」；三卡（检测项总数/安全/不安全）；z 注记行；x+y+z=37 且 x/y 与 report.json 行级 result 计数一致 | **红**（现状五档计数） |
| **W2** | `test_w2_overview_removed_panels_absent` | `基准覆盖范围`/`取证面与工具`/`退化条件命中`/`章节② 漏洞条目` 不在 md/html | **红**（现状全在） |
| **W3** | `test_w3_item_list_four_columns` | 表头恰 `序号\|检测项\|检测结果\|依据`，37 数据行；`档位`/`原因/缺口` 列无；每行依据非空（"—" 兜底也算非空） | **红** |
| **W4** | `test_w4_item_card_shape` | 每卡含 危险等级 + 证据 + 修复建议（节序 证据→修复建议）；无 `描述与影响`/meta 行 `档位：`/`polarity`/`判定依据：` | **红** |
| **W5** | `test_w5_sections_only_report_info` | md 无 `② 漏洞清单`/`附录A`/`附录B`/`附录C`；「报告信息」保留（含 sha/基准包/代码版本/工具链四要素）；逐项证据节含 `命中退化`（G3 微夹具必命中）与 witness 内联 | **红** |
| **W6** | `test_w6_report_json_data_not_trimmed` | report.json：21 契约字段（UT-14a 清单）+ `依据` 键 + vulnerabilities/degradations/witness_appendix/surface_states 全在 | **绿**（数据侧不动——防实现顺手裁数据） |
| **W7** | `test_w7_app_identity_field` | BADGING golden 扩 version_name/app_label；aapt2 面 failed → header 应用="—"；matrix.json 含 app_identity | **红**（键不存在） |
| **W8** | `test_w8_regression_anchors` | 无 CVSS、无动态段（2.1.7 W2/W3 锚沿用）、工具链版本-only、无绝对路径（/opt/homebrew、/Users/）、重放字节一致（引 test_rerun_is_byte_identical 既有断言不变绿） | **绿** |

### 红绿基线纪律

- W1~W5/W7 预期红 = 缺陷本体（旧模板）；W6/W8 预期绿 = 防回归锚（若红 = 实现顺手裁了数据/破坏了隔离——**比模板红更严重**）。
- 红基线首跑输出存档进本文档 §2 附录（同 rev9 先例）。

### 红绿基线存档（2026-10-10 首跑，实现前）

- `8 failed / 2 passed in 0.29s`——红 = W1（旧总览无三卡句）/W2（四面板全在）/W3（表头七列）/W4（卡含描述与影响+meta 行）/W5（章节②附录A/B/C 全在）/W6（**schema v1.1≠v1.2，红在 schema 键非数据裁剪**——row 的 依据 键也缺失，实现前结构性不可避免）/W7（header 无 应用、parse_badging 无 app_label 键）/W7b（KeyError app_label）；绿 = W8/W8b（无 CVSS、无动态段、版本-only、无路径泄漏——防回归锚全绿 ✓）。
- 红全部源于旧模板本体或未存在的新键 ✓；数据裁剪方向未被触碰（W6 的 21 字段部分在 schema 断言之后未及执行，实现后转绿时全覆盖）。

## 3. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-1 | 全量 pytest | 0 failed（基线 859 passed；受扰 4 文件同步更新：test_baseline_report.py UT-14a+依据、UT-14e 改 report.json 断言；test_baseline_surface_aapt2.py golden 扩键；test_baseline_integration.py counts 段解析改新总览节） |
| IT-2 | pr_gate | 全 5 段绿；E2E-09 字节一致 |
| IT-3 | 冒烟 | `build_model` 可导入；schema_version = baseline-report/v1.2 |
| IT-4 | GREY 人工报告 | restructure_v2.py 重跑幂等；x/y/z 计数与 json rows 一致 |

## 4. 执行协议（顺序）

1. 本文档冻结
2. W1~W8 写码前先跑 → 红基线存档
3. 落码依赖序：aapt2_nsc → matrix → report.py → report_html.py
4. 受扰既有测试同步更新
5. IT-1/IT-2/IT-3
6. GREY 人工报告三文件（json → 脚本 → md/html → 幂等）
7. CLAUDE.md 回填 + feat commit（不混入工作树既有未提交改动）

## 5. 范围外（申报）

- 发布轮：上线 = 2.1.8 换号（「part1 字节变化必换号」纪律），与已落码未发布的 rev9 窄读车同车发布，走 lingji-release-round 流程；W2R 白名单 {3.1.4,3.1.8,3.1.9}（rev9 判词）+ 本模板轮 report 字节变化，用户定时机。
- pack 零变化；账本/A/A2 红线零影响（matrix items verdict 不动，app_identity 为 additive 键）。
- 修复建议 36 项 TODO(期N) 的作者化（pack rev+1）是后续独立车。
- 依据的语义化作者句（人工轨质量）不在本车——机械合成先上，后续如需提质量走 pack 作者化。

---

## 6. v6 增量写回（2026-10-10 同日，GREY 人工核验报告迭代结论 → 机械轨）

GREY 报告在用户手上经 6 轮微调收敛为最终形态，本节把该形态写回产品代码
（`report.py`/`report_html.py`），两轨同构。6 项呈现变更（数据不裁剪红线不变：

| # | v6 形态 | 落点 |
|---|---|---|
| 1 | 封面侧栏：应用名为主行（sha 进 title）、工具链、代码版本——无 基准包/Flutter | `_cover` |
| 2 | 总览句「本次核验检测覆盖 N 项检测项，形成 安全 x 项，不安全 y 项。」——无 z 注记、无 仍需人工 | `_counts_line`/`_overview` |
| 3 | 清单/详情只列 covered 档行（N 重编号）；未检测是缺口声明不入呈现 | `_covered_rows`/`_item_list`/`_details` |
| 4 | 清单列 = 序号\|检测项\|检测结果\|**判定**（判定替换依据列，内容=依据机械合成） | `_item_list`/`_to_markdown` |
| 5 | 报告信息：APK SHA/应用/代码版本/工具链 四行，无基准包、无副句 | `_traceability` |
| 6 | md 头：APK sha/应用/代码版本/工具链 四行（无 pack/Flutter 行） | `_to_markdown` |

**守护测试同步**（W1~W5 改 v6 断言；受扰 4 文件）：
W1 覆盖句恒等式 N=covered 聚合 + z 注记/仍需人工**零残留**；W2 +「检测对象：」
面板残留；W3 表头恰`序号|检测项|检测结果|判定`+ 行数=covered；W4 卡数=covered
且卡 id ∈ covered 集；W5 报告信息无基准包+无副句；UT-14c 块数=covered；
UT-14e covered 行内「命中退化」数据驱动断言；BT-UT-06「代码版本: {ver}」形态；
integration counts 段改 v6 总览句。**全量 863 passed + pr_gate 5/5 + E2E-09
字节一致**；sarif 37 results 恒全量（机器格式不随呈现收窄）。
