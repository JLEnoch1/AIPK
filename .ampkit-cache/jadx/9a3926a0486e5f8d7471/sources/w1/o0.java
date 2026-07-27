package w1;

import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import java.util.List;
import q2.l;
import w1.n0;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends w1.a implements n0.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.w0 f14349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w0.e f14350h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final l.a f14351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c1.o f14352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.v f14353m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final q2.c0 f14354n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f14355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14356p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f14357q = -9223372036854775807L;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f14358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q2.i0 f14360t;

    class a extends n {
        a(o0 o0Var, y1 y1Var) {
            super(y1Var);
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public y1.c n(int i6, y1.c cVar, long j6) {
            super.n(i6, cVar, j6);
            cVar.f4973k = true;
            return cVar;
        }
    }

    public static final class b implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l.a f14361a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c1.o f14363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.drm.v f14364d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f14367g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Object f14368h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f14362b = new w();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q2.c0 f14365e = new q2.w();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f14366f = 1048576;

        public b(l.a aVar, c1.o oVar) {
            this.f14361a = aVar;
            this.f14363c = oVar;
        }

        @Override // w1.g0
        public /* synthetic */ g0 a(List list) {
            return f0.a(this, list);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
        @Override // w1.g0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public o0 c(com.google.android.exoplayer2.w0 w0Var) {
            w0.b bVarA;
            w0.b bVarF;
            com.google.android.exoplayer2.drm.v vVarA;
            com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
            w0.e eVar = w0Var.f4830b;
            boolean z5 = eVar.f4875h == null && this.f14368h != null;
            boolean z6 = eVar.f4872e == null && this.f14367g != null;
            if (!z5 || !z6) {
                if (!z5) {
                    if (z6) {
                        bVarA = w0Var.a();
                    }
                    com.google.android.exoplayer2.w0 w0Var2 = w0Var;
                    l.a aVar = this.f14361a;
                    c1.o oVar = this.f14363c;
                    vVarA = this.f14364d;
                    if (vVarA == null) {
                    }
                    return new o0(w0Var2, aVar, oVar, vVarA, this.f14365e, this.f14366f);
                }
                bVarF = w0Var.a().f(this.f14368h);
                w0Var = bVarF.a();
                com.google.android.exoplayer2.w0 w0Var22 = w0Var;
                l.a aVar2 = this.f14361a;
                c1.o oVar2 = this.f14363c;
                vVarA = this.f14364d;
                if (vVarA == null) {
                    vVarA = this.f14362b.a(w0Var22);
                }
                return new o0(w0Var22, aVar2, oVar2, vVarA, this.f14365e, this.f14366f);
            }
            bVarA = w0Var.a().f(this.f14368h);
            bVarF = bVarA.b(this.f14367g);
            w0Var = bVarF.a();
            com.google.android.exoplayer2.w0 w0Var222 = w0Var;
            l.a aVar22 = this.f14361a;
            c1.o oVar22 = this.f14363c;
            vVarA = this.f14364d;
            if (vVarA == null) {
            }
            return new o0(w0Var222, aVar22, oVar22, vVarA, this.f14365e, this.f14366f);
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b b(com.google.android.exoplayer2.drm.v vVar) {
            this.f14364d = vVar;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b d(q2.c0 c0Var) {
            if (c0Var == null) {
                c0Var = new q2.w();
            }
            this.f14365e = c0Var;
            return this;
        }
    }

    o0(com.google.android.exoplayer2.w0 w0Var, l.a aVar, c1.o oVar, com.google.android.exoplayer2.drm.v vVar, q2.c0 c0Var, int i6) {
        this.f14350h = (w0.e) com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        this.f14349g = w0Var;
        this.f14351k = aVar;
        this.f14352l = oVar;
        this.f14353m = vVar;
        this.f14354n = c0Var;
        this.f14355o = i6;
    }

    private void D() {
        y1 u0Var = new u0(this.f14357q, this.f14358r, false, this.f14359s, null, this.f14349g);
        if (this.f14356p) {
            u0Var = new a(this, u0Var);
        }
        B(u0Var);
    }

    @Override // w1.a
    protected void A(q2.i0 i0Var) {
        this.f14360t = i0Var;
        this.f14353m.b();
        D();
    }

    @Override // w1.a
    protected void C() {
        this.f14353m.a();
    }

    @Override // w1.v
    public com.google.android.exoplayer2.w0 a() {
        return this.f14349g;
    }

    @Override // w1.v
    public void e() {
    }

    @Override // w1.v
    public void i(t tVar) {
        ((n0) tVar).c0();
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        q2.l lVarA = this.f14351k.a();
        q2.i0 i0Var = this.f14360t;
        if (i0Var != null) {
            lVarA.i(i0Var);
        }
        return new n0(this.f14350h.f4868a, lVarA, this.f14352l, this.f14353m, t(aVar), this.f14354n, v(aVar), this, bVar, this.f14350h.f4872e, this.f14355o);
    }

    @Override // w1.n0.b
    public void q(long j6, boolean z5, boolean z6) {
        if (j6 == -9223372036854775807L) {
            j6 = this.f14357q;
        }
        if (!this.f14356p && this.f14357q == j6 && this.f14358r == z5 && this.f14359s == z6) {
            return;
        }
        this.f14357q = j6;
        this.f14358r = z5;
        this.f14359s = z6;
        this.f14356p = false;
        D();
    }
}
