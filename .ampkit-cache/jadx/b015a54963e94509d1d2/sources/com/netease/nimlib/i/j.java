package com.netease.nimlib.i;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Object> f15180a = new HashMap();

    public <T> T a(Class<T> cls) {
        T t;
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("only accept interface: " + cls);
        }
        synchronized (this.f15180a) {
            t = (T) this.f15180a.get(cls);
            if (t == null) {
                t = (T) h.a(cls);
                this.f15180a.put((Class<?>) cls, t);
            }
        }
        return t;
    }
}
