package c1;

import c1.s;
import c1.x;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public final class r implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f3351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3352b;

    public r(s sVar, long j6) {
        this.f3351a = sVar;
        this.f3352b = j6;
    }

    private y a(long j6, long j7) {
        return new y((j6 * 1000000) / ((long) this.f3351a.f3357e), this.f3352b + j7);
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        com.google.android.exoplayer2.util.a.i(this.f3351a.f3363k);
        s sVar = this.f3351a;
        s.a aVar = sVar.f3363k;
        long[] jArr = aVar.f3365a;
        long[] jArr2 = aVar.f3366b;
        int i6 = s0.i(jArr, sVar.j(j6), true, false);
        y yVarA = a(i6 == -1 ? 0L : jArr[i6], i6 != -1 ? jArr2[i6] : 0L);
        if (yVarA.f3381a == j6 || i6 == jArr.length - 1) {
            return new x.a(yVarA);
        }
        int i7 = i6 + 1;
        return new x.a(yVarA, a(jArr[i7], jArr2[i7]));
    }

    @Override // c1.x
    public long j() {
        return this.f3351a.g();
    }
}
