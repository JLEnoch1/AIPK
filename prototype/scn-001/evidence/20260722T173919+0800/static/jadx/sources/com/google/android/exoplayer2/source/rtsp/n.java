package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.rtsp.b;
import com.google.android.exoplayer2.source.rtsp.d;
import com.google.android.exoplayer2.source.rtsp.j;
import com.google.android.exoplayer2.source.rtsp.t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.bs0;
import defpackage.cz3;
import defpackage.mf;
import defpackage.nb3;
import defpackage.p54;
import defpackage.ps0;
import defpackage.sd3;
import defpackage.td3;
import defpackage.u5;
import defpackage.w11;
import defpackage.xy3;
import defpackage.zy3;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes3.dex */
final class n implements com.google.android.exoplayer2.source.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u5 f9933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f9934b = p54.w();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9935c;
    private final j d;
    private final List<e> e;
    private final List<d> f;
    private final c g;
    private final b.a h;
    private n.a i;
    private ImmutableList<xy3> j;

    @Nullable
    private IOException k;

    @Nullable
    private RtspMediaSource.RtspPlaybackException l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private boolean v;

    /* JADX INFO: Access modifiers changed from: private */
    final class b implements ps0, Loader.b<com.google.android.exoplayer2.source.rtsp.d>, a0.d, j.f, j.e {
        private b() {
        }

        @Override // com.google.android.exoplayer2.source.a0.d
        public void a(v0 v0Var) {
            Handler handler = n.this.f9934b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.o
                @Override // java.lang.Runnable
                public final void run() {
                    n.D(nVar);
                }
            });
        }

        @Override // com.google.android.exoplayer2.source.rtsp.j.f
        public void b(String str, @Nullable Throwable th) {
            n.this.k = th == null ? new IOException(str) : new IOException(str, th);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.j.e
        public void c(RtspMediaSource.RtspPlaybackException rtspPlaybackException) {
            n.this.l = rtspPlaybackException;
        }

        @Override // com.google.android.exoplayer2.source.rtsp.j.e
        public void d() {
            n.this.d.R0(0L);
        }

        @Override // com.google.android.exoplayer2.source.rtsp.j.e
        public void e(long j, ImmutableList<c0> immutableList) {
            ArrayList arrayList = new ArrayList(immutableList.size());
            for (int i = 0; i < immutableList.size(); i++) {
                arrayList.add((String) mf.e(immutableList.get(i).f9884c.getPath()));
            }
            for (int i2 = 0; i2 < n.this.f.size(); i2++) {
                if (!arrayList.contains(((d) n.this.f.get(i2)).c().getPath())) {
                    n.this.g.a();
                    if (n.this.S()) {
                        n.this.q = true;
                        n.this.n = -9223372036854775807L;
                        n.this.m = -9223372036854775807L;
                        n.this.o = -9223372036854775807L;
                    }
                }
            }
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                c0 c0Var = immutableList.get(i3);
                com.google.android.exoplayer2.source.rtsp.d dVarQ = n.this.Q(c0Var.f9884c);
                if (dVarQ != null) {
                    dVarQ.h(c0Var.f9882a);
                    dVarQ.g(c0Var.f9883b);
                    if (n.this.S() && n.this.n == n.this.m) {
                        dVarQ.f(j, c0Var.f9882a);
                    }
                }
            }
            if (!n.this.S()) {
                if (n.this.o != -9223372036854775807L) {
                    n nVar = n.this;
                    nVar.l(nVar.o);
                    n.this.o = -9223372036854775807L;
                    return;
                }
                return;
            }
            if (n.this.n == n.this.m) {
                n.this.n = -9223372036854775807L;
                n.this.m = -9223372036854775807L;
            } else {
                n.this.n = -9223372036854775807L;
                n nVar2 = n.this;
                nVar2.l(nVar2.m);
            }
        }

        @Override // defpackage.ps0
        public cz3 f(int i, int i2) {
            return ((e) mf.e((e) n.this.e.get(i))).f9942c;
        }

        @Override // com.google.android.exoplayer2.source.rtsp.j.f
        public void g(a0 a0Var, ImmutableList<s> immutableList) {
            for (int i = 0; i < immutableList.size(); i++) {
                s sVar = immutableList.get(i);
                n nVar = n.this;
                e eVar = nVar.new e(sVar, i, nVar.h);
                n.this.e.add(eVar);
                eVar.j();
            }
            n.this.g.b(a0Var);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void i(com.google.android.exoplayer2.source.rtsp.d dVar, long j, long j2, boolean z) {
        }

        @Override // defpackage.ps0
        public void p(sd3 sd3Var) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void k(com.google.android.exoplayer2.source.rtsp.d dVar, long j, long j2) {
            if (n.this.g() == 0) {
                if (n.this.v) {
                    return;
                }
                n.this.X();
                n.this.v = true;
                return;
            }
            for (int i = 0; i < n.this.e.size(); i++) {
                e eVar = (e) n.this.e.get(i);
                if (eVar.f9940a.f9938b == dVar) {
                    eVar.c();
                    return;
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Loader.c o(com.google.android.exoplayer2.source.rtsp.d dVar, long j, long j2, IOException iOException, int i) {
            if (!n.this.s) {
                n.this.k = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                n.this.l = new RtspMediaSource.RtspPlaybackException(dVar.f9886b.f9949b.toString(), iOException);
            } else if (n.a(n.this) < 3) {
                return Loader.d;
            }
            return Loader.f;
        }

        @Override // defpackage.ps0
        public void s() {
            Handler handler = n.this.f9934b;
            final n nVar = n.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.p
                @Override // java.lang.Runnable
                public final void run() {
                    n.D(nVar);
                }
            });
        }
    }

    interface c {
        void a();

        void b(a0 a0Var);
    }

    final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f9937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.rtsp.d f9938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f9939c;

        public d(s sVar, int i, b.a aVar) {
            this.f9937a = sVar;
            this.f9938b = new com.google.android.exoplayer2.source.rtsp.d(i, sVar, new d.a() { // from class: com.google.android.exoplayer2.source.rtsp.q
                @Override // com.google.android.exoplayer2.source.rtsp.d.a
                public final void a(String str, b bVar) {
                    this.f9947a.f(str, bVar);
                }
            }, n.this.f9935c, aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(String str, com.google.android.exoplayer2.source.rtsp.b bVar) {
            this.f9939c = str;
            t.b bVarJ = bVar.j();
            if (bVarJ != null) {
                n.this.d.L0(bVar.getLocalPort(), bVarJ);
                n.this.v = true;
            }
            n.this.U();
        }

        public Uri c() {
            return this.f9938b.f9886b.f9949b;
        }

        public String d() {
            mf.i(this.f9939c);
            return this.f9939c;
        }

        public boolean e() {
            return this.f9939c != null;
        }
    }

    private final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f9940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Loader f9941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.a0 f9942c;
        private boolean d;
        private boolean e;

        public e(s sVar, int i, b.a aVar) {
            this.f9940a = n.this.new d(sVar, i, aVar);
            StringBuilder sb = new StringBuilder(55);
            sb.append("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ");
            sb.append(i);
            this.f9941b = new Loader(sb.toString());
            com.google.android.exoplayer2.source.a0 a0VarL = com.google.android.exoplayer2.source.a0.l(n.this.f9933a);
            this.f9942c = a0VarL;
            a0VarL.d0(n.this.f9935c);
        }

        public void c() {
            if (this.d) {
                return;
            }
            this.f9940a.f9938b.c();
            this.d = true;
            n.this.b0();
        }

        public long d() {
            return this.f9942c.z();
        }

        public boolean e() {
            return this.f9942c.K(this.d);
        }

        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            return this.f9942c.S(w11Var, decoderInputBuffer, i, this.d);
        }

        public void g() {
            if (this.e) {
                return;
            }
            this.f9941b.l();
            this.f9942c.T();
            this.e = true;
        }

        public void h(long j) {
            if (this.d) {
                return;
            }
            this.f9940a.f9938b.e();
            this.f9942c.V();
            this.f9942c.b0(j);
        }

        public int i(long j) {
            int iE = this.f9942c.E(j, this.d);
            this.f9942c.e0(iE);
            return iE;
        }

        public void j() {
            this.f9941b.n(this.f9940a.f9938b, n.this.f9935c, 0);
        }
    }

    private final class f implements nb3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9943a;

        public f(int i) {
            this.f9943a = i;
        }

        @Override // defpackage.nb3
        public void a() throws RtspMediaSource.RtspPlaybackException {
            if (n.this.l != null) {
                throw n.this.l;
            }
        }

        @Override // defpackage.nb3
        public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
            return n.this.V(this.f9943a, w11Var, decoderInputBuffer, i);
        }

        @Override // defpackage.nb3
        public boolean isReady() {
            return n.this.R(this.f9943a);
        }

        @Override // defpackage.nb3
        public int p(long j) {
            return n.this.Z(this.f9943a, j);
        }
    }

    public n(u5 u5Var, b.a aVar, Uri uri, c cVar, String str, SocketFactory socketFactory, boolean z) {
        this.f9933a = u5Var;
        this.h = aVar;
        this.g = cVar;
        b bVar = new b();
        this.f9935c = bVar;
        this.d = new j(bVar, bVar, str, uri, socketFactory, z);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.n = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.o = -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void D(n nVar) {
        nVar.T();
    }

    private static ImmutableList<xy3> P(ImmutableList<e> immutableList) {
        ImmutableList.a aVar = new ImmutableList.a();
        for (int i = 0; i < immutableList.size(); i++) {
            aVar.a(new xy3(Integer.toString(i), (v0) mf.e(immutableList.get(i).f9942c.F())));
        }
        return aVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public com.google.android.exoplayer2.source.rtsp.d Q(Uri uri) {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.get(i).d) {
                d dVar = this.e.get(i).f9940a;
                if (dVar.c().equals(uri)) {
                    return dVar.f9938b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean S() {
        return this.n != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        if (this.r || this.s) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            if (this.e.get(i).f9942c.F() == null) {
                return;
            }
        }
        this.s = true;
        this.j = P(ImmutableList.copyOf((Collection) this.e));
        ((n.a) mf.e(this.i)).k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        boolean zE = true;
        for (int i = 0; i < this.f.size(); i++) {
            zE &= this.f.get(i).e();
        }
        if (zE && this.t) {
            this.d.P0(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void X() {
        this.d.M0();
        b.a aVarB = this.h.b();
        if (aVarB == null) {
            this.l = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(this.e.size());
        ArrayList arrayList2 = new ArrayList(this.f.size());
        for (int i = 0; i < this.e.size(); i++) {
            e eVar = this.e.get(i);
            if (eVar.d) {
                arrayList.add(eVar);
            } else {
                e eVar2 = new e(eVar.f9940a.f9937a, i, aVarB);
                arrayList.add(eVar2);
                eVar2.j();
                if (this.f.contains(eVar.f9940a)) {
                    arrayList2.add(eVar2.f9940a);
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.e);
        this.e.clear();
        this.e.addAll(arrayList);
        this.f.clear();
        this.f.addAll(arrayList2);
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            ((e) immutableListCopyOf.get(i2)).c();
        }
    }

    private boolean Y(long j) {
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.e.get(i).f9942c.Z(j, false)) {
                return false;
            }
        }
        return true;
    }

    static /* synthetic */ int a(n nVar) {
        int i = nVar.u;
        nVar.u = i + 1;
        return i;
    }

    private boolean a0() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        this.p = true;
        for (int i = 0; i < this.e.size(); i++) {
            this.p &= this.e.get(i).d;
        }
    }

    boolean R(int i) {
        return !a0() && this.e.get(i).e();
    }

    int V(int i, w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (a0()) {
            return -3;
        }
        return this.e.get(i).f(w11Var, decoderInputBuffer, i2);
    }

    public void W() {
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).g();
        }
        p54.n(this.d);
        this.r = true;
    }

    int Z(int i, long j) {
        if (a0()) {
            return -3;
        }
        return this.e.get(i).i(j);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return !this.p;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return g();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        return b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        if (this.p || this.e.isEmpty()) {
            return Long.MIN_VALUE;
        }
        long j = this.m;
        if (j != -9223372036854775807L) {
            return j;
        }
        boolean z = true;
        long jMin = LocationRequestCompat.PASSIVE_INTERVAL;
        for (int i = 0; i < this.e.size(); i++) {
            e eVar = this.e.get(i);
            if (!eVar.d) {
                jMin = Math.min(jMin, eVar.d());
                z = false;
            }
        }
        if (z || jMin == Long.MIN_VALUE) {
            return 0L;
        }
        return jMin;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < bs0VarArr.length; i++) {
            if (nb3VarArr[i] != null && (bs0VarArr[i] == null || !zArr[i])) {
                nb3VarArr[i] = null;
            }
        }
        this.f.clear();
        for (int i2 = 0; i2 < bs0VarArr.length; i2++) {
            bs0 bs0Var = bs0VarArr[i2];
            if (bs0Var != null) {
                xy3 xy3VarD = bs0Var.d();
                int iIndexOf = ((ImmutableList) mf.e(this.j)).indexOf(xy3VarD);
                this.f.add(((e) mf.e(this.e.get(iIndexOf))).f9940a);
                if (this.j.contains(xy3VarD) && nb3VarArr[i2] == null) {
                    nb3VarArr[i2] = new f(iIndexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.e.size(); i3++) {
            e eVar = this.e.get(i3);
            if (!this.f.contains(eVar.f9940a)) {
                eVar.c();
            }
        }
        this.t = true;
        U();
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        if (g() == 0 && !this.v) {
            this.o = j;
            return j;
        }
        u(j, false);
        this.m = j;
        if (S()) {
            int iJ0 = this.d.J0();
            if (iJ0 == 1) {
                return j;
            }
            if (iJ0 != 2) {
                throw new IllegalStateException();
            }
            this.n = j;
            this.d.N0(j);
            return j;
        }
        if (Y(j)) {
            return j;
        }
        this.n = j;
        this.d.N0(j);
        for (int i = 0; i < this.e.size(); i++) {
            this.e.get(i).h(j);
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        if (!this.q) {
            return -9223372036854775807L;
        }
        this.q = false;
        return 0L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.i = aVar;
        try {
            this.d.Q0();
        } catch (IOException e2) {
            this.k = e2;
            p54.n(this.d);
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        IOException iOException = this.k;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        mf.g(this.s);
        return new zy3((xy3[]) ((ImmutableList) mf.e(this.j)).toArray(new xy3[0]));
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        if (S()) {
            return;
        }
        for (int i = 0; i < this.e.size(); i++) {
            e eVar = this.e.get(i);
            if (!eVar.d) {
                eVar.f9942c.q(j, z, true);
            }
        }
    }
}
