package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes4.dex */
public final class u43 {
    public static <T> T a(Class<T> cls, InvocationHandler invocationHandler) {
        nz2.p(invocationHandler);
        nz2.k(cls.isInterface(), "%s is not an interface", cls);
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
