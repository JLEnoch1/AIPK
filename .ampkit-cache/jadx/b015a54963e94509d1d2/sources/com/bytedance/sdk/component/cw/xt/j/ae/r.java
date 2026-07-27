package com.bytedance.sdk.component.cw.xt.j.ae;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class r<T> {
    private final Class[] cw;
    private final Class<?> j;
    private final String xt;

    r(Class<?> cls, String str, Class... clsArr) {
        this.j = cls;
        this.xt = str;
        this.cw = clsArr;
    }

    public Object cw(T t, Object... objArr) throws InvocationTargetException {
        Method methodJ = j(t.getClass());
        if (methodJ != null) {
            try {
                return methodJ.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(String.valueOf(methodJ)));
                assertionError.initCause(e);
                throw assertionError;
            }
        }
        throw new AssertionError("Method " + this.xt + " not supported for object " + t);
    }

    public boolean j(T t) {
        return j(t.getClass()) != null;
    }

    public Object r(T t, Object... objArr) {
        try {
            return cw(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object xt(T t, Object... objArr) {
        try {
            return j(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object j(T t, Object... objArr) throws InvocationTargetException {
        Method methodJ = j(t.getClass());
        if (methodJ == null) {
            return null;
        }
        try {
            return methodJ.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    private Method j(Class<?> cls) {
        Class<?> cls2;
        String str = this.xt;
        if (str == null) {
            return null;
        }
        Method methodJ = j(cls, str, this.cw);
        if (methodJ == null || (cls2 = this.j) == null || cls2.isAssignableFrom(methodJ.getReturnType())) {
            return methodJ;
        }
        return null;
    }

    private static Method j(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
