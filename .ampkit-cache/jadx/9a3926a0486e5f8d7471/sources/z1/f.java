package z1;

import a2.h;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1.d f14762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14763b;

    public f(c1.d dVar, long j6) {
        this.f14762a = dVar;
        this.f14763b = j6;
    }

    @Override // z1.d
    public long a(long j6, long j7) {
        return this.f14762a.a(j6 + this.f14763b);
    }

    @Override // z1.d
    public long b(long j6) {
        return this.f14762a.f3318e[(int) j6] - this.f14763b;
    }

    @Override // z1.d
    public long c(long j6, long j7) {
        return this.f14762a.f3317d[(int) j6];
    }

    @Override // z1.d
    public h d(long j6) {
        return new h(null, this.f14762a.f3316c[(int) j6], r0.f3315b[r9]);
    }

    @Override // z1.d
    public boolean e() {
        return true;
    }

    @Override // z1.d
    public long f() {
        return 0L;
    }

    @Override // z1.d
    public int g(long j6) {
        return this.f14762a.f3314a;
    }
}
