package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.common.collect.ImmutableList;
import defpackage.kz3;
import defpackage.lz3;
import defpackage.mf;
import defpackage.rc1;
import defpackage.u5;
import defpackage.x53;
import defpackage.z5;

/* JADX INFO: loaded from: classes3.dex */
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.b f9418a = new h2.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.d f9419b = new h2.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z5 f9420c;
    private final rc1 d;
    private long e;
    private int f;
    private boolean g;

    @Nullable
    private b1 h;

    @Nullable
    private b1 i;

    @Nullable
    private b1 j;
    private int k;

    @Nullable
    private Object l;
    private long m;

    public e1(z5 z5Var, rc1 rc1Var) {
        this.f9420c = z5Var;
        this.d = rc1Var;
    }

    private static o.b A(h2 h2Var, Object obj, long j, long j2, h2.d dVar, h2.b bVar) {
        h2Var.l(obj, bVar);
        h2Var.r(bVar.f9460c, dVar);
        int iF = h2Var.f(obj);
        Object objE = obj;
        while (bVar.d == 0 && bVar.f() > 0 && bVar.t(bVar.r()) && bVar.h(0L) == -1) {
            int i = iF + 1;
            if (iF >= dVar.p) {
                break;
            }
            h2Var.k(i, bVar, true);
            objE = mf.e(bVar.f9459b);
            iF = i;
        }
        h2Var.l(objE, bVar);
        int iH = bVar.h(j);
        return iH == -1 ? new o.b(objE, j2, bVar.g(j)) : new o.b(objE, iH, bVar.n(iH), j2);
    }

    private long C(h2 h2Var, Object obj) {
        int iF;
        int i = h2Var.l(obj, this.f9418a).f9460c;
        Object obj2 = this.l;
        if (obj2 != null && (iF = h2Var.f(obj2)) != -1 && h2Var.j(iF, this.f9418a).f9460c == i) {
            return this.m;
        }
        for (b1 b1VarJ = this.h; b1VarJ != null; b1VarJ = b1VarJ.j()) {
            if (b1VarJ.f9340b.equals(obj)) {
                return b1VarJ.f.f9347a.d;
            }
        }
        for (b1 b1VarJ2 = this.h; b1VarJ2 != null; b1VarJ2 = b1VarJ2.j()) {
            int iF2 = h2Var.f(b1VarJ2.f9340b);
            if (iF2 != -1 && h2Var.j(iF2, this.f9418a).f9460c == i) {
                return b1VarJ2.f.f9347a.d;
            }
        }
        long j = this.e;
        this.e = 1 + j;
        if (this.h == null) {
            this.l = obj;
            this.m = j;
        }
        return j;
    }

    private boolean E(h2 h2Var) {
        b1 b1VarJ = this.h;
        if (b1VarJ == null) {
            return true;
        }
        int iF = h2Var.f(b1VarJ.f9340b);
        while (true) {
            iF = h2Var.h(iF, this.f9418a, this.f9419b, this.f, this.g);
            while (b1VarJ.j() != null && !b1VarJ.f.g) {
                b1VarJ = b1VarJ.j();
            }
            b1 b1VarJ2 = b1VarJ.j();
            if (iF == -1 || b1VarJ2 == null || h2Var.f(b1VarJ2.f9340b) != iF) {
                break;
            }
            b1VarJ = b1VarJ2;
        }
        boolean z = z(b1VarJ);
        b1VarJ.f = r(h2Var, b1VarJ.f);
        return !z;
    }

    private boolean d(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    private boolean e(c1 c1Var, c1 c1Var2) {
        return c1Var.f9348b == c1Var2.f9348b && c1Var.f9347a.equals(c1Var2.f9347a);
    }

    @Nullable
    private c1 h(w1 w1Var) {
        return k(w1Var.f10251a, w1Var.f10252b, w1Var.f10253c, w1Var.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.android.exoplayer2.c1 i(com.google.android.exoplayer2.h2 r20, com.google.android.exoplayer2.b1 r21, long r22) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.e1.i(com.google.android.exoplayer2.h2, com.google.android.exoplayer2.b1, long):com.google.android.exoplayer2.c1");
    }

    @Nullable
    private c1 k(h2 h2Var, o.b bVar, long j, long j2) {
        h2Var.l(bVar.f23244a, this.f9418a);
        return bVar.b() ? l(h2Var, bVar.f23244a, bVar.f23245b, bVar.f23246c, j, bVar.d) : m(h2Var, bVar.f23244a, j2, j, bVar.d);
    }

    private c1 l(h2 h2Var, Object obj, int i, int i2, long j, long j2) {
        o.b bVar = new o.b(obj, i, i2, j2);
        long jE = h2Var.l(bVar.f23244a, this.f9418a).e(bVar.f23245b, bVar.f23246c);
        long j3 = i2 == this.f9418a.n(i) ? this.f9418a.j() : 0L;
        return new c1(bVar, (jE == -9223372036854775807L || j3 < jE) ? j3 : Math.max(0L, jE - 1), j, -9223372036854775807L, jE, this.f9418a.t(bVar.f23245b), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.android.exoplayer2.c1 m(com.google.android.exoplayer2.h2 r25, java.lang.Object r26, long r27, long r29, long r31) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            com.google.android.exoplayer2.h2$b r5 = r0.f9418a
            r1.l(r2, r5)
            com.google.android.exoplayer2.h2$b r5 = r0.f9418a
            int r5 = r5.g(r3)
            r6 = 1
            r7 = 0
            r8 = -1
            if (r5 != r8) goto L2d
            com.google.android.exoplayer2.h2$b r9 = r0.f9418a
            int r9 = r9.f()
            if (r9 <= 0) goto L4c
            com.google.android.exoplayer2.h2$b r9 = r0.f9418a
            int r10 = r9.r()
            boolean r9 = r9.t(r10)
            if (r9 == 0) goto L4c
            goto L4a
        L2d:
            com.google.android.exoplayer2.h2$b r9 = r0.f9418a
            boolean r9 = r9.t(r5)
            if (r9 == 0) goto L4c
            com.google.android.exoplayer2.h2$b r9 = r0.f9418a
            long r9 = r9.i(r5)
            com.google.android.exoplayer2.h2$b r11 = r0.f9418a
            long r12 = r11.d
            int r14 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r14 != 0) goto L4c
            boolean r9 = r11.s(r5)
            if (r9 == 0) goto L4c
            r5 = -1
        L4a:
            r9 = 1
            goto L4d
        L4c:
            r9 = 0
        L4d:
            com.google.android.exoplayer2.source.o$b r11 = new com.google.android.exoplayer2.source.o$b
            r12 = r31
            r11.<init>(r2, r12, r5)
            boolean r2 = r0.s(r11)
            boolean r22 = r0.u(r1, r11)
            boolean r23 = r0.t(r1, r11, r2)
            if (r5 == r8) goto L6d
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            boolean r1 = r1.t(r5)
            if (r1 == 0) goto L6d
            r20 = 1
            goto L6f
        L6d:
            r20 = 0
        L6f:
            r12 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r8) goto L7f
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            long r14 = r1.i(r5)
        L7c:
            r16 = r14
            goto L88
        L7f:
            if (r9 == 0) goto L86
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            long r14 = r1.d
            goto L7c
        L86:
            r16 = r12
        L88:
            int r1 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r1 == 0) goto L96
            r14 = -9223372036854775808
            int r1 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r1 != 0) goto L93
            goto L96
        L93:
            r18 = r16
            goto L9c
        L96:
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            long r14 = r1.d
            r18 = r14
        L9c:
            int r1 = (r18 > r12 ? 1 : (r18 == r12 ? 0 : -1))
            if (r1 == 0) goto Lb3
            int r1 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r1 < 0) goto Lb3
            if (r23 != 0) goto Laa
            if (r9 != 0) goto La9
            goto Laa
        La9:
            r6 = 0
        Laa:
            long r3 = (long) r6
            long r3 = r18 - r3
            r5 = 0
            long r3 = java.lang.Math.max(r5, r3)
        Lb3:
            r12 = r3
            com.google.android.exoplayer2.c1 r1 = new com.google.android.exoplayer2.c1
            r10 = r1
            r14 = r29
            r21 = r2
            r10.<init>(r11, r12, r14, r16, r18, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.e1.m(com.google.android.exoplayer2.h2, java.lang.Object, long, long, long):com.google.android.exoplayer2.c1");
    }

    private long n(h2 h2Var, Object obj, int i) {
        h2Var.l(obj, this.f9418a);
        long jI = this.f9418a.i(i);
        return jI == Long.MIN_VALUE ? this.f9418a.d : jI + this.f9418a.l(i);
    }

    private boolean s(o.b bVar) {
        return !bVar.b() && bVar.e == -1;
    }

    private boolean t(h2 h2Var, o.b bVar, boolean z) {
        int iF = h2Var.f(bVar.f23244a);
        return !h2Var.r(h2Var.j(iF, this.f9418a).f9460c, this.f9419b).i && h2Var.v(iF, this.f9418a, this.f9419b, this.f, this.g) && z;
    }

    private boolean u(h2 h2Var, o.b bVar) {
        if (s(bVar)) {
            return h2Var.r(h2Var.l(bVar.f23244a, this.f9418a).f9460c, this.f9419b).p == h2Var.f(bVar.f23244a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(ImmutableList.a aVar, o.b bVar) {
        this.f9420c.C(aVar.l(), bVar);
    }

    private void x() {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (b1 b1VarJ = this.h; b1VarJ != null; b1VarJ = b1VarJ.j()) {
            aVarBuilder.a(b1VarJ.f.f9347a);
        }
        b1 b1Var = this.i;
        final o.b bVar = b1Var == null ? null : b1Var.f.f9347a;
        this.d.i(new Runnable() { // from class: com.google.android.exoplayer2.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f9355a.w(aVarBuilder, bVar);
            }
        });
    }

    public o.b B(h2 h2Var, Object obj, long j) {
        long jC = C(h2Var, obj);
        h2Var.l(obj, this.f9418a);
        h2Var.r(this.f9418a.f9460c, this.f9419b);
        boolean z = false;
        for (int iF = h2Var.f(obj); iF >= this.f9419b.o; iF--) {
            h2Var.k(iF, this.f9418a, true);
            boolean z2 = this.f9418a.f() > 0;
            z |= z2;
            h2.b bVar = this.f9418a;
            if (bVar.h(bVar.d) != -1) {
                obj = mf.e(this.f9418a.f9459b);
            }
            if (z && (!z2 || this.f9418a.d != 0)) {
                break;
            }
        }
        return A(h2Var, obj, j, jC, this.f9419b, this.f9418a);
    }

    public boolean D() {
        b1 b1Var = this.j;
        return b1Var == null || (!b1Var.f.i && b1Var.q() && this.j.f.e != -9223372036854775807L && this.k < 100);
    }

    public boolean F(h2 h2Var, long j, long j2) {
        c1 c1VarR;
        b1 b1VarJ = this.h;
        b1 b1Var = null;
        while (b1VarJ != null) {
            c1 c1Var = b1VarJ.f;
            if (b1Var == null) {
                c1VarR = r(h2Var, c1Var);
            } else {
                c1 c1VarI = i(h2Var, b1Var, j);
                if (c1VarI == null) {
                    return !z(b1Var);
                }
                if (!e(c1Var, c1VarI)) {
                    return !z(b1Var);
                }
                c1VarR = c1VarI;
            }
            b1VarJ.f = c1VarR.a(c1Var.f9349c);
            if (!d(c1Var.e, c1VarR.e)) {
                b1VarJ.A();
                long j3 = c1VarR.e;
                return (z(b1VarJ) || (b1VarJ == this.i && !b1VarJ.f.f && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : b1VarJ.z(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : b1VarJ.z(j3)) ? 0 : -1)) >= 0))) ? false : true;
            }
            b1Var = b1VarJ;
            b1VarJ = b1VarJ.j();
        }
        return true;
    }

    public boolean G(h2 h2Var, int i) {
        this.f = i;
        return E(h2Var);
    }

    public boolean H(h2 h2Var, boolean z) {
        this.g = z;
        return E(h2Var);
    }

    @Nullable
    public b1 b() {
        b1 b1Var = this.h;
        if (b1Var == null) {
            return null;
        }
        if (b1Var == this.i) {
            this.i = b1Var.j();
        }
        this.h.t();
        int i = this.k - 1;
        this.k = i;
        if (i == 0) {
            this.j = null;
            b1 b1Var2 = this.h;
            this.l = b1Var2.f9340b;
            this.m = b1Var2.f.f9347a.d;
        }
        this.h = this.h.j();
        x();
        return this.h;
    }

    public b1 c() {
        b1 b1Var = this.i;
        mf.g((b1Var == null || b1Var.j() == null) ? false : true);
        this.i = this.i.j();
        x();
        return this.i;
    }

    public void f() {
        if (this.k == 0) {
            return;
        }
        b1 b1VarJ = (b1) mf.i(this.h);
        this.l = b1VarJ.f9340b;
        this.m = b1VarJ.f.f9347a.d;
        while (b1VarJ != null) {
            b1VarJ.t();
            b1VarJ = b1VarJ.j();
        }
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = 0;
        x();
    }

    public b1 g(x53[] x53VarArr, kz3 kz3Var, u5 u5Var, t1 t1Var, c1 c1Var, lz3 lz3Var) {
        b1 b1Var = this.j;
        b1 b1Var2 = new b1(x53VarArr, b1Var == null ? 1000000000000L : (b1Var.l() + this.j.f.e) - c1Var.f9348b, kz3Var, u5Var, t1Var, c1Var, lz3Var);
        b1 b1Var3 = this.j;
        if (b1Var3 != null) {
            b1Var3.w(b1Var2);
        } else {
            this.h = b1Var2;
            this.i = b1Var2;
        }
        this.l = null;
        this.j = b1Var2;
        this.k++;
        x();
        return b1Var2;
    }

    @Nullable
    public b1 j() {
        return this.j;
    }

    @Nullable
    public c1 o(long j, w1 w1Var) {
        b1 b1Var = this.j;
        return b1Var == null ? h(w1Var) : i(w1Var.f10251a, b1Var, j);
    }

    @Nullable
    public b1 p() {
        return this.h;
    }

    @Nullable
    public b1 q() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.exoplayer2.c1 r(com.google.android.exoplayer2.h2 r19, com.google.android.exoplayer2.c1 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.google.android.exoplayer2.source.o$b r3 = r2.f9347a
            boolean r12 = r0.s(r3)
            boolean r13 = r0.u(r1, r3)
            boolean r14 = r0.t(r1, r3, r12)
            com.google.android.exoplayer2.source.o$b r4 = r2.f9347a
            java.lang.Object r4 = r4.f23244a
            com.google.android.exoplayer2.h2$b r5 = r0.f9418a
            r1.l(r4, r5)
            boolean r1 = r3.b()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L35
            int r1 = r3.e
            if (r1 != r4) goto L2e
            goto L35
        L2e:
            com.google.android.exoplayer2.h2$b r7 = r0.f9418a
            long r7 = r7.i(r1)
            goto L36
        L35:
            r7 = r5
        L36:
            boolean r1 = r3.b()
            if (r1 == 0) goto L48
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            int r5 = r3.f23245b
            int r6 = r3.f23246c
            long r5 = r1.e(r5, r6)
        L46:
            r9 = r5
            goto L5c
        L48:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L55
            r5 = -9223372036854775808
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L53
            goto L55
        L53:
            r9 = r7
            goto L5c
        L55:
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            long r5 = r1.m()
            goto L46
        L5c:
            boolean r1 = r3.b()
            if (r1 == 0) goto L6c
            com.google.android.exoplayer2.h2$b r1 = r0.f9418a
            int r4 = r3.f23245b
            boolean r1 = r1.t(r4)
            r11 = r1
            goto L7d
        L6c:
            int r1 = r3.e
            if (r1 == r4) goto L7b
            com.google.android.exoplayer2.h2$b r4 = r0.f9418a
            boolean r1 = r4.t(r1)
            if (r1 == 0) goto L7b
            r1 = 1
            r11 = 1
            goto L7d
        L7b:
            r1 = 0
            r11 = 0
        L7d:
            com.google.android.exoplayer2.c1 r15 = new com.google.android.exoplayer2.c1
            long r4 = r2.f9348b
            long r1 = r2.f9349c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.e1.r(com.google.android.exoplayer2.h2, com.google.android.exoplayer2.c1):com.google.android.exoplayer2.c1");
    }

    public boolean v(com.google.android.exoplayer2.source.n nVar) {
        b1 b1Var = this.j;
        return b1Var != null && b1Var.f9339a == nVar;
    }

    public void y(long j) {
        b1 b1Var = this.j;
        if (b1Var != null) {
            b1Var.s(j);
        }
    }

    public boolean z(b1 b1Var) {
        boolean z = false;
        mf.g(b1Var != null);
        if (b1Var.equals(this.j)) {
            return false;
        }
        this.j = b1Var;
        while (b1Var.j() != null) {
            b1Var = b1Var.j();
            if (b1Var == this.i) {
                this.i = this.h;
                z = true;
            }
            b1Var.t();
            this.k--;
        }
        this.j.w(null);
        x();
        return z;
    }
}
