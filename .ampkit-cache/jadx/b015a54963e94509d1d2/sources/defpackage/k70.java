package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class k70 implements i70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final tw f23257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23258b;

    public k70(tw twVar, long j) {
        this.f23257a = twVar;
        this.f23258b = j;
    }

    @Override // defpackage.i70
    public long b(long j) {
        return this.f23257a.e[(int) j] - this.f23258b;
    }

    @Override // defpackage.i70
    public long c(long j, long j2) {
        return this.f23257a.d[(int) j];
    }

    @Override // defpackage.i70
    public long d(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.i70
    public long e(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.i70
    public w33 f(long j) {
        return new w33(null, this.f23257a.f26606c[(int) j], r0.f26605b[r9]);
    }

    @Override // defpackage.i70
    public long g(long j, long j2) {
        return this.f23257a.a(j + this.f23258b);
    }

    @Override // defpackage.i70
    public long h(long j) {
        return this.f23257a.f26604a;
    }

    @Override // defpackage.i70
    public boolean i() {
        return true;
    }

    @Override // defpackage.i70
    public long j() {
        return 0L;
    }

    @Override // defpackage.i70
    public long k(long j, long j2) {
        return this.f23257a.f26604a;
    }
}
