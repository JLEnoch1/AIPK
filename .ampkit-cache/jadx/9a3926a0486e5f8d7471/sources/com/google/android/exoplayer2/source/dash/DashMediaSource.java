package com.google.android.exoplayer2.source.dash;

import a2.m;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.r0;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.c;
import com.google.android.exoplayer2.source.dash.e;
import com.google.android.exoplayer2.util.f0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import q2.c0;
import q2.d0;
import q2.e0;
import q2.f0;
import q2.i0;
import q2.l;
import w1.e0;
import w1.g0;
import w1.j;
import w1.s;
import w1.t;
import w1.v;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource extends w1.a {
    private final w0.e A;
    private l B;
    private d0 C;
    private i0 D;
    private IOException E;
    private Handler F;
    private Uri G;
    private Uri H;
    private a2.b I;
    private boolean J;
    private long K;
    private long L;
    private long M;
    private int N;
    private long O;
    private int P;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l.a f4231h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a.InterfaceC0040a f4232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w1.i f4233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f4234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final c0 f4235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f4236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f4237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e0.a f4238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f0.a f4239r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e f4240s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f4241t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final SparseArray f4242u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f4243v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f4244w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final e.b f4245x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final q2.e0 f4246y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final w0 f4247z;

    public static final class Factory implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0040a f4248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f4249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l.a f4250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v f4251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w1.i f4252e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c0 f4253f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f4254g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f4255h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f0.a f4256i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f4257j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Object f4258k;

        public Factory(a.InterfaceC0040a interfaceC0040a, l.a aVar) {
            this.f4248a = (a.InterfaceC0040a) com.google.android.exoplayer2.util.a.e(interfaceC0040a);
            this.f4250c = aVar;
            this.f4249b = new w();
            this.f4253f = new q2.w();
            this.f4254g = 30000L;
            this.f4252e = new j();
            this.f4257j = Collections.emptyList();
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
        @Override // w1.g0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public DashMediaSource c(w0 w0Var) {
            w0.b bVarA;
            w0.b bVarF;
            v vVarA;
            w0 w0VarA = w0Var;
            com.google.android.exoplayer2.util.a.e(w0VarA.f4830b);
            f0.a cVar = this.f4256i;
            if (cVar == null) {
                cVar = new a2.c();
            }
            List list = w0VarA.f4830b.f4871d.isEmpty() ? this.f4257j : w0VarA.f4830b.f4871d;
            f0.a dVar = !list.isEmpty() ? new u1.d(cVar, list) : cVar;
            w0.e eVar = w0VarA.f4830b;
            boolean z5 = eVar.f4875h == null && this.f4258k != null;
            boolean z6 = eVar.f4871d.isEmpty() && !list.isEmpty();
            if (!z5 || !z6) {
                if (!z5) {
                    if (z6) {
                        bVarA = w0Var.a();
                    }
                    w0 w0Var2 = w0VarA;
                    a2.b bVar = null;
                    l.a aVar = this.f4250c;
                    a.InterfaceC0040a interfaceC0040a = this.f4248a;
                    w1.i iVar = this.f4252e;
                    vVarA = this.f4251d;
                    if (vVarA == null) {
                    }
                    return new DashMediaSource(w0Var2, bVar, aVar, dVar, interfaceC0040a, iVar, vVarA, this.f4253f, this.f4254g, this.f4255h, null);
                }
                bVarF = w0Var.a().f(this.f4258k);
                w0VarA = bVarF.a();
                w0 w0Var22 = w0VarA;
                a2.b bVar2 = null;
                l.a aVar2 = this.f4250c;
                a.InterfaceC0040a interfaceC0040a2 = this.f4248a;
                w1.i iVar2 = this.f4252e;
                vVarA = this.f4251d;
                if (vVarA == null) {
                    vVarA = this.f4249b.a(w0Var22);
                }
                return new DashMediaSource(w0Var22, bVar2, aVar2, dVar, interfaceC0040a2, iVar2, vVarA, this.f4253f, this.f4254g, this.f4255h, null);
            }
            bVarA = w0Var.a().f(this.f4258k);
            bVarF = bVarA.e(list);
            w0VarA = bVarF.a();
            w0 w0Var222 = w0VarA;
            a2.b bVar22 = null;
            l.a aVar22 = this.f4250c;
            a.InterfaceC0040a interfaceC0040a22 = this.f4248a;
            w1.i iVar22 = this.f4252e;
            vVarA = this.f4251d;
            if (vVarA == null) {
            }
            return new DashMediaSource(w0Var222, bVar22, aVar22, dVar, interfaceC0040a22, iVar22, vVarA, this.f4253f, this.f4254g, this.f4255h, null);
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory b(v vVar) {
            this.f4251d = vVar;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory d(c0 c0Var) {
            if (c0Var == null) {
                c0Var = new q2.w();
            }
            this.f4253f = c0Var;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory a(List list) {
            if (list == null) {
                list = Collections.emptyList();
            }
            this.f4257j = list;
            return this;
        }

        public Factory(l.a aVar) {
            this(new c.a(aVar), aVar);
        }
    }

    class a implements f0.b {
        a() {
        }

        @Override // com.google.android.exoplayer2.util.f0.b
        public void a() {
            DashMediaSource.this.U(com.google.android.exoplayer2.util.f0.h());
        }

        @Override // com.google.android.exoplayer2.util.f0.b
        public void b(IOException iOException) {
            DashMediaSource.this.T(iOException);
        }
    }

    private static final class b extends y1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f4260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f4261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f4262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f4264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f4265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f4266h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final a2.b f4267i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final w0 f4268j;

        public b(long j6, long j7, long j8, int i6, long j9, long j10, long j11, a2.b bVar, w0 w0Var) {
            this.f4260b = j6;
            this.f4261c = j7;
            this.f4262d = j8;
            this.f4263e = i6;
            this.f4264f = j9;
            this.f4265g = j10;
            this.f4266h = j11;
            this.f4267i = bVar;
            this.f4268j = w0Var;
        }

        private long r(long j6) {
            z1.d dVarI;
            long j7 = this.f4266h;
            if (!s(this.f4267i)) {
                return j7;
            }
            if (j6 > 0) {
                j7 += j6;
                if (j7 > this.f4265g) {
                    return -9223372036854775807L;
                }
            }
            long j8 = this.f4264f + j7;
            long jG = this.f4267i.g(0);
            int i6 = 0;
            while (i6 < this.f4267i.e() - 1 && j8 >= jG) {
                j8 -= jG;
                i6++;
                jG = this.f4267i.g(i6);
            }
            a2.f fVarD = this.f4267i.d(i6);
            int iA = fVarD.a(2);
            return (iA == -1 || (dVarI = ((a2.i) ((a2.a) fVarD.f85c.get(iA)).f47c.get(0)).i()) == null || dVarI.g(jG) == 0) ? j7 : (j7 + dVarI.b(dVarI.a(j8, jG))) - j8;
        }

        private static boolean s(a2.b bVar) {
            return bVar.f54d && bVar.f55e != -9223372036854775807L && bVar.f52b == -9223372036854775807L;
        }

        @Override // com.google.android.exoplayer2.y1
        public int b(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f4263e) >= 0 && iIntValue < i()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.y1
        public y1.b g(int i6, y1.b bVar, boolean z5) {
            com.google.android.exoplayer2.util.a.c(i6, 0, i());
            return bVar.m(z5 ? this.f4267i.d(i6).f83a : null, z5 ? Integer.valueOf(this.f4263e + i6) : null, 0, this.f4267i.g(i6), p.a(this.f4267i.d(i6).f84b - this.f4267i.d(0).f84b) - this.f4264f);
        }

        @Override // com.google.android.exoplayer2.y1
        public int i() {
            return this.f4267i.e();
        }

        @Override // com.google.android.exoplayer2.y1
        public Object l(int i6) {
            com.google.android.exoplayer2.util.a.c(i6, 0, i());
            return Integer.valueOf(this.f4263e + i6);
        }

        @Override // com.google.android.exoplayer2.y1
        public y1.c n(int i6, y1.c cVar, long j6) {
            com.google.android.exoplayer2.util.a.c(i6, 0, 1);
            long jR = r(j6);
            Object obj = y1.c.f4961q;
            w0 w0Var = this.f4268j;
            a2.b bVar = this.f4267i;
            return cVar.e(obj, w0Var, bVar, this.f4260b, this.f4261c, this.f4262d, true, s(bVar), this.f4267i.f54d, jR, this.f4265g, 0, i() - 1, this.f4264f);
        }

        @Override // com.google.android.exoplayer2.y1
        public int o() {
            return 1;
        }
    }

    private final class c implements e.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void a() {
            DashMediaSource.this.N();
        }

        @Override // com.google.android.exoplayer2.source.dash.e.b
        public void b(long j6) {
            DashMediaSource.this.M(j6);
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f4270a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // q2.f0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, com.google.common.base.b.f5713c)).readLine();
            try {
                Matcher matcher = f4270a.matcher(line);
                if (!matcher.matches()) {
                    String strValueOf = String.valueOf(line);
                    throw new f1(strValueOf.length() != 0 ? "Couldn't parse timestamp: ".concat(strValueOf) : new String("Couldn't parse timestamp: "));
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j6 = k5.d.ANY_NON_NULL_MARKER.equals(matcher.group(4)) ? 1L : -1L;
                    long j7 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j6 * ((((j7 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60) * 1000);
                }
                return Long.valueOf(time);
            } catch (ParseException e6) {
                throw new f1(e6);
            }
        }
    }

    private final class e implements d0.b {
        private e() {
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void p(q2.f0 f0Var, long j6, long j7, boolean z5) {
            DashMediaSource.this.O(f0Var, j6, j7);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(q2.f0 f0Var, long j6, long j7) {
            DashMediaSource.this.P(f0Var, j6, j7);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0.c k(q2.f0 f0Var, long j6, long j7, IOException iOException, int i6) {
            return DashMediaSource.this.Q(f0Var, j6, j7, iOException, i6);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements q2.e0 {
        f() {
        }

        private void a() throws IOException {
            if (DashMediaSource.this.E != null) {
                throw DashMediaSource.this.E;
            }
        }

        @Override // q2.e0
        public void b() throws IOException {
            DashMediaSource.this.C.b();
            a();
        }
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f4273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4275c;

        private g(boolean z5, long j6, long j7) {
            this.f4273a = z5;
            this.f4274b = j6;
            this.f4275c = j7;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[PHI: r12
          0x0040: PHI (r12v4 boolean) = (r12v2 boolean), (r12v1 boolean) binds: [B:27:0x0071, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static g a(a2.f fVar, long j6) {
            boolean z5;
            boolean z6;
            long jMin;
            int size = fVar.f85c.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                int i8 = ((a2.a) fVar.f85c.get(i7)).f46b;
                if (i8 == 1 || i8 == 2) {
                    z5 = true;
                    break;
                }
            }
            z5 = false;
            long j7 = Long.MAX_VALUE;
            int i9 = 0;
            boolean zE = false;
            long jMax = 0;
            boolean z7 = false;
            while (i9 < size) {
                a2.a aVar = (a2.a) fVar.f85c.get(i9);
                if (!z5 || aVar.f46b != 3) {
                    z1.d dVarI = ((a2.i) aVar.f47c.get(i6)).i();
                    if (dVarI == null) {
                        return new g(true, 0L, j6);
                    }
                    zE |= dVarI.e();
                    int iG = dVarI.g(j6);
                    if (iG == 0) {
                        z6 = z5;
                        jMin = 0;
                        jMax = 0;
                        z7 = true;
                    } else if (z7) {
                        z6 = z5;
                        jMin = j7;
                    } else {
                        z6 = z5;
                        long jF = dVarI.f();
                        long j8 = j7;
                        jMax = Math.max(jMax, dVarI.b(jF));
                        if (iG != -1) {
                            long j9 = (jF + ((long) iG)) - 1;
                            jMin = Math.min(j8, dVarI.b(j9) + dVarI.c(j9, j6));
                        } else {
                            jMin = j8;
                        }
                    }
                }
                i9++;
                j7 = jMin;
                z5 = z6;
                i6 = 0;
            }
            return new g(zE, jMax, j7);
        }
    }

    private final class h implements d0.b {
        private h() {
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void p(q2.f0 f0Var, long j6, long j7, boolean z5) {
            DashMediaSource.this.O(f0Var, j6, j7);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void m(q2.f0 f0Var, long j6, long j7) {
            DashMediaSource.this.R(f0Var, j6, j7);
        }

        @Override // q2.d0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d0.c k(q2.f0 f0Var, long j6, long j7, IOException iOException, int i6) {
            return DashMediaSource.this.S(f0Var, j6, j7, iOException);
        }

        /* synthetic */ h(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class i implements f0.a {
        private i() {
        }

        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // q2.f0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            return Long.valueOf(s0.A0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        r0.a("goog.exo.dash");
    }

    private DashMediaSource(w0 w0Var, a2.b bVar, l.a aVar, f0.a aVar2, a.InterfaceC0040a interfaceC0040a, w1.i iVar, v vVar, c0 c0Var, long j6, boolean z5) {
        this.f4247z = w0Var;
        w0.e eVar = (w0.e) com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        this.A = eVar;
        Uri uri = eVar.f4868a;
        this.G = uri;
        this.H = uri;
        this.I = bVar;
        this.f4231h = aVar;
        this.f4239r = aVar2;
        this.f4232k = interfaceC0040a;
        this.f4234m = vVar;
        this.f4235n = c0Var;
        this.f4236o = j6;
        this.f4237p = z5;
        this.f4233l = iVar;
        boolean z6 = bVar != null;
        this.f4230g = z6;
        a aVar3 = null;
        this.f4238q = v(null);
        this.f4241t = new Object();
        this.f4242u = new SparseArray();
        this.f4245x = new c(this, aVar3);
        this.O = -9223372036854775807L;
        this.M = -9223372036854775807L;
        if (!z6) {
            this.f4240s = new e(this, aVar3);
            this.f4246y = new f();
            this.f4243v = new Runnable() { // from class: z1.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14760a.b0();
                }
            };
            this.f4244w = new Runnable() { // from class: z1.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14761a.K();
                }
            };
            return;
        }
        com.google.android.exoplayer2.util.a.g(true ^ bVar.f54d);
        this.f4240s = null;
        this.f4243v = null;
        this.f4244w = null;
        this.f4246y = new e0.a();
    }

    private long J() {
        return Math.min((this.N - 1) * 1000, 5000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        V(false);
    }

    private void L() {
        com.google.android.exoplayer2.util.f0.j(this.C, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(IOException iOException) {
        n.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        V(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(long j6) {
        this.M = j6;
        V(true);
    }

    private void V(boolean z5) {
        long j6;
        boolean z6;
        long j7;
        for (int i6 = 0; i6 < this.f4242u.size(); i6++) {
            int iKeyAt = this.f4242u.keyAt(i6);
            if (iKeyAt >= this.P) {
                ((com.google.android.exoplayer2.source.dash.b) this.f4242u.valueAt(i6)).M(this.I, iKeyAt - this.P);
            }
        }
        int iE = this.I.e() - 1;
        g gVarA = g.a(this.I.d(0), this.I.g(0));
        g gVarA2 = g.a(this.I.d(iE), this.I.g(iE));
        long jMax = gVarA.f4274b;
        long jMin = gVarA2.f4275c;
        if (!this.I.f54d || gVarA2.f4273a) {
            j6 = jMax;
            z6 = false;
        } else {
            jMin = Math.min((p.a(s0.X(this.M)) - p.a(this.I.f51a)) - p.a(this.I.d(iE).f84b), jMin);
            long j8 = this.I.f56f;
            if (j8 != -9223372036854775807L) {
                long jA = jMin - p.a(j8);
                while (jA < 0 && iE > 0) {
                    iE--;
                    jA += this.I.g(iE);
                }
                jMax = iE == 0 ? Math.max(jMax, jA) : this.I.g(0);
            }
            j6 = jMax;
            z6 = true;
        }
        long jG = jMin - j6;
        for (int i7 = 0; i7 < this.I.e() - 1; i7++) {
            jG += this.I.g(i7);
        }
        a2.b bVar = this.I;
        if (bVar.f54d) {
            long j9 = this.f4236o;
            if (!this.f4237p) {
                long j10 = bVar.f57g;
                if (j10 != -9223372036854775807L) {
                    j9 = j10;
                }
            }
            long jA2 = jG - p.a(j9);
            if (jA2 < 5000000) {
                jA2 = Math.min(5000000L, jG / 2);
            }
            j7 = jA2;
        } else {
            j7 = 0;
        }
        a2.b bVar2 = this.I;
        long j11 = bVar2.f51a;
        long jB = j11 != -9223372036854775807L ? j11 + bVar2.d(0).f84b + p.b(j6) : -9223372036854775807L;
        a2.b bVar3 = this.I;
        B(new b(bVar3.f51a, jB, this.M, this.P, j6, jG, j7, bVar3, this.f4247z));
        if (this.f4230g) {
            return;
        }
        this.F.removeCallbacks(this.f4244w);
        if (z6) {
            this.F.postDelayed(this.f4244w, 5000L);
        }
        if (this.J) {
            b0();
            return;
        }
        if (z5) {
            a2.b bVar4 = this.I;
            if (bVar4.f54d) {
                long j12 = bVar4.f55e;
                if (j12 != -9223372036854775807L) {
                    Z(Math.max(0L, (this.K + (j12 != 0 ? j12 : 5000L)) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void W(m mVar) {
        f0.a dVar;
        String str = mVar.f128a;
        if (s0.c(str, "urn:mpeg:dash:utc:direct:2014") || s0.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            X(mVar);
            return;
        }
        if (s0.c(str, "urn:mpeg:dash:utc:http-iso:2014") || s0.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            dVar = new d();
        } else {
            if (!s0.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !s0.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                if (s0.c(str, "urn:mpeg:dash:utc:ntp:2014") || s0.c(str, "urn:mpeg:dash:utc:ntp:2012")) {
                    L();
                    return;
                } else {
                    T(new IOException("Unsupported UTC timing scheme"));
                    return;
                }
            }
            dVar = new i(null);
        }
        Y(mVar, dVar);
    }

    private void X(m mVar) {
        try {
            U(s0.A0(mVar.f129b) - this.L);
        } catch (f1 e6) {
            T(e6);
        }
    }

    private void Y(m mVar, f0.a aVar) {
        a0(new q2.f0(this.B, Uri.parse(mVar.f129b), 5, aVar), new h(this, null), 1);
    }

    private void Z(long j6) {
        this.F.postDelayed(this.f4243v, j6);
    }

    private void a0(q2.f0 f0Var, d0.b bVar, int i6) {
        this.f4238q.z(new w1.p(f0Var.f12982a, f0Var.f12983b, this.C.n(f0Var, bVar, i6)), f0Var.f12984c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        Uri uri;
        this.F.removeCallbacks(this.f4243v);
        if (this.C.i()) {
            return;
        }
        if (this.C.j()) {
            this.J = true;
            return;
        }
        synchronized (this.f4241t) {
            uri = this.G;
        }
        this.J = false;
        a0(new q2.f0(this.B, uri, 4, this.f4239r), this.f4240s, this.f4235n.d(4));
    }

    @Override // w1.a
    protected void A(i0 i0Var) {
        this.D = i0Var;
        this.f4234m.b();
        if (this.f4230g) {
            V(false);
            return;
        }
        this.B = this.f4231h.a();
        this.C = new d0("Loader:DashMediaSource");
        this.F = s0.x();
        b0();
    }

    @Override // w1.a
    protected void C() {
        this.J = false;
        this.B = null;
        d0 d0Var = this.C;
        if (d0Var != null) {
            d0Var.l();
            this.C = null;
        }
        this.K = 0L;
        this.L = 0L;
        this.I = this.f4230g ? this.I : null;
        this.G = this.H;
        this.E = null;
        Handler handler = this.F;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.F = null;
        }
        this.M = -9223372036854775807L;
        this.N = 0;
        this.O = -9223372036854775807L;
        this.P = 0;
        this.f4242u.clear();
        this.f4234m.a();
    }

    void M(long j6) {
        long j7 = this.O;
        if (j7 == -9223372036854775807L || j7 < j6) {
            this.O = j6;
        }
    }

    void N() {
        this.F.removeCallbacks(this.f4244w);
        b0();
    }

    void O(q2.f0 f0Var, long j6, long j7) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f4235n.a(f0Var.f12982a);
        this.f4238q.q(pVar, f0Var.f12984c);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void P(q2.f0 f0Var, long j6, long j7) {
        boolean z5;
        String str;
        String string;
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f4235n.a(f0Var.f12982a);
        this.f4238q.t(pVar, f0Var.f12984c);
        a2.b bVar = (a2.b) f0Var.e();
        a2.b bVar2 = this.I;
        int iE = bVar2 == null ? 0 : bVar2.e();
        long j8 = bVar.d(0).f84b;
        int i6 = 0;
        while (i6 < iE && this.I.d(i6).f84b < j8) {
            i6++;
        }
        if (bVar.f54d) {
            if (iE - i6 > bVar.e()) {
                str = "DashMediaSource";
                string = "Loaded out of sync manifest";
            } else {
                long j9 = this.O;
                if (j9 != -9223372036854775807L) {
                    long j10 = bVar.f58h;
                    if (1000 * j10 <= j9) {
                        str = "DashMediaSource";
                        StringBuilder sb = new StringBuilder(73);
                        sb.append("Loaded stale dynamic manifest: ");
                        sb.append(j10);
                        sb.append(", ");
                        sb.append(j9);
                        string = sb.toString();
                    }
                }
                z5 = false;
                if (!z5) {
                    int i7 = this.N;
                    this.N = i7 + 1;
                    if (i7 < this.f4235n.d(f0Var.f12984c)) {
                        Z(J());
                        return;
                    } else {
                        this.E = new z1.a();
                        return;
                    }
                }
                this.N = 0;
            }
            n.h(str, string);
            z5 = true;
            if (!z5) {
            }
        }
        this.I = bVar;
        this.J = bVar.f54d & this.J;
        this.K = j6 - j7;
        this.L = j6;
        synchronized (this.f4241t) {
            if (f0Var.f12983b.f13022a == this.G) {
                Uri uriF = this.I.f60j;
                if (uriF == null) {
                    uriF = f0Var.f();
                }
                this.G = uriF;
            }
        }
        if (iE == 0) {
            a2.b bVar3 = this.I;
            if (bVar3.f54d) {
                m mVar = bVar3.f59i;
                if (mVar != null) {
                    W(mVar);
                    return;
                } else {
                    L();
                    return;
                }
            }
        } else {
            this.P += i6;
        }
        V(true);
    }

    d0.c Q(q2.f0 f0Var, long j6, long j7, IOException iOException, int i6) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        long jB = this.f4235n.b(new c0.a(pVar, new s(f0Var.f12984c), iOException, i6));
        d0.c cVarH = jB == -9223372036854775807L ? d0.f12957g : d0.h(false, jB);
        boolean z5 = !cVarH.c();
        this.f4238q.x(pVar, f0Var.f12984c, iOException, z5);
        if (z5) {
            this.f4235n.a(f0Var.f12982a);
        }
        return cVarH;
    }

    void R(q2.f0 f0Var, long j6, long j7) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f4235n.a(f0Var.f12982a);
        this.f4238q.t(pVar, f0Var.f12984c);
        U(((Long) f0Var.e()).longValue() - j6);
    }

    d0.c S(q2.f0 f0Var, long j6, long j7, IOException iOException) {
        this.f4238q.x(new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b()), f0Var.f12984c, iOException, true);
        this.f4235n.a(f0Var.f12982a);
        T(iOException);
        return d0.f12956f;
    }

    @Override // w1.v
    public w0 a() {
        return this.f4247z;
    }

    @Override // w1.v
    public void e() {
        this.f4246y.b();
    }

    @Override // w1.v
    public void i(t tVar) {
        com.google.android.exoplayer2.source.dash.b bVar = (com.google.android.exoplayer2.source.dash.b) tVar;
        bVar.I();
        this.f4242u.remove(bVar.f4279a);
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        int iIntValue = ((Integer) aVar.f14464a).intValue() - this.P;
        e0.a aVarW = w(aVar, this.I.d(iIntValue).f84b);
        com.google.android.exoplayer2.source.dash.b bVar2 = new com.google.android.exoplayer2.source.dash.b(this.P + iIntValue, this.I, iIntValue, this.f4232k, this.D, this.f4234m, t(aVar), this.f4235n, aVarW, this.M, this.f4246y, bVar, this.f4233l, this.f4245x);
        this.f4242u.put(bVar2.f4279a, bVar2);
        return bVar2;
    }

    /* synthetic */ DashMediaSource(w0 w0Var, a2.b bVar, l.a aVar, f0.a aVar2, a.InterfaceC0040a interfaceC0040a, w1.i iVar, com.google.android.exoplayer2.drm.v vVar, c0 c0Var, long j6, boolean z5, a aVar3) {
        this(w0Var, bVar, aVar, aVar2, interfaceC0040a, iVar, vVar, c0Var, j6, z5);
    }
}
