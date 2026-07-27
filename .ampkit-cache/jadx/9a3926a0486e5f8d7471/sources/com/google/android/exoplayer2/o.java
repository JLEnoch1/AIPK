package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements n1, p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4054a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q1 f4056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w1.r0 f4059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s0[] f4060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4061h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f4062k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f4064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f4065n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f4055b = new t0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4063l = Long.MIN_VALUE;

    public o(int i6) {
        this.f4054a = i6;
    }

    protected final t A(Exception exc, s0 s0Var) {
        int iD;
        if (s0Var == null || this.f4065n) {
            iD = 4;
        } else {
            this.f4065n = true;
            try {
                iD = o1.d(a(s0Var));
            } catch (t unused) {
                iD = 4;
            } finally {
                this.f4065n = false;
            }
        }
        return t.createForRenderer(exc, f(), D(), s0Var, iD);
    }

    protected final q1 B() {
        return (q1) com.google.android.exoplayer2.util.a.e(this.f4056c);
    }

    protected final t0 C() {
        this.f4055b.a();
        return this.f4055b;
    }

    protected final int D() {
        return this.f4057d;
    }

    protected final s0[] E() {
        return (s0[]) com.google.android.exoplayer2.util.a.e(this.f4060g);
    }

    protected final boolean F() {
        return l() ? this.f4064m : ((w1.r0) com.google.android.exoplayer2.util.a.e(this.f4059f)).g();
    }

    protected abstract void G();

    protected void H(boolean z5, boolean z6) {
    }

    protected abstract void I(long j6, boolean z5);

    protected void J() {
    }

    protected void K() {
    }

    protected void L() {
    }

    protected abstract void M(s0[] s0VarArr, long j6, long j7);

    protected final int N(t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
        int iE = ((w1.r0) com.google.android.exoplayer2.util.a.e(this.f4059f)).e(t0Var, jVar, z5);
        if (iE == -4) {
            if (jVar.isEndOfStream()) {
                this.f4063l = Long.MIN_VALUE;
                return this.f4064m ? -4 : -3;
            }
            long j6 = jVar.f3730d + this.f4061h;
            jVar.f3730d = j6;
            this.f4063l = Math.max(this.f4063l, j6);
        } else if (iE == -5) {
            s0 s0Var = (s0) com.google.android.exoplayer2.util.a.e(t0Var.f4569b);
            if (s0Var.f4188r != Long.MAX_VALUE) {
                t0Var.f4569b = s0Var.e().i0(s0Var.f4188r + this.f4061h).E();
            }
        }
        return iE;
    }

    protected int O(long j6) {
        return ((w1.r0) com.google.android.exoplayer2.util.a.e(this.f4059f)).r(j6 - this.f4061h);
    }

    @Override // com.google.android.exoplayer2.n1
    public final void c() {
        com.google.android.exoplayer2.util.a.g(this.f4058e == 0);
        this.f4055b.a();
        J();
    }

    @Override // com.google.android.exoplayer2.n1
    public final void e() {
        com.google.android.exoplayer2.util.a.g(this.f4058e == 1);
        this.f4055b.a();
        this.f4058e = 0;
        this.f4059f = null;
        this.f4060g = null;
        this.f4064m = false;
        G();
    }

    @Override // com.google.android.exoplayer2.n1
    public final int getState() {
        return this.f4058e;
    }

    @Override // com.google.android.exoplayer2.n1, com.google.android.exoplayer2.p1
    public final int i() {
        return this.f4054a;
    }

    @Override // com.google.android.exoplayer2.n1
    public final void j(int i6) {
        this.f4057d = i6;
    }

    @Override // com.google.android.exoplayer2.n1
    public final void k(s0[] s0VarArr, w1.r0 r0Var, long j6, long j7) {
        com.google.android.exoplayer2.util.a.g(!this.f4064m);
        this.f4059f = r0Var;
        this.f4063l = j7;
        this.f4060g = s0VarArr;
        this.f4061h = j7;
        M(s0VarArr, j6, j7);
    }

    @Override // com.google.android.exoplayer2.n1
    public final boolean l() {
        return this.f4063l == Long.MIN_VALUE;
    }

    @Override // com.google.android.exoplayer2.n1
    public final void m(q1 q1Var, s0[] s0VarArr, w1.r0 r0Var, long j6, boolean z5, boolean z6, long j7, long j8) {
        com.google.android.exoplayer2.util.a.g(this.f4058e == 0);
        this.f4056c = q1Var;
        this.f4058e = 1;
        this.f4062k = j6;
        H(z5, z6);
        k(s0VarArr, r0Var, j7, j8);
        I(j6, z5);
    }

    public int n() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.k1.b
    public void p(int i6, Object obj) {
    }

    @Override // com.google.android.exoplayer2.n1
    public final w1.r0 q() {
        return this.f4059f;
    }

    @Override // com.google.android.exoplayer2.n1
    public /* synthetic */ void r(float f6) {
        m1.a(this, f6);
    }

    @Override // com.google.android.exoplayer2.n1
    public final void s() {
        this.f4064m = true;
    }

    @Override // com.google.android.exoplayer2.n1
    public final void start() {
        com.google.android.exoplayer2.util.a.g(this.f4058e == 1);
        this.f4058e = 2;
        K();
    }

    @Override // com.google.android.exoplayer2.n1
    public final void stop() {
        com.google.android.exoplayer2.util.a.g(this.f4058e == 2);
        this.f4058e = 1;
        L();
    }

    @Override // com.google.android.exoplayer2.n1
    public final void t() {
        ((w1.r0) com.google.android.exoplayer2.util.a.e(this.f4059f)).b();
    }

    @Override // com.google.android.exoplayer2.n1
    public final long u() {
        return this.f4063l;
    }

    @Override // com.google.android.exoplayer2.n1
    public final void v(long j6) {
        this.f4064m = false;
        this.f4062k = j6;
        this.f4063l = j6;
        I(j6, false);
    }

    @Override // com.google.android.exoplayer2.n1
    public final boolean w() {
        return this.f4064m;
    }

    @Override // com.google.android.exoplayer2.n1
    public com.google.android.exoplayer2.util.p x() {
        return null;
    }

    @Override // com.google.android.exoplayer2.n1
    public final p1 y() {
        return this;
    }
}
