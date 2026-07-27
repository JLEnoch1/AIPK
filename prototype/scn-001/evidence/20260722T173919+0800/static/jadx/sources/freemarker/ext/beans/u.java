package freemarker.ext.beans;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f21272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f21273b;

    public u(Method method, Method method2) {
        this.f21272a = method;
        this.f21273b = method2;
    }

    public Method a() {
        return this.f21273b;
    }

    public Method b() {
        return this.f21272a;
    }
}
