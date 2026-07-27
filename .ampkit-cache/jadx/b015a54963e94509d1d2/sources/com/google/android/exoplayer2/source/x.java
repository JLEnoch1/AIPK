package com.google.android.exoplayer2.source;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.r;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.z0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.em3;
import defpackage.km0;
import defpackage.mf;
import defpackage.qx2;
import defpackage.sq;
import defpackage.ts0;
import defpackage.u5;
import defpackage.we0;
import defpackage.x70;
import defpackage.xz3;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends com.google.android.exoplayer2.source.a implements w.b {
    private final z0 h;
    private final z0.h i;
    private final x70.a j;
    private final r.a k;
    private final com.google.android.exoplayer2.drm.i l;
    private final com.google.android.exoplayer2.upstream.c m;
    private final int n;
    private boolean o;
    private long p;
    private boolean q;
    private boolean r;

    @Nullable
    private xz3 s;

    class a extends j {
        a(x xVar, h2 h2Var) {
            super(h2Var);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.b k(int i, h2.b bVar, boolean z) {
            super.k(i, bVar, z);
            bVar.f = true;
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.d s(int i, h2.d dVar, long j) {
            super.s(i, dVar, j);
            dVar.l = true;
            return dVar;
        }
    }

    public static final class b implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x70.a f10025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private r.a f10026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private km0 f10027c;
        private com.google.android.exoplayer2.upstream.c d;
        private int e;

        @Nullable
        private String f;

        @Nullable
        private Object g;

        public b(x70.a aVar) {
            this(aVar, new we0());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ r f(ts0 ts0Var, qx2 qx2Var) {
            return new sq(ts0Var);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public x a(z0 z0Var) {
            mf.e(z0Var.f10272b);
            z0.h hVar = z0Var.f10272b;
            boolean z = hVar.h == null && this.g != null;
            boolean z2 = hVar.e == null && this.f != null;
            if (z && z2) {
                z0Var = z0Var.b().f(this.g).b(this.f).a();
            } else if (z) {
                z0Var = z0Var.b().f(this.g).a();
            } else if (z2) {
                z0Var = z0Var.b().b(this.f).a();
            }
            z0 z0Var2 = z0Var;
            return new x(z0Var2, this.f10025a, this.f10026b, this.f10027c.a(z0Var2), this.d, this.e, null);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b b(km0 km0Var) {
            this.f10027c = (km0) mf.f(km0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b c(com.google.android.exoplayer2.upstream.c cVar) {
            this.d = (com.google.android.exoplayer2.upstream.c) mf.f(cVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public b(x70.a aVar, final ts0 ts0Var) {
            this(aVar, new r.a() { // from class: v13
                @Override // com.google.android.exoplayer2.source.r.a
                public final r a(qx2 qx2Var) {
                    return x.b.f(ts0Var, qx2Var);
                }
            });
        }

        public b(x70.a aVar, r.a aVar2) {
            this(aVar, aVar2, new com.google.android.exoplayer2.drm.g(), new com.google.android.exoplayer2.upstream.b(), 1048576);
        }

        public b(x70.a aVar, r.a aVar2, km0 km0Var, com.google.android.exoplayer2.upstream.c cVar, int i) {
            this.f10025a = aVar;
            this.f10026b = aVar2;
            this.f10027c = km0Var;
            this.d = cVar;
            this.e = i;
        }
    }

    /* synthetic */ x(z0 z0Var, x70.a aVar, r.a aVar2, com.google.android.exoplayer2.drm.i iVar, com.google.android.exoplayer2.upstream.c cVar, int i, a aVar3) {
        this(z0Var, aVar, aVar2, iVar, cVar, i);
    }

    private void E() {
        h2 em3Var = new em3(this.p, this.q, false, this.r, null, this.h);
        if (this.o) {
            em3Var = new a(this, em3Var);
        }
        C(em3Var);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        this.s = xz3Var;
        this.l.prepare();
        this.l.b((Looper) mf.e(Looper.myLooper()), z());
        E();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void D() {
        this.l.release();
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        x70 x70VarA = this.j.a();
        xz3 xz3Var = this.s;
        if (xz3Var != null) {
            x70VarA.g(xz3Var);
        }
        return new w(this.i.f10295a, x70VarA, this.k.a(z()), this.l, t(bVar), this.m, v(bVar), this, u5Var, this.i.e, this.n);
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        ((w) nVar).f0();
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.source.w.b
    public void j(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        if (!this.o && this.p == j && this.q == z && this.r == z2) {
            return;
        }
        this.p = j;
        this.q = z;
        this.r = z2;
        this.o = false;
        E();
    }

    @Override // com.google.android.exoplayer2.source.o
    public void n() {
    }

    private x(z0 z0Var, x70.a aVar, r.a aVar2, com.google.android.exoplayer2.drm.i iVar, com.google.android.exoplayer2.upstream.c cVar, int i) {
        this.i = (z0.h) mf.e(z0Var.f10272b);
        this.h = z0Var;
        this.j = aVar;
        this.k = aVar2;
        this.l = iVar;
        this.m = cVar;
        this.n = i;
        this.o = true;
        this.p = -9223372036854775807L;
    }
}
