# AMPKIT APK 覆盖范围重新定义 — 漏洞分类矩阵

**Created**: 2026-07-28

**Status**: Reference — 分类基线

**Purpose**: M2/M3 覆盖扩展的分类基线文档。所有 spec 引用此文档的 Layer 和检测项 ID。

**Source**: 整段迁移自 WorkBuddy `coverage-redefinition.md`

---

> **2026-07-31 evidence clarification**：本文件的 70 项是内部检测目录，不是
> 用户 `覆盖范围.md` 的 37 项清单。B/C/H 共 19 项是一个实施分组，但并非
> 全部强制 taint：14 项要求 source-to-sink witness，B04/B06/C06/C07 属于
> 结构/能力暴露，C05 属于 Manifest。权威证据口径见
> `10_goal_scope_taint_llm.md` 和 DEC-027。

## 核心问题

当前 5 个 scenario 混合了不同抽象层级：
- `deeplink-webview` / `intent-redirect` 是**特定数据流**
- `provider-risk` 是**组件类型**
- `code-security` 是 **8+ 种不相关漏洞的大杂烩**
- `config-risk` 是 **manifest 配置的大杂烩**

这导致：规则无法复用、证据要求不统一、LLM prompt 过宽、开发者无法按漏洞类修复。

## 新分类原则

**按漏洞类组织，不按组件类型或检测方式组织。** 每个类对应：
- 固定的 detection method（哪些引擎能检测）
- 固定的 evidence type（需要什么证据）
- 固定的 severity baseline
- 独立的 LLM scenario prompt

## 变更总览

| 维度 | 当前 | 重新定义后 |
|------|------|-----------|
| 场景数 | 5 | 11 |
| 具体项数 | ~20 | 70 |
| 抽象层级 | 混合（数据流+组件+大杂烩） | 统一（漏洞类） |
| 目录配置完整度 | ~28% (20/70) | 目标 70/70 catalog resolution；证据覆盖另计 |
| 新增覆盖 | — | 5 个全新层（35 项） |

## 11 层 × 70 项完整矩阵

---

### Layer A: Manifest Attack Surface (10 项)

**来源**: 从 `config-risk` 拆出，扩充
**检测**: aapt2 manifest facts + LLM 交互分析
**证据**: manifest_snippet + component_name

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| A01 | Exported Activity 无 permission 保护 | HIGH | ✅ 已覆盖 |
| A02 | Exported Service 无 permission 保护 | HIGH | ✅ 已覆盖 |
| A03 | Exported Receiver 无 permission 保护 | HIGH | ✅ 已覆盖 |
| A04 | Exported Provider 无 permission 保护 | HIGH | ✅ 已覆盖 |
| A05 | allowBackup=true | MEDIUM | ✅ 已覆盖 |
| A06 | debuggable=true | CRITICAL | ✅ 已覆盖 |
| A07 | usesCleartextTraffic=true | MEDIUM | ✅ 已覆盖 |
| A08 | 缺少 networkSecurityConfig | LOW | ⚠️ 仅检测缺失，不分析内容 |
| A09 | Task hijacking 风险 (launchMode + taskAffinity) | MEDIUM | ❌ 未覆盖 |
| A10 | 自定义 permission protectionLevel=normal | MEDIUM | ❌ 未覆盖 |

---

### Layer B: Inter-Component Communication (6 项)

**来源**: 从 `deeplink-webview` + `intent-redirect` 合并为 ICC 层
**检测**: semgrep source/sink + FlowDroid taint + LLM gap/语义评估
**证据**: data_flow (source→sink) + guard_analysis；LLM 输出不计为 taint path

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| B01 | DeepLink → WebView 注入 | HIGH | ⚠️ 有规则但 taint 退化 |
| B02 | Intent 重定向 | HIGH | ⚠️ 有规则但 taint 退化 |
| B03 | 隐式 Intent 数据泄露 | MEDIUM | ❌ 未覆盖 |
| B04 | PendingIntent 伪造 | HIGH | ❌ 未覆盖 |
| B05 | Intent.parseUri() 注入 | HIGH | ❌ 未覆盖 |
| B06 | Sticky broadcast 滥用 | MEDIUM | ❌ 未覆盖 |

---

### Layer C: Content Provider (7 项)

**来源**: 从 `provider-risk` 扩充
**检测**: semgrep + FlowDroid taint + LLM 语义
**证据**: data_flow + guard_analysis + sql_pattern

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| C01 | SQL 注入 (selection 参数) | HIGH | ⚠️ 有规则但 taint 退化 |
| C02 | SQL 注入 (projection 参数) | MEDIUM | ❌ 未覆盖 |
| C03 | SQL 注入 (sortOrder 参数) | MEDIUM | ❌ 未覆盖 |
| C04 | Path traversal (openFile) | HIGH | ❌ 未覆盖 |
| C05 | 数据暴露 (exported 无 permission) | HIGH | ✅ 已覆盖 (manifest) |
| C06 | call() 方法滥用 | MEDIUM | ❌ 未覆盖 |
| C07 | grantUriPermission 滥用 | MEDIUM | ❌ 未覆盖 |

