# AIPK 工具价值被 LLM 覆盖的排查报告

## 总览：6 个模块存在"工具在做但 LLM 更擅长"的现象

```mermaid
graph TD
    subgraph 工具硬编码_可被LLM覆盖["🔴 硬编码/正则 — LLM 完全可以替代"]
        G1["① GuardEvaluator<br/>567 行正则<br/>判断 guard 有效性"]
        G2["② Source/Sink 定义<br/>flowdroid_adapter.py<br/>硬编码 16 个 source + 15 个 sink"]
        G3["③ Jimple→Java 映射<br/>map_taint_path_to_source()<br/>正则匹配方法签名→行号"]
    end

    subgraph 工具可增强_可被LLM辅助["🟡 工具做对了一半 — LLM 可以增强"]
        G4["④ Selector<br/>硬编码 manifest_required +<br/>semgrep_required_kinds<br/>无法理解语义"]
        G5["⑤ Manifest 分析<br/>aapt2 xmltree 正则解析<br/>无法理解组件间关系"]
        G6["⑥ Semgrep 规则<br/>94 条硬编码模式<br/>无法发现新漏洞模式"]
    end

    subgraph 工具已用LLM["🟢 已用 LLM — 但可以更深入"]
        G7["⑦ LLM 分析<br/>已读源码<br/>但没读图（callgraph/Jimple）"]
        G8["⑧ Cross-validation<br/>已用 LLM 验证<br/>但验证的是 LLM 自己的输出"]
    end

    style 工具硬编码_可被LLM覆盖 fill:#ffcdd2
    style 工具可增强_可被LLM辅助 fill:#fff9c4
    style 工具已用LLM fill:#c8e6c9
```

---

## ① GuardEvaluator — 最明显的 LLM 替代点

**当前实现**：567 行正则，50 个 `re.` 调用

```python
# guard_evaluators.py:224 — 用字符串匹配判断 guard 是否存在
guard_seen = "getScheme()" in text or "getHost()" in text or "isAllowed" in text

# guard_evaluators.py:240 — 用正则解析 if 块
for block in parse_if_blocks(text):
    predicate_ok, detail = allow_predicate(text, block["condition"], uri_var)
```

**LLM 能做什么**：

| 场景 | 正则匹配 | LLM |
|------|---------|-----|
| `if (url.startsWith("https://"))` | ✅ | ✅ |
| `if (UrlValidator.isValid(url))` | ❌ 看不懂自定义方法 | ✅ 能理解语义 |
| `if (host.endsWith(".example.com"))` | ⚠️ 部分匹配 | ✅ 能判断是否可绕过 |
| `if (url.contains("example"))` | ✅ 能匹配 | ✅ 能判断**可绕过** |
| guard 在父类/工具类里 | ❌ 看不到 | ✅ 如果有源码可以判断 |
| ProGuard 混淆后的变量名 | ❌ | ⚠️ 有时能推断 |
| `if (check(url))` where check() is in another file | ❌ | ✅ 如果有 callgraph |

**LLM 已经在做了**——但当前实现是**两套重复逻辑**：

```
GuardEvaluator (正则) → guard.status = "proven" 或 "seen_not_proven"
    ↓
LLM (语义) → guard_analysis.proof_obligations = {satisfied: true/false}
    ↓
但 LLM 的 guard 结果被标记为 seen_not_proven（因为 LLM 不能 prove）
    ↓
最终 guard status 由 GuardEvaluator 的正则结果决定
```

**LLM 的判断被降级了**——它的 proof_obligations 评估比正则更精确，但被强制标记为 `assessment_method: "static_llm_analysis", formal_evaluator_required: True`。

---

## ② Source/Sink 定义 — 硬编码的签名列表

**当前实现**：`flowdroid_adapter.py` 里硬编码了 16 个 source + 15 个 sink

```python
# flowdroid_adapter.py:260-276 — 硬编码的 source 列表
source_signatures = [
    "<android.content.Intent: java.lang.String getStringExtra(java.lang.String)>",
    "<android.content.Intent: android.net.Uri getData()>",
    "<android.content.Intent: android.os.Bundle getExtras()>",
    # ... 16 个
]

# flowdroid_adapter.py:281-296 — 硬编码的 sink 列表
sink_signatures = [
    "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    "<android.content.Context: void startActivity(android.content.Intent)>",
    # ... 15 个
]
```

**问题**：

| 场景 | 硬编码能覆盖? | LLM 能发现? |
|------|-------------|-------------|
| 标准 Android API source/sink | ✅ | ✅ |
| 第三方 SDK 的 source（如 WeChat SDK 的回调） | ❌ | ✅ |
| 自定义封装的 source（如 `MyIntentHelper.getUri()`） | ❌ | ✅ |
| 新版 Android API（如 `ActivityResultLauncher`） | ❌ | ✅ |
| 反射调用（`Class.forName("...").invoke()`） | ❌ | ✅ |

