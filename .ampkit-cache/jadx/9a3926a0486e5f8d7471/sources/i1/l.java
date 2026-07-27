package i1;

import android.net.Uri;
import c1.a0;
import c1.t;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import i1.a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l implements c1.i, x {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c1.o f11162v = new c1.o() { // from class: i1.j
        @Override // c1.o
        public final c1.i[] a() {
            return l.r();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return c1.n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f11164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f11165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f11166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f11167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f11168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y f11173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c1.k f11178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a[] f11179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long[][] f11180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11181s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f11182t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11183u;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f11184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f11185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a0 f11186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11187d;

        public a(o oVar, r rVar, a0 a0Var) {
            this.f11184a = oVar;
            this.f11185b = rVar;
            this.f11186c = a0Var;
        }
    }

    public l() {
        this(0);
    }

    private static boolean A(int i6) {
        return i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1701082227 || i6 == 1835365473;
    }

    private static boolean B(int i6) {
        return i6 == 1835296868 || i6 == 1836476516 || i6 == 1751411826 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1937011571 || i6 == 1668576371 || i6 == 1701606260 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1953196132 || i6 == 1718909296 || i6 == 1969517665 || i6 == 1801812339 || i6 == 1768715124;
    }

    private void C(long j6) {
        for (a aVar : this.f11179q) {
            r rVar = aVar.f11185b;
            int iA = rVar.a(j6);
            if (iA == -1) {
                iA = rVar.b(j6);
            }
            aVar.f11187d = iA;
        }
    }

    private static long[][] m(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i6 = 0; i6 < aVarArr.length; i6++) {
            jArr[i6] = new long[aVarArr[i6].f11185b.f11228b];
            jArr2[i6] = aVarArr[i6].f11185b.f11232f[0];
        }
        long j6 = 0;
        int i7 = 0;
        while (i7 < aVarArr.length) {
            long j7 = Long.MAX_VALUE;
            int i8 = -1;
            for (int i9 = 0; i9 < aVarArr.length; i9++) {
                if (!zArr[i9]) {
                    long j8 = jArr2[i9];
                    if (j8 <= j7) {
                        i8 = i9;
                        j7 = j8;
                    }
                }
            }
            int i10 = iArr[i8];
            long[] jArr3 = jArr[i8];
            jArr3[i10] = j6;
            r rVar = aVarArr[i8].f11185b;
            j6 += (long) rVar.f11230d[i10];
            int i11 = i10 + 1;
            iArr[i8] = i11;
            if (i11 < jArr3.length) {
                jArr2[i8] = rVar.f11232f[i11];
            } else {
                zArr[i8] = true;
                i7++;
            }
        }
        return jArr;
    }

    private void n() {
        this.f11169g = 0;
        this.f11172j = 0;
    }

    private static int o(r rVar, long j6) {
        int iA = rVar.a(j6);
        return iA == -1 ? rVar.b(j6) : iA;
    }

    private int p(long j6) {
        int i6 = -1;
        int i7 = -1;
        long j7 = Long.MAX_VALUE;
        boolean z5 = true;
        long j8 = Long.MAX_VALUE;
        boolean z6 = true;
        long j9 = Long.MAX_VALUE;
        for (int i8 = 0; i8 < ((a[]) s0.j(this.f11179q)).length; i8++) {
            a aVar = this.f11179q[i8];
            int i9 = aVar.f11187d;
            r rVar = aVar.f11185b;
            if (i9 != rVar.f11228b) {
                long j10 = rVar.f11229c[i9];
                long j11 = ((long[][]) s0.j(this.f11180r))[i8][i9];
                long j12 = j10 - j6;
                boolean z7 = j12 < 0 || j12 >= 262144;
                if ((!z7 && z6) || (z7 == z6 && j12 < j9)) {
                    z6 = z7;
                    j9 = j12;
                    i7 = i8;
                    j8 = j11;
                }
                if (j11 < j7) {
                    z5 = z7;
                    i6 = i8;
                    j7 = j11;
                }
            }
        }
        return (j7 == Long.MAX_VALUE || !z5 || j8 < j7 + 10485760) ? i7 : i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o q(o oVar) {
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] r() {
        return new c1.i[]{new l()};
    }

    private static long s(r rVar, long j6, long j7) {
        int iO = o(rVar, j6);
        return iO == -1 ? j7 : Math.min(rVar.f11229c[iO], j7);
    }

    private void t(c1.j jVar) {
        this.f11166d.I(8);
        jVar.n(this.f11166d.c(), 0, 8);
        this.f11166d.N(4);
        if (this.f11166d.k() == 1751411826) {
            jVar.g();
        } else {
            jVar.h(4);
        }
    }

    private void u(long j6) {
        while (!this.f11168f.isEmpty() && ((a.C0177a) this.f11168f.peek()).f11077b == j6) {
            a.C0177a c0177a = (a.C0177a) this.f11168f.pop();
            if (c0177a.f11076a == 1836019574) {
                w(c0177a);
                this.f11168f.clear();
                this.f11169g = 2;
            } else if (!this.f11168f.isEmpty()) {
                ((a.C0177a) this.f11168f.peek()).d(c0177a);
            }
        }
        if (this.f11169g != 2) {
            n();
        }
    }

    private static boolean v(y yVar) {
        yVar.M(8);
        if (yVar.k() == 1903435808) {
            return true;
        }
        yVar.N(4);
        while (yVar.a() > 0) {
            if (yVar.k() == 1903435808) {
                return true;
            }
        }
        return false;
    }

    private void w(a.C0177a c0177a) {
        n1.a aVar;
        List list;
        int i6;
        l lVar = this;
        ArrayList arrayList = new ArrayList();
        t tVar = new t();
        a.b bVarG = c0177a.g(1969517665);
        if (bVarG != null) {
            n1.a aVarY = b.y(bVarG, lVar.f11183u);
            if (aVarY != null) {
                tVar.c(aVarY);
            }
            aVar = aVarY;
        } else {
            aVar = null;
        }
        a.C0177a c0177aF = c0177a.f(1835365473);
        n1.a aVarL = c0177aF != null ? b.l(c0177aF) : null;
        List listX = b.x(c0177a, tVar, -9223372036854775807L, null, (lVar.f11163a & 1) != 0, lVar.f11183u, new com.google.common.base.e() { // from class: i1.k
            @Override // com.google.common.base.e
            public final Object apply(Object obj) {
                return l.q((o) obj);
            }
        });
        c1.k kVar = (c1.k) com.google.android.exoplayer2.util.a.e(lVar.f11178p);
        int size = listX.size();
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        int i7 = 0;
        int size2 = -1;
        while (i7 < size) {
            r rVar = (r) listX.get(i7);
            if (rVar.f11228b == 0) {
                list = listX;
                i6 = size;
            } else {
                o oVar = rVar.f11227a;
                list = listX;
                long j8 = oVar.f11196e;
                if (j8 == j6) {
                    j8 = rVar.f11234h;
                }
                long jMax = Math.max(j7, j8);
                a aVar2 = new a(oVar, rVar, kVar.e(i7, oVar.f11193b));
                int i8 = rVar.f11231e + 30;
                i6 = size;
                s0.b bVarE = oVar.f11197f.e();
                bVarE.W(i8);
                if (oVar.f11193b == 2 && j8 > 0) {
                    int i9 = rVar.f11228b;
                    if (i9 > 1) {
                        bVarE.P(i9 / (j8 / 1000000.0f));
                    }
                }
                i.k(oVar.f11193b, aVar, aVarL, tVar, bVarE);
                aVar2.f11186c.e(bVarE.E());
                if (oVar.f11193b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                arrayList.add(aVar2);
                j7 = jMax;
            }
            i7++;
            listX = list;
            size = i6;
            j6 = -9223372036854775807L;
            lVar = this;
        }
        l lVar2 = lVar;
        lVar2.f11181s = size2;
        lVar2.f11182t = j7;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        lVar2.f11179q = aVarArr;
        lVar2.f11180r = m(aVarArr);
        kVar.g();
        kVar.r(lVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean x(c1.j jVar) throws f1 {
        long jP;
        a.C0177a c0177a;
        y yVar;
        if (this.f11172j == 0) {
            if (!jVar.d(this.f11167e.c(), 0, 8, true)) {
                return false;
            }
            this.f11172j = 8;
            this.f11167e.M(0);
            this.f11171i = this.f11167e.C();
            this.f11170h = this.f11167e.k();
        }
        long j6 = this.f11171i;
        if (j6 != 1) {
            if (j6 == 0) {
                long jA = jVar.a();
                if (jA == -1 && (c0177a = (a.C0177a) this.f11168f.peek()) != null) {
                    jA = c0177a.f11077b;
                }
                if (jA != -1) {
                    jP = (jA - jVar.p()) + ((long) this.f11172j);
                }
            }
            if (this.f11171i >= this.f11172j) {
                throw new f1("Atom size less than header length (unsupported).");
            }
            if (A(this.f11170h)) {
                long jP2 = jVar.p();
                long j7 = this.f11171i;
                int i6 = this.f11172j;
                long j8 = (jP2 + j7) - ((long) i6);
                if (j7 != i6 && this.f11170h == 1835365473) {
                    t(jVar);
                }
                this.f11168f.push(new a.C0177a(this.f11170h, j8));
                if (this.f11171i == this.f11172j) {
                    u(j8);
                } else {
                    n();
                }
            } else {
                if (B(this.f11170h)) {
                    com.google.android.exoplayer2.util.a.g(this.f11172j == 8);
                    com.google.android.exoplayer2.util.a.g(this.f11171i <= 2147483647L);
                    yVar = new y((int) this.f11171i);
                    System.arraycopy(this.f11167e.c(), 0, yVar.c(), 0, 8);
                } else {
                    yVar = null;
                }
                this.f11173k = yVar;
                this.f11169g = 1;
            }
            return true;
        }
        jVar.readFully(this.f11167e.c(), 8, 8);
        this.f11172j += 8;
        jP = this.f11167e.F();
        this.f11171i = jP;
        if (this.f11171i >= this.f11172j) {
        }
    }

    private boolean y(c1.j jVar, w wVar) {
        boolean z5;
        long j6 = this.f11171i - ((long) this.f11172j);
        long jP = jVar.p() + j6;
        y yVar = this.f11173k;
        if (yVar != null) {
            jVar.readFully(yVar.c(), this.f11172j, (int) j6);
            if (this.f11170h == 1718909296) {
                this.f11183u = v(yVar);
            } else if (!this.f11168f.isEmpty()) {
                ((a.C0177a) this.f11168f.peek()).e(new a.b(this.f11170h, yVar));
            }
        } else {
            if (j6 >= 262144) {
                wVar.f3375a = jVar.p() + j6;
                z5 = true;
                u(jP);
                return (z5 || this.f11169g == 2) ? false : true;
            }
            jVar.h((int) j6);
        }
        z5 = false;
        u(jP);
        if (z5) {
        }
    }

    private int z(c1.j jVar, w wVar) throws f1 {
        long jP = jVar.p();
        if (this.f11174l == -1) {
            int iP = p(jP);
            this.f11174l = iP;
            if (iP == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) com.google.android.exoplayer2.util.s0.j(this.f11179q))[this.f11174l];
        a0 a0Var = aVar.f11186c;
        int i6 = aVar.f11187d;
        r rVar = aVar.f11185b;
        long j6 = rVar.f11229c[i6];
        int i7 = rVar.f11230d[i6];
        long j7 = (j6 - jP) + ((long) this.f11175m);
        if (j7 < 0 || j7 >= 262144) {
            wVar.f3375a = j6;
            return 1;
        }
        if (aVar.f11184a.f11198g == 1) {
            j7 += 8;
            i7 -= 8;
        }
        jVar.h((int) j7);
        o oVar = aVar.f11184a;
        if (oVar.f11201j == 0) {
            if ("audio/ac4".equals(oVar.f11197f.f4184n)) {
                if (this.f11176n == 0) {
                    com.google.android.exoplayer2.audio.c.a(i7, this.f11166d);
                    a0Var.a(this.f11166d, 7);
                    this.f11176n += 7;
                }
                i7 += 7;
            }
            while (true) {
                int i8 = this.f11176n;
                if (i8 >= i7) {
                    break;
                }
                int iB = a0Var.b(jVar, i7 - i8, false);
                this.f11175m += iB;
                this.f11176n += iB;
                this.f11177o -= iB;
            }
        } else {
            byte[] bArrC = this.f11165c.c();
            bArrC[0] = 0;
            bArrC[1] = 0;
            bArrC[2] = 0;
            int i9 = aVar.f11184a.f11201j;
            int i10 = 4 - i9;
            while (this.f11176n < i7) {
                int i11 = this.f11177o;
                if (i11 == 0) {
                    jVar.readFully(bArrC, i10, i9);
                    this.f11175m += i9;
                    this.f11165c.M(0);
                    int iK = this.f11165c.k();
                    if (iK < 0) {
                        throw new f1("Invalid NAL length");
                    }
                    this.f11177o = iK;
                    this.f11164b.M(0);
                    a0Var.a(this.f11164b, 4);
                    this.f11176n += 4;
                    i7 += i10;
                } else {
                    int iB2 = a0Var.b(jVar, i11, false);
                    this.f11175m += iB2;
                    this.f11176n += iB2;
                    this.f11177o -= iB2;
                }
            }
        }
        r rVar2 = aVar.f11185b;
        a0Var.d(rVar2.f11232f[i6], rVar2.f11233g[i6], i7, 0, null);
        aVar.f11187d++;
        this.f11174l = -1;
        this.f11175m = 0;
        this.f11176n = 0;
        this.f11177o = 0;
        return 0;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.f11178p = kVar;
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        this.f11168f.clear();
        this.f11172j = 0;
        this.f11174l = -1;
        this.f11175m = 0;
        this.f11176n = 0;
        this.f11177o = 0;
        if (j6 == 0) {
            n();
        } else if (this.f11179q != null) {
            C(j7);
        }
    }

    @Override // c1.x
    public boolean f() {
        return true;
    }

    @Override // c1.i
    public int g(c1.j jVar, w wVar) {
        while (true) {
            int i6 = this.f11169g;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        return z(jVar, wVar);
                    }
                    throw new IllegalStateException();
                }
                if (y(jVar, wVar)) {
                    return 1;
                }
            } else if (!x(jVar)) {
                return -1;
            }
        }
    }

    @Override // c1.i
    public boolean h(c1.j jVar) {
        return n.d(jVar);
    }

    @Override // c1.x
    public x.a i(long j6) {
        long j7;
        long jS;
        long j8;
        long j9;
        int iB;
        if (((a[]) com.google.android.exoplayer2.util.a.e(this.f11179q)).length == 0) {
            return new x.a(c1.y.f3380c);
        }
        int i6 = this.f11181s;
        if (i6 != -1) {
            r rVar = this.f11179q[i6].f11185b;
            int iO = o(rVar, j6);
            if (iO == -1) {
                return new x.a(c1.y.f3380c);
            }
            long j10 = rVar.f11232f[iO];
            j7 = rVar.f11229c[iO];
            if (j10 >= j6 || iO >= rVar.f11228b - 1 || (iB = rVar.b(j6)) == -1 || iB == iO) {
                j9 = -1;
                j8 = -9223372036854775807L;
            } else {
                j8 = rVar.f11232f[iB];
                j9 = rVar.f11229c[iB];
            }
            jS = j9;
            j6 = j10;
        } else {
            j7 = Long.MAX_VALUE;
            jS = -1;
            j8 = -9223372036854775807L;
        }
        int i7 = 0;
        while (true) {
            a[] aVarArr = this.f11179q;
            if (i7 >= aVarArr.length) {
                break;
            }
            if (i7 != this.f11181s) {
                r rVar2 = aVarArr[i7].f11185b;
                long jS2 = s(rVar2, j6, j7);
                if (j8 != -9223372036854775807L) {
                    jS = s(rVar2, j8, jS);
                }
                j7 = jS2;
            }
            i7++;
        }
        c1.y yVar = new c1.y(j6, j7);
        return j8 == -9223372036854775807L ? new x.a(yVar) : new x.a(yVar, new c1.y(j8, jS));
    }

    @Override // c1.x
    public long j() {
        return this.f11182t;
    }

    public l(int i6) {
        this.f11163a = i6;
        this.f11167e = new y(16);
        this.f11168f = new ArrayDeque();
        this.f11164b = new y(com.google.android.exoplayer2.util.r.f4780a);
        this.f11165c = new y(4);
        this.f11166d = new y();
        this.f11174l = -1;
    }
}
