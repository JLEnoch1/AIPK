package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import defpackage.e62;
import defpackage.mf;
import defpackage.qx2;
import defpackage.xz3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<o.c> f9680a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<o.c> f9681b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.a f9682c = new p.a();
    private final h.a d = new h.a();

    @Nullable
    private Looper e;

    @Nullable
    private h2 f;

    @Nullable
    private qx2 g;

    protected final boolean A() {
        return !this.f9681b.isEmpty();
    }

    protected abstract void B(@Nullable xz3 xz3Var);

    protected final void C(h2 h2Var) {
        this.f = h2Var;
        Iterator<o.c> it = this.f9680a.iterator();
        while (it.hasNext()) {
            it.next().a(this, h2Var);
        }
    }

    protected abstract void D();

    @Override // com.google.android.exoplayer2.source.o
    public final void a(o.c cVar) {
        this.f9680a.remove(cVar);
        if (!this.f9680a.isEmpty()) {
            h(cVar);
            return;
        }
        this.e = null;
        this.f = null;
        this.g = null;
        this.f9681b.clear();
        D();
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void c(Handler handler, p pVar) {
        mf.e(handler);
        mf.e(pVar);
        this.f9682c.g(handler, pVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void d(p pVar) {
        this.f9682c.C(pVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void g(o.c cVar) {
        mf.e(this.e);
        boolean zIsEmpty = this.f9681b.isEmpty();
        this.f9681b.add(cVar);
        if (zIsEmpty) {
            y();
        }
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void h(o.c cVar) {
        boolean z = !this.f9681b.isEmpty();
        this.f9681b.remove(cVar);
        if (z && this.f9681b.isEmpty()) {
            x();
        }
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void l(Handler handler, com.google.android.exoplayer2.drm.h hVar) {
        mf.e(handler);
        mf.e(hVar);
        this.d.g(handler, hVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void m(com.google.android.exoplayer2.drm.h hVar) {
        this.d.t(hVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    public /* synthetic */ boolean p() {
        return e62.b(this);
    }

    @Override // com.google.android.exoplayer2.source.o
    public /* synthetic */ h2 q() {
        return e62.a(this);
    }

    @Override // com.google.android.exoplayer2.source.o
    public final void r(o.c cVar, @Nullable xz3 xz3Var, qx2 qx2Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.e;
        mf.a(looper == null || looper == looperMyLooper);
        this.g = qx2Var;
        h2 h2Var = this.f;
        this.f9680a.add(cVar);
        if (this.e == null) {
            this.e = looperMyLooper;
            this.f9681b.add(cVar);
            B(xz3Var);
        } else if (h2Var != null) {
            g(cVar);
            cVar.a(this, h2Var);
        }
    }

    protected final h.a s(int i, @Nullable o.b bVar) {
        return this.d.u(i, bVar);
    }

    protected final h.a t(@Nullable o.b bVar) {
        return this.d.u(0, bVar);
    }

    protected final p.a u(int i, @Nullable o.b bVar, long j) {
        return this.f9682c.F(i, bVar, j);
    }

    protected final p.a v(@Nullable o.b bVar) {
        return this.f9682c.F(0, bVar, 0L);
    }

    protected final p.a w(o.b bVar, long j) {
        mf.e(bVar);
        return this.f9682c.F(0, bVar, j);
    }

    protected void x() {
    }

    protected void y() {
    }

    protected final qx2 z() {
        return (qx2) mf.i(this.g);
    }
}
