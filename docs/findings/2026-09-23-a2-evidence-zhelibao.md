# A2 独立取证证据包 —— 浙里报 3.0.3（工具操作员产出，非裁决）

> **角色声明（守则 §1）**：本文件是 A2 作者化工作单（`2026-09-22-a2-authoring-worksheet-zhelibao.md`）
> 的**取证执行产物**。取证执行 = Claude（工具操作员）；全部工具独立于 ampkit
> （aapt2 r34 / apktool 3.0.2 / readelf / strings / grep / unzip，容器内执行，
> 2026-09-23 取回）。**expected/裁决列一律留白，由作者填写并副署。**
> 操作员注记（下节）与原始输出严格分离，注记不构成裁决。

## 操作员注记（不是裁决，作者须自行核实）

- **N1（ITEM 10）**：NSC 资源解析行 `NSC_res=res/qv.xml` 是操作员 grep 启发式的
  **不可靠产物**——qv.xml 的 xmltree 是 FileProvider paths（gdt_sdk_download_path），
  不是 network-security-config。manifest 的 `usesCleartextTraffic=true` 直读事实可靠；
  NSC 正文需作者用资源 ID 精确定位（`aapt2 dump resources $APK | grep -B6 0x7f150008`）。
  对照：scanner（W5 资源 ID 解析）在 c9a7f6 解到的是 res/4u.xml。
- **N2（ITEM 9 × B3）【已核实】**：GPCClientApp 的敏感键实际是 const-string
  `"phoneModel"`（设备型号，非手机号）；anet/channel/c/a.smali **无整值 "cookie"**
  ——实为 `"network_cookie_monitor"`/`"network_cookie_header_redundant_fix"`
  复合词（`_` 是词字符，词边界后同样不命中）。即 3.2.3 两条命中**均为子串
  语义假阳性**，2.1.5 后该项 covered/风险 → 未检测（负面被 jadx_semgrep
  failed 拦，诚实降级），浙里报五档 19/10 → 18/11。
- **N3（ITEM 1 = 冲突候选 #1）【根因已核实】**：`libhigh_available_android.so`
  （arm64-v8a，11.3MB）strings 总数 **40,480**，`TracerPid:` 位于第 **39,957**
  位——scanner `elf.py::_strings(limit=20000)` 计数上限静默截断（触顶不落
  error，违反「never truncate silently」面纪律）。**处置纪律不变**：提取修复
  推迟到 A2 作者裁决 3.1.6 真值之后（三方监控 SDK 读 TracerPid 算不算防护是
  判据问题）——先修提取会在真值落地前把 3.1.6 翻回「安全」，顺序不能反。
  静默截断的诚实性修复（触顶落 errors）也并入那一车（需评估 truncated 语义
  对 gate A 的传导，不是零裁决变化，不能搭 2.1.5 便车）。
- **N4（ITEM 14 × B3 验证）**：MediaMetadataCompat 的 DES 命中全部是
  `DISPLAY_DESCRIPTION` 子串（实锤 B3 普查的判断）；同时存在**真 DES 整值**
  const-string（baidu bdhttpdns / aw4 / huawei SSLUtil / BouncyCastle）——
  词边界改造后前者出清、后者保留，行为符合 2.1.5 测试计划 W1/W2。
- **N5（ITEM 3）**：一方（cn/gov/zcy）命名空间下无 signatures 直读；命中集中在
  cn.sharesdk（三方）与根级混淆类 fq2/gq2/iq2/kq2——混淆类是否一方代码需作者
  开文件判读（3.1.2 真值的关键分歧点）。
- **N6（ITEM 4）**：root classes1~6.dex 魔数全部合法（dex\n035）；assets 内唯一
  非 root dex = A3AEECD8.dex（MSA OAID，配 libA3AEECD8.so，gpcclient 同形态）；
  lib 名单无经典壳厂商特征（secneo/bangcle/ijiami 等）。

## 原始输出（未删改；截断处以 head 标注在命令行内）

```
### META
cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a  /data/uploads/baseline-20260922144053-c9a7f6.apk
-rw-r--r-- 1 root root 99571088 Sep 22 14:40 /data/uploads/baseline-20260922144053-c9a7f6.apk

### PREP: unzip lib + apktool decode (smali)
lib extracted: 47 so files
libA3AEECD8.so
libBaiduMapSDK_base_v7_6_7.so
libBaiduMapSDK_map_v7_6_7.so
libPglbizssdk_ml.so
libTHIDLiveDetect.so
libapp.so
libartemis.so
libavmdl_lite.so
libbaidusec.so
libbarhopper_v3.so
libbd_unifylicense.so
libbdface_cxx.so
libbdface_sdk.so
libc++_shared.so
libcommonV2DevInfo.so
libcrashsdk.so
libdevInfo.so
libflutter.so
libgrowease.so
libhigh_available_android.so
libimagepipeline.so
libindoor.so
libjnidispatch.so
libliantian.so
liblocSDK8b.so
libmaparmor.so
libnative-filters.so
libnative-libph.so
libne_audio.so
libpaddle_light_api_shared.so
libpanglearmor.so
libpangleflipped.so
libsentry-android.so
libsentry.so
libtiny_magic.so
libtnet-3.1.14.so
libtobEmbedEncrypt.so
libtraceroute.so
libtt_ugen_layout.so
libttmplayer_lite.so

real	0m13.016s
user	0m37.415s
sys	0m10.927s
apktool rc=0 smali_dirs=6 files=51058
I: Copying lib...
I: Copying unknown files...

### ITEM 1 — 3.1.6 Native 反调试（意图信号取证）
libA3AEECD8.so: 反调试系符号=0 意图串(TracerPid/TRACEME)=0 /proc内省串=1
libBaiduMapSDK_base_v7_6_7.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libPglbizssdk_ml.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libcrashsdk.so: 反调试系符号=2 意图串(TracerPid/TRACEME)=0 /proc内省串=7
libflutter.so: 反调试系符号=3 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libhigh_available_android.so: 反调试系符号=0 意图串(TracerPid/TRACEME)=1 /proc内省串=1
libindoor.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libsentry.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=3
libucrash-core.so: 反调试系符号=2 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libucrash.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=2
libumeng-spy.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=0
libumonitor.so: 反调试系符号=1 意图串(TracerPid/TRACEME)=0 /proc内省串=2
-- 意图串命中明细（如有）:
libhigh_available_android.so: TracerPid:

### ITEM 2 — 3.1.1 应用完整性（一方签名摘要自校验）
-- getPackageInfo 引用文件数(全量/一方):
231
2
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/GPCClientApp$a.smali
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/GPCClientApp.smali
-- 一方 MessageDigest 引用:

### ITEM 3 — 3.1.2 签名自校验
/tmp/a2-work/smali/smali/cn/sharesdk/dingding/utils/a.smali:315:    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
/tmp/a2-work/smali/smali/cn/sharesdk/sina/weibo/a.smali:416:    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
/tmp/a2-work/smali/smali/cn/sharesdk/sina/weibo/e.smali:197:    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
/tmp/a2-work/smali/smali/cn/sharesdk/sina/weibo/sdk/a.smali:92:    iget-object v1, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
/tmp/a2-work/smali/smali/cn/sharesdk/wechat/utils/j.smali:592:    iget-object v2, v0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
/tmp/a2-work/smali/smali/cn/sharesdk/wechat/utils/j.smali:607:    iget-object v4, v0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
--（对照）全量含三方:
/tmp/a2-work/smali/smali/androidx/core/content/pm/PackageInfoCompat$Api28Impl.smali
/tmp/a2-work/smali/smali/androidx/core/content/pm/PackageInfoCompat.smali
/tmp/a2-work/smali/smali/com/baidu/lbsapi/auth/d.smali
/tmp/a2-work/smali/smali/fq2.smali
/tmp/a2-work/smali/smali/gq2.smali
/tmp/a2-work/smali/smali/iq2.smali
/tmp/a2-work/smali/smali/kq2.smali
/tmp/a2-work/smali/smali_classes2/com/baidu/mapsdkplatform/comapi/util/a.smali

### ITEM 4 — 3.1.3 DEX 加密程度
assets/A3AEECD8.dex
classes.dex
classes2.dex
classes3.dex
classes4.dex
classes5.dex
classes6.dex
-- root dex 魔数:
classes.dex: 00000000: 6465 780a 3033 3500                      dex.035.
classes2.dex: 00000000: 6465 780a 3033 3500                      dex.035.
classes3.dex: 00000000: 6465 780a 3033 3500                      dex.035.
classes4.dex: 00000000: 6465 780a 3033 3500                      dex.035.
classes5.dex: 00000000: 6465 780a 3033 3500                      dex.035.
classes6.dex: 00000000: 6465 780a 3033 3500                      dex.035.
-- assets 内非 root dex/疑似壳配对:
assets/A3AEECD8.dex
assets/HSFaceData/hisign_face_inputs4.bin
assets/HSFaceData/hisign_face_inputs4.param.bin
assets/HSFaceData/hisign_face_landmark7.bin
assets/HSFaceData/hisign_face_landmark7.param.bin
assets/HSFaceData/hisign_face_liveness.bin
assets/HSFaceData/hisign_face_liveness.param.bin
assets/HSFaceData/hisign_face_mobile.bin
assets/HSFaceData/hisign_face_mobile.param.bin
assets/HSFaceData/hisign_face_occluder.bin
-- lib 内壳厂商特征名:
libA3AEECD8.so

### ITEM 5 — 3.1.4 DEX 反调试（一方）
/tmp/a2-work/smali/smali_classes2/com/baidu/mshield/x0/g/a.smali:643:    const-string v5, "Debug.isDebuggerConnected()="
/tmp/a2-work/smali/smali_classes2/com/baidu/mshield/x0/g/a.smali:652:    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z
/tmp/a2-work/smali/smali_classes2/com/beizi/fusion/model/EnvInfo.smali:140:    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z
/tmp/a2-work/smali/smali_classes2/com/beizi/fusion/tool/v.smali:2429:    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z
/tmp/a2-work/smali/smali_classes6/io/sentry/android/core/c.smali:457:    invoke-static {}, Landroid/os/Debug;->isDebuggerConnected()Z

### ITEM 6 — 3.1.5 Native 加固（libapp.so 混淆）
-rw-r--r-- 1 root root 41272216 Jan 19  2038 /tmp/a2-work/so/lib/arm64-v8a/libapp.so
符号总数=9  _kDart*数=5
Name
_kDartVmSnapshotInstructions
_kDartIsolateSnapshotInstructions
_kDartVmSnapshotData
_kDartIsolateSnapshotData
_kDartSnapshotBuildId

### ITEM 7 — 3.1.8 模拟器检测（一方）
/tmp/a2-work/smali/smali_classes2/com/beizi/fusion/tool/q.smali
/tmp/a2-work/smali/smali_classes5/com/umeng/commonsdk/internal/utils/k.smali
/tmp/a2-work/smali/smali_classes6/fq.smali

### ITEM 8 — 3.1.9 Root 检测（一方）

### ITEM 9 — 3.2.3 SP 敏感键（GPCClientApp）
file=/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/GPCClientApp.smali
965:    invoke-virtual {v2, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
505:    const-string v3, "phoneModel"
-- 保护 API（全量）:

### ITEM 10 — 3.5.4 明文 HTTP
        A: http://schemas.android.com/apk/res/android:usesCleartextTraffic(0x010104ec)=true
        A: http://schemas.android.com/apk/res/android:networkSecurityConfig(0x01010527)=@0x7f150008
NSC_res=res/qv.xml
E: paths (line=1)
    E: external-cache-path (line=5)
      A: name="gdt_sdk_download_path1" (Raw: "gdt_sdk_download_path1")
      A: path="com_qq_e_download" (Raw: "com_qq_e_download")
    E: cache-path (line=8)
      A: name="gdt_sdk_download_path2" (Raw: "gdt_sdk_download_path2")
      A: path="com_qq_e_download" (Raw: "com_qq_e_download")

### ITEM 11 — 3.5.5 WebView SSL proceed
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/views/ZcyWebView.smali
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali:95:.method public onReceivedSslError(Landroid/webkit/WebView;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)V
/tmp/a2-work/smali/smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali:100:    invoke-virtual {p2}, Landroid/webkit/SslErrorHandler;->proceed()V

### ITEM 12 — 3.7.2 备份开关
        A: http://schemas.android.com/apk/res/android:allowBackup(0x01010280)=false
        A: http://schemas.android.com/apk/res/android:hardwareAccelerated(0x010102d3)=true
        A: http://schemas.android.com/apk/res/android:supportsRtl(0x010103af)=true

### ITEM 13 — 3.7.1 调试标记
(无输出 = 未声明 → release 默认 false)

### ITEM 14 — 3.3.2 加密算法（MD5/DES 逐命中核实）
file=/tmp/a2-work/smali/smali/a74$a.smali
/tmp/a2-work/smali/smali/a74.smali
/tmp/a2-work/smali/smali/a74$a.smali:633:    const-string v0, "MD5"
/tmp/a2-work/smali/smali/a74$a.smali:637:    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;
/tmp/a2-work/smali/smali/a74$a.smali:666:    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->digest([B)[B
-- 全量 const-string 精确 "DES":
/tmp/a2-work/smali/smali/com/baidu/bdhttpdns/e.smali:454:    const-string p0, "DES"
/tmp/a2-work/smali/smali_classes4/aw4.smali:10:    const-string v0, "DES"
/tmp/a2-work/smali/smali_classes4/aw4.smali:62:    const-string p0, "DES"
/tmp/a2-work/smali/smali_classes4/com/huawei/secure/android/common/ssl/SSLUtil.smali:153:    const-string v10, "DES"
/tmp/a2-work/smali/smali_classes4/com/icinfo/bouncycastle/jce/provider/BouncyCastleProvider.smali:77:    const-string v8, "DES"
-- MediaMetadataCompat 的 DES 上下文（子串验证）:
73:.field public static final METADATA_KEY_DISPLAY_DESCRIPTION:Ljava/lang/String; = "android.media.metadata.DISPLAY_DESCRIPTION"
117:.field private static final PREFERRED_DESCRIPTION_ORDER:[Ljava/lang/String;
401:    const-string v8, "android.media.metadata.DISPLAY_DESCRIPTION"
509:    sput-object v0, Landroid/support/v4/media/MediaMetadataCompat;->PREFERRED_DESCRIPTION_ORDER:[Ljava/lang/String;
834:    const-string v1, "android.media.metadata.DISPLAY_DESCRIPTION"

### ITEM 15 — 3.7.4 测试信息
assets/flutter_assets/packages/config/assets/runtimeConfig.json
assets/flutter_assets/packages/flutter_official_webview/assets/vconsole.min.js
assets/flutter_assets/packages/flutter_official_webview/assets/vconsole.plugin.js
assets/vconsole.min.js
assets/vconsole.plugin.js
{
    "config": [
        {
            "name": "privacy",
            "description": "app隐私协议配置",
            "config": [
                {
                    "valueType": "bool",
                    "description": "是否启用隐私协议弹窗",
                    "value": true,
                    "key": "open"
                },
                {
                    "valueType": "bool",
                    "description": "是否强制控制",
                    "value": false,
                    "key": "forceSubmit"
                },
                {
                    "valueType": "string",
                    "description": "开始时间",
                    "value": "2025-05-30",
                    "key": "startTime"
                },
                {
                    "valueType": "string",
                    "description": "强制校验时间",

package: name='cn.gov.zcy.reimburse.client' versionCode='30003000' versionName='3.0.3' platformBuildVersionName='13' platformBuildVersionCode='33' compileSdkVersion='33' compileSdkVersionCodename='13'
application-label:'浙里报测试'
application-label-af:'浙里报测试'

EVIDENCE_RC=OK
```