**LLM 可以从源码中自动发现新的 source/sink**——它理解语义，不依赖签名列表。

---

## ③ Jimple→Java 映射 — 正则匹配方法签名到行号

**当前实现**：`map_taint_path_to_source()` 用正则从 Jimple 签名提取类名和方法名，然后在 Java 源码里搜索方法声明行号

```python
# pipeline.py:1518 — 用正则解析 Jimple 签名
method_match = re.match(r"(<[^>]+>)", node)

# pipeline.py:1559-1565 — 用正则匹配方法声明行号
m = re.search(
    r"(?:public|private|protected|static|\s)\s*\w+[\[\]]*\s+"
    + re.escape(method_name)
    + r"\s*\(",
    line,
)
```

**问题**：
- 重载方法会匹配到错误的行号
- 内部类（`Outer$Inner`）的路径映射经常失败
- 混淆后的类名（`a.b.c`）无法映射到有意义的源码
- Lambda/方法引用无法匹配

**LLM 能做什么**：给 LLM 一段 Jimple 语句和对应的 Java 源文件，它可以直接定位到语义等价的代码行，不需要正则匹配。

---

## ④ Selector — 硬编码的规则选择逻辑

**当前实现**：

```python
# pipeline.py:927-942 — 硬编码的 manifest/semgrep 匹配
exported = all(manifest_facts.get(req, False) for req in scenario.selector_manifest_required)
semgrep_matched = all(scenario_kinds[k] > 0 for k in required_kinds)
```

**问题**：
- `manifest_required: ["exported_browsable"]` — 只看 boolean 标志，不看语义
- 如果一个 Activity 有 `exported=true` 但有 signature permission 保护，selector 仍然认为它"需要深度分析"
- `semgrep_required_kinds: ["source", "sink"]` — 只看 fact 是否存在，不看 source 和 sink 是否在同一条数据流上

**LLM 能做什么**：理解"这个 exported Activity 有 signature permission 保护，实际上不需要深度分析"。

---

## ⑤ Manifest 分析 — aapt2 xmltree 正则解析

**当前实现**：`aapt2 dump xmltree` → 正则解析输出 → 提取 exported/browsable/permission 等标志

**问题**：
- 无法理解组件间的保护关系（Activity A 被 Service B 保护）
- 无法判断 `protectionLevel="signature"` 是否真的有效（签名是否一致）
- 无法理解 `android:authorities` 的安全含义

**LLM 能做什么**：直接读 AndroidManifest.xml，理解组件间的保护关系。

---

## ⑥ Semgrep 规则 — 94 条硬编码模式

**当前实现**：94 条 YAML 规则，每条匹配一个固定模式

```yaml
# 示例：只匹配 loadUrl()，不匹配自定义封装
- id: ampkit.android.deeplink-webview.sink
  pattern: $WEBVIEW.loadUrl($URL)
```

**问题**：
- `MyWebView.loadUrl(url)` 不匹配（自定义子类）
- `webView.postUrl(url)` 不匹配（不同的加载方法）
- `webView.evaluateJavascript(script, null)` 单独匹配但和 loadUrl 不关联
- 无法发现 Semgrep 规则没覆盖的新模式

**LLM 能做什么**：理解"这个方法最终调用了 WebView.loadUrl()"，即使经过多层封装。

---

## 综合评估：LLM 替代优先级

| # | 模块 | 替代价值 | 实现难度 | 优先级 |
|---|------|---------|---------|--------|
| ① | GuardEvaluator | 🔴 极高 — 正则最脆弱，LLM 最擅长 | 低 — 已有 LLM guard prompt | **P0** |
| ② | Source/Sink 定义 | 🟡 高 — 可发现新 source/sink | 中 — 需要改 FlowDroid 输入 | P1 |
| ③ | Jimple→Java 映射 | 🟡 中 — 提高定位精度 | 低 — LLM prompt 即可 | P1 |
| ④ | Selector | 🟡 中 — 减少误选 | 中 — 需要评估影响 | P2 |
| ⑤ | Manifest 分析 | 🟢 低 — aapt2 已经够用 | 低 — 但收益不大 | P3 |
| ⑥ | Semgrep 规则 | 🟡 高 — 可发现新模式 | 高 — 需要替代整个 Semgrep | P2 |

**P0 最值得做的：让 GuardEvaluator 的结果以 LLM 判断为准，而不是正则。** 当前 LLM 已经在做 guard 评估，但结果被降级了——只需要把 LLM 的 proof_obligations 评估提升为正式判断，而不是 `formal_evaluator_required: True`。
