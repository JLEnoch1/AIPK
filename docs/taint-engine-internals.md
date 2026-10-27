# AppShark / FlowDroid 污点追踪内部机制拆解

## 一、Soot 管线：污点追踪到底在构建什么

```mermaid
flowchart TD
    APK[APK 文件<br/>DEX + Manifest + Resources] --> S1

    subgraph Soot_Pipeline["Soot 管线（AppShark 和 FlowDroid 共享）"]
        S1["Step 1: DEX → Jimple<br/>━━━━━━━━━━━━━━━━<br/>dex2jimple 反编译<br/>3-address IR (中间表示)<br/>每个方法 → JimpleBody<br/>≈ 3-5min / 89MB APK<br/>━━━━━━━━━━━━━━━━<br/>产物: SootClass → SootMethod → JimpleBody<br/>JimpleBody = UnitGraph (CFG)"]

        S1 --> S2["Step 2: Jimple → Callgraph<br/>━━━━━━━━━━━━━━━━<br/>CHA: Class Hierarchy Analysis<br/>  看声明类型，找所有可能的目标<br/>  过近似，但最快<br/>RTA: Rapid Type Analysis<br/>  看实际实例化的类型<br/>SPARK: Points-to Analysis<br/>  最精确，但 OOM<br/>≈ 1-3min / CHA<br/>━━━━━━━━━━━━━━━━<br/>产物: CallGraph<br/>  Edge: caller_unit → callee_method<br/>  Scene.v().getCallGraph()"]

        S2 --> S3["Step 3: Callgraph → ICFG<br/>━━━━━━━━━━━━━━━━<br/>Interprocedural Control-Flow Graph<br/>双向: 前向(taint) + 后向(alias)<br/>每个调用点 → 所有可能的 callee<br/>每个 return → 所有可能的 caller<br/>━━━━━━━━━━━━━━━━<br/>产物: IInfoflowCFG<br/>  BiDirICFG (前向 + 后向)"]

        S3 --> S4["Step 4: ICFG + Source/Sink → IFDS Solver<br/>━━━━━━━━━━━━━━━━<br/>IFDS = Interprocedural Finite<br/>  Distributive Subset<br/>将 taint 分析建模为图可达性问题<br/>━━━━━━━━━━━━━━━━<br/>Source: getIntent().getData()<br/>  → 生成初始 Abstraction<br/>Sink: loadUrl()/startActivity()<br/>  → 检查 Abstraction 是否到达<br/>━━━━━━━━━━━━━━━━<br/>Abstraction = {accessPath, currentUnit}<br/>  accessPath: 污点变量<br/>  currentUnit: 当前 Jimple 语句<br/>━━━━━━━━━━━━━━━━<br/>传播规则:<br/>  assign: x = y → 污点从 y 传到 x<br/>  invoke: foo(y) → 污点从 y 传到参数<br/>  return: return z → 污点从 z 传到接收者<br/>  field: x.f = y → 污点从 y 传到 x.f"]

        S4 --> S5["Step 5: IFDS 结果 → Taint Path<br/>━━━━━━━━━━━━━━━━<br/>从 sink 反向追踪到 source<br/>沿着 Abstraction 的传播链<br/>提取 PathElement 序列<br/>━━━━━━━━━━━━━━━━<br/>产物: TaintPath = [PathElement]<br/>  每个 PathElement = {<br/>    statement: Jimple 语句<br/>    method: 所在方法签名<br/>    accessPath: 污点变量路径<br/>  }"]
    end

    S5 --> XML["flowdroid_results.xml<br/>━━━━━━━━━━━━━━━━<br/>&lt;Result&gt;<br/>  &lt;Sink Statement=...&gt;<br/>  &lt;Sources&gt;<br/>    &lt;Source Statement=...&gt;<br/>      &lt;TaintPath&gt;<br/>        &lt;PathElement Statement=...&gt;<br/>        &lt;PathElement Statement=...&gt;<br/>      &lt;/TaintPath&gt;<br/>    &lt;/Source&gt;<br/>  &lt;/Sources&gt;<br/>&lt;/Result&gt;"]

    style S1 fill:#e1f5fe
    style S2 fill:#e1f5fe
    style S3 fill:#e1f5fe
    style S4 fill:#ffcdd2
    style S5 fill:#c8e6c9
```

