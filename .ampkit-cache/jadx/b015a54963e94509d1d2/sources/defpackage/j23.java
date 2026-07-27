package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class j23 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22929c;
    private boolean d;
    private boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wx3 f22927a = new wx3(0);
    private long f = -9223372036854775807L;
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f22928b = new cq2();

    j23() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(os0 os0Var) {
        this.f22928b.P(p54.f);
        this.f22929c = true;
        os0Var.e();
        return 0;
    }

    private int f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    private int h(os0 os0Var, my2 my2Var) throws IOException {
        int iMin = (int) Math.min(20000L, os0Var.getLength());
        long j = 0;
        if (os0Var.getPosition() != j) {
            my2Var.f24436a = j;
            return 1;
        }
        this.f22928b.O(iMin);
        os0Var.e();
        os0Var.o(this.f22928b.e(), 0, iMin);
        this.f = i(this.f22928b);
        this.d = true;
        return 0;
    }

    private long i(cq2 cq2Var) {
        int iG = cq2Var.g();
        for (int iF = cq2Var.f(); iF < iG - 3; iF++) {
            if (f(cq2Var.e(), iF) == 442) {
                cq2Var.S(iF + 4);
                long jL = l(cq2Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(os0 os0Var, my2 my2Var) throws IOException {
        long length = os0Var.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j = length - ((long) iMin);
        if (os0Var.getPosition() != j) {
            my2Var.f24436a = j;
            return 1;
        }
        this.f22928b.O(iMin);
        os0Var.e();
        os0Var.o(this.f22928b.e(), 0, iMin);
        this.g = k(this.f22928b);
        this.e = true;
        return 0;
    }

    private long k(cq2 cq2Var) {
        int iF = cq2Var.f();
        for (int iG = cq2Var.g() - 4; iG >= iF; iG--) {
            if (f(cq2Var.e(), iG) == 442) {
                cq2Var.S(iG + 4);
                long jL = l(cq2Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(cq2 cq2Var) {
        int iF = cq2Var.f();
        if (cq2Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        cq2Var.j(bArr, 0, 9);
        cq2Var.S(iF);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b2 = bArr[0];
        long j = (((((long) b2) & 56) >> 3) << 30) | ((((long) b2) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b3 = bArr[2];
        return j | (((((long) b3) & 248) >> 3) << 15) | ((((long) b3) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.h;
    }

    public wx3 d() {
        return this.f22927a;
    }

    public boolean e() {
        return this.f22929c;
    }

    public int g(os0 os0Var, my2 my2Var) throws IOException {
        if (!this.e) {
            return j(os0Var, my2Var);
        }
        if (this.g == -9223372036854775807L) {
            return b(os0Var);
        }
        if (!this.d) {
            return h(os0Var, my2Var);
        }
        long j = this.f;
        if (j == -9223372036854775807L) {
            return b(os0Var);
        }
        long jB = this.f22927a.b(this.g) - this.f22927a.b(j);
        this.h = jB;
        if (jB < 0) {
            yy1.i("PsDurationReader", "Invalid duration: " + this.h + ". Using TIME_UNSET instead.");
            this.h = -9223372036854775807L;
        }
        return b(os0Var);
    }
}
