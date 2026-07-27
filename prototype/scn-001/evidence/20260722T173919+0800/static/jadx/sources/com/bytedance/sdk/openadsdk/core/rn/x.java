package com.bytedance.sdk.openadsdk.core.rn;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class x {
    private static Method cw;
    private static Method j;
    private static Method xt;

    static {
        try {
            j = Class.class.getDeclaredMethod("forName", String.class);
            xt = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            cw = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    public static Object j(Object obj, String str, String str2, Object obj2) {
        try {
            Field fieldJ = j(str, str2);
            if (fieldJ == null) {
                return obj2;
            }
            fieldJ.setAccessible(true);
            return fieldJ.get(obj);
        } catch (IllegalAccessException unused) {
            return obj2;
        }
    }

    public static Field j(String str, String str2) {
        if (!j()) {
            return null;
        }
        try {
            Field field = (Field) cw.invoke((Class) j.invoke(null, str), str2);
            try {
                field.setAccessible(true);
            } catch (Throwable unused) {
            }
            return field;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static boolean j() {
        return (j == null || xt == null || cw == null) ? false : true;
    }
}
