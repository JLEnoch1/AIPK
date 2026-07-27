package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.source.smoothstreaming.a;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.z0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.ax0;
import defpackage.em3;
import defpackage.km0;
import defpackage.mf;
import defpackage.n10;
import defpackage.n32;
import defpackage.p54;
import defpackage.sv1;
import defpackage.u5;
import defpackage.uv1;
import defpackage.x70;
import defpackage.xz3;
import defpackage.zd0;
import defpackage.zr0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SsMediaSource extends com.google.android.exoplayer2.source.a implements Loader.b<d<com.google.android.exoplayer2.source.smoothstreaming.manifest.a>> {
    private Handler A;
    private final boolean h;
    private final Uri i;
    private final z0.h j;
    private final z0 k;
    private final x70.a l;
    private final b.a m;
    private final n10 n;
    private final i o;
    private final com.google.android.exoplayer2.upstream.c p;
    private final long q;
    private final p.a r;
    private final d.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> s;
    private final ArrayList<c> t;
    private x70 u;
    private Loader v;
    private uv1 w;

    @Nullable
    private xz3 x;
    private long y;
    private com.google.android.exoplayer2.source.smoothstreaming.manifest.a z;

    public static final class Factory implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b.a f9985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final x70.a f9986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n10 f9987c;
        private km0 d;
        private com.google.android.exoplayer2.upstream.c e;
        private long f;

        @Nullable
        private d.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> g;

        public Factory(x70.a aVar) {
            this(new a.C0434a(aVar), aVar);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public SsMediaSource a(z0 z0Var) {
            mf.e(z0Var.f10272b);
            d.a ssManifestParser = this.g;
            if (ssManifestParser == null) {
                ssManifestParser = new SsManifestParser();
            }
            List<StreamKey> list = z0Var.f10272b.d;
            return new SsMediaSource(z0Var, null, this.f9986b, !list.isEmpty() ? new ax0(ssManifestParser, list) : ssManifestParser, this.f9985a, this.f9987c, this.d.a(z0Var), this.e, this.f);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Factory b(km0 km0Var) {
            this.d = (km0) mf.f(km0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory c(com.google.android.exoplayer2.upstream.c cVar) {
            this.e = (com.google.android.exoplayer2.upstream.c) mf.f(cVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory(b.a aVar, @Nullable x70.a aVar2) {
            this.f9985a = (b.a) mf.e(aVar);
            this.f9986b = aVar2;
            this.d = new g();
            this.e = new com.google.android.exoplayer2.upstream.b();
            this.f = 30000L;
            this.f9987c = new zd0();
        }
    }

    static {
        zr0.a("goog.exo.smoothstreaming");
    }

    private void I() {
        em3 em3Var;
        for (int i = 0; i < this.t.size(); i++) {
            this.t.get(i).v(this.z);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (a.b bVar : this.z.f) {
            if (bVar.k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.k - 1) + bVar.c(bVar.k - 1));
            }
        }
        if (jMax2 == LocationRequestCompat.PASSIVE_INTERVAL) {
            long j = this.z.d ? -9223372036854775807L : 0L;
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.z;
            boolean z = aVar.d;
            em3Var = new em3(j, 0L, 0L, 0L, true, z, z, aVar, this.k);
        } else {
            com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar2 = this.z;
            if (aVar2.d) {
                long j2 = aVar2.h;
                if (j2 != -9223372036854775807L && j2 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j2);
                }
                long j3 = jMax2;
                long j4 = jMax - j3;
                long jE0 = j4 - p54.E0(this.q);
                if (jE0 < 5000000) {
                    jE0 = Math.min(5000000L, j4 / 2);
                }
                em3Var = new em3(-9223372036854775807L, j4, j3, jE0, true, true, true, this.z, this.k);
            } else {
                long j5 = aVar2.g;
                long j6 = j5 != -9223372036854775807L ? j5 : jMax - jMax2;
                em3Var = new em3(jMax2 + j6, j6, jMax2, 0L, true, false, false, this.z, this.k);
            }
        }
        C(em3Var);
    }

    private void J() {
        if (this.z.d) {
            this.A.postDelayed(new Runnable() { // from class: no3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24618a.K();
                }
            }, Math.max(0L, (this.y + PushUIConfig.dismissTime) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.v.i()) {
            return;
        }
        d dVar = new d(this.u, this.i, 4, this.s);
        this.r.z(new sv1(dVar.f10177a, dVar.f10178b, this.v.n(dVar, this, this.p.b(dVar.f10179c))), dVar.f10179c);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        this.x = xz3Var;
        this.o.prepare();
        this.o.b(Looper.myLooper(), z());
        if (this.h) {
            this.w = new uv1.a();
            I();
            return;
        }
        this.u = this.l.a();
        Loader loader = new Loader("SsMediaSource");
        this.v = loader;
        this.w = loader;
        this.A = p54.w();
        K();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void D() {
        this.z = this.h ? this.z : null;
        this.u = null;
        this.y = 0L;
        Loader loader = this.v;
        if (loader != null) {
            loader.l();
            this.v = null;
        }
        Handler handler = this.A;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.A = null;
        }
        this.o.release();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void i(d<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> dVar, long j, long j2, boolean z) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.p.d(dVar.f10177a);
        this.r.q(sv1Var, dVar.f10179c);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void k(d<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> dVar, long j, long j2) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.p.d(dVar.f10177a);
        this.r.t(sv1Var, dVar.f10179c);
        this.z = dVar.e();
        this.y = j - j2;
        I();
        J();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public Loader.c o(d<com.google.android.exoplayer2.source.smoothstreaming.manifest.a> dVar, long j, long j2, IOException iOException, int i) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        long jA = this.p.a(new c.C0438c(sv1Var, new n32(dVar.f10179c), iOException, i));
        Loader.c cVarH = jA == -9223372036854775807L ? Loader.g : Loader.h(false, jA);
        boolean z = !cVarH.c();
        this.r.x(sv1Var, dVar.f10179c, iOException, z);
        if (z) {
            this.p.d(dVar.f10177a);
        }
        return cVarH;
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        p.a aVarV = v(bVar);
        c cVar = new c(this.z, this.m, this.x, this.n, this.o, t(bVar), this.p, aVarV, this.w, u5Var);
        this.t.add(cVar);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        ((c) nVar).s();
        this.t.remove(nVar);
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.k;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void n() throws IOException {
        this.w.a();
    }

    private SsMediaSource(z0 z0Var, @Nullable com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, @Nullable x70.a aVar2, @Nullable d.a<? extends com.google.android.exoplayer2.source.smoothstreaming.manifest.a> aVar3, b.a aVar4, n10 n10Var, i iVar, com.google.android.exoplayer2.upstream.c cVar, long j) {
        mf.g(aVar == null || !aVar.d);
        this.k = z0Var;
        z0.h hVar = (z0.h) mf.e(z0Var.f10272b);
        this.j = hVar;
        this.z = aVar;
        this.i = hVar.f10295a.equals(Uri.EMPTY) ? null : p54.B(hVar.f10295a);
        this.l = aVar2;
        this.s = aVar3;
        this.m = aVar4;
        this.n = n10Var;
        this.o = iVar;
        this.p = cVar;
        this.q = j;
        this.r = v(null);
        this.h = aVar != null;
        this.t = new ArrayList<>();
    }
}
