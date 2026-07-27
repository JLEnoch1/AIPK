package h1;

import c1.x;
import com.google.android.exoplayer2.audio.c1;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f10837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f10838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f10839f;

    private i(long j6, int i6, long j7) {
        this(j6, i6, j7, -1L, null);
    }

    public static i a(long j6, long j7, c1.a aVar, y yVar) {
        int iE;
        int i6 = aVar.f3478g;
        int i7 = aVar.f3475d;
        int iK = yVar.k();
        if ((iK & 1) != 1 || (iE = yVar.E()) == 0) {
            return null;
        }
        long jF0 = s0.F0(iE, ((long) i6) * 1000000, i7);
        if ((iK & 6) != 6) {
            return new i(j7, aVar.f3474c, jF0);
        }
        long jC = yVar.C();
        long[] jArr = new long[100];
        for (int i8 = 0; i8 < 100; i8++) {
            jArr[i8] = yVar.A();
        }
        if (j6 != -1) {
            long j8 = j7 + jC;
            if (j6 != j8) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j6);
                sb.append(", ");
                sb.append(j8);
                n.h("XingSeeker", sb.toString());
            }
        }
        return new i(j7, aVar.f3474c, jF0, jC, jArr);
    }

    private long c(int i6) {
        return (this.f10836c * ((long) i6)) / 100;
    }

    @Override // h1.g
    public long b(long j6) {
        long j7 = j6 - this.f10834a;
        if (!f() || j7 <= this.f10835b) {
            return 0L;
        }
        long[] jArr = (long[]) com.google.android.exoplayer2.util.a.i(this.f10839f);
        double d6 = (j7 * 256.0d) / this.f10837d;
        int i6 = s0.i(jArr, (long) d6, true, true);
        long jC = c(i6);
        long j8 = jArr[i6];
        int i7 = i6 + 1;
        long jC2 = c(i7);
        return jC + Math.round((j8 == (i6 == 99 ? 256L : jArr[i7]) ? 0.0d : (d6 - j8) / (r0 - j8)) * (jC2 - jC));
    }

    @Override // h1.g
    public long e() {
        return this.f10838e;
    }

    @Override // c1.x
    public boolean f() {
        return this.f10839f != null;
    }

    @Override // c1.x
    public x.a i(long j6) {
        if (!f()) {
            return new x.a(new c1.y(0L, this.f10834a + ((long) this.f10835b)));
        }
        long jS = s0.s(j6, 0L, this.f10836c);
        double d6 = (jS * 100.0d) / this.f10836c;
        double d7 = 0.0d;
        if (d6 > 0.0d) {
            if (d6 >= 100.0d) {
                d7 = 256.0d;
            } else {
                int i6 = (int) d6;
                double d8 = ((long[]) com.google.android.exoplayer2.util.a.i(this.f10839f))[i6];
                d7 = d8 + ((d6 - ((double) i6)) * ((i6 == 99 ? 256.0d : r3[i6 + 1]) - d8));
            }
        }
        return new x.a(new c1.y(jS, this.f10834a + s0.s(Math.round((d7 / 256.0d) * this.f10837d), this.f10835b, this.f10837d - 1)));
    }

    @Override // c1.x
    public long j() {
        return this.f10836c;
    }

    private i(long j6, int i6, long j7, long j8, long[] jArr) {
        this.f10834a = j6;
        this.f10835b = i6;
        this.f10836c = j7;
        this.f10839f = jArr;
        this.f10837d = j8;
        this.f10838e = j8 != -1 ? j6 + j8 : -1L;
    }
}
