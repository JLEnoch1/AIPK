package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.z0;
import defpackage.c5;
import defpackage.p54;
import defpackage.u5;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends f0 {
    private final boolean m;
    private final h2.d n;
    private final h2.b o;
    private a p;

    @Nullable
    private l q;
    private boolean r;
    private boolean s;
    private boolean t;

    private static final class a extends j {
        public static final Object i = new Object();

        @Nullable
        private final Object g;

        @Nullable
        private final Object h;

        private a(h2 h2Var, @Nullable Object obj, @Nullable Object obj2) {
            super(h2Var);
            this.g = obj;
            this.h = obj2;
        }

        public static a y(z0 z0Var) {
            return new a(new b(z0Var), h2.d.r, i);
        }

        public static a z(h2 h2Var, @Nullable Object obj, @Nullable Object obj2) {
            return new a(h2Var, obj, obj2);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public int f(Object obj) {
            Object obj2;
            h2 h2Var = this.f;
            if (i.equals(obj) && (obj2 = this.h) != null) {
                obj = obj2;
            }
            return h2Var.f(obj);
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.b k(int i2, h2.b bVar, boolean z) {
            this.f.k(i2, bVar, z);
            if (p54.c(bVar.f9459b, this.h) && z) {
                bVar.f9459b = i;
            }
            return bVar;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public Object q(int i2) {
            Object objQ = this.f.q(i2);
            return p54.c(objQ, this.h) ? i : objQ;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.h2
        public h2.d s(int i2, h2.d dVar, long j) {
            this.f.s(i2, dVar, j);
            if (p54.c(dVar.f9461a, this.g)) {
                dVar.f9461a = h2.d.r;
            }
            return dVar;
        }

        public a x(h2 h2Var) {
            return new a(h2Var, this.g, this.h);
        }
    }

    @VisibleForTesting
    public static final class b extends h2 {
        private final z0 f;

        public b(z0 z0Var) {
            this.f = z0Var;
        }

        @Override // com.google.android.exoplayer2.h2
        public int f(Object obj) {
            return obj == a.i ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.h2
        public h2.b k(int i, h2.b bVar, boolean z) {
            bVar.v(z ? 0 : null, z ? a.i : null, 0, -9223372036854775807L, 0L, c5.g, true);
            return bVar;
        }

        @Override // com.google.android.exoplayer2.h2
        public int m() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.h2
        public Object q(int i) {
            return a.i;
        }

        @Override // com.google.android.exoplayer2.h2
        public h2.d s(int i, h2.d dVar, long j) {
            dVar.i(h2.d.r, this.f, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.l = true;
            return dVar;
        }

        @Override // com.google.android.exoplayer2.h2
        public int t() {
            return 1;
        }
    }

    public m(o oVar, boolean z) {
        super(oVar);
        this.m = z && oVar.p();
        this.n = new h2.d();
        this.o = new h2.b();
        h2 h2VarQ = oVar.q();
        if (h2VarQ == null) {
            this.p = a.y(oVar.getMediaItem());
        } else {
            this.p = a.z(h2VarQ, null, null);
            this.t = true;
        }
    }

    private Object W(Object obj) {
        return (this.p.h == null || !this.p.h.equals(obj)) ? obj : a.i;
    }

    private Object X(Object obj) {
        return (this.p.h == null || !obj.equals(a.i)) ? obj : this.p.h;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    private void Z(long j) {
        l lVar = this.q;
        int iF = this.p.f(lVar.f9842a.f23244a);
        if (iF == -1) {
            return;
        }
        long j2 = this.p.j(iF, this.o).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        lVar.v(j);
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    public void D() {
        this.s = false;
        this.r = false;
        super.D();
    }

    @Override // com.google.android.exoplayer2.source.f0
    @Nullable
    protected o.b L(o.b bVar) {
        return bVar.c(W(bVar.f23244a));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.exoplayer2.source.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void R(com.google.android.exoplayer2.h2 r15) {
        /*
            r14 = this;
            boolean r0 = r14.s
            if (r0 == 0) goto L19
            com.google.android.exoplayer2.source.m$a r0 = r14.p
            com.google.android.exoplayer2.source.m$a r15 = r0.x(r15)
            r14.p = r15
            com.google.android.exoplayer2.source.l r15 = r14.q
            if (r15 == 0) goto Lae
            long r0 = r15.o()
            r14.Z(r0)
            goto Lae
        L19:
            boolean r0 = r15.u()
            if (r0 == 0) goto L36
            boolean r0 = r14.t
            if (r0 == 0) goto L2a
            com.google.android.exoplayer2.source.m$a r0 = r14.p
            com.google.android.exoplayer2.source.m$a r15 = r0.x(r15)
            goto L32
        L2a:
            java.lang.Object r0 = com.google.android.exoplayer2.h2.d.r
            java.lang.Object r1 = com.google.android.exoplayer2.source.m.a.i
            com.google.android.exoplayer2.source.m$a r15 = com.google.android.exoplayer2.source.m.a.z(r15, r0, r1)
        L32:
            r14.p = r15
            goto Lae
        L36:
            com.google.android.exoplayer2.h2$d r0 = r14.n
            r1 = 0
            r15.r(r1, r0)
            com.google.android.exoplayer2.h2$d r0 = r14.n
            long r2 = r0.e()
            com.google.android.exoplayer2.h2$d r0 = r14.n
            java.lang.Object r0 = r0.f9461a
            com.google.android.exoplayer2.source.l r4 = r14.q
            if (r4 == 0) goto L74
            long r4 = r4.p()
            com.google.android.exoplayer2.source.m$a r6 = r14.p
            com.google.android.exoplayer2.source.l r7 = r14.q
            com.google.android.exoplayer2.source.o$b r7 = r7.f9842a
            java.lang.Object r7 = r7.f23244a
            com.google.android.exoplayer2.h2$b r8 = r14.o
            r6.l(r7, r8)
            com.google.android.exoplayer2.h2$b r6 = r14.o
            long r6 = r6.q()
            long r6 = r6 + r4
            com.google.android.exoplayer2.source.m$a r4 = r14.p
            com.google.android.exoplayer2.h2$d r5 = r14.n
            com.google.android.exoplayer2.h2$d r1 = r4.r(r1, r5)
            long r4 = r1.e()
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L74
            r12 = r6
            goto L75
        L74:
            r12 = r2
        L75:
            com.google.android.exoplayer2.h2$d r9 = r14.n
            com.google.android.exoplayer2.h2$b r10 = r14.o
            r11 = 0
            r8 = r15
            android.util.Pair r1 = r8.n(r9, r10, r11, r12)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            boolean r1 = r14.t
            if (r1 == 0) goto L94
            com.google.android.exoplayer2.source.m$a r0 = r14.p
            com.google.android.exoplayer2.source.m$a r15 = r0.x(r15)
            goto L98
        L94:
            com.google.android.exoplayer2.source.m$a r15 = com.google.android.exoplayer2.source.m.a.z(r15, r0, r2)
        L98:
            r14.p = r15
            com.google.android.exoplayer2.source.l r15 = r14.q
            if (r15 == 0) goto Lae
            r14.Z(r3)
            com.google.android.exoplayer2.source.o$b r15 = r15.f9842a
            java.lang.Object r0 = r15.f23244a
            java.lang.Object r0 = r14.X(r0)
            com.google.android.exoplayer2.source.o$b r15 = r15.c(r0)
            goto Laf
        Lae:
            r15 = 0
        Laf:
            r0 = 1
            r14.t = r0
            r14.s = r0
            com.google.android.exoplayer2.source.m$a r0 = r14.p
            r14.C(r0)
            if (r15 == 0) goto Lc6
            com.google.android.exoplayer2.source.l r0 = r14.q
            java.lang.Object r0 = defpackage.mf.e(r0)
            com.google.android.exoplayer2.source.l r0 = (com.google.android.exoplayer2.source.l) r0
            r0.a(r15)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.m.R(com.google.android.exoplayer2.h2):void");
    }

    @Override // com.google.android.exoplayer2.source.f0
    public void U() {
        if (this.m) {
            return;
        }
        this.r = true;
        T();
    }

    @Override // com.google.android.exoplayer2.source.o
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public l e(o.b bVar, u5 u5Var, long j) {
        l lVar = new l(bVar, u5Var, j);
        lVar.x(this.k);
        if (this.s) {
            lVar.a(bVar.c(X(bVar.f23244a)));
        } else {
            this.q = lVar;
            if (!this.r) {
                this.r = true;
                T();
            }
        }
        return lVar;
    }

    public h2 Y() {
        return this.p;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        ((l) nVar).w();
        if (nVar == this.q) {
            this.q = null;
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.o
    public void n() {
    }
}
