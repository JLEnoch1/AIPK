package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class yw3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    private static final Object f28534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private static final Method f28535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    private static final Method f28536c;

    static {
        Object objB = b();
        f28534a = objB;
        f28535b = objB == null ? null : a();
        f28536c = objB != null ? d(objB) : null;
    }

    @CheckForNull
    private static Method a() {
        return c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    @CheckForNull
    private static Object b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    @CheckForNull
    private static Method c(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    @CheckForNull
    private static Method d(Object obj) {
        try {
            Method methodC = c("getStackTraceDepth", Throwable.class);
            if (methodC == null) {
                return null;
            }
            methodC.invoke(obj, new Throwable());
            return methodC;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    public static void e(Throwable th) {
        nz2.p(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
