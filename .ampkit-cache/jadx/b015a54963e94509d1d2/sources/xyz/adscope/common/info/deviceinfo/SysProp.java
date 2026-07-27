package xyz.adscope.common.info.deviceinfo;

import java.lang.reflect.Method;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class SysProp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f28018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f28019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f28020c;

    static {
        try {
            for (Method method : Class.forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals("getLong")) {
                    f28018a = method;
                } else if (name.equals("set")) {
                    f28020c = method;
                } else if (name.equals("get")) {
                    f28019b = method;
                }
            }
        } catch (ClassNotFoundException e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
        }
    }

    private SysProp() {
    }

    public static String get(String str, String str2) {
        try {
            return (String) f28019b.invoke(null, str, str2);
        } catch (Throwable th) {
            LogUtil.e(CommonConstants.TAG, "e : " + th);
            return str2;
        }
    }

    public static long getLong(String str, long j) {
        try {
            return ((Long) f28018a.invoke(null, str, Long.valueOf(j))).longValue();
        } catch (Throwable th) {
            LogUtil.e(CommonConstants.TAG, "e : " + th);
            return j;
        }
    }

    public static void set(String str, String str2) {
        try {
            f28020c.invoke(null, str, str2);
        } catch (Throwable th) {
            LogUtil.e(CommonConstants.TAG, "e : " + th);
        }
    }
}
