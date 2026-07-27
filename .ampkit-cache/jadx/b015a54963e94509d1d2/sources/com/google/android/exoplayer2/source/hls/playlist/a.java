package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.a;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.hls.playlist.e;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.common.collect.b0;
import defpackage.mf;
import defpackage.n32;
import defpackage.p54;
import defpackage.pd1;
import defpackage.sd1;
import defpackage.sv1;
import defpackage.td1;
import defpackage.x70;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xyz.adscope.common.v2.CommonConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements HlsPlaylistTracker, Loader.b<com.google.android.exoplayer2.upstream.d<sd1>> {
    public static final HlsPlaylistTracker.a p = new HlsPlaylistTracker.a() { // from class: df0
        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
        public final HlsPlaylistTracker a(pd1 pd1Var, c cVar, td1 td1Var) {
            return new a(pd1Var, cVar, td1Var);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pd1 f9808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final td1 f9809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f9810c;
    private final HashMap<Uri, c> d;
    private final CopyOnWriteArrayList<HlsPlaylistTracker.b> e;
    private final double f;

    @Nullable
    private p.a g;

    @Nullable
    private Loader h;

    @Nullable
    private Handler i;

    @Nullable
    private HlsPlaylistTracker.c j;

    @Nullable
    private e k;

    @Nullable
    private Uri l;

    @Nullable
    private d m;
    private boolean n;
    private long o;

    private class b implements HlsPlaylistTracker.b {
        private b() {
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
        public void a() {
            a.this.e.remove(this);
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
        public boolean f(Uri uri, c.C0438c c0438c, boolean z) {
            c cVar;
            if (a.this.m == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<e.b> list = ((e) p54.j(a.this.k)).e;
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    c cVar2 = (c) a.this.d.get(list.get(i2).f9829a);
                    if (cVar2 != null && jElapsedRealtime < cVar2.h) {
                        i++;
                    }
                }
                c.b bVarC = a.this.f9810c.c(new c.a(1, 0, a.this.k.e.size(), i), c0438c);
                if (bVarC != null && bVarC.f10141a == 2 && (cVar = (c) a.this.d.get(uri)) != null) {
                    cVar.h(bVarC.f10142b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements Loader.b<com.google.android.exoplayer2.upstream.d<sd1>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f9812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Loader f9813b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final x70 f9814c;

        @Nullable
        private d d;
        private long e;
        private long f;
        private long g;
        private long h;
        private boolean i;

        @Nullable
        private IOException j;

        public c(Uri uri) {
            this.f9812a = uri;
            this.f9814c = a.this.f9808a.a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long j) {
            this.h = SystemClock.elapsedRealtime() + j;
            return this.f9812a.equals(a.this.l) && !a.this.L();
        }

        private Uri j() {
            d dVar = this.d;
            if (dVar != null) {
                d.f fVar = dVar.v;
                if (fVar.f9823a != -9223372036854775807L || fVar.e) {
                    Uri.Builder builderBuildUpon = this.f9812a.buildUpon();
                    d dVar2 = this.d;
                    if (dVar2.v.e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dVar2.k + ((long) dVar2.r.size())));
                        d dVar3 = this.d;
                        if (dVar3.n != -9223372036854775807L) {
                            List<d.b> list = dVar3.s;
                            int size = list.size();
                            if (!list.isEmpty() && ((d.b) b0.g(list)).m) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    d.f fVar2 = this.d.v;
                    if (fVar2.f9823a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", fVar2.f9824b ? CommonConstants.COMMON_PACKAGE_VERSION : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f9812a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(Uri uri) {
            this.i = false;
            q(uri);
        }

        private void q(Uri uri) {
            com.google.android.exoplayer2.upstream.d dVar = new com.google.android.exoplayer2.upstream.d(this.f9814c, uri, 4, a.this.f9809b.b(a.this.k, this.d));
            a.this.g.z(new sv1(dVar.f10177a, dVar.f10178b, this.f9813b.n(dVar, this, a.this.f9810c.b(dVar.f10179c))), dVar.f10179c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r(final Uri uri) {
            this.h = 0L;
            if (this.i || this.f9813b.j() || this.f9813b.i()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.g) {
                q(uri);
            } else {
                this.i = true;
                a.this.i.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.playlist.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9815a.n(uri);
                    }
                }, this.g - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(d dVar, sv1 sv1Var) {
            IOException playlistStuckException;
            boolean z;
            d dVar2 = this.d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.e = jElapsedRealtime;
            d dVarG = a.this.G(dVar2, dVar);
            this.d = dVarG;
            if (dVarG != dVar2) {
                this.j = null;
                this.f = jElapsedRealtime;
                a.this.R(this.f9812a, dVarG);
            } else if (!dVarG.o) {
                long size = dVar.k + ((long) dVar.r.size());
                d dVar3 = this.d;
                if (size < dVar3.k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f9812a);
                    z = true;
                } else {
                    playlistStuckException = ((double) (jElapsedRealtime - this.f)) > ((double) p54.i1(dVar3.m)) * a.this.f ? new HlsPlaylistTracker.PlaylistStuckException(this.f9812a) : null;
                    z = false;
                }
                if (playlistStuckException != null) {
                    this.j = playlistStuckException;
                    a.this.N(this.f9812a, new c.C0438c(sv1Var, new n32(4), playlistStuckException, 1), z);
                }
            }
            d dVar4 = this.d;
            this.g = jElapsedRealtime + p54.i1(!dVar4.v.e ? dVar4 != dVar2 ? dVar4.m : dVar4.m / 2 : 0L);
            if (!(this.d.n != -9223372036854775807L || this.f9812a.equals(a.this.l)) || this.d.o) {
                return;
            }
            r(j());
        }

        @Nullable
        public d l() {
            return this.d;
        }

        public boolean m() {
            int i;
            if (this.d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(30000L, p54.i1(this.d.u));
            d dVar = this.d;
            return dVar.o || (i = dVar.d) == 2 || i == 1 || this.e + jMax > jElapsedRealtime;
        }

        public void p() {
            r(this.f9812a);
        }

        public void s() throws IOException {
            this.f9813b.a();
            IOException iOException = this.j;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void i(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2, boolean z) {
            sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
            a.this.f9810c.d(dVar.f10177a);
            a.this.g.q(sv1Var, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void k(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2) {
            sd1 sd1VarE = dVar.e();
            sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
            if (sd1VarE instanceof d) {
                w((d) sd1VarE, sv1Var);
                a.this.g.t(sv1Var, 4);
            } else {
                this.j = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
                a.this.g.x(sv1Var, 4, this.j, true);
            }
            a.this.f9810c.d(dVar.f10177a);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Loader.c o(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2, IOException iOException, int i) {
            Loader.c cVarH;
            sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
            boolean z = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((dVar.f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode : Integer.MAX_VALUE;
                if (z || i2 == 400 || i2 == 503) {
                    this.g = SystemClock.elapsedRealtime();
                    p();
                    ((p.a) p54.j(a.this.g)).x(sv1Var, dVar.f10179c, iOException, true);
                    return Loader.f;
                }
            }
            c.C0438c c0438c = new c.C0438c(sv1Var, new n32(dVar.f10179c), iOException, i);
            if (a.this.N(this.f9812a, c0438c, false)) {
                long jA = a.this.f9810c.a(c0438c);
                cVarH = jA != -9223372036854775807L ? Loader.h(false, jA) : Loader.g;
            } else {
                cVarH = Loader.f;
            }
            boolean zC = true ^ cVarH.c();
            a.this.g.x(sv1Var, dVar.f10179c, iOException, zC);
            if (zC) {
                a.this.f9810c.d(dVar.f10177a);
            }
            return cVarH;
        }

        public void x() {
            this.f9813b.l();
        }
    }

    public a(pd1 pd1Var, com.google.android.exoplayer2.upstream.c cVar, td1 td1Var) {
        this(pd1Var, cVar, td1Var, 3.5d);
    }

    private void E(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.d.put(uri, new c(uri));
        }
    }

    private static d.C0431d F(d dVar, d dVar2) {
        int i = (int) (dVar2.k - dVar.k);
        List<d.C0431d> list = dVar.r;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d G(@Nullable d dVar, d dVar2) {
        return !dVar2.f(dVar) ? dVar2.o ? dVar.d() : dVar : dVar2.c(I(dVar, dVar2), H(dVar, dVar2));
    }

    private int H(@Nullable d dVar, d dVar2) {
        d.C0431d c0431dF;
        if (dVar2.i) {
            return dVar2.j;
        }
        d dVar3 = this.m;
        int i = dVar3 != null ? dVar3.j : 0;
        return (dVar == null || (c0431dF = F(dVar, dVar2)) == null) ? i : (dVar.j + c0431dF.d) - dVar2.r.get(0).d;
    }

    private long I(@Nullable d dVar, d dVar2) {
        if (dVar2.p) {
            return dVar2.h;
        }
        d dVar3 = this.m;
        long j = dVar3 != null ? dVar3.h : 0L;
        if (dVar == null) {
            return j;
        }
        int size = dVar.r.size();
        d.C0431d c0431dF = F(dVar, dVar2);
        return c0431dF != null ? dVar.h + c0431dF.e : ((long) size) == dVar2.k - dVar.k ? dVar.e() : j;
    }

    private Uri J(Uri uri) {
        d.c cVar;
        d dVar = this.m;
        if (dVar == null || !dVar.v.e || (cVar = dVar.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f9818b));
        int i = cVar.f9819c;
        if (i != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return builderBuildUpon.build();
    }

    private boolean K(Uri uri) {
        List<e.b> list = this.k.e;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).f9829a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        List<e.b> list = this.k.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            c cVar = (c) mf.e(this.d.get(list.get(i).f9829a));
            if (jElapsedRealtime > cVar.h) {
                Uri uri = cVar.f9812a;
                this.l = uri;
                cVar.r(J(uri));
                return true;
            }
        }
        return false;
    }

    private void M(Uri uri) {
        if (uri.equals(this.l) || !K(uri)) {
            return;
        }
        d dVar = this.m;
        if (dVar == null || !dVar.o) {
            this.l = uri;
            c cVar = this.d.get(uri);
            d dVar2 = cVar.d;
            if (dVar2 == null || !dVar2.o) {
                cVar.r(J(uri));
            } else {
                this.m = dVar2;
                this.j.b(dVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N(Uri uri, c.C0438c c0438c, boolean z) {
        Iterator<HlsPlaylistTracker.b> it = this.e.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            z2 |= !it.next().f(uri, c0438c, z);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Uri uri, d dVar) {
        if (uri.equals(this.l)) {
            if (this.m == null) {
                this.n = !dVar.o;
                this.o = dVar.h;
            }
            this.m = dVar;
            this.j.b(dVar);
        }
        Iterator<HlsPlaylistTracker.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void i(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2, boolean z) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.f9810c.d(dVar.f10177a);
        this.g.q(sv1Var, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void k(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2) {
        sd1 sd1VarE = dVar.e();
        boolean z = sd1VarE instanceof d;
        e eVarE = z ? e.e(sd1VarE.f26154a) : (e) sd1VarE;
        this.k = eVarE;
        this.l = eVarE.e.get(0).f9829a;
        this.e.add(new b());
        E(eVarE.d);
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        c cVar = this.d.get(this.l);
        if (z) {
            cVar.w((d) sd1VarE, sv1Var);
        } else {
            cVar.p();
        }
        this.f9810c.d(dVar.f10177a);
        this.g.t(sv1Var, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Loader.c o(com.google.android.exoplayer2.upstream.d<sd1> dVar, long j, long j2, IOException iOException, int i) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        long jA = this.f9810c.a(new c.C0438c(sv1Var, new n32(dVar.f10179c), iOException, i));
        boolean z = jA == -9223372036854775807L;
        this.g.x(sv1Var, dVar.f10179c, iOException, z);
        if (z) {
            this.f9810c.d(dVar.f10177a);
        }
        return z ? Loader.g : Loader.h(false, jA);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(HlsPlaylistTracker.b bVar) {
        this.e.remove(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void b(Uri uri) throws IOException {
        this.d.get(uri).s();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long c() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    public e d() {
        return this.k;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void e(Uri uri) {
        this.d.get(uri).p();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void f(HlsPlaylistTracker.b bVar) {
        mf.e(bVar);
        this.e.add(bVar);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean g(Uri uri) {
        return this.d.get(uri).m();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean h() {
        return this.n;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean j(Uri uri, long j) {
        if (this.d.get(uri) != null) {
            return !r2.h(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void l(Uri uri, p.a aVar, HlsPlaylistTracker.c cVar) {
        this.i = p54.w();
        this.g = aVar;
        this.j = cVar;
        com.google.android.exoplayer2.upstream.d dVar = new com.google.android.exoplayer2.upstream.d(this.f9808a.a(4), uri, 4, this.f9809b.a());
        mf.g(this.h == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.h = loader;
        aVar.z(new sv1(dVar.f10177a, dVar.f10178b, loader.n(dVar, this, this.f9810c.b(dVar.f10179c))), dVar.f10179c);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void m() throws IOException {
        Loader loader = this.h;
        if (loader != null) {
            loader.a();
        }
        Uri uri = this.l;
        if (uri != null) {
            b(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    public d n(Uri uri, boolean z) {
        d dVarL = this.d.get(uri).l();
        if (dVarL != null && z) {
            M(uri);
        }
        return dVarL;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.l = null;
        this.m = null;
        this.k = null;
        this.o = -9223372036854775807L;
        this.h.l();
        this.h = null;
        Iterator<c> it = this.d.values().iterator();
        while (it.hasNext()) {
            it.next().x();
        }
        this.i.removeCallbacksAndMessages(null);
        this.i = null;
        this.d.clear();
    }

    public a(pd1 pd1Var, com.google.android.exoplayer2.upstream.c cVar, td1 td1Var, double d) {
        this.f9808a = pd1Var;
        this.f9809b = td1Var;
        this.f9810c = cVar;
        this.f = d;
        this.e = new CopyOnWriteArrayList<>();
        this.d = new HashMap<>();
        this.o = -9223372036854775807L;
    }
}