## 二、每一步的耗时分布（89MB APK 估算）

| 步骤 | 构建什么 | 耗时 | 内存 | 可否被复用 |
|------|---------|------|------|-----------|
| **Step 1: DEX→Jimple** | JimpleBody (每个方法的 IR) | 3-5min | 2-4GB | ✅ **AppShark 和 FlowDroid 各做一次** |
| **Step 2: Callgraph** | CallGraph (edge 列表) | 1-3min | 1-2GB | ✅ **AppShark 和 FlowDroid 各做一次** |
| **Step 3: ICFG** | 双向过程间 CFG | <1min | <1GB | ✅ 依赖 Step 2 |
| **Step 4: IFDS Solver** | 污点传播图 | 5-20min | 4-10GB | ❌ **依赖 source/sink 定义** |
| **Step 5: Path 提取** | 反向追踪路径 | 1-3min | <1GB | ❌ 依赖 Step 4 |

**核心发现**：Step 1-3 是**通用的**，不依赖规则；Step 4-5 是**规则驱动的**。

## 三、关键问题：能不能剥离 Step 1-3，让 LLM 替代 Step 4-5？

```mermaid
flowchart TD
    subgraph 当前实现["当前实现：AppShark/FlowDroid 全部自建"]
        APK1[APK] --> J1["Step 1: DEX→Jimple<br/>3-5min"]
        J1 --> C1["Step 2: Callgraph<br/>1-3min"]
        C1 --> I1["Step 3: ICFG<br/><1min"]
        I1 --> F1["Step 4: IFDS Solver<br/>5-20min 🔴"]
        F1 --> P1["Step 5: Taint Path<br/>1-3min"]
    end

    subgraph 可能的优化["优化方案：构建一次，规则+LLM 分析"]
        APK2[APK] --> J2["Step 1: DEX→Jimple<br/>3-5min (仅一次)"]
        J2 --> C2["Step 2: Callgraph<br/>1-3min (仅一次)"]
        C2 --> I2["Step 3: ICFG<br/><1min (仅一次)"]
        I2 --> EXPORT["导出中间产物<br/>━━━━━━━━━━━━━━<br/>1. Jimple 文件<br/>2. Callgraph edges<br/>3. ICFG (调用点→目标方法)<br/>4. Source/Sink 标注"]

        EXPORT --> LLM["LLM 分析<br/>━━━━━━━━━━━━━━<br/>输入: Jimple + Callgraph +<br/>  Source/Sink 定义<br/>输出: 污点路径或判断<br/>━━━━━━━━━━━━━━<br/>LLM 看到的是:<br/>  方法 A 调用 getIntent().getData()<br/>  → [source]<br/>  方法 A 的第 42 行调用 loadUrl($r5)<br/>  → [sink]<br/>  A.foo() 调用 B.bar($r3)<br/>  → [callgraph edge]<br/>  $r5 = $r3.getQueryParameter('url')<br/>  → [propagation]"]

        EXPORT --> IFDS["可选: IFDS Solver<br/>作为 ground truth 验证"]
    end

    style 当前实现 fill:#ffcdd2
    style 可能的优化 fill:#c8e6c9
    style F1 fill:#ffcdd2,stroke:#d32f2f,stroke-width:2px
```

## 四、LLM 替代 IFDS 的可行性分析

### 4.1 LLM 能看到什么

**如果导出 Jimple + Callgraph，LLM 看到的信息：**

```
方法: <com.example.Activity: void onCreate(Bundle)>
─────────────────────────────────────────
$r1 = this.<com.example.Activity: Intent getIntent()>()     ← SOURCE
$r2 = virtualinvoke $r1.<Intent: Uri getData()>()            ← SOURCE
$r3 = virtualinvoke $r2.<Uri: String getQueryParameter(String)>("url")  ← SOURCE

// Callgraph: onCreate → UrlValidator.validate(String)
$r4 = staticinvoke <UrlValidator: boolean validate(String)>($r3)

if $r4 == 0 goto label42                                       ← BRANCH
  // Path: $r3 (tainted) reaches loadUrl
  virtualinvoke $r5.<WebView: void loadUrl(String)>($r3)      ← SINK
label42:
  return
```

