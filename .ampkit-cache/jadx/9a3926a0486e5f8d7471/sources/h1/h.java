package h1;

import c1.x;
import com.google.android.exoplayer2.audio.c1;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f10830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f10831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f10832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f10833d;

    private h(long[] jArr, long[] jArr2, long j6, long j7) {
        this.f10830a = jArr;
        this.f10831b = jArr2;
        this.f10832c = j6;
        this.f10833d = j7;
    }

    public static h a(long j6, long j7, c1.a aVar, y yVar) {
        int iA;
        yVar.N(10);
        int iK = yVar.k();
        if (iK <= 0) {
            return null;
        }
        int i6 = aVar.f3475d;
        long jF0 = s0.F0(iK, ((long) (i6 >= 32000 ? 1152 : 576)) * 1000000, i6);
        int iG = yVar.G();
        int iG2 = yVar.G();
        int iG3 = yVar.G();
        yVar.N(2);
        long j8 = j7 + ((long) aVar.f3474c);
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        int i7 = 0;
        long j9 = j7;
        while (i7 < iG) {
            int i8 = iG2;
            long j10 = j8;
            jArr[i7] = (((long) i7) * jF0) / ((long) iG);
            jArr2[i7] = Math.max(j9, j10);
            if (iG3 == 1) {
                iA = yVar.A();
            } else if (iG3 == 2) {
                iA = yVar.G();
            } else if (iG3 == 3) {
                iA = yVar.D();
            } else {
                if (iG3 != 4) {
                    return null;
                }
                iA = yVar.E();
            }
            j9 += (long) (iA * i8);
            i7++;
            j8 = j10;
            iG2 = i8;
        }
        if (j6 != -1 && j6 != j9) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j6);
            sb.append(", ");
            sb.append(j9);
            n.h("VbriSeeker", sb.toString());
        }
        return new h(jArr, jArr2, jF0, j9);
    }

    @Override // h1.g
    public long b(long j6) {
        return this.f10830a[s0.i(this.f10831b, j6, true, true)];
    }

    @Override // h1.g
    public long e() {
        return this.f10833d;
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        int i6 = s0.i(this.f10830a, j6, true, true);
        c1.y yVar = new c1.y(this.f10830a[i6], this.f10831b[i6]);
        if (yVar.f3381a >= j6 || i6 == this.f10830a.length - 1) {
            return new x.a(yVar);
        }
        int i7 = i6 + 1;
        return new x.a(yVar, new c1.y(this.f10830a[i7], this.f10831b[i7]));
    }

    @Override // c1.x
    public long j() {
        return this.f10832c;
    }
}
