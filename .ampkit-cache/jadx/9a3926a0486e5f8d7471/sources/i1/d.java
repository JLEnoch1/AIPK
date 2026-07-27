package i1;

import com.google.android.exoplayer2.util.s0;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f11110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f11111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f11113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f11114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f11115f;

        private b(long[] jArr, int[] iArr, int i6, long[] jArr2, int[] iArr2, long j6) {
            this.f11110a = jArr;
            this.f11111b = iArr;
            this.f11112c = i6;
            this.f11113d = jArr2;
            this.f11114e = iArr2;
            this.f11115f = j6;
        }
    }

    public static b a(int i6, long[] jArr, int[] iArr, long j6) {
        int i7 = Segment.SIZE / i6;
        int iL = 0;
        for (int i8 : iArr) {
            iL += s0.l(i8, i7);
        }
        long[] jArr2 = new long[iL];
        int[] iArr2 = new int[iL];
        long[] jArr3 = new long[iL];
        int[] iArr3 = new int[iL];
        int i9 = 0;
        int i10 = 0;
        int iMax = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int i12 = iArr[i11];
            long j7 = jArr[i11];
            while (i12 > 0) {
                int iMin = Math.min(i7, i12);
                jArr2[i10] = j7;
                int i13 = i6 * iMin;
                iArr2[i10] = i13;
                iMax = Math.max(iMax, i13);
                jArr3[i10] = ((long) i9) * j6;
                iArr3[i10] = 1;
                j7 += (long) iArr2[i10];
                i9 += iMin;
                i12 -= iMin;
                i10++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j6 * ((long) i9));
    }
}
