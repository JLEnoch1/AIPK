package com.netease.nimlib.net.b.b;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d<I> extends com.netease.nimlib.net.b.c.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<? extends I> f15796b;

    protected d(Class<? extends I> cls) {
        this.f15796b = cls;
    }

    public boolean a(Object obj) throws Exception {
        Class<? extends I> cls = this.f15796b;
        return cls != null && cls.isInstance(obj);
    }

    protected abstract ByteBuffer b(I i) throws Exception;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.net.b.c.b, com.netease.nimlib.net.b.c.g
    public void a(Object obj, com.netease.nimlib.net.b.a.c cVar) {
        try {
            if (a(obj)) {
                super.a(b(obj), cVar);
            } else {
                super.a(obj, cVar);
            }
        } catch (c e) {
            throw e;
        } catch (Throwable th) {
            throw new c(th);
        }
    }
}
