package c1;

import c1.x;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f3316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f3317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f3318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3319f;

    public d(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f3315b = iArr;
        this.f3316c = jArr;
        this.f3317d = jArr2;
        this.f3318e = jArr3;
        int length = iArr.length;
        this.f3314a = length;
        if (length > 0) {
            this.f3319f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f3319f = 0L;
        }
    }

    public int a(long j6) {
        return s0.i(this.f3318e, j6, true, true);
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        int iA = a(j6);
        y yVar = new y(this.f3318e[iA], this.f3316c[iA]);
        if (yVar.f3381a >= j6 || iA == this.f3314a - 1) {
            return new x.a(yVar);
        }
        int i6 = iA + 1;
        return new x.a(yVar, new y(this.f3318e[i6], this.f3316c[i6]));
    }

    @Override // c1.x
    public long j() {
        return this.f3319f;
    }

    public String toString() {
        int i6 = this.f3314a;
        String string = Arrays.toString(this.f3315b);
        String string2 = Arrays.toString(this.f3316c);
        String string3 = Arrays.toString(this.f3318e);
        String string4 = Arrays.toString(this.f3317d);
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 71 + String.valueOf(string2).length() + String.valueOf(string3).length() + String.valueOf(string4).length());
        sb.append("ChunkIndex(length=");
        sb.append(i6);
        sb.append(", sizes=");
        sb.append(string);
        sb.append(", offsets=");
        sb.append(string2);
        sb.append(", timeUs=");
        sb.append(string3);
        sb.append(", durationsUs=");
        sb.append(string4);
        sb.append(")");
        return sb.toString();
    }
}
