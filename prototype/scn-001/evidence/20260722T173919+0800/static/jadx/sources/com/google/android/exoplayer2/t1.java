package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.o;
import defpackage.am0;
import defpackage.gl3;
import defpackage.mf;
import defpackage.n32;
import defpackage.p54;
import defpackage.qx2;
import defpackage.rc1;
import defpackage.sv1;
import defpackage.u5;
import defpackage.xz3;
import defpackage.yy1;
import defpackage.z5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qx2 f10037a;
    private final d e;
    private final z5 h;
    private final rc1 i;
    private boolean k;

    @Nullable
    private xz3 l;
    private gl3 j = new gl3.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<com.google.android.exoplayer2.source.n, c> f10039c = new IdentityHashMap<>();
    private final Map<Object, c> d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f10038b = new ArrayList();
    private final HashMap<c, b> f = new HashMap<>();
    private final Set<c> g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f10040a;

        public a(c cVar) {
            this.f10040a = cVar;
        }

        @Nullable
        private Pair<Integer, o.b> V(int i, @Nullable o.b bVar) {
            o.b bVar2 = null;
            if (bVar != null) {
                o.b bVarN = t1.n(this.f10040a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(t1.r(this.f10040a, i)), bVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void W(Pair pair, n32 n32Var) {
            t1.this.h.s(((Integer) pair.first).intValue(), (o.b) pair.second, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void X(Pair pair) {
            t1.this.h.G(((Integer) pair.first).intValue(), (o.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y(Pair pair) {
            t1.this.h.w(((Integer) pair.first).intValue(), (o.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Z(Pair pair) {
            t1.this.h.J(((Integer) pair.first).intValue(), (o.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a0(Pair pair, int i) {
            t1.this.h.H(((Integer) pair.first).intValue(), (o.b) pair.second, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b0(Pair pair, Exception exc) {
            t1.this.h.A(((Integer) pair.first).intValue(), (o.b) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c0(Pair pair) {
            t1.this.h.I(((Integer) pair.first).intValue(), (o.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d0(Pair pair, sv1 sv1Var, n32 n32Var) {
            t1.this.h.B(((Integer) pair.first).intValue(), (o.b) pair.second, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e0(Pair pair, sv1 sv1Var, n32 n32Var) {
            t1.this.h.y(((Integer) pair.first).intValue(), (o.b) pair.second, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f0(Pair pair, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z) {
            t1.this.h.F(((Integer) pair.first).intValue(), (o.b) pair.second, sv1Var, n32Var, iOException, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(Pair pair, sv1 sv1Var, n32 n32Var) {
            t1.this.h.E(((Integer) pair.first).intValue(), (o.b) pair.second, sv1Var, n32Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h0(Pair pair, n32 n32Var) {
            t1.this.h.z(((Integer) pair.first).intValue(), (o.b) mf.e((o.b) pair.second), n32Var);
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void A(int i, @Nullable o.b bVar, final Exception exc) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.q1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9668a.b0(pairV, exc);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void B(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9510a.d0(pairV, sv1Var, n32Var);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void E(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9452a.g0(pairV, sv1Var, n32Var);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void F(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var, final IOException iOException, final boolean z) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.k1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9496a.f0(pairV, sv1Var, n32Var, iOException, z);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void G(int i, @Nullable o.b bVar) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9468a.X(pairV);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void H(int i, @Nullable o.b bVar, final int i2) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9637a.a0(pairV, i2);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void I(int i, @Nullable o.b bVar) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.p1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9664a.c0(pairV);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void J(int i, @Nullable o.b bVar) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.j1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9487a.Z(pairV);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void s(int i, @Nullable o.b bVar, final n32 n32Var) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.l1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9505a.W(pairV, n32Var);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public void w(int i, @Nullable o.b bVar) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.s1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9677a.Y(pairV);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.h
        public /* synthetic */ void x(int i, o.b bVar) {
            am0.a(this, i, bVar);
        }

        @Override // com.google.android.exoplayer2.source.p
        public void y(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.r1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9672a.e0(pairV, sv1Var, n32Var);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.p
        public void z(int i, @Nullable o.b bVar, final n32 n32Var) {
            final Pair<Integer, o.b> pairV = V(i, bVar);
            if (pairV != null) {
                t1.this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9645a.h0(pairV, n32Var);
                    }
                });
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.o f10042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o.c f10043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f10044c;

        public b(com.google.android.exoplayer2.source.o oVar, o.c cVar, a aVar) {
            this.f10042a = oVar;
            this.f10043b = cVar;
            this.f10044c = aVar;
        }
    }

    static final class c implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.m f10045a;
        public int d;
        public boolean e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<o.b> f10047c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f10046b = new Object();

        public c(com.google.android.exoplayer2.source.o oVar, boolean z) {
            this.f10045a = new com.google.android.exoplayer2.source.m(oVar, z);
        }

        @Override // com.google.android.exoplayer2.f1
        public h2 a() {
            return this.f10045a.Y();
        }

        public void b(int i) {
            this.d = i;
            this.e = false;
            this.f10047c.clear();
        }

        @Override // com.google.android.exoplayer2.f1
        public Object getUid() {
            return this.f10046b;
        }
    }

    public interface d {
        void b();
    }

    public t1(d dVar, z5 z5Var, rc1 rc1Var, qx2 qx2Var) {
        this.f10037a = qx2Var;
        this.e = dVar;
        this.h = z5Var;
        this.i = rc1Var;
    }

    private void B(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            c cVarRemove = this.f10038b.remove(i3);
            this.d.remove(cVarRemove.f10046b);
            g(i3, -cVarRemove.f10045a.Y().t());
            cVarRemove.e = true;
            if (this.k) {
                u(cVarRemove);
            }
        }
    }

    private void g(int i, int i2) {
        while (i < this.f10038b.size()) {
            this.f10038b.get(i).d += i2;
            i++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.f10042a.h(bVar.f10043b);
        }
    }

    private void k() {
        Iterator<c> it = this.g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f10047c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.g.add(cVar);
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.f10042a.g(bVar.f10043b);
        }
    }

    private static Object m(Object obj) {
        return com.google.android.exoplayer2.a.z(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static o.b n(c cVar, o.b bVar) {
        for (int i = 0; i < cVar.f10047c.size(); i++) {
            if (cVar.f10047c.get(i).d == bVar.d) {
                return bVar.c(p(cVar, bVar.f23244a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return com.google.android.exoplayer2.a.A(obj);
    }

    private static Object p(c cVar, Object obj) {
        return com.google.android.exoplayer2.a.C(cVar.f10046b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(c cVar, int i) {
        return i + cVar.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(com.google.android.exoplayer2.source.o oVar, h2 h2Var) {
        this.e.b();
    }

    private void u(c cVar) {
        if (cVar.e && cVar.f10047c.isEmpty()) {
            b bVar = (b) mf.e(this.f.remove(cVar));
            bVar.f10042a.a(bVar.f10043b);
            bVar.f10042a.d(bVar.f10044c);
            bVar.f10042a.m(bVar.f10044c);
            this.g.remove(cVar);
        }
    }

    private void x(c cVar) {
        com.google.android.exoplayer2.source.m mVar = cVar.f10045a;
        o.c cVar2 = new o.c() { // from class: com.google.android.exoplayer2.g1
            @Override // com.google.android.exoplayer2.source.o.c
            public final void a(com.google.android.exoplayer2.source.o oVar, h2 h2Var) {
                this.f9442a.t(oVar, h2Var);
            }
        };
        a aVar = new a(cVar);
        this.f.put(cVar, new b(mVar, cVar2, aVar));
        mVar.c(p54.y(), aVar);
        mVar.l(p54.y(), aVar);
        mVar.r(cVar2, this.l, this.f10037a);
    }

    public h2 A(int i, int i2, gl3 gl3Var) {
        mf.a(i >= 0 && i <= i2 && i2 <= q());
        this.j = gl3Var;
        B(i, i2);
        return i();
    }

    public h2 C(List<c> list, gl3 gl3Var) {
        B(0, this.f10038b.size());
        return f(this.f10038b.size(), list, gl3Var);
    }

    public h2 D(gl3 gl3Var) {
        int iQ = q();
        if (gl3Var.getLength() != iQ) {
            gl3Var = gl3Var.e().g(0, iQ);
        }
        this.j = gl3Var;
        return i();
    }

    public h2 f(int i, List<c> list, gl3 gl3Var) {
        if (!list.isEmpty()) {
            this.j = gl3Var;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                c cVar = list.get(i2 - i);
                if (i2 > 0) {
                    c cVar2 = this.f10038b.get(i2 - 1);
                    cVar.b(cVar2.d + cVar2.f10045a.Y().t());
                } else {
                    cVar.b(0);
                }
                g(i2, cVar.f10045a.Y().t());
                this.f10038b.add(i2, cVar);
                this.d.put(cVar.f10046b, cVar);
                if (this.k) {
                    x(cVar);
                    if (this.f10039c.isEmpty()) {
                        this.g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public com.google.android.exoplayer2.source.n h(o.b bVar, u5 u5Var, long j) {
        Object objO = o(bVar.f23244a);
        o.b bVarC = bVar.c(m(bVar.f23244a));
        c cVar = (c) mf.e(this.d.get(objO));
        l(cVar);
        cVar.f10047c.add(bVarC);
        com.google.android.exoplayer2.source.l lVarE = cVar.f10045a.e(bVarC, u5Var, j);
        this.f10039c.put(lVarE, cVar);
        k();
        return lVarE;
    }

    public h2 i() {
        if (this.f10038b.isEmpty()) {
            return h2.f9455a;
        }
        int iT = 0;
        for (int i = 0; i < this.f10038b.size(); i++) {
            c cVar = this.f10038b.get(i);
            cVar.d = iT;
            iT += cVar.f10045a.Y().t();
        }
        return new a2(this.f10038b, this.j);
    }

    public int q() {
        return this.f10038b.size();
    }

    public boolean s() {
        return this.k;
    }

    public h2 v(int i, int i2, int i3, gl3 gl3Var) {
        mf.a(i >= 0 && i <= i2 && i2 <= q() && i3 >= 0);
        this.j = gl3Var;
        if (i == i2 || i == i3) {
            return i();
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int iT = this.f10038b.get(iMin).d;
        p54.D0(this.f10038b, i, i2, i3);
        while (iMin <= iMax) {
            c cVar = this.f10038b.get(iMin);
            cVar.d = iT;
            iT += cVar.f10045a.Y().t();
            iMin++;
        }
        return i();
    }

    public void w(@Nullable xz3 xz3Var) {
        mf.g(!this.k);
        this.l = xz3Var;
        for (int i = 0; i < this.f10038b.size(); i++) {
            c cVar = this.f10038b.get(i);
            x(cVar);
            this.g.add(cVar);
        }
        this.k = true;
    }

    public void y() {
        for (b bVar : this.f.values()) {
            try {
                bVar.f10042a.a(bVar.f10043b);
            } catch (RuntimeException e) {
                yy1.d("MediaSourceList", "Failed to release child source.", e);
            }
            bVar.f10042a.d(bVar.f10044c);
            bVar.f10042a.m(bVar.f10044c);
        }
        this.f.clear();
        this.g.clear();
        this.k = false;
    }

    public void z(com.google.android.exoplayer2.source.n nVar) {
        c cVar = (c) mf.e(this.f10039c.remove(nVar));
        cVar.f10045a.f(nVar);
        cVar.f10047c.remove(((com.google.android.exoplayer2.source.l) nVar).f9842a);
        if (!this.f10039c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
