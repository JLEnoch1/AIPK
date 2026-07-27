package com.bytedance.sdk.openadsdk.ats;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class xt {
    static final Map<ClassLoader, Map<String, Class>> j = new HashMap();

    public static Class cw(Class cls) {
        return cls.getClassLoader() == ATSMethod.class.getClassLoader() ? ATSMethod.class : j(cls, "com.bytedance.sdk.openadsdk.ats.ATSMethod");
    }

    public static String j(Class cls) {
        try {
            if (cls.getClassLoader() == ATSApi.class.getClassLoader()) {
                ATSApi aTSApi = (ATSApi) cls.getAnnotation(ATSApi.class);
                if (aTSApi != null) {
                    return aTSApi.value();
                }
                return null;
            }
            Annotation annotationXt = xt(cls, "com.bytedance.sdk.openadsdk.ats.ATSApi");
            if (annotationXt == null) {
                return null;
            }
            return String.valueOf(j(annotationXt));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Annotation xt(Class cls) {
        try {
            return cls.getClassLoader() == ATSApi.class.getClassLoader() ? cls.getAnnotation(ATSApi.class) : xt(cls, "com.bytedance.sdk.openadsdk.ats.ATSApi");
        } catch (Exception unused) {
            return null;
        }
    }

    private static Annotation xt(Class cls, String str) {
        Class<? extends Annotation> clsJ = j(cls, str);
        if (clsJ != null) {
            return cls.getAnnotation(clsJ);
        }
        return null;
    }

    public static Annotation j(Class cls, Method method) {
        if (cls.getClassLoader() == ATSMethod.class.getClassLoader()) {
            return method.getAnnotation(ATSMethod.class);
        }
        Class<? extends Annotation> clsJ = j(cls, "com.bytedance.sdk.openadsdk.ats.ATSMethod");
        if (clsJ == null) {
            return null;
        }
        return method.getAnnotation(clsJ);
    }

    private static Class<? extends Annotation> j(Class cls, String str) {
        Class<? extends Annotation> cls2;
        try {
            ClassLoader classLoader = cls.getClassLoader();
            if (classLoader == null) {
                return null;
            }
            Map<String, Class> map = j.get(classLoader);
            if (map == null) {
                map = new HashMap<>(8);
                cls2 = null;
            } else {
                cls2 = map.get(str);
            }
            if (cls2 != null) {
                return cls2;
            }
            Class clsLoadClass = classLoader.loadClass(str);
            if (clsLoadClass != null) {
                map.put(str, clsLoadClass);
            }
            return clsLoadClass;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object j(Annotation annotation) {
        try {
            Method method = annotation.getClass().getMethod("value", new Class[0]);
            if (method == null) {
                return null;
            }
            return method.invoke(annotation, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