---

### Layer D: WebView Security (6 项)

**来源**: 从 `code-security` 拆出
**检测**: semgrep pattern + LLM 上下文分析
**证据**: code_snippet + webview_config + url_source

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| D01 | addJavascriptInterface 暴露 | HIGH | ✅ 已覆盖 |
| D02 | setAllowFileAccess(true) | MEDIUM | ✅ 已覆盖 |
| D03 | setAllowUniversalAccessFromFileURLs(true) | HIGH | ❌ 未覆盖 |
| D04 | URL 校验绕过 (contains/substring) | HIGH | ❌ 未覆盖 |
| D05 | WebView SSL 错误绕过 (onReceivedSslError → proceed) | HIGH | ✅ 已覆盖 |
| D06 | Mixed content 允许 (setAllowMixedContent) | MEDIUM | ❌ 未覆盖 |

---

### Layer E: Cryptography (9 项)

**来源**: 从 `code-security` 拆出
**检测**: semgrep pattern + LLM 语义（检测组合模式）
**证据**: code_snippet + crypto_config

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| E01 | 硬编码对称密钥 (AES/DES) | HIGH | ✅ 已覆盖 |
| E02 | 硬编码非对称密钥 (RSA) | HIGH | ❌ 未覆盖 |
| E03 | 硬编码 API key/token/secret | HIGH | ✅ 已覆盖 |
| E04 | 弱算法 (DES/MD5/SHA1/RC4) | MEDIUM | ⚠️ 部分覆盖 |
| E05 | ECB 模式 (显式或隐式) | HIGH | ❌ 未覆盖 |
| E06 | 硬编码 IV | MEDIUM | ❌ 未覆盖 |
| E07 | 不安全随机数 (java.util.Random 用于安全场景) | MEDIUM | ❌ 未覆盖 |
| E08 | 密钥明文存储 (SharedPreferences) | HIGH | ✅ 已覆盖 |
| E09 | 弱密钥派生 (硬编码 salt / 无迭代) | MEDIUM | ❌ 未覆盖 |

---

### Layer F: Network Security (6 项)

**来源**: 从 `code-security` 拆出
**检测**: semgrep pattern + LLM 语义
**证据**: code_snippet + network_config

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| F01 | HTTP 明文流量 | MEDIUM | ✅ 已覆盖 (manifest) |
| F02 | 自定义 TrustManager 信任所有证书 | CRITICAL | ❌ 未覆盖 |
| F03 | 宽松 HostnameVerifier (ALLOW_ALL) | HIGH | ❌ 未覆盖 |
| F04 | 缺少 certificate pinning | MEDIUM | ❌ 未覆盖 |
| F05 | 代码中硬编码 HTTP endpoint | LOW | ❌ 未覆盖 |
| F06 | WebView mixed content | MEDIUM | ❌ 未覆盖 (与 D06 关联) |

---

### Layer G: Data Storage (7 项) — 全新

**来源**: 新增，当前完全不覆盖
**检测**: semgrep pattern + LLM 语义
**证据**: code_snippet + storage_type + data_classification

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| G01 | SharedPreferences MODE_WORLD_READABLE/WRITEABLE | HIGH | ❌ 未覆盖 |
| G02 | 敏感数据写入外部存储 | HIGH | ❌ 未覆盖 |
| G03 | SQLite 数据库存储在外部存储 | HIGH | ❌ 未覆盖 |
| G04 | 数据库密码硬编码 | MEDIUM | ❌ 未覆盖 |
| G05 | 敏感数据写入日志 (Log.d/Log.v) | MEDIUM | ✅ 已覆盖 (部分) |
| G06 | Backup 包含敏感数据 | MEDIUM | ❌ 未覆盖 |
| G07 | Crash report 包含敏感数据 | MEDIUM | ❌ 未覆盖 |

---

### Layer H: Code Injection (6 项) — 全新

**来源**: 新增，当前完全不覆盖
**检测**: semgrep + FlowDroid taint + LLM 语义
**证据**: data_flow (source→sink) + injection_pattern

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| H01 | 命令注入 (Runtime.exec / ProcessBuilder) | CRITICAL | ❌ 未覆盖 |
| H02 | 反射注入 (Class.forName / Method.invoke with user input) | HIGH | ❌ 未覆盖 |
| H03 | 反序列化 (ObjectInputStream.readObject) | HIGH | ❌ 未覆盖 |
| H04 | XXE (XML parsing without disabling external entities) | HIGH | ❌ 未覆盖 |
| H05 | Zip slip (文件解压路径穿越) | HIGH | ❌ 未覆盖 |
| H06 | SQL 注入 (非 Provider 场景，App 内部) | HIGH | ❌ 未覆盖 |

