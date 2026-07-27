package defpackage;

import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
public final class sk1 implements sd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f26242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f26243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26244c;
    private final boolean d;

    public sk1(long[] jArr, long[] jArr2, long j) {
        mf.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.d = z;
        if (!z || jArr2[0] <= 0) {
            this.f26242a = jArr;
            this.f26243b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f26242a = jArr3;
            long[] jArr4 = new long[i];
            this.f26243b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f26244c = j;
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        if (!this.d) {
            return new sd3.a(ud3.f26768c);
        }
        int i = p54.i(this.f26243b, j, true, true);
        ud3 ud3Var = new ud3(this.f26243b[i], this.f26242a[i]);
        if (ud3Var.f26769a == j || i == this.f26243b.length - 1) {
            return new sd3.a(ud3Var);
        }
        int i2 = i + 1;
        return new sd3.a(ud3Var, new ud3(this.f26243b[i2], this.f26242a[i2]));
    }

    @Override // defpackage.sd3
    public boolean h() {
        return this.d;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f26244c;
    }
}