**LLM 可以直接推理**：
- `$r1` 来自 `getIntent()` (source)
- `$r3` 来自 `getQueryParameter("url")` (tainted)
- `$r3` 传给 `loadUrl()` (sink)
- 但中间有 `UrlValidator.validate()` 检查 (guard)
- 如果 `validate` 返回 false 就跳过 loadUrl，guard 是否 fail-closed？

### 4.2 LLM 替代 IFDS 的能力边界

| 能力 | IFDS Solver | LLM | 评估 |
|------|-----------|-----|------|
| **单方法内传播** | 精确 | 可以 | ✅ LLM 能处理 |
| **跨方法传播（1-2层）** | 精确 | 可以 | ✅ 有 callgraph 就行 |
| **跨方法传播（3+层）** | 精确 | 困难 | ⚠️ 上下文窗口限制 |
| **隐式流（if condition）** | 需开启 --implicit | 可以 | ✅ LLM 天然理解 |
| **字段传播（x.f = y）** | 精确 | 困难 | ⚠️ LLM 需要全局追踪 |
| **别名分析** | 精确 | 困难 | ❌ LLM 难以追踪指针 |
| **回调/生命周期** | 需 callback analyzer | 困难 | ❌ LLM 需要理解 Android 框架 |
| **规模（1000+ 方法）** | 精确但慢 | 不行 | ❌ 超出上下文窗口 |
| **规则变化** | 需重跑 | 只需换 prompt | ✅ LLM 灵活 |

### 4.3 实际可行的方案

```mermaid
flowchart TD
    subgraph 构建["Step 1-3: 构建一次 (6-8min)"]
        APK[APK] --> JIMPLE["Jimple IR<br/>所有方法的 3-address 表示"]
        JIMPLE --> CG["Callgraph<br/>谁调用谁"]
        JIMPLE --> SS["Source/Sink 标注<br/>基于规则定义"]
    end

    subgraph 提取["提取分析上下文"]
        CG --> SLICE["方法切片<br/>━━━━━━━━━━━━━━<br/>从每个 source 方法出发<br/>沿 callgraph 找可达的 sink<br/>提取 source→sink 路径上的<br/>所有方法 (BFS/DFS, 限制深度)"]
        SS --> SLICE
        SLICE --> CTX["分析上下文<br/>━━━━━━━━━━━━━━<br/>1. source 方法的 Jimple<br/>2. sink 方法的 Jimple<br/>3. 中间方法的 Jimple<br/>4. callgraph 路径<br/>5. guard 检查点"]
    end

    subgraph 分析["LLM 分析"]
        CTX --> LLM1["LLM 判断<br/>━━━━━━━━━━━━━━<br/>Q1: source 的数据是否到达 sink?<br/>Q2: 中间是否有有效 guard?<br/>Q3: guard 是否 fail-closed?"]
        LLM1 --> RESULT["结果<br/>━━━━━━━━━━━━━━<br/>proven: taint 到达 + 无有效 guard<br/>suppressed: taint 到达 + guard 有效<br/>needs_review: 不确定<br/>not_seen: taint 不可达"]
    end

    subgraph 验证["可选: IFDS 验证"]
        RESULT --> IFDS["IFDS Solver<br/>作为 ground truth<br/>验证 LLM 的判断"]
        IFDS --> COMPARE["LLM vs IFDS<br/>精确度对比"]
    end

    style 构建 fill:#e1f5fe
    style 提取 fill:#fff9c4
    style 分析 fill:#c8e6c9
    style 验证 fill:#f3e5f5
```

## 五、具体实现路径

### 5.1 导出 Soot 中间产物

