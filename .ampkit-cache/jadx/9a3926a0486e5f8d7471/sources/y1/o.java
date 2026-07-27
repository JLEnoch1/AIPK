package y1;

import c1.a0;
import com.google.android.exoplayer2.s0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f14746o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s0 f14747p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f14748q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14749r;

    public o(q2.l lVar, q2.o oVar, s0 s0Var, int i6, Object obj, long j6, long j7, long j8, int i7, s0 s0Var2) {
        super(lVar, oVar, s0Var, i6, obj, j6, j7, -9223372036854775807L, -9223372036854775807L, j8);
        this.f14746o = i7;
        this.f14747p = s0Var2;
    }

    @Override // q2.d0.e
    public void a() {
        c cVarJ = j();
        cVarJ.b(0L);
        a0 a0VarE = cVarJ.e(0, this.f14746o);
        a0VarE.e(this.f14747p);
        try {
            long jB = this.f14701i.b(this.f14694b.e(this.f14748q));
            if (jB != -1) {
                jB += this.f14748q;
            }
            c1.f fVar = new c1.f(this.f14701i, this.f14748q, jB);
            for (int iB = 0; iB != -1; iB = a0VarE.b(fVar, Integer.MAX_VALUE, true)) {
                this.f14748q += (long) iB;
            }
            a0VarE.d(this.f14699g, 1, (int) this.f14748q, 0, null);
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
            this.f14749r = true;
        } catch (Throwable th) {
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
            throw th;
        }
    }

    @Override // q2.d0.e
    public void c() {
    }

    @Override // y1.m
    public boolean h() {
        return this.f14749r;
    }
}
