package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19851a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f1128a;

    public static int a() {
        try {
            Class<?> clsA = a(null, "miui.os.Build");
            if (clsA.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            return clsA.getField("IS_DEVELOPMENT_VERSION").getBoolean(null) ? 2 : 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Context m774a() {
        return f19851a;
    }

    public static Class<?> a(Context context, String str) throws ClassNotFoundException {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            com.xiaomi.channel.commonutils.logger.b.m148a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m775a() {
        String str = f1128a;
        if (str != null) {
            return str;
        }
        String strValueOf = Build.VERSION.INCREMENTAL;
        if (a() <= 0) {
            String strB = b();
            if (TextUtils.isEmpty(strB)) {
                strB = c();
                if (TextUtils.isEmpty(strB)) {
                    strB = d();
                    if (TextUtils.isEmpty(strB)) {
                        strValueOf = String.valueOf(s.a("ro.product.brand", AnalyticsConstants.SDK_TYPE) + HXBridgeUtil.UNDERLINE_STR + strValueOf);
                    }
                }
                strValueOf = strB;
            } else {
                strValueOf = strB;
            }
        }
        f1128a = strValueOf;
        return strValueOf;
    }

    public static String a(Context context) {
        if (l.m677b()) {
            return "";
        }
        String str = (String) bh.a("com.xiaomi.xmsf.helper.MIIDAccountHelper", "getMIID", context);
        return TextUtils.isEmpty(str) ? "0" : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m776a(Context context) {
        f19851a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m777a() {
        return TextUtils.equals((String) bh.a("android.os.SystemProperties", "get", "sys.boot_completed"), "1");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m778a(Context context) {
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static String b() {
        String strA = s.a("ro.build.version.emui", "");
        f1128a = strA;
        return strA;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m779b() {
        try {
            return a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(Boolean.FALSE);
        } catch (ClassNotFoundException unused) {
            com.xiaomi.channel.commonutils.logger.b.d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static String c() {
        String strA = s.a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("ColorOS_")) {
            f1128a = "ColorOS_" + strA;
        }
        return f1128a;
    }

    private static String d() {
        String strA = s.a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("FuntouchOS_")) {
            f1128a = "FuntouchOS_" + strA;
        }
        return f1128a;
    }
}
