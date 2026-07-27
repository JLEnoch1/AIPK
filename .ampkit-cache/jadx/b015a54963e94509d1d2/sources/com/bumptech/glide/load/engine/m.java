package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.ct1;
import defpackage.g73;
import defpackage.pz2;

/* JADX INFO: loaded from: classes2.dex */
class m<Z> implements g73<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g73<Z> f7835c;
    private final a d;
    private final ct1 e;
    private int f;
    private boolean g;

    interface a {
        void a(ct1 ct1Var, m<?> mVar);
    }

    m(g73<Z> g73Var, boolean z, boolean z2, ct1 ct1Var, a aVar) {
        this.f7835c = (g73) pz2.d(g73Var);
        this.f7833a = z;
        this.f7834b = z2;
        this.e = ct1Var;
        this.d = (a) pz2.d(aVar);
    }

    @Override // defpackage.g73
    public synchronized void a() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.f7834b) {
            this.f7835c.a();
        }
    }

    @Override // defpackage.g73
    @NonNull
    public Class<Z> b() {
        return this.f7835c.b();
    }

    synchronized void c() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    g73<Z> d() {
        return this.f7835c;
    }

    boolean e() {
        return this.f7833a;
    }

    void f() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.a(this.e, this);
        }
    }

    @Override // defpackage.g73
    @NonNull
    public Z get() {
        return this.f7835c.get();
    }

    @Override // defpackage.g73
    public int getSize() {
        return this.f7835c.getSize();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f7833a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.f7835c + '}';
    }
}
