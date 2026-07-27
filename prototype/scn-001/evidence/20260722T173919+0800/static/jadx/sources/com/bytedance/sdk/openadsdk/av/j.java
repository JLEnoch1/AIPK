package com.bytedance.sdk.openadsdk.av;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import anetwork.channel.util.RequestConstant;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.j.xt.ae;
import com.bytedance.j.xt.m;
import com.bytedance.j.xt.up;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.p;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static void xt(final Context context) {
        ae.j(new m() { // from class: com.bytedance.sdk.openadsdk.av.j.1
            @Override // com.bytedance.j.xt.m
            public boolean j(final Throwable th, final Thread thread) {
                try {
                    qv.xt.ae(com.bytedance.sdk.openadsdk.core.h.j.j);
                    if (!j.xt(th, null)) {
                        return false;
                    }
                    com.bytedance.sdk.component.oq.ae.xt(new g("tt_crash_handle") { // from class: com.bytedance.sdk.openadsdk.av.j.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            p.j().j(thread, th);
                        }
                    });
                    return true;
                } catch (Throwable unused) {
                    return false;
                }
            }

            @Override // com.bytedance.j.xt.m
            public boolean j() {
                try {
                    return j.xt(null, Looper.getMainLooper().getThread());
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
        boolean z = false;
        boolean z2 = new SecureRandom().nextInt(10) == 0;
        Context applicationContext = context.getApplicationContext();
        up upVar = new up() { // from class: com.bytedance.sdk.openadsdk.av.j.2
            @Override // com.bytedance.j.xt.up
            public Map<String, Object> ae() {
                HashMap map = new HashMap();
                String strF = oq.i().f();
                if (TextUtils.isEmpty(strF)) {
                    strF = String.valueOf(com.bytedance.sdk.openadsdk.core.m.j().m());
                }
                map.put("host_appid", strF);
                map.put("sdk_version", "7.0.1.2");
                map.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
                map.put("channel", h.up());
                map.put("sdk_api_version", h.cw);
                return map;
            }

            @Override // com.bytedance.j.xt.up
            public String cw() {
                return com.bytedance.sdk.openadsdk.core.m.j().r();
            }

            @Override // com.bytedance.j.xt.up
            public Map<String, Object> j() {
                HashMap map = new HashMap();
                String strCw = com.bytedance.sdk.openadsdk.core.m.j().cw();
                if (TextUtils.isEmpty(strCw)) {
                    strCw = kt.cw();
                }
                if (!TextUtils.isEmpty(strCw)) {
                    map.put("device_id", strCw);
                }
                map.put("ac", com.bytedance.sdk.component.g.r.m.cw(context));
                map.put("aid", com.bytedance.sdk.openadsdk.core.m.j().m());
                map.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, com.bytedance.sdk.openadsdk.core.m.j().ae());
                String strQv = uf.qv();
                if (!TextUtils.isEmpty(strQv)) {
                    map.put("app_version", strQv);
                }
                String strOq = uf.oq();
                if (!TextUtils.isEmpty(strOq)) {
                    map.put("version_code", strOq);
                    try {
                        map.put("update_version_code", Integer.valueOf(strOq));
                    } catch (Exception e) {
                        map.put("update_version_code", 0);
                        e.getMessage();
                    }
                }
                map.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, "7.0.1.2");
                map.put("sdk_api_version", h.cw);
                map.put("device_platform", "android");
                map.put("os", AnalyticsConstants.SDK_TYPE);
                String strV = kt.v();
                map.put(bt.ac, strV);
                map.put("device_mode", strV);
                map.put("rom", ch.j());
                map.put("cpu_abi", Build.CPU_ABI);
                map.put(bt.F, Build.BRAND);
                map.put("channel", h.up());
                map.put("language", Locale.getDefault().getLanguage());
                map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
                try {
                    String strSubstring = Build.VERSION.RELEASE;
                    if (strSubstring != null && strSubstring.length() > 10) {
                        strSubstring = strSubstring.substring(0, 10);
                    }
                    map.put(bt.y, strSubstring);
                } catch (Exception unused) {
                }
                map.put("openudid", kt.m());
                map.put("dpi", String.valueOf(ed.tl(context)));
                map.put("resolution", ed.r(context) + ProxyConfig.MATCH_ALL_SCHEMES + ed.up(context));
                return map;
            }

            @Override // com.bytedance.j.xt.up
            public List<String> m() {
                return null;
            }

            @Override // com.bytedance.j.xt.up
            public String r() {
                return null;
            }

            @Override // com.bytedance.j.xt.up
            public Map<String, Integer> up() {
                return null;
            }

            @Override // com.bytedance.j.xt.up
            public String xt() {
                String strCw = kt.cw();
                return TextUtils.isEmpty(strCw) ? "0" : strCw;
            }
        };
        boolean z3 = (v.xt().to() & 2) == 0;
        if (z2 && (v.xt().to() & 1) == 0) {
            z = true;
        }
        ae.j(applicationContext, upVar, z3, z);
        tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.av.j.3
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.openadsdk.core.r.j.cw()) {
                    return;
                }
                boolean zW = v.xt().w();
                boolean zJ = j.j();
                if (zW && zJ) {
                    ae.j(new com.bytedance.j.j.xt() { // from class: com.bytedance.sdk.openadsdk.av.j.3.1
                    });
                }
            }
        }, PushUIConfig.dismissTime);
    }

    public static void j(Context context) {
        xt(context);
    }

    public static boolean j() {
        int iIntValue;
        try {
            String strZz = v.xt().zz();
            if (!TextUtils.isEmpty(strZz) && strZz.contains(";")) {
                String[] strArrSplit = strZz.split(";");
                if (strArrSplit.length != 2) {
                    return true;
                }
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                Long lValueOf = -1L;
                try {
                    lValueOf = Long.valueOf(Long.valueOf(str).longValue() * 60 * 1000);
                    iIntValue = Integer.valueOf(str2).intValue();
                } catch (Exception e) {
                    vl.xt("apm", "error", e.getMessage());
                    iIntValue = -1;
                }
                if (lValueOf.longValue() >= 0 && iIntValue >= 0 && iIntValue <= 60) {
                    if (lValueOf.longValue() == 0 || iIntValue == 0 || lValueOf.longValue() / ((long) iIntValue) < PushUIConfig.dismissTime) {
                        return false;
                    }
                    String strXt = xt();
                    StringBuilder sb = new StringBuilder();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (TextUtils.isEmpty(strXt)) {
                        sb.append(jCurrentTimeMillis);
                        j(sb.toString());
                        return true;
                    }
                    String[] strArrSplit2 = strXt.split(";");
                    int length = strArrSplit2.length;
                    if (length >= iIntValue && length != 0) {
                        boolean z = jCurrentTimeMillis - Long.valueOf(strArrSplit2[0]).longValue() > lValueOf.longValue();
                        int i = length - iIntValue;
                        for (int i2 = i; i2 < length; i2++) {
                            String str3 = strArrSplit2[i2];
                            if (i2 != i && !TextUtils.isEmpty(str3)) {
                                sb.append(str3);
                                sb.append(";");
                            }
                        }
                        sb.append(jCurrentTimeMillis);
                        j(sb.toString());
                        return z;
                    }
                    for (String str4 : strArrSplit2) {
                        sb.append(str4);
                        sb.append(";");
                    }
                    sb.append(jCurrentTimeMillis);
                    j(sb.toString());
                    return true;
                }
            }
            return true;
        } catch (Exception e2) {
            vl.j(e2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean xt(Throwable th, Thread thread) {
        StackTraceElement[] stackTrace;
        if (oq.i().la()) {
            return false;
        }
        if (th != null) {
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = thread != null ? thread.getStackTrace() : null;
        }
        String string = Arrays.toString(stackTrace);
        if (!(string.contains(BuildConfig.LIBRARY_PACKAGE_NAME) || string.contains("com.bytedance.sdk.component") || string.contains("com.bykv.vk") || string.contains("com.byted.csj.ext_impl") || string.contains("com.bytedance.adsdk") || string.contains("com.bytedance.msdk") || string.contains("com.bytedance.sdk.gromore") || string.contains("com.bytedance.sdk.openadsdk.mediation") || string.contains("bykvm"))) {
            return false;
        }
        Map<String, String> mapXt = com.bytedance.sdk.openadsdk.core.r.j().xt();
        if (mapXt != null) {
            if (string.contains("com.bytedance.sdk.openadsdk.core.nativeexpress")) {
                mapXt.put("express", RequestConstant.TRUE);
            }
            if (string.contains(com.bytedance.sdk.openadsdk.core.live.j.class.getPackage().getName()) || string.contains("com.bytedance.sdk.openadsdk.live") || string.contains("com.bykv.vk.openvk.live")) {
                mapXt.put("live_sdk", RequestConstant.TRUE);
            }
            if (!string.contains("com.bytedance.msdk") && !string.contains("com.bytedance.sdk.gromore") && !string.contains("com.bytedance.sdk.openadsdk.mediation") && !string.contains("bykvm")) {
                mapXt.put("mediation", RequestConstant.FALSE);
            } else {
                mapXt.put("mediation", RequestConstant.TRUE);
            }
            ae.j(com.bytedance.sdk.openadsdk.core.r.j().xt());
        }
        return true;
    }

    public static void j(String str) {
        com.bytedance.sdk.openadsdk.core.cw.r.j().xt("sp_apm_record", str);
    }

    public static String xt() {
        return com.bytedance.sdk.openadsdk.core.cw.r.j().cw("sp_apm_record", "");
    }
}
