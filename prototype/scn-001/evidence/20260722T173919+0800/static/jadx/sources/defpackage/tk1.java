package defpackage;

import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
final class tk1 implements vd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xz1 f26524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xz1 f26525c;
    private long d;

    public tk1(long j, long j2, long j3) {
        this.d = j;
        this.f26523a = j3;
        xz1 xz1Var = new xz1();
        this.f26524b = xz1Var;
        xz1 xz1Var2 = new xz1();
        this.f26525c = xz1Var2;
        xz1Var.a(0L);
        xz1Var2.a(j2);
    }

    public boolean a(long j) {
        xz1 xz1Var = this.f26524b;
        return j - xz1Var.b(xz1Var.c() - 1) < 100000;
    }

    @Override // defpackage.vd3
    public long b(long j) {
        return this.f26524b.b(p54.f(this.f26525c, j, true, true));
    }

    public void c(long j, long j2) {
        if (a(j)) {
            return;
        }
        this.f26524b.a(j);
        this.f26525c.a(j2);
    }

    void d(long j) {
        this.d = j;
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        int iF = p54.f(this.f26524b, j, true, true);
        ud3 ud3Var = new ud3(this.f26524b.b(iF), this.f26525c.b(iF));
        if (ud3Var.f26769a == j || iF == this.f26524b.c() - 1) {
            return new sd3.a(ud3Var);
        }
        int i = iF + 1;
        return new sd3.a(ud3Var, new ud3(this.f26524b.b(i), this.f26525c.b(i)));
    }

    @Override // defpackage.vd3
    public long g() {
        return this.f26523a;
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.d;
    }
}
