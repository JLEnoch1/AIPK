package defpackage;

import defpackage.sd3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class tw implements sd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f26605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f26606c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public tw(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f26605b = iArr;
        this.f26606c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.f26604a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    public int a(long j) {
        return p54.i(this.e, j, true, true);
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        int iA = a(j);
        ud3 ud3Var = new ud3(this.e[iA], this.f26606c[iA]);
        if (ud3Var.f26769a >= j || iA == this.f26604a - 1) {
            return new sd3.a(ud3Var);
        }
        int i = iA + 1;
        return new sd3.a(ud3Var, new ud3(this.e[i], this.f26606c[i]));
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f26604a + ", sizes=" + Arrays.toString(this.f26605b) + ", offsets=" + Arrays.toString(this.f26606c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
