package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4736b;

    public f() {
        this(c.f4717a);
    }

    public synchronized void a() {
        while (!this.f4736b) {
            wait();
        }
    }

    public synchronized boolean b() {
        boolean z5;
        z5 = this.f4736b;
        this.f4736b = false;
        return z5;
    }

    public synchronized boolean c() {
        return this.f4736b;
    }

    public synchronized boolean d() {
        if (this.f4736b) {
            return false;
        }
        this.f4736b = true;
        notifyAll();
        return true;
    }

    public f(c cVar) {
        this.f4735a = cVar;
    }
}
