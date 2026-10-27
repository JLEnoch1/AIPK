# 合规基准层（DEC-034）代码结构与架构设计

**文档身份**：架构设计（Architecture / Code Structure Design）
**依据**：`12_baseline_compliance_requirements.md`（需求唯一事实源）· `docs/test-plan-baseline-compliance.md`（测试计划）· `baseline-pack.json`（revision 3，37 条记录；rev3 = 数据卫生，真值/判据/枚举与 rev2 零差异）· slice1 既有实现（`baseline/find_tools.py`、`surfaces/{apk_zip,dex_pack,elf}.py`，40 测试全绿）
**日期**：2026-09-18
**状态**：设计定稿，待开工（期1）
**设计准绳**：design-craft 八条（模块深度 / 信息隐藏 / 抽象分层 / 内聚分离 / 错误处理 / 命名 / 注释 / 战略式设计）

---

## 0. 设计立场（先于模块划分）

三条从需求里提炼的**结构性事实**，决定了整个架构的形状：

1. **判据在 pack，不在代码**（D19/R10①）。su 路径、壳特征、证书扩展名、弱算法清单全部是
   `baseline-pack.json` 的数据。代码只做「求值机制」，不做「判据内容」。
   ⇒ 加载器必须是**校验型**的（fail-fast），因为运行期没有人再替它把关。
2. **结论方向决定取证要求**（§6.7 非对称规则 + §6.8 三态 + §3.4 记录级极性）。
   这三件事是同一个裁决算法的三个输入，**必须在同一个模块里合成**，
   拆开就会出现「读 A 必须读 B 才懂」的结对耦合（design-craft 第 4 条）。
3. **报告是契约，不是渲染**（§8.1 11 字段 + §8.2 10 字段 + 验收门 2/3/5/6）。
   「无 witness 的安全」「floor 项的安全」必须在**构造上不可表达**，
   而不是靠 report 层再检查一遍（design-craft 第 5 条：把错误定义掉）。

---

## 1. 总体分层

五层，每层一个独立思维模型；上层只消费下层的**窄接口**，复杂度向下压：

```
┌─────────────────────────────────────────────────────────────────┐
│ L0 cli.py            用户意图 ── argparse → run_baseline()       │
├─────────────────────────────────────────────────────────────────┤
│ L1 runner.py         一次扫描的编排 ── 建 ctx、跑面、裁决、出报告 │
│    context.py        样本事实 ── SampleContext（工具/Flutter/缓存）│
├─────────────────────────────────────────────────────────────────┤
│ L2 pack.py           声明式真相 ── BaselinePack / BaselineRecord  │
│    （baseline-pack.json 的唯一消费者，加载即校验）                 │
├─────────────────────────────────────────────────────────────────┤
│ L3 surfaces/*        取证 ── 「这个 APK 里有什么事实」            │
│    每面一个 scan_X(ctx) -> SurfaceResult（三态+facts+scope）      │
│    只产事实，永不产判定                                           │
├─────────────────────────────────────────────────────────────────┤
│ L4 detectors.py      观察 ── 「这条记录的 detector 命中了没有」    │
│    detect(record, surfaces, ctx) -> DetectorOutcome（Hit 列表）   │
│    按 judgment_basis 分发；只产命中，永不产结论                    │
├─────────────────────────────────────────────────────────────────┤
│ L5 matrix.py         裁决 ── 「非对称规则×极性×witness 下能出什么」 │
│    evaluate_all(pack, surfaces, outcomes, ctx) -> MatrixResult    │
│    五档、absence-witness、退化声明、不变式全在这一个模块           │
├─────────────────────────────────────────────────────────────────┤
│ L6 report.py         呈现 ── 双章节 × 四格式，薄渲染               │
│    render(matrix, pack, ctx, output) -> 产物路径                  │
└─────────────────────────────────────────────────────────────────┘
```

**分层不变式**（违反任何一条 = 设计走样，code review 直接打回）：

- surfaces 不知道 record 的存在（docstring 提及除外）；
- detectors 不知道「档位 / 极性 / witness」；
- matrix 不 import 任何 surface 模块（只消费 `SurfaceResult` 与 `DetectorOutcome`）；
- report 不做任何判定，不读 `SurfaceResult.facts`（只读 `MatrixResult`）；
- 所有模块的判据字面量一律来自 pack，代码零清单（IT-04 守护）。

**import 方向（DAG，无环）**：

```
cli → runner → { pack, context, surfaces, detectors, matrix, report }
surfaces → context · find_tools · flutter/*（只读）· report_admission（THIRD_PARTY_PREFIXES 只读）
detectors → pack · surfaces(SurfaceResult/Hit 词汇) · context
matrix   → pack · detectors(DetectorOutcome/Hit) · surfaces(SurfaceResult) · context
report   → matrix(MatrixResult) · pack(report.* 文案) · report_admission(仅章节② gate)
```

---

## 2. 文件组织

```
ampkit_static/baseline/
├── __init__.py            # 轨道 docstring + re-export run_baseline（照 flutter/__init__ 惯例）
│                          #   ⚠️ 开工第一件事：修正过期 docstring（见 §9 bug-1）
├── runner.py              # [新] run_baseline() 编排入口（L1）
├── context.py             # [新] SampleContext / Toolchain / ScanCacheProbe（L1）
├── pack.py                # [新] BaselinePack 加载器 + schema 校验（L2，照 scenario_pack.py 惯例）
├── detectors.py           # [新] Hit / DetectorOutcome / 按判定依据分发的求值器（L4）
├── matrix.py              # [新] ItemVerdict / MatrixResult / 裁决算法 + witness + 不变式（L5）
├── report.py              # [新] ReportModel + md/html/json/sarif 四渲染器（L6）
├── find_tools.py          # [改] 删 find_apkid（B3 已砍 apkid 面，死代码）
└── surfaces/
    ├── __init__.py        # [改] SurfaceResult（已有）+ SurfaceFn 协议 + SURFACE_REGISTRY + run_surfaces()
    ├── apk_zip.py         # [有] slice1，签名迁移为 ctx 适配（保留 scan_apk_zip(apk, limits) 底层函数）
    ├── dex_pack.py        # [改] SURFACE_ID "dex_pack"→"dex"（对齐 pack id，见 §9 bug-2）
    ├── elf.py             # [有] slice1，同上迁移
    ├── aapt2_nsc.py       # [新·期1] badging/xmltree/resources 一次跑齐 + NSC 资源 ID 解析（动作4，W5）
    ├── apksigner.py       # [新·期1] V1/V2/V3 + 证书主体（3.7.6）
    ├── smali_ownership.py # [新·期1] apktool 一次反编译 + 归属（动作2）+ new-instance 死代码（动作3）+ 字面量 grep
    ├── dart_surface.py    # [新·期1] 薄封装 flutter/surface_extract + flutter_detect（只读）
    ├── pub_deps.py        # [新·期1] 薄封装 flutter/pub_fetcher（只读）+ 敏感日志 grep（动作6）
    ├── regex_eval.py      # [新·期1] 白名单正则安全求值（动作8，3.5.2/3.5.3 线索）
    ├── jadx_semgrep.py    # [新·期1] scan 缓存只读探测（E1/R12，不自跑 jadx/semgrep）
    ├── taint.py           # [期2] 只读 flowdroid_adapter
    └── semantic.py        # [期3] LLM 窄口（branch/classify，禁 LLM↔LLM）
```

文件命名与需求 §7.2 一致；`runner.py / context.py / detectors.py` 是需求未指名的三个新增件，
必要性论证见 §8 design-craft 自检（第 1/4 条）。

**模块深度预算**（接口面 vs 藏住的复杂度，第 1 条判据「3-7 个概念」）：