---

### Layer I: Runtime Protection (5 项) — 全新

**来源**: 新增，当前完全不覆盖
**检测**: semgrep pattern (检测缺失) + LLM 语义
**证据**: absence_evidence (证明保护措施不存在)

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| I01 | 缺少 root 检测 | MEDIUM | ❌ 未覆盖 |
| I02 | 缺少 debug 检测 | MEDIUM | ❌ 未覆盖 |
| I03 | 缺少屏幕截图防护 (FLAG_SECURE) | MEDIUM | ❌ 未覆盖 |
| I04 | 生物识别绕过 (fallback 到密码) | MEDIUM | ❌ 未覆盖 |
| I05 | 缺少模拟器检测 | LOW | ❌ 未覆盖 |

---

### Layer J: Third-Party SDK (4 项) — 全新

**来源**: 新增，当前完全不覆盖
**检测**: semgrep pattern (SDK fingerprint) + LLM 语义
**证据**: sdk_identification + version + known_cve

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| J01 | 已知漏洞 SDK 版本 | HIGH | ❌ 未覆盖 |
| J02 | SDK 申请过多权限 | MEDIUM | ❌ 未覆盖 |
| J03 | SDK 数据采集 (隐私) | MEDIUM | ❌ 未覆盖 |
| J04 | SDK 内部硬编码密钥 | HIGH | ❌ 未覆盖 |

---

### Layer K: Privacy Compliance (4 项) — 全新

**来源**: 新增，当前完全不覆盖
**检测**: semgrep pattern + LLM 语义 + manifest 交叉
**证据**: api_usage + data_flow + consent_check

| ID | 检测项 | Severity | 当前状态 |
|----|--------|----------|---------|
| K01 | 敏感权限使用无明确场景 | MEDIUM | ❌ 未覆盖 |
| K02 | 设备指纹采集 | MEDIUM | ❌ 未覆盖 |
| K03 | 过度数据采集 | MEDIUM | ❌ 未覆盖 |
| K04 | 敏感 API 访问模式 (通讯录/短信/位置) | MEDIUM | ❌ 未覆盖 |

---

## 每项证据要求模板

### Pattern-only 类 (A/D/E/F/G/I/J 的大部分)

```json
{
  "item_id": "E01",
  "evidence_type": "static_pattern",
  "location": { "file": "...", "line": 42, "method": "..." },
  "code_snippet": "SecretKeySpec key = new SecretKeySpec(\"hardcoded\".getBytes(), \"AES\");",
  "pattern_matched": "hardcoded_symmetric_key",
  "confidence": "HIGH"
}
```

### Taint-path 类（14 个强制项；不是 B/C/H 全部）

```json
{
  "item_id": "B01",
  "evidence_type": "static_taint_path",
  "location": { "file": "...", "line": 142, "method": "onCreate" },
  "data_flow": {
    "source": { "type": "DeepLink", "entry": "ACTION_VIEW", "location": "MainActivity.java:135" },
    "sink": { "type": "WebView.loadUrl", "location": "MainActivity.java:142" },
    "intermediate": [],
    "verified_by": ["flowdroid", "llm"]
  },
  "guard_analysis": {
    "guards_found": [],
    "attack_path_confirmed": true
  },
  "confidence": "HIGH"
}
```

### Absence 类 (I 层)

```json
{
  "item_id": "I03",
  "evidence_type": "static_absence",
  "expected_pattern": "getWindow().setFlags(FLAG_SECURE, FLAG_SECURE)",
  "search_scope": "all Activity classes",
  "absence_confirmed": true,
  "confidence": "MEDIUM"
}
```

---

## 实施优先级

| 优先级 | 范围 | 项数 | 理由 |
|--------|------|------|------|
| P0 | B01/B02/B03/B05 + C01-C04 + H01-H06 | 14 | 必须有 source-to-sink witness；当前仅 B01/B02/C01 有深扫配置 |
| P0 | B04/B06/C06/C07 + C05 | 5 | 结构/能力/Manifest witness；taint 只作增强 |
| P0 | Layer A (扩充) | 10 | manifest 是攻击面入口，成本低 |
| P1 | Layer D + E + F (拆分类) | 21 | 从 code-security 拆出，规则已部分存在 |
| P1 | Layer G (Data Storage) | 7 | 全新但风险高，semgrep 可快速覆盖 |
| P2 | Layer I + J + K (新增) | 13 | 需要新检测逻辑，但风险相对可控 |
