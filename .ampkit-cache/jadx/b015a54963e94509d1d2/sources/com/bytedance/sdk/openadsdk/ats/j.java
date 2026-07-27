package com.bytedance.sdk.openadsdk.ats;

import android.util.Pair;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.rn.g;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
final class j {
    private static volatile j cw;
    static final Map<String, Pair<Class, Boolean>> j = new HashMap();
    static final Map<Class, Pair<Class, Method>> xt = new HashMap();
    private final Map<Class, SparseArray<Method>> ae;
    private final Map<Object, Object> m;
    private final Map<String, Object> r;
    private r tl;
    private final Map<Object, Object> up;

    private j() {
        xt(up.class);
        xt(cw.class);
        xt(com.bytedance.sdk.openadsdk.core.kt.cw.class);
        xt(com.bytedance.sdk.openadsdk.core.kt.r.class);
        xt(com.bytedance.sdk.openadsdk.core.ch.up.class);
        xt(g.class);
        xt(com.bytedance.sdk.component.m.cw.xt.class);
        cw(com.bytedance.sdk.openadsdk.g.j.class);
        this.r = new HashMap();
        this.up = new WeakHashMap();
        this.m = new WeakHashMap();
        this.ae = new HashMap();
    }

    private static void cw(Class cls) {
        for (Method method : cls.getMethods()) {
            if (((ATSMethod) method.getAnnotation(ATSMethod.class)) != null) {
                xt.put(method.getReturnType(), new Pair<>(cls, method));
            }
        }
    }

    private Object r(Object obj, Class<?> cls) {
        if (obj == null || cls == Void.class) {
            return null;
        }
        return xt.xt(cls) == null ? obj : j(obj, cls);
    }

    private static void xt(Class cls) {
        String[] strArrValue;
        ATS ats = (ATS) cls.getAnnotation(ATS.class);
        if (ats == null || (strArrValue = ats.value()) == null) {
            return;
        }
        ats.single();
        for (String str : strArrValue) {
            j.put(str, new Pair<>(cls, Boolean.valueOf(ats.single())));
        }
    }

    public static j j() {
        if (cw == null) {
            synchronized (j.class) {
                if (cw == null) {
                    cw = new j();
                }
            }
        }
        return cw;
    }

