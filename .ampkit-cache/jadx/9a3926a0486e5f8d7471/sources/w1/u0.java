package w1;

import android.net.Uri;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends y1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f14450n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.android.exoplayer2.w0 f14451o = new w0.b().c("com.google.android.exoplayer2.source.SinglePeriodTimeline").g(Uri.EMPTY).a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f14454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f14457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f14458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f14459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f14460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f14461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f14462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.exoplayer2.w0 f14463m;

    public u0(long j6, long j7, long j8, long j9, long j10, long j11, long j12, boolean z5, boolean z6, boolean z7, Object obj, com.google.android.exoplayer2.w0 w0Var) {
        this.f14452b = j6;
        this.f14453c = j7;
        this.f14454d = j8;
        this.f14455e = j9;
        this.f14456f = j10;
        this.f14457g = j11;
        this.f14458h = j12;
        this.f14459i = z5;
        this.f14460j = z6;
        this.f14461k = z7;
        this.f14462l = obj;
        this.f14463m = (com.google.android.exoplayer2.w0) com.google.android.exoplayer2.util.a.e(w0Var);
    }

    @Override // com.google.android.exoplayer2.y1
    public int b(Object obj) {
        return f14450n.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.y1
    public y1.b g(int i6, y1.b bVar, boolean z5) {
        com.google.android.exoplayer2.util.a.c(i6, 0, 1);
        return bVar.m(null, z5 ? f14450n : null, 0, this.f14455e, -this.f14457g);
    }

    @Override // com.google.android.exoplayer2.y1
    public int i() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.y1
    public Object l(int i6) {
        com.google.android.exoplayer2.util.a.c(i6, 0, 1);
        return f14450n;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[PHI: r1
      0x002a: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0013, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y1.c n(int i6, y1.c cVar, long j6) {
        long j7;
        com.google.android.exoplayer2.util.a.c(i6, 0, 1);
        long j8 = this.f14458h;
        boolean z5 = this.f14460j;
        if (!z5 || j6 == 0) {
            j7 = j8;
        } else {
            long j9 = this.f14456f;
            if (j9 != -9223372036854775807L) {
                j8 += j6;
                if (j8 > j9) {
                }
            }
            j7 = -9223372036854775807L;
        }
        return cVar.e(y1.c.f4961q, this.f14463m, this.f14462l, this.f14452b, this.f14453c, this.f14454d, this.f14459i, z5, this.f14461k, j7, this.f14456f, 0, 0, this.f14457g);
    }

    @Override // com.google.android.exoplayer2.y1
    public int o() {
        return 1;
    }

    public u0(long j6, long j7, long j8, long j9, boolean z5, boolean z6, boolean z7, Object obj, com.google.android.exoplayer2.w0 w0Var) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j6, j7, j8, j9, z5, z6, z7, obj, w0Var);
    }

    public u0(long j6, boolean z5, boolean z6, boolean z7, Object obj, com.google.android.exoplayer2.w0 w0Var) {
        this(j6, j6, 0L, 0L, z5, z6, z7, obj, w0Var);
    }
}
