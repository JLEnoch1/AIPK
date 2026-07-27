package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import defpackage.g73;
import defpackage.gp3;
import defpackage.pz2;
import defpackage.vu0;

/* JADX INFO: loaded from: classes2.dex */
final class p<Z> implements g73<Z>, vu0.f {
    private static final Pools.Pool<p<?>> e = vu0.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gp3 f7841a = gp3.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g73<Z> f7842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7843c;
    private boolean d;

    class a implements vu0.d<p<?>> {
        a() {
        }

        @Override // vu0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p<?> create() {
            return new p<>();
        }
    }

    p() {
    }

    private void c(g73<Z> g73Var) {
        this.d = false;
        this.f7843c = true;
        this.f7842b = g73Var;
    }

    @NonNull
    static <Z> p<Z> e(g73<Z> g73Var) {
        p<Z> pVar = (p) pz2.d(e.acquire());
        pVar.c(g73Var);
        return pVar;
    }

    private void f() {
        this.f7842b = null;
        e.release(this);
    }

    @Override // defpackage.g73
    public synchronized void a() {
        this.f7841a.c();
        this.d = true;
        if (!this.f7843c) {
            this.f7842b.a();
            f();
        }
    }

    @Override // defpackage.g73
    @NonNull
    public Class<Z> b() {
        return this.f7842b.b();
    }

    @Override // vu0.f
    @NonNull
    public gp3 d() {
        return this.f7841a;
    }

    synchronized void g() {
        this.f7841a.c();
        if (!this.f7843c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f7843c = false;
        if (this.d) {
            a();
        }
    }

    @Override // defpackage.g73
    @NonNull
    public Z get() {
        return this.f7842b.get();
    }

    @Override // defpackage.g73
    public int getSize() {
        return this.f7842b.getSize();
    }
}