---

## 补缺取证（第二轮，2026-09-23 取回）—— GAP-1~5

> 角色声明同上：工具操作员产出，expected/裁决列一律留白。执行脚本 `work/a2-gap-evidence.sh`
> （本地 sha256 `2c1eee0b…`，容器 `/tmp/a2-gap.sh`；产物 `/tmp/a2-gap.txt` 307 行，rc=0）。
> 工具独立于 ampkit（aapt2 r34 / readelf / strings / grep）。补缺起因：N1（NSC 正文未取到）、
> N5（混淆类归属）、ITEM 1（.so 归属证据缺失）、ITEM 11（活性核查缺——A 样本先例警示同文件合取可能是死代码）。

### 补缺操作员注记（不是裁决，作者须自行核实）

- **N7（GAP-1 / ITEM 10）**：资源 ID 精确定位 `0x7f150008 = xml/network_security_config → res/4u.xml`；
  正文 `base-config cleartextTrafficPermitted=true`、trust-anchors 仅 system、debug-overrides user
  （debuggable 未声明 → inert）。N1 的 `qv.xml` 确证为错误产物（qv.xml = 0x7f150007 gdt_file_path，
  FileProvider 路径配置）。与 gpcclient 的 NSC 同文件名（res/4u.xml）、同结构（同库家族 AndResGuard 形态）。
- **N8（GAP-2 / ITEM 3、ITEM 7）**：`fq2/gq2/iq2/kq2` 类声明均为 `.class public final synthetic`
  （R8 合成桥），逐一包装 androidx `PackageInfoCompat$Api28Impl` 的 SigningInfo API
  （signingInfo / getApkContentsSigners / hasMultipleSigners / getSigningCertificateHistory）；
  引用方向 = androidx PackageInfoCompat、baidu lbsapi `SignUtils`、根级混淆类 `r65`/`nq2`（后两者归属未定）。
  `fq.smali`（smali_classes6，438 行）引用 `Lio/sentry/SentryLevel` + const-string
  "The ILogger object is required." → sentry 内部类（模拟器检测串 goldfish/ranchu/Genymotion 属环境上报）。
- **N9（GAP-3 / ITEM 1）**：`libhigh_available_android.so` JNI 类路径串全部为
  `com/netease/nim/highavailable/*`（网易云信 NIM 高可用 SDK，Java_com_netease_nim_highavailable_* 导出 ×30+）。
  `TracerPid:` 命中上下文（strings 序 ±4）全部是 aws-c-common 0.8.2 构建路径与诊断串
  （`.../posix/process.c`、`/proc/self/status`、"No call stack information available"、
  `aws_backtrace_log: no execinfo compatible backtrace API available`）→ 该串位于**崩溃回溯/进程诊断代码路径**。
  .comment = Android clang 9.0.9 + GCC 4.9.x。对照 libcrashsdk.so = com/uc/crashsdk（UC 崩溃 SDK）。
- **N10（GAP-4 / ITEM 5、7、8）**：root 检测标记命中全在三方（beizi 广告 / bytedance 广告 / umeng /
  cntrust securecore / icinfo hxcertcore + 根级混淆 ma3/s35 归属未定）；模拟器检测 = beizi/umeng/fq(sentry)；
  isDebuggerConnected = baidu mshield / beizi / sentry。**一方 cn/gov/zcy 三面均 0 命中**。
  cntrust/icinfo 为证书安全组件（是否属「采购型安全 SDK」由作者按 P1 政策裁）。
- **N11（GAP-5 / ITEM 11）**：ZcyWebView 被一方 `ui/fragments/ZcyWebViewFragment.smali` 与 `uj4.smali`
  引用 → **非孤立环**（gpcclient 先例中唯一引用者 ji4 构成孤立环=死代码；本样本形态不同）。
  onReceivedSslError+proceed 同文件合取者全量 = ZcyWebView$a（一方）+ sharesdk framework/g$1（三方）+
  icinfo HXWebViewClient（三方，A 样本活命中同款）。⚠️ 操作员失误申报：「非 ZcyWebView 自身的调用行」
  一段被脚本自身的 grep -v 条件过滤为空（过滤词与引用行必然同现），文件级引用清单不受影响。

### 补缺原始输出（未删改；截断处以 head 标注在命令行内）

