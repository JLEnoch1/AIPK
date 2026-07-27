package com.bytedance.msdk.tl;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final CharSequence cw = "sony";
    private static final CharSequence r = "amigo";
    private static final CharSequence up = "funtouch";
    private static final ExecutorService m = com.bytedance.msdk.j.up.m.j("romutils", 2, new RejectedExecutionHandler() { // from class: com.bytedance.msdk.tl.a.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });
    public static boolean j = false;
    public static boolean xt = false;

    public static class j implements Callable<String> {
        private final String j;

        public j(String str) {
            this.j = str;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strXt = a.xt(this.j);
            com.bytedance.msdk.j.up.cw.j("RomUtils", "property:" + strXt + ",getSystemProperty use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(strXt)) {
                try {
                    com.bytedance.msdk.j.up.cw.cw("RomUtils", "SP-getPropertyFromSP:".concat(String.valueOf(strXt)));
                    l.j("rom_info", com.bytedance.msdk.core.xt.getContext()).j("rom_property_info", strXt);
                } catch (Throwable unused) {
                }
            }
            return strXt;
        }
    }

    public static boolean ae() {
        String strCw = cw("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strCw) && strCw.toLowerCase().contains(up);
    }

    public static String av() {
        if (az()) {
            try {
                return "smartisan_".concat(String.valueOf(cw("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static boolean az() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String cw() {
        return cw("ro.build.uiversion") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static String g() {
        return Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + cw("ro.gn.sv.version");
    }

    public static String i() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static String jy() {
        String strWs = ws();
        if (strWs == null || !strWs.toLowerCase().contains("emotionui")) {
            return "";
        }
        return strWs + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    private static String kt() {
        try {
            String strXt = l.j("rom_info", com.bytedance.msdk.core.xt.getContext()).xt("rom_property_info", "");
            com.bytedance.msdk.j.up.cw.xt("RomUtils", "get Property From SP...=".concat(String.valueOf(strXt)));
            return strXt;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String m() {
        return cw("ro.vivo.os.build.display.id") + HXBridgeUtil.UNDERLINE_STR + cw("ro.vivo.product.version");
    }

    public static String mi() {
        if (!w()) {
            return "";
        }
        return "coloros_" + cw("ro.build.version.opporom") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static String oq() {
        if (!qv()) {
            return "";
        }
        return "eui_" + cw("ro.letv.release.version") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static boolean qv() {
        return !TextUtils.isEmpty(cw("ro.letv.release.version"));
    }

    public static boolean r() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean tl() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(r);
    }

    public static boolean up() {
        if (!xt) {
            try {
                Class.forName("miui.os.Build");
                j = true;
                xt = true;
                return true;
            } catch (Exception unused) {
                xt = true;
            }
        }
        return j;
    }

    public static String vl() {
        if (!up()) {
            return "";
        }
        return "miui_" + cw("ro.miui.ui.version.name") + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
    }

    public static boolean w() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO);
    }

    public static String ws() {
        return cw("ro.build.version.emui");
    }

    public static boolean xt() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    private static String cw(String str) {
        String strKt;
        try {
            strKt = kt();
            try {
                if (TextUtils.isEmpty(strKt)) {
                    FutureTask futureTask = new FutureTask(new j(str));
                    m.execute(futureTask);
                    strKt = (String) futureTask.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strKt = "";
        }
        return strKt == null ? "" : strKt;
    }

    public static String j() {
        if (az()) {
            return av();
        }
        if (up()) {
            return vl();
        }
        if (xt()) {
            return i();
        }
        if (w()) {
            return mi();
        }
        String strJy = jy();
        if (!TextUtils.isEmpty(strJy)) {
            return strJy;
        }
        if (ae()) {
            return m();
        }
        if (tl()) {
            return g();
        }
        if (r()) {
            return cw();
        }
        String strOq = oq();
        return !TextUtils.isEmpty(strOq) ? strOq : Build.DISPLAY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String xt(String str) {
        com.bytedance.sdk.component.r.up upVar = (com.bytedance.sdk.component.r.up) AutoService.j(com.bytedance.sdk.component.r.up.class);
        return upVar != null ? upVar.j(str) : "";
    }
}
