package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.e1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.y1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o2.m;
import okhttp3.internal.ws.WebSocketProtocol;
import w1.t;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class q0 implements Handler.Callback, t.a, m.a, e1.d, r.a, k1.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private int D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private int I;
    private h J;
    private long K;
    private int L;
    private boolean M;
    private long N;
    private boolean O = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1[] f4104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1[] f4105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o2.m f4106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o2.n f4107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v0 f4108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q2.e f4109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.l f4110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HandlerThread f4111h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Looper f4112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y1.c f4113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y1.b f4114m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f4115n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f4116o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final r f4117p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayList f4118q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f4119r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f4120s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final b1 f4121t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final e1 f4122u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private s1 f4123v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private g1 f4124w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private e f4125x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f4126y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f4127z;

    class a implements n1.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.n1.a
        public void a() {
            q0.this.f4110g.b(2);
        }

        @Override // com.google.android.exoplayer2.n1.a
        public void b(long j6) {
            if (j6 >= 2000) {
                q0.this.G = true;
            }
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w1.t0 f4130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f4132d;

        private b(List list, w1.t0 t0Var, int i6, long j6) {
            this.f4129a = list;
            this.f4130b = t0Var;
            this.f4131c = i6;
            this.f4132d = j6;
        }

        /* synthetic */ b(List list, w1.t0 t0Var, int i6, long j6, a aVar) {
            this(list, t0Var, i6, j6);
        }
    }

    private static class c {
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k1 f4133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f4135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f4136d;

        public d(k1 k1Var) {
            this.f4133a = k1Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f4136d;
            if ((obj == null) != (dVar.f4136d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i6 = this.f4134b - dVar.f4134b;
            return i6 != 0 ? i6 : com.google.android.exoplayer2.util.s0.p(this.f4135c, dVar.f4135c);
        }

        public void b(int i6, long j6, Object obj) {
            this.f4134b = i6;
            this.f4135c = j6;
            this.f4136d = obj;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g1 f4138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4139c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4140d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4143g;

        public e(g1 g1Var) {
            this.f4138b = g1Var;
        }

        public void b(int i6) {
            this.f4137a |= i6 > 0;
            this.f4139c += i6;
        }

        public void c(int i6) {
            this.f4137a = true;
            this.f4142f = true;
            this.f4143g = i6;
        }

        public void d(g1 g1Var) {
            this.f4137a |= this.f4138b != g1Var;
            this.f4138b = g1Var;
        }

        public void e(int i6) {
            if (this.f4140d && this.f4141e != 4) {
                com.google.android.exoplayer2.util.a.a(i6 == 4);
                return;
            }
            this.f4137a = true;
            this.f4140d = true;
            this.f4141e = i6;
        }
    }

    public interface f {
        void a(e eVar);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v.a f4144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f4148e;

        public g(v.a aVar, long j6, long j7, boolean z5, boolean z6) {
            this.f4144a = aVar;
            this.f4145b = j6;
            this.f4146c = j7;
            this.f4147d = z5;
            this.f4148e = z6;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y1 f4149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4151c;

        public h(y1 y1Var, int i6, long j6) {
            this.f4149a = y1Var;
            this.f4150b = i6;
            this.f4151c = j6;
        }
    }

    public q0(n1[] n1VarArr, o2.m mVar, o2.n nVar, v0 v0Var, q2.e eVar, int i6, boolean z5, y0.a aVar, s1 s1Var, boolean z6, Looper looper, com.google.android.exoplayer2.util.c cVar, f fVar) {
        this.f4120s = fVar;
        this.f4104a = n1VarArr;
        this.f4106c = mVar;
        this.f4107d = nVar;
        this.f4108e = v0Var;
        this.f4109f = eVar;
        this.D = i6;
        this.E = z5;
        this.f4123v = s1Var;
        this.f4127z = z6;
        this.f4119r = cVar;
        this.f4115n = v0Var.j();
        this.f4116o = v0Var.d();
        g1 g1VarJ = g1.j(nVar);
        this.f4124w = g1VarJ;
        this.f4125x = new e(g1VarJ);
        this.f4105b = new p1[n1VarArr.length];
        for (int i7 = 0; i7 < n1VarArr.length; i7++) {
            n1VarArr[i7].j(i7);
            this.f4105b[i7] = n1VarArr[i7].y();
        }
        this.f4117p = new r(this, cVar);
        this.f4118q = new ArrayList();
        this.f4113l = new y1.c();
        this.f4114m = new y1.b();
        mVar.b(this, eVar);
        this.M = true;
        Handler handler = new Handler(looper);
        this.f4121t = new b1(aVar, handler);
        this.f4122u = new e1(this, aVar, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f4111h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f4112k = looper2;
        this.f4110g = cVar.b(looper2, this);
    }

    private long A(long j6) {
        y0 y0VarJ = this.f4121t.j();
        if (y0VarJ == null) {
            return 0L;
        }
        return Math.max(0L, j6 - y0VarJ.y(this.K));
    }

    private void A0() {
        for (n1 n1Var : this.f4104a) {
            if (n1Var.q() != null) {
                n1Var.s();
            }
        }
    }

    private void B(w1.t tVar) {
        if (this.f4121t.u(tVar)) {
            this.f4121t.x(this.K);
            O();
        }
    }

    private void B0(boolean z5, AtomicBoolean atomicBoolean) {
        if (this.F != z5) {
            this.F = z5;
            if (!z5) {
                for (n1 n1Var : this.f4104a) {
                    if (!J(n1Var)) {
                        n1Var.c();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void C(boolean z5) {
        y0 y0VarJ = this.f4121t.j();
        v.a aVar = y0VarJ == null ? this.f4124w.f3889b : y0VarJ.f4944f.f4980a;
        boolean z6 = !this.f4124w.f3896i.equals(aVar);
        if (z6) {
            this.f4124w = this.f4124w.b(aVar);
        }
        g1 g1Var = this.f4124w;
        g1Var.f3901n = y0VarJ == null ? g1Var.f3903p : y0VarJ.i();
        this.f4124w.f3902o = z();
        if ((z6 || z5) && y0VarJ != null && y0VarJ.f4942d) {
            Y0(y0VarJ.n(), y0VarJ.o());
        }
    }

    private void C0(b bVar) throws Throwable {
        this.f4125x.b(1);
        if (bVar.f4131c != -1) {
            this.J = new h(new l1(bVar.f4129a, bVar.f4130b), bVar.f4131c, bVar.f4132d);
        }
        D(this.f4122u.B(bVar.f4129a, bVar.f4130b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.exoplayer2.y1$b] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.android.exoplayer2.y1] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.google.android.exoplayer2.q0] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.exoplayer2.g1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void D(y1 y1Var) throws Throwable {
        y1 y1Var2;
        long jU0;
        g1 g1Var = this.f4124w;
        h hVar = this.J;
        b1 b1Var = this.f4121t;
        int i6 = this.D;
        boolean z5 = this.E;
        y1.c cVar = this.f4113l;
        ?? r15 = this.f4114m;
        g gVarN0 = n0(y1Var, g1Var, hVar, b1Var, i6, z5, cVar, r15);
        v.a aVar = gVarN0.f4144a;
        long j6 = gVarN0.f4146c;
        boolean z6 = gVarN0.f4147d;
        long j7 = gVarN0.f4145b;
        boolean z7 = (this.f4124w.f3889b.equals(aVar) && j7 == this.f4124w.f3903p) ? false : true;
        try {
            if (gVarN0.f4148e) {
                if (this.f4124w.f3891d != 1) {
                    O0(4);
                }
                h0(false, false, false, true);
            }
            try {
                if (z7) {
                    y1Var2 = y1Var;
                    if (!y1Var.p()) {
                        for (y0 y0VarO = this.f4121t.o(); y0VarO != null; y0VarO = y0VarO.j()) {
                            if (y0VarO.f4944f.f4980a.equals(aVar)) {
                                y0VarO.f4944f = this.f4121t.q(y1Var2, y0VarO.f4944f);
                            }
                        }
                        jU0 = u0(aVar, j7, z6);
                    }
                    if (!z7 || j6 != this.f4124w.f3890c) {
                        this.f4124w = G(aVar, jU0, j6);
                    }
                    i0();
                    m0(y1Var2, this.f4124w.f3888a);
                    this.f4124w = this.f4124w.i(y1Var2);
                    if (!y1Var.p()) {
                        this.J = null;
                    }
                    C(false);
                }
                y1Var2 = y1Var;
                if (!this.f4121t.E(y1Var, this.K, w())) {
                    s0(false);
                }
                jU0 = j7;
                if (!z7) {
                    this.f4124w = G(aVar, jU0, j6);
                }
                i0();
                m0(y1Var2, this.f4124w.f3888a);
                this.f4124w = this.f4124w.i(y1Var2);
                if (!y1Var.p()) {
                }
                C(false);
            } catch (Throwable th) {
                th = th;
                if (z7 || j6 != this.f4124w.f3890c) {
                    this.f4124w = G(aVar, j7, j6);
                }
                i0();
                m0(r15, this.f4124w.f3888a);
                this.f4124w = this.f4124w.i(r15);
                if (!y1Var.p()) {
                    this.J = null;
                }
                C(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r15 = y1Var;
        }
    }

    private void E(w1.t tVar) throws t {
        if (this.f4121t.u(tVar)) {
            y0 y0VarJ = this.f4121t.j();
            y0VarJ.p(this.f4117p.b().f3906a, this.f4124w.f3888a);
            Y0(y0VarJ.n(), y0VarJ.o());
            if (y0VarJ == this.f4121t.o()) {
                j0(y0VarJ.f4944f.f4981b);
                r();
                g1 g1Var = this.f4124w;
                this.f4124w = G(g1Var.f3889b, y0VarJ.f4944f.f4981b, g1Var.f3890c);
            }
            O();
        }
    }

    private void E0(boolean z5) {
        if (z5 == this.H) {
            return;
        }
        this.H = z5;
        g1 g1Var = this.f4124w;
        int i6 = g1Var.f3891d;
        if (z5 || i6 == 4 || i6 == 1) {
            this.f4124w = g1Var.d(z5);
        } else {
            this.f4110g.b(2);
        }
    }

    private void F(h1 h1Var, boolean z5) {
        this.f4125x.b(z5 ? 1 : 0);
        this.f4124w = this.f4124w.g(h1Var);
        b1(h1Var.f3906a);
        for (n1 n1Var : this.f4104a) {
            if (n1Var != null) {
                n1Var.r(h1Var.f3906a);
            }
        }
    }

    private void F0(boolean z5) throws t {
        this.f4127z = z5;
        i0();
        if (!this.A || this.f4121t.p() == this.f4121t.o()) {
            return;
        }
        s0(true);
        C(false);
    }

    private g1 G(v.a aVar, long j6, long j7) {
        w1.y0 y0Var;
        o2.n nVar;
        this.M = (!this.M && j6 == this.f4124w.f3903p && aVar.equals(this.f4124w.f3889b)) ? false : true;
        i0();
        g1 g1Var = this.f4124w;
        w1.y0 y0VarN = g1Var.f3894g;
        o2.n nVarO = g1Var.f3895h;
        if (!this.f4122u.s()) {
            if (!aVar.equals(this.f4124w.f3889b)) {
                y0Var = w1.y0.f14513d;
                nVar = this.f4107d;
            }
            return this.f4124w.c(aVar, j6, j7, z(), y0Var, nVar);
        }
        y0 y0VarO = this.f4121t.o();
        y0VarN = y0VarO == null ? w1.y0.f14513d : y0VarO.n();
        nVarO = y0VarO == null ? this.f4107d : y0VarO.o();
        nVar = nVarO;
        y0Var = y0VarN;
        return this.f4124w.c(aVar, j6, j7, z(), y0Var, nVar);
    }

    private boolean H() {
        y0 y0VarP = this.f4121t.p();
        if (!y0VarP.f4942d) {
            return false;
        }
        int i6 = 0;
        while (true) {
            n1[] n1VarArr = this.f4104a;
            if (i6 >= n1VarArr.length) {
                return true;
            }
            n1 n1Var = n1VarArr[i6];
            w1.r0 r0Var = y0VarP.f4941c[i6];
            if (n1Var.q() != r0Var || (r0Var != null && !n1Var.l())) {
                break;
            }
            i6++;
        }
        return false;
    }

    private void H0(boolean z5, int i6, boolean z6, int i7) {
        this.f4125x.b(z6 ? 1 : 0);
        this.f4125x.c(i7);
        this.f4124w = this.f4124w.e(z5, i6);
        this.B = false;
        if (!R0()) {
            W0();
            a1();
            return;
        }
        int i8 = this.f4124w.f3891d;
        if (i8 == 3) {
            U0();
        } else if (i8 != 2) {
            return;
        }
        this.f4110g.b(2);
    }

    private boolean I() {
        y0 y0VarJ = this.f4121t.j();
        return (y0VarJ == null || y0VarJ.k() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean J(n1 n1Var) {
        return n1Var.getState() != 0;
    }

    private void J0(h1 h1Var) {
        this.f4117p.h(h1Var);
        z0(this.f4117p.b(), true);
    }

    private boolean K() {
        y0 y0VarO = this.f4121t.o();
        long j6 = y0VarO.f4944f.f4984e;
        return y0VarO.f4942d && (j6 == -9223372036854775807L || this.f4124w.f3903p < j6 || !R0());
    }

    private void K0(int i6) throws t {
        this.D = i6;
        if (!this.f4121t.F(this.f4124w.f3888a, i6)) {
            s0(true);
        }
        C(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean L() {
        return Boolean.valueOf(this.f4126y);
    }

    private void L0(s1 s1Var) {
        this.f4123v = s1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean M() {
        return Boolean.valueOf(this.f4126y);
    }

    private void M0(boolean z5) throws t {
        this.E = z5;
        if (!this.f4121t.G(this.f4124w.f3888a, z5)) {
            s0(true);
        }
        C(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(k1 k1Var) {
        try {
            n(k1Var);
        } catch (t e6) {
            com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e6);
            throw new RuntimeException(e6);
        }
    }

    private void N0(w1.t0 t0Var) throws Throwable {
        this.f4125x.b(1);
        D(this.f4122u.C(t0Var));
    }

    private void O() {
        boolean zQ0 = Q0();
        this.C = zQ0;
        if (zQ0) {
            this.f4121t.j().d(this.K);
        }
        X0();
    }

    private void O0(int i6) {
        g1 g1Var = this.f4124w;
        if (g1Var.f3891d != i6) {
            this.f4124w = g1Var.h(i6);
        }
    }

    private void P() {
        this.f4125x.d(this.f4124w);
        if (this.f4125x.f4137a) {
            this.f4120s.a(this.f4125x);
            this.f4125x = new e(this.f4124w);
        }
    }

    private boolean P0() {
        y0 y0VarO;
        y0 y0VarJ;
        return R0() && !this.A && (y0VarO = this.f4121t.o()) != null && (y0VarJ = y0VarO.j()) != null && this.K >= y0VarJ.m() && y0VarJ.f4945g;
    }

    private void Q(long j6, long j7) {
        if (this.H && this.G) {
            return;
        }
        q0(j6, j7);
    }

    private boolean Q0() {
        if (!I()) {
            return false;
        }
        y0 y0VarJ = this.f4121t.j();
        return this.f4108e.f(y0VarJ == this.f4121t.o() ? y0VarJ.y(this.K) : y0VarJ.y(this.K) - y0VarJ.f4944f.f4981b, A(y0VarJ.k()), this.f4117p.b().f3906a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r1 > 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        r3 = (com.google.android.exoplayer2.q0.d) r7.f4118q.get(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (r3 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r4 = r3.f4134b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r4 > r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r4 != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r3.f4135c <= r8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r1 <= 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r1 >= r7.f4118q.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        r3 = (com.google.android.exoplayer2.q0.d) r7.f4118q.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r3 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r3.f4136d == null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        r4 = r3.f4134b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r4 < r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r4 != r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
    
        if (r3.f4135c > r8) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (r1 >= r7.f4118q.size()) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r3 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008b, code lost:
    
        if (r3.f4136d == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008f, code lost:
    
        if (r3.f4134b != r0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0091, code lost:
    
        r4 = r3.f4135c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        if (r4 <= r8) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r4 > r10) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        x0(r3.f4133a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        if (r3.f4133a.b() != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ae, code lost:
    
        if (r3.f4133a.j() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b1, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b4, code lost:
    
        r7.f4118q.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
    
        if (r1 >= r7.f4118q.size()) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c1, code lost:
    
        r3 = (com.google.android.exoplayer2.q0.d) r7.f4118q.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ca, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cc, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d3, code lost:
    
        if (r3.f4133a.b() != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00dd, code lost:
    
        r7.f4118q.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e2, code lost:
    
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        r7.L = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x006a, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0055 -> B:12:0x0039). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0084 -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void R(long j6, long j7) {
        if (this.f4118q.isEmpty() || this.f4124w.f3889b.b()) {
            return;
        }
        if (this.M) {
            j6--;
            this.M = false;
        }
        g1 g1Var = this.f4124w;
        int iB = g1Var.f3888a.b(g1Var.f3889b.f14464a);
        int iMin = Math.min(this.L, this.f4118q.size());
    }

    private boolean R0() {
        g1 g1Var = this.f4124w;
        return g1Var.f3897j && g1Var.f3898k == 0;
    }

    private void S() {
        z0 z0VarN;
        this.f4121t.x(this.K);
        if (this.f4121t.C() && (z0VarN = this.f4121t.n(this.K, this.f4124w)) != null) {
            y0 y0VarG = this.f4121t.g(this.f4105b, this.f4106c, this.f4108e.g(), this.f4122u, z0VarN, this.f4107d);
            y0VarG.f4939a.o(this, z0VarN.f4981b);
            if (this.f4121t.o() == y0VarG) {
                j0(y0VarG.m());
            }
            C(false);
        }
        if (!this.C) {
            O();
        } else {
            this.C = I();
            X0();
        }
    }

    private boolean S0(boolean z5) {
        if (this.I == 0) {
            return K();
        }
        if (!z5) {
            return false;
        }
        if (!this.f4124w.f3893f) {
            return true;
        }
        y0 y0VarJ = this.f4121t.j();
        return (y0VarJ.q() && y0VarJ.f4944f.f4987h) || this.f4108e.c(z(), this.f4117p.b().f3906a, this.B);
    }

    private void T() {
        boolean z5 = false;
        while (P0()) {
            if (z5) {
                P();
            }
            y0 y0VarO = this.f4121t.o();
            z0 z0Var = this.f4121t.b().f4944f;
            this.f4124w = G(z0Var.f4980a, z0Var.f4981b, z0Var.f4982c);
            this.f4125x.e(y0VarO.f4944f.f4985f ? 0 : 3);
            i0();
            a1();
            z5 = true;
        }
    }

    private static boolean T0(g1 g1Var, y1.b bVar, y1.c cVar) {
        v.a aVar = g1Var.f3889b;
        y1 y1Var = g1Var.f3888a;
        return aVar.b() || y1Var.p() || y1Var.m(y1Var.h(aVar.f14464a, bVar).f4957c, cVar).f4973k;
    }

    private void U() {
        y0 y0VarP = this.f4121t.p();
        if (y0VarP == null) {
            return;
        }
        int i6 = 0;
        if (y0VarP.j() != null && !this.A) {
            if (H()) {
                if (y0VarP.j().f4942d || this.K >= y0VarP.j().m()) {
                    o2.n nVarO = y0VarP.o();
                    y0 y0VarC = this.f4121t.c();
                    o2.n nVarO2 = y0VarC.o();
                    if (y0VarC.f4942d && y0VarC.f4939a.l() != -9223372036854775807L) {
                        A0();
                        return;
                    }
                    for (int i7 = 0; i7 < this.f4104a.length; i7++) {
                        boolean zC = nVarO.c(i7);
                        boolean zC2 = nVarO2.c(i7);
                        if (zC && !this.f4104a[i7].w()) {
                            boolean z5 = this.f4105b[i7].i() == 6;
                            q1 q1Var = nVarO.f12690b[i7];
                            q1 q1Var2 = nVarO2.f12690b[i7];
                            if (!zC2 || !q1Var2.equals(q1Var) || z5) {
                                this.f4104a[i7].s();
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!y0VarP.f4944f.f4987h && !this.A) {
            return;
        }
        while (true) {
            n1[] n1VarArr = this.f4104a;
            if (i6 >= n1VarArr.length) {
                return;
            }
            n1 n1Var = n1VarArr[i6];
            w1.r0 r0Var = y0VarP.f4941c[i6];
            if (r0Var != null && n1Var.q() == r0Var && n1Var.l()) {
                n1Var.s();
            }
            i6++;
        }
    }

    private void U0() {
        this.B = false;
        this.f4117p.f();
        for (n1 n1Var : this.f4104a) {
            if (J(n1Var)) {
                n1Var.start();
            }
        }
    }

    private void V() throws t {
        y0 y0VarP = this.f4121t.p();
        if (y0VarP == null || this.f4121t.o() == y0VarP || y0VarP.f4945g || !f0()) {
            return;
        }
        r();
    }

    private void V0(boolean z5, boolean z6) {
        h0(z5 || !this.F, false, true, false);
        this.f4125x.b(z6 ? 1 : 0);
        this.f4108e.h();
        O0(1);
    }

    private void W() throws Throwable {
        D(this.f4122u.i());
    }

    private void W0() {
        this.f4117p.g();
        for (n1 n1Var : this.f4104a) {
            if (J(n1Var)) {
                t(n1Var);
            }
        }
    }

    private void X(c cVar) {
        this.f4125x.b(1);
        throw null;
    }

    private void X0() {
        y0 y0VarJ = this.f4121t.j();
        boolean z5 = this.C || (y0VarJ != null && y0VarJ.f4939a.a());
        g1 g1Var = this.f4124w;
        if (z5 != g1Var.f3893f) {
            this.f4124w = g1Var.a(z5);
        }
    }

    private void Y() {
        for (y0 y0VarO = this.f4121t.o(); y0VarO != null; y0VarO = y0VarO.j()) {
            for (o2.j jVar : y0VarO.o().f12691c.b()) {
                if (jVar != null) {
                    jVar.q();
                }
            }
        }
    }

    private void Y0(w1.y0 y0Var, o2.n nVar) {
        this.f4108e.i(this.f4104a, y0Var, nVar.f12691c);
    }

    private void Z0() throws t {
        if (this.f4124w.f3888a.p() || !this.f4122u.s()) {
            return;
        }
        S();
        U();
        V();
        T();
    }

    private void a1() {
        y0 y0VarO = this.f4121t.o();
        if (y0VarO == null) {
            return;
        }
        long jL = y0VarO.f4942d ? y0VarO.f4939a.l() : -9223372036854775807L;
        if (jL != -9223372036854775807L) {
            j0(jL);
            if (jL != this.f4124w.f3903p) {
                g1 g1Var = this.f4124w;
                this.f4124w = G(g1Var.f3889b, jL, g1Var.f3890c);
                this.f4125x.e(4);
            }
        } else {
            long jI = this.f4117p.i(y0VarO != this.f4121t.p());
            this.K = jI;
            long jY = y0VarO.y(jI);
            R(this.f4124w.f3903p, jY);
            this.f4124w.f3903p = jY;
        }
        this.f4124w.f3901n = this.f4121t.j().i();
        this.f4124w.f3902o = z();
    }

    private void b0() {
        this.f4125x.b(1);
        h0(false, false, false, true);
        this.f4108e.b();
        O0(this.f4124w.f3888a.p() ? 4 : 2);
        this.f4122u.v(this.f4109f.c());
        this.f4110g.b(2);
    }

    private void b1(float f6) {
        for (y0 y0VarO = this.f4121t.o(); y0VarO != null; y0VarO = y0VarO.j()) {
            for (o2.j jVar : y0VarO.o().f12691c.b()) {
                if (jVar != null) {
                    jVar.o(f6);
                }
            }
        }
    }

    private synchronized void c1(com.google.common.base.m mVar) {
        boolean z5 = false;
        while (!((Boolean) mVar.get()).booleanValue()) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z5 = true;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    private void d0() {
        h0(true, false, true, false);
        this.f4108e.e();
        O0(1);
        this.f4111h.quit();
        synchronized (this) {
            this.f4126y = true;
            notifyAll();
        }
    }

    private synchronized void d1(com.google.common.base.m mVar, long j6) {
        long jC = this.f4119r.c() + j6;
        boolean z5 = false;
        while (!((Boolean) mVar.get()).booleanValue() && j6 > 0) {
            try {
                wait(j6);
            } catch (InterruptedException unused) {
                z5 = true;
            }
            j6 = jC - this.f4119r.c();
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    private void e0(int i6, int i7, w1.t0 t0Var) throws Throwable {
        this.f4125x.b(1);
        D(this.f4122u.z(i6, i7, t0Var));
    }

    private boolean f0() {
        y0 y0VarP = this.f4121t.p();
        o2.n nVarO = y0VarP.o();
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            n1[] n1VarArr = this.f4104a;
            if (i6 >= n1VarArr.length) {
                return !z5;
            }
            n1 n1Var = n1VarArr[i6];
            if (J(n1Var)) {
                boolean z6 = n1Var.q() != y0VarP.f4941c[i6];
                if (!nVarO.c(i6) || z6) {
                    if (!n1Var.w()) {
                        n1Var.k(v(nVarO.f12691c.a(i6)), y0VarP.f4941c[i6], y0VarP.m(), y0VarP.l());
                    } else if (n1Var.d()) {
                        o(n1Var);
                    } else {
                        z5 = true;
                    }
                }
            }
            i6++;
        }
    }

    private void g0() throws t {
        float f6 = this.f4117p.b().f3906a;
        y0 y0VarP = this.f4121t.p();
        boolean z5 = true;
        for (y0 y0VarO = this.f4121t.o(); y0VarO != null && y0VarO.f4942d; y0VarO = y0VarO.j()) {
            o2.n nVarV = y0VarO.v(f6, this.f4124w.f3888a);
            int i6 = 0;
            if (!nVarV.a(y0VarO.o())) {
                b1 b1Var = this.f4121t;
                if (z5) {
                    y0 y0VarO2 = b1Var.o();
                    boolean zY = this.f4121t.y(y0VarO2);
                    boolean[] zArr = new boolean[this.f4104a.length];
                    long jB = y0VarO2.b(nVarV, this.f4124w.f3903p, zY, zArr);
                    g1 g1Var = this.f4124w;
                    g1 g1VarG = G(g1Var.f3889b, jB, g1Var.f3890c);
                    this.f4124w = g1VarG;
                    if (g1VarG.f3891d != 4 && jB != g1VarG.f3903p) {
                        this.f4125x.e(4);
                        j0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f4104a.length];
                    while (true) {
                        n1[] n1VarArr = this.f4104a;
                        if (i6 >= n1VarArr.length) {
                            break;
                        }
                        n1 n1Var = n1VarArr[i6];
                        boolean zJ = J(n1Var);
                        zArr2[i6] = zJ;
                        w1.r0 r0Var = y0VarO2.f4941c[i6];
                        if (zJ) {
                            if (r0Var != n1Var.q()) {
                                o(n1Var);
                            } else if (zArr[i6]) {
                                n1Var.v(this.K);
                            }
                        }
                        i6++;
                    }
                    s(zArr2);
                } else {
                    b1Var.y(y0VarO);
                    if (y0VarO.f4942d) {
                        y0VarO.a(nVarV, Math.max(y0VarO.f4944f.f4981b, y0VarO.y(this.K)), false);
                    }
                }
                C(true);
                if (this.f4124w.f3891d != 4) {
                    O();
                    a1();
                    this.f4110g.b(2);
                    return;
                }
                return;
            }
            if (y0VarO == y0VarP) {
                z5 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h0(boolean z5, boolean z6, boolean z7, boolean z8) {
        v.a aVar;
        long j6;
        long j7;
        boolean z9;
        this.f4110g.e(2);
        this.B = false;
        this.f4117p.g();
        this.K = 0L;
        for (n1 n1Var : this.f4104a) {
            try {
                o(n1Var);
            } catch (t | RuntimeException e6) {
                com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Disable failed.", e6);
            }
        }
        if (z5) {
            for (n1 n1Var2 : this.f4104a) {
                try {
                    n1Var2.c();
                } catch (RuntimeException e7) {
                    com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Reset failed.", e7);
                }
            }
        }
        this.I = 0;
        g1 g1Var = this.f4124w;
        v.a aVar2 = g1Var.f3889b;
        long j8 = g1Var.f3903p;
        long j9 = T0(this.f4124w, this.f4114m, this.f4113l) ? this.f4124w.f3890c : this.f4124w.f3903p;
        if (z6) {
            this.J = null;
            Pair pairX = x(this.f4124w.f3888a);
            v.a aVar3 = (v.a) pairX.first;
            long jLongValue = ((Long) pairX.second).longValue();
            if (!aVar3.equals(this.f4124w.f3889b)) {
                z9 = true;
                aVar = aVar3;
                j6 = jLongValue;
                j7 = -9223372036854775807L;
                this.f4121t.f();
                this.C = false;
                g1 g1Var2 = this.f4124w;
                this.f4124w = new g1(g1Var2.f3888a, aVar, j7, g1Var2.f3891d, z8 ? null : g1Var2.f3892e, false, !z9 ? w1.y0.f14513d : g1Var2.f3894g, !z9 ? this.f4107d : g1Var2.f3895h, aVar, g1Var2.f3897j, g1Var2.f3898k, g1Var2.f3899l, j6, 0L, j6, this.H);
                if (z7) {
                    return;
                }
                this.f4122u.x();
                return;
            }
            aVar = aVar3;
            j6 = jLongValue;
            j7 = -9223372036854775807L;
        } else {
            aVar = aVar2;
            j6 = j8;
            j7 = j9;
        }
        z9 = false;
        this.f4121t.f();
        this.C = false;
        g1 g1Var22 = this.f4124w;
        this.f4124w = new g1(g1Var22.f3888a, aVar, j7, g1Var22.f3891d, z8 ? null : g1Var22.f3892e, false, !z9 ? w1.y0.f14513d : g1Var22.f3894g, !z9 ? this.f4107d : g1Var22.f3895h, aVar, g1Var22.f3897j, g1Var22.f3898k, g1Var22.f3899l, j6, 0L, j6, this.H);
        if (z7) {
        }
    }

    private void i0() {
        y0 y0VarO = this.f4121t.o();
        this.A = y0VarO != null && y0VarO.f4944f.f4986g && this.f4127z;
    }

    private void j0(long j6) {
        y0 y0VarO = this.f4121t.o();
        if (y0VarO != null) {
            j6 = y0VarO.z(j6);
        }
        this.K = j6;
        this.f4117p.d(j6);
        for (n1 n1Var : this.f4104a) {
            if (J(n1Var)) {
                n1Var.v(this.K);
            }
        }
        Y();
    }

    private static void k0(y1 y1Var, d dVar, y1.c cVar, y1.b bVar) {
        int i6 = y1Var.m(y1Var.h(dVar.f4136d, bVar).f4957c, cVar).f4975m;
        Object obj = y1Var.g(i6, bVar, true).f4956b;
        long j6 = bVar.f4958d;
        dVar.b(i6, j6 != -9223372036854775807L ? j6 - 1 : Long.MAX_VALUE, obj);
    }

    private void l(b bVar, int i6) throws Throwable {
        this.f4125x.b(1);
        e1 e1Var = this.f4122u;
        if (i6 == -1) {
            i6 = e1Var.q();
        }
        D(e1Var.f(i6, bVar.f4129a, bVar.f4130b));
    }

    private static boolean l0(d dVar, y1 y1Var, y1 y1Var2, int i6, boolean z5, y1.c cVar, y1.b bVar) {
        Object obj = dVar.f4136d;
        if (obj == null) {
            Pair pairO0 = o0(y1Var, new h(dVar.f4133a.g(), dVar.f4133a.i(), dVar.f4133a.e() == Long.MIN_VALUE ? -9223372036854775807L : p.a(dVar.f4133a.e())), false, i6, z5, cVar, bVar);
            if (pairO0 == null) {
                return false;
            }
            dVar.b(y1Var.b(pairO0.first), ((Long) pairO0.second).longValue(), pairO0.first);
            if (dVar.f4133a.e() == Long.MIN_VALUE) {
                k0(y1Var, dVar, cVar, bVar);
            }
            return true;
        }
        int iB = y1Var.b(obj);
        if (iB == -1) {
            return false;
        }
        if (dVar.f4133a.e() == Long.MIN_VALUE) {
            k0(y1Var, dVar, cVar, bVar);
            return true;
        }
        dVar.f4134b = iB;
        y1Var2.h(dVar.f4136d, bVar);
        if (y1Var2.m(bVar.f4957c, cVar).f4973k) {
            Pair pairJ = y1Var.j(cVar, bVar, y1Var.h(dVar.f4136d, bVar).f4957c, dVar.f4135c + bVar.k());
            dVar.b(y1Var.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    private void m0(y1 y1Var, y1 y1Var2) {
        if (y1Var.p() && y1Var2.p()) {
            return;
        }
        for (int size = this.f4118q.size() - 1; size >= 0; size--) {
            if (!l0((d) this.f4118q.get(size), y1Var, y1Var2, this.D, this.E, this.f4113l, this.f4114m)) {
                ((d) this.f4118q.get(size)).f4133a.k(false);
                this.f4118q.remove(size);
            }
        }
        Collections.sort(this.f4118q);
    }

    private void n(k1 k1Var) {
        if (k1Var.j()) {
            return;
        }
        try {
            k1Var.f().p(k1Var.h(), k1Var.d());
        } finally {
            k1Var.k(true);
        }
    }

    private static g n0(y1 y1Var, g1 g1Var, h hVar, b1 b1Var, int i6, boolean z5, y1.c cVar, y1.b bVar) {
        int i7;
        int i8;
        int iA;
        int iA2;
        boolean z6;
        boolean z7;
        boolean z8;
        b1 b1Var2;
        long jF;
        int i9;
        int i10;
        boolean z9;
        int iA3;
        boolean z10;
        if (y1Var.p()) {
            return new g(g1.k(), 0L, -9223372036854775807L, false, true);
        }
        v.a aVar = g1Var.f3889b;
        Object obj = aVar.f14464a;
        boolean zT0 = T0(g1Var, bVar, cVar);
        long jLongValue = zT0 ? g1Var.f3890c : g1Var.f3903p;
        if (hVar != null) {
            i7 = -1;
            Pair pairO0 = o0(y1Var, hVar, true, i6, z5, cVar, bVar);
            if (pairO0 == null) {
                iA3 = y1Var.a(z5);
                z9 = false;
                z10 = true;
            } else {
                if (hVar.f4151c == -9223372036854775807L) {
                    i10 = y1Var.h(pairO0.first, bVar).f4957c;
                } else {
                    obj = pairO0.first;
                    jLongValue = ((Long) pairO0.second).longValue();
                    i10 = -1;
                }
                z9 = g1Var.f3891d == 4;
                iA3 = i10;
                z10 = false;
            }
            i8 = iA3;
            z8 = z9;
            z7 = z10;
        } else {
            i7 = -1;
            if (g1Var.f3888a.p()) {
                iA = y1Var.a(z5);
            } else if (y1Var.b(obj) == -1) {
                Object objP0 = p0(cVar, bVar, i6, z5, obj, g1Var.f3888a, y1Var);
                if (objP0 == null) {
                    iA2 = y1Var.a(z5);
                    z6 = true;
                } else {
                    iA2 = y1Var.h(objP0, bVar).f4957c;
                    z6 = false;
                }
                i8 = iA2;
                z7 = z6;
                z8 = false;
            } else {
                if (zT0) {
                    if (jLongValue == -9223372036854775807L) {
                        iA = y1Var.h(obj, bVar).f4957c;
                    } else {
                        g1Var.f3888a.h(aVar.f14464a, bVar);
                        Pair pairJ = y1Var.j(cVar, bVar, y1Var.h(obj, bVar).f4957c, jLongValue + bVar.k());
                        obj = pairJ.first;
                        jLongValue = ((Long) pairJ.second).longValue();
                    }
                }
                i8 = -1;
                z8 = false;
                z7 = false;
            }
            i8 = iA;
            z8 = false;
            z7 = false;
        }
        if (i8 != i7) {
            Pair pairJ2 = y1Var.j(cVar, bVar, i8, -9223372036854775807L);
            obj = pairJ2.first;
            b1Var2 = b1Var;
            jF = ((Long) pairJ2.second).longValue();
            jLongValue = -9223372036854775807L;
        } else {
            b1Var2 = b1Var;
            jF = jLongValue;
        }
        v.a aVarZ = b1Var2.z(y1Var, obj, jF);
        if (aVar.f14464a.equals(obj) && !aVar.b() && !aVarZ.b() && (aVarZ.f14468e == i7 || ((i9 = aVar.f14468e) != i7 && aVarZ.f14465b >= i9))) {
            aVarZ = aVar;
        }
        if (aVarZ.b()) {
            if (aVarZ.equals(aVar)) {
                jF = g1Var.f3903p;
            } else {
                y1Var.h(aVarZ.f14464a, bVar);
                jF = aVarZ.f14466c == bVar.h(aVarZ.f14465b) ? bVar.f() : 0L;
            }
        }
        return new g(aVarZ, jF, jLongValue, z8, z7);
    }

    private void o(n1 n1Var) {
        if (J(n1Var)) {
            this.f4117p.a(n1Var);
            t(n1Var);
            n1Var.e();
            this.I--;
        }
    }

    private static Pair o0(y1 y1Var, h hVar, boolean z5, int i6, boolean z6, y1.c cVar, y1.b bVar) {
        Pair pairJ;
        Object objP0;
        y1 y1Var2 = hVar.f4149a;
        if (y1Var.p()) {
            return null;
        }
        y1 y1Var3 = y1Var2.p() ? y1Var : y1Var2;
        try {
            pairJ = y1Var3.j(cVar, bVar, hVar.f4150b, hVar.f4151c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (y1Var.equals(y1Var3)) {
            return pairJ;
        }
        if (y1Var.b(pairJ.first) != -1) {
            y1Var3.h(pairJ.first, bVar);
            return y1Var3.m(bVar.f4957c, cVar).f4973k ? y1Var.j(cVar, bVar, y1Var.h(pairJ.first, bVar).f4957c, hVar.f4151c) : pairJ;
        }
        if (z5 && (objP0 = p0(cVar, bVar, i6, z6, pairJ.first, y1Var3, y1Var)) != null) {
            return y1Var.j(cVar, bVar, y1Var.h(objP0, bVar).f4957c, -9223372036854775807L);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x019f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p() throws t {
        boolean z5;
        boolean z6;
        int i6;
        boolean z7;
        g1 g1Var;
        int i7;
        long jA = this.f4119r.a();
        Z0();
        int i8 = this.f4124w.f3891d;
        if (i8 == 1 || i8 == 4) {
            this.f4110g.e(2);
            return;
        }
        y0 y0VarO = this.f4121t.o();
        if (y0VarO == null) {
            q0(jA, 10L);
            return;
        }
        com.google.android.exoplayer2.util.l0.a("doSomeWork");
        a1();
        if (y0VarO.f4942d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            y0VarO.f4939a.t(this.f4124w.f3903p - this.f4115n, this.f4116o);
            int i9 = 0;
            z5 = true;
            z6 = true;
            while (true) {
                n1[] n1VarArr = this.f4104a;
                if (i9 >= n1VarArr.length) {
                    break;
                }
                n1 n1Var = n1VarArr[i9];
                if (J(n1Var)) {
                    n1Var.o(this.K, jElapsedRealtime);
                    z5 = z5 && n1Var.d();
                    boolean z8 = y0VarO.f4941c[i9] != n1Var.q();
                    boolean z9 = z8 || (!z8 && n1Var.l()) || n1Var.g() || n1Var.d();
                    z6 = z6 && z9;
                    if (!z9) {
                        n1Var.t();
                    }
                }
                i9++;
            }
        } else {
            y0VarO.f4939a.s();
            z5 = true;
            z6 = true;
        }
        long j6 = y0VarO.f4944f.f4984e;
        boolean z10 = z5 && y0VarO.f4942d && (j6 == -9223372036854775807L || j6 <= this.f4124w.f3903p);
        if (z10 && this.A) {
            this.A = false;
            H0(false, this.f4124w.f3898k, false, 5);
        }
        if (z10 && y0VarO.f4944f.f4987h) {
            O0(4);
            W0();
        } else {
            if (this.f4124w.f3891d != 2 || !S0(z6)) {
                if (this.f4124w.f3891d == 3 && (this.I != 0 ? !z6 : !K())) {
                    this.B = R0();
                    i6 = 2;
                    O0(2);
                    W0();
                }
                if (this.f4124w.f3891d == i6) {
                    int i10 = 0;
                    while (true) {
                        n1[] n1VarArr2 = this.f4104a;
                        if (i10 >= n1VarArr2.length) {
                            break;
                        }
                        if (J(n1VarArr2[i10]) && this.f4104a[i10].q() == y0VarO.f4941c[i10]) {
                            this.f4104a[i10].t();
                        }
                        i10++;
                    }
                    if (this.O) {
                        g1 g1Var2 = this.f4124w;
                        if (!g1Var2.f3893f && g1Var2.f3902o < 500000 && I()) {
                            throw new IllegalStateException("Playback stuck buffering and not loading");
                        }
                    }
                }
                z7 = this.H;
                g1Var = this.f4124w;
                if (z7 != g1Var.f3900m) {
                    this.f4124w = g1Var.d(z7);
                }
                if ((!R0() && this.f4124w.f3891d == 3) || (i7 = this.f4124w.f3891d) == 2) {
                    Q(jA, 10L);
                } else if (this.I == 0 || i7 == 4) {
                    this.f4110g.e(2);
                } else {
                    q0(jA, 1000L);
                }
                this.G = false;
                com.google.android.exoplayer2.util.l0.c();
            }
            O0(3);
            if (R0()) {
                U0();
            }
        }
        i6 = 2;
        if (this.f4124w.f3891d == i6) {
        }
        z7 = this.H;
        g1Var = this.f4124w;
        if (z7 != g1Var.f3900m) {
        }
        if (!R0()) {
            if (this.I == 0) {
                this.f4110g.e(2);
            }
        } else if (this.I == 0) {
        }
        this.G = false;
        com.google.android.exoplayer2.util.l0.c();
    }

    static Object p0(y1.c cVar, y1.b bVar, int i6, boolean z5, Object obj, y1 y1Var, y1 y1Var2) {
        int iB = y1Var.b(obj);
        int i7 = y1Var.i();
        int iD = iB;
        int iB2 = -1;
        for (int i8 = 0; i8 < i7 && iB2 == -1; i8++) {
            iD = y1Var.d(iD, bVar, cVar, i6, z5);
            if (iD == -1) {
                break;
            }
            iB2 = y1Var2.b(y1Var.l(iD));
        }
        if (iB2 == -1) {
            return null;
        }
        return y1Var2.l(iB2);
    }

    private void q(int i6, boolean z5) throws t {
        n1 n1Var = this.f4104a[i6];
        if (J(n1Var)) {
            return;
        }
        y0 y0VarP = this.f4121t.p();
        boolean z6 = y0VarP == this.f4121t.o();
        o2.n nVarO = y0VarP.o();
        q1 q1Var = nVarO.f12690b[i6];
        s0[] s0VarArrV = v(nVarO.f12691c.a(i6));
        boolean z7 = R0() && this.f4124w.f3891d == 3;
        boolean z8 = !z5 && z7;
        this.I++;
        n1Var.m(q1Var, s0VarArrV, y0VarP.f4941c[i6], this.K, z8, z6, y0VarP.m(), y0VarP.l());
        n1Var.p(103, new a());
        this.f4117p.c(n1Var);
        if (z7) {
            n1Var.start();
        }
    }

    private void q0(long j6, long j7) {
        this.f4110g.e(2);
        this.f4110g.d(2, j6 + j7);
    }

    private void r() throws t {
        s(new boolean[this.f4104a.length]);
    }

    private void s(boolean[] zArr) throws t {
        y0 y0VarP = this.f4121t.p();
        o2.n nVarO = y0VarP.o();
        for (int i6 = 0; i6 < this.f4104a.length; i6++) {
            if (!nVarO.c(i6)) {
                this.f4104a[i6].c();
            }
        }
        for (int i7 = 0; i7 < this.f4104a.length; i7++) {
            if (nVarO.c(i7)) {
                q(i7, zArr[i7]);
            }
        }
        y0VarP.f4945g = true;
    }

    private void s0(boolean z5) throws t {
        v.a aVar = this.f4121t.o().f4944f.f4980a;
        long jV0 = v0(aVar, this.f4124w.f3903p, true, false);
        if (jV0 != this.f4124w.f3903p) {
            this.f4124w = G(aVar, jV0, this.f4124w.f3890c);
            if (z5) {
                this.f4125x.e(4);
            }
        }
    }

    private void t(n1 n1Var) {
        if (n1Var.getState() == 2) {
            n1Var.stop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t0(h hVar) {
        long j6;
        v.a aVarZ;
        boolean z5;
        long jF;
        long j7;
        long j8;
        g1 g1Var;
        int i6;
        this.f4125x.b(1);
        Pair pairO0 = o0(this.f4124w.f3888a, hVar, true, this.D, this.E, this.f4113l, this.f4114m);
        if (pairO0 == null) {
            Pair pairX = x(this.f4124w.f3888a);
            v.a aVar = (v.a) pairX.first;
            long jLongValue = ((Long) pairX.second).longValue();
            z5 = !this.f4124w.f3888a.p();
            aVarZ = aVar;
            jF = jLongValue;
            j6 = -9223372036854775807L;
        } else {
            Object obj = pairO0.first;
            long jLongValue2 = ((Long) pairO0.second).longValue();
            j6 = hVar.f4151c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            aVarZ = this.f4121t.z(this.f4124w.f3888a, obj, jLongValue2);
            if (aVarZ.b()) {
                this.f4124w.f3888a.h(aVarZ.f14464a, this.f4114m);
                jF = this.f4114m.h(aVarZ.f14465b) == aVarZ.f14466c ? this.f4114m.f() : 0L;
                z5 = true;
            } else {
                z5 = hVar.f4151c == -9223372036854775807L;
                jF = jLongValue2;
            }
        }
        try {
            if (this.f4124w.f3888a.p()) {
                this.J = hVar;
            } else {
                if (pairO0 != null) {
                    if (aVarZ.equals(this.f4124w.f3889b)) {
                        y0 y0VarO = this.f4121t.o();
                        long jC = (y0VarO == null || !y0VarO.f4942d || jF == 0) ? jF : y0VarO.f4939a.c(jF, this.f4123v);
                        long j9 = jC;
                        if (p.b(jC) == p.b(this.f4124w.f3903p) && ((i6 = (g1Var = this.f4124w).f3891d) == 2 || i6 == 3)) {
                            this.f4124w = G(aVarZ, g1Var.f3903p, j6);
                            if (z5) {
                                this.f4125x.e(2);
                                return;
                            }
                            return;
                        }
                        j7 = j9;
                    } else {
                        j7 = jF;
                    }
                    long jU0 = u0(aVarZ, j7, this.f4124w.f3891d == 4);
                    z5 |= jF != jU0;
                    j8 = jU0;
                    this.f4124w = G(aVarZ, j8, j6);
                    if (z5) {
                        return;
                    }
                    this.f4125x.e(2);
                    return;
                }
                if (this.f4124w.f3891d != 1) {
                    O0(4);
                }
                h0(false, true, false, true);
            }
            j8 = jF;
            this.f4124w = G(aVarZ, j8, j6);
            if (z5) {
            }
        } catch (Throwable th) {
            this.f4124w = G(aVarZ, jF, j6);
            if (z5) {
                this.f4125x.e(2);
            }
            throw th;
        }
    }

    private long u0(v.a aVar, long j6, boolean z5) {
        return v0(aVar, j6, this.f4121t.o() != this.f4121t.p(), z5);
    }

    private static s0[] v(o2.j jVar) {
        int length = jVar != null ? jVar.length() : 0;
        s0[] s0VarArr = new s0[length];
        for (int i6 = 0; i6 < length; i6++) {
            s0VarArr[i6] = jVar.c(i6);
        }
        return s0VarArr;
    }

    private long v0(v.a aVar, long j6, boolean z5, boolean z6) throws t {
        W0();
        this.B = false;
        if (z6 || this.f4124w.f3891d == 3) {
            O0(2);
        }
        y0 y0VarO = this.f4121t.o();
        y0 y0VarJ = y0VarO;
        while (y0VarJ != null && !aVar.equals(y0VarJ.f4944f.f4980a)) {
            y0VarJ = y0VarJ.j();
        }
        if (z5 || y0VarO != y0VarJ || (y0VarJ != null && y0VarJ.z(j6) < 0)) {
            for (n1 n1Var : this.f4104a) {
                o(n1Var);
            }
            if (y0VarJ != null) {
                while (this.f4121t.o() != y0VarJ) {
                    this.f4121t.b();
                }
                this.f4121t.y(y0VarJ);
                y0VarJ.x(0L);
                r();
            }
        }
        b1 b1Var = this.f4121t;
        if (y0VarJ != null) {
            b1Var.y(y0VarJ);
            if (y0VarJ.f4942d) {
                long j7 = y0VarJ.f4944f.f4984e;
                if (j7 != -9223372036854775807L && j6 >= j7) {
                    j6 = Math.max(0L, j7 - 1);
                }
                if (y0VarJ.f4943e) {
                    long jU = y0VarJ.f4939a.u(j6);
                    y0VarJ.f4939a.t(jU - this.f4115n, this.f4116o);
                    j6 = jU;
                }
            } else {
                y0VarJ.f4944f = y0VarJ.f4944f.b(j6);
            }
            j0(j6);
            O();
        } else {
            b1Var.f();
            j0(j6);
        }
        C(false);
        this.f4110g.b(2);
        return j6;
    }

    private long w() {
        y0 y0VarP = this.f4121t.p();
        if (y0VarP == null) {
            return 0L;
        }
        long jL = y0VarP.l();
        if (!y0VarP.f4942d) {
            return jL;
        }
        int i6 = 0;
        while (true) {
            n1[] n1VarArr = this.f4104a;
            if (i6 >= n1VarArr.length) {
                return jL;
            }
            if (J(n1VarArr[i6]) && this.f4104a[i6].q() == y0VarP.f4941c[i6]) {
                long jU = this.f4104a[i6].u();
                if (jU == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jL = Math.max(jU, jL);
            }
            i6++;
        }
    }

    private void w0(k1 k1Var) {
        if (k1Var.e() == -9223372036854775807L) {
            x0(k1Var);
            return;
        }
        if (this.f4124w.f3888a.p()) {
            this.f4118q.add(new d(k1Var));
            return;
        }
        d dVar = new d(k1Var);
        y1 y1Var = this.f4124w.f3888a;
        if (!l0(dVar, y1Var, y1Var, this.D, this.E, this.f4113l, this.f4114m)) {
            k1Var.k(false);
        } else {
            this.f4118q.add(dVar);
            Collections.sort(this.f4118q);
        }
    }

    private Pair x(y1 y1Var) {
        if (y1Var.p()) {
            return Pair.create(g1.k(), 0L);
        }
        Pair pairJ = y1Var.j(this.f4113l, this.f4114m, y1Var.a(this.E), -9223372036854775807L);
        v.a aVarZ = this.f4121t.z(y1Var, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (aVarZ.b()) {
            y1Var.h(aVarZ.f14464a, this.f4114m);
            jLongValue = aVarZ.f14466c == this.f4114m.h(aVarZ.f14465b) ? this.f4114m.f() : 0L;
        }
        return Pair.create(aVarZ, Long.valueOf(jLongValue));
    }

    private void x0(k1 k1Var) {
        if (k1Var.c().getLooper() != this.f4112k) {
            this.f4110g.f(15, k1Var).sendToTarget();
            return;
        }
        n(k1Var);
        int i6 = this.f4124w.f3891d;
        if (i6 == 3 || i6 == 2) {
            this.f4110g.b(2);
        }
    }

    private void y0(final k1 k1Var) {
        Handler handlerC = k1Var.c();
        if (handlerC.getLooper().getThread().isAlive()) {
            handlerC.post(new Runnable() { // from class: com.google.android.exoplayer2.p0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4081a.N(k1Var);
                }
            });
        } else {
            com.google.android.exoplayer2.util.n.h("TAG", "Trying to send message on a dead thread.");
            k1Var.k(false);
        }
    }

    private long z() {
        return A(this.f4124w.f3901n);
    }

    private void z0(h1 h1Var, boolean z5) {
        this.f4110g.c(16, z5 ? 1 : 0, 0, h1Var).sendToTarget();
    }

    public void D0(List list, int i6, long j6, w1.t0 t0Var) {
        this.f4110g.f(17, new b(list, t0Var, i6, j6, null)).sendToTarget();
    }

    public void G0(boolean z5, int i6) {
        this.f4110g.a(1, z5 ? 1 : 0, i6).sendToTarget();
    }

    public void I0(h1 h1Var) {
        this.f4110g.f(4, h1Var).sendToTarget();
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void j(w1.t tVar) {
        this.f4110g.f(9, tVar).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.k1.a
    public synchronized void a(k1 k1Var) {
        if (!this.f4126y && this.f4111h.isAlive()) {
            this.f4110g.f(14, k1Var).sendToTarget();
            return;
        }
        com.google.android.exoplayer2.util.n.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        k1Var.k(false);
    }

    public void a0() {
        this.f4110g.g(0).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.e1.d
    public void c() {
        this.f4110g.b(22);
    }

    public synchronized boolean c0() {
        if (!this.f4126y && this.f4111h.isAlive()) {
            this.f4110g.b(7);
            if (this.N > 0) {
                d1(new com.google.common.base.m() { // from class: com.google.android.exoplayer2.n0
                    @Override // com.google.common.base.m
                    public final Object get() {
                        return this.f4053a.L();
                    }
                }, this.N);
            } else {
                c1(new com.google.common.base.m() { // from class: com.google.android.exoplayer2.o0
                    @Override // com.google.common.base.m
                    public final Object get() {
                        return this.f4066a.M();
                    }
                });
            }
            return this.f4126y;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.r.a
    public void d(h1 h1Var) {
        z0(h1Var, false);
    }

    @Override // w1.t.a
    public void g(w1.t tVar) {
        this.f4110g.f(8, tVar).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) throws Throwable {
        t e6;
        y0 y0VarP;
        try {
            switch (message.what) {
                case 0:
                    b0();
                    break;
                case 1:
                    H0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    p();
                    break;
                case 3:
                    t0((h) message.obj);
                    break;
                case 4:
                    J0((h1) message.obj);
                    break;
                case 5:
                    L0((s1) message.obj);
                    break;
                case 6:
                    V0(false, true);
                    break;
                case 7:
                    d0();
                    return true;
                case 8:
                    E((w1.t) message.obj);
                    break;
                case 9:
                    B((w1.t) message.obj);
                    break;
                case 10:
                    g0();
                    break;
                case 11:
                    K0(message.arg1);
                    break;
                case 12:
                    M0(message.arg1 != 0);
                    break;
                case 13:
                    B0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    w0((k1) message.obj);
                    break;
                case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                    y0((k1) message.obj);
                    break;
                case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                    F((h1) message.obj, message.arg1 != 0);
                    break;
                case 17:
                    C0((b) message.obj);
                    break;
                case 18:
                    l((b) message.obj, message.arg1);
                    break;
                case 19:
                    android.support.v4.media.a.a(message.obj);
                    X(null);
                    break;
                case 20:
                    e0(message.arg1, message.arg2, (w1.t0) message.obj);
                    break;
                case 21:
                    N0((w1.t0) message.obj);
                    break;
                case 22:
                    W();
                    break;
                case 23:
                    F0(message.arg1 != 0);
                    break;
                case 24:
                    E0(message.arg1 == 1);
                    break;
                default:
                    return false;
            }
            P();
        } catch (t e7) {
            e6 = e7;
            if (e6.type == 1 && (y0VarP = this.f4121t.p()) != null) {
                e6 = e6.copyWithMediaPeriodId(y0VarP.f4944f.f4980a);
            }
            com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Playback error", e6);
            V0(true, false);
            this.f4124w = this.f4124w.f(e6);
            P();
        } catch (IOException e8) {
            e6 = t.createForSource(e8);
            y0 y0VarO = this.f4121t.o();
            if (y0VarO != null) {
                e6 = e6.copyWithMediaPeriodId(y0VarO.f4944f.f4980a);
            }
            com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Playback error", e6);
            V0(false, false);
            this.f4124w = this.f4124w.f(e6);
            P();
        } catch (OutOfMemoryError e9) {
            e = e9;
            e6 = !(e instanceof OutOfMemoryError) ? t.createForOutOfMemory((OutOfMemoryError) e) : t.createForUnexpected((RuntimeException) e);
            com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Playback error", e6);
            V0(true, false);
            this.f4124w = this.f4124w.f(e6);
            P();
        } catch (RuntimeException e10) {
            e = e10;
            if (!(e instanceof OutOfMemoryError)) {
            }
            com.google.android.exoplayer2.util.n.d("ExoPlayerImplInternal", "Playback error", e6);
            V0(true, false);
            this.f4124w = this.f4124w.f(e6);
            P();
        }
        return true;
    }

    public void r0(y1 y1Var, int i6, long j6) {
        this.f4110g.f(3, new h(y1Var, i6, j6)).sendToTarget();
    }

    public void u() {
        this.O = false;
    }

    public Looper y() {
        return this.f4112k;
    }
}
