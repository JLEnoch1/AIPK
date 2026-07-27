package defpackage;

import android.util.Pair;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
final class jb2 implements vd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f22997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22999c;

    private jb2(long[] jArr, long[] jArr2, long j) {
        this.f22997a = jArr;
        this.f22998b = jArr2;
        this.f22999c = j == -9223372036854775807L ? p54.E0(jArr2[jArr2.length - 1]) : j;
    }

    public static jb2 a(long j, MlltFrame mlltFrame, long j2) {
        int length = mlltFrame.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (mlltFrame.f9596c + mlltFrame.e[i3]);
            j3 += (long) (mlltFrame.d + mlltFrame.f[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new jb2(jArr, jArr2, j2);
    }

    private static Pair<Long, Long> c(long j, long[] jArr, long[] jArr2) {
        int i = p54.i(jArr, j, true, true);
        long j2 = jArr[i];
        long j3 = jArr2[i];
        int i2 = i + 1;
        if (i2 == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i2] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i2] - j3))) + j3));
    }

    @Override // defpackage.vd3
    public long b(long j) {
        return p54.E0(((Long) c(j, this.f22997a, this.f22998b).second).longValue());
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        Pair<Long, Long> pairC = c(p54.i1(p54.r(j, 0L, this.f22999c)), this.f22998b, this.f22997a);
        return new sd3.a(new ud3(p54.E0(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue()));
    }

    @Override // defpackage.vd3
    public long g() {
        return -1L;
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f22999c;
    }
}
