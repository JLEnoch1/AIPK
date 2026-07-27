package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import defpackage.nc2;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
final class yg4 implements vd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f28407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f28409c;
    private final long d;
    private final long e;

    @Nullable
    private final long[] f;

    private yg4(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    @Nullable
    public static yg4 a(long j, long j2, nc2.a aVar, cq2 cq2Var) {
        int iJ;
        int i = aVar.g;
        int i2 = aVar.d;
        int iO = cq2Var.o();
        if ((iO & 1) != 1 || (iJ = cq2Var.J()) == 0) {
            return null;
        }
        long jR0 = p54.R0(iJ, ((long) i) * C.MICROS_PER_SECOND, i2);
        if ((iO & 6) != 6) {
            return new yg4(j2, aVar.f24543c, jR0);
        }
        long jH = cq2Var.H();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = cq2Var.F();
        }
        if (j != -1) {
            long j3 = j2 + jH;
            if (j != j3) {
                yy1.i("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
            }
        }
        return new yg4(j2, aVar.f24543c, jR0, jH, jArr);
    }

    private long c(int i) {
        return (this.f28409c * ((long) i)) / 100;
    }

    @Override // defpackage.vd3
    public long b(long j) {
        long j2 = j - this.f28407a;
        if (!h() || j2 <= this.f28408b) {
            return 0L;
        }
        long[] jArr = (long[]) mf.i(this.f);
        double d = (j2 * 256.0d) / this.d;
        int i = p54.i(jArr, (long) d, true, true);
        long jC = c(i);
        long j3 = jArr[i];
        int i2 = i + 1;
        long jC2 = c(i2);
        return jC + Math.round((j3 == (i == 99 ? 256L : jArr[i2]) ? 0.0d : (d - j3) / (r0 - j3)) * (jC2 - jC));
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        if (!h()) {
            return new sd3.a(new ud3(0L, this.f28407a + ((long) this.f28408b)));
        }
        long jR = p54.r(j, 0L, this.f28409c);
        double d = (jR * 100.0d) / this.f28409c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) mf.i(this.f))[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : r3[i + 1]) - d3));
            }
        }
        return new sd3.a(new ud3(jR, this.f28407a + p54.r(Math.round((d2 / 256.0d) * this.d), this.f28408b, this.d - 1)));
    }

    @Override // defpackage.vd3
    public long g() {
        return this.e;
    }

    @Override // defpackage.sd3
    public boolean h() {
        return this.f != null;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f28409c;
    }

    private yg4(long j, int i, long j2, long j3, @Nullable long[] jArr) {
        this.f28407a = j;
        this.f28408b = i;
        this.f28409c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }
}
