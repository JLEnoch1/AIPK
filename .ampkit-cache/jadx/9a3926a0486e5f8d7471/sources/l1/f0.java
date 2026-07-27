package l1;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11689a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11694f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.k0 f11690b = new com.google.android.exoplayer2.util.k0(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11695g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11696h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11697i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11691c = new com.google.android.exoplayer2.util.y();

    f0(int i6) {
        this.f11689a = i6;
    }

    private int a(c1.j jVar) {
        this.f11691c.J(s0.f4806f);
        this.f11692d = true;
        jVar.g();
        return 0;
    }

    private int f(c1.j jVar, c1.w wVar, int i6) {
        int iMin = (int) Math.min(this.f11689a, jVar.a());
        long j6 = 0;
        if (jVar.p() != j6) {
            wVar.f3375a = j6;
            return 1;
        }
        this.f11691c.I(iMin);
        jVar.g();
        jVar.n(this.f11691c.c(), 0, iMin);
        this.f11695g = g(this.f11691c, i6);
        this.f11693e = true;
        return 0;
    }

    private long g(com.google.android.exoplayer2.util.y yVar, int i6) {
        int iE = yVar.e();
        for (int iD = yVar.d(); iD < iE; iD++) {
            if (yVar.c()[iD] == 71) {
                long jB = j0.b(yVar, iD, i6);
                if (jB != -9223372036854775807L) {
                    return jB;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(c1.j jVar, c1.w wVar, int i6) {
        long jA = jVar.a();
        int iMin = (int) Math.min(this.f11689a, jA);
        long j6 = jA - ((long) iMin);
        if (jVar.p() != j6) {
            wVar.f3375a = j6;
            return 1;
        }
        this.f11691c.I(iMin);
        jVar.g();
        jVar.n(this.f11691c.c(), 0, iMin);
        this.f11696h = i(this.f11691c, i6);
        this.f11694f = true;
        return 0;
    }

    private long i(com.google.android.exoplayer2.util.y yVar, int i6) {
        int iD = yVar.d();
        int iE = yVar.e();
        while (true) {
            iE--;
            if (iE < iD) {
                return -9223372036854775807L;
            }
            if (yVar.c()[iE] == 71) {
                long jB = j0.b(yVar, iE, i6);
                if (jB != -9223372036854775807L) {
                    return jB;
                }
            }
        }
    }

    public long b() {
        return this.f11697i;
    }

    public com.google.android.exoplayer2.util.k0 c() {
        return this.f11690b;
    }

    public boolean d() {
        return this.f11692d;
    }

    public int e(c1.j jVar, c1.w wVar, int i6) {
        if (i6 <= 0) {
            return a(jVar);
        }
        if (!this.f11694f) {
            return h(jVar, wVar, i6);
        }
        if (this.f11696h == -9223372036854775807L) {
            return a(jVar);
        }
        if (!this.f11693e) {
            return f(jVar, wVar, i6);
        }
        long j6 = this.f11695g;
        if (j6 == -9223372036854775807L) {
            return a(jVar);
        }
        this.f11697i = this.f11690b.b(this.f11696h) - this.f11690b.b(j6);
        return a(jVar);
    }
}
