package c1;

import c1.x;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3325f;

    public e(long j6, long j7, int i6, int i7) {
        long jD;
        this.f3320a = j6;
        this.f3321b = j7;
        this.f3322c = i7 == -1 ? 1 : i7;
        this.f3324e = i6;
        if (j6 == -1) {
            this.f3323d = -1L;
            jD = -9223372036854775807L;
        } else {
            this.f3323d = j6 - j7;
            jD = d(j6, j7, i6);
        }
        this.f3325f = jD;
    }

    private long a(long j6) {
        long j7 = (j6 * ((long) this.f3324e)) / 8000000;
        int i6 = this.f3322c;
        return this.f3321b + s0.s((j7 / ((long) i6)) * ((long) i6), 0L, this.f3323d - ((long) i6));
    }

    private static long d(long j6, long j7, int i6) {
        return ((Math.max(0L, j6 - j7) * 8) * 1000000) / ((long) i6);
    }

    public long c(long j6) {
        return d(j6, this.f3321b, this.f3324e);
    }

    @Override // c1.x
    public boolean f() {
        return this.f3323d != -1;
    }

    @Override // c1.x
    public x.a i(long j6) {
        if (this.f3323d == -1) {
            return new x.a(new y(0L, this.f3321b));
        }
        long jA = a(j6);
        long jC = c(jA);
        y yVar = new y(jC, jA);
        if (jC < j6) {
            int i6 = this.f3322c;
            if (((long) i6) + jA < this.f3320a) {
                long j7 = jA + ((long) i6);
                return new x.a(yVar, new y(c(j7), j7));
            }
        }
        return new x.a(yVar);
    }

    @Override // c1.x
    public long j() {
        return this.f3325f;
    }
}
