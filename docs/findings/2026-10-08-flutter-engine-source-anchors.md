# Flutter engine 源码锚点——AIPK 37 项判据映射（一手取证）

> 取证日期：2026-10-08。来源：github.com/flutter/flutter master 分支
> `engine/src/flutter/shell/platform/android/`（raw.githubusercontent 直连 + firecrawl 代理，GitHub API 全程超时）。
> 本目录 14 个 .java 文件即取证物（gitignored，work/ 惯例）。上游 master 演进后需复核行号。
> ⚠️ 本文档是**审计记录**不是判据来源（与 `docs/findings/` 同一纪律：一手验证过程留档，判据进 pack）。

## 7 个可产品化检测锚点

| # | 源码证据 | 对应检测项 | 检测价值 | 建议落点 |
|---|---|---|---|---|
| 1 | `FlutterLoader.java:532,765`：`BuildConfig.DEBUG \|\| BuildConfig.JIT_RELEASE` 门控 kernel blob / vm_snapshot_data 资源提取（ResourceExtractor 落盘 dataDir） | 3.7.1 调试标记 / 3.1.3 | release 包内出现 `flutter_assets/kernel_blob.bin` 或 `vm_snapshot_data` 落盘 = debug/JIT 产物混入生产包。比 grep `debug` 字符串强一个数量级 | apk_zip 面查产物存在性 |
| 2 | `FlutterLoader.java:562`：`BuildConfig.PROFILE` → 追加 `vmservice_snapshot` 库 | 3.7.1 | profile 构建指纹 = lib 目录出现 vmservice 快照库 | 同上 |
| 3 | `io/flutter/Log.java`：全部日志方法 `if (BuildConfig.DEBUG && logLevel <= level)` 门控 | 3.7.1 敏感日志 / 3.1.4 | release 构建引擎日志整体静音——Flutter engine 自身不是日志噪音源，可作 3.7.1 三层判据的**排除基线** | 判据设计参考 |
| 4 | `FlutterJNI.java:144-160`：API 37+ `System.loadLibrary` / 以下 ReLinker（复制 .so 出 APK 改权限） | 3.1.5 / 二进制面 | unprotected native lib 判定的 ABI 修正项 | elf 面注记 |
| 5 | `FlutterApplicationInfo.java`：`libapp.so`/`vm_snapshot_data`/`isolate_snapshot_data`/`flutter_assets` 四默认名 | 3.1.5 / dart_surface | AOT 容器判定权威名称清单（与 `elf.py _DART_SNAPSHOT_MARKERS` 互证） | 判据互证 |
| 6 | `embedding/AndroidManifest.xml`：Flutter embedding 自带 `INTERNET` + `WRITE_EXTERNAL_STORAGE`、minSdk 24 | 3.4.x 权限面 | Flutter App 权限基线非零——防框架权限被算成 App 申请 | aapt2 面基线 |
| 7 | `FlutterShellArgs.java:30-62`：`--disable-service-auth-codes` 等 24 个 VM flag 常量 | 3.7.1 / 3.1.4 | `disable-service-auth-codes` 传入 = VM service 关鉴权（现判据无此精确形态） | 判据候选 |

## 反向确认

`domainNetworkPolicy` 在 master 已是死常量（`FlutterApplicationInfo.java:18`，`= ""` 硬编码）。
APK 内带 domain-network-policy 配置 → 自定义 engine → 改包信号。

## rev9 候选（待拍板，未入议程）

- 锚点 #1（kernel_blob/debug 产物混入 release）：与 B 口径（检测→干预）同车；
  实现成本低（apk_zip 面查 `flutter_assets/kernel_blob.bin` 存在性 + lib `vmservice_snapshot` 库形态）。
  默安 3.7.1 假阴性（只跑 logcat 没看产物层）正是这类形态漏检。
- 锚点 #7（`--disable-service-auth-codes`）：smali 面 A 域字面量即可命中。

## repomix 打包产物（判据设计会话的全量依据）

`work/flutter-engine-anchors.android-embedding.txt`（342,792 字符 = 14 文件单文件拼接，
repomix plain-style 同构格式，本地纯 Python 生成——npx repomix 在本网关分类器故障期
不可用，格式等价：`==== FILE: <name> ====` 分隔）。判据设计会话直接读这一个文件即可，
无需再走网络。

## D19 纪律备注

锚点 #1/#2/#5/#7 属框架源码级「格式事实」（MECHANISM 豁免适用——与 DEX 魔数、
`SslErrorHandler;->proceed` 同类）；#3/#4/#6 是行为基线（入判据需作者裁决记录）。
