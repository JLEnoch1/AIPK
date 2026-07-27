package com.google.android.exoplayer2.source;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.i;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.cz3;
import defpackage.dr3;
import defpackage.he0;
import defpackage.km0;
import defpackage.mf;
import defpackage.my2;
import defpackage.ns0;
import defpackage.os0;
import defpackage.p54;
import defpackage.ps0;
import defpackage.sd3;
import defpackage.ts0;
import defpackage.wq3;
import defpackage.x70;
import defpackage.xq3;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x70.a f9833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private o.a f9834c;

    @Nullable
    private com.google.android.exoplayer2.upstream.c d;
    private long e;
    private long f;
    private long g;
    private float h;
    private float i;
    private boolean j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ts0 f9835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Integer, dr3<o.a>> f9836b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<Integer> f9837c = new HashSet();
        private final Map<Integer, o.a> d = new HashMap();
        private x70.a e;

        @Nullable
        private km0 f;

        @Nullable
        private com.google.android.exoplayer2.upstream.c g;

        public a(ts0 ts0Var) {
            this.f9835a = ts0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ o.a k(x70.a aVar) {
            return new x.b(aVar, this.f9835a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
        @androidx.annotation.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private defpackage.dr3<com.google.android.exoplayer2.source.o.a> l(int r5) {
            /*
                r4 = this;
                java.util.Map<java.lang.Integer, dr3<com.google.android.exoplayer2.source.o$a>> r0 = r4.f9836b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto L19
                java.util.Map<java.lang.Integer, dr3<com.google.android.exoplayer2.source.o$a>> r0 = r4.f9836b
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r5 = r0.get(r5)
                dr3 r5 = (defpackage.dr3) r5
                return r5
            L19:
                x70$a r0 = r4.e
                java.lang.Object r0 = defpackage.mf.e(r0)
                x70$a r0 = (x70.a) r0
                java.lang.Class<com.google.android.exoplayer2.source.o$a> r1 = com.google.android.exoplayer2.source.o.a.class
                r2 = 0
                if (r5 == 0) goto L60
                r3 = 1
                if (r5 == r3) goto L54
                r3 = 2
                if (r5 == r3) goto L48
                r3 = 3
                if (r5 == r3) goto L3c
                r1 = 4
                if (r5 == r1) goto L33
                goto L6c
            L33:
                com.google.android.exoplayer2.source.h r1 = new com.google.android.exoplayer2.source.h     // Catch: java.lang.ClassNotFoundException -> L3a
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L3a
            L38:
                r2 = r1
                goto L6c
            L3a:
                goto L6c
            L3c:
                java.lang.Class<com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory> r0 = com.google.android.exoplayer2.source.rtsp.RtspMediaSource.Factory.class
                java.lang.Class r0 = r0.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L3a
                com.google.android.exoplayer2.source.g r1 = new com.google.android.exoplayer2.source.g     // Catch: java.lang.ClassNotFoundException -> L3a
                r1.<init>()     // Catch: java.lang.ClassNotFoundException -> L3a
                goto L38
            L48:
                java.lang.Class<com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory> r3 = com.google.android.exoplayer2.source.hls.HlsMediaSource.Factory.class
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L3a
                com.google.android.exoplayer2.source.f r3 = new com.google.android.exoplayer2.source.f     // Catch: java.lang.ClassNotFoundException -> L3a
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L3a
                goto L6b
            L54:
                java.lang.Class<com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory> r3 = com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource.Factory.class
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L3a
                com.google.android.exoplayer2.source.e r3 = new com.google.android.exoplayer2.source.e     // Catch: java.lang.ClassNotFoundException -> L3a
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L3a
                goto L6b
            L60:
                java.lang.Class<com.google.android.exoplayer2.source.dash.DashMediaSource$Factory> r3 = com.google.android.exoplayer2.source.dash.DashMediaSource.Factory.class
                java.lang.Class r1 = r3.asSubclass(r1)     // Catch: java.lang.ClassNotFoundException -> L3a
                com.google.android.exoplayer2.source.d r3 = new com.google.android.exoplayer2.source.d     // Catch: java.lang.ClassNotFoundException -> L3a
                r3.<init>()     // Catch: java.lang.ClassNotFoundException -> L3a
            L6b:
                r2 = r3
            L6c:
                java.util.Map<java.lang.Integer, dr3<com.google.android.exoplayer2.source.o$a>> r0 = r4.f9836b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                r0.put(r1, r2)
                if (r2 == 0) goto L80
                java.util.Set<java.lang.Integer> r0 = r4.f9837c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r0.add(r5)
            L80:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.i.a.l(int):dr3");
        }

        @Nullable
        public o.a f(int i) {
            o.a aVar = this.d.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar;
            }
            dr3<o.a> dr3VarL = l(i);
            if (dr3VarL == null) {
                return null;
            }
            o.a aVar2 = dr3VarL.get();
            km0 km0Var = this.f;
            if (km0Var != null) {
                aVar2.b(km0Var);
            }
            com.google.android.exoplayer2.upstream.c cVar = this.g;
            if (cVar != null) {
                aVar2.c(cVar);
            }
            this.d.put(Integer.valueOf(i), aVar2);
            return aVar2;
        }

        public void m(x70.a aVar) {
            if (aVar != this.e) {
                this.e = aVar;
                this.f9836b.clear();
                this.d.clear();
            }
        }

        public void n(km0 km0Var) {
            this.f = km0Var;
            Iterator<o.a> it = this.d.values().iterator();
            while (it.hasNext()) {
                it.next().b(km0Var);
            }
        }

        public void o(com.google.android.exoplayer2.upstream.c cVar) {
            this.g = cVar;
            Iterator<o.a> it = this.d.values().iterator();
            while (it.hasNext()) {
                it.next().c(cVar);
            }
        }
    }

    private static final class b implements ns0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v0 f9838a;

        public b(v0 v0Var) {
            this.f9838a = v0Var;
        }

        @Override // defpackage.ns0
        public void a(long j, long j2) {
        }

        @Override // defpackage.ns0
        public void c(ps0 ps0Var) {
            cz3 cz3VarF = ps0Var.f(0, 3);
            ps0Var.p(new sd3.b(-9223372036854775807L));
            ps0Var.s();
            cz3VarF.d(this.f9838a.b().g0("text/x-unknown").K(this.f9838a.l).G());
        }

        @Override // defpackage.ns0
        public int d(os0 os0Var, my2 my2Var) throws IOException {
            return os0Var.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // defpackage.ns0
        public boolean e(os0 os0Var) {
            return true;
        }

        @Override // defpackage.ns0
        public void release() {
        }
    }

    public i(Context context, ts0 ts0Var) {
        this(new he0.a(context), ts0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ o.a e(Class cls) {
        return j(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ o.a f(Class cls, x70.a aVar) {
        return k(cls, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] g(v0 v0Var) {
        ns0[] ns0VarArr = new ns0[1];
        wq3 wq3Var = wq3.f27532a;
        ns0VarArr[0] = wq3Var.a(v0Var) ? new xq3(wq3Var.b(v0Var), v0Var) : new b(v0Var);
        return ns0VarArr;
    }

    private static o h(z0 z0Var, o oVar) {
        z0.d dVar = z0Var.f;
        if (dVar.f10277a == 0 && dVar.f10278b == Long.MIN_VALUE && !dVar.d) {
            return oVar;
        }
        long jE0 = p54.E0(z0Var.f.f10277a);
        long jE02 = p54.E0(z0Var.f.f10278b);
        z0.d dVar2 = z0Var.f;
        return new ClippingMediaSource(oVar, jE0, jE02, !dVar2.e, dVar2.f10279c, dVar2.d);
    }

    private o i(z0 z0Var, o oVar) {
        mf.e(z0Var.f10272b);
        z0Var.f10272b.getClass();
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o.a j(Class<? extends o.a> cls) {
        try {
            return cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o.a k(Class<? extends o.a> cls, x70.a aVar) {
        try {
            return cls.getConstructor(x70.a.class).newInstance(aVar);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // com.google.android.exoplayer2.source.o.a
    public o a(z0 z0Var) {
        mf.e(z0Var.f10272b);
        String scheme = z0Var.f10272b.f10295a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((o.a) mf.e(this.f9834c)).a(z0Var);
        }
        z0.h hVar = z0Var.f10272b;
        int iR0 = p54.r0(hVar.f10295a, hVar.f10296b);
        o.a aVarF = this.f9832a.f(iR0);
        mf.j(aVarF, "No suitable media source factory found for content type: " + iR0);
        z0.g.a aVarB = z0Var.d.b();
        if (z0Var.d.f10289a == -9223372036854775807L) {
            aVarB.k(this.e);
        }
        if (z0Var.d.d == -3.4028235E38f) {
            aVarB.j(this.h);
        }
        if (z0Var.d.e == -3.4028235E38f) {
            aVarB.h(this.i);
        }
        if (z0Var.d.f10290b == -9223372036854775807L) {
            aVarB.i(this.f);
        }
        if (z0Var.d.f10291c == -9223372036854775807L) {
            aVarB.g(this.g);
        }
        z0.g gVarF = aVarB.f();
        if (!gVarF.equals(z0Var.d)) {
            z0Var = z0Var.b().c(gVarF).a();
        }
        o oVarA = aVarF.a(z0Var);
        ImmutableList<z0.l> immutableList = ((z0.h) p54.j(z0Var.f10272b)).f;
        if (!immutableList.isEmpty()) {
            o[] oVarArr = new o[immutableList.size() + 1];
            oVarArr[0] = oVarA;
            for (int i = 0; i < immutableList.size(); i++) {
                if (this.j) {
                    final v0 v0VarG = new v0.b().g0(immutableList.get(i).f10305b).X(immutableList.get(i).f10306c).i0(immutableList.get(i).d).e0(immutableList.get(i).e).W(immutableList.get(i).f).U(immutableList.get(i).g).G();
                    x.b bVar = new x.b(this.f9833b, new ts0() { // from class: nf0
                        @Override // defpackage.ts0
                        public /* synthetic */ ns0[] a(Uri uri, Map map) {
                            return ss0.a(this, uri, map);
                        }

                        @Override // defpackage.ts0
                        public final ns0[] b() {
                            return i.g(v0VarG);
                        }
                    });
                    com.google.android.exoplayer2.upstream.c cVar = this.d;
                    if (cVar != null) {
                        bVar.c(cVar);
                    }
                    oVarArr[i + 1] = bVar.a(z0.e(immutableList.get(i).f10304a.toString()));
                } else {
                    d0.b bVar2 = new d0.b(this.f9833b);
                    com.google.android.exoplayer2.upstream.c cVar2 = this.d;
                    if (cVar2 != null) {
                        bVar2.b(cVar2);
                    }
                    oVarArr[i + 1] = bVar2.a(immutableList.get(i), -9223372036854775807L);
                }
            }
            oVarA = new MergingMediaSource(oVarArr);
        }
        return i(z0Var, h(z0Var, oVarA));
    }

    @Override // com.google.android.exoplayer2.source.o.a
    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public i b(km0 km0Var) {
        this.f9832a.n((km0) mf.f(km0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // com.google.android.exoplayer2.source.o.a
    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public i c(com.google.android.exoplayer2.upstream.c cVar) {
        this.d = (com.google.android.exoplayer2.upstream.c) mf.f(cVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f9832a.o(cVar);
        return this;
    }

    public i(x70.a aVar, ts0 ts0Var) {
        this.f9833b = aVar;
        a aVar2 = new a(ts0Var);
        this.f9832a = aVar2;
        aVar2.m(aVar);
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -9223372036854775807L;
        this.h = -3.4028235E38f;
        this.i = -3.4028235E38f;
    }
}
