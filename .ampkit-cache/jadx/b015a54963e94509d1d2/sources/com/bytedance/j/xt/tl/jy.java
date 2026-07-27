package com.bytedance.j.xt.tl;

import android.os.Build;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class jy {
    private static final CharSequence j = "sony";
    private static final CharSequence xt = "amigo";
    private static final CharSequence cw = "funtouch";

    public static String ae() {
        return Build.DISPLAY + HXBridgeUtil.UNDERLINE_STR + j("ro.gn.sv.version");
    }

    public static boolean cw() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean g() {
        return !TextUtils.isEmpty(j("ro.letv.release.version"));
    }

    public static String j() {
        if (cw.cw()) {
            return oq();
        }
        if (cw.r()) {
            return vl();
        }
        if (jy()) {
            return ws();
        }
        String strQv = qv();
        if (!TextUtils.isEmpty(strQv)) {
            return strQv;
        }
        if (up()) {
            return r();
        }
        if (m()) {
            return ae();
        }
        if (cw()) {
            return xt();
        }
        String strTl = tl();
        return !TextUtils.isEmpty(strTl) ? strTl : Build.DISPLAY;
    }

    public static boolean jy() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO);
    }

    public static boolean m() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains(xt);
    }

    public static String oq() {
        if (!cw.cw()) {
            return "";
        }
        return "miui_" + j("ro.miui.ui.version.name") + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.INCREMENTAL;
    }

    public static String qv() {
        String strJ = cw.j();
        if (strJ == null || !strJ.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return "";
        }
        return strJ + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static String r() {
        return j("ro.vivo.os.build.display.id") + HXBridgeUtil.UNDERLINE_STR + j("ro.vivo.product.version");
    }

    public static String tl() {
        if (!g()) {
            return "";
        }
        return "eui_" + j("ro.letv.release.version") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static boolean up() {
        String strJ = j("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strJ) && strJ.toLowerCase(Locale.getDefault()).contains(cw);
    }

    public static String vl() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    public static String ws() {
        if (!jy()) {
            return "";
        }
        return "coloros_" + j("ro.build.version.opporom") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    public static String xt() {
        return j("ro.build.uiversion") + HXBridgeUtil.UNDERLINE_STR + Build.DISPLAY;
    }

    private static String j(String str) {
        BufferedReader bufferedReader;
        String line = "";
        try {
            Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
            try {
                line = bufferedReader.readLine();
                processExec.destroy();
                m.j(bufferedReader);
                return line;
            } catch (Throwable unused) {
                m.j(bufferedReader);
                return line;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
    }
}