    private <T> T r(Class<T> cls) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr;
        Pair<Class, Method> pair = xt.get(cls);
        Object objNewInstance = null;
        if (pair == null) {
            return null;
        }
        Method method = (Method) pair.second;
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length <= 0) {
            objArr = null;
        } else {
            objArr = new Object[parameterTypes.length];
            for (int i = 0; i < parameterTypes.length; i++) {
                objArr[i] = r(parameterTypes[i]);
            }
        }
        if (!Modifier.isStatic(method.getModifiers())) {
            try {
                objNewInstance = ((Class) pair.first).newInstance();
            } catch (Throwable unused) {
                if (this.tl != null) {
                    cls.getName();
                }
                return null;
            }
        }
        return (T) method.invoke(objNewInstance, objArr);
    }

    private Object cw(Object obj, Class<?> cls) {
        if (obj == null || cls == Void.class) {
            return null;
        }
        return xt.xt(cls) == null ? obj : j(obj, cls);
    }

    private InvocationHandler xt(final Object obj, final Class cls) {
        return new InvocationHandler() { // from class: com.bytedance.sdk.openadsdk.ats.j.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) {
                try {
                    return j.this.j(obj, obj2, method, objArr, cls);
                } catch (Throwable unused) {
                    if (j.this.tl == null) {
                        return null;
                    }
                    r unused2 = j.this.tl;
                    obj.getClass();
                    method.getName();
                    return null;
                }
            }
        };
    }

    public <T> T j(Class<T> cls) {
        if (cls == null) {
            if (this.tl != null) {
                new RuntimeException("null api");
            }
            return null;
        }
        String strJ = xt.j(cls);
        if (strJ != null && strJ != "null") {
            Pair<Class, Boolean> pair = j.get(strJ);
            if (pair == null) {
                if (this.tl != null) {
                    new RuntimeException("clazz not register");
                }
                return null;
            }
            T t = (T) j(strJ, pair, cls);
            if (t == null) {
                return null;
            }
            return t.getClass().getClassLoader() == cls.getClassLoader() ? t : (T) j(t, cls);
        }
        if (this.tl != null) {
            new RuntimeException("not decorate by ATSApi");
        }
        return null;
    }

    private Object j(Object obj, Class cls) {
        Object obj2 = this.m.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, xt(obj, cls));
        this.m.put(obj, objNewProxyInstance);
        return objNewProxyInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object j(Object obj, Object obj2, Method method, Object[] objArr, Class cls) throws Throwable {
        Annotation annotationJ = xt.j(cls, method);
        if (annotationJ == null) {
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes());
                declaredMethod.setAccessible(true);
                return declaredMethod.invoke(obj, objArr);
            } catch (Exception unused) {
                if (this.tl != null) {
                    obj.getClass();
                    method.getName();
                    method.getName();
                }
                return null;
            }
        }
        Method methodJ = j(obj, ((Integer) xt.j(annotationJ)).intValue());
        if (methodJ == null) {
            if (this.tl != null) {
                obj.getClass();
                method.getName();
                method.getName();
            }
            return null;
        }
        Class<?>[] parameterTypes = methodJ.getParameterTypes();
        if (parameterTypes != null) {
            for (int i = 0; i < objArr.length; i++) {
                objArr[i] = cw(objArr[i], parameterTypes[i]);
            }
        }
        Object objInvoke = methodJ.invoke(obj, objArr);
        if (objInvoke == obj) {
            Object obj3 = this.up.get(objInvoke);
            if (obj3 != null) {
                return obj3;
            }
            Object objR = r(objInvoke, method.getReturnType());
            this.up.put(objInvoke, objR);
            return objR;
        }
        return r(objInvoke, method.getReturnType());
    }

    private Method j(Object obj, int i) {
        Method method;
        Class<?> cls = obj.getClass();
        SparseArray<Method> sparseArray = this.ae.get(cls);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.ae.put(cls, sparseArray);
            method = null;
        } else {
            method = sparseArray.get(i);
        }
        return method == null ? j(cls, sparseArray, i) : method;
    }

    private Method j(Class<?> cls, SparseArray<Method> sparseArray, int i) {
        Method methodJ;
        Integer num;
        Method[] methods = cls.getMethods();
        Method method = null;
        if (methods == null) {
            return null;
        }
        System.currentTimeMillis();
        if (cls.getClassLoader() == ATSMethod.class.getClassLoader()) {
            methodJ = j(methods, sparseArray, i);
        } else {
            Class clsCw = xt.cw(cls);
            if (clsCw == null) {
                return null;
            }
            for (Method method2 : methods) {
                Annotation annotation = method2.getAnnotation(clsCw);
                if (annotation != null && (num = (Integer) xt.j(annotation)) != null) {
                    if (num.intValue() == i) {
                        method = method2;
                    }
                    sparseArray.put(num.intValue(), method2);
                }
            }
            methodJ = method;
        }
        System.currentTimeMillis();
        return methodJ;
    }

    private Method j(Method[] methodArr, SparseArray<Method> sparseArray, int i) {
        Method method = null;
        for (Method method2 : methodArr) {
            ATSMethod aTSMethod = (ATSMethod) method2.getAnnotation(ATSMethod.class);
            if (aTSMethod != null) {
                if (aTSMethod.value() == i) {
                    method = method2;
                }
                sparseArray.put(aTSMethod.value(), method2);
            }
        }
        return method;
    }

    private Object j(String str, Pair<Class, Boolean> pair, Class cls) {
        Object objJ;
        try {
            if (((Boolean) pair.second).booleanValue()) {
                objJ = this.r.get(str);
                if (objJ == null) {
                    try {
                        synchronized (this.r) {
                            objJ = this.r.get(str);
                            if (objJ == null) {
                                objJ = j((Class<Object>) pair.first, (Class<Object>) cls);
                                this.r.put(str, objJ);
                            }
                        }
                    } catch (Throwable unused) {
                        return objJ;
                    }
                }
            } else {
                objJ = j((Class<Object>) pair.first, (Class<Object>) cls);
            }
            return objJ;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private <T> T j(Class<T> cls, Class<T> cls2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        T t = (T) r(cls2);
        if (t != null) {
            return t;
        }
        T t2 = (T) r(cls);
        if (t2 != null) {
            return t2;
        }
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            if (constructor.getAnnotation(ATSMethod.class) != null) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Object[] objArr = new Object[parameterTypes.length];
                for (int i = 0; i < parameterTypes.length; i++) {
                    objArr[i] = r(parameterTypes[i]);
                }
                return (T) constructor.newInstance(objArr);
            }
        }
        return cls.newInstance();
    }
}
