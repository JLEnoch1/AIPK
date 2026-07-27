package com.netease.nimlib.push.packet.a.c.a;

/* JADX INFO: loaded from: classes4.dex */
public class a extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Throwable f16130a;

    a(String str, Throwable th) {
        super(str);
        this.f16130a = th;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        return this.f16130a;
    }
}
