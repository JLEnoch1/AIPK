package i1;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f11227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f11229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f11230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f11232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f11233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f11234h;

    public r(o oVar, long[] jArr, int[] iArr, int i6, long[] jArr2, int[] iArr2, long j6) {
        com.google.android.exoplayer2.util.a.a(iArr.length == jArr2.length);
        com.google.android.exoplayer2.util.a.a(jArr.length == jArr2.length);
        com.google.android.exoplayer2.util.a.a(iArr2.length == jArr2.length);
        this.f11227a = oVar;
        this.f11229c = jArr;
        this.f11230d = iArr;
        this.f11231e = i6;
        this.f11232f = jArr2;
        this.f11233g = iArr2;
        this.f11234h = j6;
        this.f11228b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j6) {
        for (int i6 = s0.i(this.f11232f, j6, true, false); i6 >= 0; i6--) {
            if ((this.f11233g[i6] & 1) != 0) {
                return i6;
            }
        }
        return -1;
    }

    public int b(long j6) {
        for (int iE = s0.e(this.f11232f, j6, true, false); iE < this.f11232f.length; iE++) {
            if ((this.f11233g[iE] & 1) != 0) {
                return iE;
            }
        }
        return -1;
    }
}
