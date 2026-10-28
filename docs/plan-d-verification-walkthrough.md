# 方案 D 验证实验：新人复述手册

> 给刚入职的工程师。读完这篇，你应该能自己跑一遍，并且知道每一步**为什么**这么设计。

---

## 0. 你需要先知道什么

### 项目背景

我们做 Android 静态安全扫描。核心问题是：**taint 有没有从 source 流到 sink？**

- **source**：攻击者能控制的数据入口，比如 `getIntent()`、`getData()`
- **sink**：危险 API 调用，比如 `startActivity()`、`loadUrl()`
- **taint path**：从 source 到 sink 的数据流路径

我们有两个工具能自动找 taint path：
- **FlowDroid**：学术级 taint 分析引擎，但大 APK 上经常 OOM 或 solver crash
- **AppShark**：类似，但覆盖面不同

问题是：**这两个工具在真实 APK 上经常失败**（OOM、超时、crash），导致我们拿不到 taint path。

### 三个方案

| 方案 | 核心思路 | 优点 | 缺点 |
|------|---------|------|------|
| **A** | 只用 FlowDroid/AppShark，失败就放弃 | 简单 | 大 APK 上经常失败 |
| **B** | FlowDroid 只建 callgraph（不跑 taint solver），让 LLM 读 Jimple + Callgraph 一次性推理 | LLM 能处理大 APK | LLM 可能推理错，不可验证 |
| **D** | 沿 callgraph 逐步给 LLM 每个方法，每步推理 taint 传播，每步可验证 | 理论上更精确可验证 | 实现复杂度高 |

**我们要验的就是：方案 D 的额外复杂度值不值得？**

---

## 1. 三个验证实验的设计

### 设计思路

方案 D 有三个核心主张，我们逐个验证：

| 主张 | 如果不成立 | 后果 |
|------|-----------|------|
| ① LLM per-method 推理准确 | LLM 看不懂单方法的 taint | 方案 D 地基不成立 |
| ② 逐步推理比一次性推理好 | 复杂度不值得 | 回到方案 B |
| ③ 每步可验证 | 验证形同虚设 | 方案 D 退化为方案 B |

**每个验证都要有明确的 Go/No-Go 阈值**，否则实验跑完也不知道结论。

### 阈值怎么定的

- **验证 1**：per-method 准确率 ≥ 70%。为什么是 70%？因为这是"大部分时候能对"的底线。如果只有 50%，那跟抛硬币没区别，方案 D 不可信。如果 ≥ 90%，说明非常可靠。70% 是"勉强可用但需要辅助验证"的阈值。
- **验证 2**：逐步推理比一次性推理高 ≥ 15%。为什么是 15%？因为方案 D 的实现复杂度（BFS、黑板、验证函数）比方案 B 高很多，如果只有 5% 的提升，不值得多写几千行代码。15% 是"显著差异"的门槛。
- **验证 3**：验证函数能捕捉 ≥ 60% 的 LLM 错误。为什么是 60%？因为我们不需要 100%——只要能捕捉大部分错误，剩下的错误可以靠其他手段（比如人工审核）兜底。30% 以下形同虚设。

---

## 2. 实验过程（含踩坑）

### 2.1 数据准备

**目标**：拿到 FlowDroid 的 taint path 作为 ground truth。

**第一个坑：Jimple vs Java**

我一开始用 Jimple（Soot 中间表示）作为 LLM 的输入，因为：
- Jimple 是三地址码，数据流更明确
- 之前的 pipeline 已经有 `export_jimple_summary()` 函数

但跑起来发现：**生产 APK 的 Jimple 文件全是混淆后的类名**（`ak5.jimple`、`eq4.jimple`），而 FlowDroid 的 taint path 用的是原始类名（`com.baidu.liantian.LiantianActivity`）。

为什么？因为 FlowDroid 在分析时用 Soot 的 class hierarchy 解析，它能恢复原始类名。但 Soot 写 Jimple 文件时用的是混淆后的 dex 里的类名。

**结果**：taint path 里的方法签名（`LiantianActivity.onCreate`）找不到对应的 Jimple 文件（`ak5.jimple`）。

**解决**：改用 JADX 反编译的 Java 源码。JADX 能从 Manifest 和资源文件恢复原始类名，所以 `LiantianActivity.java` 是存在的。

**教训**：不要假设 Jimple 和 Java 源码的类名一致。混淆 APK 上，JADX 的 Java 源码比 Jimple 更可靠。

**第二个坑：FlowDroid 对测试 APK 的 source/sink 不匹配**

