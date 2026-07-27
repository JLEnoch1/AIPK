package w1;

import android.os.Handler;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.y1;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import w1.e0;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends w1.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f14245g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler f14246h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q2.i0 f14247k;

    private final class a implements e0, com.google.android.exoplayer2.drm.t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f14248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e0.a f14249c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private t.a f14250d;

        public a(Object obj) {
            this.f14249c = g.this.v(null);
            this.f14250d = g.this.t(null);
            this.f14248b = obj;
        }

        private boolean a(int i6, v.a aVar) {
            v.a aVarE;
            if (aVar != null) {
                aVarE = g.this.E(this.f14248b, aVar);
                if (aVarE == null) {
                    return false;
                }
            } else {
                aVarE = null;
            }
            int iG = g.this.G(this.f14248b, i6);
            e0.a aVar2 = this.f14249c;
            if (aVar2.f14237a != iG || !com.google.android.exoplayer2.util.s0.c(aVar2.f14238b, aVarE)) {
                this.f14249c = g.this.u(iG, aVarE, 0L);
            }
            t.a aVar3 = this.f14250d;
            if (aVar3.f3851a == iG && com.google.android.exoplayer2.util.s0.c(aVar3.f3852b, aVarE)) {
                return true;
            }
            this.f14250d = g.this.s(iG, aVarE);
            return true;
        }

        private s b(s sVar) {
            long jF = g.this.F(this.f14248b, sVar.f14445f);
            long jF2 = g.this.F(this.f14248b, sVar.f14446g);
            return (jF == sVar.f14445f && jF2 == sVar.f14446g) ? sVar : new s(sVar.f14440a, sVar.f14441b, sVar.f14442c, sVar.f14443d, sVar.f14444e, jF, jF2);
        }

        @Override // w1.e0
        public void I(int i6, v.a aVar, p pVar, s sVar, IOException iOException, boolean z5) {
            if (a(i6, aVar)) {
                this.f14249c.y(pVar, b(sVar), iOException, z5);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void L(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f14250d.k();
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void N(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f14250d.h();
            }
        }

        @Override // w1.e0
        public void Q(int i6, v.a aVar, p pVar, s sVar) {
            if (a(i6, aVar)) {
                this.f14249c.B(pVar, b(sVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void R(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f14250d.i();
            }
        }

        @Override // w1.e0
        public void j(int i6, v.a aVar, s sVar) {
            if (a(i6, aVar)) {
                this.f14249c.E(b(sVar));
            }
        }

        @Override // w1.e0
        public void l(int i6, v.a aVar, s sVar) {
            if (a(i6, aVar)) {
                this.f14249c.j(b(sVar));
            }
        }

        @Override // w1.e0
        public void n(int i6, v.a aVar, p pVar, s sVar) {
            if (a(i6, aVar)) {
                this.f14249c.v(pVar, b(sVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void q(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f14250d.j();
            }
        }

        @Override // w1.e0
        public void v(int i6, v.a aVar, p pVar, s sVar) {
            if (a(i6, aVar)) {
                this.f14249c.s(pVar, b(sVar));
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void x(int i6, v.a aVar, Exception exc) {
            if (a(i6, aVar)) {
                this.f14250d.l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void z(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f14250d.m();
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f14252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v.b f14253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e0 f14254c;

        public b(v vVar, v.b bVar, e0 e0Var) {
            this.f14252a = vVar;
            this.f14253b = bVar;
            this.f14254c = e0Var;
        }
    }

    protected g() {
    }

    @Override // w1.a
    protected void A(q2.i0 i0Var) {
        this.f14247k = i0Var;
        this.f14246h = com.google.android.exoplayer2.util.s0.x();
    }

    @Override // w1.a
    protected void C() {
        for (b bVar : this.f14245g.values()) {
            bVar.f14252a.c(bVar.f14253b);
            bVar.f14252a.r(bVar.f14254c);
        }
        this.f14245g.clear();
    }

    protected v.a E(Object obj, v.a aVar) {
        return aVar;
    }

    protected long F(Object obj, long j6) {
        return j6;
    }

    protected int G(Object obj, int i6) {
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public abstract void H(Object obj, v vVar, y1 y1Var);

    protected final void J(final Object obj, v vVar) {
        com.google.android.exoplayer2.util.a.a(!this.f14245g.containsKey(obj));
        v.b bVar = new v.b() { // from class: w1.f
            @Override // w1.v.b
            public final void a(v vVar2, y1 y1Var) {
                this.f14243a.H(obj, vVar2, y1Var);
            }
        };
        a aVar = new a(obj);
        this.f14245g.put(obj, new b(vVar, bVar, aVar));
        vVar.n((Handler) com.google.android.exoplayer2.util.a.e(this.f14246h), aVar);
        vVar.d((Handler) com.google.android.exoplayer2.util.a.e(this.f14246h), aVar);
        vVar.l(bVar, this.f14247k);
        if (z()) {
            return;
        }
        vVar.j(bVar);
    }

    @Override // w1.v
    public void e() {
        Iterator it = this.f14245g.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).f14252a.e();
        }
    }

    @Override // w1.a
    protected void x() {
        for (b bVar : this.f14245g.values()) {
            bVar.f14252a.j(bVar.f14253b);
        }
    }

    @Override // w1.a
    protected void y() {
        for (b bVar : this.f14245g.values()) {
            bVar.f14252a.b(bVar.f14253b);
        }
    }
}
