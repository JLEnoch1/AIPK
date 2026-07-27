package h1;

import android.util.Pair;
import c1.x;
import c1.y;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.util.s0;
import s1.k;

/* JADX INFO: loaded from: classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f10805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f10806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10807c;

    private c(long[] jArr, long[] jArr2, long j6) {
        this.f10805a = jArr;
        this.f10806b = jArr2;
        this.f10807c = j6 == -9223372036854775807L ? p.a(jArr2[jArr2.length - 1]) : j6;
    }

    public static c a(long j6, k kVar, long j7) {
        int length = kVar.f13426e.length;
        int i6 = length + 1;
        long[] jArr = new long[i6];
        long[] jArr2 = new long[i6];
        jArr[0] = j6;
        long j8 = 0;
        jArr2[0] = 0;
        for (int i7 = 1; i7 <= length; i7++) {
            int i8 = i7 - 1;
            j6 += (long) (kVar.f13424c + kVar.f13426e[i8]);
            j8 += (long) (kVar.f13425d + kVar.f13427f[i8]);
            jArr[i7] = j6;
            jArr2[i7] = j8;
        }
        return new c(jArr, jArr2, j7);
    }

    private static Pair c(long j6, long[] jArr, long[] jArr2) {
        Long lValueOf;
        Long lValueOf2;
        int i6 = s0.i(jArr, j6, true, true);
        long j7 = jArr[i6];
        long j8 = jArr2[i6];
        int i7 = i6 + 1;
        if (i7 == jArr.length) {
            lValueOf = Long.valueOf(j7);
            lValueOf2 = Long.valueOf(j8);
        } else {
            long j9 = jArr[i7];
            long j10 = jArr2[i7];
            double d6 = j9 == j7 ? 0.0d : (j6 - j7) / (j9 - j7);
            lValueOf = Long.valueOf(j6);
            lValueOf2 = Long.valueOf(((long) (d6 * (j10 - j8))) + j8);
        }
        return Pair.create(lValueOf, lValueOf2);
    }

    @Override // h1.g
    public long b(long j6) {
        return p.a(((Long) c(j6, this.f10805a, this.f10806b).second).longValue());
    }

    @Override // h1.g
    public long e() {
        return -1L;
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        Pair pairC = c(p.b(s0.s(j6, 0L, this.f10807c)), this.f10806b, this.f10805a);
        return new x.a(new y(p.a(((Long) pairC.first).longValue()), ((Long) pairC.second).longValue()));
    }

    @Override // c1.x
    public long j() {
        return this.f10807c;
    }
}
