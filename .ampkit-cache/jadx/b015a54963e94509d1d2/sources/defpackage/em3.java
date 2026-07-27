package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.z0;

/* JADX INFO: loaded from: classes3.dex */
public final class em3 extends h2 {
    private static final Object s = new Object();
    private static final z0 t = new z0.c().d("SinglePeriodTimeline").g(Uri.EMPTY).a();
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final long l;
    private final boolean m;
    private final boolean n;
    private final boolean o;

    @Nullable
    private final Object p;

    @Nullable
    private final z0 q;

    @Nullable
    private final z0.g r;

    public em3(long j, boolean z, boolean z2, boolean z3, @Nullable Object obj, z0 z0Var) {
        this(j, j, 0L, 0L, z, z2, z3, obj, z0Var);
    }

    @Override // com.google.android.exoplayer2.h2
    public int f(Object obj) {
        return s.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.h2
    public h2.b k(int i, h2.b bVar, boolean z) {
        mf.c(i, 0, 1);
        return bVar.u(null, z ? s : null, 0, this.i, -this.k);
    }

    @Override // com.google.android.exoplayer2.h2
    public int m() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.h2
    public Object q(int i) {
        mf.c(i, 0, 1);
        return s;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.h2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h2.d s(int i, h2.d dVar, long j) {
        long j2;
        mf.c(i, 0, 1);
        long j3 = this.l;
        boolean z = this.n;
        if (!z || this.o || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.j;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 > j4) {
                }
            }
            j2 = -9223372036854775807L;
        }
        return dVar.i(h2.d.r, this.q, this.p, this.f, this.g, this.h, this.m, z, this.r, j2, this.j, 0, 0, this.k);
    }

    @Override // com.google.android.exoplayer2.h2
    public int t() {
        return 1;
    }

    public em3(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @Nullable Object obj, z0 z0Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, z0Var, z3 ? z0Var.d : null);
    }

    public em3(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, @Nullable Object obj, z0 z0Var, @Nullable z0.g gVar) {
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = j7;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = obj;
        this.q = (z0) mf.e(z0Var);
        this.r = gVar;
    }
}