```
### META（样本一致性先行校验）
cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a  /data/uploads/baseline-20260922144053-c9a7f6.apk
smali_files=51058 so_files=47

### GAP-1 (ITEM 10 / N1) — NSC 资源 ID 0x7f150008 精确定位 + 正文
-- dump resources 中 0x7f150008 的原始窗口（-B2/-A6，作者自辨结构）:
    resource 0x7f150007 xml/gdt_file_path
      () (file) res/qv.xml type=XML
    resource 0x7f150008 xml/network_security_config
      () (file) res/4u.xml type=XML
    resource 0x7f150009 xml/pangle_file_paths
      () (file) res/XN.xml type=XML
    resource 0x7f15000a xml/provide_file_paths
      () (file) res/NJ.xml type=XML
    resource 0x7f15000b xml/provider_install_paths
-- 该窗口内出现的 res/*.xml 候选逐个 dump xmltree（真 NSC 会以 network-security-config 元素开头）:
== 候选 res/4u.xml
E: network-security-config (line=2)
    E: base-config (line=3)
      A: cleartextTrafficPermitted=true
        E: trust-anchors (line=4)
            E: certificates (line=5)
              A: src="system" (Raw: "system")
    E: debug-overrides (line=8)
        E: trust-anchors (line=9)
            E: certificates (line=10)
              A: src="user" (Raw: "user")
== 候选 res/NJ.xml
E: resources (line=2)
    E: paths (line=4)
        E: external-path (line=5)
          A: name="sdcard" (Raw: "sdcard")
          A: path="." (Raw: ".")
== 候选 res/XN.xml
E: paths (line=2)
    E: external-path (line=3)
      A: name="tt_external_root" (Raw: "tt_external_root")
      A: path="." (Raw: ".")
    E: external-path (line=4)
      A: name="tt_external_download" (Raw: "tt_external_download")
      A: path="Download" (Raw: "Download")
    E: external-files-path (line=5)
      A: name="tt_external_files_download" (Raw: "tt_external_files_download")
      A: path="Download" (Raw: "Download")
    E: files-path (line=6)
      A: name="tt_internal_file_download" (Raw: "tt_internal_file_download")
      A: path="Download" (Raw: "Download")
    E: cache-path (line=7)
      A: name="tt_internal_cache_download" (Raw: "tt_internal_cache_download")
      A: path="Download" (Raw: "Download")
-- 对照：manifest 两行直读事实（原证据包已有，此处复述便于同屏判读）:
        A: http://schemas.android.com/apk/res/android:usesCleartextTraffic(0x010104ec)=true
        A: http://schemas.android.com/apk/res/android:networkSecurityConfig(0x01010527)=@0x7f150008

### GAP-2 (ITEM 3 / N5) — 根级混淆类 fq2/gq2/iq2/kq2 + fq 归属判读材料
== smali/fq2.smali (lines=13)
-- 头部（类声明/父类/接口）:
.class public final synthetic Lfq2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/content/pm/PackageInfo;)Landroid/content/pm/SigningInfo;
    .locals 0

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;

    return-object p0
-- const-string 采样（前 15 条）:
-- 引用的外部包前缀计数（top 10）:
-- signatures/GET_SIGNATURES/SigningInfo 相关行:
7:.method public static bridge synthetic a(Landroid/content/pm/PackageInfo;)Landroid/content/pm/SigningInfo;
10:    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;
-- 模拟器检测相关行（ITEM 7 关联，仅 fq 有意义）:
== smali/gq2.smali (lines=15)
-- 头部（类声明/父类/接口）:
.class public final synthetic Lgq2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
    .locals 0

    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;

    move-result-object p0
-- const-string 采样（前 15 条）:
-- 引用的外部包前缀计数（top 10）:
-- signatures/GET_SIGNATURES/SigningInfo 相关行:
7:.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
10:    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;
-- 模拟器检测相关行（ITEM 7 关联，仅 fq 有意义）:
== smali/iq2.smali (lines=15)
-- 头部（类声明/父类/接口）:
.class public final synthetic Liq2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)Z
    .locals 0

    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z

    move-result p0
-- const-string 采样（前 15 条）:
-- 引用的外部包前缀计数（top 10）:
-- signatures/GET_SIGNATURES/SigningInfo 相关行:
7:.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)Z
10:    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z
-- 模拟器检测相关行（ITEM 7 关联，仅 fq 有意义）:
== smali/kq2.smali (lines=15)
-- 头部（类声明/父类/接口）:
.class public final synthetic Lkq2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
    .locals 0

    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    move-result-object p0
-- const-string 采样（前 15 条）:
-- 引用的外部包前缀计数（top 10）:
-- signatures/GET_SIGNATURES/SigningInfo 相关行:
7:.method public static bridge synthetic a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
10:    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;
-- 模拟器检测相关行（ITEM 7 关联，仅 fq 有意义）:
== smali_classes6/fq.smali (lines=438)
-- 头部（类声明/父类/接口）:
.class public final Lfq;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lorg/jetbrains/annotations/ApiStatus$Internal;
.end annotation


# instance fields
.field final a:Lbg1;
-- const-string 采样（前 15 条）:
const-string v0, "The ILogger object is required."
const-string v0, "google_sdk"
const-string v1, "generic"
const-string v1, "unknown"
const-string v2, "goldfish"
const-string v2, "ranchu"
const-string v2, "Emulator"
const-string v2, "Android SDK built for x86"
const-string v2, "Genymotion"
const-string v2, "sdk_google"
const-string v0, "sdk"
const-string v0, "sdk_x86"
const-string v0, "vbox86p"
const-string v0, "emulator"
const-string v0, "simulator"
-- 引用的外部包前缀计数（top 10）:
      3 Lio/sentry/SentryLevel
      1 Lorg/jetbrains/annotations
-- signatures/GET_SIGNATURES/SigningInfo 相关行:
-- 模拟器检测相关行（ITEM 7 关联，仅 fq 有意义）:
136:    sget-object v2, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;
172:    const-string v2, "goldfish"
188:    const-string v2, "ranchu"
-- fq2/gq2/iq2/kq2 被谁引用（调用方向也是归属线索；文件级，前 12）:
smali/androidx/core/content/pm/PackageInfoCompat$Api28Impl.smali
smali/androidx/core/content/pm/PackageInfoCompat.smali
smali/com/baidu/lbsapi/auth/d.smali
smali/fq2.smali
smali/gq2.smali
smali/iq2.smali
smali/kq2.smali
smali_classes2/com/baidu/mapsdkplatform/comapi/util/a.smali
smali_classes2/com/baidu/mapsdkplatform/comapi/util/g.smali
smali_classes2/com/baidu/platform/comapi/verify/SignUtils.smali
smali_classes4/r65.smali
smali_classes5/nq2.smali

### GAP-3 (ITEM 1) — libhigh_available_android.so 归属证据 + TracerPid 上下文
-rw-r--r-- 1 root root 11327680 Jan 19  2038 /tmp/a2-work/so/lib/arm64-v8a/libhigh_available_android.so
-- JNI 类路径串（native 注册对应的 Java 侧归属，前 40 去重）:
com/netease/nim/highavailable/HighAvailableObject
com/netease/nim/highavailable/lava/base/http/HttpHeaderPair
com/netease/nim/highavailable/lava/base/http/HttpStack
com/netease/nim/highavailable/lava/base/http/HttpStackResponse
com/netease/nim/highavailable/lava/base/util/
-- 厂商/包名/用途标记串（大小写不敏感，前 40 去重）:
%*sEntry %0d:
()Lcom/netease/nim/highavailable/lava/base/http/HttpHeaderPair;
(Ljava/lang/String;Ljava/util/Map;[BI)Lcom/netease/nim/highavailable/lava/base/http/HttpStackResponse;
(Ljava/lang/String;Ljava/util/Map;[BILjava/lang/String;Ljava/lang/String;)Lcom/netease/nim/highavailable/lava/base/http/HttpStackResponse;
APM0123456789:
DefaultMonitoringAllocTag
HighAvailableFCSService_JNI
HighAvailableLBSService_JNI
HighAvailableNetworkCommunicator_JNI
HighAvailableObject_JNI
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeDownload
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeInit
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeRegisterCallback
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeSetAuthType
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeSetCustomAuthToken
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeSetFcsChannelResponse
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeSetInfo
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeSetUA
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeStopDownloadTask
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeStopUploadTask
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeUnInit
Java_com_netease_nim_highavailable_HighAvailableFCSService_nativeUpload
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetMessageDelayStaticsInfo
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate
Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx
-- TracerPid 命中上下文（strings 序 ±4 条）:
/Users/jintao02/.conan/data/aws-c-common/0.8.2/_/_/build/63d03ed45e003ff699bd4a39a0b405627bf349da/src/source/posix/process.c
nprocs >= 0
/Users/jintao02/.conan/data/aws-c-common/0.8.2/_/_/build/63d03ed45e003ff699bd4a39a0b405627bf349da/src/source/posix/system_info.c
/proc/self/status
TracerPid:
No call stack information available
aws_backtrace_log: no execinfo compatible backtrace API available
a cpu affinity was specified when launching this thread and set_mempolicy() is available on this system. Setting the memory policy to MPOL_PREFERRED
call to set_mempolicy() failed with errno %d
-- .comment（构建工具链）:

String dump of section '.comment':
  [     0]  Android (7019983 based on r365631c3) clang version 9.0.9 (https://android.googlesource.com/toolchain/llvm-project a2a1e703c0edb03ba29944e529ccbf457742737b) (based on LLVM 9.0.9svn)
  [    b5]  GCC: (GNU) 4.9.x 20150123 (prerelease)

-- 对照：libcrashsdk.so（已知三方崩溃库）的 JNI 类路径串（前 8）:
com/uc/crashsdk/JNIBridge

### GAP-4 (ITEM 5/7/8 辅助) — 三方防护类命中文件级清单（作者定三方政策的素材）
-- root 检测标记（全量含三方，文件级，前 12）:
smali_classes2/com/beizi/ad/lance/a/q.smali
smali_classes2/com/beizi/fusion/tool/ap.smali
smali_classes2/com/bytedance/sdk/component/tl/xt/up/j.smali
smali_classes3/com/bytedance/sdk/openadsdk/core/rn/uf.smali
smali_classes3/com/cntrust/securecore/interfaces/SecureCoreDevice.smali
smali_classes4/com/icinfo/hxcertcore/secureCore/SecureCoreDeviceV2.smali
smali_classes5/com/umeng/commonsdk/internal/utils/h.smali
smali_classes5/com/umeng/crash/m.smali
smali_classes6/ma3.smali
smali_classes6/s35.smali
-- 模拟器检测标记（全量含三方，文件级，前 12）:
smali_classes2/com/beizi/fusion/tool/q.smali
smali_classes5/com/umeng/commonsdk/internal/utils/k.smali
smali_classes6/fq.smali
-- Debug.isDebuggerConnected（全量含三方，文件级，前 12）:
smali_classes2/com/baidu/mshield/x0/g/a.smali
smali_classes2/com/beizi/fusion/model/EnvInfo.smali
smali_classes2/com/beizi/fusion/tool/v.smali
smali_classes6/io/sentry/android/core/c.smali

### GAP-5 (ITEM 11) — ZcyWebView 活性核查（A 样本先例：同文件合取成立但死代码）
-- new-instance / 引用 ZcyWebView 的文件（全量，文件级）:
smali/cn/gov/zcy/gpcclient/ui/fragments/ZcyWebViewFragment.smali
smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali
smali/cn/gov/zcy/gpcclient/views/ZcyWebView.smali
smali/uj4.smali
-- 引用者中非 ZcyWebView 自身的调用行（前 12 行）:
-- onReceivedSslError 全量文件级（对照：其他 WebViewClient 实现者）:
smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali
smali/cn/sharesdk/framework/g$2.smali
smali/cn/sharesdk/framework/g$1.smali
smali/cn/sharesdk/framework/g.smali
smali/cn/sharesdk/tencent/qq/b$2.smali
smali/cn/sharesdk/tencent/qq/b.smali
smali/cn/sharesdk/tencent/qzone/a.smali
smali/cn/sharesdk/tencent/qzone/a$2.smali
smali_classes2/com/beizi/ad/internal/splash/a$2.smali
smali_classes2/com/beizi/ad/internal/view/AdWebView$a.smali
smali_classes2/com/beizi/ad/v2/g/b$5.smali
smali_classes2/com/beizi/fusion/widget/JSView$3.smali
smali_classes2/com/beizi/fusion/widget/LandingView$3.smali
smali_classes2/com/bytedance/sdk/component/widget/xt.smali
smali_classes3/com/bytedance/sdk/openadsdk/core/widget/j/r.smali
smali_classes4/com/huawei/secure/android/common/webview/SafeWebView$d.smali
-- 其中 proceed() 同文件合取者:
smali/cn/gov/zcy/gpcclient/views/ZcyWebView$a.smali
smali/cn/sharesdk/framework/g$1.smali
smali_classes4/com/icinfo/hxcertcore/webview/HXWebViewClient.smali

GAP_RC=OK
```

