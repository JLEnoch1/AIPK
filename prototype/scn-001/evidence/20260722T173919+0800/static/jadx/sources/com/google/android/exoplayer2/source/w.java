package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import defpackage.a80;
import defpackage.bs0;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.d20;
import defpackage.eb2;
import defpackage.mf;
import defpackage.mp3;
import defpackage.my2;
import defpackage.n32;
import defpackage.nb3;
import defpackage.p54;
import defpackage.ps0;
import defpackage.sd3;
import defpackage.sv1;
import defpackage.t70;
import defpackage.td3;
import defpackage.u5;
import defpackage.w11;
import defpackage.x70;
import defpackage.xy3;
import defpackage.zy3;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
final class w implements n, ps0, Loader.b<a>, Loader.f, a0.d {
    private static final Map<String, String> M = L();
    private static final v0 N = new v0.b().U("icy").g0("application/x-icy").G();
    private boolean A;
    private boolean C;
    private boolean D;
    private int E;
    private boolean F;
    private long G;
    private boolean I;
    private int J;
    private boolean K;
    private boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f10012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x70 f10013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.i f10014c;
    private final com.google.android.exoplayer2.upstream.c d;
    private final p.a e;
    private final h.a f;
    private final b g;
    private final u5 h;

    @Nullable
    private final String i;
    private final long j;
    private final r l;

    @Nullable
    private n.a q;

    @Nullable
    private IcyHeaders r;
    private boolean u;
    private boolean v;
    private boolean w;
    private e x;
    private sd3 y;
    private final Loader k = new Loader("ProgressiveMediaPeriod");
    private final d20 m = new d20();
    private final Runnable n = new Runnable() { // from class: com.google.android.exoplayer2.source.s
        @Override // java.lang.Runnable
        public final void run() {
            this.f9984a.U();
        }
    };
    private final Runnable o = new Runnable() { // from class: com.google.android.exoplayer2.source.t
        @Override // java.lang.Runnable
        public final void run() {
            this.f10008a.R();
        }
    };
    private final Handler p = p54.w();
    private d[] t = new d[0];
    private a0[] s = new a0[0];
    private long H = -9223372036854775807L;
    private long z = -9223372036854775807L;
    private int B = 1;

    final class a implements Loader.e, k.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f10016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final mp3 f10017c;
        private final r d;
        private final ps0 e;
        private final d20 f;
        private volatile boolean h;
        private long j;

        @Nullable
        private cz3 l;
        private boolean m;
        private final my2 g = new my2();
        private boolean i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10015a = sv1.a();
        private com.google.android.exoplayer2.upstream.a k = i(0);

        public a(Uri uri, x70 x70Var, r rVar, ps0 ps0Var, d20 d20Var) {
            this.f10016b = uri;
            this.f10017c = new mp3(x70Var);
            this.d = rVar;
            this.e = ps0Var;
            this.f = d20Var;
        }

