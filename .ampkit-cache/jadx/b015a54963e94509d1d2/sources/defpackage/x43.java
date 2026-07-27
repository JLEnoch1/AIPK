package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class x43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f27645a = Logger.getLogger(x43.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f27646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f27647c;
    private static final Method d;
    private static final Method e;
    private static final Method f;
    private static final Method g;
    private static final Method h;
    private static final Method i;
    private static final Method j;
    private static Constructor k;

    static {
        Class clsG = g("java.lang.invoke.MethodHandles");
        Class clsG2 = g("java.lang.invoke.MethodHandle");
        Class clsG3 = g("java.lang.invoke.MethodHandles$Lookup");
        Class clsG4 = g("java.lang.invoke.MethodType");
        f27646b = i(Method.class, "isDefault", new Class[0]);
        f27647c = i(clsG, "lookup", new Class[0]);
        d = i(clsG3, "in", Class.class);
        f = i(clsG3, "unreflectSpecial", Method.class, Class.class);
        g = i(clsG3, "findSpecial", Class.class, String.class, clsG4, Class.class);
        h = i(clsG2, "bindTo", Object.class);
        i = i(clsG2, "invokeWithArguments", Object[].class);
        e = i(clsG, "privateLookupIn", Class.class, clsG3);
        j = i(clsG4, "methodType", Class.class, Class[].class);
    }

    private static Object a() throws Exception {
        return f27647c.invoke(null, new Object[0]);
    }

    private static Object b(Class cls, Object obj) throws Exception {
        return e.invoke(null, cls, obj);
    }

    private static Constructor c() {
        if (k == null) {
            k = h(g("java.lang.invoke.MethodHandles$Lookup"), Class.class);
        }
        return k;
    }

    public static Object d(Method method) throws Exception {
        try {
            return j(b(method.getDeclaringClass(), a()), method);
        } catch (Exception unused) {
            return k(c().newInstance(method.getDeclaringClass()), method);
        }
    }

    public static Object e(Object obj, Object obj2, Object... objArr) throws Throwable {
        return i.invoke(h.invoke(obj2, obj), objArr);
    }

    public static boolean f(Method method) {
        Method method2 = f27646b;
        if (method2 == null) {
            return false;
        }
        try {
            return ((Boolean) method2.invoke(method, new Object[0])).booleanValue();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (IllegalArgumentException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    private static Class g(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            f27645a.log(Level.FINE, "Failed to lookup class: " + str, (Throwable) e2);
            return null;
        }
    }

    private static Constructor h(Class cls, Class... clsArr) {
        if (cls == null) {
            f27645a.log(Level.FINE, "Failed to lookup method: <init>#{1}({2})", new Object[]{cls, Arrays.toString(clsArr)});
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (Exception unused) {
            f27645a.log(Level.FINE, "Failed to lookup method: <init>#{1}({2})", new Object[]{cls, Arrays.toString(clsArr)});
            return null;
        }
    }

    private static Method i(Class cls, String str, Class... clsArr) {
        if (cls == null) {
            f27645a.log(Level.FINE, "Failed to lookup method: {0}#{1}({2})", new Object[]{cls, str, Arrays.toString(clsArr)});
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Exception unused) {
            f27645a.log(Level.FINE, "Failed to lookup method: {0}#{1}({2})", new Object[]{cls, str, Arrays.toString(clsArr)});
            return null;
        }
    }

    private static Object j(Object obj, Method method) throws Exception {
        return g.invoke(obj, method.getDeclaringClass(), method.getName(), j.invoke(null, method.getReturnType(), method.getParameterTypes()), method.getDeclaringClass());
    }

    private static Object k(Object obj, Method method) throws Exception {
        return f.invoke(d.invoke(obj, method.getDeclaringClass()), method, method.getDeclaringClass());
    }
}
