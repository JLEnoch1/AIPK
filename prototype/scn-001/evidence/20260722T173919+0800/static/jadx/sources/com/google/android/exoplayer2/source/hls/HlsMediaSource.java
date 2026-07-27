package com.google.android.exoplayer2.source.hls;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.z0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.af0;
import defpackage.cf0;
import defpackage.em3;
import defpackage.km0;
import defpackage.mf;
import defpackage.n10;
import defpackage.p54;
import defpackage.pd1;
import defpackage.qd1;
import defpackage.td1;
import defpackage.u5;
import defpackage.x70;
import defpackage.xz3;
import defpackage.zd0;
import defpackage.zr0;
import defpackage.zw0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsMediaSource extends com.google.android.exoplayer2.source.a implements HlsPlaylistTracker.c {
    private final qd1 h;
    private final z0.h i;
    private final pd1 j;
    private final n10 k;
    private final com.google.android.exoplayer2.drm.i l;
    private final com.google.android.exoplayer2.upstream.c m;
    private final boolean n;
    private final int o;
    private final boolean p;
    private final HlsPlaylistTracker q;
    private final long r;
    private final z0 s;
    private z0.g t;

    @Nullable
    private xz3 u;

    public static final class Factory implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final pd1 f9763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private qd1 f9764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private td1 f9765c;
        private HlsPlaylistTracker.a d;
        private n10 e;
        private km0 f;
        private com.google.android.exoplayer2.upstream.c g;
        private boolean h;
        private int i;
        private boolean j;
        private long k;

        public Factory(x70.a aVar) {
            this(new af0(aVar));
        }

        @Override // com.google.android.exoplayer2.source.o.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public HlsMediaSource a(z0 z0Var) {
            mf.e(z0Var.f10272b);
            td1 zw0Var = this.f9765c;
            List<StreamKey> list = z0Var.f10272b.d;
            if (!list.isEmpty()) {
                zw0Var = new zw0(zw0Var, list);
            }
            pd1 pd1Var = this.f9763a;
            qd1 qd1Var = this.f9764b;
            n10 n10Var = this.e;
            com.google.android.exoplayer2.drm.i iVarA = this.f.a(z0Var);
            com.google.android.exoplayer2.upstream.c cVar = this.g;
            return new HlsMediaSource(z0Var, pd1Var, qd1Var, n10Var, iVarA, cVar, this.d.a(this.f9763a, cVar, zw0Var), this.k, this.h, this.i, this.j);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Factory b(km0 km0Var) {
            this.f = (km0) mf.f(km0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory c(com.google.android.exoplayer2.upstream.c cVar) {
            this.g = (com.google.android.exoplayer2.upstream.c) mf.f(cVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory(pd1 pd1Var) {
            this.f9763a = (pd1) mf.e(pd1Var);
            this.f = new com.google.android.exoplayer2.drm.g();
            this.f9765c = new cf0();
            this.d = com.google.android.exoplayer2.source.hls.playlist.a.p;
            this.f9764b = qd1.f25524a;
            this.g = new com.google.android.exoplayer2.upstream.b();
            this.e = new zd0();
            this.i = 1;
            this.k = -9223372036854775807L;
            this.h = true;
        }
    }

    static {
        zr0.a("goog.exo.hls");
    }

    private em3 E(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j, long j2, c cVar) {
        long jC = dVar.h - this.q.c();
        long j3 = dVar.o ? jC + dVar.u : -9223372036854775807L;
        long jI = I(dVar);
        long j4 = this.t.f10289a;
        L(dVar, p54.r(j4 != -9223372036854775807L ? p54.E0(j4) : K(dVar, jI), jI, dVar.u + jI));
        return new em3(j, j2, -9223372036854775807L, j3, dVar.u, jC, J(dVar, jI), true, !dVar.o, dVar.d == 2 && dVar.f, cVar, this.s, this.t);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.em3 F(com.google.android.exoplayer2.source.hls.playlist.d r25, long r26, long r28, com.google.android.exoplayer2.source.hls.c r30) {
        /*
            r24 = this;
            r0 = r25
            long r1 = r0.e
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L2f
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.d$d> r1 = r0.r
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L16
            goto L2f
        L16:
            boolean r1 = r0.g
            if (r1 != 0) goto L2c
            long r1 = r0.e
            long r3 = r0.u
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L23
            goto L2c
        L23:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.d$d> r3 = r0.r
            com.google.android.exoplayer2.source.hls.playlist.d$d r1 = H(r3, r1)
            long r1 = r1.e
            goto L31
        L2c:
            long r1 = r0.e
            goto L31
        L2f:
            r1 = 0
        L31:
            r16 = r1
            em3 r1 = new em3
            r3 = r1
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r10 = r0.u
            r12 = r10
            r14 = 0
            r18 = 1
            r19 = 0
            r20 = 1
            r0 = r24
            com.google.android.exoplayer2.z0 r2 = r0.s
            r22 = r2
            r23 = 0
            r4 = r26
            r6 = r28
            r21 = r30
            r3.<init>(r4, r6, r8, r10, r12, r14, r16, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaSource.F(com.google.android.exoplayer2.source.hls.playlist.d, long, long, com.google.android.exoplayer2.source.hls.c):em3");
    }

    @Nullable
    private static d.b G(List<d.b> list, long j) {
        d.b bVar = null;
        for (int i = 0; i < list.size(); i++) {
            d.b bVar2 = list.get(i);
            long j2 = bVar2.e;
            if (j2 > j || !bVar2.l) {
                if (j2 > j) {
                    break;
                }
            } else {
                bVar = bVar2;
            }
        }
        return bVar;
    }

    private static d.C0431d H(List<d.C0431d> list, long j) {
        return list.get(p54.g(list, Long.valueOf(j), true, true));
    }

    private long I(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        if (dVar.p) {
            return p54.E0(p54.b0(this.r)) - dVar.e();
        }
        return 0L;
    }

    private long J(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j) {
        long jE0 = dVar.e;
        if (jE0 == -9223372036854775807L) {
            jE0 = (dVar.u + j) - p54.E0(this.t.f10289a);
        }
        if (dVar.g) {
            return jE0;
        }
        d.b bVarG = G(dVar.s, jE0);
        if (bVarG != null) {
            return bVarG.e;
        }
        if (dVar.r.isEmpty()) {
            return 0L;
        }
        d.C0431d c0431dH = H(dVar.r, jE0);
        d.b bVarG2 = G(c0431dH.m, jE0);
        return bVarG2 != null ? bVarG2.e : c0431dH.e;
    }

    private static long K(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j) {
        long j2;
        d.f fVar = dVar.v;
        long j3 = dVar.e;
        if (j3 != -9223372036854775807L) {
            j2 = dVar.u - j3;
        } else {
            long j4 = fVar.d;
            if (j4 == -9223372036854775807L || dVar.n == -9223372036854775807L) {
                long j5 = fVar.f9825c;
                j2 = j5 != -9223372036854775807L ? j5 : dVar.m * 3;
            } else {
                j2 = j4;
            }
        }
        return j2 + j;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void L(com.google.android.exoplayer2.source.hls.playlist.d r6, long r7) {
        /*
            r5 = this;
            com.google.android.exoplayer2.z0 r0 = r5.s
            com.google.android.exoplayer2.z0$g r0 = r0.d
            float r1 = r0.d
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L28
            float r0 = r0.e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L28
            com.google.android.exoplayer2.source.hls.playlist.d$f r6 = r6.v
            long r0 = r6.f9825c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L28
            long r0 = r6.d
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 != 0) goto L28
            r6 = 1
            goto L29
        L28:
            r6 = 0
        L29:
            com.google.android.exoplayer2.z0$g$a r0 = new com.google.android.exoplayer2.z0$g$a
            r0.<init>()
            long r7 = defpackage.p54.i1(r7)
            com.google.android.exoplayer2.z0$g$a r7 = r0.k(r7)
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L3d
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L41
        L3d:
            com.google.android.exoplayer2.z0$g r0 = r5.t
            float r0 = r0.d
        L41:
            com.google.android.exoplayer2.z0$g$a r7 = r7.j(r0)
            if (r6 == 0) goto L48
            goto L4c
        L48:
            com.google.android.exoplayer2.z0$g r6 = r5.t
            float r8 = r6.e
        L4c:
            com.google.android.exoplayer2.z0$g$a r6 = r7.h(r8)
            com.google.android.exoplayer2.z0$g r6 = r6.f()
            r5.t = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.HlsMediaSource.L(com.google.android.exoplayer2.source.hls.playlist.d, long):void");
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        this.u = xz3Var;
        this.l.prepare();
        this.l.b((Looper) mf.e(Looper.myLooper()), z());
        this.q.l(this.i.f10295a, v(null), this);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void D() {
        this.q.stop();
        this.l.release();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.c
    public void b(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        long jI1 = dVar.p ? p54.i1(dVar.h) : -9223372036854775807L;
        int i = dVar.d;
        long j = (i == 2 || i == 1) ? jI1 : -9223372036854775807L;
        c cVar = new c((com.google.android.exoplayer2.source.hls.playlist.e) mf.e(this.q.d()), dVar);
        C(this.q.h() ? E(dVar, j, jI1, cVar) : F(dVar, j, jI1, cVar));
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        p.a aVarV = v(bVar);
        return new e(this.h, this.q, this.j, this.u, this.l, t(bVar), this.m, aVarV, u5Var, this.k, this.n, this.o, this.p, z());
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        ((e) nVar).B();
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void n() throws IOException {
        this.q.m();
    }

    private HlsMediaSource(z0 z0Var, pd1 pd1Var, qd1 qd1Var, n10 n10Var, com.google.android.exoplayer2.drm.i iVar, com.google.android.exoplayer2.upstream.c cVar, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2) {
        this.i = (z0.h) mf.e(z0Var.f10272b);
        this.s = z0Var;
        this.t = z0Var.d;
        this.j = pd1Var;
        this.h = qd1Var;
        this.k = n10Var;
        this.l = iVar;
        this.m = cVar;
        this.q = hlsPlaylistTracker;
        this.r = j;
        this.n = z;
        this.o = i;
        this.p = z2;
    }
}
