# AMPKIT 工具与 LLM 定位及静态数据流编排

**Status**: Implemented baseline  
**Date**: 2026-08-03

## 1. 结论

新主线把“确定事实”交给可重放工具，把“开放语义判断”交给可选 LLM：

- 只有机器引擎产出的 source→sink witness 能成为 `static_taint_path`；
- 14 个必须污点分析的 taxonomy 项全部运行 FlowDroid，不再以 Semgrep 命中作门控；
- 报告必须给出 source、sink、逐节点传播路径的 JADX 文件/方法/行/语句定位；
- LLM 只复核已经构造好的有限证据包，不扫描整包制造 finding，不改 verdict/confidence；
- 工具未完成与完整运行但无路径严格分开，不能把 `0 path` 自动解释为安全。

这里的“扫全”指：已声明的 14 个 taint-required 场景配置 14/14、每次均被调度，
并如实报告完成/无路径/失败；不承诺对 native、反射、动态加载或未知业务 source
达到理论 100% 召回。

## 2. 工具盘点与职责

| 组件 | 本质输入 | 本质输出 | 关键依赖 | 新职责 | 禁止替代 |
|---|---|---|---|---|---|
| aapt2 | APK | Manifest XML tree、组件/权限/intent-filter facts | Android Build Tools | 暴露面和配置事实 | 不推断 Java 数据流 |
| JADX | APK/DEX | Java-like 源码树、反编译诊断 | JADX 1.5.5 | 规则扫描与报告定位的统一源码坐标 | 反编译成功不等于所有类完整 |
| Semgrep | JADX 源码 + 96 条规则 | source/sink/guard/config 锚点 | Semgrep 1.171.0 | 候选、精确锚点、规则覆盖；方法声明 source 的确定性发现 | 不用 source/sink 共现冒充 reachability；不作深扫 allow-list |
| FlowDroid | APK + platform JAR + 版本化 sources/sinks | Jimple source→sink paths、求解完成诊断 | JDK、Android platforms、FlowDroid 2.9.0 | 14 类 taint 场景的 primary reachability owner | 不用 LLM 补写路径或 signature |
| AppShark | APK + AppShark rules | 已支持规则的 paths、运行诊断 | JDK、patched AppShark | B01/B02/C01 secondary corroboration | 未配置规则不阻塞 FlowDroid |
| source mapper | FlowDroid path nodes + JADX tree | 每节点 file/method/line/statement/precision | 本项目确定性解析 | `$` 内部类、重载、调用 API 与字面量消歧 | 正则猜行不能标 `statement` 精度 |
| Judge/guard evaluator | 路径、Manifest、coverage、正式 guard obligations | verdict、confidence、guard status | 版本化 policy | 唯一结论所有者 | 通用 guard pattern 不得证明防护有效 |
| LLM reviewer（可选） | 有界 evidence bundle + 锚点/路径源码 | semantic review、矛盾点、补充复核建议 | 显式 `--llm`、API | 路径语义和复杂 guard 的辅助阅读 | 不进入 UNION；不创建路径；不改结论；不验证自身输出 |

## 3. 新编排

```text
APK
 ├─ aapt2 ──→ Manifest/暴露面事实
 ├─ JADX ──→ 源码树
 │            └─ Semgrep ──→ source/sink/guard 锚点
 │                              └─ 方法声明锚点 ──→ 可追溯 app source signature
 ├─ scenario-pack ──→ 14 类版本化 source/sink 模型
 ├─ FlowDroid（14 类全部调度）──→ path / analyzed_no_path / inconclusive
 └─ AppShark（已支持规则）──→ secondary path
                 │
                 └─ 按 source+sink 双端路由
                    └─ JADX 语句映射
                       └─ 嵌套 path 规范化 + 工具 UNION
                          ├─ Judge + 正式 guard evaluator
                          ├─ 可选单次 LLM 旁注复核
                          └─ evidence chain + JSON/HTML/Markdown report
```

