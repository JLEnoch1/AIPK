package c1;

import c1.x;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f3371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3374d;

    public v(long[] jArr, long[] jArr2, long j6) {
        com.google.android.exoplayer2.util.a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z5 = length > 0;
        this.f3374d = z5;
        if (!z5 || jArr2[0] <= 0) {
            this.f3371a = jArr;
            this.f3372b = jArr2;
        } else {
            int i6 = length + 1;
            long[] jArr3 = new long[i6];
            this.f3371a = jArr3;
            long[] jArr4 = new long[i6];
            this.f3372b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f3373c = j6;
    }

    @Override // c1.x
    public boolean f() {
        return this.f3374d;
    }

    @Override // c1.x
    public x.a i(long j6) {
        if (!this.f3374d) {
            return new x.a(y.f3380c);
        }
        int i6 = s0.i(this.f3372b, j6, true, true);
        y yVar = new y(this.f3372b[i6], this.f3371a[i6]);
        if (yVar.f3381a == j6 || i6 == this.f3372b.length - 1) {
            return new x.a(yVar);
        }
        int i7 = i6 + 1;
        return new x.a(yVar, new y(this.f3372b[i7], this.f3371a[i7]));
    }

    @Override // c1.x
    public long j() {
        return this.f3373c;
    }
}
