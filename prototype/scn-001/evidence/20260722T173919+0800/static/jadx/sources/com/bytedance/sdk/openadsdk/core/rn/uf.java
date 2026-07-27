package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import com.bytedance.sdk.openadsdk.core.tj.aq;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.rr;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class uf {
    public static volatile long ae = 0;
    public static volatile int cw = 0;
    public static volatile int j = 0;
    public static volatile long m = 0;
    private static long qv = -1;
    public static volatile String r = null;
    public static volatile int tl = -1;
    public static volatile long up = 0;
    private static volatile boolean vl = false;
    public static volatile int xt;
    private static final AtomicBoolean jy = new AtomicBoolean(false);
    private static volatile String ws = "";
    private static volatile String az = null;
    private static volatile String av = null;
    private static volatile String i = null;
    public static String g = null;
    public static String oq = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rn.uf$4, reason: invalid class name */
    static class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String unused = uf.ws = uf.av(new SSWebView(com.bytedance.sdk.openadsdk.core.v.getContext()).getUserAgentString());
                com.bytedance.sdk.openadsdk.core.cw.r.j().r("sdk_local_web_ua", uf.ws);
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rn.uf$5, reason: invalid class name */
    static class AnonymousClass5 implements FilenameFilter {
        private Pattern j = Pattern.compile("^cpu[0-9]+$");

        AnonymousClass5() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.j.matcher(str).matches();
        }
    }

    public static void a() {
        if (vl) {
            return;
        }
        vl = true;
        com.bytedance.sdk.component.qv.ae.j jVarJ = com.bytedance.sdk.component.qv.ae.j.j();
        jVarJ.j("open_sass_live", new com.bytedance.sdk.openadsdk.core.g.j.xt.qv());
        jVarJ.j("open_miniapp", new com.bytedance.sdk.openadsdk.core.g.j.xt.vl());
        jVarJ.j("open_landing_page", new com.bytedance.sdk.openadsdk.core.g.j.xt.oq());
        jVarJ.j("download", new com.bytedance.sdk.openadsdk.core.g.j.xt.ae());
        jVarJ.j("open_scheme", new com.bytedance.sdk.openadsdk.core.g.j.xt.jy());
        jVarJ.j("open_policy", new com.bytedance.sdk.openadsdk.core.g.j.xt.ws());
        jVarJ.j("end_card", new com.bytedance.sdk.openadsdk.core.g.j.xt.g());
        jVarJ.j("common_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.j());
        jVarJ.j("desc_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.xt());
        jVarJ.j("permission_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.cw());
        jVarJ.j("privacy_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.r());
        jVarJ.j("registration_pop", new com.bytedance.sdk.openadsdk.core.g.j.xt.up());
        jVarJ.j("dislike_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.m());
        jVarJ.j("download_popup", new com.bytedance.sdk.openadsdk.core.g.j.xt.tl());
        jVarJ.j("reward_again", new com.bytedance.sdk.openadsdk.core.g.j.xt.w());
        jVarJ.j("reward_continue", new com.bytedance.sdk.openadsdk.core.g.j.xt.w());
        jVarJ.j("close_reward", new com.bytedance.sdk.openadsdk.core.g.j.xt.i());
        jVarJ.j("report_event", new com.bytedance.sdk.openadsdk.core.g.j.xt.az());
        jVarJ.j("report_stats", new com.bytedance.sdk.openadsdk.core.g.j.xt.av());
    }

    public static boolean ae(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt;
        if (nVar == null || (jSONObjectOt = nVar.ot()) == null) {
            return false;
        }
        try {
            int iOptInt = new JSONObject(jSONObjectOt.optString("compliance_data")).optJSONObject("ad").optInt("pricing_type");
            return iOptInt == 3 || iOptInt == 6;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("ToolUtils", "error:" + e.getMessage());
            return false;
        }
    }

    public static String av(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return "";
        }
        com.bytedance.sdk.openadsdk.core.tj.up upVarBy = nVar.by();
        String strXt = upVarBy != null ? upVarBy.xt() : null;
        return TextUtils.isEmpty(strXt) ? nVar.w() : strXt;
    }

    private static boolean c() {
        try {
            return "mounted".equals(com.bytedance.sdk.openadsdk.l.cw.j());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String ch() {
        return wq.xt(String.format("https://%s", "applog.bytedance.net/service/2/app_log_test/"));
    }

    public static boolean cw(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (xt(context)) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0) != null;
            } catch (Throwable unused) {
                return false;
            }
        }
        if (com.bytedance.sdk.openadsdk.core.v.xt().kj()) {
            return j(str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed() {
        try {
            ws = av(WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.v.getContext()));
            com.bytedance.sdk.openadsdk.core.cw.r.j().r("sdk_local_web_ua", ws);
            jy.set(false);
        } catch (Throwable unused) {
        }
    }

    public static int f() {
        if (tl >= 0) {
            return tl;
        }
        int iXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("is_root", -1);
        tl = iXt;
        return iXt;
    }

    public static int g(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        if (jSONObjectOt != null) {
            return jSONObjectOt.optInt("rit", 0);
        }
        return 0;
    }

    public static String i(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return (nVar.by() == null || TextUtils.isEmpty(nVar.by().cw())) ? !TextUtils.isEmpty(nVar.rs()) ? nVar.rs() : !TextUtils.isEmpty(nVar.hw()) ? nVar.hw() : "" : nVar.by().cw();
    }

    public static String j(int i2) {
        switch (i2) {
            case 1:
                return "embeded_ad_landingpage";
            case 2:
                return "banner_ad_landingpage";
            case 3:
                return "interaction_landingpage";
            case 4:
                return "splash_ad_landingpage";
            case 5:
                return "fullscreen_interstitial_ad_landingpage";
            case 6:
                return "draw_ad_landingpage";
            case 7:
                return "rewarded_video_landingpage";
            default:
                return null;
        }
    }

    public static boolean j(Context context, String str) {
        Intent intentXt;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (xt(context)) {
                    if (!cw(context, str) || (intentXt = xt(context, str)) == null) {
                        return false;
                    }
                    intentXt.putExtra("START_ONLY_FOR_ANDROID", true);
                    com.bytedance.sdk.component.utils.xt.j(context, intentXt, null);
                    return true;
                }
                Intent intentXt2 = xt(context, str);
                if (intentXt2 == null) {
                    return false;
                }
                intentXt2.putExtra("START_ONLY_FOR_ANDROID", true);
                context.startActivity(intentXt2);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static String jy(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        return jSONObjectOt != null ? jSONObjectOt.optString("req_id", "") : "";
    }

    public static long kt() {
        if (ae > 0) {
            return ae;
        }
        long jXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("sdcard_storage", 0L);
        ae = jXt;
        return jXt;
    }

    public static void l() {
        String strLg = com.bytedance.sdk.openadsdk.core.v.xt().lg();
        try {
            Matcher matcher = Pattern.compile("\\|\\|([a-zA-Z0-9.-]+)\\^").matcher(strLg);
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (!TextUtils.isEmpty(strGroup)) {
                    com.bytedance.sdk.openadsdk.core.tj.gq.j.add(strGroup);
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strLg)) {
            return;
        }
        Set<String> set = com.bytedance.sdk.openadsdk.core.tj.gq.j;
        if (set.isEmpty()) {
            set.add("empty");
        }
    }

    public static boolean m(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return false;
        }
        int iTl = tl(nVar);
        return iTl == 3 || iTl == 4;
    }

    public static long mi() {
        if (m > 0) {
            return m;
        }
        long jXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("free_storage", 0L);
        m = jXt;
        return jXt;
    }

    public static String oq(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        return jSONObjectOt != null ? jSONObjectOt.optString("origin_req_id", "") : "";
    }

    public static String qv(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        return jSONObjectOt != null ? jSONObjectOt.optString("customer_id", "") : "";
    }

    public static boolean r() {
        return (com.bytedance.sdk.openadsdk.core.oq.i() == null || com.bytedance.sdk.openadsdk.core.oq.i().j()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rn() {
        List<String> listOv;
        com.bytedance.sdk.openadsdk.core.p.oq oqVarXt = com.bytedance.sdk.openadsdk.core.v.xt();
        if (com.bytedance.sdk.openadsdk.core.oq.i().e()) {
            com.bytedance.sdk.openadsdk.core.oq.i().tl(false);
            return;
        }
        if (oqVarXt.u() || (listOv = oqVarXt.ov()) == null) {
            return;
        }
        int iWo = oqVarXt.wo();
        for (int i2 = 0; i2 < iWo && i2 < listOv.size(); i2++) {
            Uri uri = Uri.parse(listOv.get(i2));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            j(com.bytedance.sdk.openadsdk.core.v.getContext(), intent, true);
        }
    }

    public static String s() {
        return g() + ".openadsdk.permission.TT_PANGOLIN";
    }

    public static long tj() {
        try {
            if (!c()) {
                return 0L;
            }
            StatFs statFs = new StatFs(com.bytedance.sdk.openadsdk.api.plugin.xt.j(com.bytedance.sdk.openadsdk.core.v.getContext(), null).getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r("ToolUtils", th.getMessage());
            return 0L;
        }
    }

    public static int tl(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        if (jSONObjectOt != null) {
            return jSONObjectOt.optInt("ad_slot_type", 0);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void uf() {
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("tt-webua") { // from class: com.bytedance.sdk.openadsdk.core.rn.uf.3
            @Override // java.lang.Runnable
            public void run() {
                uf.ed();
            }
        });
    }

    public static int up(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return (i2 == 3 || i2 == 4 || i2 == 7 || i2 == 8) ? 5 : 3;
        }
        return 4;
    }

    public static boolean up(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return false;
        }
        int iTl = tl(nVar);
        return iTl == 5 || iTl == 1 || iTl == 2;
    }

    public static boolean v() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static double vl(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return cw(nVar.ot());
    }

    public static String w(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return !TextUtils.isEmpty(nVar.hw()) ? nVar.hw() : !TextUtils.isEmpty(nVar.zk()) ? nVar.zk() : "";
    }

    private static String wq() {
        String string;
        long j2;
        try {
            String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("sdk_local_web_ua", "");
            if (TextUtils.isEmpty(strCw)) {
                string = null;
                j2 = 0;
            } else {
                JSONObject jSONObject = new JSONObject(strCw);
                string = jSONObject.getString("value");
                j2 = jSONObject.getLong("time");
                ws = string;
            }
            if (TextUtils.isEmpty(string)) {
                ed();
            } else if (System.currentTimeMillis() - j2 > 259200000 && jy.compareAndSet(false, true)) {
                new com.bytedance.sdk.openadsdk.core.r.xt("device_get_webua").j(5).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.uf.2
                    @Override // java.lang.Runnable
                    public void run() {
                        uf.uf();
                    }
                });
            }
        } catch (Throwable unused) {
        }
        return ws;
    }

    public static String x() {
        return wq.xt(Uri.parse(String.format("https://%s", w(com.bytedance.sdk.openadsdk.core.v.xt().kt()))).buildUpon().appendQueryParameter("datetime", new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(new Long(System.currentTimeMillis()).longValue()))).toString());
    }

    public static Intent xt(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 33 && !launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static String xt(int i2) {
        switch (i2) {
            case 1:
                return "banner_ad";
            case 2:
                return "interaction";
            case 3:
            case 4:
                return "splash_ad";
            case 5:
            default:
                return "embeded_ad";
            case 6:
                return "stream";
            case 7:
                return "rewarded_video";
            case 8:
                return "fullscreen_interstitial_ad";
            case 9:
                return "draw_ad";
        }
    }

    public static int az(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        if (jSONObjectOt != null) {
            return jSONObjectOt.optInt("price", 0);
        }
        return 0;
    }

    public static double m(String str) {
        return cw(cw(str));
    }

    public static boolean r(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar != null) {
            boolean z = tl(nVar) == 5;
            if (hh.xt(nVar) == 7 && z) {
                return true;
            }
        }
        return false;
    }

    public static int up(String str) {
        return xt(cw(str));
    }

    public static String v(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return "";
        }
        String strIj = nVar.ij();
        return (!TextUtils.isEmpty(strIj) || nVar.et() == null) ? strIj : nVar.et().jy();
    }

    public static String vl() {
        if (!TextUtils.isEmpty(r) && !r.equals("0")) {
            return r;
        }
        String strCw = com.bytedance.sdk.openadsdk.core.cw.r.j().cw("total_memory", "0");
        r = strCw;
        return strCw;
    }

    public static int ws(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        if (jSONObjectOt != null) {
            return jSONObjectOt.optInt("pricing", 0);
        }
        return 0;
    }

    @HungeonFlag
    public static String g() {
        if (!TextUtils.isEmpty(i)) {
            return i;
        }
        if (com.bytedance.sdk.openadsdk.core.v.getContext() != null) {
            try {
                i = com.bytedance.sdk.openadsdk.core.v.getContext().getPackageName();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.cw("ToolUtils", "ToolUtils getPackageName throws exception :", th);
            }
        }
        return i;
    }

    public static int jy() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    public static String oq() {
        if (TextUtils.isEmpty(az) && com.bytedance.sdk.openadsdk.core.v.getContext() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.v.getContext().getPackageManager().getPackageInfo(g(), 0);
                az = String.valueOf(packageInfo.versionCode);
                av = packageInfo.versionName;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.cw("ToolUtils", "ToolUtils getVersionCode throws exception :", th);
            }
        }
        return az;
    }

    public static String qv() {
        if (TextUtils.isEmpty(av) && com.bytedance.sdk.openadsdk.core.v.getContext() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.v.getContext().getPackageManager().getPackageInfo(g(), 0);
                az = String.valueOf(packageInfo.versionCode);
                av = packageInfo.versionName;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.cw("ToolUtils", "ToolUtils getVersionName throws exception :", th);
            }
        }
        return av;
    }

    public static String tl() {
        return UUID.randomUUID().toString();
    }

    public static int az() {
        if (xt > 0) {
            return xt;
        }
        int iXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("cpu_max_freq", 0);
        xt = iXt;
        return iXt;
    }

    public static long jy(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        Matcher matcher = Pattern.compile("/([^/]+)/video/tos/cn").matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            if (TextUtils.isEmpty(strGroup)) {
                return 0L;
            }
            try {
                long j2 = Long.parseLong(strGroup, 16);
                return str.contains("v3-be-pack") ? j2 + 10800 : j2;
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public static String m() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i2 = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i2);
            strConcat = strSubstring.concat(" " + Locale.getDefault().getLanguage() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i2));
        }
        int length = strConcat.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = strConcat.charAt(i3);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static long r(String str) {
        return j(cw(str));
    }

    public static String tl(String str) {
        return j(str, false, 0);
    }

    public static long up() {
        return qv;
    }

    public static int ws() {
        if (j > 0) {
            return j;
        }
        int iXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("cpu_cnt", 0);
        j = iXt;
        return iXt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String av(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean f(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return nVar != null && TextUtils.equals(nVar.so(), nVar.fs()) && nVar.jl() == 3 && !TextUtils.isEmpty(v(nVar));
    }

    public static boolean kt(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null || com.bytedance.sdk.openadsdk.core.tj.kt.r(nVar)) {
            return false;
        }
        int iKt = nVar.kt();
        return iKt == 5 || iKt == 4;
    }

    public static JSONObject mi(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.ot();
    }

    public static String up(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Exception unused) {
            return "";
        }
    }

    public static long w() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static String mi(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", oq()).toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String r(Context context, String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            com.bytedance.sdk.component.utils.vl.j(th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static boolean vl(String str) {
        long jJy = jy(str);
        return jJy != 0 && System.currentTimeMillis() - (jJy * 1000) > 0;
    }

    public static String ae() {
        if (!TextUtils.isEmpty(ws)) {
            return ws;
        }
        return wq();
    }

    public static void cw() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.uf.1
                @Override // java.lang.Runnable
                public void run() {
                    uf.rn();
                }
            });
        } else {
            rn();
        }
    }

    public static long i() {
        if (up > 0) {
            return up;
        }
        long jXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("internal_storage", 0L);
        up = jXt;
        return jXt;
    }

    public static boolean tj(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return true;
        }
        int iAe = com.bytedance.sdk.openadsdk.core.v.xt().ae(g(nVar));
        if (iAe == 1) {
            return com.bytedance.sdk.component.utils.ws.r(com.bytedance.sdk.openadsdk.core.v.getContext());
        }
        if (iAe == 2) {
            return com.bytedance.sdk.component.utils.ws.up(com.bytedance.sdk.openadsdk.core.v.getContext()) || com.bytedance.sdk.component.utils.ws.r(com.bytedance.sdk.openadsdk.core.v.getContext()) || com.bytedance.sdk.component.utils.ws.m(com.bytedance.sdk.openadsdk.core.v.getContext());
        }
        if (iAe != 3) {
            return iAe != 5 || com.bytedance.sdk.component.utils.ws.r(com.bytedance.sdk.openadsdk.core.v.getContext()) || com.bytedance.sdk.component.utils.ws.m(com.bytedance.sdk.openadsdk.core.v.getContext());
        }
        return false;
    }

    public static boolean xt(Context context, Intent intent, boolean z) {
        Boolean boolJ;
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        String strJ = s.j(data);
        if (z && (boolJ = s.j(strJ, 86400000L)) != null) {
            return boolJ.booleanValue();
        }
        boolean zXt = xt(context, intent);
        s.j(strJ, Boolean.valueOf(zXt));
        return zXt;
    }

    public static String g(String str) {
        return j(str, false, 1);
    }

    private static String w(String str) {
        if (TextUtils.isEmpty(str)) {
            oq = "empty";
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        if (!str.contains("service/2/app_log")) {
            oq = str;
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        oq = null;
        return str;
    }

    public static String x(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        com.bytedance.sdk.openadsdk.core.tj.m mVarEt;
        if (nVar == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.tj.up upVarBy = nVar.by();
        String strR = upVarBy != null ? upVarBy.r() : null;
        if (TextUtils.isEmpty(strR) && (mVarEt = nVar.et()) != null) {
            strR = mVarEt.jy();
        }
        return TextUtils.isEmpty(strR) ? nVar.ij() : strR;
    }

    public static boolean ae(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static JSONObject cw(String str) {
        if (TextUtils.isEmpty(str) || str == null || str.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    public static JSONObject j(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    private static String i(String str) {
        if (TextUtils.isEmpty(str)) {
            g = "empty";
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        if (!str.contains("api-access")) {
            g = str;
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        g = null;
        return str;
    }

    public static int av() {
        if (cw > 0) {
            return cw;
        }
        int iXt = com.bytedance.sdk.openadsdk.core.cw.r.j().xt("cpu_min_freq", 0);
        cw = iXt;
        return iXt;
    }

    public static String oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) : "";
    }

    public static int[] qv(String str) {
        if (TextUtils.isEmpty(str)) {
            return new int[0];
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        int[] iArr = new int[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                iArr[i2] = Integer.parseInt(strArrSplit[i2]);
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    public static boolean xt() {
        try {
            PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.v.getContext().getPackageManager().getPackageInfo(com.bytedance.sdk.openadsdk.core.v.getContext().getPackageName(), 0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ROOT);
            return simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())).compareTo(simpleDateFormat.format(Long.valueOf(packageInfo.firstInstallTime))) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean cw(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        return nVar != null && tl(nVar) == 9;
    }

    private static double cw(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static boolean j(String str) {
        boolean zExists = j("data", str).exists();
        return !zExists ? j("media", str).exists() : zExists;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[Catch: Exception -> 0x0058, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {Exception -> 0x0058, blocks: (B:22:0x0054, B:25:0x005c), top: B:41:0x0054 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int cw(int r7) {
        /*
            r0 = 0
            r1 = 0
            r2 = r1
        L3:
            int r7 = r7 + (-1)
            if (r7 < 0) goto L6d
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L45
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L45
            r4.append(r7)     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = "/cpufreq/cpuinfo_max_freq"
            r4.append(r5)     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L45
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L45
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3f
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L3a
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L3a
            if (r2 <= r0) goto L2f
            r0 = r2
        L2f:
            r1.close()     // Catch: java.lang.Exception -> L36
            r3.close()     // Catch: java.lang.Exception -> L36
            goto L37
        L36:
        L37:
            r2 = r1
            r1 = r3
            goto L3
        L3a:
            r2 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L49
        L3f:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L49
        L45:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L49:
            java.lang.String r4 = "ToolUtils"
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L61
            com.bytedance.sdk.component.utils.vl.r(r4, r2)     // Catch: java.lang.Throwable -> L61
            if (r3 == 0) goto L5a
            r3.close()     // Catch: java.lang.Exception -> L58
            goto L5a
        L58:
            goto L5f
        L5a:
            if (r1 == 0) goto L5f
            r1.close()     // Catch: java.lang.Exception -> L58
        L5f:
            r2 = r3
            goto L3
        L61:
            r7 = move-exception
            if (r3 == 0) goto L67
            r3.close()     // Catch: java.lang.Exception -> L6c
        L67:
            if (r1 == 0) goto L6c
            r1.close()     // Catch: java.lang.Exception -> L6c
        L6c:
            throw r7
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rn.uf.cw(int):int");
    }

    public static Class m(int i2) {
        if (i2 == 2) {
            return TTNativePageActivity.class;
        }
        if (i2 == 3) {
            return TTVideoWebPageActivity.class;
        }
        if (i2 != 4) {
            return TTWebPageActivity.class;
        }
        return TTVideoScrollWebPageActivity.class;
    }

    private static File j(String str, String str2) {
        String str3 = System.getenv("EXTERNAL_STORAGE");
        if (str3 == null) {
            str3 = "/sdcard";
        }
        return new File(str3, "Android/" + str + HXBridgeUtil.SPLIT_MARK + str2);
    }

    private static boolean xt(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null) {
                if (listQueryIntentActivities.size() > 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean j(Context context, Intent intent, boolean z) {
        if (intent == null || context == null || !xt(context)) {
            return false;
        }
        return xt(context, intent, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[Catch: Exception -> 0x005b, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {Exception -> 0x005b, blocks: (B:24:0x0057, B:27:0x005f), top: B:43:0x0057 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int r(int r7) {
        /*
            r0 = 0
            r1 = 0
            r2 = r1
        L3:
            int r7 = r7 + (-1)
            if (r7 < 0) goto L70
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L48
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L48
            r4.append(r7)     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "/cpufreq/cpuinfo_min_freq"
            r4.append(r5)     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L48
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L48
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L42
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = r1.readLine()     // Catch: java.lang.Throwable -> L3d
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.Throwable -> L3d
            if (r2 >= r0) goto L2f
            goto L31
        L2f:
            if (r0 != 0) goto L32
        L31:
            r0 = r2
        L32:
            r1.close()     // Catch: java.lang.Exception -> L39
            r3.close()     // Catch: java.lang.Exception -> L39
            goto L3a
        L39:
        L3a:
            r2 = r1
            r1 = r3
            goto L3
        L3d:
            r2 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
            goto L4c
        L42:
            r1 = move-exception
            r6 = r2
            r2 = r1
            r1 = r3
            r3 = r6
            goto L4c
        L48:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L4c:
            java.lang.String r4 = "ToolUtils"
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L64
            com.bytedance.sdk.component.utils.vl.r(r4, r2)     // Catch: java.lang.Throwable -> L64
            if (r3 == 0) goto L5d
            r3.close()     // Catch: java.lang.Exception -> L5b
            goto L5d
        L5b:
            goto L62
        L5d:
            if (r1 == 0) goto L62
            r1.close()     // Catch: java.lang.Exception -> L5b
        L62:
            r2 = r3
            goto L3
        L64:
            r7 = move-exception
            if (r3 == 0) goto L6a
            r3.close()     // Catch: java.lang.Exception -> L6f
        L6a:
            if (r1 == 0) goto L6f
            r1.close()     // Catch: java.lang.Exception -> L6f
        L6f:
            throw r7
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rn.uf.r(int):int");
    }

    public static int xt(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "fullscreen_interstitial_ad":
                return 5;
            case "splash_ad":
            case "cache_splash_ad":
                return 4;
            case "interaction":
                return 3;
            case "draw_ad":
                return 6;
            default:
                return 1;
        }
    }

    public static boolean j(Context context, Intent intent) {
        if (intent == null || context == null || !xt(context)) {
            return false;
        }
        return xt(context, intent, false);
    }

    public static String xt(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return null;
        }
        try {
            return xt(tl(nVar));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static List<String> j() {
        ArrayList arrayList = new ArrayList();
        if (com.bytedance.sdk.openadsdk.core.v.xt().qo() && com.bytedance.sdk.openadsdk.core.oq.i().w().xt()) {
            Intent intent = new Intent("android.intent.action.MAIN");
            PackageManager packageManager = com.bytedance.sdk.openadsdk.core.v.getContext().getPackageManager();
            if (Build.VERSION.SDK_INT >= 23) {
                Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 131072).iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (activityInfo != null) {
                        String str = activityInfo.packageName;
                        if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private static int xt(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public static Map<String, Object> xt(boolean z, com.bytedance.sdk.openadsdk.core.tj.n nVar, long j2, long j3, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", nVar.fs());
        map.put("load_time", Long.valueOf(j2));
        if (!z) {
            map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Long.valueOf(j3));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put("error_message", str);
        }
        return map;
    }

    public static long cw(Context context) {
        int i2;
        try {
            i2 = context.getApplicationInfo().targetSdkVersion;
            try {
                com.bytedance.sdk.component.utils.vl.j("ToolUtils", "targetSdkVersion = ", Integer.valueOf(i2));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i2 = -1;
        }
        return i2;
    }

    public static boolean xt(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.v.getContext();
        }
        if (context == null) {
            com.bytedance.sdk.component.utils.vl.cw("params context is null");
            return false;
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder("can query all package = ");
        sb.append(!z);
        com.bytedance.sdk.component.utils.vl.j("ToolUtils", sb.toString());
        return !z;
    }

    public static long r(Context context) {
        int i2 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                i2 = context.getApplicationInfo().minSdkVersion;
                com.bytedance.sdk.component.utils.vl.j("ToolUtils", "minSdkVersion = ", Integer.valueOf(i2));
            }
        } catch (Throwable unused) {
        }
        return i2;
    }

    public static String xt(long j2, long j3) {
        return String.valueOf(((int) (Math.abs(j3 - j2) / 86400000)) + 1);
    }

    public static int j(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        int iAz = com.bytedance.sdk.openadsdk.core.v.xt().az();
        int iIntValue = 0;
        if (iAz != -1) {
            return (iAz == 0 || iAz != 1) ? 0 : 1;
        }
        try {
            rr rrVarAe = hh.ae(nVar);
            aq aqVarM = hh.m(nVar);
            if (rrVarAe != null) {
                String strM = rrVarAe.m();
                if (!TextUtils.isEmpty(strM)) {
                    iIntValue = Integer.valueOf(strM).intValue();
                }
            } else if (aqVarM != null) {
                String strVl = aqVarM.vl();
                if (!TextUtils.isEmpty(strVl)) {
                    iIntValue = Integer.valueOf(strVl).intValue();
                }
            }
            return iIntValue;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("tl", e.getMessage());
            return iIntValue;
        }
    }

    public static int xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (xtVar == null) {
            return 0;
        }
        try {
            return Integer.parseInt(xtVar.r());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String xt(com.bytedance.sdk.openadsdk.core.tj.n nVar, String str) {
        xp xpVarAl;
        if (nVar == null || (xpVarAl = nVar.al()) == null || xpVarAl.xt() != 1 || TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf("?") != -1) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        sb.append("open_method=");
        if (!com.bytedance.sdk.openadsdk.core.xt.j.xt.r.cw().j()) {
            sb.append(2);
            return sb.toString();
        }
        sb.append(xpVarAl.m());
        return sb.toString();
    }

    private static long j(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    public static String j(com.bytedance.sdk.openadsdk.core.tj.n nVar, String str) {
        JSONObject jSONObjectOt = nVar.ot();
        return jSONObjectOt != null ? jSONObjectOt.optString("rit", str) : str;
    }

    public static String j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        String strJ;
        try {
            JSONObject jSONObject = new JSONObject(xtVar.tj());
            int iOptInt = jSONObject.optInt("cypher");
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 3) {
                strJ = com.bytedance.sdk.component.utils.j.cw(strOptString);
            } else if (iOptInt == 4) {
                strJ = com.bytedance.sdk.component.panglearmor.g.j().j(strOptString);
                if (strJ == null) {
                    strJ = "";
                }
            } else {
                strJ = null;
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strJ).optJSONArray("creatives");
            StringBuilder sb = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    String strOptString2 = ((JSONObject) jSONArrayOptJSONArray.get(i2)).optString("material_key");
                    if (i2 != 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP + strOptString2);
                    } else {
                        sb.append(strOptString2);
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static void xt(Intent intent) {
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            intent.addFlags(268435456);
        } else if (com.bytedance.sdk.openadsdk.core.v.xt().mi(data.getScheme())) {
            intent.addFlags(805339136);
        } else {
            intent.addFlags(268435456);
        }
    }

    public static Map<String, Object> j(long j2, com.bytedance.sdk.openadsdk.core.tj.n nVar, com.bykv.vk.openvk.component.video.api.j jVar) {
        HashMap map = new HashMap();
        map.put("video_start_duration", Long.valueOf(j2));
        if (nVar != null) {
            if (!TextUtils.isEmpty(nVar.fs())) {
                map.put("creative_id", nVar.fs());
            }
            com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(nVar);
            if (cwVarWs != null) {
                map.put("video_resolution", cwVarWs.g());
                map.put("video_size", Long.valueOf(cwVarWs.up()));
            }
        }
        j(map, jVar);
        return map;
    }

    public static Map<String, Object> j(boolean z, com.bytedance.sdk.openadsdk.core.tj.n nVar, long j2, long j3, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", nVar.fs());
        map.put("load_time", Long.valueOf(j2));
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(nVar);
        if (cwVarWs != null) {
            map.put("video_size", Long.valueOf(cwVarWs.up()));
            map.put("video_resolution", cwVarWs.g());
            map.put("video_preload_size", Long.valueOf(Build.VERSION.SDK_INT >= 23 ? cwVarWs.av() : cwVarWs.up()));
        }
        if (!z) {
            map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Long.valueOf(j3));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put("error_message", str);
        }
        return map;
    }

    public static Map<String, Object> j(com.bytedance.sdk.openadsdk.core.tj.n nVar, long j2, com.bykv.vk.openvk.component.video.api.j jVar) {
        HashMap map = new HashMap();
        map.put("creative_id", nVar.fs());
        map.put("buffers_time", Long.valueOf(j2));
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(nVar);
        if (cwVarWs != null) {
            map.put("video_size", Long.valueOf(cwVarWs.up()));
            map.put("video_resolution", cwVarWs.g());
        }
        j(map, jVar);
        return map;
    }

    private static void j(Map<String, Object> map, com.bykv.vk.openvk.component.video.api.j jVar) {
        if (map.containsKey("video_resolution") || jVar == null) {
            return;
        }
        try {
            map.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(jVar.qv()), Integer.valueOf(jVar.vl())));
        } catch (Throwable unused) {
        }
    }

    public static String j(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("ToolUtils", e.toString());
            return "";
        }
    }

    public static boolean j(boolean z, com.bytedance.sdk.openadsdk.core.tj.n nVar, String str) {
        if (z || nVar == null) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.core.tj.i iVarM125if = nVar.m125if();
            if (!(nVar.mz() || (iVarM125if != null && iVarM125if.cw() == 2 && !iVarM125if.j() && com.bytedance.sdk.openadsdk.core.xt.j().xt("dpl_reject_by_dialog", false)))) {
                return false;
            }
            String strYb = nVar.yb();
            if (TextUtils.isEmpty(strYb) && iVarM125if != null && iVarM125if.up() == 1 && !TextUtils.isEmpty(iVarM125if.r())) {
                strYb = iVarM125if.r();
            }
            if (!TextUtils.isEmpty(strYb)) {
                com.bytedance.sdk.openadsdk.core.ed.j(strYb, nVar, str);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String j(String str, boolean z) {
        return j(str, z, 0);
    }

    private static String j(String str, boolean z, int i2) {
        String strQv = i2 == 0 ? com.bytedance.sdk.openadsdk.core.v.xt().qv() : i(com.bytedance.sdk.openadsdk.core.v.xt().av());
        String str2 = "/ad_union_qa/sdk/get_ads";
        if (com.bytedance.sdk.openadsdk.tools.xt.j() && com.bytedance.sdk.openadsdk.core.oq.i().zz() && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            strQv = com.bytedance.sdk.openadsdk.core.oq.i().kc();
            str = "/ad_union_qa/sdk/get_ads";
        }
        if (com.bytedance.sdk.openadsdk.core.oq.i().st() != null && g().equals("com.pangolin_demo.toutiao") && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            strQv = com.bytedance.sdk.openadsdk.core.oq.i().kc();
        } else {
            str2 = str;
        }
        String strJ = String.format("https://%s%s", strQv, str2);
        if (wq.j()) {
            if (!z) {
                strJ = wq.xt(strJ);
            }
            String strJ2 = wq.j("testIp.txt");
            if (strJ2 != null) {
                strJ = wq.j(strJ, strJ2);
            }
        }
        return z ? mi(strJ) : strJ;
    }

    public static boolean j(long j2, long j3) {
        long j4 = j3 - j2;
        return j4 < 86400000 && j4 > -86400000 && j(j2) == j(j3);
    }

    public static long j(long j2) {
        return (j2 + ((long) TimeZone.getDefault().getOffset(j2))) / 86400000;
    }

    public static Bundle j(int i2, Bundle bundle) {
        int i3 = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i4 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        float f = bundle.getFloat("callback_extra_key_reward_propose");
        boolean z = bundle.getBoolean("callback_extra_key_video_complete_reward");
        boolean z2 = bundle.getBoolean("callback_extra_key_is_server_verify");
        Bundle bundle2 = new Bundle();
        bundle2.putInt(TTRewardVideoAd.REWARD_EXTRA_KEY_ERROR_CODE, i4);
        bundle2.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_ERROR_MSG, string2);
        bundle2.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, string);
        bundle2.putInt(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, i3);
        bundle2.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_PROPOSE, f);
        bundle2.putBoolean(TTRewardVideoAd.REWARD_EXTRA_KEY_IS_SERVER_VERIFY, z2);
        if (i2 == 0) {
            bundle2.putBoolean(TTRewardVideoAd.REWARD_EXTRA_KEY_HAS_VIDEO_COMPLETE_REWARD, z);
        }
        return bundle2;
    }

    public static String j(int[] iArr) {
        if (iArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (i2 < iArr.length - 1) {
                sb.append(iArr[i2] + Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(iArr[i2]);
            }
        }
        return sb.toString();
    }

    public static void j(Intent intent, com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.v.xt().ej()) {
            intent.putExtra("multi_process_materialmeta", nVar.tv().toString());
            return;
        }
        String str = nVar.hashCode() + nVar.ej();
        intent.putExtra("multi_process_materialmeta_key", str);
        if (com.bytedance.sdk.component.utils.i.j(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            com.bytedance.sdk.openadsdk.core.x.j(str, nVar, com.bytedance.sdk.openadsdk.core.tj.n.class);
        } else {
            h.j("sp_meta").j(str, com.bytedance.sdk.component.utils.j.xt(nVar.tv().toString()));
        }
    }

    public static int j(Class cls) {
        if (TTWebPageActivity.class.equals(cls)) {
            return 0;
        }
        if (TTNativePageActivity.class.equals(cls)) {
            return 2;
        }
        if (TTVideoWebPageActivity.class.equals(cls)) {
            return 3;
        }
        return TTVideoScrollWebPageActivity.class.equals(cls) ? 4 : 0;
    }

    public static void j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null || map == null) {
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.v.xt().ej()) {
            map.put("multi_process_materialmeta", nVar.tv().toString());
            return;
        }
        String str = nVar.hashCode() + nVar.ej();
        map.put("multi_process_materialmeta_key", str);
        if (com.bytedance.sdk.component.utils.i.j(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            com.bytedance.sdk.openadsdk.core.x.j(str, nVar, com.bytedance.sdk.openadsdk.core.tj.n.class);
        } else {
            h.j("sp_meta").j(str, com.bytedance.sdk.component.utils.j.xt(nVar.tv().toString()));
        }
    }

    public static com.bytedance.sdk.openadsdk.core.tj.n j(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            String stringExtra = intent.getStringExtra("multi_process_materialmeta");
            if (!TextUtils.isEmpty(stringExtra)) {
                com.bytedance.sdk.openadsdk.core.tj.n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(new JSONObject(stringExtra));
                if (nVarJ != null) {
                    return nVarJ;
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw("ToolUtils", "getMaterialMeta from intent failed", e);
        }
        String stringExtra2 = intent.getStringExtra("multi_process_materialmeta_key");
        com.bytedance.sdk.openadsdk.core.tj.n nVar = (com.bytedance.sdk.openadsdk.core.tj.n) com.bytedance.sdk.openadsdk.core.x.xt(stringExtra2, com.bytedance.sdk.openadsdk.core.tj.n.class);
        if (nVar != null) {
            return nVar;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = h.j("sp_meta");
        String strCw = com.bytedance.sdk.component.utils.j.cw(xtVarJ.xt(stringExtra2, ""));
        try {
            if (TextUtils.isEmpty(strCw)) {
                com.bytedance.sdk.component.utils.vl.r("ToolUtils", "getMaterialMeta from keva failed , md5" + stringExtra2);
                return null;
            }
            return com.bytedance.sdk.openadsdk.core.j.j(new JSONObject(strCw));
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
            com.bytedance.sdk.component.utils.vl.cw("ToolUtils", "getMaterialMeta from keva failed", e2);
            return null;
        } finally {
            xtVarJ.j(stringExtra2);
        }
    }

    public static boolean j(String str, AtomicInteger atomicInteger) {
        if (TextUtils.isEmpty(str) || atomicInteger == null) {
            return true;
        }
        if (atomicInteger.get() == 1) {
            return false;
        }
        if (str.startsWith("bytedance") || str.startsWith("nativeapp")) {
            return true;
        }
        if (!(str.startsWith("https:") || str.startsWith("http:"))) {
            return true;
        }
        Set<String> set = com.bytedance.sdk.openadsdk.core.tj.gq.j;
        if (set.isEmpty()) {
            l();
        }
        String host = Uri.parse(str).getHost();
        if (TextUtils.isEmpty(host) || set.isEmpty()) {
            return true;
        }
        for (String str2 : set) {
            if (!TextUtils.isEmpty(str2) && host.contains(str2)) {
                return true;
            }
        }
        return false;
    }
}
