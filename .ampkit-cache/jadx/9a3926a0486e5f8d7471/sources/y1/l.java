package y1;

import com.google.android.exoplayer2.s0;
import q2.g0;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f14740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f.a f14741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f14743m;

    public l(q2.l lVar, q2.o oVar, s0 s0Var, int i6, Object obj, f fVar) {
        super(lVar, oVar, 2, s0Var, i6, obj, -9223372036854775807L, -9223372036854775807L);
        this.f14740j = fVar;
    }

    @Override // q2.d0.e
    public void a() {
        if (this.f14742l == 0) {
            this.f14740j.c(this.f14741k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            q2.o oVarE = this.f14694b.e(this.f14742l);
            g0 g0Var = this.f14701i;
            c1.f fVar = new c1.f(g0Var, oVarE.f13028g, g0Var.b(oVarE));
            while (!this.f14743m && this.f14740j.b(fVar)) {
                try {
                } finally {
                    this.f14742l = fVar.p() - this.f14694b.f13028g;
                }
            }
        } finally {
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
        }
    }

    @Override // q2.d0.e
    public void c() {
        this.f14743m = true;
    }

    public void g(f.a aVar) {
        this.f14741k = aVar;
    }
}
