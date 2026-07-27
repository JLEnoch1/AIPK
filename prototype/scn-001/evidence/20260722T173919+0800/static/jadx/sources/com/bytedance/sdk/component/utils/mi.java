package com.bytedance.sdk.component.utils;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class mi {
    private static Object j;
    private static Method xt;

    static {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
            xt = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
            j = method.invoke(null, new Object[0]);
        } catch (Throwable th) {
            vl.xt("Reflection", "reflect bootstrap failed:", th);
        }
    }

    public static boolean j(String... strArr) {
        Method method;
        Object obj = j;
        if (obj != null && (method = xt) != null) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean j() {
        return j("L");
    }
}