---

## 补缺取证（第三轮，2026-09-23）—— GAP-6/7 检测标识扫描（双样本）

> 角色声明同上：工具操作员产出，裁决列留白。执行脚本 `work/a2-gap6-detection-markers.sh`
> （容器 `/tmp/a2-gap6.sh`，sha256 `74bda7c3…`，产物 `/tmp/a2-gap6.txt` 249 行 rc=0）。
> 起因：D-A2-1 学说拍板（3.1.x=找检测标识）后，发现 frida 族标记从未扫过、pack 判据
> `detectors.strings` 亦缺 frida 族——判据文本落后于项目语义（rev8 待补）。

### 操作员注记（不是裁决，作者须自行核实）

- **N12（GAP-6 方法缺陷自申报）**：F1 扫描用 case-insensitive `frida` 模式，命中大量
  **"Friday"**（星期五，日历/locale 串）——B3 同款子串坑第二次踩；且明细区（head -20）
  被 Friday 刷屏，F2（调试器进程名）明细丢失。GAP-8 以大小写敏感模式重扫并恢复 F2 明细。
  本轮 F1 计数**不可用于裁决**，仅 F5（TracerPid）与 DEX/SMALI 文件级结果可采信。
- **N13（F5 双样本实锤）**：`TracerPid:` 全 APK 唯一出现点 = `libhigh_available_android.so`
  （网易 NIM SDK），**两样本同库、同位次 39,957**、同上下文（aws-c-common 崩溃回溯路径）。
  即 `_strings(limit=20000)` 截断在两样本上同源遮蔽该串；按 D-A2-2 该串是崩溃报告输出标签
  非检测标识——截断修复若不带代码路径判定，两样本 3.1.6 都会翻「活体假安全」（D-A2-5 依据）。
- **N14（真·frida 候选）**：大小写敏感前唯一非 Friday 命中 = `libtiny_magic.so` 含小写
  `frida` 串（双样本各 1 处）。OWASP 口径 string 命中非强证据——是主动扫描
  （strstr/maps 遍历形态）还是数据段裸串，待 GAP-8 上下文判读。3.1.6 真值悬于此。
- **N15（F2/F3 初步）**：`libartemis.so` 的 F2 命中 = `ares_get_android_server_list`
  （c-ares DNS 库函数名，非 IDA android_server——假阳性形态）；`libflutter.so` F2=6 与
  `libapp.so` F2 明细因 N12 刷屏丢失，GAP-8 恢复。`s35.smali`（根级混淆类，GAP-4 中亦含
  root 标记）命中 xposed/substrate 族 = DEX 层存在检测代码形态，可达性待判读。
- **N16（GAP-7 / 3.1.1-3.1.2 形态）**：Signature 校验形态调用者 = androidx plumbing +
  sharesdk（平台转发）+ baidu `com/baidu/platform/comapi/verify/SignUtils`（读
  `com.baidu.BaiduMap` 包 + `Signature.hashCode()`，AK 鉴权形态）+ **nq2**（Flutter
  MethodChannel 插件，implements FlutterPlugin，签名 toByteArray 传 Dart 侧）+ **r65**
  （hihonor push，签名 MessageDigest.digest——SDK 鉴权形态）。40/64 位十六进制常量命中全部
  = BouncyCastle 椭圆曲线参数（假阳性形态）。mshield 关键词命中全部 = smali 泛型注解
  `Ldalvik/annotation/Signature;`（假阳性形态），但其 sourceDir 读取（key/a、x0/c、x0/d）
  用途未判读。「平台鉴权 verify 形态算不算检测标识」= D-A2-1 遗留拍板点。

### 原始输出（未删改；截断处以 head 标注在命令行内）

