package y0;

import android.view.Surface;
import com.google.android.exoplayer2.audio.g;
import com.google.android.exoplayer2.audio.q;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.h1;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import com.google.common.base.h;
import com.google.common.collect.a0;
import com.google.common.collect.m0;
import com.google.common.collect.y;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import n1.f;
import o2.k;
import q2.e;
import s2.l;
import s2.u;
import w1.e0;
import w1.s;
import w1.v;
import w1.y0;

/* JADX INFO: loaded from: classes.dex */
public class a implements j1.a, f, q, u, e0, e.a, t, l, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArraySet f14644b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f14645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y1.b f14646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y1.c f14647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0225a f14648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j1 f14649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14650h;

    /* JADX INFO: renamed from: y0.a$a, reason: collision with other inner class name */
    private static final class C0225a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y1.b f14651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y f14652b = y.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a0 f14653c = a0.of();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v.a f14654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v.a f14655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v.a f14656f;

        public C0225a(y1.b bVar) {
            this.f14651a = bVar;
        }

        private void b(a0.b bVar, v.a aVar, y1 y1Var) {
            if (aVar == null) {
                return;
            }
            if (y1Var.b(aVar.f14464a) == -1 && (y1Var = (y1) this.f14653c.get(aVar)) == null) {
                return;
            }
            bVar.c(aVar, y1Var);
        }

        private static v.a c(j1 j1Var, y yVar, v.a aVar, y1.b bVar) {
            y1 y1VarI = j1Var.i();
            int iE = j1Var.e();
            Object objL = y1VarI.p() ? null : y1VarI.l(iE);
            int iC = (j1Var.a() || y1VarI.p()) ? -1 : y1VarI.f(iE, bVar).c(p.a(j1Var.k()) - bVar.k());
            for (int i6 = 0; i6 < yVar.size(); i6++) {
                v.a aVar2 = (v.a) yVar.get(i6);
                if (i(aVar2, objL, j1Var.a(), j1Var.f(), j1Var.h(), iC)) {
                    return aVar2;
                }
            }
            if (yVar.isEmpty() && aVar != null) {
                if (i(aVar, objL, j1Var.a(), j1Var.f(), j1Var.h(), iC)) {
                    return aVar;
                }
            }
            return null;
        }

        private static boolean i(v.a aVar, Object obj, boolean z5, int i6, int i7, int i8) {
            if (aVar.f14464a.equals(obj)) {
                return (z5 && aVar.f14465b == i6 && aVar.f14466c == i7) || (!z5 && aVar.f14465b == -1 && aVar.f14468e == i8);
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m(y1 y1Var) {
            a0.b bVarBuilder = a0.builder();
            if (this.f14652b.isEmpty()) {
                b(bVarBuilder, this.f14655e, y1Var);
                if (!h.a(this.f14656f, this.f14655e)) {
                    b(bVarBuilder, this.f14656f, y1Var);
                }
                if (!h.a(this.f14654d, this.f14655e) && !h.a(this.f14654d, this.f14656f)) {
                    b(bVarBuilder, this.f14654d, y1Var);
                }
            } else {
                for (int i6 = 0; i6 < this.f14652b.size(); i6++) {
                    b(bVarBuilder, (v.a) this.f14652b.get(i6), y1Var);
                }
                if (!this.f14652b.contains(this.f14654d)) {
                }
            }
            this.f14653c = bVarBuilder.a();
        }

        public v.a d() {
            return this.f14654d;
        }

        public v.a e() {
            if (this.f14652b.isEmpty()) {
                return null;
            }
            return (v.a) m0.c(this.f14652b);
        }

        public y1 f(v.a aVar) {
            return (y1) this.f14653c.get(aVar);
        }

        public v.a g() {
            return this.f14655e;
        }

        public v.a h() {
            return this.f14656f;
        }

        public void j(j1 j1Var) {
            this.f14654d = c(j1Var, this.f14652b, this.f14655e, this.f14651a);
        }

        public void k(List list, v.a aVar, j1 j1Var) {
            this.f14652b = y.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.f14655e = (v.a) list.get(0);
                this.f14656f = (v.a) com.google.android.exoplayer2.util.a.e(aVar);
            }
            if (this.f14654d == null) {
                this.f14654d = c(j1Var, this.f14652b, this.f14655e, this.f14651a);
            }
            m(j1Var.i());
        }

        public void l(j1 j1Var) {
            this.f14654d = c(j1Var, this.f14652b, this.f14655e, this.f14651a);
            m(j1Var.i());
        }
    }

    public a(c cVar) {
        this.f14645c = (c) com.google.android.exoplayer2.util.a.e(cVar);
        y1.b bVar = new y1.b();
        this.f14646d = bVar;
        this.f14647e = new y1.c();
        this.f14648f = new C0225a(bVar);
    }

    private b W() {
        return Y(this.f14648f.d());
    }

    private b Y(v.a aVar) {
        com.google.android.exoplayer2.util.a.e(this.f14649g);
        y1 y1VarF = aVar == null ? null : this.f14648f.f(aVar);
        if (aVar != null && y1VarF != null) {
            return X(y1VarF, y1VarF.h(aVar.f14464a, this.f14646d).f4957c, aVar);
        }
        int iJ = this.f14649g.j();
        y1 y1VarI = this.f14649g.i();
        if (!(iJ < y1VarI.o())) {
            y1VarI = y1.f4954a;
        }
        return X(y1VarI, iJ, null);
    }

    private b Z() {
        return Y(this.f14648f.e());
    }

    private b a0(int i6, v.a aVar) {
        com.google.android.exoplayer2.util.a.e(this.f14649g);
        if (aVar != null) {
            return this.f14648f.f(aVar) != null ? Y(aVar) : X(y1.f4954a, i6, aVar);
        }
        y1 y1VarI = this.f14649g.i();
        if (!(i6 < y1VarI.o())) {
            y1VarI = y1.f4954a;
        }
        return X(y1VarI, i6, null);
    }

    private b b0() {
        return Y(this.f14648f.g());
    }

    private b c0() {
        return Y(this.f14648f.h());
    }

    @Override // s2.u
    public final void A(com.google.android.exoplayer2.decoder.h hVar) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void B(long j6) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void C(y1 y1Var, int i6) {
        this.f14648f.l((j1) com.google.android.exoplayer2.util.a.e(this.f14649g));
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void D(s0 s0Var) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void E(int i6) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void F(boolean z5, int i6) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void G(Surface surface) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // q2.e.a
    public final void H(int i6, long j6, long j7) {
        Z();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // w1.e0
    public final void I(int i6, v.a aVar, w1.p pVar, s sVar, IOException iOException, boolean z5) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void J(com.google.android.exoplayer2.decoder.h hVar) {
        b0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void K(String str, long j6, long j7) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void L(int i6, v.a aVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.l
    public void M(int i6, int i7) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void N(int i6, v.a aVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // n1.f
    public final void O(n1.a aVar) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public /* synthetic */ void P(boolean z5) {
        i1.a(this, z5);
    }

    @Override // w1.e0
    public final void Q(int i6, v.a aVar, w1.p pVar, s sVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void R(int i6, v.a aVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void S(int i6, long j6, long j7) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void T(int i6, long j6) {
        b0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void U(long j6, int i6) {
        b0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public void V(boolean z5) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    protected b X(y1 y1Var, int i6, v.a aVar) {
        long jB;
        v.a aVar2 = y1Var.p() ? null : aVar;
        long jC = this.f14645c.c();
        boolean z5 = y1Var.equals(this.f14649g.i()) && i6 == this.f14649g.j();
        long jA = 0;
        if (aVar2 != null && aVar2.b()) {
            if (z5 && this.f14649g.f() == aVar2.f14465b && this.f14649g.h() == aVar2.f14466c) {
                jA = this.f14649g.k();
            }
        } else {
            if (z5) {
                jB = this.f14649g.b();
                return new b(jC, y1Var, i6, aVar2, jB, this.f14649g.i(), this.f14649g.j(), this.f14648f.d(), this.f14649g.k(), this.f14649g.c());
            }
            if (!y1Var.p()) {
                jA = y1Var.m(i6, this.f14647e).a();
            }
        }
        jB = jA;
        return new b(jC, y1Var, i6, aVar2, jB, this.f14649g.i(), this.f14649g.j(), this.f14648f.d(), this.f14649g.k(), this.f14649g.c());
    }

    @Override // com.google.android.exoplayer2.audio.q
    public void a(boolean z5) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void b(int i6) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void c(int i6, int i7, int i8, float f6) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void d(h1 h1Var) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    public final void d0() {
        if (this.f14650h) {
            return;
        }
        W();
        this.f14650h = true;
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public void e(int i6) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    public final void e0() {
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void f(boolean z5, int i6) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    public void f0(j1 j1Var) {
        com.google.android.exoplayer2.util.a.g(this.f14649g == null || this.f14648f.f14652b.isEmpty());
        this.f14649g = (j1) com.google.android.exoplayer2.util.a.e(j1Var);
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void g(y0 y0Var, k kVar) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    public void g0(List list, v.a aVar) {
        this.f14648f.k(list, aVar, (j1) com.google.android.exoplayer2.util.a.e(this.f14649g));
    }

    @Override // com.google.android.exoplayer2.j1.a
    public /* synthetic */ void h(boolean z5) {
        i1.d(this, z5);
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void i(int i6) {
        if (i6 == 1) {
            this.f14650h = false;
        }
        this.f14648f.j((j1) com.google.android.exoplayer2.util.a.e(this.f14649g));
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // w1.e0
    public final void j(int i6, v.a aVar, s sVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void k(com.google.android.exoplayer2.decoder.h hVar) {
        b0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // w1.e0
    public final void l(int i6, v.a aVar, s sVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    public final void m(com.google.android.exoplayer2.decoder.h hVar) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // w1.e0
    public final void n(int i6, v.a aVar, w1.p pVar, s sVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void o(String str, long j6, long j7) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public /* synthetic */ void p(y1 y1Var, Object obj, int i6) {
        i1.o(this, y1Var, obj, i6);
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void q(int i6, v.a aVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void r(com.google.android.exoplayer2.t tVar) {
        v.a aVar = tVar.mediaPeriodId;
        if (aVar != null) {
            Y(aVar);
        } else {
            W();
        }
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void s(boolean z5) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.l
    public final void t() {
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void u() {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // w1.e0
    public final void v(int i6, v.a aVar, w1.p pVar, s sVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.j1.a
    public final void w(w0 w0Var, int i6) {
        W();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void x(int i6, v.a aVar, Exception exc) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // s2.u
    public final void y(s0 s0Var) {
        c0();
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.drm.t
    public final void z(int i6, v.a aVar) {
        a0(i6, aVar);
        Iterator it = this.f14644b.iterator();
        if (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            throw null;
        }
    }
}
