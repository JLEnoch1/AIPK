package com.bytedance.pangle.xt.j;

import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static Map<String, Field> j = new HashMap();
    private static Map<String, Method> xt = new HashMap();
    private static Map<String, Constructor> cw = new HashMap();
    private static Map<String, Class> r = new HashMap();

    static {
        try {
            FieldUtils.writeField(xt.class, "classLoader", (Object) null);
            ZeusLogger.w(ZeusLogger.TAG_INIT, "HackHelper HackHelperImpl use BootClassLoader");
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "HackHelperinit failed", e);
        }
    }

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
        try {
            Field fieldJ = xt.j(cls, str);
            if (fieldJ != null) {
                synchronized (j) {
                    j.put(strXt, fieldJ);
                }
            }
            return fieldJ;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getField %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    private static String xt(Class<?> cls, String str) {
        return cls.getName() + "#" + str;
    }

    private static String xt(Class<?> cls, String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        if (clsArr == null || clsArr.length <= 0) {
            sb.append(Void.class.getName());
        } else {
            for (Class<?> cls2 : clsArr) {
                sb.append(cls2.getName());
                sb.append("#");
            }
        }
        return sb.toString();
    }

    public static Method j(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        String strXt = xt(cls, str, clsArr);
        synchronized (xt) {
            method = xt.get(strXt);
        }
        if (method != null) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method;
        }
        try {
            Method methodJ = xt.j(cls, str, clsArr);
            if (methodJ != null) {
                synchronized (xt) {
                    xt.put(strXt, methodJ);
                }
            }
            return methodJ;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getMethod %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    public static Constructor j(Class<?> cls, Class<?>... clsArr) {
        Constructor constructor;
        String strXt = xt(cls, "clinit", clsArr);
        synchronized (cw) {
            constructor = cw.get(strXt);
        }
        if (constructor != null) {
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            return constructor;
        }
        try {
            Constructor constructorJ = xt.j(cls, clsArr);
            if (constructorJ != null) {
                synchronized (cw) {
                    cw.put(strXt, constructorJ);
                }
            }
            return constructorJ;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getConstructor %s failed !!!", cls.getName()), th);
            return null;
        }
    }
}
