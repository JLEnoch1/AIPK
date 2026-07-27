package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
class zj {
    public static String a() {
        return f() ? e("ro.build.version.emui", "") : "";
    }

    private static String b() {
        return e("ro.build.display.id", "");
    }

    public static String c() {
        return i() ? e("ro.build.display.id", "") : "";
    }

    public static String d() {
        return k() ? e("ro.miui.ui.version.name", "") : "";
    }

    private static String e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static boolean f() {
        return !TextUtils.isEmpty(e("ro.build.version.emui", ""));
    }

    public static boolean g() {
        return a().contains("EmotionUI_3.0");
    }

    public static boolean h() {
        String strA = a();
        return "EmotionUI 3".equals(strA) || strA.contains("EmotionUI_3.1");
    }

    public static boolean i() {
        return b().toLowerCase().contains("flyme");
    }

    public static boolean j() {
        String strC = c();
        if (strC.isEmpty()) {
            return false;
        }
        try {
            return (strC.toLowerCase().contains("os") ? Integer.valueOf(strC.substring(9, 10)).intValue() : Integer.valueOf(strC.substring(6, 7)).intValue()) >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean k() {
        return !TextUtils.isEmpty(e("ro.miui.ui.version.name", ""));
    }

    public static boolean l() {
        String strD = d();
        if (strD.isEmpty()) {
            return false;
        }
        try {
            return Integer.valueOf(strD.substring(1)).intValue() >= 6;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
