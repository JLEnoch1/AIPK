package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t0 f11765c = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, w0<?>> f11767b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0 f11766a = new d0();

    private t0() {
    }

    public static t0 a() {
        return f11765c;
    }

    public <T> void b(T t, v0 v0Var, o oVar) throws IOException {
        e(t).g(t, v0Var, oVar);
    }

    public w0<?> c(Class<?> cls, w0<?> w0Var) {
        x.b(cls, "messageType");
        x.b(w0Var, "schema");
        return this.f11767b.putIfAbsent(cls, w0Var);
    }

    public <T> w0<T> d(Class<T> cls) {
        x.b(cls, "messageType");
        w0<T> w0Var = (w0) this.f11767b.get(cls);
        if (w0Var != null) {
            return w0Var;
        }
        w0<T> w0VarA = this.f11766a.a(cls);
        w0<T> w0Var2 = (w0<T>) c(cls, w0VarA);
        return w0Var2 != null ? w0Var2 : w0VarA;
    }

    public <T> w0<T> e(T t) {
        return d(t.getClass());
    }
}
