package com.google.android.exoplayer2;

import android.os.Handler;
import com.google.android.exoplayer2.drm.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import w1.e0;
import w1.t0;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f3866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0.a f3867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.a f3868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap f3869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f3870h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q2.i0 f3873k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private w1.t0 f3871i = new t0.a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap f3864b = new IdentityHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f3865c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f3863a = new ArrayList();

    private final class a implements w1.e0, com.google.android.exoplayer2.drm.t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f3874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e0.a f3875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private t.a f3876d;

        public a(c cVar) {
            this.f3875c = e1.this.f3867e;
            this.f3876d = e1.this.f3868f;
            this.f3874b = cVar;
        }

        private boolean a(int i6, v.a aVar) {
            v.a aVarN;
            if (aVar != null) {
                aVarN = e1.n(this.f3874b, aVar);
                if (aVarN == null) {
                    return false;
                }
            } else {
                aVarN = null;
            }
            int iR = e1.r(this.f3874b, i6);
            e0.a aVar2 = this.f3875c;
            if (aVar2.f14237a != iR || !com.google.android.exoplayer2.util.s0.c(aVar2.f14238b, aVarN)) {
                this.f3875c = e1.this.f3867e.F(iR, aVarN, 0L);
            }
            t.a aVar3 = this.f3876d;
            if (aVar3.f3851a == iR && com.google.android.exoplayer2.util.s0.c(aVar3.f3852b, aVarN)) {
                return true;
            }
            this.f3876d = e1.this.f3868f.t(iR, aVarN);
            return true;
        }

        @Override // w1.e0
        public void I(int i6, v.a aVar, w1.p pVar, w1.s sVar, IOException iOException, boolean z5) {
            if (a(i6, aVar)) {
                this.f3875c.y(pVar, sVar, iOException, z5);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void L(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f3876d.k();
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void N(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f3876d.h();
            }
        }

        @Override // w1.e0
        public void Q(int i6, v.a aVar, w1.p pVar, w1.s sVar) {
            if (a(i6, aVar)) {
                this.f3875c.B(pVar, sVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void R(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f3876d.i();
            }
        }

        @Override // w1.e0
        public void j(int i6, v.a aVar, w1.s sVar) {
            if (a(i6, aVar)) {
                this.f3875c.E(sVar);
            }
        }

        @Override // w1.e0
        public void l(int i6, v.a aVar, w1.s sVar) {
            if (a(i6, aVar)) {
                this.f3875c.j(sVar);
            }
        }

        @Override // w1.e0
        public void n(int i6, v.a aVar, w1.p pVar, w1.s sVar) {
            if (a(i6, aVar)) {
                this.f3875c.v(pVar, sVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void q(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f3876d.j();
            }
        }

        @Override // w1.e0
        public void v(int i6, v.a aVar, w1.p pVar, w1.s sVar) {
            if (a(i6, aVar)) {
                this.f3875c.s(pVar, sVar);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void x(int i6, v.a aVar, Exception exc) {
            if (a(i6, aVar)) {
                this.f3876d.l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.t
        public void z(int i6, v.a aVar) {
            if (a(i6, aVar)) {
                this.f3876d.m();
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w1.v f3878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v.b f3879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w1.e0 f3880c;

        public b(w1.v vVar, v.b bVar, w1.e0 e0Var) {
            this.f3878a = vVar;
            this.f3879b = bVar;
            this.f3880c = e0Var;
        }
    }

    static final class c implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w1.r f3881a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3885e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f3883c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f3882b = new Object();

        public c(w1.v vVar, boolean z5) {
            this.f3881a = new w1.r(vVar, z5);
        }

        @Override // com.google.android.exoplayer2.c1
        public Object a() {
            return this.f3882b;
        }

        @Override // com.google.android.exoplayer2.c1
        public y1 b() {
            return this.f3881a.O();
        }

        public void c(int i6) {
            this.f3884d = i6;
            this.f3885e = false;
            this.f3883c.clear();
        }
    }

    public interface d {
        void c();
    }

    public e1(d dVar, y0.a aVar, Handler handler) {
        this.f3866d = dVar;
        e0.a aVar2 = new e0.a();
        this.f3867e = aVar2;
        t.a aVar3 = new t.a();
        this.f3868f = aVar3;
        this.f3869g = new HashMap();
        this.f3870h = new HashSet();
        if (aVar != null) {
            aVar2.g(handler, aVar);
            aVar3.g(handler, aVar);
        }
    }

    private void A(int i6, int i7) {
        for (int i8 = i7 - 1; i8 >= i6; i8--) {
            c cVar = (c) this.f3863a.remove(i8);
            this.f3865c.remove(cVar.f3882b);
            g(i8, -cVar.f3881a.O().o());
            cVar.f3885e = true;
            if (this.f3872j) {
                u(cVar);
            }
        }
    }

    private void g(int i6, int i7) {
        while (i6 < this.f3863a.size()) {
            ((c) this.f3863a.get(i6)).f3884d += i7;
            i6++;
        }
    }

    private void j(c cVar) {
        b bVar = (b) this.f3869g.get(cVar);
        if (bVar != null) {
            bVar.f3878a.j(bVar.f3879b);
        }
    }

    private void k() {
        Iterator it = this.f3870h.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f3883c.isEmpty()) {
                j(cVar);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f3870h.add(cVar);
        b bVar = (b) this.f3869g.get(cVar);
        if (bVar != null) {
            bVar.f3878a.b(bVar.f3879b);
        }
    }

    private static Object m(Object obj) {
        return com.google.android.exoplayer2.a.u(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v.a n(c cVar, v.a aVar) {
        for (int i6 = 0; i6 < cVar.f3883c.size(); i6++) {
            if (((v.a) cVar.f3883c.get(i6)).f14467d == aVar.f14467d) {
                return aVar.a(p(cVar, aVar.f14464a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return com.google.android.exoplayer2.a.v(obj);
    }

    private static Object p(c cVar, Object obj) {
        return com.google.android.exoplayer2.a.x(cVar.f3882b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(c cVar, int i6) {
        return i6 + cVar.f3884d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(w1.v vVar, y1 y1Var) {
        this.f3866d.c();
    }

    private void u(c cVar) {
        if (cVar.f3885e && cVar.f3883c.isEmpty()) {
            b bVar = (b) com.google.android.exoplayer2.util.a.e((b) this.f3869g.remove(cVar));
            bVar.f3878a.c(bVar.f3879b);
            bVar.f3878a.r(bVar.f3880c);
            this.f3870h.remove(cVar);
        }
    }

    private void w(c cVar) {
        w1.r rVar = cVar.f3881a;
        v.b bVar = new v.b() { // from class: com.google.android.exoplayer2.d1
            @Override // w1.v.b
            public final void a(w1.v vVar, y1 y1Var) {
                this.f3703a.t(vVar, y1Var);
            }
        };
        a aVar = new a(cVar);
        this.f3869g.put(cVar, new b(rVar, bVar, aVar));
        rVar.n(com.google.android.exoplayer2.util.s0.z(), aVar);
        rVar.d(com.google.android.exoplayer2.util.s0.z(), aVar);
        rVar.l(bVar, this.f3873k);
    }

    public y1 B(List list, w1.t0 t0Var) {
        A(0, this.f3863a.size());
        return f(this.f3863a.size(), list, t0Var);
    }

    public y1 C(w1.t0 t0Var) {
        int iQ = q();
        if (t0Var.a() != iQ) {
            t0Var = t0Var.h().d(0, iQ);
        }
        this.f3871i = t0Var;
        return i();
    }

    public y1 f(int i6, List list, w1.t0 t0Var) {
        int iO;
        if (!list.isEmpty()) {
            this.f3871i = t0Var;
            for (int i7 = i6; i7 < list.size() + i6; i7++) {
                c cVar = (c) list.get(i7 - i6);
                if (i7 > 0) {
                    c cVar2 = (c) this.f3863a.get(i7 - 1);
                    iO = cVar2.f3884d + cVar2.f3881a.O().o();
                } else {
                    iO = 0;
                }
                cVar.c(iO);
                g(i7, cVar.f3881a.O().o());
                this.f3863a.add(i7, cVar);
                this.f3865c.put(cVar.f3882b, cVar);
                if (this.f3872j) {
                    w(cVar);
                    if (this.f3864b.isEmpty()) {
                        this.f3870h.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public w1.t h(v.a aVar, q2.b bVar, long j6) {
        Object objO = o(aVar.f14464a);
        v.a aVarA = aVar.a(m(aVar.f14464a));
        c cVar = (c) com.google.android.exoplayer2.util.a.e((c) this.f3865c.get(objO));
        l(cVar);
        cVar.f3883c.add(aVarA);
        w1.q qVarO = cVar.f3881a.o(aVarA, bVar, j6);
        this.f3864b.put(qVarO, cVar);
        k();
        return qVarO;
    }

    public y1 i() {
        if (this.f3863a.isEmpty()) {
            return y1.f4954a;
        }
        int iO = 0;
        for (int i6 = 0; i6 < this.f3863a.size(); i6++) {
            c cVar = (c) this.f3863a.get(i6);
            cVar.f3884d = iO;
            iO += cVar.f3881a.O().o();
        }
        return new l1(this.f3863a, this.f3871i);
    }

    public int q() {
        return this.f3863a.size();
    }

    public boolean s() {
        return this.f3872j;
    }

    public void v(q2.i0 i0Var) {
        com.google.android.exoplayer2.util.a.g(!this.f3872j);
        this.f3873k = i0Var;
        for (int i6 = 0; i6 < this.f3863a.size(); i6++) {
            c cVar = (c) this.f3863a.get(i6);
            w(cVar);
            this.f3870h.add(cVar);
        }
        this.f3872j = true;
    }

    public void x() {
        for (b bVar : this.f3869g.values()) {
            try {
                bVar.f3878a.c(bVar.f3879b);
            } catch (RuntimeException e6) {
                com.google.android.exoplayer2.util.n.d("MediaSourceList", "Failed to release child source.", e6);
            }
            bVar.f3878a.r(bVar.f3880c);
        }
        this.f3869g.clear();
        this.f3870h.clear();
        this.f3872j = false;
    }

    public void y(w1.t tVar) {
        c cVar = (c) com.google.android.exoplayer2.util.a.e((c) this.f3864b.remove(tVar));
        cVar.f3881a.i(tVar);
        cVar.f3883c.remove(((w1.q) tVar).f14390b);
        if (!this.f3864b.isEmpty()) {
            k();
        }
        u(cVar);
    }

    public y1 z(int i6, int i7, w1.t0 t0Var) {
        com.google.android.exoplayer2.util.a.a(i6 >= 0 && i6 <= i7 && i7 <= q());
        this.f3871i = t0Var;
        A(i6, i7);
        return i();
    }
}