```java
// FlowDroid 的 --wj (write jimple) 选项可以导出 Jimple 文件
// 但 Callgraph 没有直接导出选项，需要自定义 Handler

// 方案: 注册 ResultsAvailableHandler
analyzer.addOnResultsAvailableHandler(new ResultsAvailableHandler() {
    @Override
    public void onResultsAvailable(IInfoflowCFG cfg, InfoflowResults results) {
        // 1. 导出 Callgraph
        CallGraph cg = Scene.v().getCallGraph();
        for (Edge edge : cg) {
            // edge.src() → edge.tgt()
            // 写入 JSON
        }
        
        // 2. 导出 ICFG (调用点 → 目标方法)
        for (SootMethod method : Scene.v().getReachableMethods()) {
            for (Unit callSite : cfg.getCallsFromWithin(method)) {
                for (SootMethod callee : cfg.getCalleesOfCallAt(callSite)) {
                    // 写入 JSON
                }
            }
        }
        
        // 3. 导出 Source/Sink 标注
        for (ResultSinkInfo sink : results.getResults().keySet()) {
            for (ResultSourceInfo source : results.getResults().get(sink)) {
                // source → sink 路径
            }
        }
    }
});
```

### 5.2 方法切片（从 Callgraph 提取分析上下文）

```python
# 伪代码：从 source 方法出发，沿 callgraph 找可达 sink
def slice_from_source(callgraph, source_methods, sink_methods, max_depth=5):
    """从 source 方法出发，沿 callgraph 找可达 sink 的路径"""
    paths = []
    for source in source_methods:
        # BFS 从 source 出发
        queue = [(source, [source])]
        visited = {source}
        while queue:
            current, path = queue.pop(0)
            if len(path) > max_depth:
                continue
            for callee in callgraph.callees(current):
                if callee in sink_methods:
                    paths.append(path + [callee])
                if callee not in visited:
                    visited.add(callee)
                    queue.append((callee, path + [callee]))
    return paths
```

### 5.3 LLM 分析 prompt

```markdown
你是一个 Android 安全分析专家。以下是某个 Android 应用中从 source 到 sink 的方法调用链。

## Callgraph 路径
```
Activity.onCreate() → UrlValidator.validate() → WebView.loadUrl()
```

## Source 方法 (onCreate)
```jimple
$r1 = this.<Activity: Intent getIntent()>()
$r2 = virtualinvoke $r1.<Intent: Uri getData()>()
$r3 = virtualinvoke $r2.<Uri: String getQueryParameter(String)>("url")
```

## 中间方法 (validate)
```jimple
$r4 = virtualinvoke $r1.<String: boolean contains(String)>("https")
if $r4 == 0 goto label_fail
  return 1
label_fail:
  return 0
```

## Sink 方法
```jimple
virtualinvoke $r5.<WebView: void loadUrl(String)>($r3)
```

## 问题
1. $r3 的数据是否到达了 loadUrl 的参数？
2. validate() 方法是否阻止了污点传播？
3. 如果 validate() 是 guard，它是否 fail-closed？
```

## 六、结论

| 方案 | 可行性 | 预期收益 |
|------|--------|---------|
| **A: 导出 Jimple + Callgraph，LLM 替代 IFDS** | 部分可行 | 消除 10-30min 的 IFDS 求解，但 LLM 对深层传播和别名分析不可靠 |
| **B: 导出 Jimple + Callgraph，LLM 辅助判断 guard** | ✅ 可行 | LLM 最擅长的是语义理解（guard 是否 fail-closed），不是数据流追踪 |
| **C: AppShark 和 FlowDroid 共享 Soot 初始化** | ✅ 可行 | 节省 6-8min 的重复构建（Jimple + Callgraph） |
| **D: 构建一次 Soot，按规则运行 IFDS** | ✅ 可行 | 换规则不需要重新构建 Jimple 和 Callgraph |

**推荐实施路径**：C → D → B → A

1. **C (最快见效)**: AppShark 和 FlowDroid 共享 Soot Scene，避免重复构建
2. **D (规则驱动)**: Soot 只初始化一次，换 source/sink 规则时只重跑 IFDS
3. **B (LLM 辅助)**: 导出 Jimple + Callgraph，让 LLM 判断 guard 有效性
4. **A (最终目标)**: LLM 替代 IFDS，但需要大量验证
