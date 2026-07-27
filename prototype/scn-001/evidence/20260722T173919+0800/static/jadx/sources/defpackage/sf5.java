package defpackage;

import android.content.Context;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes5.dex */
public class sf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f26179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f26180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f26181c;
    private static String d;
    private static Boolean e;

    public static String a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return (String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int b(Context context) {
        if (context != null) {
            return o(m(), e()) ? Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 1) == 0 ? 0 : 1 : Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
        }
        return 1;
    }

    public static String c() {
        if (f26181c == null) {
            f26181c = f("getReleaseType");
        }
        return f26181c;
    }

    private static int d(int i) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.UserHandleEx");
            return ((Integer) cls.getMethod("getUserId", Integer.TYPE).invoke(cls, Integer.valueOf(i))).intValue();
        } catch (Throwable th) {
            vl.j(th);
            return 1;
        }
    }

    public static String e() {
        if (f26179a == null) {
            f26179a = f("getApiVersion");
        }
        return f26179a;
    }

    private static String f(String str) {
        try {
            Class<?> cls = Class.forName("ohos.system.version.SystemVersion");
            return cls.getMethod(str, new Class[0]).invoke(cls, new Object[0]).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String g(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static boolean h(Context context) {
        return context != null && b(context) == 0 && l();
    }

    public static boolean i() {
        return l() && o(m(), e()) && d(Process.myUid()) == 0;
    }

    public static int j(Context context) {
        return (context == null || Settings.Secure.getInt(context.getContentResolver(), "pure_enhanced_mode_state", 1) != 0) ? 1 : 0;
    }

    public static String k() {
        if (d == null) {
            d = f("getBuildVersion");
        }
        return d;
    }

    public static boolean l() {
        if (e == null) {
            e = Boolean.FALSE;
            try {
                e = Boolean.valueOf("156".equals(g("ro.config.hw_optb", "0")) && RequestConstant.TRUE.equals(g("hw_mc.pure_mode.enable", RequestConstant.FALSE)));
            } catch (Exception unused) {
            }
        }
        return e.booleanValue();
    }

    public static String m() {
        if (f26180b == null) {
            f26180b = f("getVersion");
        }
        return f26180b;
    }

    public static boolean n(Context context) {
        return context != null && j(context) == 0 && i();
    }

    private static boolean o(String str, String str2) {
        return !TextUtils.isEmpty(str2) && str.startsWith("3");
    }
}
