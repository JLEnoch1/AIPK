package h1;

import android.net.Uri;
import c1.a0;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.t;
import c1.u;
import c1.w;
import com.google.android.exoplayer2.audio.c1;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import h1.g;
import java.io.EOFException;
import java.util.Map;
import n1.a;
import okio.internal._BufferKt;
import s1.h;
import s1.m;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c1.i {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o f10808u = new o() { // from class: h1.d
        @Override // c1.o
        public final c1.i[] a() {
            return f.p();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final h.a f10809v = new h.a() { // from class: h1.e
        @Override // s1.h.a
        public final boolean a(int i6, int i7, int i8, int i9, int i10) {
            return f.q(i6, i7, i8, i9, i10);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f10812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c1.a f10813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f10814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f10815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a0 f10816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f10817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a0 f10818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a0 f10819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10820k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n1.a f10821l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10822m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f10823n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10824o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f10826q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f10827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f10828s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f10829t;

    public f() {
        this(0);
    }

    private void f() {
        com.google.android.exoplayer2.util.a.i(this.f10818i);
        s0.j(this.f10817h);
    }

    private g i(j jVar) {
        long jM;
        long jE;
        g gVarS = s(jVar);
        c cVarR = r(this.f10821l, jVar.p());
        if (this.f10827r) {
            return new g.a();
        }
        if ((this.f10810a & 2) != 0) {
            if (cVarR != null) {
                jM = cVarR.j();
                jE = cVarR.e();
            } else if (gVarS != null) {
                jM = gVarS.j();
                jE = gVarS.e();
            } else {
                jM = m(this.f10821l);
                jE = -1;
            }
            gVarS = new b(jM, jVar.p(), jE);
        } else if (cVarR != null) {
            gVarS = cVarR;
        } else if (gVarS == null) {
            gVarS = null;
        }
        return (gVarS == null || !(gVarS.f() || (this.f10810a & 1) == 0)) ? l(jVar) : gVarS;
    }

    private long j(long j6) {
        return this.f10822m + ((j6 * 1000000) / ((long) this.f10813d.f3475d));
    }

    private g l(j jVar) {
        jVar.n(this.f10812c.c(), 0, 4);
        this.f10812c.M(0);
        this.f10813d.a(this.f10812c.k());
        return new a(jVar.a(), jVar.p(), this.f10813d);
    }

    private static long m(n1.a aVar) {
        if (aVar == null) {
            return -9223372036854775807L;
        }
        int iH = aVar.h();
        for (int i6 = 0; i6 < iH; i6++) {
            a.b bVarG = aVar.g(i6);
            if (bVarG instanceof m) {
                m mVar = (m) bVarG;
                if (mVar.f13419a.equals("TLEN")) {
                    return p.a(Long.parseLong(mVar.f13431c));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int n(y yVar, int i6) {
        if (yVar.e() >= i6 + 4) {
            yVar.M(i6);
            int iK = yVar.k();
            if (iK == 1483304551 || iK == 1231971951) {
                return iK;
            }
        }
        if (yVar.e() < 40) {
            return 0;
        }
        yVar.M(36);
        return yVar.k() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean o(int i6, long j6) {
        return ((long) (i6 & (-128000))) == (j6 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] p() {
        return new c1.i[]{new f()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q(int i6, int i7, int i8, int i9, int i10) {
        return (i7 == 67 && i8 == 79 && i9 == 77 && (i10 == 77 || i6 == 2)) || (i7 == 77 && i8 == 76 && i9 == 76 && (i10 == 84 || i6 == 2));
    }

    private static c r(n1.a aVar, long j6) {
        if (aVar == null) {
            return null;
        }
        int iH = aVar.h();
        for (int i6 = 0; i6 < iH; i6++) {
            a.b bVarG = aVar.g(i6);
            if (bVarG instanceof s1.k) {
                return c.a(j6, (s1.k) bVarG, m(aVar));
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private g s(j jVar) {
        int i6;
        y yVar = new y(this.f10813d.f3474c);
        jVar.n(yVar.c(), 0, this.f10813d.f3474c);
        c1.a aVar = this.f10813d;
        int i7 = aVar.f3472a & 1;
        int i8 = aVar.f3476e;
        if (i7 != 0) {
            i6 = i8 != 1 ? 36 : 21;
        } else if (i8 == 1) {
            i6 = 13;
        }
        int iN = n(yVar, i6);
        if (iN != 1483304551 && iN != 1231971951) {
            if (iN != 1447187017) {
                jVar.g();
                return null;
            }
            h hVarA = h.a(jVar.a(), jVar.p(), this.f10813d, yVar);
            jVar.h(this.f10813d.f3474c);
            return hVarA;
        }
        i iVarA = i.a(jVar.a(), jVar.p(), this.f10813d, yVar);
        if (iVarA != null && !this.f10814e.a()) {
            jVar.g();
            jVar.o(i6 + 141);
            jVar.n(this.f10812c.c(), 0, 3);
            this.f10812c.M(0);
            this.f10814e.d(this.f10812c.D());
        }
        jVar.h(this.f10813d.f3474c);
        return (iVarA == null || iVarA.f() || iN != 1231971951) ? iVarA : l(jVar);
    }

    private boolean t(j jVar) {
        g gVar = this.f10826q;
        if (gVar != null) {
            long jE = gVar.e();
            if (jE != -1 && jVar.m() > jE - 4) {
                return true;
            }
        }
        try {
            return !jVar.l(this.f10812c.c(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int u(j jVar) throws f1 {
        if (this.f10820k == 0) {
            try {
                w(jVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f10826q == null) {
            g gVarI = i(jVar);
            this.f10826q = gVarI;
            this.f10817h.r(gVarI);
            this.f10819j.e(new s0.b().e0(this.f10813d.f3473b).W(_BufferKt.SEGMENTING_THRESHOLD).H(this.f10813d.f3476e).f0(this.f10813d.f3475d).M(this.f10814e.f3368a).N(this.f10814e.f3369b).X((this.f10810a & 4) != 0 ? null : this.f10821l).E());
            this.f10824o = jVar.p();
        } else if (this.f10824o != 0) {
            long jP = jVar.p();
            long j6 = this.f10824o;
            if (jP < j6) {
                jVar.h((int) (j6 - jP));
            }
        }
        return v(jVar);
    }

    private int v(j jVar) {
        if (this.f10825p == 0) {
            jVar.g();
            if (t(jVar)) {
                return -1;
            }
            this.f10812c.M(0);
            int iK = this.f10812c.k();
            if (!o(iK, this.f10820k) || c1.j(iK) == -1) {
                jVar.h(1);
                this.f10820k = 0;
                return 0;
            }
            this.f10813d.a(iK);
            if (this.f10822m == -9223372036854775807L) {
                this.f10822m = this.f10826q.b(jVar.p());
                if (this.f10811b != -9223372036854775807L) {
                    this.f10822m += this.f10811b - this.f10826q.b(0L);
                }
            }
            c1.a aVar = this.f10813d;
            this.f10825p = aVar.f3474c;
            g gVar = this.f10826q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.c(j(this.f10823n + ((long) aVar.f3478g)), jVar.p() + ((long) this.f10813d.f3474c));
                if (this.f10828s && bVar.a(this.f10829t)) {
                    this.f10828s = false;
                    this.f10819j = this.f10818i;
                }
            }
        }
        int iB = this.f10819j.b(jVar, this.f10825p, true);
        if (iB == -1) {
            return -1;
        }
        int i6 = this.f10825p - iB;
        this.f10825p = i6;
        if (i6 > 0) {
            return 0;
        }
        this.f10819j.d(j(this.f10823n), 1, this.f10813d.f3474c, 0, null);
        this.f10823n += (long) this.f10813d.f3478g;
        this.f10825p = 0;
        return 0;
    }

    private boolean w(j jVar, boolean z5) throws f1, EOFException {
        int i6;
        int iM;
        int iJ;
        int i7 = z5 ? 32768 : 131072;
        jVar.g();
        if (jVar.p() == 0) {
            n1.a aVarA = this.f10815f.a(jVar, (this.f10810a & 4) == 0 ? null : f10809v);
            this.f10821l = aVarA;
            if (aVarA != null) {
                this.f10814e.c(aVarA);
            }
            iM = (int) jVar.m();
            if (!z5) {
                jVar.h(iM);
            }
            i6 = 0;
        } else {
            i6 = 0;
            iM = 0;
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (!t(jVar)) {
                this.f10812c.M(0);
                int iK = this.f10812c.k();
                if ((i6 == 0 || o(iK, i6)) && (iJ = c1.j(iK)) != -1) {
                    i8++;
                    if (i8 != 1) {
                        if (i8 == 4) {
                            break;
                        }
                    } else {
                        this.f10813d.a(iK);
                        i6 = iK;
                    }
                    jVar.o(iJ - 4);
                } else {
                    int i10 = i9 + 1;
                    if (i9 == i7) {
                        if (z5) {
                            return false;
                        }
                        throw new f1("Searched too many bytes.");
                    }
                    if (z5) {
                        jVar.g();
                        jVar.o(iM + i10);
                    } else {
                        jVar.h(1);
                    }
                    i9 = i10;
                    i6 = 0;
                    i8 = 0;
                }
            } else if (i8 <= 0) {
                throw new EOFException();
            }
        }
        if (z5) {
            jVar.h(iM + i9);
        } else {
            jVar.g();
        }
        this.f10820k = i6;
        return true;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        this.f10817h = kVar;
        a0 a0VarE = kVar.e(0, 1);
        this.f10818i = a0VarE;
        this.f10819j = a0VarE;
        this.f10817h.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.f10820k = 0;
        this.f10822m = -9223372036854775807L;
        this.f10823n = 0L;
        this.f10825p = 0;
        this.f10829t = j7;
        g gVar = this.f10826q;
        if (!(gVar instanceof b) || ((b) gVar).a(j7)) {
            return;
        }
        this.f10828s = true;
        this.f10819j = this.f10816g;
    }

    @Override // c1.i
    public int g(j jVar, w wVar) throws f1 {
        f();
        int iU = u(jVar);
        if (iU == -1 && (this.f10826q instanceof b)) {
            long j6 = j(this.f10823n);
            if (this.f10826q.j() != j6) {
                ((b) this.f10826q).d(j6);
                this.f10817h.r(this.f10826q);
            }
        }
        return iU;
    }

    @Override // c1.i
    public boolean h(j jVar) {
        return w(jVar, true);
    }

    public void k() {
        this.f10827r = true;
    }

    public f(int i6) {
        this(i6, -9223372036854775807L);
    }

    public f(int i6, long j6) {
        this.f10810a = i6;
        this.f10811b = j6;
        this.f10812c = new y(10);
        this.f10813d = new c1.a();
        this.f10814e = new t();
        this.f10822m = -9223372036854775807L;
        this.f10815f = new u();
        c1.h hVar = new c1.h();
        this.f10816g = hVar;
        this.f10819j = hVar;
    }
}
