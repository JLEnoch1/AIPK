# 引入 Agent 如何解决扫描器误报的问题---客户端渗透测试

注：这篇文章核心讲清两件事。Agent 设计解决了哪两个问题，如何解决的。

### 1. 引入

#### 1.1 问题描述

第一，Agent 如何降低传统静态扫描器“规则命中即漏洞”的误报问题。

第二，引入 Agent 做客户端自动化渗透后，如何避免全自动 Agent 失控。

```text
传统扫描器最大的问题不是扫不到，而是太容易把“命中规则”当成“发现漏洞”。例如扫描到 exported Activity、DeepLink、WebView.loadUrl，很多系统会直接生成一条“DeepLink 跳转 WebView 风险”。但这里至少缺三类证据：外部参数是否可控，参数是否真的进入 loadUrl，进入之前是否被 allowlist 或 sanitizer 拦截。
```

这就是误报产生的地方。

扫描器看到的是点：入口、API、权限、sink、配置项。漏洞成立需要的是链：入口是否能被外部触发，外部参数是否可控，参数是否真的走到 sink，中间有没有权限校验、allowlist、sanitizer。

如果把一个点直接当成一条链，报告就会很容易膨胀。如果再引入 Agent，让 Agent 自己拿工具自由探索、自由下结论，问题只是从“扫描器误报”变成“Agent 黑盒误判”。

所以这里要解决的不是“扫描器要不要更聪明”，而是扫描器、Agent、执行器、证据和裁判之间，边界怎么切。

#### 1.2 先说结论

核心设计是：以图谱为中心构建 `Blackboard -> Scheduler -> Worker -> Blackboard` 闭环。

这套机制同时解决两个问题：

```text
Scanner 只产 Fact，不产漏洞结论；Agent 负责补证推演；Judge 负责证据准入。解决了静态扫描器误报多。
Agent 只生成结构化 Intent，不直接执行工具；Worker 执行；Evidence 留痕；Judge 归因，解决了全自动 Agent 不可控。
```

后面的结构也按这个顺序展开：先讲误报为什么产生，再讲 Agent 在这里应该补什么，最后讲为什么工程实现要收敛成统一调度模型。

### 2. 从误报到证据链

#### 2.1 扫描器只产 Fact

误报的根因是“证据不够，但结论先出来了”。

所以 AMPKIT 的第一个落地规则是：**扫描器不输出漏洞，只输出 Fact。**

比如扫到 exported Activity，就记录入口 Fact。

再比如扫到 WebView.loadUrl，也只记录为 sink Fact。

这些 Fact 进入攻击面图谱，但图谱也不判漏洞。图谱只做一件事：把“入口、参数、调用链、sink、运行时证据”组织成候选路径。

这一步的变化很关键。以前是 scanner rule 命中以后直接变成 finding，现在只是变成 candidate path。candidate path 的含义不是“这里有漏洞”，而是“这里有一条值得补证的路径”。

这样误报先被挡在第一层：规则命中不能直接进报告。

#### 2.2 Agent 补证，不判漏洞

有了 candidate path 以后，才轮到 Agent。

Agent 的任务不是说“这是漏洞”，而是看这条路径还缺哪些证据，然后生成补证计划。它必须输出结构化 Intent。

比如 `DeepLink -> WebView.loadUrl` 这条路径，Agent 真正要问的不是“是不是漏洞”，而是：

```text
这个 DeepLink 能不能被外部触发？
外部传入的 marker 能不能在 source 处观测到？
marker 有没有进入 WebView.loadUrl？
进入之前有没有被 allowlist 或 sanitizer 拦截？
如果没有触发，是路径不可达，还是环境失败？
```

这些问题才是 Agent 的价值。它把“扫描结果”拆成一组可以验证的证据缺口，而不是直接替安全工程师写漏洞结论。

#### 2.3 Agent 只提交 Intent

但这里马上会出现第二个问题：如果 Agent 能自由调用工具，它就会变成另一个不可控的自动化黑盒。

所以 Agent 不能直接拿工具自由探索。它只能提交 Intent，真正执行由 Worker 完成。Worker 可以是 JADX slicer、adb runner、Frida observer、logcat collector、fuzzer，但 Worker 的输入必须来自 Intent，输出必须写回 Evidence Store。

```text
Agent Reason -> Intent
Scheduler -> Work Item
Worker -> Evidence
Judge -> Finding / False Positive / Inconclusive
```

也就是说，Agent 可以思考，但不能绕过证据链直接行动。它可以提出“我要验证这个参数能不能进入 loadUrl”，但不能自己拿工具跑完以后直接写报告。

这样第二个问题也被拆开了：Agent 负责推演，Worker 负责执行，Evidence 负责留痕，Judge 负责归因。

