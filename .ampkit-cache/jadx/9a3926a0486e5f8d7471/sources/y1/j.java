package y1;

import com.google.android.exoplayer2.s0;
import q2.g0;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public class j extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f14732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f14733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f14734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f14735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f14736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f14737t;

    public j(q2.l lVar, q2.o oVar, s0 s0Var, int i6, Object obj, long j6, long j7, long j8, long j9, long j10, int i7, long j11, f fVar) {
        super(lVar, oVar, s0Var, i6, obj, j6, j7, j8, j9, j10);
        this.f14732o = i7;
        this.f14733p = j11;
        this.f14734q = fVar;
    }

    @Override // q2.d0.e
    public final void a() {
        if (this.f14735r == 0) {
            c cVarJ = j();
            cVarJ.b(this.f14733p);
            f fVar = this.f14734q;
            f.a aVarL = l(cVarJ);
            long j6 = this.f14667k;
            long j7 = j6 == -9223372036854775807L ? -9223372036854775807L : j6 - this.f14733p;
            long j8 = this.f14668l;
            fVar.c(aVarL, j7, j8 == -9223372036854775807L ? -9223372036854775807L : j8 - this.f14733p);
        }
        try {
            q2.o oVarE = this.f14694b.e(this.f14735r);
            g0 g0Var = this.f14701i;
            c1.f fVar2 = new c1.f(g0Var, oVarE.f13028g, g0Var.b(oVarE));
            do {
                try {
                    if (this.f14736s) {
                        break;
                    }
                } finally {
                    this.f14735r = fVar2.p() - this.f14694b.f13028g;
                }
            } while (this.f14734q.b(fVar2));
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
            this.f14737t = !this.f14736s;
        } catch (Throwable th) {
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
            throw th;
        }
    }

    @Override // q2.d0.e
    public final void c() {
        this.f14736s = true;
    }

    @Override // y1.m
    public long g() {
        return this.f14744j + ((long) this.f14732o);
    }

    @Override // y1.m
    public boolean h() {
        return this.f14737t;
    }

    protected f.a l(c cVar) {
        return cVar;
    }
}