我试了用 InsecureBank.apk（FlowDroid 自带的测试 APK）来跑 FlowDroid，结果 "No sources found"。

为什么？因为我们的 `SourcesAndSinks.txt` 定义的是 Android 通用 source/sink（getIntent, startActivity 等），而 InsecureBank 的 taint 漏洞用的是不同的 API 模式。FlowDroid 的 source/sink 配置必须匹配目标 APK 的漏洞模式。

**解决**：使用已有的生产 APK 扫描结果（211 条 taint path），不再重新跑 FlowDroid。

### 2.2 验证 1：Per-method 推理

**实验设计**：
1. 从 FlowDroid taint path 中提取每个方法上的 taint entry/exit
2. 给 LLM 看该方法的 Java 源码，问"taint 从哪进入，从哪流出"
3. 对比 LLM 答案 vs ground truth

**关键设计决策**：

- **"任何一方正确" vs "两方都正确"**：我用了两个标准。宽松标准（entry 或 exit 至少一个对）= 80%，严格标准（两个都对）= 40%。为什么需要宽松标准？因为 LLM 可能正确识别了 taint 进入方式，但用错误的措辞描述了 exit（比如把"startActivity 的参数"说成"intent 被传递到 startActivity"）。这不算完全错误，但也不算完全正确。

- **方法复杂度分类**：LLM 自评（simple/medium/complex），我按复杂度分组统计。这样能看出 LLM 在哪种方法上更靠谱。

**结果**：
- 整体准确率 80% → **GO**
- 中等复杂度方法 100%，简单方法 67%
- 简单方法反而更差？因为混淆代码的简单方法（`uf.j()`、`up.m()`）LLM 看不懂

**教训**：LLM 的"简单"不等于"准确"。混淆代码即使方法体很短，LLM 也推理不了。

### 2.3 验证 2：逐步推理 vs 一次性推理

**实验设计**：
1. 选 3 条多方法 taint path（3-6 个节点）
2. 方式 B（一次性）：给 LLM 完整 Java 源码，问"source S 能否到达 sink K？"
3. 方式 D（逐步）：沿 callgraph 逐步给 LLM 每个方法，每步推理 taint 传播
4. 对比两者的 trace 准确率

**评分函数的坑**：

我写的第一个评分函数 `_score_trace()` 有 bug——它对同一个 ground truth 方法重复计分，导致 one-shot 得分超过 100%。

**根因**：ground truth 的多个节点可能在同一个方法里（比如 `LiantianActivity.onCreate` 出现了 3 次），但 taint trace 里每个步骤只匹配一个方法名。我的代码把"覆盖了 3 个节点"当成了"覆盖了 3 个不同的方法"。

**修复**：用 `set()` 去重，只统计 unique 的 ground truth 方法被覆盖了多少。

**第二个坑**：逐步推理的 LLM 输出用了混淆后的类名（`f3632a.a()`），而评分函数只匹配标准 API 名称（`startActivity`）。这导致逐步推理的得分被低估。

**修复**：增加 Jimple 方法名匹配策略——从 ground truth 的 Jimple 语句中提取方法名（如 `f: int a(...)` 中的 `a`），然后检查 LLM 输出是否包含这个方法名。

**但即使修复了评分 bug，逐步推理仍然更差**。核心原因：

1. **错误累积**：逐步推理中，如果第 1 步 LLM 识别了错误的 exit，第 2 步就基于错误的 taint 状态继续推理，导致后续全部偏移
2. **缺乏全局视野**：逐步推理只看当前方法，不知道下游的 taint 传播路径。一次性推理能看到所有方法，能更好地理解完整路径
3. **信息丢失**：每步只传递 `next_taint_var` 和 `next_method`，丢失了很多上下文

**结果**：一次性推理 100% vs 逐步推理 50% → **NO-GO**

### 2.4 验证 3：验证函数可行性

**实验设计**：
1. 拿验证 1 中 LLM 的 per-method 输出
2. 写一个验证函数，检查 LLM 的声称是否与 Java 源码一致
3. 看验证函数能捕捉多少 LLM 错误

**验证函数怎么设计的**：

对每个 LLM 的声称，做对应的 Java 源码检查：
- LLM 说"taint 从 getIntent() 进入" → 检查源码中是否有 `getIntent()`
- LLM 说"taint 从 startActivity() 流出" → 检查源码中是否有 `startActivity()`
- LLM 说"taint 从 parameter 0 进入" → 检查方法签名是否有第 0 个参数
- LLM 说"taint 从 return value 流出" → 检查源码中是否有 `return` 语句

