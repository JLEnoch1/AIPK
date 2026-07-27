package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class dz3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ty3 f20315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f20317c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public dz3(ty3 ty3Var, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        mf.a(iArr.length == jArr2.length);
        mf.a(jArr.length == jArr2.length);
        mf.a(iArr2.length == jArr2.length);
        this.f20315a = ty3Var;
        this.f20317c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.f20316b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j) {
        for (int i = p54.i(this.f, j, true, false); i >= 0; i--) {
            if ((this.g[i] & 1) != 0) {
                return i;
            }
        }
        return -1;
    }

    public int b(long j) {
        for (int iE = p54.e(this.f, j, true, false); iE < this.f.length; iE++) {
            if ((this.g[iE] & 1) != 0) {
                return iE;
            }
        }
        return -1;
    }
}
