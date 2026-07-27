package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.o;
import defpackage.bs0;
import defpackage.do0;
import defpackage.kz3;
import defpackage.lz3;
import defpackage.mf;
import defpackage.nb3;
import defpackage.u5;
import defpackage.x53;
import defpackage.yy1;
import defpackage.zy3;

/* JADX INFO: loaded from: classes3.dex */
final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.n f9339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nb3[] f9341c;
    public boolean d;
    public boolean e;
    public c1 f;
    public boolean g;
    private final boolean[] h;
    private final x53[] i;
    private final kz3 j;
    private final t1 k;

    @Nullable
    private b1 l;
    private zy3 m;
    private lz3 n;
    private long o;

    public b1(x53[] x53VarArr, long j, kz3 kz3Var, u5 u5Var, t1 t1Var, c1 c1Var, lz3 lz3Var) {
        this.i = x53VarArr;
        this.o = j;
        this.j = kz3Var;
        this.k = t1Var;
        o.b bVar = c1Var.f9347a;
        this.f9340b = bVar.f23244a;
        this.f = c1Var;
        this.m = zy3.d;
        this.n = lz3Var;
        this.f9341c = new nb3[x53VarArr.length];
        this.h = new boolean[x53VarArr.length];
        this.f9339a = e(bVar, t1Var, u5Var, c1Var.f9348b, c1Var.d);
    }

    private void c(nb3[] nb3VarArr) {
        int i = 0;
        while (true) {
            x53[] x53VarArr = this.i;
            if (i >= x53VarArr.length) {
                return;
            }
            if (x53VarArr[i].f() == -2 && this.n.c(i)) {
                nb3VarArr[i] = new do0();
            }
            i++;
        }
    }

    private static com.google.android.exoplayer2.source.n e(o.b bVar, t1 t1Var, u5 u5Var, long j, long j2) {
        com.google.android.exoplayer2.source.n nVarH = t1Var.h(bVar, u5Var, j);
        return j2 != -9223372036854775807L ? new com.google.android.exoplayer2.source.b(nVarH, true, 0L, j2) : nVarH;
    }

    private void f() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            lz3 lz3Var = this.n;
            if (i >= lz3Var.f24055a) {
                return;
            }
            boolean zC = lz3Var.c(i);
            bs0 bs0Var = this.n.f24057c[i];
            if (zC && bs0Var != null) {
                bs0Var.e();
            }
            i++;
        }
    }

    private void g(nb3[] nb3VarArr) {
        int i = 0;
        while (true) {
            x53[] x53VarArr = this.i;
            if (i >= x53VarArr.length) {
                return;
            }
            if (x53VarArr[i].f() == -2) {
                nb3VarArr[i] = null;
            }
            i++;
        }
    }

    private void h() {
        if (!r()) {
            return;
        }
        int i = 0;
        while (true) {
            lz3 lz3Var = this.n;
            if (i >= lz3Var.f24055a) {
                return;
            }
            boolean zC = lz3Var.c(i);
            bs0 bs0Var = this.n.f24057c[i];
            if (zC && bs0Var != null) {
                bs0Var.o();
            }
            i++;
        }
    }

    private boolean r() {
        return this.l == null;
    }

    private static void u(t1 t1Var, com.google.android.exoplayer2.source.n nVar) {
        try {
            if (nVar instanceof com.google.android.exoplayer2.source.b) {
                t1Var.z(((com.google.android.exoplayer2.source.b) nVar).f9691a);
            } else {
                t1Var.z(nVar);
            }
        } catch (RuntimeException e) {
            yy1.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public void A() {
        com.google.android.exoplayer2.source.n nVar = this.f9339a;
        if (nVar instanceof com.google.android.exoplayer2.source.b) {
            long j = this.f.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((com.google.android.exoplayer2.source.b) nVar).v(0L, j);
        }
    }

    public long a(lz3 lz3Var, long j, boolean z) {
        return b(lz3Var, j, z, new boolean[this.i.length]);
    }

    public long b(lz3 lz3Var, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= lz3Var.f24055a) {
                break;
            }
            boolean[] zArr2 = this.h;
            if (z || !lz3Var.b(this.n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        g(this.f9341c);
        f();
        this.n = lz3Var;
        h();
        long j2 = this.f9339a.j(lz3Var.f24057c, this.h, this.f9341c, zArr, j);
        c(this.f9341c);
        this.e = false;
        int i2 = 0;
        while (true) {
            nb3[] nb3VarArr = this.f9341c;
            if (i2 >= nb3VarArr.length) {
                return j2;
            }
            if (nb3VarArr[i2] != null) {
                mf.g(lz3Var.c(i2));
                if (this.i[i2].f() != -2) {
                    this.e = true;
                }
            } else {
                mf.g(lz3Var.f24057c[i2] == null);
            }
            i2++;
        }
    }

    public void d(long j) {
        mf.g(r());
        this.f9339a.e(y(j));
    }

    public long i() {
        if (!this.d) {
            return this.f.f9348b;
        }
        long jG = this.e ? this.f9339a.g() : Long.MIN_VALUE;
        return jG == Long.MIN_VALUE ? this.f.e : jG;
    }

    @Nullable
    public b1 j() {
        return this.l;
    }

    public long k() {
        if (this.d) {
            return this.f9339a.c();
        }
        return 0L;
    }

    public long l() {
        return this.o;
    }

    public long m() {
        return this.f.f9348b + this.o;
    }

    public zy3 n() {
        return this.m;
    }

    public lz3 o() {
        return this.n;
    }

    public void p(float f, h2 h2Var) throws ExoPlaybackException {
        this.d = true;
        this.m = this.f9339a.t();
        lz3 lz3VarV = v(f, h2Var);
        c1 c1Var = this.f;
        long jMax = c1Var.f9348b;
        long j = c1Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = a(lz3VarV, jMax, false);
        long j2 = this.o;
        c1 c1Var2 = this.f;
        this.o = j2 + (c1Var2.f9348b - jA);
        this.f = c1Var2.b(jA);
    }

    public boolean q() {
        return this.d && (!this.e || this.f9339a.g() == Long.MIN_VALUE);
    }

    public void s(long j) {
        mf.g(r());
        if (this.d) {
            this.f9339a.h(y(j));
        }
    }

    public void t() {
        f();
        u(this.k, this.f9339a);
    }

    public lz3 v(float f, h2 h2Var) throws ExoPlaybackException {
        lz3 lz3VarG = this.j.g(this.i, n(), this.f.f9347a, h2Var);
        for (bs0 bs0Var : lz3VarG.f24057c) {
            if (bs0Var != null) {
                bs0Var.j(f);
            }
        }
        return lz3VarG;
    }

    public void w(@Nullable b1 b1Var) {
        if (b1Var == this.l) {
            return;
        }
        f();
        this.l = b1Var;
        h();
    }

    public void x(long j) {
        this.o = j;
    }

    public long y(long j) {
        return j - l();
    }

    public long z(long j) {
        return j + l();
    }
}
