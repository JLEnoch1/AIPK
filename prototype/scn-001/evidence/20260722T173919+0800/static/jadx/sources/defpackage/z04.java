package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class z04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28584a;
    private boolean d;
    private boolean e;
    private boolean f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wx3 f28585b = new wx3(0);
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;
    private long i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f28586c = new cq2();

    z04(int i) {
        this.f28584a = i;
    }

    private int a(os0 os0Var) {
        this.f28586c.P(p54.f);
        this.d = true;
        os0Var.e();
        return 0;
    }

    private int f(os0 os0Var, my2 my2Var, int i) throws IOException {
        int iMin = (int) Math.min(this.f28584a, os0Var.getLength());
        long j = 0;
        if (os0Var.getPosition() != j) {
            my2Var.f24436a = j;
            return 1;
        }
        this.f28586c.O(iMin);
        os0Var.e();
        os0Var.o(this.f28586c.e(), 0, iMin);
        this.g = g(this.f28586c, i);
        this.e = true;
        return 0;
    }

    private long g(cq2 cq2Var, int i) {
        int iG = cq2Var.g();
        for (int iF = cq2Var.f(); iF < iG; iF++) {
            if (cq2Var.e()[iF] == 71) {
                long jC = d14.c(cq2Var, iF, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(os0 os0Var, my2 my2Var, int i) throws IOException {
        long length = os0Var.getLength();
        int iMin = (int) Math.min(this.f28584a, length);
        long j = length - ((long) iMin);
        if (os0Var.getPosition() != j) {
            my2Var.f24436a = j;
            return 1;
        }
        this.f28586c.O(iMin);
        os0Var.e();
        os0Var.o(this.f28586c.e(), 0, iMin);
        this.h = i(this.f28586c, i);
        this.f = true;
        return 0;
    }

    private long i(cq2 cq2Var, int i) {
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        for (int i2 = iG - 188; i2 >= iF; i2--) {
            if (d14.b(cq2Var.e(), iF, iG, i2)) {
                long jC = d14.c(cq2Var, i2, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.i;
    }

    public wx3 c() {
        return this.f28585b;
    }

    public boolean d() {
        return this.d;
    }

    public int e(os0 os0Var, my2 my2Var, int i) throws IOException {
        if (i <= 0) {
            return a(os0Var);
        }
        if (!this.f) {
            return h(os0Var, my2Var, i);
        }
        if (this.h == -9223372036854775807L) {
            return a(os0Var);
        }
        if (!this.e) {
            return f(os0Var, my2Var, i);
        }
        long j = this.g;
        if (j == -9223372036854775807L) {
            return a(os0Var);
        }
        long jB = this.f28585b.b(this.h) - this.f28585b.b(j);
        this.i = jB;
        if (jB < 0) {
            yy1.i("TsDurationReader", "Invalid duration: " + this.i + ". Using TIME_UNSET instead.");
            this.i = -9223372036854775807L;
        }
        return a(os0Var);
    }
}