| 模块 | 公开概念数 | 藏住的复杂度 |
|---|---|---|
| pack.py | 2（BaselinePack, BaselineRecord）+ load() | schema 校验、封闭枚举、交叉引用完整性、账本一致性 |
| surfaces/*.py | 每面 1 个函数 + SurfaceResult | 解析、脱敏、截断申报、zip-bomb 防护、归属分类、死代码图 |
| detectors.py | 3（Hit, DetectorOutcome, detect） | 11 类判定依据 × 11 面 facts 词汇的全部翻译 |
| matrix.py | 3（ItemVerdict, MatrixResult, evaluate_all） | 非对称规则、极性、W1~W6、退化、双 detector 合成、floor/proxy/3.7.5 特例、不变式 |
| report.py | 1（render） | 双章节、四格式、21 契约字段、SARIF 映射、章节② admission |
| runner.py | 1（run_baseline） | 工具解析、ctx 构建、面调度（每面恰一次）、期次门控、产物落盘 |

---

## 3. 核心接口定义

### 3.1 context.py — 样本上下文（建一次，处处只读）

```python
@dataclass(frozen=True)
class Toolchain:
    """find_tools 解析结果的快照。unavailable 的工具保留在表里（报告要如实呈现）。"""
    paths: dict[str, Path | None]        # aapt2/apksigner/apktool → 路径或 None
    versions: dict[str, str]             # describe_toolchain() 输出
    def get(self, tool: str) -> Path | None: ...
    def missing_reason(self, tool: str) -> str | None: ...
        # 错误即数据（实现定稿，取代早期 require() 草案）：缺失 → 返回 failed
        # 原因字符串（含 DEC-032 检索链说明），面塞进 SurfaceResult.failed；不 raise

@dataclass(frozen=True)
class ScanCacheProbe:
    """E1/R12：主功能 scan 产物的探测结果。baseline 永不自跑 jadx/semgrep。"""
    found: bool
    semgrep_results: Path | None         # <scan-out>/stage/semgrep/results.json
    jadx_sources: Path | None            # scan 缓存的 JADX 源码树根
    apk_sha256_match: bool               # 缓存属于同一 APK 才可用
    hint: str                            # 缺失时 = "先跑 ampkit scan <apk>"（进报告）

@dataclass(frozen=True)
class SampleContext:
    apk: Path
    apk_sha256: str
    tools: Toolchain
    flutter: FlutterTarget               # detect_flutter(apk)，只在这里调一次（§6.8 not_applicable 的唯一来源）
    scan_cache: ScanCacheProbe
    workdir: Path                        # <output>/stage/：apktool 树、pub 源码缓存（按 sha 键控，保可重放）
    limits: Limits                       # apk_zip.Limits 提升为全轨共用
    fetch_deps: bool                     # 网络开关（离线跑 → pub_deps 面按 G4 退化）

def build_context(apk: Path, output: Path, *, cache_dir: Path | None = None,
                  fetch_deps: bool = True) -> SampleContext: ...
    # 用户输入错误（APK 不存在/不可读）→ raise BaselineError（全轨唯一向上异常，见 §6）
```

**为什么单独成模块**：SampleContext 被全部 11 个面消费；若定义在 runner.py，
则 surfaces→runner 与 runner→surfaces 互为 import（环）。context.py 是环的解点，
且它自身拥有「一次性解析/探测」这块真实复杂度，不是浅模块。

### 3.2 pack.py — 加载即校验（L2）

```python
class PackError(Exception): ...          # schema 违规，fail-fast，不静默

class BaselinePack:
    @classmethod
    def load(cls, path: Path | None = None) -> "BaselinePack": ...
        # 校验清单（UT-01a/b/d/e，机器校验 §5.6 全项）：
        #  1. verdict_scale 键集 == {covered, 未检测, proxy, not_applicable, floor}（出现 partial → PackError，A10 代码级防线）
        #  2. len(items) == counts.record_count == 37
        #  3. 每条记录：judgment_basis ∈ 12 枚举（含 none，仅 3.1.7）；polarity ∈ {hit_is_risk, hit_is_safe, None}；
        #     tier ∈ 五档；phase ∈ {1,2,3,4, None}
        #  4. 交叉引用：evidence_surfaces ⊆ pack 面 id；witness_prereqs ⊆ {W1..W6}；degradations ⊆ {G1..G5}（悬空 → PackError）
        #  5. polarity 一致性：hit_is_safe_records（9 条清单）== 实际 polarity==hit_is_safe 的记录集
        #  6. proxy 记录（3.1.7）：proxy_of + proxy_strength 必填
        #  7. ground_truth 条目 kind ∈ {verdict, open, negative_assertion, methodology_reference}；
        #     verdict 类 expected ∈ {安全, 风险, 不适用}；账本计数与 counts.ground_truth_ledger 一致
        # 加载后不可变（frozen 视图）；matrix/report 不再做任何 pack 校验（校验只发生一次）

    records: list[BaselineRecord]                    # 37 条，pack 原始顺序（= 报告行序）
    def record(self, item_id: str) -> BaselineRecord: ...
    def records_for_phase(self, phase: int) -> list[BaselineRecord]: ...
    surface_specs: dict[str, SurfaceSpec]            # 11 面
    witness_defs: dict[str, str]                     # W1..W6 说明文本（报告引用）
    degradations: dict[str, DegradationSpec]         # G1..G5（detect/failed_surfaces/degraded_records/action）
    report_contract: dict                            # §8 字段清单 + detection_result_values
    revision: int                                    # pack_revision（R10② 报告须附）
    ground_truth_ledger: dict                        # 夹具 A 生成源（A17：禁止从 findings 反向回填）

class BaselineRecord:      # 照 ScenarioConfig 惯例：raw dict 之上的薄类型视图
    item_id: str; name: str; intent: str
    judgment_basis: str                              # "config + artifact" 拆为 ["config","artifact"]
    polarity: str | None; tier: str; phase: int | None
    evidence_surfaces: list[str]
    witness_prereqs: list[str]                       # D2：记录级裁剪子集
    degradations: list[str]
    detectors: dict                                  # 字面量清单（D19），detectors.py 的唯一判据来源
    report: dict                                     # 文案（risk_level/description/impact/remediation/method_variant…）
    ground_truth: list[dict]
```

### 3.3 surfaces — 取证契约（L3，slice1 已定型，仅补注册表）

`SurfaceResult`（已存在于 `surfaces/__init__.py`，**不改字段**）：
`state`（三态）· `facts`（面私有词汇）· `scope`（absence-witness 载荷）· `errors` · `truncated`。

新增两件事：

```python
# surfaces/__init__.py 追加
SurfaceFn = Callable[[SampleContext], SurfaceResult]

SURFACE_REGISTRY: dict[str, SurfaceFn] = {
    "apk_zip":      lambda ctx: apk_zip.scan_apk_zip(ctx.apk, ctx.limits),   # slice1 底层签名不动，测试不破
    "dex":          lambda ctx: dex_pack.scan_dex_pack(ctx.apk),
    "elf":          lambda ctx: elf.scan_elf(ctx.apk),
    "aapt2":        aapt2_nsc.scan_aapt2,
    "apksigner":    apksigner.scan_apksigner,
    "smali":        smali_ownership.scan_smali,
    "dart_surface": dart_surface.scan_dart_surface,
    "pub_deps":     pub_deps.scan_pub_deps,
    "jadx_semgrep": jadx_semgrep.scan_jadx_semgrep,
    "regex_eval":   regex_eval.scan_regex_eval,
    # 期2 "taint" / 期3 "semantic" 到时注册，runner/matrix 零改动
}

def run_surfaces(surface_ids: Iterable[str], ctx: SampleContext) -> dict[str, SurfaceResult]:
    """每面恰跑一次；任何未捕获异常 → failed("internal error: …")，绝不中断整轮（见 §6）。"""
```

**facts 契约表**（跨模块消费的 facts 键在此登记，是 surfaces↔detectors 的唯一共享词汇；
新增键必须更新本表，第 2 条「受控泄露」）：

| 面 | 被 detectors/matrix 消费的 facts 键 | 消费方 |
|---|---|---|
| apk_zip | `certificates[]`（kind=private_key/public_key/keystore）· `credentials[]`（已脱敏，含 caliber 分类键）· `urls[]` · `private_hosts[]` · `test_info[]` | 3.5.6 / 3.3.1 / 3.7.3 / 3.7.4 / 章节② |
| dex | `packed`(bool) · `verdict` · `invalid_dex[]` | 3.1.3 detector；W1 witness |
| elf | `all_abis_parsed`(bool) · `has_dart_snapshot_container` · `libs_without_stack_chk[]` · `anti_debug_hits[]` · `stripped_libs[]` · `libraries[]`(符号/字符串池) | 3.1.5 / 3.7.5 / 3.1.6；W3 witness |
| aapt2 | `min_sdk` · `debuggable` · `allow_backup` · `exported_providers[]`(含 permission) · `exported_receivers[]` · `nsc{resolved_by_resource_id, cleartext_global, cleartext_domains[], uses_cleartext_attr, absent}` | 3.7.6 / 3.7.1 / 3.7.2 / 3.4.3 / 3.4.6 / 3.5.4；W5 witness |
| apksigner | `v1`,`v2`,`v3`(bool) · `cert_subject` | 3.7.6 |
| smali | `decompile_ok`(bool) · `strings_index`(字面量→位置倒排) · `ownership{}`(命中→first/third_party:prefix) · `dead_classes[]`(new-instance 图) | presence 六项 / 3.3.2 / 3.5.5 / 3.4.6；W1 witness |
| dart_surface | `snapshot_flags{obfuscate,…}` · `surface`(DartSurface.to_dict) | presence Dart 侧 / 3.3.1 / 3.7.3；W2 witness |
| pub_deps | `deps_recovered[]` · `fetch_errors[]` · `log_call_index[]`(动作6 机制级预筛，dep#line + ±窗口，值脱敏) · `deps_unrecovered_count`/`mirror_error_count` | ⚠️ **rev6 起无任何记录消费其证据**（3.7.1 已撤 pub 层，内网镜像内容不作产品判据）；13 条记录仍声明本面，仅作门A/W4 的「面须 success」范围门；W4 witness |
| jadx_semgrep | `semgrep_facts[]`(source/sink/guard) · `cache_found` | 3.3.2 / 3.5.1 / 3.5.5 / 3.2.3 |
| regex_eval | `whitelist_regexes[]`(求值结果/拒绝原因) | 3.5.2 / 3.5.3 线索 |

新面（aapt2_nsc 等）的模块 docstring 必须含「FACTS CONTRACT」小节重复本表对应行
（第 7 条：接口抽象语义写在代码旁边）。

### 3.4 detectors.py — 观察层（L4）

```python
@dataclass(frozen=True)
class Hit:
    """一次正面观察。判定语义（这算风险还是安全）由 matrix 按 polarity 决定，Hit 不知道。"""
    record_id: str            # "3.3.1"
    detector: str             # 记录内 detector 名（3.7.1 = config_debuggable | artifact_sensitive_log；单 detector 记录 = basis 名）
    surface_id: str           # 产自哪一面（§6.7 归因：正面命中只需一面，必须知道是哪面）
    kind: str                 # "private_key" | "credential_crypto" | "credential_appsecret" | "weak_cipher" | "su_path" | "debuggable_true" | …
    location: str             # APK 相对路径 / smali 类名 / 资源 ID / file:line
    evidence_ref: str         # 脱敏指针（apk_zip.redact 惯例），永不含明文凭据值
    ownership: str            # "first_party" | "third_party:<prefix>" | "unknown"（§6.6 标注而非过滤）
    dead_code: bool = False   # 动作3（3.5.5：ZcyWebView$a 死 / HXWebViewClient 活）
    detail: dict = field(default_factory=dict)

@dataclass
class DetectorOutcome:
    record_id: str
    hits_by_detector: dict[str, list[Hit]]     # 双 detector 记录（3.7.1、期2 的 3.5.7）天然表达
    clues: list[Hit] = []                      # proxy 记录（3.1.7）专用：线索，不参与定案
    searched: dict = {}                        # 本记录 detector 实际搜过的范围（清单版本+条目数，R10② / W6 载荷）
    incomplete: str = ""                       # 判据未完整求值的诚实申报（INCOMPLETE_CRITERIA，AD-11）：
                                               # 挡负面结论、不挡正面命中；条目随 detector 成熟逐个移除

def detect(record: BaselineRecord, surfaces: dict[str, SurfaceResult],
           ctx: SampleContext) -> DetectorOutcome: ...
    # 按 record.judgment_basis 分发到 _DETECTORS 注册表；"config + artifact" → 两个求值器都跑，
    # hits 按 detector 名归组。求值器只读 facts 契约表登记的键 + record.detectors 的 pack 字面量。

_DETECTORS: dict[str, BasisDetector] = {
    "presence": ...,   # pack 字面量清单 × {smali.strings_index, elf.libraries.strings, dart_surface.surface, pub_deps 源码} 逐面匹配；
                       #   命中 → Hit(ownership=smali 归属表, dead_code=死代码图)；0 命中 → 空列表（R10④ 的降级由 matrix 做，不在这里）
    "artifact": ...,   # 按 record 分派到已分类 facts：3.5.6 读 certificates（private_key=Hit，public_key=只记不触发）、
                       #   3.3.1 读 credentials 且 kind 限 crypto caliber（A1：appSecret 类 → 章节② feed，不进 3.3.1）、
                       #   3.1.3 读 dex.packed（注意极性由 matrix 处理，这里 packed=True 也是 Hit——命中壳特征=hit_is_safe 的正面观察）、
                       #   3.1.5 读 elf.stripped/加固特征、3.7.3 读 urls、3.7.4 读 test_info、3.7.6 读 apksigner+aapt2.min_sdk
    "config": ...,     # aapt2 facts 直读：debuggable/allow_backup/exported provider 无 permission/registerReceiver 导出/NSC 三口径
                       #   （UT-02d 双向规则：无 NSC 时按 min_sdk ≥/< 24 决定平台默认，判定语义在此产 Hit 或产 negative-safe 输入）
    "absence": ...,    # 3.2.3 专用合取：敏感操作存在（SP 写入）∧ 保护 API 缺失（无 EncryptedSharedPreferences/无 SQLCipher）
    "pattern": ...,    # 3.3.2/3.5.1/3.5.5：jadx_semgrep facts + smali 归属 + 死代码标注（Hit.dead_code）
    "none": ...,       # 3.1.7：pack detectors 六组字面量 → 只产 clues
    "not_applicable": ...,  # 3.7.5：elf 全 _kDart* → 产 method_variant 输入；非 Flutter 分支查 __stack_chk_fail → Hit
    # 期2 "taint" / 期3 "branch","classify","structural" 到时注册
}
```

**为什么 detectors 独立于 matrix**（第 4 条：两种思维模型）：
detectors 回答「观察到了什么」（Hit 词汇、facts 翻译、pack 字面量求值——机制性知识，
期1 就有 7 类、37 条记录的分派细节）；matrix 回答「允许下什么结论」（非对称规则、极性、
witness——裁决性知识，与记录数无关、与面数无关）。合并成一个模块 ≈ 1200+ 行、
两种变更原因（新增记录 vs 修改裁决规则）搅在一起。既有代码的同构先例：
`guard_evaluators.py`（求值）与 `evidence_chain.py`(评分) 正是这样分的。

### 3.5 matrix.py — 裁决层（L5，全轨最深的模块）

```python
TIER_COVERED, TIER_UNTESTED, TIER_PROXY, TIER_NA, TIER_FLOOR = \
    "covered", "未检测", "proxy", "not_applicable", "floor"
RESULT_RISK, RESULT_SAFE, RESULT_UNDETERMINED, RESULT_UNTESTED, RESULT_NA = \
    "风险", "安全", "无法确定", "未检测", "不适用"          # == pack report_contract.detection_result_values

@dataclass(frozen=True)
class ItemVerdict:
    """37 行矩阵的一行。§8.1 的 11 字段 + §8.2 的 10 字段全部在此，report 只搬不改。"""
    record_id: str; name: str
    tier: str                        # 五档
    result: str                      # detection_result_values 之一
    judgment_basis: str; polarity: str | None
    conclusion_direction: str        # "positive_hit" | "negative_conclusion" | "clue_only" | "no_verdict"
    hits: list[Hit]                  # 正面证据（已脱敏、含 ownership 标注）
    surfaces_used: dict[str, str]    # {surface_id: 三态}（§8.2，逐面，不可用布尔）
    witnesses: dict[str, bool]       # 本记录 D2 子集的 W 评估结果
    absence_witness: dict | None     # result==安全 或 hit_is_safe 判风险时必填（搜索范围可复核），否则 None
    degradations: list[str]          # 命中的 G1..G5
    reason: str                      # 未检测/floor/not_applicable 的具体原因（§6.4：具体到需服务端/账号/双机/运行时）
    proxy_of: str | None; proxy_strength: str | None
    method_variant: str | None       # 3.7.5 必填（原方法/失效原因/外部依据）
    uncovered_note: str              # 「dart_surface 混淆 → Dart 侧可能漏检（已声明缺口，不影响本结论）」

@dataclass(frozen=True)
class MatrixResult:
    apk_sha256: str; pack_revision: int; toolchain: dict
    items: list[ItemVerdict]                 # 恰 37 条，pack 顺序
    counts: dict[str, int]                   # 五档计数，分母恒 37；proxy 附 strength 明细；structural 独立标签（期4）
    surface_states: dict[str, str]           # 全局逐面三态（报告附录）
    degradation_declarations: list[dict]     # §6.3 命中的退化 + 影响面 + 缺口声明
    vulnerability_feed: list[Hit]            # 章节② 输入（V1 类：kind=credential_appsecret / private_key 等，
                                             #   caliber 分流已在 detectors 完成——3.3.1 只收 crypto，其余进这里）

def evaluate_all(pack: BaselinePack, surfaces: dict[str, SurfaceResult],
                 outcomes: dict[str, DetectorOutcome], ctx: SampleContext) -> MatrixResult: ...
```

**单条记录裁决算法**（`_adjudicate`，全部裁决知识集中于此，别处不得复制）：

```
输入：record（pack）、outcome（detectors）、record 声明的面三态、ctx

step 0  期次门控：record.phase > 当前实现期（taint/semantic/structural 求值器未注册）
        → **运行期 tier=未检测**（实现定稿：pack tier 是记录潜能，运行期 tier 是本次
          实际达成；covered 计数只认真下了结论的行，§8.4 防冒充），
          result=未检测，reason="判定依据 <basis> 于期N 实现"（诚实出表，分母仍 37）
step 1  tier 特例分派（显式特例块，第 4 条）：
        floor          → result=未检测 + 具体 reason；构造上无法产出 安全/风险
        not_applicable → 3.7.5 条件翻转（G3）：ctx.flutter.is_flutter==False → 转 covered 路径；
                         否则 → result=不适用 + method_variant（外部依据文案来自 pack）
        proxy          → result=无法确定 + clues + proxy_of/strength；weak 强度产 安全 → raise（R7 代码级防线）
step 2  covered 路径：
        2a 任一 detector 有 Hit（dead_code=True 的 Hit 不算正面命中，但保留在行内标注）
           → conclusion_direction=positive_hit
           → polarity==hit_is_risk ⇒ result=风险；polarity==hit_is_safe ⇒ result=安全
           → 其余面 failed 不阻塞（§6.7），逐个写入 uncovered_note
        2b 0 Hit → conclusion_direction=negative_conclusion，须过三道门：
           门A 面完备：record.evidence_surfaces 中全部非 not_applicable 的面 state==success 且 !truncated
           门B witness：record.witness_prereqs（D2 子集）全 True（评估见下）
                 ∧ ¬outcome.incomplete（AD-11 判据完整性门：判据只搜了一部分时
                 负面不关闭——3.7.1 的 scope 三层〔rev6 撤出 pub 层后：assets JS /
                 smali Log.x / libapp 字符串池〕期1 一层都未实现，期间不得判「安全」）
           门C R10④：polarity==hit_is_safe 且 pack 字面量清单全局 0 命中 → 降 未检测（清单可能过期），
                     除非门A+门B 全满足才允许 风险（防护缺失）
           三道门全过 → hit_is_risk ⇒ result=安全（absence_witness 必填=各面 scope 聚合 +
                        清单版本 pack_revision + 条目数）；hit_is_safe ⇒ result=风险（同 witness 要求）
           任一门不过 → result=未检测 + reason（哪面 failed / 哪个 W 未满足 / R10④）
step 3  双 detector 合成（3.7.1；§3.5 记录内非对称）：
        任一 detector 有 Hit → 2a；全部 applicable detector 0 Hit 且 2b 三道门过 → 安全；否则未检测
```

**W1~W6 评估**（matrix 内部私有函数，输入只有面三态 + facts 契约键 + ctx，
**不依赖其他记录的裁决结果**——避免记录间排序耦合；W1 定义里的「3.1.3 判定结果」
等价为直接读 `dex.facts["packed"]` + `smali.facts["decompile_ok"]`）：

| W | 求值式 | 非 Flutter 样本时 |
|---|---|---|
| W1_dex_unpacked | `smali.decompile_ok ∧ ¬dex.packed` | 照常（与 Flutter 无关） |
| W2_dart_unobfuscated | `¬ctx.flutter.snapshot_flags["obfuscate"]` | **vacuous True**（dart 面 not_applicable 不得反阻塞 C5） |
| W3_all_abi_parsed | `elf.facts["all_abis_parsed"]` | 照常 |
| W4_deps_reachable | `pub_deps.fetch_errors == []` | vacuous True（同上） |
| W5_nsc_resolved | manifest 未声明 NSC → True（真空满足，minSdk 默认值规则归 3.5.4 detector）；声明了 → `nsc.resolved_by_resource_id` | 照常 |
| W6_scope_enumerated | record 全部 applicable 面 `usable`（success ∧ ¬truncated）∧ outcome.searched 完整 | 照常 |

**收尾不变式**（evaluate_all 返回前统一执行，一个收敛点）：

```python
def _enforce_invariants(result: MatrixResult) -> None:
    # I1: len(items) == 37 == counts 总和
    # I2: result==安全 ⇒ absence_witness 非空（验收门 2 / 完成标准 6）
    # I3: tier ∈ {floor, not_applicable} ⇒ result ∉ {安全, 风险}（验收门 3）
    # I4: proxy ⇒ proxy_of 与 proxy_strength 非空；strength==weak ⇒ result != 安全（R7）
    # I5: positive_hit 行 ⇒ hits 非空且每个 Hit.surface_id 在 surfaces_used 中为 success
    # 违反 → raise MatrixInvariantError（这是编程错误，不是样本错误；不允许降级为警告）
```

### 3.6 report.py — 呈现层（L6）

```python
@dataclass
class ReportModel:
    """中间模型：章节内容只在这里组装一次，四格式渲染器只做格式转换（UT-14c 一致性的结构保证）。"""
    header: dict                          # apk/sha256/pack_revision/toolchain（describe_toolchain 输出）
    matrix_rows: list[ItemVerdict]        # 章节①：37 行，全出，豁免 admission gate
    tier_counts: dict                     # 五档计数 + 「仍需人工 N」；禁止 % KPI（A8/A9）；分母恒 37
    vulnerabilities: list[VulnRow]        # 章节②：vulnerability_feed 过 report_admission gate 后
    surface_states: dict[str, str]        # 附录：逐面三态
    degradations: list[dict]              # 附录：退化声明 + 未覆盖面
    witnesses_appendix: list[dict]        # 附录：每个负面结论的搜索范围（可复核性，验收门 2）

def render(matrix: MatrixResult, pack: BaselinePack, ctx: SampleContext,
           output: Path) -> dict[str, Path]:
    # → {"markdown": …, "html": …, "json": …, "sarif": …}
    # 行渲染单一函数 _render_row(item, pack_record) → 21 契约字段 dict；md/html/json 共用，
    # sarif 经固定映射表（tier/result → level/kind；floor/proxy/未检测/不适用 映射为 note 或
    # kind=review，结构上不可能表达 safe 语义——E2E-04）
    # 章节②：逐条过 report_admission（severity 门 + ownership 门）；章节①：0 过滤（IT-13）
```

**2.1.7 模板轮（呈现层改造，verdict/pack/账本零变化）**：合规报告采用漏洞轨报告模板形态，四项拍板在案（`docs/test-plan-2.1.7-report-template.md`）：

1. **md 逐项明细 finding 块化**：`### 编号 · 名称`（头部 bullets：危险等级/检测结果/判定依据）→ `#### 描述与影响` → `#### 证据` → `#### 修复建议`——漏洞轨 `_render_finding_block` 的模板结构；37 行矩阵表/章节②/附录A/B/C 保留。
2. **危险等级三态** `_DANGER_BY_RESULT`：风险→不安全、安全→安全、无法确定/未检测/不适用→未判定。**呈现别名**（单一映射，值是已定 检测结果 的确定性函数，无独立数据源，不得反向影响裁决）；json 行的契约字段 `风险等级`（§8.1 pack 值）原样保留，两字段并存。
3. **无 CVSS、无动态段**：漏洞模板的 CVSS 评分位与证据四小节（代码片段/Source→Sink/API 追踪/运行时截图）不引入——合规轨无对应数据，W2/W3 防回归锚定。
4. **HTML 全模板对等**（新增 `report_html.py`，`report.py::_to_html` 只剩薄调用）：cover/nav/overview 指标卡/五档分布条/清单表（搜索+档位筛选）/详情卡/traceability/print CSS 自 `scripts/render_html_report.py` 移植，三档色系换五档色系；与漏洞轨渲染器的差异——直吃 ReportModel（不读盘）、traceability 不放证据包路径（AD-10）。

**AD-10 收敛**：报告侧 toolchain（header 与逐行 `工具输出摘要`）改**版本-only**；matrix.json 仍落 `{path, version}`（E2E diff 输入 + 工具漂移取证需要路径）。report.json `schema_version` v1→**v1.1**（行字段形状变化如实申报）。

**可重放性（验收门 4）作为设计约束**：ReportModel 及四产物内容**不含时间戳/scan_id/绝对路径**；
生成时间只写入 `summary.json`（列入 E2E-09 L5 volatile 归一化清单）。所有集合有序
（记录=pack 序、Hit 按 (surface_id, location) 排序、dict 按插入序）。pub 源码缓存按
(name, version) 键控落 workdir，第二次跑离线也字节一致。

### 3.7 runner.py + cli.py — 编排与入口（L0/L1）

```python
# runner.py
class BaselineError(Exception): ...       # 用户输入级错误（CLI 捕获 → 退出码 2）
                                          # 实现定稿：定义在 context.py（build_context 抛出点），
                                          # runner/baseline.__init__ re-export —— 避免 context↔runner 环

def run_baseline(apk: Path, output: Path, *, pack_path: Path | None = None,
                 cache_dir: Path | None = None, fetch_deps: bool = True,
                 phase: int = 1) -> dict:  # 返回 summary（counts + 产物路径）
    pack = BaselinePack.load(pack_path)
    ctx = build_context(apk, output, cache_dir=cache_dir, fetch_deps=fetch_deps)
    records = pack.records                      # 恒 37 条（期次门控在 matrix step 0，报告永远满行）
    surface_ids = 已注册面 ∩ records 声明面的并集   # 未注册面（taint/semantic）不跑，matrix 如实降级
    surfaces = run_surfaces(surface_ids, ctx)     # 每面恰一次；apktool/aapt2 产物落 ctx.workdir 复用
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in records}
    matrix = evaluate_all(pack, surfaces, outcomes, ctx)
    paths = render(matrix, pack, ctx, output)
    write_json(output / "matrix.json", matrix)    # 机器可消费（夹具 A diff 的直接输入）
    return summary(matrix, paths)
```

```python
# cli.py 追加（A7 已验证与 scan/scan-flutter 完全独立）
baseline = subparsers.add_parser("baseline", help="37-item compliance baseline matrix (DEC-034)")
baseline.add_argument("apk", type=Path)
baseline.add_argument("--output", type=Path, default=None)     # 复用 _resolve_output
baseline.add_argument("--pack", type=Path, default=None)       # 默认 baseline-pack.json
baseline.add_argument("--cache-dir", type=Path, default=None)  # E1：scan 缓存探测提示
baseline.add_argument("--no-fetch-deps", action="store_true")  # 离线跑（G4 退化路径）
# main(): if args.command == "baseline": return _run_baseline(args)
#   BaselineError → stderr + 退出码 2；成功 → 打印五档计数一行 + 报告路径
```

**数据流走向显式声明（IT-10 要求）**：baseline 的 37 行矩阵与章节② **不流经**
`union_aggregator` / `evidence_chain`——五档值域与 6 级 verdict「并行且不互通」（§3.2），
矩阵行不是 finding，无 dedup 语义。§7.3 对这两个文件的 `not_applicable` 改动仍按需求执行
（special verdict、不参与 max 归并），定位是**防回归保险**：保证未来任何 baseline fact
若进入共享 verdict 链时不破坏 R3；UT-16a/IT-10 按此口径测。

---

## 4. 既有文件最小改动清单（A6：只加不改语义）

| 文件 | 改动 | 幅度 |
|---|---|---|
| `cli.py` | `baseline` subparser + 一条 `args.command` 分支 + `_run_baseline()` | ~40 行，纯增 |
| `union_aggregator.py` | `VERDICT_ORDER` 追加 `"not_applicable"` 于 `inconclusive` 旁；新增 `SPECIAL_VERDICTS = {"inconclusive", "not_applicable"}`；dedup max 归并跳过 special（不压真实 finding、自身不被吞，R3/UT-16a） | ~10 行 |
| `evidence_chain.py` | verdict 特殊值映射表加 `"not_applicable": -1`（与 inconclusive 同级） | ~2 行 |
| `report_admission.py` | ① `not_applicable` 中文标签；② 模块 docstring 显式声明 severity/ownership 门**只作用于漏洞清单章节**，合规矩阵豁免（§6.6/§8.3）；`THIRD_PARTY_PREFIXES` 被 baseline import（只读，UT-04c） | ~8 行 |
| `pipeline.py:1509` | 注释 DEC-028 → DEC-034（期0 已定，只改注释不改行为） | 1 行 |
| `decision_log.md` | 追加 DEC-034（六件事，§12.1） | 文档 |
| `baseline/__init__.py` | docstring 修正 + re-export run_baseline（§9 bug-1） | ~20 行 |
| `baseline/find_tools.py` | 删 `find_apkid`（§9 bug-3） | −12 行 |
| `baseline/surfaces/dex_pack.py` | `SURFACE_ID = "dex"`（§9 bug-2） | 1 行 |
| `baseline/surfaces/__init__.py` | 追加 SurfaceFn / SURFACE_REGISTRY / run_surfaces | ~40 行 |

**零改动**（IT-11 git-diff 断言，按 commit range）：`flowdroid_adapter.py` · `flutter/*` ·
`pipeline.py`（除上述注释行）· `scenario-pack.json` · `full_validation.py` · `scenario_pack.py`。

---

## 5. 错误处理策略（一个错误一个收敛点）

| 错误类别 | 收敛点 | 策略 |
|---|---|---|
| 用户输入（APK 缺失/不可读/输出目录不可写） | `build_context` → `BaselineError` | 全轨唯一向上异常；cli 捕获 → stderr + exit 2 |
| pack schema 违规 | `BaselinePack.load` → `PackError` | fail-fast，加载即校验，下游永不复查（第 5 条：把错误定义掉——校验过的 pack 里不存在非法档位） |
| 工具缺失/超时/解析失败 | 各 surface 内部 → `SurfaceResult(failed, reason)` | **错误即数据**：不抛异常，三态承载；报告如实呈现（slice1 已是此惯例） |
| surface 代码 bug（未预期异常） | `run_surfaces` 的 per-surface catch-all → `failed("internal error: …")` | 单面崩溃不得拖死 37 项整轮；stderr 记 traceback |
| 网络失败（pub 镜像） | `PubFetcher.errors` → pub_deps 面 failed/部分成功 | G4 退化声明；离线开关 `--no-fetch-deps` 让用户**预先**选择而不是运行中报错 |
| scan 缓存缺失（E1） | `ScanCacheProbe.found=False` → jadx_semgrep 面 failed + hint | 明确提示先跑 `ampkit scan`；非对称规则保正面命中不受阻塞（IT-05） |
| 裁决不变式违反 | `_enforce_invariants` → `MatrixInvariantError` | 这是编程错误不是样本错误：raise，不降级为 warning |
| 渲染层发现「无 witness 的安全」 | 不应到达（matrix 已拦）；report 保留最后断言 | 双保险但语义单一：报告层的断言只 raise，不自作主张改档位 |

反例检查（第 5 条反面信号）：全轨**没有**「同一异常逐层 catch 再抛」的位置——
surface 层把错误转成数据后，runner/matrix/report 无 try-catch 链。

---

## 6. 关键设计决策记录（含否决项)

| # | 决策 | 否决的替代方案 | 理由 |
|---|---|---|---|
| AD-1 | detectors 与 matrix 分层（观察 vs 裁决） | 全放 matrix.py | 两种变更原因（记录数增长 vs 裁决规则演进）；先例 guard_evaluators/evidence_chain；合并后 >1200 行 |
| AD-2 | Hit 由 detectors 产出并携带 (record_id, detector, surface_id) | surfaces 直接按记录打标 | caliber/归属判定是判定语义（A1：appSecret ≠ crypto 密钥），surface 只做提取分类；否则 3.3.1 的口径知识泄进 apk_zip |
| AD-3 | witness 从面 facts 求值，不依赖其他记录的裁决结果 | W1 读 3.1.3 的 ItemVerdict | 消除记录间排序耦合；`dex.packed ∧ smali.decompile_ok` 与「3.1.3 判定」语义等价 |
| AD-4 | W2/W4 在非 Flutter 样本上 vacuous True | 一律按面状态求值 | 否则非 Flutter APK 全线未检测，直接违反 C5（完成标准 12） |
| AD-5 | 未实现期次的记录 → 未检测 + reason，报告恒 37 行 | 只出当期记录 | 出表率恒 100% 且分母 37 不变（§3.1）；「未检测」语义本就是「无法定案」 |
| AD-6 | baseline 不流经 union_aggregator/evidence_chain；not_applicable 改动定位为防回归保险 | fact verdict 直接进共享链 | 五档与 6 级 verdict 不互通（§3.2）；矩阵行无 dedup 语义；IT-10 要求显式声明走向 |
| AD-7 | SURFACE_REGISTRY + DETECTORS 双注册表即期2/3 扩展点 | 插件框架/动态发现 | 期次是已承诺需求非假想（第 8 条：只在当下确有复杂度上投资）；加一个面=加一个模块+一行注册 |
| AD-8 | slice1 底层函数签名不动，registry 用 lambda 适配 ctx | 全面改签名为 scan_X(ctx) | 40 个测试不破、投资最小；新面直接收 ctx |
| AD-9 | ReportModel 中间模型，四渲染器只转格式 | 每格式独立组装 | UT-14c「内容一致」的结构保证；字段逻辑只写一遍 |
| AD-10 | 产物内容零时间戳，volatile 只进 summary.json | 归一化清单兜底 | 可重放（验收门 4）在构造上成立，E2E-09/10 的 diff 不需要归一化矩阵产物 |
| AD-11 | `INCOMPLETE_CRITERIA` 判据完整性申报：detector 未完整实现记录判据时显式申报，matrix 挡其负面结论（不挡正面命中） | 让部分实现的 detector 静默走三道门 | 由 I5 不变式抓出的真实缺陷类（3.4.6 误用 manifest 判据 / 3.7.1 四层只实现一层）：没有这道门，判据只搜一部分的记录会把「安全」在白名单里关掉——§6.1 要防的错误的镜像。表驱动，条目移除 = detector 成熟的显式里程碑 |

---

## 7. 与测试计划的对齐

模块 ↔ 测试文件映射（测试文件规划沿用计划 §7.2，不改名）：

| 测试文件 | 覆盖的本设计模块 |
|---|---|
| test_baseline_pack.py（UT-01） | pack.py（含 PackError 各分支） |
| test_baseline_surface_aapt2.py（UT-02/03） | aapt2_nsc.py · apksigner.py |
| test_baseline_surface_smali.py（UT-04） | smali_ownership.py + detectors.py 的 presence 求值器（UT-04e 实测对象是 detector，测试位置从计划） |
| test_baseline_surface_dart.py（UT-05/06） | dart_surface.py · pub_deps.py · regex_eval.py |
| test_baseline_matrix.py（UT-07~13） | matrix.py（裁决/witness/不变式）+ detectors.py（Hit 归组） |
| test_baseline_report.py（UT-14） | report.py |
| test_baseline_verdict_compat.py（UT-16/IT-10） | union_aggregator/evidence_chain 最小改动（AD-6 口径） |
| test_baseline_integration.py（IT-01~13） | runner.py + 跨层契约（facts 契约表即 IT-02 的断言源） |
| test_baseline_e2e.py（E2E-01~13） | cli → runner 全链 |
| test_baseline_slice1.py（37 例，不动） | apk_zip/dex_pack/elf/find_tools（AD-8 保签名） |

三条核心语义的三层落点（计划 §1 表）在本设计中的结构保证：
非对称规则=matrix step 2a/2b 单一实现；三态=SurfaceResult（已定型）+ surfaces_used 透传；
记录级 polarity=matrix 按 record.polarity 分派，detectors 无极性知识（想污染都没有入口）。

---

## 8. design-craft 八条自检

| 条 | 自检结论 |
|---|---|
| 1 模块深度 | 每模块公开概念 ≤3（§2 深度预算表）；matrix 以 1 个函数藏住全部裁决规则。detectors/matrix 的拆分以「两种变更原因」论证（AD-1），非为拆而拆 |
| 2 信息隐藏 | 跨模块词汇只有 4 个：SurfaceResult（已定型）、facts 契约表（§3.3，登记制）、Hit/DetectorOutcome、ItemVerdict/MatrixResult。pack 字面量的消费者只有 detectors。改 apktool 缓存策略/ELF 解析细节，matrix 与 report 零改动 |
| 3 抽象分层 | 六层各有独立名词（意图/编排/真相/取证/观察/裁决/呈现）；无透传层——runner 不是把 cli 参数原样下传，它做工具解析、ctx 构建、面调度、期次门控四件实事；复杂度下压：report 拿到的 ItemVerdict 已含全部 21 契约字段 |
| 4 内聚分离 | 裁决三要素（非对称/极性/witness）同址 matrix._adjudicate；特例（floor/proxy/3.7.5 翻转/双 detector）集中在 step 1/3 显式特例块，不与通用路径交错；观察与裁决分离（AD-1） |
| 5 错误处理 | §5 全表：一个错误类别一个收敛点；surface 层「错误即数据」使 runner 以下零 try-catch 链；不变式在构造上不可表达（floor 行的 result 生成路径里不存在「安全」分支） |
| 6 命名 | 全轨 baseline 零 compliance（IT-01 grep 断言）；SURFACE_REGISTRY 键 == pack 面 id == 模块 SURFACE_ID（三者强制一致，§9 bug-2 是违例修复）；文件名沿用需求 §7.2；`未检测` 等中文档位值收敛为常量（TIER_UNTESTED），不散写字面量 |
| 7 注释 | 每个新面模块 docstring 必含 FACTS CONTRACT 小节；matrix._adjudicate 每 step 注释需求条款号（§6.7/D2/R10④）；slice1 的「为什么」型注释惯例（默安翻车案例内联）延续 |
| 8 战略式设计 | 投资点=4 个共享词汇 + 双注册表（期2/3 零框架接入，AD-7）；不做的事：插件框架、surface 基类、抽象 factory、blutter 预埋（O3 押后）、structural 提前实现（期4 由用户决定）。slice1 三处战术遗留（§9）在本次设计中一并清偿而非绕过 |

---

## 9. 开工即修的三处既有缺陷（调研中发现）

| # | 位置 | 问题 | 修复 |
|---|---|---|---|
| bug-1 | `baseline/__init__.py:6,22-27` | docstring 停留在 A12/A13/A14 之前：「39 records」「field-level polarity」「10 条 hit_is_safe 含 3.1.2a/3.2.3」——与 pack revision 2（37 条/记录级/9 条，3.2.3=hit_is_risk）矛盾，注释已成谎（第 7 条反面信号） | 按现行口径重写；这是轨道门面 docstring，误导成本最高 |
| bug-2 | `baseline/surfaces/dex_pack.py:34` | `SURFACE_ID = "dex_pack"` ≠ pack `evidence_surfaces[].id = "dex"`。SurfaceResult docstring 明言 surface_id 必须匹配 pack id；matrix 按 id join 时 dex 面会**静默丢失** → W1/3.1.3 全链失效 | 改 `"dex"`；run_surfaces 加启动断言：registry 键集 == pack 面 id 集（已实现期次内），杜绝同类漂移 |
| bug-3 | `baseline/find_tools.py:136-155` | `find_apkid` + `_FINDERS["apkid"]`——apkid 面已被 B3 砍（pack 11 面无 apkid，`grep apkid baseline-pack.json` = 0 命中），死代码（第 8 条 YAGNI 遗留） | 删除；describe_toolchain 输出随之少一行（无消费方，安全） |

另有 pack 数据卫生问题（非代码，随期1 第一次 regen 一并处理，IT-16 加守护）：
3.7.1 `name_method_mismatch_note` 仍写「拆为 3.7.1a+3.7.1b」（A12 已合一）；
3.7.6 `shares_evidence_with: "3.1.2b"`（记录已砍）；全部记录残留 `aggregates_to: null`（A12 已撤字段）。

---

## 10. 期1 实施顺序（对齐需求 §14.2，叠加本设计的依赖关系）

```
0. §9 三处缺陷修复 + registry/断言（半天，先清地基）
1. pack.py + test_baseline_pack.py（UT-01 全套）        ← 一切消费方的前置
2. context.py + runner.py 骨架（跑通 3 个 slice1 面 → 空 matrix 桩 → 出 JSON）
3. surfaces: aapt2_nsc → apksigner → smali_ownership → dart_surface/pub_deps → jadx_semgrep → regex_eval
   （每面伴随 UT；aapt2/smali 是重头，smali 依赖 apktool 缓存设计）
4. detectors.py（presence → artifact → config → pattern → absence → none/not_applicable 特例）
5. matrix.py（_adjudicate + witness + 不变式；UT-07~13 全表驱动）
6. report.py（ReportModel → md → json → html → sarif；UT-14）
7. cli.py 接入 + 既有文件最小改动（union_aggregator/evidence_chain/report_admission + UT-16）
8. 集成/E2E（IT-01~13、E2E-01~13）+ 夹具 A/B（B 含 AndResGuard 步骤，不得删）
9. DEC-034 入 decision_log + pipeline.py:1509 注释修正 + CLAUDE.md 更新
```

每步收口判据：`pytest tests/ -v` 全绿 + `ampkit scan` 输出与 main 基线字节一致（E2E-09 持续守护，
不是最后才验）。

---

## 11. 落码判定指南（代码放哪 / 用什么模式 / 分层守则）

期1 开工期间每个新函数落码前过一遍本节。判定的总纲只有一句：
**按「这段代码拥有哪种知识」放置，永远不按「它在流程里第几步执行」放置**（design-craft 第 2 条）。

### 11.1 模块归属：五问决策树

```
Q1  它是判据「内容」还是判据「机制」？
    内容（字面量清单/阈值/文案/期望值）──→ baseline-pack.json（数据，不是代码，D19/R10①）
    机制（怎么搜、怎么解析、怎么合成）  ──→ 继续 Q2
Q2  它需要知道「当前在处理哪条记录（3.x.y）」吗？
    不知道，只看 APK 本身               ──→ surfaces/*（取证）
    知道，但只回答「命中了没有」        ──→ detectors.py（观察）
    回答「允许下什么结论」              ──→ matrix.py（裁决）
Q3  它的产出物是什么？
    事实（facts/scope）                 ──→ surfaces
    命中（Hit）                         ──→ detectors
    档位+结果（ItemVerdict）            ──→ matrix
    字段/格式（章节、SARIF level）      ──→ report.py
Q4  它是多个面共享的一次性解析/探测吗？
    是（工具路径、flutter 检测、scan 缓存、apktool 树）──→ context.py / runner.py
Q5  它是某一外部工具的格式细节吗？
    是（NSC xmltree、PEM 段、ELF 节区、smali 语法）──→ 对应 surface 模块的私有函数，不出模块
```

**判例表**（本项目真实争议点，照此归类）：

| 代码 | 归属 | 依据 |
|---|---|---|
| su 路径 / 壳特征 / 弱算法清单 | pack `items[].detectors` | Q1 内容（R10①：改清单不发版） |
| 用清单对 smali 字符串索引做匹配 | detectors（presence 求值器） | Q1 机制 + Q2 需读 record.detectors |
| apktool 反编译、建字符串倒排、归属标注、死代码图 | surfaces/smali_ownership | Q2 不知道记录，纯取证 |
| `dead_code=True` 的 Hit 不算正面命中 | matrix step 2a | 这是裁决语义，不是观察语义 |
| caliber 分流（appSecret→章节②，crypto 密钥→3.3.1） | detectors（artifact 求值器） | A1 是判定口径知识；surface 只做「明文凭据」提取分类 |
| `W1 = smali.decompile_ok ∧ ¬dex.packed` | matrix 私有 `_check_witnesses` | witness 是裁决许可的一部分（AD-3） |
| `detect_flutter()` 调用 | context.build_context，仅一次 | §6.8：not_applicable 的唯一来源，多处调用=多个真相 |
| 凭据脱敏 `redact()` | surfaces/apk_zip（已有） | 脱敏属于事实生产——facts 里从源头就不许有明文 |
| 五档计数、「仍需人工 N」 | matrix（counts）；report 只搬 | 计数是裁决产物；report 重算=两处真相 |
| SARIF level 映射表 | report.py | 纯呈现词汇 |
| 时间戳 | 只进 summary.json | AD-10 可重放约束 |
| THIRD_PARTY_PREFIXES | import 自 report_admission（只读） | 归属边界知识属主轨，复制=漂移（UT-04c） |

**放错位置的反面信号**（review 时 grep 级检查）：

- surface 模块里出现 `record_id` / `"3.x.y"` 字面量 → 记录知识泄进取证层；
- detectors/matrix `import surfaces.apk_zip` 等具体面模块 → 越过 SurfaceResult 词汇，facts 契约表失效；
- report.py 里出现 `polarity` / `witness` 的 if 分支 → 裁决逻辑上浮；
- 同一份字面量清单在代码与 pack 各存一份 → IT-04 必挂，删代码侧；
- matrix 之外任何地方构造 `result="安全"` 字符串 → 不变式 I2 失去单一收敛点。

### 11.2 设计模式：用什么、不用什么

**采用**（全部有库内先例，第 6 条一致性；不引入库内没有的新概念）：

| 模式 | 落点 | 先例 / 理由 |
|---|---|---|
| 注册表（dict + 一等函数） | `SURFACE_REGISTRY`、`_DETECTORS` | 期2/3 唯一扩展点：加一个模块+一行注册（AD-7） |
| 薄类型视图（typed view over raw dict） | `BaselineRecord` | 照 `scenario_pack.ScenarioConfig`；pack 是唯一真值，不复制字段进 dataclass |
| 错误即数据（Result 对象） | `SurfaceResult` 三态 | 失败是预期路径，跨层不用异常控制流；slice1 已定型 |
| 中间表示 + 多渲染器 | `ReportModel` → 4 格式 | 内容组装一次，UT-14c 一致性的结构保证（AD-9） |
| 不可变值对象（frozen dataclass） | `Hit`、`ItemVerdict`、`SampleContext` | 跨层传递安全；裁决产物可哈希可 diff（夹具 A） |
| 适配器（lambda 包装） | registry 适配 slice1 旧签名 | 最小迁移，40 测试不破（AD-8） |

**明确不用**（每一个都是被否决过的诱惑，第 8 条 YAGNI）：

| 不用的模式 | 诱惑场景 | 否决理由 |
|---|---|---|
| ABC / 抽象基类 `BaseSurface` | 「11 个面该有个基类」 | 函数签名 `scan_X(ctx)->SurfaceResult` 已同构；ABC 只添仪式感。期3 semantic 面若出现有状态生命周期再议 |
| 插件框架 / 动态发现 / entry_points | 「面要可扩展」 | 面 id 集合由 pack 封闭声明（11 个），dict 注册表即开放-封闭 |
| Visitor / 双分派 | 「basis × surface 组合爆炸」 | 两级 dispatch 表已消化；visitor 层级是为不存在的变化维度付费 |
| 单例 / 全局 ctx | 「SampleContext 到处传很烦」 | 显式参数是 slice1 测试能用 tmp_path 微夹具的前提 |
| 责任链 | 「非对称规则像一串过滤器」 | 它是一个函数里的三道门（step 2b），链式化把一处知识撒成 N 处 |
| God class `BaselineEngine` | 「runner 再长点也无妨」 | runner 只做编排；裁决/取证/呈现三种变更原因必须分居 |

**模式准入判据**：一个模式值得引入 = 库内已有先例，**或** 需求已承诺 ≥2 个真实变体
（taint/semantic 是承诺变体，所以注册表成立）。为「将来可能」引入的抽象一律不进。

### 11.3 分层守则（七条）

1. **依赖向下、DAG 无环**。共享词汇类型放在环的解点：`SampleContext`→context.py、
   `SurfaceResult`→surfaces/__init__、`Hit`→detectors.py。新 import 造成环 = 类型放错层，
   先挪类型再写代码。
2. **每层一个思维模型，层间只递完整产物**：facts → hits → verdicts → model。
   任何层不得越层取原料（report 不读 facts，matrix 不碰 APK 字节）。
3. **函数调用只发生在相邻层；数据可以贯穿**。pack 记录作为数据可一路传到 report
   （取 `report.*` 文案），但 report 不回调 pack 的加载/校验逻辑。
4. **复杂度向下压**：polarity、witness、非对称规则的知识全部压在 matrix 一层，
   runner 与 report 因此保持「短且好读」（第 3 条判据：上层比下层短）。
5. **每层可独立测试，不依赖下层实现**：detectors 测试喂手工 `SurfaceResult`，
   matrix 测试喂手工 `DetectorOutcome`，report 测试喂手工 `MatrixResult`——
   UT-07~13 能表驱动 37 条记录正是这条守则的红利。写测试时发现必须 mock 下层内部
   函数 = 分层被刺穿的信号。
6. **只读库是层的「外来语」**：`flutter/*`、`flowdroid_adapter`、
   `report_admission.THIRD_PARTY_PREFIXES` 只 import 不修改、不 monkeypatch、不复制清单
   （IT-11 按 commit range 做 git-diff 断言）。
7. **期次是横向扩展，不是纵向加层**：期2/3 = 新增面模块 + detector 注册 + pack `phase`
   字段消费，matrix 裁决算法与五档值域是封闭集，永不因期次改动。若某期需要改
   `_adjudicate`，说明该期需求动的是裁决语义 → 先回需求文档出决策，再动代码。

### 11.4 双证据晋级通则（rev9，2026-10-09 用户拍板 OPS-1）

> hit_is_safe 记录（防护存在性，9 项）判「安全」的**证据门槛**。灵感源 =
> reverse-skill R4* 双证据晋级规则（`reverse-skill/skills/ops/analysis-decision-framework.md:45`）；
> 活体根因 = 10-08 三 App 假安全报障（孤立日常词 any-match 静默垫「安全」）。

**门槛（满足其一才可判「安全」，否则停「未检测+缺口声明」）**：

1. **≥2 条独立证据线**——不同面、不同机理（如 smali API 形态 × elf 意图信号）；
   同面同机理的两处命中算 1 条
2. **1 条强证据**，强 = 以下任一：
   - **per-file 形态合取**（判据 API × 意图信号/值域，同文件）——rev8 R1
     `self_check_verbs` 合取与 B-lite 共现、rev9 `_api_value_conjunction_hits` 即此形态
   - **高特异性字面量**（厂商 so 名、root 路径族、su 检测表——误报概率可忽略）
   - **判据本身即形态判据**（如 3.1.3 root-dex 魔数）

**弱证据** = 低特异性字面量 any-match（build 值 'unknown'/'sdk'、命令名
'which'/'mount'、短 token）——单线命中**不得定「安全」**。hit_is_safe 的致死
方向是「误报防护→假安全」（漏报只是假风险/噪音），故窄读的漏杀是保守方向。

**机械落点**：词级分档清单（值域词/泛读 API vs 强检测词/高特异性清单）在
detectors.py 的 frozenset（`_CONJUNCTION_*_KEYS` / `_STRONG_DEBUG_API_WORDS` 等）。
**I7 不变式延后**（拍板明示）：等 rev9 词汇表稳定后，下一车把「单弱证据支撑
的 hit_is_safe 安全判定 → 阻塞降未检测」做成 matrix 结构断言（I1~I6 同族；
同车做易过挡，W4 削弱前科 `matrix.py`——词汇表先于守卫）。

**判例**：3.1.4 mshield `isDebuggerConnected` 单 ref = 强检测词 → 安全 ✓；
3.1.8 umeng `Build.MODEL` 读 × 同文件 'sdk' 串 = 合取 → 计入（文件级代理，
已知局限：不证明值域串用于检测判定——假风险方向保守，指令级数据流留动态轨）；
3.1.8 孤立 'sdk'（无 API）= 弱证据单线 → 排除 ✓（10-08 根因）。