```
############ 样本1: 浙里报 3.0.3 (A2) ############
cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a  /data/uploads/baseline-20260922144053-c9a7f6.apk
== SO 扫描: 浙里报
  libA3AEECD8.so: F3_xposed=4
  libTHIDLiveDetect.so: F3_xposed=1
  libapp.so: F1_frida=5
  libapp.so: F2_dbgproc=4
  libapp.so: F3_xposed=6
  libartemis.so: F2_dbgproc=2
  libavmdl_lite.so: F1_frida=1
  libbarhopper_v3.so: F1_frida=1
  libbd_unifylicense.so: F1_frida=1
  libbdface_cxx.so: F1_frida=1
  libflutter.so: F1_frida=1
  libflutter.so: F2_dbgproc=6
  libgrowease.so: F1_frida=1
  libhigh_available_android.so: F1_frida=1
  libhigh_available_android.so: F5_tracerpid=1
  libindoor.so: F1_frida=1
  libne_audio.so: F1_frida=1
  libsentry.so: F1_frida=1
  libtiny_magic.so: F1_frida=1
-- F1/F2 命中明细（如有，前 20）:
  libapp.so: Friday
  libartemis.so: ares_get_android_server_list
  libavmdl_lite.so: Friday
  libbarhopper_v3.so: Friday
  libbd_unifylicense.so: Friday
  libbdface_cxx.so: Friday
  libflutter.so: Friday
  libgrowease.so: Friday
  libhigh_available_android.so: Friday
  libindoor.so: Friday
  libne_audio.so: Friday
  libsentry.so: Friday
  libtiny_magic.so: frida
== DEX 扫描（strings 直扫 classes*.dex）: 浙里报
  classes.dex: F1_frida=4
  classes2.dex: F1_frida=1
  classes2.dex: F4_dbgapi=2
  classes6.dex: F3_xposed=2
  classes6.dex: F4_dbgapi=1
== SMALI 文件级扫描: 浙里报
-- F1_frida (文件级，前 8):
smali/androidx/core/util/PatternsCompat.smali
smali_classes2/com/builttoroam/flutter_device_calendar/common/DayOfWeek.smali
-- F2_dbgproc (文件级，前 8):
-- F3_xposed (文件级，前 8):
smali_classes6/s35.smali
-- F4_dbgapi (文件级，前 8):
-- F5 TracerPid 全出现点（浙里报 SO，逐文件计数）:
  libhigh_available_android.so: 1 处
/proc/self/status
TracerPid:
No call stack information available

############ 样本2: gpcclient 4.80.1 (A) ############
8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63  /data/uploads/baseline-20260921173645-fafed5.apk
so extracted: 45
== SO 扫描: gpcclient
  libA3AEECD8.so: F3_xposed=4
  libTHIDLiveDetect.so: F3_xposed=1
  libapp.so: F1_frida=24
  libapp.so: F2_dbgproc=2
  libapp.so: F3_xposed=6
  libartemis.so: F2_dbgproc=2
  libavmdl_lite.so: F1_frida=1
  libbarhopper_v3.so: F1_frida=1
  libbd_unifylicense.so: F1_frida=1
  libc++_shared.so: F1_frida=1
  libflutter.so: F1_frida=1
  libflutter.so: F2_dbgproc=6
  libgrowease.so: F1_frida=1
  libhigh_available_android.so: F1_frida=1
  libhigh_available_android.so: F5_tracerpid=1
  libindoor.so: F1_frida=1
  libne_audio.so: F1_frida=1
  libsentry.so: F1_frida=1
  libtiny_magic.so: F1_frida=1
-- F1/F2 命中明细（如有，前 20）:
  libapp.so: Friday
  libartemis.so: ares_get_android_server_list
  libavmdl_lite.so: Friday
  libbarhopper_v3.so: Friday
  libbd_unifylicense.so: Friday
  libc++_shared.so: Friday
  libflutter.so: Friday
  libgrowease.so: Friday
  libhigh_available_android.so: Friday
  libindoor.so: Friday
  libne_audio.so: Friday
  libsentry.so: Friday
  libtiny_magic.so: frida
== DEX 扫描（strings 直扫 classes*.dex）: gpcclient
  classes.dex: F1_frida=4
  classes2.dex: F1_frida=1
  classes2.dex: F4_dbgapi=2
  classes5.dex: F3_xposed=2
  classes5.dex: F4_dbgapi=1
-- F5 TracerPid 全出现点（gpcclient SO，逐文件计数+strings位次核查截断潜伏面）:
  libhigh_available_android.so: 1 处
39957:TracerPid:
/proc/self/status
TracerPid:
No call stack information available
-- gpcclient 是否含 libhigh_available_android.so（NIM SDK 同源核查）:
/tmp/a6-so/lib/arm64-v8a/libhigh_available_android.so

############ GAP-7: 浙里报 3.1.1/3.1.2 检测形态全树扫描（学说：归属非判据，找检测形态非裸API触碰） ############
-- 3.1.2 校验形态: Signature;->toByteArray/hashCode/toCharsString 调用点（文件级，前 10）:
smali/androidx/core/content/pm/PackageInfoCompat.smali
smali/androidx/core/provider/FontProvider.smali
smali/androidx/emoji2/text/DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory.smali
smali/cn/sharesdk/dingding/utils/a.smali
smali/cn/sharesdk/sina/weibo/a.smali
smali/cn/sharesdk/sina/weibo/e.smali
smali/cn/sharesdk/sina/weibo/sdk/a.smali
smali/cn/sharesdk/wechat/utils/j.smali
smali/com/baidu/bbalbscesium/d.smali
smali/com/baidu/lbsapi/auth/d.smali
-- 3.1.2 关键词 (checkSign|verifyApk|apkVerify|sign_check|tamper) 文件级前 10:
smali/anet/channel/strategy/dispatch/b.smali
smali/cn/gov/zcy/gpcclient/R$layout.smali
smali_classes2/com/bytedance/pangle/plugin/cw.smali
smali_classes4/com/google/android/material/R$layout.smali
smali_classes4/com/huawei/appgallery/serviceverifykit/d/c.smali
smali_classes4/com/huawei/hms/device/a.smali
smali_classes4/com/huawei/hms/utils/HMSPackageManager.smali
smali_classes4/com/huawei/hms/utils/ReadApkFileUtil.smali
smali_classes5/com/tencent/mm/opensdk/openapi/BaseWXApiImplV10.smali
smali_classes5/com/tencent/mm/opensdk/openapi/WXAPIFactory.smali
-- 3.1.2 硬编码摘要常量: 40/64 位十六进制 const-string（各前 5 行）:
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/sec/SecP160R1Curve.smali:25:    const-string v1, "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/sec/SecP160R1Curve.smali:85:    const-string v1, "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/sec/SecP160R1Curve.smali:121:    const-string v1, "1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/sec/SecP160R2Curve.smali:25:    const-string v1, "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/sec/SecP160R2Curve.smali:85:    const-string v1, "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/LongArray.smali:8656:    const-string v4, "0000000000000000000000000000000000000000000000000000000000000000"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/djb/Curve25519.smali:64:    const-string v1, "2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/djb/Curve25519.smali:100:    const-string v1, "7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/djb/Curve25519.smali:133:    const-string v1, "1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"
/tmp/a2-work/smali/smali_classes2/com/bouncycastle/math/ec/custom/gm/SM2P256V1Curve.smali:25:    const-string v1, "FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"
-- baidu SignUtils 判读材料（头部 + 签名/摘要相关行）:
file=/tmp/a2-work/smali/smali_classes2/com/baidu/platform/comapi/verify/SignUtils.smali lines=237
.class public Lcom/baidu/platform/comapi/verify/SignUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:I = 0x2505c087


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static a(Landroid/content/Context;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

43:    const-string v3, "com.baidu.BaiduMap"
116:    invoke-static {p0}, Lgq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
152:    invoke-static {p0}, Lkq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
184:    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
193:    invoke-virtual {p0}, Landroid/content/pm/Signature;->hashCode()I
-- fq2 桥的混淆调用者 nq2/r65 归属材料（头部+外部引用计数）:
== nq2 (1110 lines)
.class public final Lnq2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;
.implements Lio/flutter/embedding/engine/plugins/FlutterPlugin;

     19 Lio/flutter/plugin
      5 Lio/flutter/embedding
251:    invoke-static {p1}, Lgq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
276:    check-cast p1, Landroid/content/pm/Signature;
280:    invoke-virtual {p1}, Landroid/content/pm/Signature;->toByteArray()[B
309:    invoke-static {p1}, Lkq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
334:    check-cast p1, Landroid/content/pm/Signature;
338:    invoke-virtual {p1}, Landroid/content/pm/Signature;->toByteArray()[B
== r65 (3390 lines)
.class public Lr65;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/content/Context;Lgp4;)I
    .locals 5
     20 Lcom/hihonor/push
936:    iget-object v2, v2, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;
1016:    invoke-static {p0}, Lgq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
1032:    invoke-static {p0}, Lkq2;->a(Landroid/content/pm/SigningInfo;)[Landroid/content/pm/Signature;
1129:    invoke-virtual {v5}, Landroid/content/pm/Signature;->toByteArray()[B
1142:    invoke-static {v6}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;
1150:    invoke-virtual {v6, v5}, Ljava/security/MessageDigest;->digest([B)[B
-- 3.1.1 完整性形态: ZipEntry;->getCrc 调用点（文件级前 10）:
smali_classes2/com/bytedance/pangle/util/j/j.smali
smali_classes3/com/facebook/soloader/e$b.smali
smali_classes5/com/uc/crashsdk/g.smali
-- 3.1.1 sourceDir 引用（文件级前 8）:
smali/androidx/multidex/MultiDex.smali
smali/androidx/profileinstaller/ProfileInstaller.smali
smali/com/baidu/liantian/g/e.smali
smali_classes2/com/baidu/mshield/key/a.smali
smali_classes2/com/baidu/mshield/x0/c/a$a.smali
smali_classes2/com/baidu/mshield/x0/c/c$a.smali
smali_classes2/com/baidu/mshield/x0/d/d.smali
smali_classes2/com/bun/miitmdid/core/Utils.smali
-- mshield（百度防护SDK）自查形态材料（文件清单前 8 + 关键词行前 12）:
smali_classes2/com/baidu/mshield/MH$a$a.smali
smali_classes2/com/baidu/mshield/MH.smali
smali_classes2/com/baidu/mshield/MyProvider.smali
smali_classes2/com/baidu/mshield/a.smali
smali_classes2/com/baidu/mshield/ac/Callback.smali
smali_classes2/com/baidu/mshield/ac/FI.smali
smali_classes2/com/baidu/mshield/ac/F.smali
smali_classes2/com/baidu/mshield/b/a/a.smali
smali_classes2/com/baidu/mshield/MH.smali:65:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MH.smali:170:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MH.smali:196:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MH.smali:413:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MH.smali:453:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MH.smali:823:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/MyProvider.smali:38:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/ac/FI.smali:17:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/ac/FI.smali:34:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/ac/FI.smali:61:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/ac/F.smali:256:    .annotation system Ldalvik/annotation/Signature;
smali_classes2/com/baidu/mshield/ac/F.smali:276:    .annotation system Ldalvik/annotation/Signature;

GAP6_RC=OK
```

---

## 补缺取证（第四轮，2026-09-23）—— GAP-8 检测标识精扫（C 路径，D-A2-4）

> 角色声明同上：工具操作员产出（取证含义，非裁决——小队约束②），裁决列留白。
> 执行脚本 `work/a2-gap8-frida-precision.sh`（容器 `/tmp/a2-gap8.sh`，产物 137 行 rc=0）。
> 目的：GAP-6 的 Friday 子串假阳性出清 + libtiny_magic frida 串上下文/归属 + F2 明细恢复 + s35 判读。

### 操作员注记（取证含义，不是裁决）

- **N17（libtiny_magic.so 归属+上下文）**：84,168 bytes，双样本同库。JNI 类路径串 =
  `com/baidu/mshield/x0/jni/Native` + `com/baidu/xclient/gdid/jni/Native` → **百度 mshield
  （地图安全组件）的 native 库**。唯一小写 `frida` 串的 ±4 上下文 = `odex`、
  `/data/dalvik-cache/system@framework`、`oops*error/oops*path error`（错误格式串）、JNI 路径——
  **形态提示路径/环境扫描类例程的检测目标表**，但 strings 级证据不能证明代码路径
  （OWASP：string 命中非强证据）。若需路径级确证可加 GAP-9（字符串 vaddr 的反汇编 xref：
  被比较/扫描例程引用=检测用途实锤；无引用的孤立数据=弱信号）。
- **N18（DEX 层重扫=全假阳性，子串坑第三次）**：case-sensitive 后 classes.dex 4 处命中
  **全部 = `blackfriday`**（.blackfriday 是 ICANN TLD，出现在 androidx PatternsCompat 的
  WEB_URL TLD 正则里；"frida"⊂"blackfriday"）。**结论：DEX 层无真 frida 检测标识**。
  方法学教训：大小写敏感仍不够，需词边界/上下文排除——B3 `\b` 改造同款问题在取证侧重演
  （本会话第三次：Friday→blackfriday→systrace）。rev8 落 frida 族判据时 pattern 必须带边界设计。
- **N19（F2 明细全假阳性）**：libartemis = `ares_get_android_server_list`（c-ares DNS 函数名，
  "android_server"⊂函数名）；libflutter = `--systrace_timeline`/ATrace 追踪设施
  （"strace"⊂"systrace"）。**双样本 SO 层无 gdbserver/android_server/ida_server 真调试器进程名标识**。
