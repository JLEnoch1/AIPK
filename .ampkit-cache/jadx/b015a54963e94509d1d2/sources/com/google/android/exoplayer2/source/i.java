package com.google.android.exoplayer2.source;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.d0;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.i;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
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
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private dr3<o.a> l(int i) {
            dr3<o.a> dr3Var;
            dr3<o.a> dr3Var2;
            if (this.f9836b.containsKey(Integer.valueOf(i))) {
                return this.f9836b.get(Integer.valueOf(i));
            }
            final x70.a aVar = (x70.a) mf.e(this.e);
            dr3<o.a> dr3Var3 = null;
            if (i == 0) {
                final Class clsAsSubclass = DashMediaSource.Factory.class.asSubclass(o.a.class);
                dr3Var = new dr3() { // from class: com.google.android.exoplayer2.source.d
                    @Override // defpackage.dr3
                    public final Object get() {
                        return i.f(clsAsSubclass, aVar);
                    }
                };
            } else if (i == 1) {
                final Class clsAsSubclass2 = SsMediaSource.Factory.class.asSubclass(o.a.class);
                dr3Var = new dr3() { // from class: com.google.android.exoplayer2.source.e
                    @Override // defpackage.dr3
                    public final Object get() {
                        return i.f(clsAsSubclass2, aVar);
                    }
                };
            } else {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            dr3Var2 = new dr3() { // from class: com.google.android.exoplayer2.source.h
                                @Override // defpackage.dr3
                                public final Object get() {
                                    return this.f9760a.k(aVar);
                                }
                            };
                        }
                        this.f9836b.put(Integer.valueOf(i), dr3Var3);
                        if (dr3Var3 != null) {
                            this.f9837c.add(Integer.valueOf(i));
                        }
                        return dr3Var3;
                    }
                    final Class clsAsSubclass3 = RtspMediaSource.Factory.class.asSubclass(o.a.class);
                    dr3Var2 = new dr3() { // from class: com.google.android.exoplayer2.source.g
                        @Override // defpackage.dr3
                        public final Object get() {
                            return i.e(clsAsSubclass3);
                        }
                    };
                    dr3Var3 = dr3Var2;
                    this.f9836b.put(Integer.valueOf(i), dr3Var3);
                    if (dr3Var3 != null) {
                    }
                    return dr3Var3;
                }
                final Class clsAsSubclass4 = HlsMediaSource.Factory.class.asSubclass(o.a.class);
                dr3Var = new dr3() { // from class: com.google.android.exoplayer2.source.f
                    @Override // defpackage.dr3
                    public final Object get() {
                        return i.f(clsAsSubclass4, aVar);
                    }
                };
            }
            dr3Var3 = dr3Var;
            this.f9836b.put(Integer.valueOf(i), dr3Var3);
            if (dr3Var3 != null) {
            }
            return dr3Var3;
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
