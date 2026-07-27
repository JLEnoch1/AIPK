package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18300a = "ro.build.version.emui";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18301b = "hw_sc.build.platform.version";

    public static boolean a() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.build.flyme.version", ""));
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b() {
        return d() && !g();
    }

    public static boolean c() {
        return d() && g();
    }

    public static boolean d() {
        return Build.MANUFACTURER.equalsIgnoreCase("HONOR");
    }

    public static boolean e() {
        String str = Build.BRAND;
        if (!str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR) && !str.equalsIgnoreCase("华为")) {
            String strA = a(f18300a);
            String strA2 = a(f18301b);
            if (TextUtils.isEmpty(strA) && TextUtils.isEmpty(strA2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean f() {
        return !TextUtils.isEmpty(a("ro.coolos.version"));
    }

    private static boolean g() {
        return !TextUtils.isEmpty(a(f18300a));
    }

    private static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }
}
