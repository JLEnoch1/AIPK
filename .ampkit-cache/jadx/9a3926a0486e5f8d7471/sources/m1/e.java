package m1;

import c1.x;
import c1.y;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class e implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f12207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f12208e;

    public e(c cVar, int i6, long j6, long j7) {
        this.f12204a = cVar;
        this.f12205b = i6;
        this.f12206c = j6;
        long j8 = (j7 - j6) / ((long) cVar.f12199e);
        this.f12207d = j8;
        this.f12208e = a(j8);
    }

    private long a(long j6) {
        return s0.F0(j6 * ((long) this.f12205b), 1000000L, this.f12204a.f12197c);
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.x
    public x.a i(long j6) {
        long jS = s0.s((((long) this.f12204a.f12197c) * j6) / (((long) this.f12205b) * 1000000), 0L, this.f12207d - 1);
        long j7 = this.f12206c + (((long) this.f12204a.f12199e) * jS);
        long jA = a(jS);
        y yVar = new y(jA, j7);
        if (jA >= j6 || jS == this.f12207d - 1) {
            return new x.a(yVar);
        }
        long j8 = jS + 1;
        return new x.a(yVar, new y(a(j8), this.f12206c + (((long) this.f12204a.f12199e) * j8)));
    }

    @Override // c1.x
    public long j() {
        return this.f12208e;
    }
}