关键变化：

1. selector 对 taint-required 场景默认 `candidate_gate=false`，Semgrep 没命中也运行；
2. 一个 FlowDroid 进程使用所有选中场景的 source/sink 并集，结果按 source 和 sink
   双端匹配回各场景，避免共享 `startActivity`、`rawQuery`、`File` sink 串场；
3. 只有锚在应用方法声明行的 Semgrep source 才可转成应用方法 signature，方法体内
   普通 API source 不会把整个 enclosing method 过度污点化；
4. 同一链的后缀路径折叠到最长 witness，保留 `corroborating_engines`，避免一条漏洞
   因多个嵌套 source 或多引擎重复计数；
5. 通用 guard 只允许 `not_seen` / `seen_not_proven`，只有正式 evaluator 满足全部
   proof obligations 才能给 `proven` 并 suppress；
6. 原 LLM first pass、Gap pass、cross-validation 三段收敛为一次 reviewer，输出挂到
   工具 finding 的 `llm_semantic_reviews`，不参加聚合和定级。

## 4. 数据流覆盖模型

必须有机器 witness 的 14 项：

- B01/B02/B03/B05：DeepLink、Intent redirect、隐式 Intent 泄露、parseUri 注入；
- C01/C02/C03/C04：Provider selection/projection/sortOrder SQL 注入与路径穿越；
- H01-H06：命令、反射、反序列化、XXE、Zip Slip、非 Provider SQL 注入。

它们映射到 13 个 scenario（C02/C03 共用 provider-sql scenario），均在
`scenario-pack.json` 中包含 `analysis.requirement=taint_required` 及非空 source/sink。
H06 使用独立 `android.injection-sql`，避免与普通 code-security pattern 混用。

## 5. 结论和报告契约

对数据流漏洞，报告字段至少包括：

| 字段 | 要求 |
|---|---|
| `source.method_signature` | 实际或版本化 source API signature |
| `source.display` | JADX 文件、包含方法、行号、语句和 `statement/method/unmapped` 精度 |
| `sink.method_signature` | 实际危险 API signature，不能写成调用它的应用方法 |
| `sink.display` | JADX sink 调用语句定位及精度 |
| `taint_path_mapped[]` | 按传播顺序记录每个节点的 Jimple statement 与 JADX 定位 |
| `analysis_state.reachability` | `path_confirmed/analyzed_no_path/not_analyzed/inconclusive` |
| `guard` | policy、status、proof obligations；通用 pattern 不算证明 |
| `remediation` | 针对 sink/guard 的可执行修复建议和复测要求 |

准入原则：

- 完整 path + 无有效 guard：可进入可整改结论；
- 完整 path + 正式 guard 证明有效：`suppressed`；
- source/sink candidate + 完整 0 path：保留诊断，不声称漏洞路径存在；
- timeout/OOM/solver/反编译缺口：`inconclusive`，不得输出安全负结论；
- LLM 支持或反对：只作为旁注，以上结论不变。

## 6. 验收与剩余边界

机器验收项：

- `configured_taint_engine_gaps() == []`；
- Semgrep 配置 96 条规则、0 validation error；
- selector 无 candidate 时仍选择 taint 场景；
- shared sink 必须同时匹配 source 与 sink；
- inner class、overload、同 API 多字面量能映射到正确语句；
- LLM worker 失败不影响工具结果，LLM-origin evidence 不可自验证；
- 漏洞/安全真值 APK 分别验证 actionable 与 suppressed/无 actionable；
- 完整单元测试和输出契约回归通过。

仍需如实暴露的边界：FlowDroid 生命周期/库模型、反射与 native、动态代码加载、
强混淆/壳、JADX 无法恢复的语义，以及未建模的业务 source/sanitizer。扩展方式应是
补模型、规则和真值夹具，不是让 LLM 在缺证据时补写路径。
