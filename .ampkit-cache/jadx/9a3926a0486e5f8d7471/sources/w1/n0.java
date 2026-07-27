package w1;

import android.net.Uri;
import android.os.Handler;
import c1.x;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.s1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import q2.c0;
import q2.d0;
import q2.o;
import w1.e0;
import w1.o;
import w1.q0;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
final class n0 implements t, c1.k, d0.b, d0.f, q0.b {
    private static final Map O = K();
    private static final com.google.android.exoplayer2.s0 P = new s0.b().S("icy").e0("application/x-icy").E();
    private c1.x A;
    private boolean C;
    private boolean E;
    private boolean F;
    private int G;
    private long I;
    private boolean K;
    private int L;
    private boolean M;
    private boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f14297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2.l f14298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.v f14299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q2.c0 f14300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0.a f14301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t.a f14302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f14303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q2.b f14304h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f14305k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f14306l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final j0 f14308n;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t.a f14313s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private r1.b f14314t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14317w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14318x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14319y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e f14320z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q2.d0 f14307m = new q2.d0("Loader:ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.f f14309o = new com.google.android.exoplayer2.util.f();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Runnable f14310p = new Runnable() { // from class: w1.k0
        @Override // java.lang.Runnable
        public final void run() {
            this.f14285a.S();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Runnable f14311q = new Runnable() { // from class: w1.l0
        @Override // java.lang.Runnable
        public final void run() {
            this.f14286a.Q();
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f14312r = com.google.android.exoplayer2.util.s0.x();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d[] f14316v = new d[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private q0[] f14315u = new q0[0];
    private long J = -9223372036854775807L;
    private long H = -1;
    private long B = -9223372036854775807L;
    private int D = 1;

    final class a implements d0.e, o.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f14322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q2.g0 f14323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j0 f14324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final c1.k f14325e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.f f14326f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f14328h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f14330j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private c1.a0 f14333m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f14334n;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final c1.w f14327g = new c1.w();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f14329i = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f14332l = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f14321a = p.a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private q2.o f14331k = j(0);

        public a(Uri uri, q2.l lVar, j0 j0Var, c1.k kVar, com.google.android.exoplayer2.util.f fVar) {
            this.f14322b = uri;
            this.f14323c = new q2.g0(lVar);
            this.f14324d = j0Var;
            this.f14325e = kVar;
            this.f14326f = fVar;
        }

        private q2.o j(long j6) {
            return new o.b().i(this.f14322b).h(j6).f(n0.this.f14305k).b(6).e(n0.O).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(long j6, long j7) {
            this.f14327g.f3375a = j6;
            this.f14330j = j7;
            this.f14329i = true;
            this.f14334n = false;
        }

        @Override // q2.d0.e
        public void a() {
            int iB = 0;
            while (iB == 0 && !this.f14328h) {
                try {
                    long j6 = this.f14327g.f3375a;
                    q2.o oVarJ = j(j6);
                    this.f14331k = oVarJ;
                    long jB = this.f14323c.b(oVarJ);
                    this.f14332l = jB;
                    if (jB != -1) {
                        this.f14332l = jB + j6;
                    }
                    n0.this.f14314t = r1.b.e(this.f14323c.f());
                    q2.h oVar = this.f14323c;
                    if (n0.this.f14314t != null && n0.this.f14314t.f13154f != -1) {
                        oVar = new o(this.f14323c, n0.this.f14314t.f13154f, this);
                        c1.a0 a0VarN = n0.this.N();
                        this.f14333m = a0VarN;
                        a0VarN.e(n0.P);
                    }
                    long jE = j6;
                    this.f14324d.c(oVar, this.f14322b, this.f14323c.f(), j6, this.f14332l, this.f14325e);
                    if (n0.this.f14314t != null) {
                        this.f14324d.f();
                    }
                    if (this.f14329i) {
                        this.f14324d.d(jE, this.f14330j);
                        this.f14329i = false;
                    }
                    while (true) {
                        long j7 = jE;
                        while (iB == 0 && !this.f14328h) {
                            try {
                                this.f14326f.a();
                                iB = this.f14324d.b(this.f14327g);
                                jE = this.f14324d.e();
                                if (jE > n0.this.f14306l + j7) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f14326f.b();
                        n0.this.f14312r.post(n0.this.f14311q);
                    }
                    if (iB == 1) {
                        iB = 0;
                    } else if (this.f14324d.e() != -1) {
                        this.f14327g.f3375a = this.f14324d.e();
                    }
                    com.google.android.exoplayer2.util.s0.o(this.f14323c);
                } catch (Throwable th) {
                    if (iB != 1 && this.f14324d.e() != -1) {
                        this.f14327g.f3375a = this.f14324d.e();
                    }
                    com.google.android.exoplayer2.util.s0.o(this.f14323c);
                    throw th;
                }
            }
        }

        @Override // w1.o.a
        public void b(com.google.android.exoplayer2.util.y yVar) {
            long jMax = !this.f14334n ? this.f14330j : Math.max(n0.this.M(), this.f14330j);
            int iA = yVar.a();
            c1.a0 a0Var = (c1.a0) com.google.android.exoplayer2.util.a.e(this.f14333m);
            a0Var.a(yVar, iA);
            a0Var.d(jMax, 1, iA, 0, null);
            this.f14334n = true;
        }

        @Override // q2.d0.e
        public void c() {
            this.f14328h = true;
        }
    }

    interface b {
        void q(long j6, boolean z5, boolean z6);
    }

    private final class c implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14336a;

        public c(int i6) {
            this.f14336a = i6;
        }

        @Override // w1.r0
        public void b() throws IOException {
            n0.this.W(this.f14336a);
        }

        @Override // w1.r0
        public int e(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
            return n0.this.b0(this.f14336a, t0Var, jVar, z5);
        }

        @Override // w1.r0
        public boolean g() {
            return n0.this.P(this.f14336a);
        }

        @Override // w1.r0
        public int r(long j6) {
            return n0.this.f0(this.f14336a, j6);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f14339b;

        public d(int i6, boolean z5) {
            this.f14338a = i6;
            this.f14339b = z5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f14338a == dVar.f14338a && this.f14339b == dVar.f14339b;
        }

        public int hashCode() {
            return (this.f14338a * 31) + (this.f14339b ? 1 : 0);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0 f14340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f14341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f14342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f14343d;

        public e(y0 y0Var, boolean[] zArr) {
            this.f14340a = y0Var;
            this.f14341b = zArr;
            int i6 = y0Var.f14514a;
            this.f14342c = new boolean[i6];
            this.f14343d = new boolean[i6];
        }
    }

    public n0(Uri uri, q2.l lVar, c1.o oVar, com.google.android.exoplayer2.drm.v vVar, t.a aVar, q2.c0 c0Var, e0.a aVar2, b bVar, q2.b bVar2, String str, int i6) {
        this.f14297a = uri;
        this.f14298b = lVar;
        this.f14299c = vVar;
        this.f14302f = aVar;
        this.f14300d = c0Var;
        this.f14301e = aVar2;
        this.f14303g = bVar;
        this.f14304h = bVar2;
        this.f14305k = str;
        this.f14306l = i6;
        this.f14308n = new w1.c(oVar);
    }

    private void H() {
        com.google.android.exoplayer2.util.a.g(this.f14318x);
        com.google.android.exoplayer2.util.a.e(this.f14320z);
        com.google.android.exoplayer2.util.a.e(this.A);
    }

    private boolean I(a aVar, int i6) {
        c1.x xVar;
        if (this.H != -1 || ((xVar = this.A) != null && xVar.j() != -9223372036854775807L)) {
            this.L = i6;
            return true;
        }
        if (this.f14318x && !h0()) {
            this.K = true;
            return false;
        }
        this.F = this.f14318x;
        this.I = 0L;
        this.L = 0;
        for (q0 q0Var : this.f14315u) {
            q0Var.R();
        }
        aVar.k(0L, 0L);
        return true;
    }

    private void J(a aVar) {
        if (this.H == -1) {
            this.H = aVar.f14332l;
        }
    }

    private static Map K() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int L() {
        int iD = 0;
        for (q0 q0Var : this.f14315u) {
            iD += q0Var.D();
        }
        return iD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long M() {
        long jMax = Long.MIN_VALUE;
        for (q0 q0Var : this.f14315u) {
            jMax = Math.max(jMax, q0Var.w());
        }
        return jMax;
    }

    private boolean O() {
        return this.J != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        if (this.N) {
            return;
        }
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14313s)).j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (this.N || this.f14318x || !this.f14317w || this.A == null) {
            return;
        }
        for (q0 q0Var : this.f14315u) {
            if (q0Var.C() == null) {
                return;
            }
        }
        this.f14309o.b();
        int length = this.f14315u.length;
        x0[] x0VarArr = new x0[length];
        boolean[] zArr = new boolean[length];
        for (int i6 = 0; i6 < length; i6++) {
            com.google.android.exoplayer2.s0 s0VarE = (com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.e(this.f14315u[i6].C());
            String str = s0VarE.f4184n;
            boolean zN = com.google.android.exoplayer2.util.q.n(str);
            boolean z5 = zN || com.google.android.exoplayer2.util.q.q(str);
            zArr[i6] = z5;
            this.f14319y = z5 | this.f14319y;
            r1.b bVar = this.f14314t;
            if (bVar != null) {
                if (zN || this.f14316v[i6].f14339b) {
                    n1.a aVar = s0VarE.f4182l;
                    s0VarE = s0VarE.e().X(aVar == null ? new n1.a(bVar) : aVar.e(bVar)).E();
                }
                if (zN && s0VarE.f4178f == -1 && s0VarE.f4179g == -1 && bVar.f13149a != -1) {
                    s0VarE = s0VarE.e().G(bVar.f13149a).E();
                }
            }
            x0VarArr[i6] = new x0(s0VarE.f(this.f14299c.d(s0VarE)));
        }
        this.f14320z = new e(new y0(x0VarArr), zArr);
        this.f14318x = true;
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14313s)).g(this);
    }

    private void T(int i6) {
        H();
        e eVar = this.f14320z;
        boolean[] zArr = eVar.f14343d;
        if (zArr[i6]) {
            return;
        }
        com.google.android.exoplayer2.s0 s0VarE = eVar.f14340a.e(i6).e(0);
        this.f14301e.i(com.google.android.exoplayer2.util.q.j(s0VarE.f4184n), s0VarE, 0, null, this.I);
        zArr[i6] = true;
    }

    private void U(int i6) {
        H();
        boolean[] zArr = this.f14320z.f14341b;
        if (this.K && zArr[i6]) {
            if (this.f14315u[i6].H(false)) {
                return;
            }
            this.J = 0L;
            this.K = false;
            this.F = true;
            this.I = 0L;
            this.L = 0;
            for (q0 q0Var : this.f14315u) {
                q0Var.R();
            }
            ((t.a) com.google.android.exoplayer2.util.a.e(this.f14313s)).j(this);
        }
    }

    private c1.a0 a0(d dVar) {
        int length = this.f14315u.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (dVar.equals(this.f14316v[i6])) {
                return this.f14315u[i6];
            }
        }
        q0 q0Var = new q0(this.f14304h, this.f14312r.getLooper(), this.f14299c, this.f14302f);
        q0Var.Z(this);
        int i7 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f14316v, i7);
        dVarArr[length] = dVar;
        this.f14316v = (d[]) com.google.android.exoplayer2.util.s0.k(dVarArr);
        q0[] q0VarArr = (q0[]) Arrays.copyOf(this.f14315u, i7);
        q0VarArr[length] = q0Var;
        this.f14315u = (q0[]) com.google.android.exoplayer2.util.s0.k(q0VarArr);
        return q0Var;
    }

    private boolean d0(boolean[] zArr, long j6) {
        int length = this.f14315u.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (!this.f14315u[i6].V(j6, false) && (zArr[i6] || !this.f14319y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void R(c1.x xVar) {
        this.A = this.f14314t == null ? xVar : new x.b(-9223372036854775807L);
        this.B = xVar.j();
        boolean z5 = this.H == -1 && xVar.j() == -9223372036854775807L;
        this.C = z5;
        this.D = z5 ? 7 : 1;
        this.f14303g.q(this.B, xVar.f(), this.C);
        if (this.f14318x) {
            return;
        }
        S();
    }

    private void g0() {
        a aVar = new a(this.f14297a, this.f14298b, this.f14308n, this, this.f14309o);
        if (this.f14318x) {
            com.google.android.exoplayer2.util.a.g(O());
            long j6 = this.B;
            if (j6 != -9223372036854775807L && this.J > j6) {
                this.M = true;
                this.J = -9223372036854775807L;
                return;
            }
            aVar.k(((c1.x) com.google.android.exoplayer2.util.a.e(this.A)).i(this.J).f3376a.f3382b, this.J);
            for (q0 q0Var : this.f14315u) {
                q0Var.X(this.J);
            }
            this.J = -9223372036854775807L;
        }
        this.L = L();
        this.f14301e.A(new p(aVar.f14321a, aVar.f14331k, this.f14307m.n(aVar, this, this.f14300d.d(this.D))), 1, -1, null, 0, null, aVar.f14330j, this.B);
    }

    private boolean h0() {
        return this.F || O();
    }

    c1.a0 N() {
        return a0(new d(0, true));
    }

    boolean P(int i6) {
        return !h0() && this.f14315u[i6].H(this.M);
    }

    void V() throws IOException {
        this.f14307m.k(this.f14300d.d(this.D));
    }

    void W(int i6) throws IOException {
        this.f14315u[i6].J();
        V();
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public void p(a aVar, long j6, long j7, boolean z5) {
        q2.g0 g0Var = aVar.f14323c;
        p pVar = new p(aVar.f14321a, aVar.f14331k, g0Var.r(), g0Var.s(), j6, j7, g0Var.q());
        this.f14300d.a(aVar.f14321a);
        this.f14301e.r(pVar, 1, -1, null, 0, null, aVar.f14330j, this.B);
        if (z5) {
            return;
        }
        J(aVar);
        for (q0 q0Var : this.f14315u) {
            q0Var.R();
        }
        if (this.G > 0) {
            ((t.a) com.google.android.exoplayer2.util.a.e(this.f14313s)).j(this);
        }
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void m(a aVar, long j6, long j7) {
        c1.x xVar;
        if (this.B == -9223372036854775807L && (xVar = this.A) != null) {
            boolean zF = xVar.f();
            long jM = M();
            long j8 = jM == Long.MIN_VALUE ? 0L : jM + 10000;
            this.B = j8;
            this.f14303g.q(j8, zF, this.C);
        }
        q2.g0 g0Var = aVar.f14323c;
        p pVar = new p(aVar.f14321a, aVar.f14331k, g0Var.r(), g0Var.s(), j6, j7, g0Var.q());
        this.f14300d.a(aVar.f14321a);
        this.f14301e.u(pVar, 1, -1, null, 0, null, aVar.f14330j, this.B);
        J(aVar);
        this.M = true;
        ((t.a) com.google.android.exoplayer2.util.a.e(this.f14313s)).j(this);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public d0.c k(a aVar, long j6, long j7, IOException iOException, int i6) {
        boolean z5;
        a aVar2;
        d0.c cVarH;
        J(aVar);
        q2.g0 g0Var = aVar.f14323c;
        p pVar = new p(aVar.f14321a, aVar.f14331k, g0Var.r(), g0Var.s(), j6, j7, g0Var.q());
        long jB = this.f14300d.b(new c0.a(pVar, new s(1, -1, null, 0, null, com.google.android.exoplayer2.p.b(aVar.f14330j), com.google.android.exoplayer2.p.b(this.B)), iOException, i6));
        if (jB == -9223372036854775807L) {
            cVarH = q2.d0.f12957g;
        } else {
            int iL = L();
            if (iL > this.L) {
                aVar2 = aVar;
                z5 = true;
            } else {
                z5 = false;
                aVar2 = aVar;
            }
            cVarH = I(aVar2, iL) ? q2.d0.h(z5, jB) : q2.d0.f12956f;
        }
        boolean z6 = !cVarH.c();
        this.f14301e.w(pVar, 1, -1, null, 0, null, aVar.f14330j, this.B, iOException, z6);
        if (z6) {
            this.f14300d.a(aVar.f14321a);
        }
        return cVarH;
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f14307m.j() && this.f14309o.c();
    }

    @Override // w1.q0.b
    public void b(com.google.android.exoplayer2.s0 s0Var) {
        this.f14312r.post(this.f14310p);
    }

    int b0(int i6, com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
        if (h0()) {
            return -3;
        }
        T(i6);
        int iN = this.f14315u[i6].N(t0Var, jVar, z5, this.M);
        if (iN == -3) {
            U(i6);
        }
        return iN;
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        H();
        if (!this.A.f()) {
            return 0L;
        }
        x.a aVarI = this.A.i(j6);
        return s1Var.a(j6, aVarI.f3376a.f3381a, aVarI.f3377b.f3381a);
    }

    public void c0() {
        if (this.f14318x) {
            for (q0 q0Var : this.f14315u) {
                q0Var.M();
            }
        }
        this.f14307m.m(this);
        this.f14312r.removeCallbacksAndMessages(null);
        this.f14313s = null;
        this.N = true;
    }

    @Override // w1.t, w1.s0
    public long d() {
        if (this.G == 0) {
            return Long.MIN_VALUE;
        }
        return f();
    }

    @Override // c1.k
    public c1.a0 e(int i6, int i7) {
        return a0(new d(i6, false));
    }

    @Override // w1.t, w1.s0
    public long f() {
        long jM;
        H();
        boolean[] zArr = this.f14320z.f14341b;
        if (this.M) {
            return Long.MIN_VALUE;
        }
        if (O()) {
            return this.J;
        }
        if (this.f14319y) {
            int length = this.f14315u.length;
            jM = Long.MAX_VALUE;
            for (int i6 = 0; i6 < length; i6++) {
                if (zArr[i6] && !this.f14315u[i6].G()) {
                    jM = Math.min(jM, this.f14315u[i6].w());
                }
            }
        } else {
            jM = Long.MAX_VALUE;
        }
        if (jM == Long.MAX_VALUE) {
            jM = M();
        }
        return jM == Long.MIN_VALUE ? this.I : jM;
    }

    int f0(int i6, long j6) {
        if (h0()) {
            return 0;
        }
        T(i6);
        q0 q0Var = this.f14315u[i6];
        int iB = q0Var.B(j6, this.M);
        q0Var.a0(iB);
        if (iB == 0) {
            U(i6);
        }
        return iB;
    }

    @Override // c1.k
    public void g() {
        this.f14317w = true;
        this.f14312r.post(this.f14310p);
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        if (this.M || this.f14307m.i() || this.K) {
            return false;
        }
        if (this.f14318x && this.G == 0) {
            return false;
        }
        boolean zD = this.f14309o.d();
        if (this.f14307m.j()) {
            return zD;
        }
        g0();
        return true;
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
    }

    @Override // q2.d0.f
    public void j() {
        for (q0 q0Var : this.f14315u) {
            q0Var.P();
        }
        this.f14308n.a();
    }

    @Override // w1.t
    public long l() {
        if (!this.F) {
            return -9223372036854775807L;
        }
        if (!this.M && L() <= this.L) {
            return -9223372036854775807L;
        }
        this.F = false;
        return this.I;
    }

    @Override // w1.t
    public y0 n() {
        H();
        return this.f14320z.f14340a;
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f14313s = aVar;
        this.f14309o.d();
        g0();
    }

    @Override // w1.t
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        o2.j jVar;
        H();
        e eVar = this.f14320z;
        y0 y0Var = eVar.f14340a;
        boolean[] zArr3 = eVar.f14342c;
        int i6 = this.G;
        int i7 = 0;
        for (int i8 = 0; i8 < jVarArr.length; i8++) {
            r0 r0Var = r0VarArr[i8];
            if (r0Var != null && (jVarArr[i8] == null || !zArr[i8])) {
                int i9 = ((c) r0Var).f14336a;
                com.google.android.exoplayer2.util.a.g(zArr3[i9]);
                this.G--;
                zArr3[i9] = false;
                r0VarArr[i8] = null;
            }
        }
        boolean z5 = !this.E ? j6 == 0 : i6 != 0;
        for (int i10 = 0; i10 < jVarArr.length; i10++) {
            if (r0VarArr[i10] == null && (jVar = jVarArr[i10]) != null) {
                com.google.android.exoplayer2.util.a.g(jVar.length() == 1);
                com.google.android.exoplayer2.util.a.g(jVar.f(0) == 0);
                int iF = y0Var.f(jVar.k());
                com.google.android.exoplayer2.util.a.g(!zArr3[iF]);
                this.G++;
                zArr3[iF] = true;
                r0VarArr[i10] = new c(iF);
                zArr2[i10] = true;
                if (!z5) {
                    q0 q0Var = this.f14315u[iF];
                    z5 = (q0Var.V(j6, true) || q0Var.z() == 0) ? false : true;
                }
            }
        }
        if (this.G == 0) {
            this.K = false;
            this.F = false;
            if (this.f14307m.j()) {
                q0[] q0VarArr = this.f14315u;
                int length = q0VarArr.length;
                while (i7 < length) {
                    q0VarArr[i7].o();
                    i7++;
                }
                this.f14307m.f();
            } else {
                q0[] q0VarArr2 = this.f14315u;
                int length2 = q0VarArr2.length;
                while (i7 < length2) {
                    q0VarArr2[i7].R();
                    i7++;
                }
            }
        } else if (z5) {
            j6 = u(j6);
            while (i7 < r0VarArr.length) {
                if (r0VarArr[i7] != null) {
                    zArr2[i7] = true;
                }
                i7++;
            }
        }
        this.E = true;
        return j6;
    }

    @Override // c1.k
    public void r(final c1.x xVar) {
        this.f14312r.post(new Runnable() { // from class: w1.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f14294a.R(xVar);
            }
        });
    }

    @Override // w1.t
    public void s() throws IOException {
        V();
        if (this.M && !this.f14318x) {
            throw new f1("Loading finished before preparation is complete.");
        }
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        H();
        if (O()) {
            return;
        }
        boolean[] zArr = this.f14320z.f14342c;
        int length = this.f14315u.length;
        for (int i6 = 0; i6 < length; i6++) {
            this.f14315u[i6].n(j6, z5, zArr[i6]);
        }
    }

    @Override // w1.t
    public long u(long j6) {
        H();
        boolean[] zArr = this.f14320z.f14341b;
        if (!this.A.f()) {
            j6 = 0;
        }
        this.F = false;
        this.I = j6;
        if (O()) {
            this.J = j6;
            return j6;
        }
        if (this.D != 7 && d0(zArr, j6)) {
            return j6;
        }
        this.K = false;
        this.J = j6;
        this.M = false;
        if (this.f14307m.j()) {
            this.f14307m.f();
        } else {
            this.f14307m.g();
            for (q0 q0Var : this.f14315u) {
                q0Var.R();
            }
        }
        return j6;
    }
}
