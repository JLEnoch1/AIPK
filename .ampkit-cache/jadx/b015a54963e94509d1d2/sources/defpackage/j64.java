package defpackage;

import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import defpackage.nc2;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
final class j64 implements vd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f22965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22967c;
    private final long d;

    private j64(long[] jArr, long[] jArr2, long j, long j2) {
        this.f22965a = jArr;
        this.f22966b = jArr2;
        this.f22967c = j;
        this.d = j2;
    }

    @Nullable
    public static j64 a(long j, long j2, nc2.a aVar, cq2 cq2Var) {
        int iF;
        cq2Var.T(10);
        int iO = cq2Var.o();
        if (iO <= 0) {
            return null;
        }
        int i = aVar.d;
        long jR0 = p54.R0(iO, ((long) (i >= 32000 ? 1152 : 576)) * C.MICROS_PER_SECOND, i);
        int iL = cq2Var.L();
        int iL2 = cq2Var.L();
        int iL3 = cq2Var.L();
        cq2Var.T(2);
        long j3 = j2 + ((long) aVar.f24543c);
        long[] jArr = new long[iL];
        long[] jArr2 = new long[iL];
        int i2 = 0;
        long j4 = j2;
        while (i2 < iL) {
            int i3 = iL2;
            long j5 = j3;
            jArr[i2] = (((long) i2) * jR0) / ((long) iL);
            jArr2[i2] = Math.max(j4, j5);
            if (iL3 == 1) {
                iF = cq2Var.F();
            } else if (iL3 == 2) {
                iF = cq2Var.L();
            } else if (iL3 == 3) {
                iF = cq2Var.I();
            } else {
                if (iL3 != 4) {
                    return null;
                }
                iF = cq2Var.J();
            }
            j4 += ((long) iF) * ((long) i3);
            i2++;
            jArr = jArr;
            iL2 = i3;
            j3 = j5;
        }
        long[] jArr3 = jArr;
        if (j != -1 && j != j4) {
            yy1.i("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j4);
        }
        return new j64(jArr3, jArr2, jR0, j4);
    }

    @Override // defpackage.vd3
    public long b(long j) {
        return this.f22965a[p54.i(this.f22966b, j, true, true)];
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        int i = p54.i(this.f22965a, j, true, true);
        ud3 ud3Var = new ud3(this.f22965a[i], this.f22966b[i]);
        if (ud3Var.f26769a >= j || i == this.f22965a.length - 1) {
            return new sd3.a(ud3Var);
        }
        int i2 = i + 1;
        return new sd3.a(ud3Var, new ud3(this.f22965a[i2], this.f22966b[i2]));
    }

    @Override // defpackage.vd3
    public long g() {
        return this.d;
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f22967c;
    }
}
