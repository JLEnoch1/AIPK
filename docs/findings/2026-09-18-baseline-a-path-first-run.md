# A 路径真值回归 — 首跑取证记录（2026-09-18）

**文档身份**：E2E-02/03 A 路径执行证据（checklist A 项的引用件）
**样本**：gpcclient 4.80.1（`1__prod__ONLINE__testing_main_20260421__20260422174319.apk`，93,274,034 B，sha256 `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63` —— 与夹具 A primary_sample 逐位一致，验真通过）
**执行机**：zcy macOS 开发机（ANDROID_HOME → SDK build-tools 37.0.0；apktool 3.0.2；内网 pub 镜像直连）
**红线 4 声明**：首跑 3 项账本失败，全部按「修 scanner 不修夹具」处置——夹具与 pack 真值零改动。

---

## 首跑（run-1，2026-09-18 15:16-15:52，pytest-61，产物已随 pytest tmp 轮转）

**scan 前置（E1，static-m0）**：jadx 27,703 源文件 ✓ · semgrep 31,592 facts ✓ · CHA 6,858,665 边（312.9s）✓ · graph-gate PASSED（coverage 0.886）

**baseline 九面全 success**（aapt2/apk_zip/apksigner/dart_surface/dex/elf/jadx_semgrep/pub_deps/smali）

**账本 diff：15 条中 12 一致，3 失败**：

| 项 | 实得 | 期望 | 根因（真机取证确认） | 修复 commit |
|---|---|---|---|---|
| 3.5.4 | 安全 | 风险 | aapt2 build-tools 37 渲染格式三代差异：属性名带完整 URI 前缀（`http://schemas.android.com/apk/res/android:allowBackup`）、布尔裸渲染 `=false`、badging 键 `minSdkVersion:`（非 `sdkVersion:`）、资源行无包前缀无尾冒号 → manifest/NSC 事实全体漏读 → nsc.absent 误判 → W5 真空满足 → 负面误关 | `098535f3`（local-name 匹配 + 双格式解析 + 3 个 bt-37 golden 测试；真机复验 `0x7f150008→res/4u.xml→cleartext_global=True`，默安假阴性复现防线在真实 AndResGuard 937 随机名样本上生效） |
| 3.7.2 | 风险 | 安全 | 同上：`allowBackup=false` 被读成「未声明→平台默认 true」 | `098535f3`（真机复验 allow_backup=False） |
| 3.7.1 | 未检测 | 风险 | 三连：① Clash 系统代理拦截内网镜像 → SSL UNEXPECTED_EOF（G4 误报）② PubFetcher 默认 max_bytes=2MB 截断 + EOFError 不在其捕获列表（镜像限流断流实锤）③ 合取窗口过严——真值形态 `print('🛸$res')` 行内无敏感字样（access_token 在相邻 getTokenInfo 行） | `098535f3`（no_proxy 按 dep.pub_host 数据驱动置入 + 构造参数 16MB/4s + per-dep 容器化 + ±5 行窗口合取；真机复验 flutter_official_webview-2.8.7 恢复 490,707 chars，L1940 print×access_token(窗口) / L1925 print×userInfo 命中 = findings V2 原形态） |

**同轮次早前的首跑前置缺陷**（`21b23a1c`）：run_process 契约键错读（`returncode` vs 真实 `exit_code` → aapt2/apktool 真实成功被全量误判 failed；mock 与实现同错故合成测试全绿——真身契约守护测试已立）；keystore（.bks/.jks 信任库）判据越界（3.5.6 open→风险、3.3.1 安全→风险的误翻）；3.1.6 泛用 libc 符号 34 处假命中（combination_rule 强信号化）。

**首跑结论**：链路全通（scan→九面→37 行矩阵→四格式），3 失败全部为 scanner 侧实现缺陷且已根修；无一项需要动夹具/账本。

## 重跑（run-2，2026-09-18 16:05 起，pytest-65）

修复后全量重跑（e2e02/e2e03 共享 scan 缓存与 baseline 产物）。
**证据归档路径**（跑完即拷，防 pytest tmp 轮转；repo 外——含生产凭据线索指针）：
`~/.cache/aipk-verify/gpcclient-4.80.1/e2e-run-20260918/`（matrix.json · report.md/json · summary.json · pytest-output.txt）

**结果**：✅ **6 passed in 1359.90s (22:39)** —— E2E-02 与 E2E-03 均 **PASSED（非 SKIPPED）**。

- **账本 diff 15/15 全过**（D22 口径）：11 条 verdict 逐项一致 · 3.5.6 open 输出「未检测+缺口声明」不判 safe/risk · 2 条 negative_assertion 不默认判安全 · 3.5.2 methodology_reference 不参与 diff
- 真值行实测：3.1.3 风险(negative) · 3.1.5 风险(negative) · 3.3.1 **安全**(caliber=加密密钥，V1 不在本行) · 3.3.2 风险(43 hits，三方归属标注) · 3.5.4 风险(NSC 经资源 ID 命中 cleartext) · 3.5.5 风险(活代码 proceed) · 3.5.6 未检测(open 机器化) · 3.7.1 风险(28 hits，敏感日志窗口合取=V2 形态) · 3.7.2 安全 · 3.7.3 风险(66) · 3.7.5 不适用(method_variant) · 3.7.6 安全(V1✓V2✓)
- 默安 3 项实错全部纠正复现（3.7.1 假阴性→风险 / 3.7.5 方法错误→不适用 / 3.5.4 假阴性→风险）；2 项撤过度纠正同向+标注；2 项未定如实
- 五档计数：**covered 20 | 未检测 9 | proxy 1 | not_applicable 1 | floor 6**（分母 37，仍需人工 7）；九面全 success；退化申报 G4(部分依赖拉取失败，如实)+G5(AndResGuard 937 随机名检出)
- V1 → 章节② feed 34 条 credential_appsecret（`assets/appBuildConfig_android.json` 原形态），3.3.1 矩阵行零污染（A1/E9 全链验证）
- **证据归档**：`~/.cache/aipk-verify/gpcclient-4.80.1/e2e-run-20260918/`（matrix.json 292KB · report.md/json · summary.json · pytest-output.txt；repo 外，含生产凭据线索指针不入库）

**验收门 1（真值账本口径）：通过。闭环第一圈完成。**

## 沉淀（部署树会再遇到）

1. **aapt2 输出格式随 build-tools 版本漂移**：部署树 part5 用 r34（android-14），本机验证用 37.0.0——E2E-12 部署树首跑时若再现解析空转，先对照本文件的双格式 golden（`tests/test_baseline_surface_aapt2.py` 的 `*_37` 夹具）扩第三格式。
2. **开发机系统代理会拦截内网镜像**：pub_deps 已按 dep.pub_host 自动 no_proxy；生产内网无代理不受影响。
3. **mock 契约必须对真身验一次**：`test_run_process_contract_keys` 是该教训的制度化。