- **N20（s35.smali = 真检测代码形态）**：2,021 行混淆类，含**完整检测逻辑**（非裸串）：
  su 路径枚举 ×8 + `checkRootFile`/`ls -l`/`isCanExecute` + **`/proc/*/maps` 扫描**（.so/.jar）+
  Substrate/Xposed 检测（`XposedBridge.jar`、`Substrate is active on the device.`、
  `A method on the stack trace has been hooked using Substrate.`、`findhook`、ZygoteInit/MS$2
  栈回溯钩子检测）。引用者 = `ry4.smali`（根级混淆，一跳可达已证；深层调用链与归属未定，
  U5 同型）。**层归属注记**：这是 DEX 层 root/hook/注入检测（贴近 3.1.9 与 3.1.7 语义），
  不是 3.1.6 的 native 反调试。对 3.1.9 构成强检测标识（doctrine「有一个就是有」候选）；
  归属未定不影响 doctrine 计数，但建议账本以注记申报（never silent）。

### 原始输出（未删改；超长 TLD 正则行按标注截断）

```
### GAP-8.1 libtiny_magic.so 精查（浙里报；gpcclient 同名库同步）
== [浙里报] 84168 bytes
-- frida 相关命中（大小写敏感，全部）:
481:frida
-- frida 命中上下文（±4）:
odex
/data/dalvik-cache/system@framework
-1:oops*error
4:oops*path error
frida
K-jjj
com/baidu/xclient/gdid/jni/Native
com/baidu/mshield/x0/jni/Native
%llu|%llu
-- JNI 类路径串（归属）:
com/baidu/mshield/x0/jni/Native
com/baidu/xclient/gdid/jni/Native
-- 厂商/用途标记串:
libtiny_magic.so
== [gpcclient] 84168 bytes
-- frida 相关命中（大小写敏感，全部）:
492:frida
-- frida 命中上下文（±4）:
odex
/data/dalvik-cache/system@framework
-1:oops*error
4:oops*path error
frida
K-jjj
com/baidu/xclient/gdid/jni/Native
com/baidu/mshield/x0/jni/Native
%llu|%llu
-- JNI 类路径串（归属）:
com/baidu/mshield/x0/jni/Native
com/baidu/xclient/gdid/jni/Native
-- 厂商/用途标记串:
libtiny_magic.so

### GAP-8.2 case-sensitive frida 族重扫（出清 Friday 假阳性）
== [浙里报] SO 层:
  libtiny_magic.so: 1
    frida
== [gpcclient] SO 层:
  libtiny_magic.so: 1
    frida
== DEX 层（大小写敏感）:
  [浙里报] classes.dex: 4
    9(?:(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio|auto|autos| …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕
    9(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio|auto|autos|axa …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕
    ]]]){0,1}\.)+(?:(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕
  [gpcclient] classes.dex: 4
    9(?:(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio|auto|autos| …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕
    9(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio|auto|autos|axa …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕
    ]]]){0,1}\.)+(?:(?:(?:aaa|aarp|abb|abbott|abogado|academy|accenture|accountant|accountants|aco|active|actor|ads|adult|aeg|aero|afl|agency|aig|airforce|airtel|allfinanz|alsace|amica|amsterdam|android|apartments|app|apple|aquarelle|aramco|archi|army|arpa|arte|asia|associates|attorney|auction|audio …〔操作员截断：超长行=androidx PatternsCompat TLD 正则全文，命中子串 blackfriday，全行无信息增量〕

### GAP-8.3 F2 调试器进程名明细恢复（GAP-6 被 Friday 刷屏丢失）
== [浙里报] libartemis.so:
    ares_get_android_server_list
== [浙里报] libflutter.so:
    --systrace_timeline
    ATrace was enabled at startup. Flutter and Dart tracing will be forwarded to systrace and will not show up in the Observatory timeline or Dart DevTools.
    Select the timeline recorder used. Valid values: none, systrace, file, callback
    Systrace
    TimelineEventSystraceRecorder: Could not open `%s` or `%s`
    trace-systrace
== [gpcclient] libartemis.so:
    ares_get_android_server_list
== [gpcclient] libflutter.so:
    --systrace_timeline
    ATrace was enabled at startup. Flutter and Dart tracing will be forwarded to systrace and will not show up in the Observatory timeline or Dart DevTools.
    Select the timeline recorder used. Valid values: none, systrace, file, callback
    Systrace
    TimelineEventSystraceRecorder: Could not open `%s` or `%s`
    trace-systrace

### GAP-8.4 s35.smali 判读材料（xposed+root 双标记混淆类）
lines=2021
.class public Ls35;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a()Z
    .locals 12

    .line 1
    invoke-static {}, Ls35;->c()Z

    .line 2
    .line 3
    .line 4
-- const-string 采样（前 30）:
const-string v1, "i"
const-string v4, "/sbin/su"
const-string v5, "/system/bin/su"
const-string v6, "/system/xbin/su"
const-string v7, "/data/local/xbin/su"
const-string v8, "/data/local/bin/su"
const-string v9, "/system/sd/xbin/su"
const-string v10, "/system/bin/failsafe/su"
const-string v11, "/data/local/su"
const-string v0, "checkRootFile = "
const-string v7, "ls -l "
const-string v6, "flag = "
const-string v6, "su "
const-string v6, "isCanExecute = "
const-string v5, "/proc/"
const-string v5, "/maps"
const-string v6, ".so"
const-string v6, ".jar"
const-string v6, " "
const-string v5, "com.saurik.substrate"
const-string v5, "Substrate shared object found: "
const-string v5, "XposedBridge.jar"
const-string v5, "Xposed JAR found: "
const-string v4, "findhook"
const-string v9, "com.android.internal.os.ZygoteInit"
const-string v0, "Substrate is active on the device."
const-string v9, "com.saurik.substrate.MS$2"
const-string v9, "invoked"
const-string v0, "A method on the stack trace has been hooked using Substrate."
const-string v9, "de.robv.android.xposed.XposedBridge"
-- xposed/substrate 相关行:
687:    const-string v5, "com.saurik.substrate"
712:    const-string v5, "Substrate shared object found: "
743:    const-string v5, "XposedBridge.jar"
768:    const-string v5, "Xposed JAR found: "
919:    const-string v0, "Substrate is active on the device."
944:    const-string v9, "com.saurik.substrate.MS$2"
984:    const-string v0, "A method on the stack trace has been hooked using Substrate."
1005:    const-string v9, "de.robv.android.xposed.XposedBridge"
-- s35 被谁引用（文件级前 8）:
smali_classes6/ry4.smali
smali_classes6/s35.smali

GAP8_RC=OK
```

---

## 补缺取证（第五轮，2026-09-23）—— GAP-9/9b/9c frida 串代码路径确证（D-A2-6 🔴1 执行件）

> 角色声明同上：工具操作员产出（取证含义，非裁决），裁决列留白。
> 脚本：`work/a2-gap9-frida-xref.sh` / `a2-gap9b-table-xref.sh` / `a2-gap9c-xref-diagnosis.sh`。
> GAP-9b 全量输出 7,142 行系区域算法崩溃产物，废弃不入档（教训已立 Skill 规则6）；此处收 GAP-9 + GAP-9c。

### 操作员注记（取证含义，不是裁决）

- **N21（GAP-9）**：① **双样本 libtiny_magic.so 同尺寸（84,168B）不同 sha256**
  （`94cde61f…` vs `31703ac3…`）——「同库」假设证伪，路径确证结论只覆盖浙里报副本，
  gpcclient 副本若裁决依赖需另跑。② 导入表 = 完整扫描工具组：strncmp/fgets/opendir/
  readdir/strcmp/syscall/strstr/stat/fopen/dlopen/dlsym。③ Java 侧：`Native.nsctl(String,int)`
  命令分发 + `mshield/x6/c/a.smali` 含 `de.robv.android.xposed.XposedHelpers` 检测串。
  ④ **⚠️ 撤回自申报**：GAP-9/9b 报出的「无直接代码 xref（孤立数据形态候选）」为**假阴性**——
  GAP-9c 证实 objdump 2.41 对该库反汇编仅输出 5 行（工具失效，原因待查），解析器扫的是空文本。
  「xref=0」不得作为任何裁决依据（evidence-grep-hygiene 规则5：工具失败必须归因到主体）。
- **N22（GAP-9c 指针面）**：全文 8 字节/4 字节指针扫描 = **零引用** 0x10c8d（含 .text/.rodata，
  修复 GAP-9 排除盲区）——指针表/字面量池直接收录形态排除。
- **N23（GAP-9c 串表语境 = 形态级强证据）**：frida 串（0x10c8d）嵌于**完整检测目标表**中段：
  前邻 su 路径 ×9（/system/bin/su … /system/xbin/mciu、/system/usr/we-need-root/su-backup）+
  `daemonsu` + `--daemon` + `.oat/.dex/odex` + `/data/dalvik-cache/system@framework` +
  `-1:oops*error` 格式串 + XOR 编码串 ×2；后邻 XOR 编码串 ×4 + JNI 注册表 +
  **`-1:jdwp:*java`（JDWP 调试检测格式串）**。「孤立数据」假说与语境矛盾（孤立数据不会
  与 su/jdwp/odex 检测目标及扫描导入面成套出现）。**指令级确证移交 GAP-9d（capstone，
  objdump 失效替代路径）**——判定语义按用户已拍板：被扫描例程装载=检测实锤→安全；
  确证不能=按弱信号处理→风险（保守方向）。

### GAP-9 原始输出（未删改）

