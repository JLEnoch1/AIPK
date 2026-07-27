package com.bytedance.sdk.openadsdk.core.s.xt;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static Map<String, Field> j = new HashMap();

    public static Field j(Class<?> cls, String str) {
        Field field;
        String strXt = xt(cls, str);
        synchronized (j) {
            field = j.get(strXt);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                synchronized (j) {
                    continue;
                    j.put(strXt, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    private static String xt(Class<?> cls, String str) {
        return cls.toString() + "#" + str;
    }

    public static Object j(Field field, Object obj) throws IllegalAccessException {
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    public static Object j(Object obj, String str) throws IllegalAccessException {
        Field fieldJ = j(obj.getClass(), str);
        if (fieldJ != null) {
            return j(fieldJ, obj);
        }
        return null;
    }
}
