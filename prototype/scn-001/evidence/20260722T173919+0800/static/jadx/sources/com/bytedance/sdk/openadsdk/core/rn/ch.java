package com.bytedance.sdk.openadsdk.core.rn;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class ch {
    private static String ae = null;
    private static String g = null;
    public static int j = 0;
    private static int tl = Integer.MAX_VALUE;
    public static int xt;
    private static final CharSequence cw = "sony";
    private static final CharSequence r = "amigo";
    private static final CharSequence up = "funtouch";
    private static final CharSequence m = LiveConfigKey.ORIGIN;

    public static class j implements Callable<String> {
        private String j;

        public j(String str) {
            this.j = str;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            System.currentTimeMillis();
            String strXt = ch.xt(this.j);
            System.currentTimeMillis();
            if (!TextUtils.isEmpty(strXt)) {
                try {
                    h.j("rom_info").j("rom_property_info", strXt);
                } catch (Throwable unused) {
                }
            }
            return strXt;
        }
    }

    private static String a() {
        try {
            return h.j("rom_info").xt("rom_property_info", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean ae() {
        String strXt = xt("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(strXt)) {
            return false;
        }
        return strXt.toLowerCase().contains(up) || strXt.toLowerCase().contains(LiveConfigKey.ORIGIN);
    }

    public static boolean av() {
        if (j == 0) {
            try {
                Class.forName("miui.os.Build");
                j = 1;
            } catch (Exception unused) {
            }
        }
        return j == 1;
    }

    public static String az() {
        if (TextUtils.isEmpty(g)) {
            g = ch();
        }
        return g;
    }

    private static String ch() {
        if (av()) {
            return cw();
        }
        if (kt()) {
            return r();
        }
        if (f()) {
            return up();
        }
        String strM = m();
        if (!TextUtils.isEmpty(strM)) {
            return strM;
        }
        if (ae()) {
            return tl();
        }
        if (g()) {
            return qv();
        }
        if (vl()) {
            return xt();
        }
        String strJy = jy();
        if (!TextUtils.isEmpty(strJy)) {
            return strJy;
        }
        if (Build.MANUFACTURER.toLowerCase(Locale.ROOT).contains("oneplus")) {
            return "oneplus_" + Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
        }
        if (x()) {
            return "honor_" + tj();
        }
        if (oq()) {
            return "freeme_" + tj();
        }
        return Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
    }

    public static String cw() {
        if (!av()) {
            return "";
        }
        return "miui_" + xt("ro.miui.ui.version.name") + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
    }

    public static boolean f() {
        if (tl == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strOq = uf.oq("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.ROOT).contains(strOq)) {
                tl = 0;
            } else {
                tl = 1;
            }
        }
        return tl == 1;
    }

    public static boolean g() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(r);
    }

    public static boolean i() {
        if (xt == 0) {
            try {
                Class.forName("com.huawei.system.BuildEx");
                xt = 1;
            } catch (Exception unused) {
            }
        }
        return xt == 1;
    }

    public static String j() {
        if (TextUtils.isEmpty(ae)) {
            ae = s();
        }
        return ae;
    }

    public static String jy() {
        if (!ws()) {
            return "";
        }
        return "eui_" + xt("ro.letv.release.version") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static boolean kt() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String m() {
        String strTj = tj();
        if (strTj == null) {
            return "";
        }
        if (!strTj.toLowerCase().contains("emotionui") && !strTj.toLowerCase().contains("magicui")) {
            return "";
        }
        return strTj + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static boolean mi() {
        try {
            String str = Build.MANUFACTURER;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.toLowerCase().contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("romUtils", e.getMessage());
            return false;
        }
    }

    public static boolean oq() {
        try {
            return "FreemeOS".equalsIgnoreCase(xt("ro.build.freemeos_label"));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String qv() {
        return Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + xt("ro.gn.sv.version");
    }

    public static String r() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    private static String s() {
        String str = Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
        String str2 = Build.MANUFACTURER;
        if (av()) {
            return "miui_".concat(String.valueOf(str));
        }
        if (i()) {
            return "huawei_".concat(String.valueOf(str));
        }
        Locale locale = Locale.ROOT;
        return str2.toLowerCase(locale).contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) ? "oppo_".concat(String.valueOf(str)) : str2.toLowerCase(locale).contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO) ? "vivo_".concat(String.valueOf(str)) : str2.toLowerCase(locale).contains("oneplus") ? "oneplus_".concat(String.valueOf(str)) : str;
    }

    public static String tj() {
        return cw("ro.build.version.emui");
    }

    public static String tl() {
        return "vivo_" + xt("ro.vivo.os.build.display.id") + HXBridgeUtil.UNDERLINE_STR + xt("ro.vivo.product.version");
    }

    public static String up() {
        if (!f()) {
            return "";
        }
        return "coloros_" + xt("ro.build.version.kllkrom") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static boolean v() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean vl() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean w() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                if (str.toLowerCase().contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO)) {
                    return true;
                }
                return str.toLowerCase().contains("realme");
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("romUtil", e.getMessage());
        }
        return false;
    }

    public static boolean ws() {
        return !TextUtils.isEmpty(xt("ro.letv.release.version"));
    }

    public static boolean x() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) || "HONOR".equalsIgnoreCase(str2);
    }

    public static String xt() {
        return xt("ro.build.uiversion") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static String xt(String str) {
        com.bytedance.sdk.component.r.up upVar = (com.bytedance.sdk.component.r.up) AutoService.j(com.bytedance.sdk.component.r.up.class);
        return upVar != null ? upVar.j(str) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String cw(String str) {
        String strA;
        try {
            strA = a();
            try {
                if (TextUtils.isEmpty(strA)) {
                    final com.bytedance.sdk.component.oq.tl tlVar = new com.bytedance.sdk.component.oq.tl(new j(str), 5, 2);
                    com.bytedance.sdk.component.oq.ae.cw(new com.bytedance.sdk.component.oq.g("getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.core.rn.ch.1
                        @Override // java.lang.Runnable
                        public void run() {
                            tlVar.run();
                        }
                    });
                    strA = (String) tlVar.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strA = "";
        }
        return strA == null ? "" : strA;
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            str = tj();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || v();
    }
}
