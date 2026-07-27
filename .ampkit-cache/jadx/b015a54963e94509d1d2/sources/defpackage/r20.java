package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
public class r20 implements sd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f25790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25791c;
    private final long d;
    private final int e;
    private final long f;
    private final boolean g;

    public r20(long j, long j2, int i, int i2, boolean z) {
        this.f25789a = j;
        this.f25790b = j2;
        this.f25791c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            this.d = j - j2;
            this.f = d(j, j2, i);
        }
    }

    private long a(long j) {
        long j2 = (j * ((long) this.e)) / 8000000;
        int i = this.f25791c;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.d;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.f25790b + Math.max(jMin, 0L);
    }

    private static long d(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * C.MICROS_PER_SECOND) / ((long) i);
    }

    public long c(long j) {
        return d(j, this.f25790b, this.e);
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        if (this.d == -1 && !this.g) {
            return new sd3.a(new ud3(0L, this.f25790b));
        }
        long jA = a(j);
        long jC = c(jA);
        ud3 ud3Var = new ud3(jC, jA);
        if (this.d != -1 && jC < j) {
            int i = this.f25791c;
            if (((long) i) + jA < this.f25789a) {
                long j2 = jA + ((long) i);
                return new sd3.a(ud3Var, new ud3(c(j2), j2));
            }
        }
        return new sd3.a(ud3Var);
    }

    @Override // defpackage.sd3
    public boolean h() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f;
    }
}