**为什么捕捉率 0%**？

因为 LLM 犯错的 2 个方法都是**混淆代码**（`uf.j()`、`up.m()`），LLM 无法识别 taint 传播。而验证函数只检查标准 API 名称——混淆代码里当然没有 `getIntent()` 或 `startActivity()`，验证函数检查的东西和 LLM 犯错的原因根本不匹配。

**教训**：验证函数的设计必须与 LLM 犯错的模式匹配。如果 LLM 的主要错误来源是混淆代码，那验证函数必须能处理混淆代码（比如先映射到原始 API 名称再验证）。

---

## 3. 你自己跑一遍

### 前置条件

```bash
# 确认项目目录
cd /Users/zcy/Documents/AIPK

# 确认 LLM 配置
cat .env | grep -v KEY | grep -v TOKEN
# 应该看到：AMPKIT_LLM_API=anthropic, AMPKIT_LLM_MODEL=glm-5.1

# 确认 FlowDroid 结果存在
ls evidence/scan-prod-testing/stage/android.deeplink-webview/flowdroid/results.json
# 应该有 211 条 taint path

# 确认 JADX 源码存在
ls .ampkit-cache/jadx/b015a54963e94509d1d2/sources/ | head -5
# 应该有 27K+ Java 文件
```

### 运行验证

```bash
# 跑全部三个验证
python3 scripts/verify_plan_d_v3.py

# 或者只跑一个
python3 scripts/verify_plan_d_v3.py --only v1
python3 scripts/verify_plan_d_v3.py --only v2
python3 scripts/verify_plan_d_v3.py --only v3
```

### 结果文件

```bash
# 完整结果
cat output/verify-plan-d/verify_plan_d_results.json | python3 -m json.tool | head -50
```

### 验证脚本在哪

- `scripts/verify_plan_d_v3.py` — 最终版本（使用 JADX Java 源码）
- ~~`scripts/verify_plan_d_v2.py`~~ — 中间版本（使用 Jimple，有混淆映射问题）；**已于 2026-10-28 结构治理轮删除**（被 v3 取代，git 历史可恢复）
- ~~`scripts/verify_plan_d.py`~~ — 初版（尝试重新跑 FlowDroid，不成功）；**同上已删除**

---

## 4. 你可以改进的地方

这个验证实验有几个明显的不足，如果你有时间可以改进：

### 4.1 测试样本太少

10 个方法、3 条路径，统计上不够稳健。**改进**：
- 扩大到 50+ 方法、10+ 路径
- 用 `--max-methods` 参数控制
- 分层抽样：按方法复杂度、混淆程度、APK 大小分层

### 4.2 评分函数粗糙

当前评分只做 API 名称匹配，没有语义理解。**改进**：
- 用 LLM 做 judge（LLM 评估 LLM 的输出是否与 ground truth 语义一致）
- 人工标注一小批样本，计算 inter-rater agreement

### 4.3 没有测试更多路径模式

当前只测了 3 条多方法路径。**改进**：
- 测试不同长度的路径（2 步、5 步、10 步）
- 测试不同类型的 taint 传播（直接赋值、间接调用、field 传递）
- 测试不同混淆程度的方法

### 4.4 逐步推理的 prompt 可能不够好

当前逐步推理的 prompt 只给了当前方法和 taint 状态。**改进**：
- 给逐步推理的 LLM 更多上下文（比如之前几步的推理结果）
- 用 chain-of-thought prompt 让 LLM 先推理再输出结论
- 尝试不同的 taint 状态表示方式

### 4.5 验证函数只检查 API 名称

**改进**：
- 对混淆代码，先做 API 名称映射（JADX → FlowDroid 的方法签名映射）
- 检查数据流模式（参数传递链、返回值链），而不只是 API 名称
- 用 Jimple 语句级别的匹配（比 API 名称更精确）

---

## 5. 总结：验证实验的思考框架

设计一个验证实验，核心是回答三个问题：

1. **要验什么主张？** — 把方案的核心主张拆解成可验证的假设
2. **怎么算对、怎么算错？** — 定义明确的评分标准和 Go/No-Go 阈值
3. **实验设计有没有偏差？** — 检查评分函数、数据选择、prompt 设计是否引入偏差

这次实验的三个坑（Jimple 混淆映射、评分函数 bug、验证函数不匹配错误模式）都是实验设计偏差。每次修正偏差后，结论可能改变——所以**记录每次修正的原因和结果**比只记录最终结论更重要。