#### 2.4 Judge 做报告准入

最后才是 Judge。

Judge 是整个系统压误报的关键。它不是看“有没有扫到规则”，而是看证据是否闭环。

| 问题 | 可接受证据 | 判定 |
| --- | --- | --- |
| 参数外部可控吗 | adb 传入 marker，运行时 source 处可观测到 marker | source_confirmed |
| 参数进入 WebView.loadUrl 吗 | Frida/logcat 捕获 loadUrl 参数包含 marker | sink_confirmed |
| allowlist 生效吗 | marker 被拒绝、替换为固定域名、出现 allowlist reject 分支 | false_positive |
| 只是路径未触发吗 | Activity 启动成功，但 hook 未命中，且切片显示需要额外业务分支 | path_not_triggered |
| 是环境失败吗 | App 未启动、账号态失效、设备异常、Frida attach 失败 | retry_due_to_environment |
| 能判漏洞不存在吗 | source 可控，但到 sink 前存在确定的权限校验、allowlist、sanitizer，且动态证据命中防护分支 | false_positive |
| 什么时候不能下结论 | 静态路径存在，但动态未命中，且无法证明防护存在 | inconclusive |

因此报告里不会再出现“扫到 loadUrl，所以存在漏洞”这种结论。报告只能写 Judge 准入后的结果。

到这里，逻辑上已经完成了一条链：Scanner 发现 Fact，Graph 组织路径，Agent 提出补证动作，Worker 执行并留下 Evidence，Judge 决定能不能进报告。

### 3. 从证据链到工程实现

#### 3.1 先看顺序链路

如果只从一次验证流程看，AMPKIT 的架构可以写成这样：

```text
APK
-> Scanner 提取 Fact
-> Graph 构建候选攻击面
-> Ranker 选择高价值 candidate path
-> Agent 基于路径生成验证 Intent
-> Worker 执行切片 / adb / Frida / fuzzing
-> Evidence Store 保存运行证据
-> Judge 做证据裁判
-> Report 只输出 confirmed / false_positive / inconclusive
```

这条链路能解释清楚一件事：每一层都只做自己该做的事。Scanner 不抢 Judge 的工作，Agent 不抢 Worker 的工作，Report 不绕过 Evidence。

但如果直接把这条链路写成固定流程，工程上很快会变重。

因为真实验证不是一次从头走到尾。一次 Judge 结果可能反向影响图谱，一次环境失败可能影响后续所有动态验证，一个 confirmed finding 也可能提升相似路径优先级，一个 inconclusive 也可能留下新的证据缺口。

所以架构不能只是一条顺序流水线。它需要能反向更新、能保留环境记忆、能动态调度下一个动作。

#### 3.2 对外解释模型

但这里还有一个容易混在一起的问题：文章里怎么解释系统，和代码里怎么实现系统，不应该是同一套结构。

如果不拆开，设计很容易又绕回“场景套路径、路径套漏洞、漏洞套 PoC”的复杂嵌套。

所以这里还要再拆一层：解释模型归解释模型，实现模型归实现模型。

我现在的最新判断是：**对外用解释模型，对内用实现模型。**

解释模型是给人看的，用来讲清系统为什么能降低误报、为什么 Agent 不失控。它可以长得像一条证据链：

```text
场景 Scenario
-> 候选路径 Candidate Path
-> 漏洞假设 Hypothesis
-> 验证动作 Intent
-> 运行证据 Evidence
-> Judge 结论
```

比如 `DeepLink -> WebView.loadUrl` 就是一个场景。这个场景下可能有多条候选路径，每条路径都有不同 source、router、sink 和防护点。Agent 不在全局 APK 里自由探索，而是在某个场景、某条候选路径里生成验证 Intent。这样人能理解：系统是在围绕一个安全场景做证据闭环。

#### 3.3 对内实现模型

但真正实现时，不应该把代码写成多层嵌套：

```text
for scenario:
  for path:
    for hypothesis:
      run poc
```

这个结构后期一定会变重。因为场景、路径、假设不是稳定的一次性输入，它们会被证据不断改写。如果实现模型被场景层级绑死，调度会越来越难改。

最终实现模型收敛为：

```text
Blackboard -> Scheduler -> Worker -> Blackboard
```

所有动作都抽象成 Work Item：

| Work Item | 作用 |
| --- | --- |
| scan_asset | 扫描 APK，写入 Fact |
| build_graph | 基于 Fact 构建攻击面图谱 |
| rank_paths | 对候选路径排序 |
| reason_hypothesis | Agent 生成漏洞假设 |
| request_slice | 请求代码切片和语义分析 |
| generate_poc | 生成最小验证 PoC |
| execute_poc | 执行 adb / Frida / fuzzing |
| attribute_result | 解释失败或命中原因 |
| judge_hypothesis | 输出 confirmed / false_positive / inconclusive |
| generate_report | 生成最终报告 |

