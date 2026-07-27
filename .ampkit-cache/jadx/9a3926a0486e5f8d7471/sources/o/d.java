package o;

import java.util.Arrays;
import java.util.HashMap;
import o.i;
import p.d;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f12490q = 1000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f12491r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f12492s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static long f12493t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f12496c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    o.b[] f12499f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final c f12506m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f12509p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12494a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f12495b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12497d = 32;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12498e = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12500g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12501h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean[] f12502i = new boolean[32];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12503j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12504k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12505l = 32;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i[] f12507n = new i[f12490q];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12508o = 0;

    interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    class b extends o.b {
        public b(c cVar) {
            this.f12484e = new j(this, cVar);
        }
    }

    public d() {
        this.f12499f = null;
        this.f12499f = new o.b[32];
        C();
        c cVar = new c();
        this.f12506m = cVar;
        this.f12496c = new h(cVar);
        this.f12509p = f12491r ? new b(cVar) : new o.b(cVar);
    }

    private final int B(a aVar, boolean z5) {
        for (int i6 = 0; i6 < this.f12503j; i6++) {
            this.f12502i[i6] = false;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            if (i7 >= this.f12503j * 2) {
                return i7;
            }
            if (aVar.getKey() != null) {
                this.f12502i[aVar.getKey().f12526c] = true;
            }
            i iVarB = aVar.b(this, this.f12502i);
            if (iVarB != null) {
                boolean[] zArr = this.f12502i;
                int i8 = iVarB.f12526c;
                if (zArr[i8]) {
                    return i7;
                }
                zArr[i8] = true;
            }
            if (iVarB != null) {
                float f6 = Float.MAX_VALUE;
                int i9 = -1;
                for (int i10 = 0; i10 < this.f12504k; i10++) {
                    o.b bVar = this.f12499f[i10];
                    if (bVar.f12480a.f12533j != i.a.UNRESTRICTED && !bVar.f12485f && bVar.t(iVarB)) {
                        float fG = bVar.f12484e.g(iVarB);
                        if (fG < 0.0f) {
                            float f7 = (-bVar.f12481b) / fG;
                            if (f7 < f6) {
                                i9 = i10;
                                f6 = f7;
                            }
                        }
                    }
                }
                if (i9 > -1) {
                    o.b bVar2 = this.f12499f[i9];
                    bVar2.f12480a.f12527d = -1;
                    bVar2.y(iVarB);
                    i iVar = bVar2.f12480a;
                    iVar.f12527d = i9;
                    iVar.g(bVar2);
                }
            } else {
                z6 = true;
            }
        }
        return i7;
    }

    private void C() {
        int i6 = 0;
        if (f12491r) {
            while (true) {
                o.b[] bVarArr = this.f12499f;
                if (i6 >= bVarArr.length) {
                    return;
                }
                o.b bVar = bVarArr[i6];
                if (bVar != null) {
                    this.f12506m.f12486a.a(bVar);
                }
                this.f12499f[i6] = null;
                i6++;
            }
        } else {
            while (true) {
                o.b[] bVarArr2 = this.f12499f;
                if (i6 >= bVarArr2.length) {
                    return;
                }
                o.b bVar2 = bVarArr2[i6];
                if (bVar2 != null) {
                    this.f12506m.f12487b.a(bVar2);
                }
                this.f12499f[i6] = null;
                i6++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f12506m.f12488c.b();
        if (iVar == null) {
            iVar = new i(aVar, str);
        } else {
            iVar.d();
        }
        iVar.f(aVar, str);
        int i6 = this.f12508o;
        int i7 = f12490q;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f12490q = i8;
            this.f12507n = (i[]) Arrays.copyOf(this.f12507n, i8);
        }
        i[] iVarArr = this.f12507n;
        int i9 = this.f12508o;
        this.f12508o = i9 + 1;
        iVarArr[i9] = iVar;
        return iVar;
    }

    private final void l(o.b bVar) {
        o.b bVar2;
        f fVar;
        if (f12491r) {
            bVar2 = this.f12499f[this.f12504k];
            if (bVar2 != null) {
                fVar = this.f12506m.f12486a;
                fVar.a(bVar2);
            }
        } else {
            bVar2 = this.f12499f[this.f12504k];
            if (bVar2 != null) {
                fVar = this.f12506m.f12487b;
                fVar.a(bVar2);
            }
        }
        o.b[] bVarArr = this.f12499f;
        int i6 = this.f12504k;
        bVarArr[i6] = bVar;
        i iVar = bVar.f12480a;
        iVar.f12527d = i6;
        this.f12504k = i6 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i6 = 0; i6 < this.f12504k; i6++) {
            o.b bVar = this.f12499f[i6];
            bVar.f12480a.f12529f = bVar.f12481b;
        }
    }

    public static o.b s(d dVar, i iVar, i iVar2, float f6) {
        return dVar.r().j(iVar, iVar2, f6);
    }

    private int u(a aVar) {
        float f6;
        boolean z5;
        int i6 = 0;
        while (true) {
            f6 = 0.0f;
            if (i6 >= this.f12504k) {
                z5 = false;
                break;
            }
            o.b bVar = this.f12499f[i6];
            if (bVar.f12480a.f12533j != i.a.UNRESTRICTED && bVar.f12481b < 0.0f) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (!z5) {
            return 0;
        }
        boolean z6 = false;
        int i7 = 0;
        while (!z6) {
            i7++;
            float f7 = Float.MAX_VALUE;
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            int i11 = 0;
            while (i8 < this.f12504k) {
                o.b bVar2 = this.f12499f[i8];
                if (bVar2.f12480a.f12533j != i.a.UNRESTRICTED && !bVar2.f12485f && bVar2.f12481b < f6) {
                    int i12 = 1;
                    while (i12 < this.f12503j) {
                        i iVar = this.f12506m.f12489d[i12];
                        float fG = bVar2.f12484e.g(iVar);
                        if (fG > f6) {
                            for (int i13 = 0; i13 < 9; i13++) {
                                float f8 = iVar.f12531h[i13] / fG;
                                if ((f8 < f7 && i13 == i11) || i13 > i11) {
                                    i11 = i13;
                                    f7 = f8;
                                    i9 = i8;
                                    i10 = i12;
                                }
                            }
                        }
                        i12++;
                        f6 = 0.0f;
                    }
                }
                i8++;
                f6 = 0.0f;
            }
            if (i9 != -1) {
                o.b bVar3 = this.f12499f[i9];
                bVar3.f12480a.f12527d = -1;
                bVar3.y(this.f12506m.f12489d[i10]);
                i iVar2 = bVar3.f12480a;
                iVar2.f12527d = i9;
                iVar2.g(bVar3);
            } else {
                z6 = true;
            }
            if (i7 > this.f12503j / 2) {
                z6 = true;
            }
            f6 = 0.0f;
        }
        return i7;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i6 = this.f12497d * 2;
        this.f12497d = i6;
        this.f12499f = (o.b[]) Arrays.copyOf(this.f12499f, i6);
        c cVar = this.f12506m;
        cVar.f12489d = (i[]) Arrays.copyOf(cVar.f12489d, this.f12497d);
        int i7 = this.f12497d;
        this.f12502i = new boolean[i7];
        this.f12498e = i7;
        this.f12505l = i7;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i6 = 0;
        while (true) {
            cVar = this.f12506m;
            i[] iVarArr = cVar.f12489d;
            if (i6 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i6];
            if (iVar != null) {
                iVar.d();
            }
            i6++;
        }
        cVar.f12488c.c(this.f12507n, this.f12508o);
        this.f12508o = 0;
        Arrays.fill(this.f12506m.f12489d, (Object) null);
        HashMap map = this.f12495b;
        if (map != null) {
            map.clear();
        }
        this.f12494a = 0;
        this.f12496c.clear();
        this.f12503j = 1;
        for (int i7 = 0; i7 < this.f12504k; i7++) {
            this.f12499f[i7].f12482c = false;
        }
        C();
        this.f12504k = 0;
        this.f12509p = f12491r ? new b(this.f12506m) : new o.b(this.f12506m);
    }

    public void b(p.e eVar, p.e eVar2, float f6, int i6) {
        d.b bVar = d.b.LEFT;
        i iVarQ = q(eVar.k(bVar));
        d.b bVar2 = d.b.TOP;
        i iVarQ2 = q(eVar.k(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i iVarQ3 = q(eVar.k(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i iVarQ4 = q(eVar.k(bVar4));
        i iVarQ5 = q(eVar2.k(bVar));
        i iVarQ6 = q(eVar2.k(bVar2));
        i iVarQ7 = q(eVar2.k(bVar3));
        i iVarQ8 = q(eVar2.k(bVar4));
        o.b bVarR = r();
        double d6 = f6;
        double d7 = i6;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d6) * d7));
        d(bVarR);
        o.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d6) * d7));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i6, float f6, i iVar3, i iVar4, int i7, int i8) {
        o.b bVarR = r();
        bVarR.h(iVar, iVar2, i6, f6, iVar3, iVar4, i7);
        if (i8 != 8) {
            bVarR.d(this, i8);
        }
        d(bVarR);
    }

    public void d(o.b bVar) {
        i iVarW;
        if (bVar == null) {
            return;
        }
        boolean z5 = true;
        if (this.f12504k + 1 >= this.f12505l || this.f12503j + 1 >= this.f12498e) {
            y();
        }
        boolean z6 = false;
        if (!bVar.f12485f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f12480a = iVarP;
                l(bVar);
                this.f12509p.c(bVar);
                B(this.f12509p, true);
                if (iVarP.f12527d == -1) {
                    if (bVar.f12480a == iVarP && (iVarW = bVar.w(iVarP)) != null) {
                        bVar.y(iVarW);
                    }
                    if (!bVar.f12485f) {
                        bVar.f12480a.g(bVar);
                    }
                    this.f12504k--;
                }
            } else {
                z5 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z6 = z5;
            }
        }
        if (z6) {
            return;
        }
        l(bVar);
    }

    public o.b e(i iVar, i iVar2, int i6, int i7) {
        if (i7 == 8 && iVar2.f12530g && iVar.f12527d == -1) {
            iVar.e(this, iVar2.f12529f + i6);
            return null;
        }
        o.b bVarR = r();
        bVarR.n(iVar, iVar2, i6);
        if (i7 != 8) {
            bVarR.d(this, i7);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i6) {
        o.b bVarR;
        int i7 = iVar.f12527d;
        if (i7 == -1) {
            iVar.e(this, i6);
            return;
        }
        if (i7 != -1) {
            o.b bVar = this.f12499f[i7];
            if (!bVar.f12485f) {
                if (bVar.f12484e.d() == 0) {
                    bVar.f12485f = true;
                } else {
                    bVarR = r();
                    bVarR.m(iVar, i6);
                }
            }
            bVar.f12481b = i6;
            return;
        }
        bVarR = r();
        bVarR.i(iVar, i6);
        d(bVarR);
    }

    public void g(i iVar, i iVar2, int i6, boolean z5) {
        o.b bVarR = r();
        i iVarT = t();
        iVarT.f12528e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i6, int i7) {
        o.b bVarR = r();
        i iVarT = t();
        iVarT.f12528e = 0;
        bVarR.o(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f12484e.g(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i6, boolean z5) {
        o.b bVarR = r();
        i iVarT = t();
        iVarT.f12528e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i6, int i7) {
        o.b bVarR = r();
        i iVarT = t();
        iVarT.f12528e = 0;
        bVarR.p(iVar, iVar2, iVarT, i6);
        if (i7 != 8) {
            m(bVarR, (int) (bVarR.f12484e.g(iVarT) * (-1.0f)), i7);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f6, int i6) {
        o.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f6);
        if (i6 != 8) {
            bVarR.d(this, i6);
        }
        d(bVarR);
    }

    void m(o.b bVar, int i6, int i7) {
        bVar.e(o(i7, null), i6);
    }

    public i o(int i6, String str) {
        if (this.f12503j + 1 >= this.f12498e) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i7 = this.f12494a + 1;
        this.f12494a = i7;
        this.f12503j++;
        iVarA.f12526c = i7;
        iVarA.f12528e = i6;
        this.f12506m.f12489d[i7] = iVarA;
        this.f12496c.a(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f12503j + 1 >= this.f12498e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f12494a + 1;
        this.f12494a = i6;
        this.f12503j++;
        iVarA.f12526c = i6;
        this.f12506m.f12489d[i6] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarE = null;
        if (obj == null) {
            return null;
        }
        if (this.f12503j + 1 >= this.f12498e) {
            y();
        }
        if (obj instanceof p.d) {
            p.d dVar = (p.d) obj;
            iVarE = dVar.e();
            if (iVarE == null) {
                dVar.l(this.f12506m);
                iVarE = dVar.e();
            }
            int i6 = iVarE.f12526c;
            if (i6 == -1 || i6 > this.f12494a || this.f12506m.f12489d[i6] == null) {
                if (i6 != -1) {
                    iVarE.d();
                }
                int i7 = this.f12494a + 1;
                this.f12494a = i7;
                this.f12503j++;
                iVarE.f12526c = i7;
                iVarE.f12533j = i.a.UNRESTRICTED;
                this.f12506m.f12489d[i7] = iVarE;
            }
        }
        return iVarE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038 A[PHI: r0
      0x0038: PHI (r0v6 o.b) = (r0v4 o.b), (r0v11 o.b) binds: [B:8:0x0029, B:5:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o.b r() {
        o.b bVar;
        if (f12491r) {
            bVar = (o.b) this.f12506m.f12486a.b();
            if (bVar == null) {
                bVar = new b(this.f12506m);
                f12493t++;
            } else {
                bVar.z();
            }
        } else {
            bVar = (o.b) this.f12506m.f12487b.b();
            if (bVar == null) {
                bVar = new o.b(this.f12506m);
                f12492s++;
            }
        }
        i.b();
        return bVar;
    }

    public i t() {
        if (this.f12503j + 1 >= this.f12498e) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i6 = this.f12494a + 1;
        this.f12494a = i6;
        this.f12503j++;
        iVarA.f12526c = i6;
        this.f12506m.f12489d[i6] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f12506m;
    }

    public int x(Object obj) {
        i iVarE = ((p.d) obj).e();
        if (iVarE != null) {
            return (int) (iVarE.f12529f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f12500g || this.f12501h) {
            boolean z5 = false;
            int i6 = 0;
            while (true) {
                if (i6 >= this.f12504k) {
                    z5 = true;
                    break;
                } else if (!this.f12499f[i6].f12485f) {
                    break;
                } else {
                    i6++;
                }
            }
            if (z5) {
                n();
                return;
            }
        }
        A(this.f12496c);
    }
}
