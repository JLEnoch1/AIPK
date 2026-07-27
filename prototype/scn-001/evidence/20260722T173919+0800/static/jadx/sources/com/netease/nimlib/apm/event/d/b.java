package com.netease.nimlib.apm.event.d;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile long f14251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f14252b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f14253c = false;

    public b() {
        this.f14251a = 0L;
        this.f14251a = System.currentTimeMillis();
    }

    public void a(boolean z) {
        this.f14253c = z;
    }

    public long d() {
        return this.f14252b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f14252b = System.currentTimeMillis();
    }
}
