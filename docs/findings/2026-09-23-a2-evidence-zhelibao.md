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
