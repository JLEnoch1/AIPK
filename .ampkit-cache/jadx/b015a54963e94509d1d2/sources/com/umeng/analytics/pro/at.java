package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f18240a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f18241b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18242c = "hw_sc.build.platform.version";
    private static final String d = "ro.build.version.emui";
    private static final String e = "ro.build.version.magic";
    private static final String f = "ro.miui.ui.version.name";
    private static final String g = "ro.build.version.opporom";
    private static final String h = "ro.vivo.os.name";
    private static final String i = "ro.vivo.os.version";
    private static final String j = "ro.build.version.oplusrom";
    private static final String k = "ro.rom.version";

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(f18240a)) {
            e(str);
        }
        return f18241b;
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(" ", "").toUpperCase();
    }

    private static String d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void e(String str) {
        try {
            switch (c(str)) {
                case "HUAWEI":
                    if (!a()) {
                        f18240a = "EMUI";
                        f18241b = d(d);
                        break;
                    } else {
                        f18241b = d(f18242c);
                        f18240a = "HarmonyOS";
                        break;
                    }
                    break;
                case "HONOR":
                    if (!TextUtils.isEmpty(d(e))) {
                        f18240a = "MagicUI";
                        f18241b = d(e);
                        break;
                    } else {
                        f18240a = "EMUI";
                        f18241b = d(d);
                        break;
                    }
                    break;
                case "XIAOMI":
                case "REDMI":
                    f18240a = "MIUI";
                    f18241b = d(f);
                    break;
                case "REALME":
                case "OPPO":
                    f18240a = "ColorOS";
                    f18241b = d(g);
                    break;
                case "VIVO":
                    f18240a = "Funtouch";
                    f18241b = d(i);
                    break;
                case "ONEPLUS":
                    f18240a = "HydrogenOS";
                    String strD = d(k);
                    if (TextUtils.isEmpty(strD)) {
                        f18240a = "ColorOS";
                        strD = d(j);
                    }
                    f18241b = strD;
                    break;
                default:
                    f18240a = AnalyticsConstants.SDK_TYPE;
                    f18241b = Build.VERSION.RELEASE;
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(f18240a)) {
            e(str);
        }
        return f18240a;
    }
}