```
### META：双样本同库性核验（同字节 => xref 结论双样本通用）
-rw-r--r-- 1 root root 84168 Jan 19  2038 /tmp/a2-work/so/lib/arm64-v8a/libtiny_magic.so
-rw-r--r-- 1 root root 84168 Jan 19  2038 /tmp/a6-so/lib/arm64-v8a/libtiny_magic.so
94cde61fb52989568167e449a423837f70dd2e40cb3536b92a8cbbffdeff5b78  /tmp/a2-work/so/lib/arm64-v8a/libtiny_magic.so
31703ac309f471a113725b9f6db1d7e5ef8473ffe467e069a05fd2582d460ac4  /tmp/a6-so/lib/arm64-v8a/libtiny_magic.so
-- 工具可用性:
/usr/bin/objdump
/usr/bin/python3
/usr/bin/readelf
GNU objdump version 2.41-19.an23

### 动态符号导入表（检测例程的工具函数面）
     8: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND strncmp@LIBC (2)
    14: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND fgets@LIBC (2)
    17: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND opendir@LIBC (2)
    18: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND dlsym@LIBC (3)
    22: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND strcmp@LIBC (2)
    23: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND syscall@LIBC (2)
    27: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND strstr@LIBC (2)
    29: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND readdir@LIBC (2)
    31: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND dlopen@LIBC (3)
    32: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND stat@LIBC (2)
    36: 0000000000000000     0 FUNC    GLOBAL DEFAULT  UND fopen@LIBC (2)

### frida 串的全部出现点（大小写敏感，含上下文±60字节）
sections(alloc): [('.note.gnu.build-id', '0x238', '0x24'), ('.hash', '0x260', '0x14c'), ('.gnu.hash', '0x3b0', '0x24'), ('.dynsym', '0x3d8', '0x420'), ('.dynstr', '0x7f8', '0x1a4'), ('.gnu.version', '0x99c', '0x58'), ('.gnu.version_r', '0x9f8', '0x40'), ('.rela.dyn', '0xa38', '0x1a40'), ('.rela.plt', '0x2478', '0x3c0'), ('.init', '0x2838', '0x4'), ('.plt', '0x2840', '0x2a0'), ('.text', '0x2ae0', ' …〔超长行截断〕
### 'frida' 出现 1 处（大小写敏感）
  off=68749(0x10c8d) vaddr=0x10c8d sec=.rodata
    ctx=b's*error\x004:oops*path error\x000\x00\xe3\xbf\xb5\xbf\xb8\xa9\xa1\xe3\xae\xa5\xa2\x00\x00\x00\x00\x00\xe3\xbf\xb5\xbf\xb8\xa9\xa1\xe3\xb4\xae\xa5\xa2\x00\x00\x00\x00frida\x00\x00\x00\x84\xdb\xd9\xc4\xc8\x84\xd8\xce\xc7\xcd\x84\xc6\xca\xdb\xd8\x00\x00\x00\x00\x00\x00\x00\x00\x00\x89\xc0\xd4\x81\x89\xc0\xd4\x8c\x89\x86\xdf\x8c\x89\xc0\xd4\x8c\x89\x86\xdf\x8c\x89\xc0\xc8\x8c\x89\x9e\x99\x99 …〔超长行截断〕
### 数据段指针扫描（指针表引用形态）
  vaddr=0x10c8d: 指针引用 无
### 代码 xref（objdump adrp/add/adr 配对）
  ⚠️ 无直接代码 xref（孤立数据形态候选；注意：也可能经未识别寻址模式，见数据指针扫描结果交叉判读）

### mshield smali 侧佐证（tiny_magic 加载点 + Native 方法）
/tmp/a2-work/smali/smali_classes2/com/baidu/mshield/MH$a.smali:255:    const-string v0, "tiny_magic.so not loaded; skip initDelay native-dependent init"
/tmp/a2-work/smali/smali_classes2/com/baidu/xclient/gdid/jni/Native.smali:15:    const-string v0, "tiny_magic"
Native类文件=/tmp/a2-work/smali/smali_classes2/com/baidu/mshield/x0/jni/Native.smali
7:.method public constructor <init>()V
15:.method public static doExecNonStaticMethod(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
49:.method public static doExecStaticMethod(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
83:.method public static nsctl(Ljava/lang/String;I)Ljava/lang/String;
-- mshield 侧 frida/xposed 相关 smali 串（Java 层检测面）:
/tmp/a2-work/smali/smali_classes2/com/baidu/mshield/x6/c/a.smali:146:    const-string p2, "de.robv.android.xposed.XposedHelpers"

GAP9_RC=OK
```

### GAP-9c 原始输出（未删改）

```
### ① objdump adrp 格式验证
反汇编总行数: 5
adrp 指令数: 0
adrp 样例（前 6 条）:
目标页 0x10000 的 adrp 数: 0
-- 页 0x10000 adrp 后 3 行（看 add 偏移是否落在 0xc00~0xe00）:

### ②③④ python 定点分析
### ② 全文指针扫描（含 .text/.rodata —— GAP-9 排除盲区）
  8字节值==0x10c8d: 无
  4字节值==0x10c8d: 无
  相对偏移候选（4字节 LE == T-base, base∈{0x10000,0x10c00,0x10c80,0x10b00,0x10800}）:
    base=0x10c80: 命中 off=0xa1
### ④ frida 串邻域 token dump（±0x180 固定窗）
  0x10b0e: b'\xdc\xc1\x80\xcc\xdb\xc7\xc2\xca\x80\xc6\xc1\xdd\xda'
  0x10b1c: b'%s %s %s (%s@%s) %s'
  0x10b30: b'\xe3\xbc\xbe\xa3\xaf\xe3\xba\xa9\xbe\xbf\xa5\xa3\xa2'
  0x10b3e: b'/system/bin/su'
  0x10b4d: b'/system/xbin/su'
  0x10b5d: b'/sbin/su'
  0x10b66: b'/system/su'
  0x10b71: b'/system/bin/.ext/.su'
  0x10b86: b'/system/bin/.su'
  0x10b96: b'/system/xbin/xu'
  0x10ba6: b'/system/xbin/mciu'
  0x10bb8: b'/system/usr/we-need-root/su-backup'
  0x10bdb: b'%s/%s'
  0x10be1: b'--daemon'
  0x10bea: b'daemonsu'
  0x10bf3: b'\xe3\xbf\xae\xa5\xa2'
  0x10bf9: b'\xe3\xba\xa9\xa2\xa8\xa3\xbe\xe3\xae\xa5\xa2'
  0x10c05: b'=='
  0x10c08: b'%s%s%s'
  0x10c11: b'.oat'
  0x10c16: b'.dex'
  0x10c1b: b'odex'
  0x10c20: b'/data/dalvik-cache/system@framework'
  0x10c44: b'-1:'
  0x10c48: b'[]'
  0x10c4b: b'-1:oops*error'
  0x10c59: b'4:oops*path error'
  0x10c6d: b'\xe3\xbf\xb5\xbf\xb8\xa9\xa1\xe3\xae\xa5\xa2'
  0x10c7d: b'\xe3\xbf\xb5\xbf\xb8\xa9\xa1\xe3\xb4\xae\xa5\xa2'
  0x10c8d: b'frida'
  0x10c95: b'\x84\xdb\xd9\xc4\xc8\x84\xd8\xce\xc7\xcd\x84\xc6\xca\xdb\xd8'
  0x10cad: b'\x89\xc0\xd4\x81\x89\xc0\xd4\x8c\x89\x86\xdf\x8c\x89\xc0\xd4\x8c\x89\x86\xdf\x8c\x89\xc0\xc8\x8c\x89\x9e\x99\x99\xdf'
  0x10ccd: b'\xde\xc3\x82\xce\xd9\xc5\xc0\xc8\x82\xda\xc9\xde\xdf\xc5\xc3\xc2\x82\xdf\xc8\xc7'
  0x10ced: b'\x82\xde\xd4\xde\xd9\xc8\xc0\x82\xcb\xdf\xcc\xc0\xc8\xda\xc2\xdf\xc6\x82'
  0x10d05: b'K-jjj\x1e'
  0x10d0c: b'j\x0f'
  0x10d2c: b'\x01\x01\x11\x01!\x011\x01@\x01Q\x01com/baidu/xclient/gdid/jni/Native'
  0x10d5a: b'com/baidu/mshield/x0/jni/Native'
  0x10d7a: b'%lu'
  0x10d7e: b'%llu|%llu'
  0x10d88: b'%02x'
  0x10d8d: b'#NULL'
  0x10d93: b'%llu %u %u %llu %lu.%lu %lu.%lu %lu.%lu %08o'
  0x10dc0: b'%llu %u %u %llu %lu.%lu %lu.%lu %lu.%lu %08o %s'
  0x10df0: b'#ERROR'
  0x10df7: b'-1:jdwp:*java'
  0x10e05: b'0:'

GAP9C_RC=OK
```

---

## 补缺取证（第六轮，2026-09-23）—— GAP-9d/9e 指令级路径确证（3.1.6 真值证据闭合）

> 角色声明同上：工具操作员产出。分析在**本机**执行（容器 objdump 失效 + capstone 安装通道被
> 会话分类器波动阻断）：库字节经 gzip+base64 通道取回，sha256 `94cde61f…` 与容器副本逐字节
> 一致后分析（`/tmp/libtiny_magic.so`，84,168 B）。解码器为手写 AArch64 位域解析
> （ADRP/ADR/ADD-imm/LDR-imm/BL/RET），零外部依赖；脚本 `/tmp/gap9d_local_xref.py`、
> `/tmp/gap9e_plt_verify.py`（会话易失，结论以本注记+原始输出为准）。

### 操作员注记（取证含义，不是裁决）

- **N24（xref 总量）**：检测表区域 [0x10b00,0x10e10] 代码 xref 共 **69 处**；直指
  `frida`(0x10c8d) **恰 1 处**（@0xac48）；su 路径子区直接 xref=0（经表基址/索引装载形态，
  线性扫描跟踪保守所致，非「无引用」证明）。xref 聚类：主簇 [0x9f00~0xb528] 39 处
  （装载 --daemon/daemonsu/%s/%s/%s%s%s/odex 系/编码串）；簇 [0xc858] 装载
  `-1:jdwp:*java`+`0:`（/proc/net/tcp 的 JDWP 端口检测 sscanf 格式串）。
- **N25（⚠️ PLT 映射撤回+更正）**：初版映射假设 PLT[0]=16B resolver → **全体错位**。
  槽位字节级抽验（每槽 adrp+ldr 实际引用的 GOT 槽 vs rela.plt 表）实锤：该库 resolver 头
  为 **32 字节**，真映射 = 入口 j @ 0x2860+16j → rela[j]。据此**撤回**初版窗口标注
  「bl 0x29e0=dladdr / 0x28b0=closedir / 0x2990=syscall」，真值 = **strstr / strncmp /
  strcmp**。教训入 Skill：PLT 符号映射必须经槽位字节核验，禁止按惯例假设 resolver 尺寸。
