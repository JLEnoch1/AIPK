package l1;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11982e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.k0 f11978a = new com.google.android.exoplayer2.util.k0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11983f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11984g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11985h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11979b = new com.google.android.exoplayer2.util.y();

    y() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(c1.j jVar) {
        this.f11979b.J(s0.f4806f);
        this.f11980c = true;
        jVar.g();
        return 0;
    }

    private int f(byte[] bArr, int i6) {
        return (bArr[i6 + 3] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
    }

    private int h(c1.j jVar, c1.w wVar) {
        int iMin = (int) Math.min(20000L, jVar.a());
        long j6 = 0;
        if (jVar.p() != j6) {
            wVar.f3375a = j6;
            return 1;
        }
        this.f11979b.I(iMin);
        jVar.g();
        jVar.n(this.f11979b.c(), 0, iMin);
        this.f11983f = i(this.f11979b);
        this.f11981d = true;
        return 0;
    }

    private long i(com.google.android.exoplayer2.util.y yVar) {
        int iE = yVar.e();
        for (int iD = yVar.d(); iD < iE - 3; iD++) {
            if (f(yVar.c(), iD) == 442) {
                yVar.M(iD + 4);
                long jL = l(yVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(c1.j jVar, c1.w wVar) {
        long jA = jVar.a();
        int iMin = (int) Math.min(20000L, jA);
        long j6 = jA - ((long) iMin);
        if (jVar.p() != j6) {
            wVar.f3375a = j6;
            return 1;
        }
        this.f11979b.I(iMin);
        jVar.g();
        jVar.n(this.f11979b.c(), 0, iMin);
        this.f11984g = k(this.f11979b);
        this.f11982e = true;
        return 0;
    }

    private long k(com.google.android.exoplayer2.util.y yVar) {
        int iD = yVar.d();
        for (int iE = yVar.e() - 4; iE >= iD; iE--) {
            if (f(yVar.c(), iE) == 442) {
                yVar.M(iE + 4);
                long jL = l(yVar);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(com.google.android.exoplayer2.util.y yVar) {
        int iD = yVar.d();
        if (yVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        yVar.i(bArr, 0, 9);
        yVar.M(iD);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b6 = bArr[0];
        long j6 = (((((long) b6) & 56) >> 3) << 30) | ((((long) b6) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b7 = bArr[2];
        return j6 | (((((long) b7) & 248) >> 3) << 15) | ((((long) b7) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f11985h;
    }

    public com.google.android.exoplayer2.util.k0 d() {
        return this.f11978a;
    }

    public boolean e() {
        return this.f11980c;
    }

    public int g(c1.j jVar, c1.w wVar) {
        if (!this.f11982e) {
            return j(jVar, wVar);
        }
        if (this.f11984g == -9223372036854775807L) {
            return b(jVar);
        }
        if (!this.f11981d) {
            return h(jVar, wVar);
        }
        long j6 = this.f11983f;
        if (j6 == -9223372036854775807L) {
            return b(jVar);
        }
        this.f11985h = this.f11978a.b(this.f11984g) - this.f11978a.b(j6);
        return b(jVar);
    }
}