        private com.google.android.exoplayer2.upstream.a i(long j) {
            return new a.b().i(this.f10016b).h(j).f(w.this.i).b(6).e(w.M).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j, long j2) {
            this.g.f24436a = j;
            this.j = j2;
            this.i = true;
            this.m = false;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException {
            int iE = 0;
            while (iE == 0 && !this.h) {
                try {
                    long j = this.g.f24436a;
                    com.google.android.exoplayer2.upstream.a aVarI = i(j);
                    this.k = aVarI;
                    long jA = this.f10017c.a(aVarI);
                    if (jA != -1) {
                        jA += j;
                        w.this.Z();
                    }
                    long j2 = jA;
                    w.this.r = IcyHeaders.a(this.f10017c.d());
                    t70 kVar = this.f10017c;
                    if (w.this.r != null && w.this.r.f != -1) {
                        kVar = new k(this.f10017c, w.this.r.f, this);
                        cz3 cz3VarO = w.this.O();
                        this.l = cz3VarO;
                        cz3VarO.d(w.N);
                    }
                    long jD = j;
                    this.d.c(kVar, this.f10016b, this.f10017c.d(), j, j2, this.e);
                    if (w.this.r != null) {
                        this.d.b();
                    }
                    if (this.i) {
                        this.d.a(jD, this.j);
                        this.i = false;
                    }
                    while (true) {
                        long j3 = jD;
                        while (iE == 0 && !this.h) {
                            try {
                                this.f.a();
                                iE = this.d.e(this.g);
                                jD = this.d.d();
                                if (jD > w.this.j + j3) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f.c();
                        w.this.p.post(w.this.o);
                    }
                    if (iE == 1) {
                        iE = 0;
                    } else if (this.d.d() != -1) {
                        this.g.f24436a = this.d.d();
                    }
                    a80.a(this.f10017c);
                } catch (Throwable th) {
                    if (iE != 1 && this.d.d() != -1) {
                        this.g.f24436a = this.d.d();
                    }
                    a80.a(this.f10017c);
                    throw th;
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.k.a
        public void b(cq2 cq2Var) {
            long jMax = !this.m ? this.j : Math.max(w.this.N(true), this.j);
            int iA = cq2Var.a();
            cz3 cz3Var = (cz3) mf.e(this.l);
            cz3Var.a(cq2Var, iA);
            cz3Var.b(jMax, 1, iA, 0, null);
            this.m = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void c() {
            this.h = true;
        }
    }

    interface b {
        void j(long j, boolean z, boolean z2);
    }

    private final class c implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10018a;

        public c(int i) {
            this.f10018a = i;
        }

        @Override // defpackage.nb3
        public void a() throws IOException {
            w.this.Y(this.f10018a);
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            return w.this.e0(this.f10018a, w11Var, decoderInputBuffer, i);
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return w.this.Q(this.f10018a);
        }

        @Override // defpackage.nb3
        public int p(long j) {
            return w.this.i0(this.f10018a, j);
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10021b;

        public d(int i, boolean z) {
            this.f10020a = i;
            this.f10021b = z;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f10020a == dVar.f10020a && this.f10021b == dVar.f10021b;
        }

        public int hashCode() {
            return (this.f10020a * 31) + (this.f10021b ? 1 : 0);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final zy3 f10022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f10023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f10024c;
        public final boolean[] d;

        public e(zy3 zy3Var, boolean[] zArr) {
            this.f10022a = zy3Var;
            this.f10023b = zArr;
            int i = zy3Var.f28813a;
            this.f10024c = new boolean[i];
            this.d = new boolean[i];
        }
    }

    public w(Uri uri, x70 x70Var, r rVar, com.google.android.exoplayer2.drm.i iVar, h.a aVar, com.google.android.exoplayer2.upstream.c cVar, p.a aVar2, b bVar, u5 u5Var, @Nullable String str, int i) {
        this.f10012a = uri;
        this.f10013b = x70Var;
        this.f10014c = iVar;
        this.f = aVar;
        this.d = cVar;
        this.e = aVar2;
        this.g = bVar;
        this.h = u5Var;
        this.i = str;
        this.j = i;
        this.l = rVar;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private void J() {
        mf.g(this.v);
        mf.e(this.x);
        mf.e(this.y);
    }

    private boolean K(a aVar, int i) {
        sd3 sd3Var;
        if (this.F || !((sd3Var = this.y) == null || sd3Var.i() == -9223372036854775807L)) {
            this.J = i;
            return true;
        }
        if (this.v && !k0()) {
            this.I = true;
            return false;
        }
        this.D = this.v;
        this.G = 0L;
        this.J = 0;
        for (a0 a0Var : this.s) {
            a0Var.V();
        }
        aVar.j(0L, 0L);
        return true;
    }

    private static Map<String, String> L() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int M() {
        int iG = 0;
        for (a0 a0Var : this.s) {
            iG += a0Var.G();
        }
        return iG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long N(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.s.length; i++) {
            if (z || ((e) mf.e(this.x)).f10024c[i]) {
                jMax = Math.max(jMax, this.s[i].z());
            }
        }
        return jMax;
    }

    private boolean P() {
        return this.H != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R() {
        if (this.L) {
            return;
        }
        ((n.a) mf.e(this.q)).f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.F = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.L || this.v || !this.u || this.y == null) {
            return;
        }
        for (a0 a0Var : this.s) {
            if (a0Var.F() == null) {
                return;
            }
        }
        this.m.c();
        int length = this.s.length;
        xy3[] xy3VarArr = new xy3[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            v0 v0VarG = (v0) mf.e(this.s[i].F());
            String str = v0VarG.l;
            boolean zO = eb2.o(str);
            boolean z = zO || eb2.s(str);
            zArr[i] = z;
            this.w = z | this.w;
            IcyHeaders icyHeaders = this.r;
            if (icyHeaders != null) {
                if (zO || this.t[i].f10021b) {
                    Metadata metadata = v0VarG.j;
                    v0VarG = v0VarG.b().Z(metadata == null ? new Metadata(icyHeaders) : metadata.a(icyHeaders)).G();
                }
                if (zO && v0VarG.f == -1 && v0VarG.g == -1 && icyHeaders.f9575a != -1) {
                    v0VarG = v0VarG.b().I(icyHeaders.f9575a).G();
                }
            }
            xy3VarArr[i] = new xy3(Integer.toString(i), v0VarG.c(this.f10014c.a(v0VarG)));
        }
        this.x = new e(new zy3(xy3VarArr), zArr);
        this.v = true;
        ((n.a) mf.e(this.q)).k(this);
    }

    private void V(int i) {
        J();
        e eVar = this.x;
        boolean[] zArr = eVar.d;
        if (zArr[i]) {
            return;
        }
        v0 v0VarC = eVar.f10022a.b(i).c(0);
        this.e.i(eb2.k(v0VarC.l), v0VarC, 0, null, this.G);
        zArr[i] = true;
    }

    private void W(int i) {
        J();
        boolean[] zArr = this.x.f10023b;
        if (this.I && zArr[i]) {
            if (this.s[i].K(false)) {
                return;
            }
            this.H = 0L;
            this.I = false;
            this.D = true;
            this.G = 0L;
            this.J = 0;
            for (a0 a0Var : this.s) {
                a0Var.V();
            }
            ((n.a) mf.e(this.q)).f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        this.p.post(new Runnable() { // from class: com.google.android.exoplayer2.source.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f10009a.S();
            }
        });
    }

    private cz3 d0(d dVar) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (dVar.equals(this.t[i])) {
                return this.s[i];
            }
        }
        a0 a0VarK = a0.k(this.h, this.f10014c, this.f);
        a0VarK.d0(this);
        int i2 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.t, i2);
        dVarArr[length] = dVar;
        this.t = (d[]) p54.k(dVarArr);
        a0[] a0VarArr = (a0[]) Arrays.copyOf(this.s, i2);
        a0VarArr[length] = a0VarK;
        this.s = (a0[]) p54.k(a0VarArr);
        return a0VarK;
    }

    private boolean g0(boolean[] zArr, long j) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (!this.s[i].Z(j, false) && (zArr[i] || !this.w)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void T(sd3 sd3Var) {
        this.y = this.r == null ? sd3Var : new sd3.b(-9223372036854775807L);
        this.z = sd3Var.i();
        boolean z = !this.F && sd3Var.i() == -9223372036854775807L;
        this.A = z;
        this.B = z ? 7 : 1;
        this.g.j(this.z, sd3Var.h(), this.A);
        if (this.v) {
            return;
        }
        U();
    }

    private void j0() {
        a aVar = new a(this.f10012a, this.f10013b, this.l, this, this.m);
        if (this.v) {
            mf.g(P());
            long j = this.z;
            if (j != -9223372036854775807L && this.H > j) {
                this.K = true;
                this.H = -9223372036854775807L;
                return;
            }
            aVar.j(((sd3) mf.e(this.y)).f(this.H).f26159a.f26770b, this.H);
            for (a0 a0Var : this.s) {
                a0Var.b0(this.H);
            }
            this.H = -9223372036854775807L;
        }
        this.J = M();
        this.e.A(new sv1(aVar.f10015a, aVar.k, this.k.n(aVar, this, this.d.b(this.B))), 1, -1, null, 0, null, aVar.j, this.z);
    }

    private boolean k0() {
        return this.D || P();
    }

    cz3 O() {
        return d0(new d(0, true));
    }

    boolean Q(int i) {
        return !k0() && this.s[i].K(this.K);
    }

    void X() throws IOException {
        this.k.k(this.d.b(this.B));
    }

    void Y(int i) throws IOException {
        this.s[i].N();
        X();
    }

    @Override // com.google.android.exoplayer2.source.a0.d
    public void a(v0 v0Var) {
        this.p.post(this.n);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void i(a aVar, long j, long j2, boolean z) {
        mp3 mp3Var = aVar.f10017c;
        sv1 sv1Var = new sv1(aVar.f10015a, aVar.k, mp3Var.p(), mp3Var.q(), j, j2, mp3Var.h());
        this.d.d(aVar.f10015a);
        this.e.r(sv1Var, 1, -1, null, 0, null, aVar.j, this.z);
        if (z) {
            return;
        }
        for (a0 a0Var : this.s) {
            a0Var.V();
        }
        if (this.E > 0) {
            ((n.a) mf.e(this.q)).f(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.k.j() && this.m.d();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void k(a aVar, long j, long j2) {
        sd3 sd3Var;
        if (this.z == -9223372036854775807L && (sd3Var = this.y) != null) {
            boolean zH = sd3Var.h();
            long jN = N(true);
            long j3 = jN == Long.MIN_VALUE ? 0L : jN + ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            this.z = j3;
            this.g.j(j3, zH, this.A);
        }
        mp3 mp3Var = aVar.f10017c;
        sv1 sv1Var = new sv1(aVar.f10015a, aVar.k, mp3Var.p(), mp3Var.q(), j, j2, mp3Var.h());
        this.d.d(aVar.f10015a);
        this.e.u(sv1Var, 1, -1, null, 0, null, aVar.j, this.z);
        this.K = true;
        ((n.a) mf.e(this.q)).f(this);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return g();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public Loader.c o(a aVar, long j, long j2, IOException iOException, int i) {
        boolean z;
        a aVar2;
        Loader.c cVarH;
        mp3 mp3Var = aVar.f10017c;
        sv1 sv1Var = new sv1(aVar.f10015a, aVar.k, mp3Var.p(), mp3Var.q(), j, j2, mp3Var.h());
        long jA = this.d.a(new c.C0438c(sv1Var, new n32(1, -1, null, 0, null, p54.i1(aVar.j), p54.i1(this.z)), iOException, i));
        if (jA == -9223372036854775807L) {
            cVarH = Loader.g;
        } else {
            int iM = M();
            if (iM > this.J) {
                aVar2 = aVar;
                z = true;
            } else {
                z = false;
                aVar2 = aVar;
            }
            cVarH = K(aVar2, iM) ? Loader.h(z, jA) : Loader.f;
        }
        boolean z2 = !cVarH.c();
        this.e.w(sv1Var, 1, -1, null, 0, null, aVar.j, this.z, iOException, z2);
        if (z2) {
            this.d.d(aVar.f10015a);
        }
        return cVarH;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        J();
        if (!this.y.h()) {
            return 0L;
        }
        sd3.a aVarF = this.y.f(j);
        return td3Var.a(j, aVarF.f26159a.f26769a, aVarF.f26160b.f26769a);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        if (this.K || this.k.i() || this.I) {
            return false;
        }
        if (this.v && this.E == 0) {
            return false;
        }
        boolean zE = this.m.e();
        if (this.k.j()) {
            return zE;
        }
        j0();
        return true;
    }

    int e0(int i, w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (k0()) {
            return -3;
        }
        V(i);
        int iS = this.s[i].S(w11Var, decoderInputBuffer, i2, this.K);
        if (iS == -3) {
            W(i);
        }
        return iS;
    }

    @Override // defpackage.ps0
    public cz3 f(int i, int i2) {
        return d0(new d(i, false));
    }

    public void f0() {
        if (this.v) {
            for (a0 a0Var : this.s) {
                a0Var.R();
            }
        }
        this.k.m(this);
        this.p.removeCallbacksAndMessages(null);
        this.q = null;
        this.L = true;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        long jN;
        J();
        if (this.K || this.E == 0) {
            return Long.MIN_VALUE;
        }
        if (P()) {
            return this.H;
        }
        if (this.w) {
            int length = this.s.length;
            jN = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                e eVar = this.x;
                if (eVar.f10023b[i] && eVar.f10024c[i] && !this.s[i].J()) {
                    jN = Math.min(jN, this.s[i].z());
                }
            }
        } else {
            jN = Long.MAX_VALUE;
        }
        if (jN == LocationRequestCompat.PASSIVE_INTERVAL) {
            jN = N(false);
        }
        return jN == Long.MIN_VALUE ? this.G : jN;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
    }

    int i0(int i, long j) {
        if (k0()) {
            return 0;
        }
        V(i);
        a0 a0Var = this.s[i];
        int iE = a0Var.E(j, this.K);
        a0Var.e0(iE);
        if (iE == 0) {
            W(i);
        }
        return iE;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        bs0 bs0Var;
        J();
        e eVar = this.x;
        zy3 zy3Var = eVar.f10022a;
        boolean[] zArr3 = eVar.f10024c;
        int i = this.E;
        int i2 = 0;
        for (int i3 = 0; i3 < bs0VarArr.length; i3++) {
            nb3 nb3Var = nb3VarArr[i3];
            if (nb3Var != null && (bs0VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((c) nb3Var).f10018a;
                mf.g(zArr3[i4]);
                this.E--;
                zArr3[i4] = false;
                nb3VarArr[i3] = null;
            }
        }
        boolean z = !this.C ? j == 0 : i != 0;
        for (int i5 = 0; i5 < bs0VarArr.length; i5++) {
            if (nb3VarArr[i5] == null && (bs0Var = bs0VarArr[i5]) != null) {
                mf.g(bs0Var.length() == 1);
                mf.g(bs0Var.b(0) == 0);
                int iC = zy3Var.c(bs0Var.d());
                mf.g(!zArr3[iC]);
                this.E++;
                zArr3[iC] = true;
                nb3VarArr[i5] = new c(iC);
                zArr2[i5] = true;
                if (!z) {
                    a0 a0Var = this.s[iC];
                    z = (a0Var.Z(j, true) || a0Var.C() == 0) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.I = false;
            this.D = false;
            if (this.k.j()) {
                a0[] a0VarArr = this.s;
                int length = a0VarArr.length;
                while (i2 < length) {
                    a0VarArr[i2].r();
                    i2++;
                }
                this.k.f();
            } else {
                a0[] a0VarArr2 = this.s;
                int length2 = a0VarArr2.length;
                while (i2 < length2) {
                    a0VarArr2[i2].V();
                    i2++;
                }
            }
        } else if (z) {
            j = l(j);
            while (i2 < nb3VarArr.length) {
                if (nb3VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.C = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        J();
        boolean[] zArr = this.x.f10023b;
        if (!this.y.h()) {
            j = 0;
        }
        int i = 0;
        this.D = false;
        this.G = j;
        if (P()) {
            this.H = j;
            return j;
        }
        if (this.B != 7 && g0(zArr, j)) {
            return j;
        }
        this.I = false;
        this.H = j;
        this.K = false;
        if (this.k.j()) {
            a0[] a0VarArr = this.s;
            int length = a0VarArr.length;
            while (i < length) {
                a0VarArr[i].r();
                i++;
            }
            this.k.f();
        } else {
            this.k.g();
            a0[] a0VarArr2 = this.s;
            int length2 = a0VarArr2.length;
            while (i < length2) {
                a0VarArr2[i].V();
                i++;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        if (!this.D) {
            return -9223372036854775807L;
        }
        if (!this.K && M() <= this.J) {
            return -9223372036854775807L;
        }
        this.D = false;
        return this.G;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.q = aVar;
        this.m.e();
        j0();
    }

    @Override // defpackage.ps0
    public void p(final sd3 sd3Var) {
        this.p.post(new Runnable() { // from class: com.google.android.exoplayer2.source.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f10010a.T(sd3Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void q() {
        for (a0 a0Var : this.s) {
            a0Var.T();
        }
        this.l.release();
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        X();
        if (this.K && !this.v) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // defpackage.ps0
    public void s() {
        this.u = true;
        this.p.post(this.n);
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        J();
        return this.x.f10022a;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        J();
        if (P()) {
            return;
        }
        boolean[] zArr = this.x.f10024c;
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].q(j, z, zArr[i]);
        }
    }
}
