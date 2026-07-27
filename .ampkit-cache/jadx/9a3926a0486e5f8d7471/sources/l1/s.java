package l1;

import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import java.util.Collections;
import l1.i0;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f11923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.x f11925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1.a0 f11926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s0 f11928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f11939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11940r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f11941s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11942t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f11943u;

    public s(String str) {
        this.f11923a = str;
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(Segment.SHARE_MINIMUM);
        this.f11924b = yVar;
        this.f11925c = new com.google.android.exoplayer2.util.x(yVar.c());
    }

    private static long b(com.google.android.exoplayer2.util.x xVar) {
        return xVar.h((xVar.h(2) + 1) * 8);
    }

    private void g(com.google.android.exoplayer2.util.x xVar) throws f1 {
        if (!xVar.g()) {
            this.f11934l = true;
            l(xVar);
        } else if (!this.f11934l) {
            return;
        }
        if (this.f11935m != 0) {
            throw new f1();
        }
        if (this.f11936n != 0) {
            throw new f1();
        }
        k(xVar, j(xVar));
        if (this.f11938p) {
            xVar.r((int) this.f11939q);
        }
    }

    private int h(com.google.android.exoplayer2.util.x xVar) throws f1 {
        int iB = xVar.b();
        a.b bVarF = com.google.android.exoplayer2.audio.a.f(xVar, true);
        this.f11943u = bVarF.f3444c;
        this.f11940r = bVarF.f3442a;
        this.f11942t = bVarF.f3443b;
        return iB - xVar.b();
    }

    private void i(com.google.android.exoplayer2.util.x xVar) {
        int i6;
        int iH = xVar.h(3);
        this.f11937o = iH;
        if (iH == 0) {
            i6 = 8;
        } else {
            if (iH != 1) {
                if (iH == 3 || iH == 4 || iH == 5) {
                    xVar.r(6);
                    return;
                } else {
                    if (iH != 6 && iH != 7) {
                        throw new IllegalStateException();
                    }
                    xVar.r(1);
                    return;
                }
            }
            i6 = 9;
        }
        xVar.r(i6);
    }

    private int j(com.google.android.exoplayer2.util.x xVar) throws f1 {
        int iH;
        if (this.f11937o != 0) {
            throw new f1();
        }
        int i6 = 0;
        do {
            iH = xVar.h(8);
            i6 += iH;
        } while (iH == 255);
        return i6;
    }

    private void k(com.google.android.exoplayer2.util.x xVar, int i6) {
        int iE = xVar.e();
        if ((iE & 7) == 0) {
            this.f11924b.M(iE >> 3);
        } else {
            xVar.i(this.f11924b.c(), 0, i6 * 8);
            this.f11924b.M(0);
        }
        this.f11926d.a(this.f11924b, i6);
        this.f11926d.d(this.f11933k, 1, i6, 0, null);
        this.f11933k += this.f11941s;
    }

    private void l(com.google.android.exoplayer2.util.x xVar) throws f1 {
        boolean zG;
        int iH = xVar.h(1);
        int iH2 = iH == 1 ? xVar.h(1) : 0;
        this.f11935m = iH2;
        if (iH2 != 0) {
            throw new f1();
        }
        if (iH == 1) {
            b(xVar);
        }
        if (!xVar.g()) {
            throw new f1();
        }
        this.f11936n = xVar.h(6);
        int iH3 = xVar.h(4);
        int iH4 = xVar.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw new f1();
        }
        if (iH == 0) {
            int iE = xVar.e();
            int iH5 = h(xVar);
            xVar.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            xVar.i(bArr, 0, iH5);
            s0 s0VarE = new s0.b().S(this.f11927e).e0("audio/mp4a-latm").I(this.f11943u).H(this.f11942t).f0(this.f11940r).T(Collections.singletonList(bArr)).V(this.f11923a).E();
            if (!s0VarE.equals(this.f11928f)) {
                this.f11928f = s0VarE;
                this.f11941s = 1024000000 / ((long) s0VarE.B);
                this.f11926d.e(s0VarE);
            }
        } else {
            xVar.r(((int) b(xVar)) - h(xVar));
        }
        i(xVar);
        boolean zG2 = xVar.g();
        this.f11938p = zG2;
        this.f11939q = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f11939q = b(xVar);
            } else {
                do {
                    zG = xVar.g();
                    this.f11939q = (this.f11939q << 8) + ((long) xVar.h(8));
                } while (zG);
            }
        }
        if (xVar.g()) {
            xVar.r(8);
        }
    }

    private void m(int i6) {
        this.f11924b.I(i6);
        this.f11925c.n(this.f11924b.c());
    }

    @Override // l1.m
    public void a() {
        this.f11929g = 0;
        this.f11934l = false;
    }

    @Override // l1.m
    public void c(com.google.android.exoplayer2.util.y yVar) throws f1 {
        com.google.android.exoplayer2.util.a.i(this.f11926d);
        while (yVar.a() > 0) {
            int i6 = this.f11929g;
            if (i6 != 0) {
                if (i6 == 1) {
                    int iA = yVar.A();
                    if ((iA & 224) == 224) {
                        this.f11932j = iA;
                        this.f11929g = 2;
                    } else if (iA != 86) {
                        this.f11929g = 0;
                    }
                } else if (i6 == 2) {
                    int iA2 = ((this.f11932j & (-225)) << 8) | yVar.A();
                    this.f11931i = iA2;
                    if (iA2 > this.f11924b.c().length) {
                        m(this.f11931i);
                    }
                    this.f11930h = 0;
                    this.f11929g = 3;
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(yVar.a(), this.f11931i - this.f11930h);
                    yVar.i(this.f11925c.f4816a, this.f11930h, iMin);
                    int i7 = this.f11930h + iMin;
                    this.f11930h = i7;
                    if (i7 == this.f11931i) {
                        this.f11925c.p(0);
                        g(this.f11925c);
                        this.f11929g = 0;
                    }
                }
            } else if (yVar.A() == 86) {
                this.f11929g = 1;
            }
        }
    }

    @Override // l1.m
    public void d() {
    }

    @Override // l1.m
    public void e(long j6, int i6) {
        this.f11933k = j6;
    }

    @Override // l1.m
    public void f(c1.k kVar, i0.d dVar) {
        dVar.a();
        this.f11926d = kVar.e(dVar.c(), 1);
        this.f11927e = dVar.b();
    }
}
