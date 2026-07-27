package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.t1;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.z0;
import com.google.android.exoplayer2.z1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import defpackage.bs0;
import defpackage.dr3;
import defpackage.gl3;
import defpackage.kz3;
import defpackage.lz3;
import defpackage.mf;
import defpackage.nb3;
import defpackage.ny3;
import defpackage.p54;
import defpackage.px;
import defpackage.qv1;
import defpackage.qv3;
import defpackage.qx2;
import defpackage.rc1;
import defpackage.td3;
import defpackage.x53;
import defpackage.xj;
import defpackage.y53;
import defpackage.yy1;
import defpackage.z5;
import defpackage.zy3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class u0 implements Handler.Callback, n.a, kz3.a, t1.d, i.a, z1.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private int J;

    @Nullable
    private h K;
    private long L;
    private int M;
    private boolean N;

    @Nullable
    private ExoPlaybackException O;
    private long P;
    private long Q = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c2[] f10049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<c2> f10050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x53[] f10051c;
    private final kz3 d;
    private final lz3 e;
    private final qv1 f;
    private final xj g;
    private final rc1 h;

    @Nullable
    private final HandlerThread i;
    private final Looper j;
    private final h2.d k;
    private final h2.b l;
    private final long m;
    private final boolean n;
    private final i o;
    private final ArrayList<d> p;
    private final px q;
    private final f r;
    private final e1 s;
    private final t1 t;
    private final y0 u;
    private final long v;
    private td3 w;
    private w1 x;
    private e y;
    private boolean z;

    class a implements c2.a {
        a() {
        }

        @Override // com.google.android.exoplayer2.c2.a
        public void a() {
            u0.this.H = true;
        }

        @Override // com.google.android.exoplayer2.c2.a
        public void b() {
            u0.this.h.j(2);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<t1.c> f10053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gl3 f10054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10055c;
        private final long d;

        /* synthetic */ b(List list, gl3 gl3Var, int i, long j, a aVar) {
            this(list, gl3Var, i, j);
        }

        private b(List<t1.c> list, gl3 gl3Var, int i, long j) {
            this.f10053a = list;
            this.f10054b = gl3Var;
            this.f10055c = i;
            this.d = j;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10058c;
        public final gl3 d;
    }

    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z1 f10059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f10061c;

        @Nullable
        public Object d;

        public d(z1 z1Var) {
            this.f10059a = z1Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.d;
            if ((obj == null) != (dVar.d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.f10060b - dVar.f10060b;
            return i != 0 ? i : p54.o(this.f10061c, dVar.f10061c);
        }

        public void c(int i, long j, Object obj) {
            this.f10060b = i;
            this.f10061c = j;
            this.d = obj;
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w1 f10063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10064c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;

        public e(w1 w1Var) {
            this.f10063b = w1Var;
        }

        public void b(int i) {
            this.f10062a |= i > 0;
            this.f10064c += i;
        }

        public void c(int i) {
            this.f10062a = true;
            this.f = true;
            this.g = i;
        }

        public void d(w1 w1Var) {
            this.f10062a |= this.f10063b != w1Var;
            this.f10063b = w1Var;
        }

        public void e(int i) {
            if (this.d && this.e != 5) {
                mf.a(i == 5);
                return;
            }
            this.f10062a = true;
            this.d = true;
            this.e = i;
        }
    }

    public interface f {
        void a(e eVar);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o.b f10065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10067c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public g(o.b bVar, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f10065a = bVar;
            this.f10066b = j;
            this.f10067c = j2;
            this.d = z;
            this.e = z2;
            this.f = z3;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2 f10068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10070c;

        public h(h2 h2Var, int i, long j) {
            this.f10068a = h2Var;
            this.f10069b = i;
            this.f10070c = j;
        }
    }

    public u0(c2[] c2VarArr, kz3 kz3Var, lz3 lz3Var, qv1 qv1Var, xj xjVar, int i, boolean z, z5 z5Var, td3 td3Var, y0 y0Var, long j, boolean z2, Looper looper, px pxVar, f fVar, qx2 qx2Var, Looper looper2) {
        this.r = fVar;
        this.f10049a = c2VarArr;
        this.d = kz3Var;
        this.e = lz3Var;
        this.f = qv1Var;
        this.g = xjVar;
        this.E = i;
        this.F = z;
        this.w = td3Var;
        this.u = y0Var;
        this.v = j;
        this.P = j;
        this.A = z2;
        this.q = pxVar;
        this.m = qv1Var.b();
        this.n = qv1Var.a();
        w1 w1VarJ = w1.j(lz3Var);
        this.x = w1VarJ;
        this.y = new e(w1VarJ);
        this.f10051c = new x53[c2VarArr.length];
        for (int i2 = 0; i2 < c2VarArr.length; i2++) {
            c2VarArr[i2].q(i2, qx2Var);
            this.f10051c[i2] = c2VarArr[i2].n();
        }
        this.o = new i(this, pxVar);
        this.p = new ArrayList<>();
        this.f10050b = Sets.h();
        this.k = new h2.d();
        this.l = new h2.b();
        kz3Var.b(this, xjVar);
        this.N = true;
        rc1 rc1VarB = pxVar.b(looper, null);
        this.s = new e1(z5Var, rc1VarB);
        this.t = new t1(this, z5Var, rc1VarB, qx2Var);
        if (looper2 != null) {
            this.i = null;
            this.j = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.i = handlerThread;
            handlerThread.start();
            this.j = handlerThread.getLooper();
        }
        this.h = pxVar.b(this.j, this);
    }

    private Pair<o.b, Long> A(h2 h2Var) {
        if (h2Var.u()) {
            return Pair.create(w1.k(), 0L);
        }
        Pair<Object, Long> pairN = h2Var.n(this.k, this.l, h2Var.e(this.F), -9223372036854775807L);
        o.b bVarB = this.s.B(h2Var, pairN.first, 0L);
        long jLongValue = ((Long) pairN.second).longValue();
        if (bVarB.b()) {
            h2Var.l(bVarB.f23244a, this.l);
            jLongValue = bVarB.f23246c == this.l.n(bVarB.f23245b) ? this.l.j() : 0L;
        }
        return Pair.create(bVarB, Long.valueOf(jLongValue));
    }

    private void B0(boolean z) throws ExoPlaybackException {
        o.b bVar = this.s.p().f.f9347a;
        long jE0 = E0(bVar, this.x.r, true, false);
        if (jE0 != this.x.r) {
            w1 w1Var = this.x;
            this.x = L(bVar, jE0, w1Var.f10253c, w1Var.d, z, 5);
        }
    }

    private long C() {
        return D(this.x.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab A[Catch: all -> 0x0147, TryCatch #1 {all -> 0x0147, blocks: (B:22:0x00a1, B:24:0x00ab, B:27:0x00b1, B:29:0x00b7, B:30:0x00ba, B:32:0x00c0, B:34:0x00ca, B:36:0x00d2, B:40:0x00da, B:42:0x00e4, B:44:0x00f4, B:48:0x00fe, B:52:0x0110, B:56:0x0119), top: B:74:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void C0(h hVar) throws Throwable {
        long jLongValue;
        long j;
        boolean z;
        o.b bVar;
        long j2;
        long j3;
        long j4;
        long jD;
        long j5;
        w1 w1Var;
        int i;
        this.y.b(1);
        Pair<Object, Long> pairX0 = x0(this.x.f10251a, hVar, true, this.E, this.F, this.k, this.l);
        try {
            if (pairX0 == null) {
                Pair<o.b, Long> pairA = A(this.x.f10251a);
                bVar = (o.b) pairA.first;
                jLongValue = ((Long) pairA.second).longValue();
                z = !this.x.f10251a.u();
                j = -9223372036854775807L;
            } else {
                Object obj = pairX0.first;
                jLongValue = ((Long) pairX0.second).longValue();
                long j6 = hVar.f10070c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                o.b bVarB = this.s.B(this.x.f10251a, obj, jLongValue);
                if (bVarB.b()) {
                    this.x.f10251a.l(bVarB.f23244a, this.l);
                    j2 = this.l.n(bVarB.f23245b) == bVarB.f23246c ? this.l.j() : 0L;
                    j3 = j6;
                    z = true;
                    bVar = bVarB;
                    if (!this.x.f10251a.u()) {
                        this.K = hVar;
                    } else {
                        if (pairX0 != null) {
                            if (bVar.equals(this.x.f10252b)) {
                                b1 b1VarP = this.s.p();
                                jD = (b1VarP == null || !b1VarP.d || j2 == 0) ? j2 : b1VarP.f9339a.d(j2, this.w);
                                if (p54.i1(jD) == p54.i1(this.x.r) && ((i = (w1Var = this.x).e) == 2 || i == 3)) {
                                    long j7 = w1Var.r;
                                    this.x = L(bVar, j7, j3, j7, z, 2);
                                    return;
                                }
                            } else {
                                jD = j2;
                            }
                            long jD0 = D0(bVar, jD, this.x.e == 4);
                            boolean z2 = (j2 != jD0) | z;
                            try {
                                w1 w1Var2 = this.x;
                                h2 h2Var = w1Var2.f10251a;
                                n1(h2Var, bVar, h2Var, w1Var2.f10252b, j3);
                                z = z2;
                                j5 = jD0;
                                this.x = L(bVar, j5, j3, j5, z, 2);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                z = z2;
                                j4 = jD0;
                                this.x = L(bVar, j4, j3, j4, z, 2);
                                throw th;
                            }
                        }
                        if (this.x.e != 1) {
                            Z0(4);
                        }
                        q0(false, true, false, true);
                    }
                    j5 = j2;
                    this.x = L(bVar, j5, j3, j5, z, 2);
                    return;
                }
                j = j6;
                z = hVar.f10070c == -9223372036854775807L;
                bVar = bVarB;
            }
            if (!this.x.f10251a.u()) {
            }
            j5 = j2;
            this.x = L(bVar, j5, j3, j5, z, 2);
            return;
        } catch (Throwable th2) {
            th = th2;
            j4 = j2;
        }
        j2 = jLongValue;
        j3 = j;
    }

    private long D(long j) {
        b1 b1VarJ = this.s.j();
        if (b1VarJ == null) {
            return 0L;
        }
        return Math.max(0L, j - b1VarJ.y(this.L));
    }

    private long D0(o.b bVar, long j, boolean z) throws ExoPlaybackException {
        return E0(bVar, j, this.s.p() != this.s.q(), z);
    }

    private void E(com.google.android.exoplayer2.source.n nVar) {
        if (this.s.v(nVar)) {
            this.s.y(this.L);
            V();
        }
    }

    private long E0(o.b bVar, long j, boolean z, boolean z2) throws ExoPlaybackException {
        i1();
        this.C = false;
        if (z2 || this.x.e == 3) {
            Z0(2);
        }
        b1 b1VarP = this.s.p();
        b1 b1VarJ = b1VarP;
        while (b1VarJ != null && !bVar.equals(b1VarJ.f.f9347a)) {
            b1VarJ = b1VarJ.j();
        }
        if (z || b1VarP != b1VarJ || (b1VarJ != null && b1VarJ.z(j) < 0)) {
            for (c2 c2Var : this.f10049a) {
                o(c2Var);
            }
            if (b1VarJ != null) {
                while (this.s.p() != b1VarJ) {
                    this.s.b();
                }
                this.s.z(b1VarJ);
                b1VarJ.x(1000000000000L);
                r();
            }
        }
        if (b1VarJ != null) {
            this.s.z(b1VarJ);
            if (!b1VarJ.d) {
                b1VarJ.f = b1VarJ.f.b(j);
            } else if (b1VarJ.e) {
                long jL = b1VarJ.f9339a.l(j);
                b1VarJ.f9339a.u(jL - this.m, this.n);
                j = jL;
            }
            s0(j);
            V();
        } else {
            this.s.f();
            s0(j);
        }
        G(false);
        this.h.j(2);
        return j;
    }

    private void F(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackExceptionCreateForSource = ExoPlaybackException.createForSource(iOException, i);
        b1 b1VarP = this.s.p();
        if (b1VarP != null) {
            exoPlaybackExceptionCreateForSource = exoPlaybackExceptionCreateForSource.copyWithMediaPeriodId(b1VarP.f.f9347a);
        }
        yy1.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForSource);
        h1(false, false);
        this.x = this.x.e(exoPlaybackExceptionCreateForSource);
    }

    private void F0(z1 z1Var) throws ExoPlaybackException {
        if (z1Var.f() == -9223372036854775807L) {
            G0(z1Var);
            return;
        }
        if (this.x.f10251a.u()) {
            this.p.add(new d(z1Var));
            return;
        }
        d dVar = new d(z1Var);
        h2 h2Var = this.x.f10251a;
        if (!u0(dVar, h2Var, h2Var, this.E, this.F, this.k, this.l)) {
            z1Var.j(false);
        } else {
            this.p.add(dVar);
            Collections.sort(this.p);
        }
    }

    private void G(boolean z) {
        b1 b1VarJ = this.s.j();
        o.b bVar = b1VarJ == null ? this.x.f10252b : b1VarJ.f.f9347a;
        boolean z2 = !this.x.k.equals(bVar);
        if (z2) {
            this.x = this.x.b(bVar);
        }
        w1 w1Var = this.x;
        w1Var.p = b1VarJ == null ? w1Var.r : b1VarJ.i();
        this.x.q = C();
        if ((z2 || z) && b1VarJ != null && b1VarJ.d) {
            k1(b1VarJ.n(), b1VarJ.o());
        }
    }

    private void G0(z1 z1Var) throws ExoPlaybackException {
        if (z1Var.c() != this.j) {
            this.h.d(15, z1Var).a();
            return;
        }
        n(z1Var);
        int i = this.x.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
    }

    private void H(h2 h2Var, boolean z) throws Throwable {
        boolean z2;
        g gVarW0 = w0(h2Var, this.x, this.K, this.s, this.E, this.F, this.k, this.l);
        o.b bVar = gVarW0.f10065a;
        long j = gVarW0.f10067c;
        boolean z3 = gVarW0.d;
        long jD0 = gVarW0.f10066b;
        boolean z4 = (this.x.f10252b.equals(bVar) && jD0 == this.x.r) ? false : true;
        h hVar = null;
        try {
            if (gVarW0.e) {
                if (this.x.e != 1) {
                    Z0(4);
                }
                q0(false, false, false, true);
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (z4) {
                z2 = false;
                if (!h2Var.u()) {
                    for (b1 b1VarP = this.s.p(); b1VarP != null; b1VarP = b1VarP.j()) {
                        if (b1VarP.f.f9347a.equals(bVar)) {
                            b1VarP.f = this.s.r(h2Var, b1VarP.f);
                            b1VarP.A();
                        }
                    }
                    jD0 = D0(bVar, jD0, z3);
                }
            } else {
                z2 = false;
                if (!this.s.F(h2Var, this.L, z())) {
                    B0(false);
                }
            }
            w1 w1Var = this.x;
            n1(h2Var, bVar, w1Var.f10251a, w1Var.f10252b, gVarW0.f ? jD0 : -9223372036854775807L);
            if (z4 || j != this.x.f10253c) {
                w1 w1Var2 = this.x;
                Object obj = w1Var2.f10252b.f23244a;
                h2 h2Var2 = w1Var2.f10251a;
                this.x = L(bVar, jD0, j, this.x.d, z4 && z && !h2Var2.u() && !h2Var2.l(obj, this.l).f, h2Var.f(obj) == -1 ? 4 : 3);
            }
            r0();
            v0(h2Var, this.x.f10251a);
            this.x = this.x.i(h2Var);
            if (!h2Var.u()) {
                this.K = null;
            }
            G(z2);
        } catch (Throwable th2) {
            th = th2;
            hVar = null;
            w1 w1Var3 = this.x;
            h hVar2 = hVar;
            n1(h2Var, bVar, w1Var3.f10251a, w1Var3.f10252b, gVarW0.f ? jD0 : -9223372036854775807L);
            if (z4 || j != this.x.f10253c) {
                w1 w1Var4 = this.x;
                Object obj2 = w1Var4.f10252b.f23244a;
                h2 h2Var3 = w1Var4.f10251a;
                this.x = L(bVar, jD0, j, this.x.d, z4 && z && !h2Var3.u() && !h2Var3.l(obj2, this.l).f, h2Var.f(obj2) == -1 ? 4 : 3);
            }
            r0();
            v0(h2Var, this.x.f10251a);
            this.x = this.x.i(h2Var);
            if (!h2Var.u()) {
                this.K = hVar2;
            }
            G(false);
            throw th;
        }
    }

    private void H0(final z1 z1Var) {
        Looper looperC = z1Var.c();
        if (looperC.getThread().isAlive()) {
            this.q.b(looperC, null).i(new Runnable() { // from class: com.google.android.exoplayer2.t0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10035a.U(z1Var);
                }
            });
        } else {
            yy1.i("TAG", "Trying to send message on a dead thread.");
            z1Var.j(false);
        }
    }

    private void I(com.google.android.exoplayer2.source.n nVar) throws ExoPlaybackException {
        if (this.s.v(nVar)) {
            b1 b1VarJ = this.s.j();
            b1VarJ.p(this.o.b().f10256a, this.x.f10251a);
            k1(b1VarJ.n(), b1VarJ.o());
            if (b1VarJ == this.s.p()) {
                s0(b1VarJ.f.f9348b);
                r();
                w1 w1Var = this.x;
                o.b bVar = w1Var.f10252b;
                long j = b1VarJ.f.f9348b;
                this.x = L(bVar, j, w1Var.f10253c, j, false, 5);
            }
            V();
        }
    }

    private void I0(long j) {
        for (c2 c2Var : this.f10049a) {
            if (c2Var.t() != null) {
                J0(c2Var, j);
            }
        }
    }

    private void J(x1 x1Var, float f2, boolean z, boolean z2) throws ExoPlaybackException {
        if (z) {
            if (z2) {
                this.y.b(1);
            }
            this.x = this.x.f(x1Var);
        }
        o1(x1Var.f10256a);
        for (c2 c2Var : this.f10049a) {
            if (c2Var != null) {
                c2Var.p(f2, x1Var.f10256a);
            }
        }
    }

    private void J0(c2 c2Var, long j) {
        c2Var.h();
        if (c2Var instanceof qv3) {
            ((qv3) c2Var).Z(j);
        }
    }

    private void K(x1 x1Var, boolean z) throws ExoPlaybackException {
        J(x1Var, x1Var.f10256a, true, z);
    }

    private void K0(boolean z, @Nullable AtomicBoolean atomicBoolean) {
        if (this.G != z) {
            this.G = z;
            if (!z) {
                for (c2 c2Var : this.f10049a) {
                    if (!Q(c2Var) && this.f10050b.remove(c2Var)) {
                        c2Var.reset();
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

    @CheckResult
    private w1 L(o.b bVar, long j, long j2, long j3, boolean z, int i) {
        List<Metadata> listOf;
        zy3 zy3Var;
        lz3 lz3Var;
        this.N = (!this.N && j == this.x.r && bVar.equals(this.x.f10252b)) ? false : true;
        r0();
        w1 w1Var = this.x;
        zy3 zy3Var2 = w1Var.h;
        lz3 lz3Var2 = w1Var.i;
        List<Metadata> list = w1Var.j;
        if (this.t.s()) {
            b1 b1VarP = this.s.p();
            zy3 zy3VarN = b1VarP == null ? zy3.d : b1VarP.n();
            lz3 lz3VarO = b1VarP == null ? this.e : b1VarP.o();
            ImmutableList<Metadata> immutableListV = v(lz3VarO.f24057c);
            if (b1VarP != null) {
                c1 c1Var = b1VarP.f;
                if (c1Var.f9349c != j2) {
                    b1VarP.f = c1Var.a(j2);
                }
            }
            zy3Var = zy3VarN;
            lz3Var = lz3VarO;
            listOf = immutableListV;
        } else if (bVar.equals(this.x.f10252b)) {
            listOf = list;
            zy3Var = zy3Var2;
            lz3Var = lz3Var2;
        } else {
            zy3Var = zy3.d;
            lz3Var = this.e;
            listOf = ImmutableList.of();
        }
        if (z) {
            this.y.e(i);
        }
        return this.x.c(bVar, j, j2, j3, C(), zy3Var, lz3Var, listOf);
    }

    private void L0(x1 x1Var) {
        this.h.l(16);
        this.o.d(x1Var);
    }

    private boolean M(c2 c2Var, b1 b1Var) {
        b1 b1VarJ = b1Var.j();
        return b1Var.f.f && b1VarJ.d && ((c2Var instanceof qv3) || (c2Var instanceof com.google.android.exoplayer2.metadata.a) || c2Var.u() >= b1VarJ.m());
    }

    private void M0(b bVar) throws Throwable {
        this.y.b(1);
        if (bVar.f10055c != -1) {
            this.K = new h(new a2(bVar.f10053a, bVar.f10054b), bVar.f10055c, bVar.d);
        }
        H(this.t.C(bVar.f10053a, bVar.f10054b), false);
    }

    private boolean N() {
        b1 b1VarQ = this.s.q();
        if (!b1VarQ.d) {
            return false;
        }
        int i = 0;
        while (true) {
            c2[] c2VarArr = this.f10049a;
            if (i >= c2VarArr.length) {
                return true;
            }
            c2 c2Var = c2VarArr[i];
            nb3 nb3Var = b1VarQ.f9341c[i];
            if (c2Var.t() != nb3Var || (nb3Var != null && !c2Var.g() && !M(c2Var, b1VarQ))) {
                break;
            }
            i++;
        }
        return false;
    }

    private static boolean O(boolean z, o.b bVar, long j, o.b bVar2, h2.b bVar3, long j2) {
        if (!z && j == j2 && bVar.f23244a.equals(bVar2.f23244a)) {
            return (bVar.b() && bVar3.t(bVar.f23245b)) ? (bVar3.k(bVar.f23245b, bVar.f23246c) == 4 || bVar3.k(bVar.f23245b, bVar.f23246c) == 2) ? false : true : bVar2.b() && bVar3.t(bVar2.f23245b);
        }
        return false;
    }

    private void O0(boolean z) {
        if (z == this.I) {
            return;
        }
        this.I = z;
        if (z || !this.x.o) {
            return;
        }
        this.h.j(2);
    }

    private boolean P() {
        b1 b1VarJ = this.s.j();
        return (b1VarJ == null || b1VarJ.k() == Long.MIN_VALUE) ? false : true;
    }

    private void P0(boolean z) throws ExoPlaybackException {
        this.A = z;
        r0();
        if (!this.B || this.s.q() == this.s.p()) {
            return;
        }
        B0(true);
        G(false);
    }

    private static boolean Q(c2 c2Var) {
        return c2Var.getState() != 0;
    }

    private boolean R() {
        b1 b1VarP = this.s.p();
        long j = b1VarP.f.e;
        return b1VarP.d && (j == -9223372036854775807L || this.x.r < j || !c1());
    }

    private void R0(boolean z, int i, boolean z2, int i2) throws ExoPlaybackException {
        this.y.b(z2 ? 1 : 0);
        this.y.c(i2);
        this.x = this.x.d(z, i);
        this.C = false;
        f0(z);
        if (!c1()) {
            i1();
            m1();
            return;
        }
        int i3 = this.x.e;
        if (i3 == 3) {
            f1();
            this.h.j(2);
        } else if (i3 == 2) {
            this.h.j(2);
        }
    }

    private static boolean S(w1 w1Var, h2.b bVar) {
        o.b bVar2 = w1Var.f10252b;
        h2 h2Var = w1Var.f10251a;
        return h2Var.u() || h2Var.l(bVar2.f23244a, bVar).f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean T() {
        return Boolean.valueOf(this.z);
    }

    private void T0(x1 x1Var) throws ExoPlaybackException {
        L0(x1Var);
        K(this.o.b(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(z1 z1Var) {
        try {
            n(z1Var);
        } catch (ExoPlaybackException e2) {
            yy1.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    private void V() {
        boolean zB1 = b1();
        this.D = zB1;
        if (zB1) {
            this.s.j().d(this.L);
        }
        j1();
    }

    private void V0(int i) throws ExoPlaybackException {
        this.E = i;
        if (!this.s.G(this.x.f10251a, i)) {
            B0(true);
        }
        G(false);
    }

    private void W() {
        this.y.d(this.x);
        if (this.y.f10062a) {
            this.r.a(this.y);
            this.y = new e(this.x);
        }
    }

    private void W0(td3 td3Var) {
        this.w = td3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0074, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void X(long j, long j2) throws ExoPlaybackException {
        d dVar;
        d dVar2;
        if (this.p.isEmpty() || this.x.f10252b.b()) {
            return;
        }
        if (this.N) {
            j--;
            this.N = false;
        }
        w1 w1Var = this.x;
        int iF = w1Var.f10251a.f(w1Var.f10252b.f23244a);
        int iMin = Math.min(this.M, this.p.size());
        if (iMin > 0) {
            dVar = this.p.get(iMin - 1);
            while (dVar != null) {
                int i = dVar.f10060b;
                if (i <= iF && (i != iF || dVar.f10061c <= j)) {
                    break;
                }
                iMin--;
                if (iMin > 0) {
                    dVar = this.p.get(iMin - 1);
                }
            }
            if (iMin < this.p.size()) {
                dVar2 = this.p.get(iMin);
                while (dVar2 != null && dVar2.d != null) {
                    int i2 = dVar2.f10060b;
                    if (i2 >= iF && (i2 != iF || dVar2.f10061c > j)) {
                        break;
                    }
                    iMin++;
                    if (iMin < this.p.size()) {
                        dVar2 = this.p.get(iMin);
                    }
                }
                while (dVar2 != null && dVar2.d != null && dVar2.f10060b == iF) {
                    long j3 = dVar2.f10061c;
                    if (j3 <= j || j3 > j2) {
                        break;
                    }
                    try {
                        G0(dVar2.f10059a);
                        if (dVar2.f10059a.b() || dVar2.f10059a.i()) {
                            this.p.remove(iMin);
                        } else {
                            iMin++;
                        }
                        dVar2 = iMin < this.p.size() ? this.p.get(iMin) : null;
                    } catch (Throwable th) {
                        if (dVar2.f10059a.b() || dVar2.f10059a.i()) {
                            this.p.remove(iMin);
                        }
                        throw th;
                    }
                }
                this.M = iMin;
                return;
            }
            dVar2 = null;
        }
        dVar = null;
    }

    private void X0(boolean z) throws ExoPlaybackException {
        this.F = z;
        if (!this.s.H(this.x.f10251a, z)) {
            B0(true);
        }
        G(false);
    }

    private void Y() throws ExoPlaybackException {
        c1 c1VarO;
        this.s.y(this.L);
        if (this.s.D() && (c1VarO = this.s.o(this.L, this.x)) != null) {
            b1 b1VarG = this.s.g(this.f10051c, this.d, this.f.d(), this.t, c1VarO, this.e);
            b1VarG.f9339a.n(this, c1VarO.f9348b);
            if (this.s.p() == b1VarG) {
                s0(c1VarO.f9348b);
            }
            G(false);
        }
        if (!this.D) {
            V();
        } else {
            this.D = P();
            j1();
        }
    }

    private void Y0(gl3 gl3Var) throws Throwable {
        this.y.b(1);
        H(this.t.D(gl3Var), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void Z() throws ExoPlaybackException {
        boolean z;
        boolean z2 = false;
        while (a1()) {
            if (z2) {
                W();
            }
            b1 b1Var = (b1) mf.e(this.s.b());
            if (this.x.f10252b.f23244a.equals(b1Var.f.f9347a.f23244a)) {
                o.b bVar = this.x.f10252b;
                if (bVar.f23245b == -1) {
                    o.b bVar2 = b1Var.f.f9347a;
                    z = bVar2.f23245b == -1 && bVar.e != bVar2.e;
                }
            }
            c1 c1Var = b1Var.f;
            o.b bVar3 = c1Var.f9347a;
            long j = c1Var.f9348b;
            this.x = L(bVar3, j, c1Var.f9349c, j, !z, 0);
            r0();
            m1();
            z2 = true;
        }
    }

    private void Z0(int i) {
        w1 w1Var = this.x;
        if (w1Var.e != i) {
            if (i != 2) {
                this.Q = -9223372036854775807L;
            }
            this.x = w1Var.g(i);
        }
    }

    private void a0() throws ExoPlaybackException {
        b1 b1VarQ = this.s.q();
        if (b1VarQ == null) {
            return;
        }
        int i = 0;
        if (b1VarQ.j() != null && !this.B) {
            if (N()) {
                if (b1VarQ.j().d || this.L >= b1VarQ.j().m()) {
                    lz3 lz3VarO = b1VarQ.o();
                    b1 b1VarC = this.s.c();
                    lz3 lz3VarO2 = b1VarC.o();
                    h2 h2Var = this.x.f10251a;
                    n1(h2Var, b1VarC.f.f9347a, h2Var, b1VarQ.f.f9347a, -9223372036854775807L);
                    if (b1VarC.d && b1VarC.f9339a.m() != -9223372036854775807L) {
                        I0(b1VarC.m());
                        return;
                    }
                    for (int i2 = 0; i2 < this.f10049a.length; i2++) {
                        boolean zC = lz3VarO.c(i2);
                        boolean zC2 = lz3VarO2.c(i2);
                        if (zC && !this.f10049a[i2].m()) {
                            boolean z = this.f10051c[i2].f() == -2;
                            y53 y53Var = lz3VarO.f24056b[i2];
                            y53 y53Var2 = lz3VarO2.f24056b[i2];
                            if (!zC2 || !y53Var2.equals(y53Var) || z) {
                                J0(this.f10049a[i2], b1VarC.m());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!b1VarQ.f.i && !this.B) {
            return;
        }
        while (true) {
            c2[] c2VarArr = this.f10049a;
            if (i >= c2VarArr.length) {
                return;
            }
            c2 c2Var = c2VarArr[i];
            nb3 nb3Var = b1VarQ.f9341c[i];
            if (nb3Var != null && c2Var.t() == nb3Var && c2Var.g()) {
                long j = b1VarQ.f.e;
                J0(c2Var, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : b1VarQ.l() + b1VarQ.f.e);
            }
            i++;
        }
    }

    private boolean a1() {
        b1 b1VarP;
        b1 b1VarJ;
        return c1() && !this.B && (b1VarP = this.s.p()) != null && (b1VarJ = b1VarP.j()) != null && this.L >= b1VarJ.m() && b1VarJ.g;
    }

    private void b0() throws ExoPlaybackException {
        b1 b1VarQ = this.s.q();
        if (b1VarQ == null || this.s.p() == b1VarQ || b1VarQ.g || !o0()) {
            return;
        }
        r();
    }

    private boolean b1() {
        if (!P()) {
            return false;
        }
        b1 b1VarJ = this.s.j();
        long jD = D(b1VarJ.k());
        long jY = b1VarJ == this.s.p() ? b1VarJ.y(this.L) : b1VarJ.y(this.L) - b1VarJ.f.f9348b;
        boolean zH = this.f.h(jY, jD, this.o.b().f10256a);
        if (zH || jD >= 500000) {
            return zH;
        }
        if (this.m <= 0 && !this.n) {
            return zH;
        }
        this.s.p().f9339a.u(this.x.r, false);
        return this.f.h(jY, jD, this.o.b().f10256a);
    }

    private void c0() throws Throwable {
        H(this.t.i(), true);
    }

    private boolean c1() {
        w1 w1Var = this.x;
        return w1Var.l && w1Var.m == 0;
    }

    private void d0(c cVar) throws Throwable {
        this.y.b(1);
        H(this.t.v(cVar.f10056a, cVar.f10057b, cVar.f10058c, cVar.d), false);
    }

    private boolean d1(boolean z) {
        if (this.J == 0) {
            return R();
        }
        if (!z) {
            return false;
        }
        w1 w1Var = this.x;
        if (!w1Var.g) {
            return true;
        }
        long jC = e1(w1Var.f10251a, this.s.p().f.f9347a) ? this.u.c() : -9223372036854775807L;
        b1 b1VarJ = this.s.j();
        return (b1VarJ.q() && b1VarJ.f.i) || (b1VarJ.f.f9347a.b() && !b1VarJ.d) || this.f.c(C(), this.o.b().f10256a, this.C, jC);
    }

    private void e0() {
        for (b1 b1VarP = this.s.p(); b1VarP != null; b1VarP = b1VarP.j()) {
            for (bs0 bs0Var : b1VarP.o().f24057c) {
                if (bs0Var != null) {
                    bs0Var.l();
                }
            }
        }
    }

    private boolean e1(h2 h2Var, o.b bVar) {
        if (bVar.b() || h2Var.u()) {
            return false;
        }
        h2Var.r(h2Var.l(bVar.f23244a, this.l).f9460c, this.k);
        if (!this.k.h()) {
            return false;
        }
        h2.d dVar = this.k;
        return dVar.i && dVar.f != -9223372036854775807L;
    }

    private void f0(boolean z) {
        for (b1 b1VarP = this.s.p(); b1VarP != null; b1VarP = b1VarP.j()) {
            for (bs0 bs0Var : b1VarP.o().f24057c) {
                if (bs0Var != null) {
                    bs0Var.n(z);
                }
            }
        }
    }

    private void f1() throws ExoPlaybackException {
        this.C = false;
        this.o.g();
        for (c2 c2Var : this.f10049a) {
            if (Q(c2Var)) {
                c2Var.start();
            }
        }
    }

    private void g0() {
        for (b1 b1VarP = this.s.p(); b1VarP != null; b1VarP = b1VarP.j()) {
            for (bs0 bs0Var : b1VarP.o().f24057c) {
                if (bs0Var != null) {
                    bs0Var.u();
                }
            }
        }
    }

    private void h1(boolean z, boolean z2) {
        q0(z || !this.G, false, true, false);
        this.y.b(z2 ? 1 : 0);
        this.f.e();
        Z0(1);
    }

    private void i1() throws ExoPlaybackException {
        this.o.h();
        for (c2 c2Var : this.f10049a) {
            if (Q(c2Var)) {
                t(c2Var);
            }
        }
    }

    private void j(b bVar, int i) throws Throwable {
        this.y.b(1);
        t1 t1Var = this.t;
        if (i == -1) {
            i = t1Var.q();
        }
        H(t1Var.f(i, bVar.f10053a, bVar.f10054b), false);
    }

    private void j0() {
        this.y.b(1);
        q0(false, false, false, true);
        this.f.onPrepared();
        Z0(this.x.f10251a.u() ? 4 : 2);
        this.t.w(this.g.c());
        this.h.j(2);
    }

    private void j1() {
        b1 b1VarJ = this.s.j();
        boolean z = this.D || (b1VarJ != null && b1VarJ.f9339a.b());
        w1 w1Var = this.x;
        if (z != w1Var.g) {
            this.x = w1Var.a(z);
        }
    }

    private void k1(zy3 zy3Var, lz3 lz3Var) {
        this.f.g(this.f10049a, zy3Var, lz3Var.f24057c);
    }

    private void l0() {
        q0(true, false, true, false);
        this.f.f();
        Z0(1);
        HandlerThread handlerThread = this.i;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.z = true;
            notifyAll();
        }
    }

    private void l1() throws ExoPlaybackException {
        if (this.x.f10251a.u() || !this.t.s()) {
            return;
        }
        Y();
        a0();
        b0();
        Z();
    }

    private void m() throws ExoPlaybackException {
        B0(true);
    }

    private void m0(int i, int i2, gl3 gl3Var) throws Throwable {
        this.y.b(1);
        H(this.t.A(i, i2, gl3Var), false);
    }

    private void m1() throws ExoPlaybackException {
        b1 b1VarP = this.s.p();
        if (b1VarP == null) {
            return;
        }
        long jM = b1VarP.d ? b1VarP.f9339a.m() : -9223372036854775807L;
        if (jM != -9223372036854775807L) {
            s0(jM);
            if (jM != this.x.r) {
                w1 w1Var = this.x;
                this.x = L(w1Var.f10252b, jM, w1Var.f10253c, jM, true, 5);
            }
        } else {
            long jI = this.o.i(b1VarP != this.s.q());
            this.L = jI;
            long jY = b1VarP.y(jI);
            X(this.x.r, jY);
            this.x.r = jY;
        }
        this.x.p = this.s.j().i();
        this.x.q = C();
        w1 w1Var2 = this.x;
        if (w1Var2.l && w1Var2.e == 3 && e1(w1Var2.f10251a, w1Var2.f10252b) && this.x.n.f10256a == 1.0f) {
            float fB = this.u.b(w(), C());
            if (this.o.b().f10256a != fB) {
                L0(this.x.n.d(fB));
                J(this.x.n, this.o.b().f10256a, false, false);
            }
        }
    }

    private void n(z1 z1Var) throws ExoPlaybackException {
        if (z1Var.i()) {
            return;
        }
        try {
            z1Var.g().j(z1Var.getType(), z1Var.e());
        } finally {
            z1Var.j(true);
        }
    }

    private void n1(h2 h2Var, o.b bVar, h2 h2Var2, o.b bVar2, long j) throws ExoPlaybackException {
        if (!e1(h2Var, bVar)) {
            x1 x1Var = bVar.b() ? x1.d : this.x.n;
            if (this.o.b().equals(x1Var)) {
                return;
            }
            L0(x1Var);
            J(this.x.n, x1Var.f10256a, false, false);
            return;
        }
        h2Var.r(h2Var.l(bVar.f23244a, this.l).f9460c, this.k);
        this.u.a((z0.g) p54.j(this.k.k));
        if (j != -9223372036854775807L) {
            this.u.e(y(h2Var, bVar.f23244a, j));
            return;
        }
        if (p54.c(!h2Var2.u() ? h2Var2.r(h2Var2.l(bVar2.f23244a, this.l).f9460c, this.k).f9461a : null, this.k.f9461a)) {
            return;
        }
        this.u.e(-9223372036854775807L);
    }

    private void o(c2 c2Var) throws ExoPlaybackException {
        if (Q(c2Var)) {
            this.o.a(c2Var);
            t(c2Var);
            c2Var.e();
            this.J--;
        }
    }

    private boolean o0() throws ExoPlaybackException {
        b1 b1VarQ = this.s.q();
        lz3 lz3VarO = b1VarQ.o();
        int i = 0;
        boolean z = false;
        while (true) {
            c2[] c2VarArr = this.f10049a;
            if (i >= c2VarArr.length) {
                return !z;
            }
            c2 c2Var = c2VarArr[i];
            if (Q(c2Var)) {
                boolean z2 = c2Var.t() != b1VarQ.f9341c[i];
                if (!lz3VarO.c(i) || z2) {
                    if (!c2Var.m()) {
                        c2Var.k(x(lz3VarO.f24057c[i]), b1VarQ.f9341c[i], b1VarQ.m(), b1VarQ.l());
                    } else if (c2Var.c()) {
                        o(c2Var);
                    } else {
                        z = true;
                    }
                }
            }
            i++;
        }
    }

    private void o1(float f2) {
        for (b1 b1VarP = this.s.p(); b1VarP != null; b1VarP = b1VarP.j()) {
            for (bs0 bs0Var : b1VarP.o().f24057c) {
                if (bs0Var != null) {
                    bs0Var.j(f2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p() throws ExoPlaybackException, IOException {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        long jA = this.q.a();
        this.h.l(2);
        l1();
        int i2 = this.x.e;
        if (i2 == 1 || i2 == 4) {
            return;
        }
        b1 b1VarP = this.s.p();
        if (b1VarP == null) {
            z0(jA, 10L);
            return;
        }
        ny3.a("doSomeWork");
        m1();
        if (b1VarP.d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            b1VarP.f9339a.u(this.x.r - this.m, this.n);
            int i3 = 0;
            z = true;
            z2 = true;
            while (true) {
                c2[] c2VarArr = this.f10049a;
                if (i3 >= c2VarArr.length) {
                    break;
                }
                c2 c2Var = c2VarArr[i3];
                if (Q(c2Var)) {
                    c2Var.s(this.L, jElapsedRealtime);
                    z = z && c2Var.c();
                    boolean z4 = b1VarP.f9341c[i3] != c2Var.t();
                    boolean z5 = z4 || (!z4 && c2Var.g()) || c2Var.isReady() || c2Var.c();
                    z2 = z2 && z5;
                    if (!z5) {
                        c2Var.l();
                    }
                }
                i3++;
            }
        } else {
            b1VarP.f9339a.r();
            z = true;
            z2 = true;
        }
        long j = b1VarP.f.e;
        boolean z6 = z && b1VarP.d && (j == -9223372036854775807L || j <= this.x.r);
        if (z6 && this.B) {
            this.B = false;
            R0(false, this.x.m, false, 5);
        }
        if (z6 && b1VarP.f.i) {
            Z0(4);
            i1();
        } else if (this.x.e == 2 && d1(z2)) {
            Z0(3);
            this.O = null;
            if (c1()) {
                f1();
            }
        } else if (this.x.e == 3 && (this.J != 0 ? !z2 : !R())) {
            this.C = c1();
            Z0(2);
            if (this.C) {
                g0();
                this.u.d();
            }
            i1();
        }
        if (this.x.e == 2) {
            int i4 = 0;
            while (true) {
                c2[] c2VarArr2 = this.f10049a;
                if (i4 >= c2VarArr2.length) {
                    break;
                }
                if (Q(c2VarArr2[i4]) && this.f10049a[i4].t() == b1VarP.f9341c[i4]) {
                    this.f10049a[i4].l();
                }
                i4++;
            }
            w1 w1Var = this.x;
            z3 = !w1Var.g && w1Var.q < 500000 && P();
        }
        if (!z3) {
            this.Q = -9223372036854775807L;
        } else if (this.Q == -9223372036854775807L) {
            this.Q = this.q.c();
        } else if (this.q.c() - this.Q >= 4000) {
            throw new IllegalStateException("Playback stuck buffering and not loading");
        }
        boolean z7 = c1() && this.x.e == 3;
        boolean z8 = this.I && this.H && z7;
        w1 w1Var2 = this.x;
        if (w1Var2.o != z8) {
            this.x = w1Var2.h(z8);
        }
        this.H = false;
        if (!z8 && (i = this.x.e) != 4) {
            if (z7 || i == 2) {
                z0(jA, 10L);
            } else if (i == 3 && this.J != 0) {
                z0(jA, 1000L);
            }
        }
        ny3.c();
    }

    private void p0() throws ExoPlaybackException {
        float f2 = this.o.b().f10256a;
        b1 b1VarQ = this.s.q();
        boolean z = true;
        for (b1 b1VarP = this.s.p(); b1VarP != null && b1VarP.d; b1VarP = b1VarP.j()) {
            lz3 lz3VarV = b1VarP.v(f2, this.x.f10251a);
            if (!lz3VarV.a(b1VarP.o())) {
                if (z) {
                    b1 b1VarP2 = this.s.p();
                    boolean z2 = this.s.z(b1VarP2);
                    boolean[] zArr = new boolean[this.f10049a.length];
                    long jB = b1VarP2.b(lz3VarV, this.x.r, z2, zArr);
                    w1 w1Var = this.x;
                    boolean z3 = (w1Var.e == 4 || jB == w1Var.r) ? false : true;
                    w1 w1Var2 = this.x;
                    this.x = L(w1Var2.f10252b, jB, w1Var2.f10253c, w1Var2.d, z3, 5);
                    if (z3) {
                        s0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f10049a.length];
                    int i = 0;
                    while (true) {
                        c2[] c2VarArr = this.f10049a;
                        if (i >= c2VarArr.length) {
                            break;
                        }
                        c2 c2Var = c2VarArr[i];
                        boolean zQ = Q(c2Var);
                        zArr2[i] = zQ;
                        nb3 nb3Var = b1VarP2.f9341c[i];
                        if (zQ) {
                            if (nb3Var != c2Var.t()) {
                                o(c2Var);
                            } else if (zArr[i]) {
                                c2Var.v(this.L);
                            }
                        }
                        i++;
                    }
                    s(zArr2);
                } else {
                    this.s.z(b1VarP);
                    if (b1VarP.d) {
                        b1VarP.a(lz3VarV, Math.max(b1VarP.f.f9348b, b1VarP.y(this.L)), false);
                    }
                }
                G(true);
                if (this.x.e != 4) {
                    V();
                    m1();
                    this.h.j(2);
                    return;
                }
                return;
            }
            if (b1VarP == b1VarQ) {
                z = false;
            }
        }
    }

    private synchronized void p1(dr3<Boolean> dr3Var, long j) {
        long jC = this.q.c() + j;
        boolean z = false;
        while (!dr3Var.get().booleanValue() && j > 0) {
            try {
                this.q.d();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jC - this.q.c();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private void q(int i, boolean z) throws ExoPlaybackException {
        c2 c2Var = this.f10049a[i];
        if (Q(c2Var)) {
            return;
        }
        b1 b1VarQ = this.s.q();
        boolean z2 = b1VarQ == this.s.p();
        lz3 lz3VarO = b1VarQ.o();
        y53 y53Var = lz3VarO.f24056b[i];
        v0[] v0VarArrX = x(lz3VarO.f24057c[i]);
        boolean z3 = c1() && this.x.e == 3;
        boolean z4 = !z && z3;
        this.J++;
        this.f10050b.add(c2Var);
        c2Var.i(y53Var, v0VarArrX, b1VarQ.f9341c[i], this.L, z4, z2, b1VarQ.m(), b1VarQ.l());
        c2Var.j(11, new a());
        this.o.c(c2Var);
        if (z3) {
            c2Var.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[PHI: r4 r5 r7
      0x00a6: PHI (r4v3 com.google.android.exoplayer2.source.o$b) = (r4v2 com.google.android.exoplayer2.source.o$b), (r4v8 com.google.android.exoplayer2.source.o$b) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r5v2 long) = (r5v1 long), (r5v4 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void q0(boolean z, boolean z2, boolean z3, boolean z4) {
        o.b bVar;
        long j;
        boolean z5;
        this.h.l(2);
        this.O = null;
        this.C = false;
        this.o.h();
        this.L = 1000000000000L;
        for (c2 c2Var : this.f10049a) {
            try {
                o(c2Var);
            } catch (ExoPlaybackException | RuntimeException e2) {
                yy1.d("ExoPlayerImplInternal", "Disable failed.", e2);
            }
        }
        if (z) {
            for (c2 c2Var2 : this.f10049a) {
                if (this.f10050b.remove(c2Var2)) {
                    try {
                        c2Var2.reset();
                    } catch (RuntimeException e3) {
                        yy1.d("ExoPlayerImplInternal", "Reset failed.", e3);
                    }
                }
            }
        }
        this.J = 0;
        w1 w1Var = this.x;
        o.b bVar2 = w1Var.f10252b;
        long jLongValue = w1Var.r;
        long j2 = (this.x.f10252b.b() || S(this.x, this.l)) ? this.x.f10253c : this.x.r;
        if (z2) {
            this.K = null;
            Pair<o.b, Long> pairA = A(this.x.f10251a);
            bVar2 = (o.b) pairA.first;
            jLongValue = ((Long) pairA.second).longValue();
            j2 = -9223372036854775807L;
            if (bVar2.equals(this.x.f10252b)) {
                bVar = bVar2;
                j = jLongValue;
                z5 = false;
            } else {
                z5 = true;
                bVar = bVar2;
                j = jLongValue;
            }
        }
        this.s.f();
        this.D = false;
        w1 w1Var2 = this.x;
        h2 h2Var = w1Var2.f10251a;
        int i = w1Var2.e;
        ExoPlaybackException exoPlaybackException = z4 ? null : w1Var2.f;
        zy3 zy3Var = z5 ? zy3.d : w1Var2.h;
        lz3 lz3Var = z5 ? this.e : w1Var2.i;
        List listOf = z5 ? ImmutableList.of() : w1Var2.j;
        w1 w1Var3 = this.x;
        this.x = new w1(h2Var, bVar, j2, j, i, exoPlaybackException, false, zy3Var, lz3Var, listOf, bVar, w1Var3.l, w1Var3.m, w1Var3.n, j, 0L, j, false);
        if (z3) {
            this.t.y();
        }
    }

    private void r() throws ExoPlaybackException {
        s(new boolean[this.f10049a.length]);
    }

    private void r0() {
        b1 b1VarP = this.s.p();
        this.B = b1VarP != null && b1VarP.f.h && this.A;
    }

    private void s(boolean[] zArr) throws ExoPlaybackException {
        b1 b1VarQ = this.s.q();
        lz3 lz3VarO = b1VarQ.o();
        for (int i = 0; i < this.f10049a.length; i++) {
            if (!lz3VarO.c(i) && this.f10050b.remove(this.f10049a[i])) {
                this.f10049a[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f10049a.length; i2++) {
            if (lz3VarO.c(i2)) {
                q(i2, zArr[i2]);
            }
        }
        b1VarQ.g = true;
    }

    private void s0(long j) throws ExoPlaybackException {
        b1 b1VarP = this.s.p();
        long jZ = b1VarP == null ? j + 1000000000000L : b1VarP.z(j);
        this.L = jZ;
        this.o.e(jZ);
        for (c2 c2Var : this.f10049a) {
            if (Q(c2Var)) {
                c2Var.v(this.L);
            }
        }
        e0();
    }

    private void t(c2 c2Var) {
        if (c2Var.getState() == 2) {
            c2Var.stop();
        }
    }

    private static void t0(h2 h2Var, d dVar, h2.d dVar2, h2.b bVar) {
        int i = h2Var.r(h2Var.l(dVar.d, bVar).f9460c, dVar2).p;
        Object obj = h2Var.k(i, bVar, true).f9459b;
        long j = bVar.d;
        dVar.c(i, j != -9223372036854775807L ? j - 1 : LocationRequestCompat.PASSIVE_INTERVAL, obj);
    }

    private static boolean u0(d dVar, h2 h2Var, h2 h2Var2, int i, boolean z, h2.d dVar2, h2.b bVar) {
        Object obj = dVar.d;
        if (obj == null) {
            Pair<Object, Long> pairX0 = x0(h2Var, new h(dVar.f10059a.h(), dVar.f10059a.d(), dVar.f10059a.f() == Long.MIN_VALUE ? -9223372036854775807L : p54.E0(dVar.f10059a.f())), false, i, z, dVar2, bVar);
            if (pairX0 == null) {
                return false;
            }
            dVar.c(h2Var.f(pairX0.first), ((Long) pairX0.second).longValue(), pairX0.first);
            if (dVar.f10059a.f() == Long.MIN_VALUE) {
                t0(h2Var, dVar, dVar2, bVar);
            }
            return true;
        }
        int iF = h2Var.f(obj);
        if (iF == -1) {
            return false;
        }
        if (dVar.f10059a.f() == Long.MIN_VALUE) {
            t0(h2Var, dVar, dVar2, bVar);
            return true;
        }
        dVar.f10060b = iF;
        h2Var2.l(dVar.d, bVar);
        if (bVar.f && h2Var2.r(bVar.f9460c, dVar2).o == h2Var2.f(dVar.d)) {
            Pair<Object, Long> pairN = h2Var.n(dVar2, bVar, h2Var.l(dVar.d, bVar).f9460c, dVar.f10061c + bVar.q());
            dVar.c(h2Var.f(pairN.first), ((Long) pairN.second).longValue(), pairN.first);
        }
        return true;
    }

    private ImmutableList<Metadata> v(bs0[] bs0VarArr) {
        ImmutableList.a aVar = new ImmutableList.a();
        boolean z = false;
        for (bs0 bs0Var : bs0VarArr) {
            if (bs0Var != null) {
                Metadata metadata = bs0Var.a(0).j;
                if (metadata == null) {
                    aVar.a(new Metadata(new Metadata.Entry[0]));
                } else {
                    aVar.a(metadata);
                    z = true;
                }
            }
        }
        return z ? aVar.l() : ImmutableList.of();
    }

    private void v0(h2 h2Var, h2 h2Var2) {
        if (h2Var.u() && h2Var2.u()) {
            return;
        }
        for (int size = this.p.size() - 1; size >= 0; size--) {
            if (!u0(this.p.get(size), h2Var, h2Var2, this.E, this.F, this.k, this.l)) {
                this.p.get(size).f10059a.j(false);
                this.p.remove(size);
            }
        }
        Collections.sort(this.p);
    }

    private long w() {
        w1 w1Var = this.x;
        return y(w1Var.f10251a, w1Var.f10252b.f23244a, w1Var.r);
    }

    private static g w0(h2 h2Var, w1 w1Var, @Nullable h hVar, e1 e1Var, int i, boolean z, h2.d dVar, h2.b bVar) {
        int i2;
        o.b bVar2;
        long jLongValue;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int iE;
        int iE2;
        boolean z5;
        e1 e1Var2;
        long j;
        int i4;
        boolean z6;
        int iE3;
        boolean z7;
        boolean z8;
        if (h2Var.u()) {
            return new g(w1.k(), 0L, -9223372036854775807L, false, true, false);
        }
        o.b bVar3 = w1Var.f10252b;
        Object obj = bVar3.f23244a;
        boolean zS = S(w1Var, bVar);
        long j2 = (w1Var.f10252b.b() || zS) ? w1Var.f10253c : w1Var.r;
        if (hVar != null) {
            i2 = -1;
            Pair<Object, Long> pairX0 = x0(h2Var, hVar, true, i, z, dVar, bVar);
            if (pairX0 == null) {
                iE3 = h2Var.e(z);
                jLongValue = j2;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (hVar.f10070c == -9223372036854775807L) {
                    iE3 = h2Var.l(pairX0.first, bVar).f9460c;
                    jLongValue = j2;
                    z6 = false;
                } else {
                    obj = pairX0.first;
                    jLongValue = ((Long) pairX0.second).longValue();
                    z6 = true;
                    iE3 = -1;
                }
                z7 = w1Var.e == 4;
                z8 = false;
            }
            z4 = z6;
            z2 = z7;
            z3 = z8;
            i3 = iE3;
            bVar2 = bVar3;
        } else {
            i2 = -1;
            if (w1Var.f10251a.u()) {
                iE = h2Var.e(z);
            } else if (h2Var.f(obj) == -1) {
                Object objY0 = y0(dVar, bVar, i, z, obj, w1Var.f10251a, h2Var);
                if (objY0 == null) {
                    iE2 = h2Var.e(z);
                    z5 = true;
                } else {
                    iE2 = h2Var.l(objY0, bVar).f9460c;
                    z5 = false;
                }
                i3 = iE2;
                z3 = z5;
                jLongValue = j2;
                bVar2 = bVar3;
                z2 = false;
                z4 = false;
            } else if (j2 == -9223372036854775807L) {
                iE = h2Var.l(obj, bVar).f9460c;
            } else if (zS) {
                bVar2 = bVar3;
                w1Var.f10251a.l(bVar2.f23244a, bVar);
                if (w1Var.f10251a.r(bVar.f9460c, dVar).o == w1Var.f10251a.f(bVar2.f23244a)) {
                    Pair<Object, Long> pairN = h2Var.n(dVar, bVar, h2Var.l(obj, bVar).f9460c, j2 + bVar.q());
                    obj = pairN.first;
                    jLongValue = ((Long) pairN.second).longValue();
                } else {
                    jLongValue = j2;
                }
                i3 = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                bVar2 = bVar3;
                jLongValue = j2;
                i3 = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            i3 = iE;
            jLongValue = j2;
            bVar2 = bVar3;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (i3 != i2) {
            Pair<Object, Long> pairN2 = h2Var.n(dVar, bVar, i3, -9223372036854775807L);
            obj = pairN2.first;
            jLongValue = ((Long) pairN2.second).longValue();
            e1Var2 = e1Var;
            j = -9223372036854775807L;
        } else {
            e1Var2 = e1Var;
            j = jLongValue;
        }
        o.b bVarB = e1Var2.B(h2Var, obj, jLongValue);
        int i5 = bVarB.e;
        boolean z9 = bVar2.f23244a.equals(obj) && !bVar2.b() && !bVarB.b() && (i5 == i2 || ((i4 = bVar2.e) != i2 && i5 >= i4));
        o.b bVar4 = bVar2;
        boolean zO = O(zS, bVar2, j2, bVarB, h2Var.l(obj, bVar), j);
        if (z9 || zO) {
            bVarB = bVar4;
        }
        if (bVarB.b()) {
            if (bVarB.equals(bVar4)) {
                jLongValue = w1Var.r;
            } else {
                h2Var.l(bVarB.f23244a, bVar);
                jLongValue = bVarB.f23246c == bVar.n(bVarB.f23245b) ? bVar.j() : 0L;
            }
        }
        return new g(bVarB, jLongValue, j, z2, z3, z4);
    }

    private static v0[] x(bs0 bs0Var) {
        int length = bs0Var != null ? bs0Var.length() : 0;
        v0[] v0VarArr = new v0[length];
        for (int i = 0; i < length; i++) {
            v0VarArr[i] = bs0Var.a(i);
        }
        return v0VarArr;
    }

    @Nullable
    private static Pair<Object, Long> x0(h2 h2Var, h hVar, boolean z, int i, boolean z2, h2.d dVar, h2.b bVar) {
        Pair<Object, Long> pairN;
        Object objY0;
        h2 h2Var2 = hVar.f10068a;
        if (h2Var.u()) {
            return null;
        }
        h2 h2Var3 = h2Var2.u() ? h2Var : h2Var2;
        try {
            pairN = h2Var3.n(dVar, bVar, hVar.f10069b, hVar.f10070c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (h2Var.equals(h2Var3)) {
            return pairN;
        }
        if (h2Var.f(pairN.first) != -1) {
            return (h2Var3.l(pairN.first, bVar).f && h2Var3.r(bVar.f9460c, dVar).o == h2Var3.f(pairN.first)) ? h2Var.n(dVar, bVar, h2Var.l(pairN.first, bVar).f9460c, hVar.f10070c) : pairN;
        }
        if (z && (objY0 = y0(dVar, bVar, i, z2, pairN.first, h2Var3, h2Var)) != null) {
            return h2Var.n(dVar, bVar, h2Var.l(objY0, bVar).f9460c, -9223372036854775807L);
        }
        return null;
    }

    private long y(h2 h2Var, Object obj, long j) {
        h2Var.r(h2Var.l(obj, this.l).f9460c, this.k);
        h2.d dVar = this.k;
        if (dVar.f != -9223372036854775807L && dVar.h()) {
            h2.d dVar2 = this.k;
            if (dVar2.i) {
                return p54.E0(dVar2.c() - this.k.f) - (j + this.l.q());
            }
        }
        return -9223372036854775807L;
    }

    @Nullable
    static Object y0(h2.d dVar, h2.b bVar, int i, boolean z, Object obj, h2 h2Var, h2 h2Var2) {
        int iF = h2Var.f(obj);
        int iM = h2Var.m();
        int iH = iF;
        int iF2 = -1;
        for (int i2 = 0; i2 < iM && iF2 == -1; i2++) {
            iH = h2Var.h(iH, bVar, dVar, i, z);
            if (iH == -1) {
                break;
            }
            iF2 = h2Var2.f(h2Var.q(iH));
        }
        if (iF2 == -1) {
            return null;
        }
        return h2Var2.q(iF2);
    }

    private long z() {
        b1 b1VarQ = this.s.q();
        if (b1VarQ == null) {
            return 0L;
        }
        long jL = b1VarQ.l();
        if (!b1VarQ.d) {
            return jL;
        }
        int i = 0;
        while (true) {
            c2[] c2VarArr = this.f10049a;
            if (i >= c2VarArr.length) {
                return jL;
            }
            if (Q(c2VarArr[i]) && this.f10049a[i].t() == b1VarQ.f9341c[i]) {
                long jU = this.f10049a[i].u();
                if (jU == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jL = Math.max(jU, jL);
            }
            i++;
        }
    }

    private void z0(long j, long j2) {
        this.h.k(2, j + j2);
    }

    public void A0(h2 h2Var, int i, long j) {
        this.h.d(3, new h(h2Var, i, j)).a();
    }

    public Looper B() {
        return this.j;
    }

    public void N0(List<t1.c> list, int i, long j, gl3 gl3Var) {
        this.h.d(17, new b(list, gl3Var, i, j, null)).a();
    }

    public void Q0(boolean z, int i) {
        this.h.g(1, z ? 1 : 0, i).a();
    }

    public void S0(x1 x1Var) {
        this.h.d(4, x1Var).a();
    }

    public void U0(int i) {
        this.h.g(11, i, 0).a();
    }

    @Override // kz3.a
    public void a() {
        this.h.j(10);
    }

    @Override // com.google.android.exoplayer2.t1.d
    public void b() {
        this.h.j(22);
    }

    @Override // com.google.android.exoplayer2.z1.a
    public synchronized void c(z1 z1Var) {
        if (!this.z && this.j.getThread().isAlive()) {
            this.h.d(14, z1Var).a();
            return;
        }
        yy1.i("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        z1Var.j(false);
    }

    public void g1() {
        this.h.a(6).a();
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void f(com.google.android.exoplayer2.source.n nVar) {
        this.h.d(9, nVar).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        b1 b1VarQ;
        try {
            switch (message.what) {
                case 0:
                    j0();
                    break;
                case 1:
                    R0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    p();
                    break;
                case 3:
                    C0((h) message.obj);
                    break;
                case 4:
                    T0((x1) message.obj);
                    break;
                case 5:
                    W0((td3) message.obj);
                    break;
                case 6:
                    h1(false, true);
                    break;
                case 7:
                    l0();
                    return true;
                case 8:
                    I((com.google.android.exoplayer2.source.n) message.obj);
                    break;
                case 9:
                    E((com.google.android.exoplayer2.source.n) message.obj);
                    break;
                case 10:
                    p0();
                    break;
                case 11:
                    V0(message.arg1);
                    break;
                case 12:
                    X0(message.arg1 != 0);
                    break;
                case 13:
                    K0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    F0((z1) message.obj);
                    break;
                case 15:
                    H0((z1) message.obj);
                    break;
                case 16:
                    K((x1) message.obj, false);
                    break;
                case 17:
                    M0((b) message.obj);
                    break;
                case 18:
                    j((b) message.obj, message.arg1);
                    break;
                case 19:
                    d0((c) message.obj);
                    break;
                case 20:
                    m0(message.arg1, message.arg2, (gl3) message.obj);
                    break;
                case 21:
                    Y0((gl3) message.obj);
                    break;
                case 22:
                    c0();
                    break;
                case 23:
                    P0(message.arg1 != 0);
                    break;
                case 24:
                    O0(message.arg1 == 1);
                    break;
                case 25:
                    m();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e2) {
            e = e2;
            if (e.type == 1 && (b1VarQ = this.s.q()) != null) {
                e = e.copyWithMediaPeriodId(b1VarQ.f.f9347a);
            }
            if (e.isRecoverable && this.O == null) {
                yy1.j("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.O = e;
                rc1 rc1Var = this.h;
                rc1Var.h(rc1Var.d(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.O;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.O;
                }
                yy1.d("ExoPlayerImplInternal", "Playback error", e);
                h1(true, false);
                this.x = this.x.e(e);
            }
        } catch (ParserException e3) {
            int i = e3.dataType;
            if (i == 1) {
                i = e3.contentIsMalformed ? 3001 : 3003;
            } else if (i == 4) {
                i = e3.contentIsMalformed ? 3002 : 3004;
            }
            F(e3, i);
        } catch (DrmSession.DrmSessionException e4) {
            F(e4, e4.errorCode);
        } catch (BehindLiveWindowException e5) {
            F(e5, 1002);
        } catch (DataSourceException e6) {
            F(e6, e6.reason);
        } catch (IOException e7) {
            F(e7, 2000);
        } catch (RuntimeException e8) {
            ExoPlaybackException exoPlaybackExceptionCreateForUnexpected = ExoPlaybackException.createForUnexpected(e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? 1004 : 1000);
            yy1.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionCreateForUnexpected);
            h1(true, false);
            this.x = this.x.e(exoPlaybackExceptionCreateForUnexpected);
        }
        W();
        return true;
    }

    public void i0() {
        this.h.a(0).a();
    }

    @Override // com.google.android.exoplayer2.source.n.a
    public void k(com.google.android.exoplayer2.source.n nVar) {
        this.h.d(8, nVar).a();
    }

    public synchronized boolean k0() {
        if (!this.z && this.j.getThread().isAlive()) {
            this.h.j(7);
            p1(new dr3() { // from class: com.google.android.exoplayer2.s0
                @Override // defpackage.dr3
                public final Object get() {
                    return this.f9676a.T();
                }
            }, this.v);
            return this.z;
        }
        return true;
    }

    public void l(int i, List<t1.c> list, gl3 gl3Var) {
        this.h.c(18, i, 0, new b(list, gl3Var, -1, -9223372036854775807L, null)).a();
    }

    public void n0(int i, int i2, gl3 gl3Var) {
        this.h.c(20, i, i2, gl3Var).a();
    }

    @Override // com.google.android.exoplayer2.i.a
    public void onPlaybackParametersChanged(x1 x1Var) {
        this.h.d(16, x1Var).a();
    }

    public void u(long j) {
        this.P = j;
    }
}
