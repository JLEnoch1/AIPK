package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.e1;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.n;
import com.google.android.exoplayer2.q0;
import com.google.android.exoplayer2.y1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import w1.t0;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class y extends n {
    private boolean A;
    private g1 B;
    private int C;
    private int D;
    private long E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o2.n f4891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n1[] f4892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2.m f4893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f4894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q0.f f4895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q0 f4896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Handler f4897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArrayList f4898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y1.b f4899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayDeque f4900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f4901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f4902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final w1.g0 f4903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y0.a f4904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Looper f4905p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final q2.e f4906q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4907r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f4908s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4909t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4910u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4911v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private s1 f4913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private w1.t0 f4914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f4915z;

    private static final class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f4916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private y1 f4917b;

        public a(Object obj, y1 y1Var) {
            this.f4916a = obj;
            this.f4917b = y1Var;
        }

        @Override // com.google.android.exoplayer2.c1
        public Object a() {
            return this.f4916a;
        }

        @Override // com.google.android.exoplayer2.c1
        public y1 b() {
            return this.f4917b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g1 f4918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArrayList f4919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o2.m f4920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f4921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f4924g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f4925h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final w0 f4926k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f4927l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f4928m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f4929n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f4930o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final boolean f4931p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f4932q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f4933r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final boolean f4934s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final boolean f4935t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f4936u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f4937v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f4938w;

        public b(g1 g1Var, g1 g1Var2, CopyOnWriteArrayList copyOnWriteArrayList, o2.m mVar, boolean z5, int i6, int i7, boolean z6, int i8, w0 w0Var, int i9, boolean z7) {
            this.f4918a = g1Var;
            this.f4919b = new CopyOnWriteArrayList(copyOnWriteArrayList);
            this.f4920c = mVar;
            this.f4921d = z5;
            this.f4922e = i6;
            this.f4923f = i7;
            this.f4924g = z6;
            this.f4925h = i8;
            this.f4926k = w0Var;
            this.f4927l = i9;
            this.f4928m = z7;
            this.f4929n = g1Var2.f3891d != g1Var.f3891d;
            t tVar = g1Var2.f3892e;
            t tVar2 = g1Var.f3892e;
            this.f4930o = (tVar == tVar2 || tVar2 == null) ? false : true;
            this.f4931p = g1Var2.f3893f != g1Var.f3893f;
            this.f4932q = !g1Var2.f3888a.equals(g1Var.f3888a);
            this.f4933r = g1Var2.f3895h != g1Var.f3895h;
            this.f4934s = g1Var2.f3897j != g1Var.f3897j;
            this.f4935t = g1Var2.f3898k != g1Var.f3898k;
            this.f4936u = n(g1Var2) != n(g1Var);
            this.f4937v = !g1Var2.f3899l.equals(g1Var.f3899l);
            this.f4938w = g1Var2.f3900m != g1Var.f3900m;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(j1.a aVar) {
            aVar.e(this.f4918a.f3898k);
        }

        private static boolean n(g1 g1Var) {
            return g1Var.f3891d == 3 && g1Var.f3897j && g1Var.f3898k == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(j1.a aVar) {
            aVar.C(this.f4918a.f3888a, this.f4923f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(j1.a aVar) {
            aVar.i(this.f4922e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(j1.a aVar) {
            aVar.V(n(this.f4918a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(j1.a aVar) {
            aVar.d(this.f4918a.f3899l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(j1.a aVar) {
            aVar.P(this.f4918a.f3900m);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(j1.a aVar) {
            aVar.w(this.f4926k, this.f4925h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(j1.a aVar) {
            aVar.r(this.f4918a.f3892e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(j1.a aVar) {
            g1 g1Var = this.f4918a;
            aVar.g(g1Var.f3894g, g1Var.f3895h.f12691c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(j1.a aVar) {
            aVar.s(this.f4918a.f3893f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(j1.a aVar) {
            g1 g1Var = this.f4918a;
            aVar.f(g1Var.f3897j, g1Var.f3891d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(j1.a aVar) {
            aVar.E(this.f4918a.f3891d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(j1.a aVar) {
            aVar.F(this.f4918a.f3897j, this.f4927l);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4932q) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.z
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f4979a.o(aVar);
                    }
                });
            }
            if (this.f4921d) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.i0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3909a.p(aVar);
                    }
                });
            }
            if (this.f4924g) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.j0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3910a.t(aVar);
                    }
                });
            }
            if (this.f4930o) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.k0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3911a.u(aVar);
                    }
                });
            }
            if (this.f4933r) {
                this.f4920c.c(this.f4918a.f3895h.f12692d);
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.l0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3927a.v(aVar);
                    }
                });
            }
            if (this.f4931p) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.m0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3946a.w(aVar);
                    }
                });
            }
            if (this.f4929n || this.f4934s) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.a0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3432a.x(aVar);
                    }
                });
            }
            if (this.f4929n) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.b0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3687a.y(aVar);
                    }
                });
            }
            if (this.f4934s) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.c0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3701a.z(aVar);
                    }
                });
            }
            if (this.f4935t) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.d0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3702a.A(aVar);
                    }
                });
            }
            if (this.f4936u) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.e0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3862a.q(aVar);
                    }
                });
            }
            if (this.f4937v) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.f0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3886a.r(aVar);
                    }
                });
            }
            if (this.f4928m) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.g0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        aVar.u();
                    }
                });
            }
            if (this.f4938w) {
                y.I(this.f4919b, new n.b() { // from class: com.google.android.exoplayer2.h0
                    @Override // com.google.android.exoplayer2.n.b
                    public final void a(j1.a aVar) {
                        this.f3904a.s(aVar);
                    }
                });
            }
        }
    }

    public y(n1[] n1VarArr, o2.m mVar, w1.g0 g0Var, v0 v0Var, q2.e eVar, y0.a aVar, boolean z5, s1 s1Var, boolean z6, com.google.android.exoplayer2.util.c cVar, Looper looper) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = com.google.android.exoplayer2.util.s0.f4805e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.12.1");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        com.google.android.exoplayer2.util.n.f("ExoPlayerImpl", sb.toString());
        com.google.android.exoplayer2.util.a.g(n1VarArr.length > 0);
        this.f4892c = (n1[]) com.google.android.exoplayer2.util.a.e(n1VarArr);
        this.f4893d = (o2.m) com.google.android.exoplayer2.util.a.e(mVar);
        this.f4903n = g0Var;
        this.f4906q = eVar;
        this.f4904o = aVar;
        this.f4902m = z5;
        this.f4913x = s1Var;
        this.f4915z = z6;
        this.f4905p = looper;
        this.f4907r = 0;
        this.f4898i = new CopyOnWriteArrayList();
        this.f4901l = new ArrayList();
        this.f4914y = new t0.a(0);
        o2.n nVar = new o2.n(new q1[n1VarArr.length], new o2.j[n1VarArr.length], null);
        this.f4891b = nVar;
        this.f4899j = new y1.b();
        this.C = -1;
        this.f4894e = new Handler(looper);
        q0.f fVar = new q0.f() { // from class: com.google.android.exoplayer2.u
            @Override // com.google.android.exoplayer2.q0.f
            public final void a(q0.e eVar2) {
                this.f4616a.K(eVar2);
            }
        };
        this.f4895f = fVar;
        this.B = g1.j(nVar);
        this.f4900k = new ArrayDeque();
        if (aVar != null) {
            aVar.f0(this);
            u(aVar);
            eVar.h(new Handler(looper), aVar);
        }
        q0 q0Var = new q0(n1VarArr, mVar, nVar, v0Var, eVar, this.f4907r, this.f4908s, aVar, s1Var, z6, looper, cVar, fVar);
        this.f4896g = q0Var;
        this.f4897h = new Handler(q0Var.y());
    }

    private int C() {
        if (this.B.f3888a.p()) {
            return this.C;
        }
        g1 g1Var = this.B;
        return g1Var.f3888a.h(g1Var.f3889b.f14464a, this.f4899j).f4957c;
    }

    private Pair E(y1 y1Var, int i6, long j6) {
        if (y1Var.p()) {
            this.C = i6;
            if (j6 == -9223372036854775807L) {
                j6 = 0;
            }
            this.E = j6;
            this.D = 0;
            return null;
        }
        if (i6 == -1 || i6 >= y1Var.o()) {
            i6 = y1Var.a(this.f4908s);
            j6 = y1Var.m(i6, this.f4050a).a();
        }
        return y1Var.j(this.f4050a, this.f4899j, i6, p.a(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public void J(q0.e eVar) {
        int i6 = this.f4909t - eVar.f4139c;
        this.f4909t = i6;
        if (eVar.f4140d) {
            this.f4910u = true;
            this.f4911v = eVar.f4141e;
        }
        if (eVar.f4142f) {
            this.f4912w = eVar.f4143g;
        }
        if (i6 == 0) {
            y1 y1Var = eVar.f4138b.f3888a;
            if (!this.B.f3888a.p() && y1Var.p()) {
                this.C = -1;
                this.E = 0L;
                this.D = 0;
            }
            if (!y1Var.p()) {
                List listD = ((l1) y1Var).D();
                com.google.android.exoplayer2.util.a.g(listD.size() == this.f4901l.size());
                for (int i7 = 0; i7 < listD.size(); i7++) {
                    ((a) this.f4901l.get(i7)).f4917b = (y1) listD.get(i7);
                }
            }
            boolean z5 = this.f4910u;
            this.f4910u = false;
            b0(eVar.f4138b, z5, this.f4911v, 1, this.f4912w, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(CopyOnWriteArrayList copyOnWriteArrayList, n.b bVar) {
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((n.a) it.next()).a(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(final q0.e eVar) {
        this.f4894e.post(new Runnable() { // from class: com.google.android.exoplayer2.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f4827a.J(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(j1.a aVar) {
        aVar.r(t.createForTimeout(new TimeoutException("Player release timed out."), 1));
    }

    private g1 N(g1 g1Var, y1 y1Var, Pair pair) {
        long j6;
        g1 g1VarB;
        com.google.android.exoplayer2.util.a.a(y1Var.p() || pair != null);
        y1 y1Var2 = g1Var.f3888a;
        g1 g1VarI = g1Var.i(y1Var);
        if (y1Var.p()) {
            v.a aVarK = g1.k();
            g1 g1VarB2 = g1VarI.c(aVarK, p.a(this.E), p.a(this.E), 0L, w1.y0.f14513d, this.f4891b).b(aVarK);
            g1VarB2.f3901n = g1VarB2.f3903p;
            return g1VarB2;
        }
        Object obj = g1VarI.f3889b.f14464a;
        boolean z5 = !obj.equals(((Pair) com.google.android.exoplayer2.util.s0.j(pair)).first);
        v.a aVar = z5 ? new v.a(pair.first) : g1VarI.f3889b;
        long jLongValue = ((Long) pair.second).longValue();
        long jA = p.a(b());
        if (!y1Var2.p()) {
            jA -= y1Var2.h(obj, this.f4899j).k();
        }
        if (z5 || jLongValue < jA) {
            com.google.android.exoplayer2.util.a.g(!aVar.b());
            j6 = jLongValue;
            g1VarB = g1VarI.c(aVar, jLongValue, jLongValue, 0L, z5 ? w1.y0.f14513d : g1VarI.f3894g, z5 ? this.f4891b : g1VarI.f3895h).b(aVar);
        } else {
            if (jLongValue == jA) {
                int iB = y1Var.b(g1VarI.f3896i.f14464a);
                if (iB != -1 && y1Var.f(iB, this.f4899j).f4957c == y1Var.h(aVar.f14464a, this.f4899j).f4957c) {
                    return g1VarI;
                }
                y1Var.h(aVar.f14464a, this.f4899j);
                long jB = aVar.b() ? this.f4899j.b(aVar.f14465b, aVar.f14466c) : this.f4899j.f4958d;
                g1 g1VarB3 = g1VarI.c(aVar, g1VarI.f3903p, g1VarI.f3903p, jB - g1VarI.f3903p, g1VarI.f3894g, g1VarI.f3895h).b(aVar);
                g1VarB3.f3901n = jB;
                return g1VarB3;
            }
            com.google.android.exoplayer2.util.a.g(!aVar.b());
            long jMax = Math.max(0L, g1VarI.f3902o - (jLongValue - jA));
            j6 = g1VarI.f3901n;
            if (g1VarI.f3896i.equals(g1VarI.f3889b)) {
                j6 = jLongValue + jMax;
            }
            g1VarB = g1VarI.c(aVar, jLongValue, jLongValue, jMax, g1VarI.f3894g, g1VarI.f3895h);
        }
        g1VarB.f3901n = j6;
        return g1VarB;
    }

    private void O(final n.b bVar) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f4898i);
        P(new Runnable() { // from class: com.google.android.exoplayer2.x
            @Override // java.lang.Runnable
            public final void run() {
                y.I(copyOnWriteArrayList, bVar);
            }
        });
    }

    private void P(Runnable runnable) {
        boolean z5 = !this.f4900k.isEmpty();
        this.f4900k.addLast(runnable);
        if (z5) {
            return;
        }
        while (!this.f4900k.isEmpty()) {
            ((Runnable) this.f4900k.peekFirst()).run();
            this.f4900k.removeFirst();
        }
    }

    private long Q(v.a aVar, long j6) {
        long jB = p.b(j6);
        this.B.f3888a.h(aVar.f14464a, this.f4899j);
        return jB + this.f4899j.j();
    }

    private void T(int i6, int i7) {
        for (int i8 = i7 - 1; i8 >= i6; i8--) {
            this.f4901l.remove(i8);
        }
        this.f4914y = this.f4914y.b(i6, i7);
        if (this.f4901l.isEmpty()) {
            this.A = false;
        }
    }

    private void Y(List list, int i6, long j6, boolean z5) {
        int iA;
        long j7;
        c0(list, true);
        int iC = C();
        long jK = k();
        this.f4909t++;
        if (!this.f4901l.isEmpty()) {
            T(0, this.f4901l.size());
        }
        List listV = v(0, list);
        y1 y1VarW = w();
        if (!y1VarW.p() && i6 >= y1VarW.o()) {
            throw new u0(y1VarW, i6, j6);
        }
        if (z5) {
            j7 = -9223372036854775807L;
            iA = y1VarW.a(this.f4908s);
        } else if (i6 == -1) {
            iA = iC;
            j7 = jK;
        } else {
            iA = i6;
            j7 = j6;
        }
        g1 g1VarN = N(this.B, y1VarW, E(y1VarW, iA, j7));
        int i7 = g1VarN.f3891d;
        if (iA != -1 && i7 != 1) {
            i7 = (y1VarW.p() || iA >= y1VarW.o()) ? 4 : 2;
        }
        g1 g1VarH = g1VarN.h(i7);
        this.f4896g.D0(listV, iA, p.a(j7), this.f4914y);
        b0(g1VarH, false, 4, 0, 1, false);
    }

    private void b0(g1 g1Var, boolean z5, int i6, int i7, int i8, boolean z6) {
        w0 w0Var;
        g1 g1Var2 = this.B;
        this.B = g1Var;
        Pair pairZ = z(g1Var, g1Var2, z5, i6, !g1Var2.f3888a.equals(g1Var.f3888a));
        boolean zBooleanValue = ((Boolean) pairZ.first).booleanValue();
        int iIntValue = ((Integer) pairZ.second).intValue();
        if (!zBooleanValue || g1Var.f3888a.p()) {
            w0Var = null;
        } else {
            w0Var = g1Var.f3888a.m(g1Var.f3888a.h(g1Var.f3889b.f14464a, this.f4899j).f4957c, this.f4050a).f4965c;
        }
        P(new b(g1Var, g1Var2, this.f4898i, this.f4893d, z5, i6, i7, zBooleanValue, iIntValue, w0Var, i8, z6));
    }

    private void c0(List list, boolean z5) {
        if (this.A && !z5 && !list.isEmpty()) {
            throw new IllegalStateException();
        }
        int size = list.size() + (z5 ? 0 : this.f4901l.size());
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (((w1.v) com.google.android.exoplayer2.util.a.e((w1.v) list.get(i6))) instanceof x1.b) {
                if (size > 1) {
                    throw new IllegalArgumentException();
                }
                this.A = true;
            }
        }
    }

    private List v(int i6, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < list.size(); i7++) {
            e1.c cVar = new e1.c((w1.v) list.get(i7), this.f4902m);
            arrayList.add(cVar);
            this.f4901l.add(i7 + i6, new a(cVar.f3882b, cVar.f3881a.O()));
        }
        this.f4914y = this.f4914y.d(i6, arrayList.size());
        return arrayList;
    }

    private y1 w() {
        return new l1(this.f4901l, this.f4914y);
    }

    private List x(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            arrayList.add(this.f4903n.c((w0) list.get(i6)));
        }
        return arrayList;
    }

    private Pair z(g1 g1Var, g1 g1Var2, boolean z5, int i6, boolean z6) {
        y1 y1Var = g1Var2.f3888a;
        y1 y1Var2 = g1Var.f3888a;
        if (y1Var2.p() && y1Var.p()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i7 = 3;
        if (y1Var2.p() != y1Var.p()) {
            return new Pair(Boolean.TRUE, 3);
        }
        Object obj = y1Var.m(y1Var.h(g1Var2.f3889b.f14464a, this.f4899j).f4957c, this.f4050a).f4963a;
        Object obj2 = y1Var2.m(y1Var2.h(g1Var.f3889b.f14464a, this.f4899j).f4957c, this.f4050a).f4963a;
        int i8 = this.f4050a.f4974l;
        if (obj.equals(obj2)) {
            return (z5 && i6 == 0 && y1Var2.b(g1Var.f3889b.f14464a) == i8) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
        }
        if (z5 && i6 == 0) {
            i7 = 1;
        } else if (z5 && i6 == 1) {
            i7 = 2;
        } else if (!z6) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i7));
    }

    public void A() {
        this.f4896g.u();
    }

    public Looper B() {
        return this.f4905p;
    }

    public long D() {
        if (!a()) {
            return l();
        }
        g1 g1Var = this.B;
        v.a aVar = g1Var.f3889b;
        g1Var.f3888a.h(aVar.f14464a, this.f4899j);
        return p.b(this.f4899j.b(aVar.f14465b, aVar.f14466c));
    }

    public boolean F() {
        return this.B.f3897j;
    }

    public int G() {
        return this.B.f3891d;
    }

    public void R() {
        g1 g1Var = this.B;
        if (g1Var.f3891d != 1) {
            return;
        }
        g1 g1VarF = g1Var.f(null);
        g1 g1VarH = g1VarF.h(g1VarF.f3888a.p() ? 4 : 2);
        this.f4909t++;
        this.f4896g.a0();
        b0(g1VarH, false, 4, 1, 1, false);
    }

    public void S() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = com.google.android.exoplayer2.util.s0.f4805e;
        String strB = r0.b();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(strB).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.12.1");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(strB);
        sb.append("]");
        com.google.android.exoplayer2.util.n.f("ExoPlayerImpl", sb.toString());
        if (!this.f4896g.c0()) {
            O(new n.b() { // from class: com.google.android.exoplayer2.v
                @Override // com.google.android.exoplayer2.n.b
                public final void a(j1.a aVar) {
                    y.M(aVar);
                }
            });
        }
        this.f4894e.removeCallbacksAndMessages(null);
        y0.a aVar = this.f4904o;
        if (aVar != null) {
            this.f4906q.b(aVar);
        }
        g1 g1VarH = this.B.h(1);
        this.B = g1VarH;
        g1 g1VarB = g1VarH.b(g1VarH.f3889b);
        this.B = g1VarB;
        g1VarB.f3901n = g1VarB.f3903p;
        this.B.f3902o = 0L;
    }

    public void U(w1.v vVar) {
        V(Collections.singletonList(vVar));
    }

    public void V(List list) {
        X(list, true);
    }

    public void W(List list, int i6, long j6) {
        Y(list, i6, j6, false);
    }

    public void X(List list, boolean z5) {
        Y(list, -1, -9223372036854775807L, z5);
    }

    public void Z(boolean z5, int i6, int i7) {
        g1 g1Var = this.B;
        if (g1Var.f3897j == z5 && g1Var.f3898k == i6) {
            return;
        }
        this.f4909t++;
        g1 g1VarE = g1Var.e(z5, i6);
        this.f4896g.G0(z5, i6);
        b0(g1VarE, false, 4, 0, i7, false);
    }

    @Override // com.google.android.exoplayer2.j1
    public boolean a() {
        return this.B.f3889b.b();
    }

    public void a0(h1 h1Var) {
        if (h1Var == null) {
            h1Var = h1.f3905d;
        }
        if (this.B.f3899l.equals(h1Var)) {
            return;
        }
        g1 g1VarG = this.B.g(h1Var);
        this.f4909t++;
        this.f4896g.I0(h1Var);
        b0(g1VarG, false, 4, 0, 1, false);
    }

    @Override // com.google.android.exoplayer2.j1
    public long b() {
        if (!a()) {
            return k();
        }
        g1 g1Var = this.B;
        g1Var.f3888a.h(g1Var.f3889b.f14464a, this.f4899j);
        g1 g1Var2 = this.B;
        return g1Var2.f3890c == -9223372036854775807L ? g1Var2.f3888a.m(j(), this.f4050a).a() : this.f4899j.j() + p.b(this.B.f3890c);
    }

    @Override // com.google.android.exoplayer2.j1
    public long c() {
        return p.b(this.B.f3902o);
    }

    @Override // com.google.android.exoplayer2.j1
    public void d(int i6, long j6) {
        y1 y1Var = this.B.f3888a;
        if (i6 < 0 || (!y1Var.p() && i6 >= y1Var.o())) {
            throw new u0(y1Var, i6, j6);
        }
        this.f4909t++;
        if (a()) {
            com.google.android.exoplayer2.util.n.h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.f4895f.a(new q0.e(this.B));
        } else {
            g1 g1VarN = N(this.B.h(G() != 1 ? 2 : 1), y1Var, E(y1Var, i6, j6));
            this.f4896g.r0(y1Var, i6, p.a(j6));
            b0(g1VarN, true, 1, 0, 1, true);
        }
    }

    @Override // com.google.android.exoplayer2.j1
    public int e() {
        if (this.B.f3888a.p()) {
            return this.D;
        }
        g1 g1Var = this.B;
        return g1Var.f3888a.b(g1Var.f3889b.f14464a);
    }

    @Override // com.google.android.exoplayer2.j1
    public int f() {
        if (a()) {
            return this.B.f3889b.f14465b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.j1
    public void g(List list, boolean z5) {
        X(x(list), z5);
    }

    @Override // com.google.android.exoplayer2.j1
    public int h() {
        if (a()) {
            return this.B.f3889b.f14466c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.j1
    public y1 i() {
        return this.B.f3888a;
    }

    @Override // com.google.android.exoplayer2.j1
    public int j() {
        int iC = C();
        if (iC == -1) {
            return 0;
        }
        return iC;
    }

    @Override // com.google.android.exoplayer2.j1
    public long k() {
        if (this.B.f3888a.p()) {
            return this.E;
        }
        if (this.B.f3889b.b()) {
            return p.b(this.B.f3903p);
        }
        g1 g1Var = this.B;
        return Q(g1Var.f3889b, g1Var.f3903p);
    }

    public void u(j1.a aVar) {
        com.google.android.exoplayer2.util.a.e(aVar);
        this.f4898i.addIfAbsent(new n.a(aVar));
    }

    public k1 y(k1.b bVar) {
        return new k1(this.f4896g, bVar, this.B.f3888a, j(), this.f4897h);
    }
}
