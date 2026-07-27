package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import defpackage.am0;
import defpackage.mf;
import defpackage.n32;
import defpackage.p54;
import defpackage.sv1;
import defpackage.xz3;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T> extends com.google.android.exoplayer2.source.a {
    private final HashMap<T, b<T>> h = new HashMap<>();

    @Nullable
    private Handler i;

    @Nullable
    private xz3 j;

    private final class a implements p, com.google.android.exoplayer2.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f9697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p.a f9698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h.a f9699c;

        public a(T t) {
            this.f9698b = c.this.v(null);
            this.f9699c = c.this.t(null);
            this.f9697a = t;
        }

        private n32 K(n32 n32Var) {
            long jG = c.this.G(this.f9697a, n32Var.f);
            long jG2 = c.this.G(this.f9697a, n32Var.g);
            return (jG == n32Var.f && jG2 == n32Var.g) ? n32Var : new n32(n32Var.f24472a, n32Var.f24473b, n32Var.f24474c, n32Var.d, n32Var.e, jG, jG2);
        }

        private boolean t(int i, @Nullable o.b bVar) {
            o.b bVarF;
            if (bVar != null) {
                bVarF = c.this.F(this.f9697a, bVar);
                if (bVarF == null) {
                    return false;
                }
            } else {
                bVarF = null;
            }
            int iH = c.this.H(this.f9697a, i);
            p.a aVar = this.f9698b;
            if (aVar.f9845a != iH || !p54.c(aVar.f9846b, bVarF)) {
                this.f9698b = c.this.u(iH, bVarF, 0L);
            }
            h.a aVar2 = this.f9699c;
            if (aVar2.f9396a == iH && p54.c(aVar2.f9397b, bVarF)) {
                return true;
            }
            this.f9699c = c.this.s(iH, bVarF);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void A(int i, @Nullable o.b bVar, Exception exc) {
            if (t(i, bVar)) {
                this.f9699c.l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void B(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var) {
            if (t(i, bVar)) {
                this.f9698b.s(sv1Var, K(n32Var));
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void E(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var) {
            if (t(i, bVar)) {
                this.f9698b.B(sv1Var, K(n32Var));
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void F(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z) {
            if (t(i, bVar)) {
                this.f9698b.y(sv1Var, K(n32Var), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void G(int i, @Nullable o.b bVar) {
            if (t(i, bVar)) {
                this.f9699c.h();
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void H(int i, @Nullable o.b bVar, int i2) {
            if (t(i, bVar)) {
                this.f9699c.k(i2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void I(int i, @Nullable o.b bVar) {
            if (t(i, bVar)) {
                this.f9699c.m();
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void J(int i, @Nullable o.b bVar) {
            if (t(i, bVar)) {
                this.f9699c.j();
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void s(int i, @Nullable o.b bVar, n32 n32Var) {
            if (t(i, bVar)) {
                this.f9698b.j(K(n32Var));
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void w(int i, @Nullable o.b bVar) {
            if (t(i, bVar)) {
                this.f9699c.i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public /* synthetic */ void x(int i, o.b bVar) {
            am0.a(this, i, bVar);
        }

        @Override // com.google.android.exoplayer2.source.p
        public void y(int i, @Nullable o.b bVar, sv1 sv1Var, n32 n32Var) {
            if (t(i, bVar)) {
                this.f9698b.v(sv1Var, K(n32Var));
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void z(int i, @Nullable o.b bVar, n32 n32Var) {
            if (t(i, bVar)) {
                this.f9698b.E(K(n32Var));
            }
        }
    }

    private static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f9700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o.c f9701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c<T>.a f9702c;

        public b(o oVar, o.c cVar, c<T>.a aVar) {
            this.f9700a = oVar;
            this.f9701b = cVar;
            this.f9702c = aVar;
        }
    }

    protected c() {
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void B(@Nullable xz3 xz3Var) {
        this.j = xz3Var;
        this.i = p54.w();
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void D() {
        for (b<T> bVar : this.h.values()) {
            bVar.f9700a.a(bVar.f9701b);
            bVar.f9700a.d(bVar.f9702c);
            bVar.f9700a.m(bVar.f9702c);
        }
        this.h.clear();
    }

    @Nullable
    protected abstract o.b F(T t, o.b bVar);

    protected long G(T t, long j) {
        return j;
    }

    protected int H(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public abstract void I(T t, o oVar, h2 h2Var);

    protected final void K(final T t, o oVar) {
        mf.a(!this.h.containsKey(t));
        o.c cVar = new o.c() { // from class: j10
            @Override // com.google.android.exoplayer2.source.o.c
            public final void a(o oVar2, h2 h2Var) {
                this.f22916a.I(t, oVar2, h2Var);
            }
        };
        a aVar = new a(t);
        this.h.put(t, new b<>(oVar, cVar, aVar));
        oVar.c((Handler) mf.e(this.i), aVar);
        oVar.l((Handler) mf.e(this.i), aVar);
        oVar.r(cVar, this.j, z());
        if (A()) {
            return;
        }
        oVar.h(cVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    @CallSuper
    public void n() throws IOException {
        Iterator<b<T>> it = this.h.values().iterator();
        while (it.hasNext()) {
            it.next().f9700a.n();
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void x() {
        for (b<T> bVar : this.h.values()) {
            bVar.f9700a.h(bVar.f9701b);
        }
    }

    @Override // com.google.android.exoplayer2.source.a
    @CallSuper
    protected void y() {
        for (b<T> bVar : this.h.values()) {
            bVar.f9700a.g(bVar.f9701b);
        }
    }
}
