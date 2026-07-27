package com.baidu.lbsapi.auth;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mshield.x6.EngineImpl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.utl.BaseMonitor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC = 0;
    public static final int CODE_AUTHENTICATING = 602;
    public static final int CODE_INNER_ERROR = -1;
    public static final int CODE_KEY_NOT_EXIST = 101;
    public static final int CODE_NETWORK_FAILED = -11;
    public static final int CODE_NETWORK_INVALID = -10;
    public static final int CODE_UNAUTHENTICATE = 601;
    public static final String VERSION = "1.0.31";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f3815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3816b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3817c = -1;
    private static String d;
    private static String e;
    private static p h;
    private static int i;
    private static LBSAuthManager k;
    private byte[] m;
    private static Hashtable j = new Hashtable();
    private static String n = "";
    private static String o = "";
    private static String p = "";
    private static boolean q = false;
    private static String r = null;
    private e f = null;
    private g g = null;
    private boolean l = false;
    private final Handler s = new l(this, Looper.getMainLooper());

    private LBSAuthManager(Context context) {
        f3815a = context;
        p pVar = h;
        if (pVar != null && !pVar.isAlive()) {
            h = null;
        }
        b.b("BaiduApiAuth SDK Version:1.0.31");
        h();
    }

    private int a(String str) {
        JSONObject jSONObject;
        int i2 = -1;
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i2 = jSONObject.getInt("status");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (jSONObject.has("current") && i2 == 0) {
            long j2 = jSONObject.getLong("current");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((jCurrentTimeMillis - j2) / 3600000.0d >= 24.0d) {
                i2 = 601;
            } else if (this.l) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                if (!simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j2)))) {
                    i2 = 601;
                }
            }
            return i2;
        }
        if (jSONObject.has("current") && i2 == 602) {
            if ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000 > 180.0d) {
                return 601;
            }
        }
        return i2;
    }

    private String a(int i2) throws IOException {
        FileInputStream fileInputStream;
        try {
            try {
                fileInputStream = new FileInputStream("/proc/" + i2 + "/cmdline");
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                byte[] bArr = new byte[256];
                int i3 = 0;
                while (true) {
                    int i4 = fileInputStream.read();
                    if (i4 <= 0 || i3 >= 256) {
                        break;
                    }
                    bArr[i3] = (byte) i4;
                    i3++;
                }
                if (i3 > 0) {
                    String str = new String(bArr, 0, i3, "UTF-8");
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return str;
                }
                fileInputStream.close();
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        return null;
    }

    private String a(Context context) {
        String strA;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            strA = a(Process.myPid());
        } catch (IOException unused) {
            strA = null;
        }
        return strA != null ? strA : context == null ? "" : context.getPackageName();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046 A[Catch: NameNotFoundException -> 0x0059, TryCatch #0 {NameNotFoundException -> 0x0059, blocks: (B:14:0x0040, B:16:0x0046, B:18:0x0050), top: B:26:0x0040 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(android.content.Context r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"
            java.lang.String r1 = ""
            java.lang.String r2 = com.baidu.lbsapi.auth.LBSAuthManager.n
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L10
            java.lang.String r6 = com.baidu.lbsapi.auth.LBSAuthManager.n
            return r6
        L10:
            java.lang.String r2 = r6.getPackageName()
            r3 = 101(0x65, float:1.42E-43)
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r6 = r6.getApplicationInfo(r2, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            android.os.Bundle r6 = r6.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            if (r6 != 0) goto L38
            java.util.Hashtable r6 = com.baidu.lbsapi.auth.LBSAuthManager.j     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            java.lang.Object r6 = r6.get(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            com.baidu.lbsapi.auth.LBSAuthManagerListener r6 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r6     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            if (r6 == 0) goto L6e
            java.lang.String r2 = "AndroidManifest.xml的application中没有meta-data标签"
            java.lang.String r2 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            r6.onAuthResult(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            goto L6e
        L38:
            java.lang.String r2 = "com.baidu.lbsapi.API_KEY"
            java.lang.String r6 = r6.getString(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            if (r6 == 0) goto L46
            boolean r1 = r6.equals(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
            if (r1 == 0) goto L57
        L46:
            java.util.Hashtable r1 = com.baidu.lbsapi.auth.LBSAuthManager.j     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
            java.lang.Object r1 = r1.get(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
            com.baidu.lbsapi.auth.LBSAuthManagerListener r1 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r1     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
            if (r1 == 0) goto L57
            java.lang.String r2 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
            r1.onAuthResult(r3, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L59
        L57:
            r1 = r6
            goto L6e
        L59:
            r1 = r6
            goto L5d
        L5c:
        L5d:
            java.util.Hashtable r6 = com.baidu.lbsapi.auth.LBSAuthManager.j
            java.lang.Object r6 = r6.get(r7)
            com.baidu.lbsapi.auth.LBSAuthManagerListener r6 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r6
            if (r6 == 0) goto L6e
            java.lang.String r7 = com.baidu.lbsapi.auth.ErrorMessage.a(r3, r0)
            r6.onAuthResult(r3, r7)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.a(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001d A[Catch: JSONException -> 0x0064, all -> 0x00b6, TryCatch #0 {JSONException -> 0x0064, blocks: (B:8:0x0010, B:10:0x001d, B:11:0x0022, B:13:0x002a, B:14:0x0033, B:16:0x0042, B:17:0x0047), top: B:34:0x0010, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: JSONException -> 0x0064, all -> 0x00b6, TryCatch #0 {JSONException -> 0x0064, blocks: (B:8:0x0010, B:10:0x001d, B:11:0x0022, B:13:0x002a, B:14:0x0033, B:16:0x0042, B:17:0x0047), top: B:34:0x0010, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[Catch: JSONException -> 0x0064, all -> 0x00b6, TryCatch #0 {JSONException -> 0x0064, blocks: (B:8:0x0010, B:10:0x001d, B:11:0x0022, B:13:0x002a, B:14:0x0033, B:16:0x0042, B:17:0x0047), top: B:34:0x0010, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[Catch: all -> 0x00b6, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x0009, B:8:0x0010, B:10:0x001d, B:11:0x0022, B:13:0x002a, B:14:0x0033, B:16:0x0042, B:17:0x0047, B:21:0x0083, B:23:0x0087, B:24:0x008a, B:26:0x00aa, B:28:0x00ae, B:29:0x00b4, B:20:0x0065), top: B:36:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.Class<com.baidu.lbsapi.auth.LBSAuthManager> r0 = com.baidu.lbsapi.auth.LBSAuthManager.class
            monitor-enter(r0)
            if (r7 != 0) goto L9
            java.lang.String r7 = r6.j()     // Catch: java.lang.Throwable -> Lb6
        L9:
            android.os.Handler r1 = r6.s     // Catch: java.lang.Throwable -> Lb6
            android.os.Message r1 = r1.obtainMessage()     // Catch: java.lang.Throwable -> Lb6
            r2 = -1
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r3.<init>(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            java.lang.String r7 = "status"
            boolean r7 = r3.has(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            if (r7 != 0) goto L22
            java.lang.String r7 = "status"
            r3.put(r7, r2)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
        L22:
            java.lang.String r7 = "current"
            boolean r7 = r3.has(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            if (r7 != 0) goto L33
            java.lang.String r7 = "current"
            long r4 = java.lang.System.currentTimeMillis()     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r3.put(r7, r4)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
        L33:
            java.lang.String r7 = r3.toString()     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r6.c(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            java.lang.String r7 = "current"
            boolean r7 = r3.has(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            if (r7 == 0) goto L47
            java.lang.String r7 = "current"
            r3.remove(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
        L47:
            java.lang.String r7 = "status"
            int r2 = r3.getInt(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r1.what = r2     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r1.obj = r3     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            android.os.Bundle r7 = new android.os.Bundle     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r7.<init>()     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            java.lang.String r3 = "listenerKey"
            r7.putString(r3, r8)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r1.setData(r7)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            android.os.Handler r7 = r6.s     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            r7.sendMessage(r1)     // Catch: org.json.JSONException -> L64 java.lang.Throwable -> Lb6
            goto L83
        L64:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> Lb6
            r1.what = r2     // Catch: java.lang.Throwable -> Lb6
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb6
            r7.<init>()     // Catch: java.lang.Throwable -> Lb6
            r1.obj = r7     // Catch: java.lang.Throwable -> Lb6
            android.os.Bundle r7 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lb6
            r7.<init>()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r2 = "listenerKey"
            r7.putString(r2, r8)     // Catch: java.lang.Throwable -> Lb6
            r1.setData(r7)     // Catch: java.lang.Throwable -> Lb6
            android.os.Handler r7 = r6.s     // Catch: java.lang.Throwable -> Lb6
            r7.sendMessage(r1)     // Catch: java.lang.Throwable -> Lb6
        L83:
            com.baidu.lbsapi.auth.p r7 = com.baidu.lbsapi.auth.LBSAuthManager.h     // Catch: java.lang.Throwable -> Lb6
            if (r7 == 0) goto L8a
            r7.c()     // Catch: java.lang.Throwable -> Lb6
        L8a:
            int r7 = com.baidu.lbsapi.auth.LBSAuthManager.i     // Catch: java.lang.Throwable -> Lb6
            int r7 = r7 + (-1)
            com.baidu.lbsapi.auth.LBSAuthManager.i = r7     // Catch: java.lang.Throwable -> Lb6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb6
            r7.<init>()     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r8 = "httpRequest called mAuthCounter-- = "
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb6
            int r8 = com.baidu.lbsapi.auth.LBSAuthManager.i     // Catch: java.lang.Throwable -> Lb6
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb6
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb6
            com.baidu.lbsapi.auth.b.a(r7)     // Catch: java.lang.Throwable -> Lb6
            int r7 = com.baidu.lbsapi.auth.LBSAuthManager.i     // Catch: java.lang.Throwable -> Lb6
            if (r7 != 0) goto Lb4
            com.baidu.lbsapi.auth.p r7 = com.baidu.lbsapi.auth.LBSAuthManager.h     // Catch: java.lang.Throwable -> Lb6
            if (r7 == 0) goto Lb4
            r7.a()     // Catch: java.lang.Throwable -> Lb6
            r7 = 0
            com.baidu.lbsapi.auth.LBSAuthManager.h = r7     // Catch: java.lang.Throwable -> Lb6
        Lb4:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            return
        Lb6:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb6
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.a(java.lang.String, java.lang.String):void");
    }

    private void a(HashMap map, String str, String str2) {
        if (map == null || map.size() <= 0 || str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return;
        }
        try {
            String strA = r.a(str2);
            if (strA == null || strA.length() <= 0) {
                map.put(str, str2);
            } else {
                map.put(str, strA);
            }
        } catch (Exception e2) {
            map.put(str, str2);
            Log.e("LBSAuthManager", "encodeAuthParam", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0 || !jSONObject.has("en")) {
            return;
        }
        if (jSONObject.optInt("en", 0) == 0) {
            if (jSONObject.optString("ck").length() > 0) {
                this.m = c.a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        } else {
            a(jSONObject, "ak");
            a(jSONObject, "ck");
            a(jSONObject, "sk");
            a(jSONObject, "uid");
            b(jSONObject);
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject == null || jSONObject.length() <= 0 || str == null || str.length() <= 0 || !jSONObject.has(str)) {
            return;
        }
        try {
            byte[] bArrB = r.b(jSONObject.optString(str));
            if (bArrB != null && bArrB.length > 0) {
                jSONObject.put(str, new String(bArrB, StandardCharsets.UTF_8));
                if ("ck".equals(str)) {
                    this.m = bArrB;
                    return;
                }
                return;
            }
            jSONObject.put(str, "");
            jSONObject.put("decode_status", -1);
        } catch (Exception e2) {
            Log.e("LBSAuthManager", " decodeAuthResult ", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable hashtable, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(f3815a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        r.a();
        map.put(com.umeng.analytics.pro.f.S, r.b() != null ? r.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        b.a("url:https://api.map.baidu.com/sdkcs/verify");
        map.put("output", BodyData.TYPE_JSON);
        a(map, "ak", strA2);
        b.a("ak:" + ((String) map.get("ak")));
        a(map, "mcode", d.a(f3815a));
        map.put(RemoteMessageConst.FROM, "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(o) ? getCUID() : r;
        b.a("cuid:" + r);
        if (TextUtils.isEmpty(cuid)) {
            map.put(EngineImpl.KEY_CUID, "");
        } else {
            map.put(EngineImpl.KEY_CUID, cuid);
        }
        map.put("pcn", f3815a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strI = i();
        if (!TextUtils.isEmpty(strI)) {
            map.put("extend", strI);
        }
        e eVar = new e(f3815a);
        this.f = eVar;
        eVar.a(map, str3, i2, str4, str5, new n(this, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, String str, Hashtable hashtable, String[] strArr, String str2, String str3, int i2, String str4, String str5) {
        String strA;
        String strA2 = a(f3815a, str2);
        if (strA2 == null || strA2.equals("")) {
            return;
        }
        HashMap map = new HashMap();
        r.a();
        map.put(com.umeng.analytics.pro.f.S, r.b() != null ? r.b() : "");
        map.put("url", "https://api.map.baidu.com/sdkcs/verify");
        map.put("output", BodyData.TYPE_JSON);
        a(map, "ak", strA2);
        map.put(RemoteMessageConst.FROM, "lbs_yunsdk");
        if (hashtable != null && hashtable.size() > 0) {
            for (Map.Entry entry : hashtable.entrySet()) {
                String str6 = (String) entry.getKey();
                String str7 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                    map.put(str6, str7);
                }
            }
        }
        String cuid = !TextUtils.isEmpty(o) ? getCUID() : r;
        b.a("sendAuthRequests : cuid: " + cuid);
        if (TextUtils.isEmpty(cuid)) {
            map.put(EngineImpl.KEY_CUID, "");
        } else {
            map.put(EngineImpl.KEY_CUID, cuid);
        }
        map.put("pcn", f3815a.getPackageName());
        map.put("version", VERSION);
        map.put("macaddr", "");
        try {
            strA = d.a();
        } catch (Exception unused) {
            strA = "";
        }
        if (TextUtils.isEmpty(strA)) {
            map.put("language", "");
        } else {
            map.put("language", strA);
        }
        if (z) {
            map.put("force", z ? "1" : "0");
        }
        if (str == null) {
            map.put("from_service", "");
        } else {
            map.put("from_service", str);
        }
        String strI = i();
        if (!TextUtils.isEmpty(strI)) {
            map.put("extend", strI);
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String strA3 = r.a(strArr[i3]);
            if (strA3 == null || strA3.length() <= 0) {
                strArr2[i3] = strArr[i3];
            } else {
                strArr2[i3] = strA3;
            }
        }
        g gVar = new g(f3815a);
        this.g = gVar;
        gVar.a(map, strArr2, str3, i2, str4, str5, new o(this, str2));
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        if (jSONObject.has("ck")) {
            jSONObject.remove("ck");
        }
        if (jSONObject.has("en")) {
            jSONObject.remove("en");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        String string;
        String strA = a(f3815a, str);
        try {
            JSONObject jSONObject = new JSONObject(j());
            if (!jSONObject.has("ak")) {
                return true;
            }
            if (jSONObject.has("en") && jSONObject.getInt("en") == 1) {
                a(jSONObject, "ak");
            }
            string = jSONObject.getString("ak");
        } catch (JSONException e2) {
            e2.printStackTrace();
            string = "";
        }
        return (strA == null || string == null || strA.equals(string)) ? false : true;
    }

    private void c(String str) {
        f3815a.getSharedPreferences("authStatus_" + a(f3815a), 0).edit().putString("status", str).apply();
    }

    public static LBSAuthManager getInstance(Context context) {
        if (k == null) {
            synchronized (LBSAuthManager.class) {
                if (k == null) {
                    k = new LBSAuthManager(context);
                }
            }
        } else if (context != null) {
            f3815a = context;
        } else if (b.f3818a) {
            b.c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return k;
    }

    private void h() {
        synchronized (LBSAuthManager.class) {
            if (h == null) {
                p pVar = new p(BaseMonitor.ALARM_POINT_AUTH);
                h = pVar;
                pVar.start();
                while (h.f3846a == null) {
                    try {
                        b.a("wait for create auth thread.");
                        Thread.sleep(3L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    private String i() {
        try {
            JSONObject jSONObject = new JSONObject(j());
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    private String j() {
        return f3815a.getSharedPreferences("authStatus_" + a(f3815a), 0).getString("status", "{\"status\":601}");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:6:0x0007, B:9:0x0013, B:12:0x001e, B:14:0x0037, B:15:0x003c, B:17:0x0044, B:20:0x004e, B:23:0x0089, B:27:0x00a2, B:29:0x00a9, B:32:0x00ae, B:33:0x00d8, B:35:0x00da, B:26:0x009f, B:38:0x00dd), top: B:44:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int authenticate(boolean r12, java.lang.String r13, java.util.Hashtable r14, com.baidu.lbsapi.auth.LBSAuthManagerListener r15) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.authenticate(boolean, java.lang.String, java.util.Hashtable, com.baidu.lbsapi.auth.LBSAuthManagerListener):int");
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.m) != null && bArr.length > 0) {
            try {
                byte[] bArrA = c.a(str.getBytes(StandardCharsets.UTF_8));
                byte[] bArr2 = this.m;
                return new String(a.a(bArr2, bArr2, bArrA), StandardCharsets.UTF_8);
            } catch (Exception e2) {
                Log.e("LBSAuthManager", "decodeAESMessage", e2);
            }
        }
        return null;
    }

    public String getCUID() {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        if (f3815a == null) {
            return "";
        }
        try {
            b.a("mIsPrivacyMode " + q);
            if (q) {
                com.baidu.a.a.a.a.a.a(!TextUtils.isEmpty(o) ? o : Settings.Secure.getString(f3815a.getContentResolver(), "android_id"));
                String strA = com.baidu.a.a.a.a.a.a(f3815a);
                r = strA;
                b.a("getCUID: " + strA);
                return strA;
            }
            SharedPreferences sharedPreferences = f3815a.getSharedPreferences("Map_Privacy", 0);
            if (sharedPreferences.contains(EngineImpl.KEY_CUID)) {
                return sharedPreferences.getString(EngineImpl.KEY_CUID, "");
            }
            String str = q.a(UUID.randomUUID().toString().getBytes(), true) + "|MAPSDK001";
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(EngineImpl.KEY_CUID, str);
            editorEdit.apply();
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getKey() {
        Context context = f3815a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f3815a;
        return context == null ? "" : d.a(context);
    }

    public boolean getPrivacyMode() {
        return q;
    }

    public String getPublicKey(Context context) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (f3815a == null || TextUtils.isEmpty(str)) {
            return;
        }
        o = str;
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        d = str;
        e = str2;
    }

    public void setKey(String str) {
        if (f3815a == null || TextUtils.isEmpty(str)) {
            return;
        }
        n = str;
    }

    public void setPackageName(String str) {
        p = str;
    }

    public void setPrivacyMode(boolean z) {
        Context context = f3815a;
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z) {
            editorEdit.putBoolean("privacyMode", z);
            editorEdit.apply();
        } else {
            z = sharedPreferences.getBoolean("privacyMode", false);
        }
        q = z;
    }

    public void setProxy(String str, int i2) {
        f3816b = str;
        f3817c = i2;
    }
}