- **N26（路径确证结论材料）**：更正后 frida 装载点指令序列 =
  `adrp x1,0x10000; add x0,sp,#0x680(栈行缓冲); add x1,x1,#0xc8d("frida"); bl <strstr@plt>; cbz x0,…`
  —— **strstr(栈缓冲, "frida")** 扫描形态；同例程多次 strncmp（进程/路径名比较），
  导入面 opendir/readdir/fgets/sscanf/stat/readlink/__system_property_get 齐备
  （/proc 遍历+文件读取+串匹配的完整检测工具组）。**按 D-A2-6 🔴1 预设定判定语义：
  被扫描例程引用 = 检测实锤**。
  覆盖范围申报：本分析针对**浙里报副本**；gpcclient 副本同名库**不同 sha256**（N21），
  GAP-8.2 已证其同样含小写 `frida` 串，如需路径级确证可同脚本重跑（3.1.6 不在 A 账本，
  不阻塞 A2；rev8 判据验证时建议补跑）。

### 原始输出（GAP-9d 本地 xref + GAP-9e PLT 核验，未删改）

```
PLT 全部导入: ['__cxa_finalize', '__stack_chk_fail', '__system_property_get', 'atoi', 'clock_gettime', 'closedir', 'dladdr', 'dlclose', 'dlopen', 'dlsym', 'fclose', 'ferror', 'fgets', 'fopen', 'fread', 'free', 'isalpha', 'isspace', 'malloc', 'memcpy', 'memmem', 'memset', 'opendir', 'pthread_mutex_lock', 'pthread_mutex_unlock', 'readdir', 'readlink', 'snprintf', 'sscanf', 'stat', 'statvfs', 'strchr', 'strcmp', 'strlen', 'strncmp', 'strncpy', 'strstr', 'syscall', 'sysconf', 'uname']

### 区域 xref=69; 直指 frida(0x10c8d)=1; su 路径区=0

### frida 串装载点（±14 指令窗口；bl 符号按 N25 更正后标注）
== XREF[add] → 0x10c8d @ 0xac48
    0xac10: bl 0x28b0   ; <strncmp@plt>（更正后）
    0xac14: .word 0x34000200   (cbz w0, …)
    0xac18: .word 0x52800082   (movz w2, #4)
    0xac1c: .word 0xaa1c03e0   (mov x0, x28)
    0xac20: .word 0xaa1903e1   (mov x1, x25)
    0xac24: bl 0x28b0   ; <strncmp@plt>（更正后）
    0xac28: .word 0x34000160   (cbz w0, …)
    0xac2c: .word 0x52800082   (movz w2, #4)
    0xac30: .word 0xaa1c03e0   (mov x0, x28)
    0xac34: .word 0xaa1a03e1   (mov x1, x26)
    0xac38: bl 0x28b0   ; <strncmp@plt>（更正后）
    0xac3c: .word 0x340000c0   (cbz w0, …)
    0xac40: adrp x1, 0x10000
    0xac44: add x0, x31, #0x680
 >> 0xac48: add x1, x1, #0xc8d
    0xac4c: bl 0x29e0   ; <strstr@plt>（更正后——检测实锤关键调用）
    0xac50: .word 0xb4fff5c0   (cbz x0, …)
    0xac54: add x0, x31, #0x680
    0xac58: add x1, x31, #0x280
    0xac5c: bl 0x2990   ; <strcmp@plt>（更正后）
    0xac60: .word 0x34fff4c0   (cbz w0, …)
    0xac64: add x0, x31, #0x680
    0xac68: add x1, x31, #0x220
    0xac6c: .word 0x52800222   (movz w2, #0x11)
    0xac70: bl 0x28b0   ; <strncmp@plt>（更正后）
    0xac74: .word 0x34fff420   (cbz w0, …)
    0xac78: ldr x8, [x31, #0x680]
    0xac7c: .word 0xd28c85ed   (movz x13, #0x6476)
    0xac80: .word 0xf2ae8c2d   (movk x13, …)

### xref 地址聚类
  [0x9f00~0xb528] 39 处; 目标 0x10b00/10b0e/10b1c/10b2d/10b30/10bdb/10be1(--daemon)/10bea(daemonsu)/10bf9/10c05/10c08/10c0a
  [0xbba0~0xc078] 7 处; 目标 0x10d88(%02x)/10d8d(#NULL)/10d93(格式串)/10dc0/10df0(#ERROR)
  [0xc858~0xc85c] 2 处; 目标 0x10df7(-1:jdwp:*java)/0x10e05(0:)
  [0xd00c] 1 处; [0xd34c] 1 处(JNI表); [0xd6b8~0xd960] 4 处; [0xdce8~0xe24c] 8 处; [0xe5e0~0xe904] 4 处; [0xf1d8] 1 处; [0xf60c] 1 处; [0xfc90] 1 处

### GAP-9e PLT 槽位字节抽验（更正依据）
  .plt addr=0x2840 size=0x2a0 slots=42; .rela.plt entries=40
  槽0(0x2850) 非标准入口形态（32B resolver 头的后半）；槽 0x2860+16j → rela[j] 全部吻合
  bl 0x28b0 = strncmp（rela[5]）；bl 0x2990 = strcmp（rela[19]）；bl 0x29e0 = strstr（rela[24]）
```

## 补缺取证（第七轮，2026-09-24）—— GAP-9 gpcclient 副本补跑（N21 前置闭合，rev8 #10）

> 角色声明同上：工具操作员产出（取证含义，非裁决）。判定语义按 D-A2-6/🔴1 **预设定拍板**机械适用（扫描例程引用=检测实锤→安全；孤立数据=弱信号→风险）。
> 执行位置：**本机**（gpcclient 4.80.1 真样本本机在档 `~/Downloads/1__prod__ONLINE__….apk`，sha256 `8ee2a0bc…` 先行校验吻合）。工具 = `work/gap9-gpcclient-xref.py`（本地运维目录持久化，**不入库**——`work/` gitignored，与 a2-gap9*.sh 同约定；按 N24~N26 方法论重写：frida vaddr 自动定位〔N21 不同 sha 不得硬编码〕+ PLT header 双假设槽位字节核验〔N25 纪律〕+ 指针面扫描〔N22〕+ 串表语境〔N23〕；重写方法以本注记与第六轮方法论为据）。

### 操作员注记（取证含义，不是裁决）

- **N27（GAP-9 gpcclient 补跑 = 检测实锤）**：① 样本身份：`lib/arm64-v8a/libtiny_magic.so` 84,168B，sha256 `31703ac3…` 与 N21 申报值逐字节吻合（≠浙里报 `94cde61f…`，双副本确证）。② frida 串：**唯一**词边界小写命中 @vaddr `0x1090d`（浙里报为 `0x10c8d`——布局不同，N21「同库假设证伪」再证）。③ 串表语境（N23 同款形态）：嵌于完整检测目标表——前邻 su 路径×9 + `daemonsu`/`--daemon` + `.oat/.dex/odex` + `/data/dalvik-cache/system@framework` + `-1:oops*error`；后邻 JNI 注册表（`com/baidu/xclient/gdid/jni/Native`、`com/baidu/mshield/x0/jni/Native`）+ **`-1:jdwp:*java`**。④ 指针面：8B/4B 直指 `0x1090d` = **0**（N22 同款，指针表/字面量池形态排除）。⑤ PLT：header 双假设核验 = **32B 全槽吻合（40/40 ok）**、16B 全败（0/40）——与浙里报副本同非标布局（N25 教训适用，按惯例假设会全体错位）。⑥ **指令级 xref：区域 [0x1050d,0x10d0d] 共 104 处，直指 frida 恰 1 处（@0xab28）**，装载序列 = `adrp x1,0x10000; add x0,sp,#0x680(栈行缓冲); add x1,x1,#0x90d("frida"); bl <strstr@plt>(0x28c0，槽位核验后映射); cbz x0,…` —— **strstr(栈缓冲,"frida") 扫描例程，与浙里报 N26 同形态**；同例程前置 strncmp×3、后置 strcmp/strncmp（进程/路径名比较），主簇 [0x9de0~0xbd0c] 68 处装载 su/daemon/odex 检测表。
- **结论材料（按 🔴1 预设定语义）**：gpcclient 副本 frida 串 = **被扫描例程引用 → 检测实锤 → 3.1.6 = 安全**。E2E-rev8-W 的 gpcclient 3.1.6 翻档前置（N21 申报「GAP-9 跑通前不信 gpcclient 3.1.6 翻档」）**至此闭合**。两副本 sha 不同但检测例程形态逐段同构（同厂 mshield 不同构建），「同库家族」在**功能层面**成立、在**字节层面**不成立——申报口径以本注记为准。

### 原始输出（未删改，节选关键段；全文 = 当时会话 /tmp/gap9-gpcclient-out.txt）

```
### META: /tmp/libtiny_magic_gpcclient.so size=84168 sha256=31703ac309f471a1…
### ① frida 串定位: foff=0x1090d vaddr=0x1090d wb=True（唯一命中）
### ③ 指针面扫描: vaddr 0x1090d: 8B 指针=0 4B 指针=0
### ④ PLT header 双假设槽位字节核验: header=16B: ok=0 bad=40 / header=32B: ok=40 bad=0 → 采用 32B
### ⑤ 区域[0x1050d,0x10d0d] xref=104; 直指 frida=1

== XREF[add] → 0x1090d @ 0xab28
    0xab18: bl 0x2790   ; <strncmp@plt>（槽位字节核验后映射）
    0xab20: adrp x1, 0x10000
    0xab24: add x0, x31, #0x680
 >> 0xab28: add x1, x1, #0x90d
    0xab2c: bl 0x28c0   ; <strstr@plt>（槽位字节核验后映射）——检测实锤关键调用
    0xab30: .word 0xb4fff5c0   (cbz x0, …)
    0xab3c: bl 0x2870   ; <strcmp@plt>（槽位字节核验后映射）
```