实现上只有一个循环：

```text
while task_not_done:
    state = blackboard.read()
    work_item = scheduler.select_next(state)
    result = worker_pool.execute(work_item)
    blackboard.apply(result)
```

这里的关键点是：**场景、路径、漏洞假设都只是 Work Item 的 scope，不是系统的控制流。**

也就是说，对外讲的时候，可以用“场景 -> 路径 -> 证据 -> 结论”解释系统怎么压误报；对内实现的时候，不能让场景层级绑死调度，而是让所有动作都通过 Blackboard 更新状态。
黑板---worker---doorman

最后可以把完整闭环放到一张图里：

```text
【输入/状态】
  Blackboard (当前全局状态/图谱)
       │
       ▼ [Scheduler 调度]
【统一 Work Item】
  Scenario ──> Candidate Path ──> Hypothesis ──> Intent ──> Evidence ──> Judge
  (场景)         (候选路径)          (漏洞假设)     (意图)      (留痕证据)    (裁判)
                                     ▲             ▲           │           │
                                     │             │           │           │
                                  [Scanner]     [Agent]     [Worker]       │
                                  发现Fact      补证推演     留痕执行       │
                                                                           ▼
                                                                  [反向更新/记忆保留]
                                                                  blackboard.apply()

Scanner 产生 Fact，Agent 根据 Fact 产生 Intent，由 Worker 执行 Agent 的意图，进行留痕（Evidence），Judge 结果反向更新、可以保留环境记忆、可以动态调度下一个动作的统一 Work Item 系统。
```

```
Scenario ──> Candidate Path ──> Hypothesis ──> Intent ──> Evidence ──> Judge
Blackboard -> Scheduler -> Worker -> Blackboard loop1
Blackboard ->	 Work Item Scheduler			 l
Facts / Graph 	（Scheduler-> Worker ）
Evidence / Memory Select Next    Execute 
loop1流程化表达
	保存当前所有状态：Facts / Graph / Evidence / Hypotheses / Intents / JudgeResults / Reports
	读取 Blackboard，选择下一件最值得做的 Work Item
  执行 Work Item，写回 Observation / Evidence / Decision
  判断是否继续、重试、切换场景、输出报告或结束
loop2流程化表达
场景、路径、Worker、Judge loop 2 （工程化表达）
Observe → Select → Act → Update → Stop/Continue loop2(抽象化表达)
选择一个场景，根据图谱的路径，根据漏洞和ai语义分析假设漏洞,agent发送intent，worker执行，judge判断。注意这里不是线性表达，而是漏洞假设到judge，根据中间反馈写入黑板动态调整下一步行为，即中间行为没有一个固定顺序，例如agent执行intent之后还需要进一步补证，也可能受到登陆态，参数错误等，需要动态调整intent内容，也可能是confirmed之后回写图谱，都是行为之后需要看黑板决定下一步做什么。即
Blackboard ->	 Work Item Scheduler。所以仍然是，Blackboard 状态变化后，Scheduler 重新选择下一个最值得执行的 work item。这些都被抽象为work item。哟西，哟西。
Blackboard ->	 Work Item Scheduler
				scope		扫描--场景---路径--排 Top-K path--AI 推理---切片---POC--动态--结果归因---judge---报告
证据驱动闭环和动态调度统一 Work Item。解决传统扫描器和AI渗透机器人不受控问题。实现输出报告可审计。
规则匹配 受到混淆，
observation-simulatate-act-feedback
Scanner 产生 Fact，Agent 根据 Fact 产生 Intent，由 Worker 执行 Agent 的意图，进行留痕（Evidence），Judge 结果反向更新、可以保留环境记忆、可以动态调度下一个动作的统一 Work Item 系统。
```



### 4. 结论

这样做的结果是，系统既能用“场景 -> 路径 -> 证据 -> 结论”向外解释，又能在工程实现上保持统一调度。Judge 的结果也能自然反哺 Blackboard：confirmed 会提高相似路径优先级；false_positive 会降低同类 guarded path 的置信度；环境失败会写入 environment memory，而不是错误地否定漏洞；inconclusive 会留下证据缺口，等待后续 Work Item 补证。

引入 Agent 的价值，不是让它替代安全工程师直接“判漏洞”，而是让它在候选路径上自动提出补证动作，减少人工从大量扫描结果里逐条分析的成本。控制 Agent 的方式，也不是限制它不能思考，而是限制它不能绕过证据链直接行动、直接下结论。
