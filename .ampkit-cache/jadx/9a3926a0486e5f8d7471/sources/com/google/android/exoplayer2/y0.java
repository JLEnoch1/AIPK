package com.google.android.exoplayer2;

import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.t f4939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w1.r0[] f4941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f4944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f4946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p1[] f4947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o2.m f4948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e1 f4949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y0 f4950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private w1.y0 f4951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o2.n f4952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4953o;

    public y0(p1[] p1VarArr, long j6, o2.m mVar, q2.b bVar, e1 e1Var, z0 z0Var, o2.n nVar) {
        this.f4947i = p1VarArr;
        this.f4953o = j6;
        this.f4948j = mVar;
        this.f4949k = e1Var;
        v.a aVar = z0Var.f4980a;
        this.f4940b = aVar.f14464a;
        this.f4944f = z0Var;
        this.f4951m = w1.y0.f14513d;
        this.f4952n = nVar;
        this.f4941c = new w1.r0[p1VarArr.length];
        this.f4946h = new boolean[p1VarArr.length];
        this.f4939a = e(aVar, e1Var, bVar, z0Var.f4981b, z0Var.f4983d);
    }

    private void c(w1.r0[] r0VarArr) {
        int i6 = 0;
        while (true) {
            p1[] p1VarArr = this.f4947i;
            if (i6 >= p1VarArr.length) {
                return;
            }
            if (p1VarArr[i6].i() == 6 && this.f4952n.c(i6)) {
                r0VarArr[i6] = new w1.l();
            }
            i6++;
        }
    }

    private static w1.t e(v.a aVar, e1 e1Var, q2.b bVar, long j6, long j7) {
        w1.t tVarH = e1Var.h(aVar, bVar, j6);
        return (j7 == -9223372036854775807L || j7 == Long.MIN_VALUE) ? tVarH : new w1.d(tVarH, true, 0L, j7);
    }

    private void f() {
        if (!r()) {
            return;
        }
        int i6 = 0;
        while (true) {
            o2.n nVar = this.f4952n;
            if (i6 >= nVar.f12689a) {
                return;
            }
            boolean zC = nVar.c(i6);
            o2.j jVarA = this.f4952n.f12691c.a(i6);
            if (zC && jVarA != null) {
                jVarA.e();
            }
            i6++;
        }
    }

    private void g(w1.r0[] r0VarArr) {
        int i6 = 0;
        while (true) {
            p1[] p1VarArr = this.f4947i;
            if (i6 >= p1VarArr.length) {
                return;
            }
            if (p1VarArr[i6].i() == 6) {
                r0VarArr[i6] = null;
            }
            i6++;
        }
    }

    private void h() {
        if (!r()) {
            return;
        }
        int i6 = 0;
        while (true) {
            o2.n nVar = this.f4952n;
            if (i6 >= nVar.f12689a) {
                return;
            }
            boolean zC = nVar.c(i6);
            o2.j jVarA = this.f4952n.f12691c.a(i6);
            if (zC && jVarA != null) {
                jVarA.d();
            }
            i6++;
        }
    }

    private boolean r() {
        return this.f4950l == null;
    }

    private static void u(long j6, e1 e1Var, w1.t tVar) {
        try {
            if (j6 == -9223372036854775807L || j6 == Long.MIN_VALUE) {
                e1Var.y(tVar);
            } else {
                e1Var.y(((w1.d) tVar).f14208a);
            }
        } catch (RuntimeException e6) {
            com.google.android.exoplayer2.util.n.d("MediaPeriodHolder", "Period release failed.", e6);
        }
    }

    public long a(o2.n nVar, long j6, boolean z5) {
        return b(nVar, j6, z5, new boolean[this.f4947i.length]);
    }

    public long b(o2.n nVar, long j6, boolean z5, boolean[] zArr) {
        int i6 = 0;
        while (true) {
            boolean z6 = true;
            if (i6 >= nVar.f12689a) {
                break;
            }
            boolean[] zArr2 = this.f4946h;
            if (z5 || !nVar.b(this.f4952n, i6)) {
                z6 = false;
            }
            zArr2[i6] = z6;
            i6++;
        }
        g(this.f4941c);
        f();
        this.f4952n = nVar;
        h();
        o2.k kVar = nVar.f12691c;
        long jQ = this.f4939a.q(kVar.b(), this.f4946h, this.f4941c, zArr, j6);
        c(this.f4941c);
        this.f4943e = false;
        int i7 = 0;
        while (true) {
            w1.r0[] r0VarArr = this.f4941c;
            if (i7 >= r0VarArr.length) {
                return jQ;
            }
            if (r0VarArr[i7] != null) {
                com.google.android.exoplayer2.util.a.g(nVar.c(i7));
                if (this.f4947i[i7].i() != 6) {
                    this.f4943e = true;
                }
            } else {
                com.google.android.exoplayer2.util.a.g(kVar.a(i7) == null);
            }
            i7++;
        }
    }

    public void d(long j6) {
        com.google.android.exoplayer2.util.a.g(r());
        this.f4939a.h(y(j6));
    }

    public long i() {
        if (!this.f4942d) {
            return this.f4944f.f4981b;
        }
        long jF = this.f4943e ? this.f4939a.f() : Long.MIN_VALUE;
        return jF == Long.MIN_VALUE ? this.f4944f.f4984e : jF;
    }

    public y0 j() {
        return this.f4950l;
    }

    public long k() {
        if (this.f4942d) {
            return this.f4939a.d();
        }
        return 0L;
    }

    public long l() {
        return this.f4953o;
    }

    public long m() {
        return this.f4944f.f4981b + this.f4953o;
    }

    public w1.y0 n() {
        return this.f4951m;
    }

    public o2.n o() {
        return this.f4952n;
    }

    public void p(float f6, y1 y1Var) {
        this.f4942d = true;
        this.f4951m = this.f4939a.n();
        o2.n nVarV = v(f6, y1Var);
        z0 z0Var = this.f4944f;
        long jMax = z0Var.f4981b;
        long j6 = z0Var.f4984e;
        if (j6 != -9223372036854775807L && jMax >= j6) {
            jMax = Math.max(0L, j6 - 1);
        }
        long jA = a(nVarV, jMax, false);
        long j7 = this.f4953o;
        z0 z0Var2 = this.f4944f;
        this.f4953o = j7 + (z0Var2.f4981b - jA);
        this.f4944f = z0Var2.b(jA);
    }

    public boolean q() {
        return this.f4942d && (!this.f4943e || this.f4939a.f() == Long.MIN_VALUE);
    }

    public void s(long j6) {
        com.google.android.exoplayer2.util.a.g(r());
        if (this.f4942d) {
            this.f4939a.i(y(j6));
        }
    }

    public void t() {
        f();
        u(this.f4944f.f4983d, this.f4949k, this.f4939a);
    }

    public o2.n v(float f6, y1 y1Var) {
        o2.n nVarD = this.f4948j.d(this.f4947i, n(), this.f4944f.f4980a, y1Var);
        for (o2.j jVar : nVarD.f12691c.b()) {
            if (jVar != null) {
                jVar.o(f6);
            }
        }
        return nVarD;
    }

    public void w(y0 y0Var) {
        if (y0Var == this.f4950l) {
            return;
        }
        f();
        this.f4950l = y0Var;
        h();
    }

    public void x(long j6) {
        this.f4953o = j6;
    }

    public long y(long j6) {
        return j6 - l();
    }

    public long z(long j6) {
        return j6 + l();
    }
}
