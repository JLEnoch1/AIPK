package w1;

import com.google.android.exoplayer2.s1;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class d implements t, t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f14208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t.a f14209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f14210c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f14211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f14212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f14213f;

    private final class a implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r0 f14214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14215b;

        public a(r0 r0Var) {
            this.f14214a = r0Var;
        }

        public void a() {
            this.f14215b = false;
        }

        @Override // w1.r0
        public void b() {
            this.f14214a.b();
        }

        @Override // w1.r0
        public int e(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
            if (d.this.k()) {
                return -3;
            }
            if (this.f14215b) {
                jVar.setFlags(4);
                return -4;
            }
            int iE = this.f14214a.e(t0Var, jVar, z5);
            if (iE == -5) {
                com.google.android.exoplayer2.s0 s0Var = (com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.e(t0Var.f4569b);
                int i6 = s0Var.D;
                if (i6 != 0 || s0Var.E != 0) {
                    d dVar = d.this;
                    if (dVar.f14212e != 0) {
                        i6 = 0;
                    }
                    t0Var.f4569b = s0Var.e().M(i6).N(dVar.f14213f == Long.MIN_VALUE ? s0Var.E : 0).E();
                }
                return -5;
            }
            d dVar2 = d.this;
            long j6 = dVar2.f14213f;
            if (j6 == Long.MIN_VALUE || ((iE != -4 || jVar.f3730d < j6) && !(iE == -3 && dVar2.f() == Long.MIN_VALUE && !jVar.f3729c))) {
                return iE;
            }
            jVar.clear();
            jVar.setFlags(4);
            this.f14215b = true;
            return -4;
        }

        @Override // w1.r0
        public boolean g() {
            return !d.this.k() && this.f14214a.g();
        }

        @Override // w1.r0
        public int r(long j6) {
            if (d.this.k()) {
                return -3;
            }
            return this.f14214a.r(j6);
        }
    }

    public d(t tVar, boolean z5, long j6, long j7) {
        this.f14208a = tVar;
        this.f14211d = z5 ? j6 : -9223372036854775807L;
        this.f14212e = j6;
        this.f14213f = j7;
    }

    private s1 e(long j6, s1 s1Var) {
        long jS = com.google.android.exoplayer2.util.s0.s(s1Var.f4228a, 0L, j6 - this.f14212e);
        long j7 = s1Var.f4229b;
        long j8 = this.f14213f;
        long jS2 = com.google.android.exoplayer2.util.s0.s(j7, 0L, j8 == Long.MIN_VALUE ? Long.MAX_VALUE : j8 - j6);
        return (jS == s1Var.f4228a && jS2 == s1Var.f4229b) ? s1Var : new s1(jS, jS2);
    }

    private static boolean r(long j6, o2.j[] jVarArr) {
        if (j6 != 0) {
            for (o2.j jVar : jVarArr) {
                if (jVar != null) {
                    com.google.android.exoplayer2.s0 s0VarL = jVar.l();
                    if (!com.google.android.exoplayer2.util.q.a(s0VarL.f4184n, s0VarL.f4181k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f14208a.a();
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        long j7 = this.f14212e;
        if (j6 == j7) {
            return j7;
        }
        return this.f14208a.c(j6, e(j6, s1Var));
    }

    @Override // w1.t, w1.s0
    public long d() {
        long jD = this.f14208a.d();
        if (jD != Long.MIN_VALUE) {
            long j6 = this.f14213f;
            if (j6 == Long.MIN_VALUE || jD < j6) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // w1.t, w1.s0
    public long f() {
        long jF = this.f14208a.f();
        if (jF != Long.MIN_VALUE) {
            long j6 = this.f14213f;
            if (j6 == Long.MIN_VALUE || jF < j6) {
                return jF;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // w1.t.a
    public void g(t tVar) {
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14209b)).g(this);
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        return this.f14208a.h(j6);
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
        this.f14208a.i(j6);
    }

    boolean k() {
        return this.f14211d != -9223372036854775807L;
    }

    @Override // w1.t
    public long l() {
        if (k()) {
            long j6 = this.f14211d;
            this.f14211d = -9223372036854775807L;
            long jL = l();
            return jL != -9223372036854775807L ? jL : j6;
        }
        long jL2 = this.f14208a.l();
        if (jL2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z5 = true;
        com.google.android.exoplayer2.util.a.g(jL2 >= this.f14212e);
        long j7 = this.f14213f;
        if (j7 != Long.MIN_VALUE && jL2 > j7) {
            z5 = false;
        }
        com.google.android.exoplayer2.util.a.g(z5);
        return jL2;
    }

    @Override // w1.t
    public y0 n() {
        return this.f14208a.n();
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f14209b = aVar;
        this.f14208a.o(this, j6);
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void j(t tVar) {
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14209b)).j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // w1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        long j7;
        boolean z5;
        this.f14210c = new a[r0VarArr.length];
        r0[] r0VarArr2 = new r0[r0VarArr.length];
        int i6 = 0;
        while (true) {
            r0 r0Var = null;
            if (i6 >= r0VarArr.length) {
                break;
            }
            a[] aVarArr = this.f14210c;
            a aVar = (a) r0VarArr[i6];
            aVarArr[i6] = aVar;
            if (aVar != null) {
                r0Var = aVar.f14214a;
            }
            r0VarArr2[i6] = r0Var;
            i6++;
        }
        long jQ = this.f14208a.q(jVarArr, zArr, r0VarArr2, zArr2, j6);
        if (k()) {
            long j8 = this.f14212e;
            j7 = (j6 == j8 && r(j8, jVarArr)) ? jQ : -9223372036854775807L;
        }
        this.f14211d = j7;
        if (jQ == j6) {
            z5 = true;
        } else {
            if (jQ >= this.f14212e) {
                long j9 = this.f14213f;
                if (j9 == Long.MIN_VALUE || jQ <= j9) {
                }
            }
            z5 = false;
        }
        com.google.android.exoplayer2.util.a.g(z5);
        for (int i7 = 0; i7 < r0VarArr.length; i7++) {
            r0 r0Var2 = r0VarArr2[i7];
            if (r0Var2 == null) {
                this.f14210c[i7] = null;
            } else {
                a[] aVarArr2 = this.f14210c;
                a aVar2 = aVarArr2[i7];
                if (aVar2 == null || aVar2.f14214a != r0Var2) {
                    aVarArr2[i7] = new a(r0Var2);
                }
            }
            r0VarArr[i7] = this.f14210c[i7];
        }
        return jQ;
    }

    @Override // w1.t
    public void s() {
        this.f14208a.s();
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        this.f14208a.t(j6, z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // w1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long u(long j6) {
        this.f14211d = -9223372036854775807L;
        boolean z5 = false;
        for (a aVar : this.f14210c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jU = this.f14208a.u(j6);
        if (jU == j6) {
            z5 = true;
        } else if (jU >= this.f14212e) {
            long j7 = this.f14213f;
            if (j7 == Long.MIN_VALUE || jU <= j7) {
            }
        }
        com.google.android.exoplayer2.util.a.g(z5);
        return jU;
    }

    public void v(long j6, long j7) {
        this.f14212e = j6;
        this.f14213f = j7;
    }
}
