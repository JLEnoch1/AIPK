# G1 判据候选：obfuscate=true 的字符串池退化过严（Flutter 语义修正）

> 发现日期：2026-10-08。**非零变化候选，未实施**——登记进判据车队列，走 pack 车间流程（需用户拍板 + 活体验证）。
> 关联文档：`2026-10-08-flutter-engine-source-anchors.md`（同日 engine 源码锚点取证）。
> 证据等级：一手源码（Dart SDK issue #30524，obfuscate 实现者本人）× Flutter 官方文档 × 本机 Blutter 实测。

## 现状（被挑战的判据）

`dart_surface.py:93-100`（G1 退化）：

```python
if flags.get("obfuscate"):
    return SurfaceResult(state=FAILED, errors=["Dart 混淆开启（G1）：字符串池不可信，Dart 面退化 —— "
        "相关记录负面结论按 §6.7 降未检测，正面命中不受阻"], ...)
```

混淆样本上整个 Dart 面置 failed → 消费该面的记录全部降「未检测」。

## 一手证据：obfuscate 不动字符串字面量

1. **Dart SDK issue #30524**（实现者 himself 说明实现细节）：`--obfuscate` 在 TokenStream 创建时**重命名 identifier**（保留名单：VM entry points、operator 名、`runtime/vm/symbols.h` 内部符号、method_recognizer 认识的方法），库 URI 同改。**字符串常量与 `Symbol('...')` 构造的字符串原样保留在 snapshot data**。
2. **Flutter 官方文档**明示：obfuscate「不加密、不抗逆向、只是重命名」。
3. **本机实测**（gpcclient 样本，`~/blutter_out`，见下）：pp.txt 16.5 万条 pool 对象里 `String: "authorization"`/`"deviceId"`/`"password"` 等字面量与其值（含 `Basic emN5LWFwcDp...` 明文凭据）完整可读——**该样本 obfuscate 形态下字符串池依然高保真**（注：gpcclient snapshot_flags.obfuscate 实际值待复核，见「验证清单」）。

## 提议的新语义

```
obfuscate=true 时：
  A 域（字符串字面量匹配，_match_literals）→ 照常运行，命中有效
  符号类结论（package_paths / 类名 / 方法名归属）→ 降级为「不可用」
  面状态 → success（带 obfuscate 声明），不再整面 failed
```

受影响记录：所有 `evidence_surfaces` 含 `dart_surface` 的项的**负面结论**（当前被 G1 挡成未检测的，改后可正常闭环）。正面命中路径本就不受 G1 阻塞，无变化。

## 非零变化申报

- 判据语义变化（G1），需 rev 车：`dart_surface.py` 改动 + pack 若有引用 G1 文案的记录 notes 同步。
- 账本影响：**取决于混淆样本的账本条目是否存在**——当前 A/A2 双样本（gpcclient/浙里报）若均 obfuscate=false 则账本零变化；若任一样本 obfuscate=true，其 Dart 面相关未检测条目将翻档（方向：未检测 → covered/安全或风险，取决于该样本正面命中情况）。**活体验证前置**。
- W2R 白名单：需按翻档项重拍板。

## 验证清单（实施前必做）

1. 复核 gpcclient/浙里报 的 `snapshot_flags.obfuscate` 实际值（`~/.cache/aipk-verify/` 产物或重跑 dart_surface 单面）。
2. 构造/获取一个 **obfuscate=true 的夹具**（`flutter build apk --obfuscate --split-debug-info=...` 自建最小 Flutter app 即可），跑改前/改后 diff，确认 A 域命中行为与预期一致。
3. 确认 `_match_literals` 的词边界机制（2.1.5 B3 车）在混淆样本上无新假阳——混淆重命名的是 identifier，理论上不影响 A 域词边界，但需实证。
4. r2flutter 的 `--save-obfuscation-map` 可反混淆符号名（远期增强，非本车范围）。

## 附：Blutter 产物导入面（同日实验结论，另立候选）

pp.txt + asm/ 联查可产出**函数级证据链**（gpcclient 实测）：

- `"authorization"`（pp+0x728）→ `zcy_app/config_data/app_build_config_data.dart ::buildConfig()` 内硬编码 `Basic emN5...` 明文凭据（= 章节② `baseInfo.authorization` 命中的源头函数）
- `"deviceId"`（pp+0x13c98）→ 5 个使用点全定位，链路 `ChannelHelper::queryDeviceInfo()` → `PlatformChannelHelper`(io) → `MethodChannel("m.zcygov.cn").invokeMethod()`——**MethodChannel 通道名可静态提取**（pool `Obj!MethodChannel@1b2f001 : { off_8: "m.zcygov.cn" }`）
- `"password"`（pp+0x191f0）→ `dio_manager_imp.dart` 匿名闭包 @0xd38960，pp.txt 自带归属 `DioManager::request`
- pp.txt 每条 `AnonymousClosure` 免费自带 `in [package:...] Class::method`——GAP-9 手工 xref 的自动化，成本低两个量级

价值主张：管线外跑一次 Blutter（每新 Dart 版本需编译一次，不适合进管线），导入面消费其既定格式，3.1.6/3.2.3/3.7.1 的 evidence_ref 可从「字符串存在」升级为「哪个函数在用、经哪个 channel 发」。生产替代候选：r2flutter（JSON 输出、SBOM、无编译，LGPL）。
