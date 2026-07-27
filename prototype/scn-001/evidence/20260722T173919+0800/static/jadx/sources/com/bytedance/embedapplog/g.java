package com.bytedance.embedapplog;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final CharSequence j = "sony";
    private static final CharSequence xt = "amigo";
    private static final CharSequence cw = "funtouch";
    private static final j<Boolean> r = new j<Boolean>() { // from class: com.bytedance.embedapplog.g.1
    };

    static abstract class j<T> {
        j() {
        }
    }

    public static boolean ae() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    public static boolean cw() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) || "HONOR".equalsIgnoreCase(str2);
    }

    public static boolean g() {
        return "OnePlus".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static String j() {
        return xt("ro.build.version.emui");
    }

    public static boolean jy() {
        return ws().toUpperCase().contains("ASUS");
    }

    public static boolean m() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) || str.toLowerCase().contains("realme");
    }

    public static boolean oq() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean qv() {
        String str = Build.FINGERPRINT;
        if (!TextUtils.isEmpty(str)) {
            return str.contains("VIBEUI_V2");
        }
        String strXt = xt("ro.build.version.incremental");
        return !TextUtils.isEmpty(strXt) && strXt.contains("VIBEUI_V2");
    }

    public static boolean r() {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.r("Honor", e.getMessage());
        }
        return !TextUtils.isEmpty((String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.build.version.emui"));
    }

    public static boolean tl() {
        String str = Build.BRAND;
        if (str == null) {
            return false;
        }
        return str.toLowerCase(Locale.ENGLISH).contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU);
    }

    public static boolean up() {
        try {
            return Class.forName("miui.os.Build").getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean vl() {
        return ws().toUpperCase().contains("NUBIA");
    }

    private static String ws() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    public static boolean xt() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI);
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            str = j();
        }
        return (!TextUtils.isEmpty(str) && (str.toLowerCase().contains("emotionui") || str.toLowerCase().contains("magicui"))) || xt() || cw();
    }

    private static String xt(String str) {
        String strJ = nt.j(str);
        return !TextUtils.isEmpty(strJ) ? strJ : ri.j(str);
    }

    public static boolean j(Context context) {
        return ws().toUpperCase().contains("HUAWEI");
    }
}
