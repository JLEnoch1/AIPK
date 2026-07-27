package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.dash.e;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.upstream.d;
import com.google.android.exoplayer2.z0;
import com.google.common.math.LongMath;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.ax0;
import defpackage.d5;
import defpackage.e70;
import defpackage.f70;
import defpackage.g54;
import defpackage.i70;
import defpackage.iw;
import defpackage.km0;
import defpackage.l63;
import defpackage.mf;
import defpackage.ml;
import defpackage.n10;
import defpackage.n32;
import defpackage.p54;
import defpackage.sh3;
import defpackage.sv1;
import defpackage.u5;
import defpackage.ur2;
import defpackage.uv1;
import defpackage.x70;
import defpackage.xm3;
import defpackage.xz3;
import defpackage.yy1;
import defpackage.zd0;
import defpackage.zr0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class DashMediaSource extends com.google.android.exoplayer2.source.a {
    private Loader A;

    @Nullable
    private xz3 B;
    private IOException C;
    private Handler D;
    private z0.g E;
    private Uri F;
    private Uri G;
    private e70 H;
    private boolean I;
    private long J;
    private long K;
    private long L;
    private int M;
    private long N;
    private int O;
    private final z0 h;
    private final boolean i;
    private final x70.a j;
    private final a.InterfaceC0427a k;
    private final n10 l;
    private final i m;
    private final com.google.android.exoplayer2.upstream.c n;
    private final ml o;
    private final long p;
    private final p.a q;
    private final d.a<? extends e70> r;
    private final e s;
    private final Object t;
    private final SparseArray<com.google.android.exoplayer2.source.dash.b> u;
    private final Runnable v;
    private final Runnable w;
    private final e.b x;
    private final uv1 y;
    private x70 z;

    public static final class Factory implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0427a f9717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final x70.a f9718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private km0 f9719c;
        private n10 d;
        private com.google.android.exoplayer2.upstream.c e;
        private long f;

        @Nullable
        private d.a<? extends e70> g;

        public Factory(x70.a aVar) {
            this(new c.a(aVar), aVar);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public DashMediaSource a(z0 z0Var) {
            mf.e(z0Var.f10272b);
            d.a f70Var = this.g;
            if (f70Var == null) {
                f70Var = new f70();
            }
            List<StreamKey> list = z0Var.f10272b.d;
            return new DashMediaSource(z0Var, null, this.f9718b, !list.isEmpty() ? new ax0(f70Var, list) : f70Var, this.f9717a, this.d, this.f9719c.a(z0Var), this.e, this.f, null);
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Factory b(km0 km0Var) {
            this.f9719c = (km0) mf.f(km0Var, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // com.google.android.exoplayer2.source.o.a
        @CanIgnoreReturnValue
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory c(com.google.android.exoplayer2.upstream.c cVar) {
            this.e = (com.google.android.exoplayer2.upstream.c) mf.f(cVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        public Factory(a.InterfaceC0427a interfaceC0427a, @Nullable x70.a aVar) {
            this.f9717a = (a.InterfaceC0427a) mf.e(interfaceC0427a);
            this.f9718b = aVar;
            this.f9719c = new com.google.android.exoplayer2.drm.g();
            this.e = new com.google.android.exoplayer2.upstream.b();
            this.f = 30000L;
            this.d = new zd0();
        }
    }

    class a implements xm3.b {
        a() {
        }

        @Override // xm3.b
        public void a(IOException iOException) {
            DashMediaSource.this.Z(iOException);
        }

        @Override // xm3.b
        public void b() {
            DashMediaSource.this.a0(xm3.h());
        }
    }

    private static final class b extends h2 {
        private final long f;
        private final long g;
        private final long h;
        private final int i;
        private final long j;
        private final long k;
        private final long l;
        private final e70 m;
        private final z0 n;

        @Nullable
        private final z0.g o;

        public b(long j, long j2, long j3, int i, long j4, long j5, long j6, e70 e70Var, z0 z0Var, @Nullable z0.g gVar) {
            mf.g(e70Var.d == (gVar != null));
            this.f = j;
            this.g = j2;
            this.h = j3;
            this.i = i;
            this.j = j4;
            this.k = j5;
            this.l = j6;
            this.m = e70Var;
            this.n = z0Var;
            this.o = gVar;
        }

        private long w(long j) {
            i70 i70VarL;
            long j2 = this.l;
            if (!x(this.m)) {
                return j2;
            }
            if (j > 0) {
                j2 += j;
                if (j2 > this.k) {
                    return -9223372036854775807L;
                }
            }
            long j3 = this.j + j2;
            long jG = this.m.g(0);
            int i = 0;
            while (i < this.m.e() - 1 && j3 >= jG) {
                j3 -= jG;
                i++;
                jG = this.m.g(i);
            }
            ur2 ur2VarD = this.m.d(i);
            int iA = ur2VarD.a(2);
            return (iA == -1 || (i70VarL = ur2VarD.f26878c.get(iA).f20024c.get(0).l()) == null || i70VarL.h(jG) == 0) ? j2 : (j2 + i70VarL.b(i70VarL.g(j3, jG))) - j3;
        }

        private static boolean x(e70 e70Var) {
            return e70Var.d && e70Var.e != -9223372036854775807L && e70Var.f20399b == -9223372036854775807L;
        }

        @Override // com.google.android.exoplayer2.h2
        public int f(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.i) >= 0 && iIntValue < m()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.h2
        public h2.b k(int i, h2.b bVar, boolean z) {
            mf.c(i, 0, m());
            return bVar.u(z ? this.m.d(i).f26876a : null, z ? Integer.valueOf(this.i + i) : null, 0, this.m.g(i), p54.E0(this.m.d(i).f26877b - this.m.d(0).f26877b) - this.j);
        }

        @Override // com.google.android.exoplayer2.h2
        public int m() {
            return this.m.e();
        }

        @Override // com.google.android.exoplayer2.h2
        public Object q(int i) {
            mf.c(i, 0, m());
            return Integer.valueOf(this.i + i);
        }

        @Override // com.google.android.exoplayer2.h2
        public h2.d s(int i, h2.d dVar, long j) {
            mf.c(i, 0, 1);
            long jW = w(j);
            Object obj = h2.d.r;
            z0 z0Var = this.n;
            e70 e70Var = this.m;
            return dVar.i(obj, z0Var, e70Var, this.f, this.g, this.h, true, x(e70Var), this.o, jW, this.k, 0, m() - 1, this.j);
        }

        @Override // com.google.android.exoplayer2.h2
        public int t() {
            return 1;
        }
    }

    private final class c implements e.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void a(long j) {
            DashMediaSource.this.S(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void b() {
            DashMediaSource.this.T();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements d.a<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f9722a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // com.google.android.exoplayer2.upstream.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, iw.f22876c)).readLine();
            try {
                Matcher matcher = f9722a.matcher(line);
                if (!matcher.matches()) {
                    throw ParserException.createForMalformedManifest("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j2 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j * ((((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw ParserException.createForMalformedManifest(null, e);
            }
        }
    }

    private final class e implements Loader.b<com.google.android.exoplayer2.upstream.d<e70>> {
        private e() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(com.google.android.exoplayer2.upstream.d<e70> dVar, long j, long j2, boolean z) {
            DashMediaSource.this.U(dVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(com.google.android.exoplayer2.upstream.d<e70> dVar, long j, long j2) {
            DashMediaSource.this.V(dVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.c o(com.google.android.exoplayer2.upstream.d<e70> dVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.W(dVar, j, j2, iOException, i);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements uv1 {
        f() {
        }

        private void b() throws IOException {
            if (DashMediaSource.this.C != null) {
                throw DashMediaSource.this.C;
            }
        }

        @Override // defpackage.uv1
        public void a() throws IOException {
            DashMediaSource.this.A.a();
            b();
        }
    }

    private final class g implements Loader.b<com.google.android.exoplayer2.upstream.d<Long>> {
        private g() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(com.google.android.exoplayer2.upstream.d<Long> dVar, long j, long j2, boolean z) {
            DashMediaSource.this.U(dVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(com.google.android.exoplayer2.upstream.d<Long> dVar, long j, long j2) {
            DashMediaSource.this.X(dVar, j, j2);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.c o(com.google.android.exoplayer2.upstream.d<Long> dVar, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.Y(dVar, j, j2, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements d.a<Long> {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // com.google.android.exoplayer2.upstream.d.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(p54.L0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        zr0.a("goog.exo.dash");
    }

    /* synthetic */ DashMediaSource(z0 z0Var, e70 e70Var, x70.a aVar, d.a aVar2, a.InterfaceC0427a interfaceC0427a, n10 n10Var, i iVar, com.google.android.exoplayer2.upstream.c cVar, long j, a aVar3) {
        this(z0Var, e70Var, aVar, aVar2, interfaceC0427a, n10Var, iVar, cVar, j);
    }

    private static long K(ur2 ur2Var, long j, long j2) {
        long jE0 = p54.E0(ur2Var.f26877b);
        boolean zO = O(ur2Var);
        long jMin = LocationRequestCompat.PASSIVE_INTERVAL;
        for (int i = 0; i < ur2Var.f26878c.size(); i++) {
            d5 d5Var = ur2Var.f26878c.get(i);
            List<l63> list = d5Var.f20024c;
            int i2 = d5Var.f20023b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zO || !z) && !list.isEmpty()) {
                i70 i70VarL = list.get(0).l();
                if (i70VarL == null) {
                    return jE0 + j;
                }
                long jK = i70VarL.k(j, j2);
                if (jK == 0) {
                    return jE0;
                }
                long jD = (i70VarL.d(j, j2) + jK) - 1;
                jMin = Math.min(jMin, i70VarL.c(jD, j) + i70VarL.b(jD) + jE0);
            }
        }
        return jMin;
    }

    private static long L(ur2 ur2Var, long j, long j2) {
        long jE0 = p54.E0(ur2Var.f26877b);
        boolean zO = O(ur2Var);
        long jMax = jE0;
        for (int i = 0; i < ur2Var.f26878c.size(); i++) {
            d5 d5Var = ur2Var.f26878c.get(i);
            List<l63> list = d5Var.f20024c;
            int i2 = d5Var.f20023b;
            boolean z = (i2 == 1 || i2 == 2) ? false : true;
            if ((!zO || !z) && !list.isEmpty()) {
                i70 i70VarL = list.get(0).l();
                if (i70VarL == null) {
                    return jE0;
                }
                if (i70VarL.k(j, j2) == 0) {
                    return jE0;
                }
                jMax = Math.max(jMax, i70VarL.b(i70VarL.d(j, j2)) + jE0);
            }
        }
        return jMax;
    }

    private static long M(e70 e70Var, long j) {
        i70 i70VarL;
        int iE = e70Var.e() - 1;
        ur2 ur2VarD = e70Var.d(iE);
        long jE0 = p54.E0(ur2VarD.f26877b);
        long jG = e70Var.g(iE);
        long jE02 = p54.E0(j);
        long jE03 = p54.E0(e70Var.f20398a);
        long jE04 = p54.E0(PushUIConfig.dismissTime);
        for (int i = 0; i < ur2VarD.f26878c.size(); i++) {
            List<l63> list = ur2VarD.f26878c.get(i).f20024c;
            if (!list.isEmpty() && (i70VarL = list.get(0).l()) != null) {
                long jE = ((jE03 + jE0) + i70VarL.e(jG, jE02)) - jE02;
                if (jE < jE04 - 100000 || (jE > jE04 && jE < jE04 + 100000)) {
                    jE04 = jE;
                }
            }
        }
        return LongMath.a(jE04, 1000L, RoundingMode.CEILING);
    }

    private long N() {
        return Math.min((this.M - 1) * 1000, 5000);
    }

    private static boolean O(ur2 ur2Var) {
        for (int i = 0; i < ur2Var.f26878c.size(); i++) {
            int i2 = ur2Var.f26878c.get(i).f20023b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean P(ur2 ur2Var) {
        for (int i = 0; i < ur2Var.f26878c.size(); i++) {
            i70 i70VarL = ur2Var.f26878c.get(i).f20024c.get(0).l();
            if (i70VarL == null || i70VarL.i()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        b0(false);
    }

    private void R() {
        xm3.j(this.A, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(IOException iOException) {
        yy1.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        b0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(long j) {
        this.L = j;
        b0(true);
    }

    private void b0(boolean z) {
        ur2 ur2Var;
        long j;
        long j2;
        for (int i = 0; i < this.u.size(); i++) {
            int iKeyAt = this.u.keyAt(i);
            if (iKeyAt >= this.O) {
                this.u.valueAt(i).L(this.H, iKeyAt - this.O);
            }
        }
        ur2 ur2VarD = this.H.d(0);
        int iE = this.H.e() - 1;
        ur2 ur2VarD2 = this.H.d(iE);
        long jG = this.H.g(iE);
        long jE0 = p54.E0(p54.b0(this.L));
        long jL = L(ur2VarD, this.H.g(0), jE0);
        long jK = K(ur2VarD2, jG, jE0);
        boolean z2 = this.H.d && !P(ur2VarD2);
        if (z2) {
            long j3 = this.H.f;
            if (j3 != -9223372036854775807L) {
                jL = Math.max(jL, jK - p54.E0(j3));
            }
        }
        long j4 = jK - jL;
        e70 e70Var = this.H;
        if (e70Var.d) {
            mf.g(e70Var.f20398a != -9223372036854775807L);
            long jE02 = (jE0 - p54.E0(this.H.f20398a)) - jL;
            i0(jE02, j4);
            long jI1 = this.H.f20398a + p54.i1(jL);
            long jE03 = jE02 - p54.E0(this.E.f10289a);
            long jMin = Math.min(5000000L, j4 / 2);
            j = jI1;
            j2 = jE03 < jMin ? jMin : jE03;
            ur2Var = ur2VarD;
        } else {
            ur2Var = ur2VarD;
            j = -9223372036854775807L;
            j2 = 0;
        }
        long jE04 = jL - p54.E0(ur2Var.f26877b);
        e70 e70Var2 = this.H;
        C(new b(e70Var2.f20398a, j, this.L, this.O, jE04, j4, j2, e70Var2, this.h, e70Var2.d ? this.E : null));
        if (this.i) {
            return;
        }
        this.D.removeCallbacks(this.w);
        if (z2) {
            this.D.postDelayed(this.w, M(this.H, p54.b0(this.L)));
        }
        if (this.I) {
            h0();
            return;
        }
        if (z) {
            e70 e70Var3 = this.H;
            if (e70Var3.d) {
                long j5 = e70Var3.e;
                if (j5 != -9223372036854775807L) {
                    if (j5 == 0) {
                        j5 = PushUIConfig.dismissTime;
                    }
                    f0(Math.max(0L, (this.J + j5) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void c0(g54 g54Var) {
        String str = g54Var.f21452a;
        if (p54.c(str, "urn:mpeg:dash:utc:direct:2014") || p54.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            d0(g54Var);
            return;
        }
        if (p54.c(str, "urn:mpeg:dash:utc:http-iso:2014") || p54.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            e0(g54Var, new d());
            return;
        }
        if (p54.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") || p54.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            e0(g54Var, new h(null));
        } else if (p54.c(str, "urn:mpeg:dash:utc:ntp:2014") || p54.c(str, "urn:mpeg:dash:utc:ntp:2012")) {
            R();
        } else {
            Z(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void d0(g54 g54Var) {
        try {
            a0(p54.L0(g54Var.f21453b) - this.K);
        } catch (ParserException e2) {
            Z(e2);
        }
    }

    private void e0(g54 g54Var, d.a<Long> aVar) {
        g0(new com.google.android.exoplayer2.upstream.d(this.z, Uri.parse(g54Var.f21453b), 5, aVar), new g(this, null), 1);
    }

    private void f0(long j) {
        this.D.postDelayed(this.v, j);
    }

    private <T> void g0(com.google.android.exoplayer2.upstream.d<T> dVar, Loader.b<com.google.android.exoplayer2.upstream.d<T>> bVar, int i) {
        this.q.z(new sv1(dVar.f10177a, dVar.f10178b, this.A.n(dVar, bVar, i)), dVar.f10179c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        Uri uri;
        this.D.removeCallbacks(this.v);
        if (this.A.i()) {
            return;
        }
        if (this.A.j()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        g0(new com.google.android.exoplayer2.upstream.d(this.z, uri, 4, this.r), this.s, this.n.b(4));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i0(long j, long j2) {
        long j3;
        long jMin;
        long jI1;
        long j4;
        long jR;
        long j5;
        long jR2;
        float f2;
        float f3;
        sh3 sh3Var;
        long jI12 = p54.i1(j);
        long j6 = this.h.d.f10291c;
        if (j6 == -9223372036854775807L) {
            sh3 sh3Var2 = this.H.j;
            if (sh3Var2 != null) {
                long j7 = sh3Var2.f26203c;
                if (j7 != -9223372036854775807L) {
                    jMin = Math.min(jI12, j7);
                }
            }
            j3 = jI12;
            jI1 = p54.i1(j - j2);
            if (jI1 < 0 && j3 > 0) {
                jI1 = 0;
            }
            j4 = this.H.f20400c;
            if (j4 != -9223372036854775807L) {
                jI1 = Math.min(jI1 + j4, jI12);
            }
            jR = jI1;
            j5 = this.h.d.f10290b;
            if (j5 == -9223372036854775807L) {
                jR = p54.r(j5, jR, jI12);
            } else {
                sh3 sh3Var3 = this.H.j;
                if (sh3Var3 != null) {
                    long j8 = sh3Var3.f26202b;
                    if (j8 != -9223372036854775807L) {
                        jR = p54.r(j8, jR, jI12);
                    }
                }
            }
            if (jR > j3) {
                j3 = jR;
            }
            jR2 = this.E.f10289a;
            if (jR2 == -9223372036854775807L) {
                e70 e70Var = this.H;
                sh3 sh3Var4 = e70Var.j;
                if (sh3Var4 != null) {
                    long j9 = sh3Var4.f26201a;
                    if (j9 != -9223372036854775807L) {
                        jR2 = j9;
                    } else {
                        jR2 = e70Var.g;
                        if (jR2 == -9223372036854775807L) {
                            jR2 = this.p;
                        }
                    }
                }
            }
            if (jR2 < jR) {
                jR2 = jR;
            }
            if (jR2 > j3) {
                jR2 = p54.r(p54.i1(j - Math.min(5000000L, j2 / 2)), jR, j3);
            }
            z0.g gVar = this.h.d;
            f2 = gVar.d;
            if (f2 == -3.4028235E38f) {
                sh3 sh3Var5 = this.H.j;
                f2 = sh3Var5 != null ? sh3Var5.d : -3.4028235E38f;
            }
            f3 = gVar.e;
            if (f3 == -3.4028235E38f) {
                sh3 sh3Var6 = this.H.j;
                f3 = sh3Var6 != null ? sh3Var6.e : -3.4028235E38f;
            }
            if (f2 == -3.4028235E38f && f3 == -3.4028235E38f && ((sh3Var = this.H.j) == null || sh3Var.f26201a == -9223372036854775807L)) {
                f2 = 1.0f;
                f3 = 1.0f;
            }
            this.E = new z0.g.a().k(jR2).i(jR).g(j3).j(f2).h(f3).f();
        }
        jMin = Math.min(jI12, j6);
        j3 = jMin;
        jI1 = p54.i1(j - j2);
        if (jI1 < 0) {
            jI1 = 0;
        }
        j4 = this.H.f20400c;
        if (j4 != -9223372036854775807L) {
        }
        jR = jI1;
        j5 = this.h.d.f10290b;
        if (j5 == -9223372036854775807L) {
        }
        if (jR > j3) {
        }
        jR2 = this.E.f10289a;
        if (jR2 == -9223372036854775807L) {
        }
        if (jR2 < jR) {
        }
        if (jR2 > j3) {
        }
        z0.g gVar2 = this.h.d;
        f2 = gVar2.d;
        if (f2 == -3.4028235E38f) {
        }
        f3 = gVar2.e;
        if (f3 == -3.4028235E38f) {
        }
        if (f2 == -3.4028235E38f) {
            f2 = 1.0f;
            f3 = 1.0f;
        }
        this.E = new z0.g.a().k(jR2).i(jR).g(j3).j(f2).h(f3).f();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void B(@Nullable xz3 xz3Var) {
        this.B = xz3Var;
        this.m.prepare();
        this.m.b(Looper.myLooper(), z());
        if (this.i) {
            b0(false);
            return;
        }
        this.z = this.j.a();
        this.A = new Loader("DashMediaSource");
        this.D = p54.w();
        h0();
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void D() {
        this.I = false;
        this.z = null;
        Loader loader = this.A;
        if (loader != null) {
            loader.l();
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.H = this.i ? this.H : null;
        this.F = this.G;
        this.C = null;
        Handler handler = this.D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D = null;
        }
        this.L = -9223372036854775807L;
        this.M = 0;
        this.N = -9223372036854775807L;
        this.O = 0;
        this.u.clear();
        this.o.i();
        this.m.release();
    }

    void S(long j) {
        long j2 = this.N;
        if (j2 == -9223372036854775807L || j2 < j) {
            this.N = j;
        }
    }

    void T() {
        this.D.removeCallbacks(this.w);
        h0();
    }

    void U(com.google.android.exoplayer2.upstream.d<?> dVar, long j, long j2) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.n.d(dVar.f10177a);
        this.q.q(sv1Var, dVar.f10179c);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void V(com.google.android.exoplayer2.upstream.d<e70> dVar, long j, long j2) {
        boolean z;
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.n.d(dVar.f10177a);
        this.q.t(sv1Var, dVar.f10179c);
        e70 e70VarE = dVar.e();
        e70 e70Var = this.H;
        int iE = e70Var == null ? 0 : e70Var.e();
        long j3 = e70VarE.d(0).f26877b;
        int i = 0;
        while (i < iE && this.H.d(i).f26877b < j3) {
            i++;
        }
        if (e70VarE.d) {
            if (iE - i > e70VarE.e()) {
                yy1.i("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j4 = this.N;
                if (j4 == -9223372036854775807L || e70VarE.h * 1000 > j4) {
                    z = false;
                    if (!z) {
                        int i2 = this.M;
                        this.M = i2 + 1;
                        if (i2 < this.n.b(dVar.f10179c)) {
                            f0(N());
                            return;
                        } else {
                            this.C = new DashManifestStaleException();
                            return;
                        }
                    }
                    this.M = 0;
                } else {
                    yy1.i("DashMediaSource", "Loaded stale dynamic manifest: " + e70VarE.h + ", " + this.N);
                }
            }
            z = true;
            if (!z) {
            }
        }
        this.H = e70VarE;
        this.I = e70VarE.d & this.I;
        this.J = j - j2;
        this.K = j;
        synchronized (this.t) {
            if (dVar.f10178b.f10131a == this.F) {
                Uri uriF = this.H.k;
                if (uriF == null) {
                    uriF = dVar.f();
                }
                this.F = uriF;
            }
        }
        if (iE != 0) {
            this.O += i;
            b0(true);
            return;
        }
        e70 e70Var2 = this.H;
        if (!e70Var2.d) {
            b0(true);
            return;
        }
        g54 g54Var = e70Var2.i;
        if (g54Var != null) {
            c0(g54Var);
        } else {
            R();
        }
    }

    Loader.c W(com.google.android.exoplayer2.upstream.d<e70> dVar, long j, long j2, IOException iOException, int i) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        long jA = this.n.a(new c.C0438c(sv1Var, new n32(dVar.f10179c), iOException, i));
        Loader.c cVarH = jA == -9223372036854775807L ? Loader.g : Loader.h(false, jA);
        boolean z = !cVarH.c();
        this.q.x(sv1Var, dVar.f10179c, iOException, z);
        if (z) {
            this.n.d(dVar.f10177a);
        }
        return cVarH;
    }

    void X(com.google.android.exoplayer2.upstream.d<Long> dVar, long j, long j2) {
        sv1 sv1Var = new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b());
        this.n.d(dVar.f10177a);
        this.q.t(sv1Var, dVar.f10179c);
        a0(dVar.e().longValue() - j);
    }

    Loader.c Y(com.google.android.exoplayer2.upstream.d<Long> dVar, long j, long j2, IOException iOException) {
        this.q.x(new sv1(dVar.f10177a, dVar.f10178b, dVar.f(), dVar.d(), j, j2, dVar.b()), dVar.f10179c, iOException, true);
        this.n.d(dVar.f10177a);
        Z(iOException);
        return Loader.f;
    }

    @Override // com.google.android.exoplayer2.source.o
    public n e(o.b bVar, u5 u5Var, long j) {
        int iIntValue = ((Integer) bVar.f23244a).intValue() - this.O;
        p.a aVarW = w(bVar, this.H.d(iIntValue).f26877b);
        com.google.android.exoplayer2.source.dash.b bVar2 = new com.google.android.exoplayer2.source.dash.b(iIntValue + this.O, this.H, this.o, iIntValue, this.k, this.B, this.m, t(bVar), this.n, aVarW, this.L, this.y, u5Var, this.l, this.x, z());
        this.u.put(bVar2.f9726a, bVar2);
        return bVar2;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void f(n nVar) {
        com.google.android.exoplayer2.source.dash.b bVar = (com.google.android.exoplayer2.source.dash.b) nVar;
        bVar.H();
        this.u.remove(bVar.f9726a);
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.source.o
    public void n() throws IOException {
        this.y.a();
    }

    private DashMediaSource(z0 z0Var, @Nullable e70 e70Var, @Nullable x70.a aVar, @Nullable d.a<? extends e70> aVar2, a.InterfaceC0427a interfaceC0427a, n10 n10Var, i iVar, com.google.android.exoplayer2.upstream.c cVar, long j) {
        this.h = z0Var;
        this.E = z0Var.d;
        this.F = ((z0.h) mf.e(z0Var.f10272b)).f10295a;
        this.G = z0Var.f10272b.f10295a;
        this.H = e70Var;
        this.j = aVar;
        this.r = aVar2;
        this.k = interfaceC0427a;
        this.m = iVar;
        this.n = cVar;
        this.p = j;
        this.l = n10Var;
        this.o = new ml();
        boolean z = e70Var != null;
        this.i = z;
        a aVar3 = null;
        this.q = v(null);
        this.t = new Object();
        this.u = new SparseArray<>();
        this.x = new c(this, aVar3);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        if (!z) {
            this.s = new e(this, aVar3);
            this.y = new f();
            this.v = new Runnable() { // from class: g70
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21465a.h0();
                }
            };
            this.w = new Runnable() { // from class: h70
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21763a.Q();
                }
            };
            return;
        }
        mf.g(true ^ e70Var.d);
        this.s = null;
        this.v = null;
        this.w = null;
        this.y = new uv1.a();
    }
}
