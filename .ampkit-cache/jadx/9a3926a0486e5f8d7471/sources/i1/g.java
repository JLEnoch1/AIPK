package i1;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import c1.a0;
import c1.t;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.drm.k;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.y;
import i1.a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class g implements c1.i {
    public static final c1.o I = new c1.o() { // from class: i1.f
        @Override // c1.o
        public final c1.i[] a() {
            return g.n();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return c1.n.a(this, uri, map);
        }
    };
    private static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final s0 K = new s0.b().e0("application/x-emsg").E();
    private int A;
    private int B;
    private int C;
    private boolean D;
    private c1.k E;
    private a0[] F;
    private a0[] G;
    private boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f11118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f11119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f11120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f11121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f11122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y f11123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f11124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y f11125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k0 f11126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p1.c f11127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y f11128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayDeque f11129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque f11130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final a0 f11131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f11134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private y f11136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f11137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11138v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f11139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f11140x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f11141y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b f11142z;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f11143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11144b;

        public a(long j6, int i6) {
            this.f11143a = j6;
            this.f11144b = i6;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f11145a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public r f11148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f11149e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11150f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11151g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f11152h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f11153i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f11156l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f11146b = new q();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final y f11147c = new y();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final y f11154j = new y(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final y f11155k = new y();

        public b(a0 a0Var, r rVar, c cVar) {
            this.f11145a = a0Var;
            this.f11148d = rVar;
            this.f11149e = cVar;
            j(rVar, cVar);
        }

        public int c() {
            int i6 = !this.f11156l ? this.f11148d.f11233g[this.f11150f] : this.f11146b.f11219l[this.f11150f] ? 1 : 0;
            return g() != null ? i6 | 1073741824 : i6;
        }

        public long d() {
            return !this.f11156l ? this.f11148d.f11229c[this.f11150f] : this.f11146b.f11214g[this.f11152h];
        }

        public long e() {
            return !this.f11156l ? this.f11148d.f11232f[this.f11150f] : this.f11146b.c(this.f11150f);
        }

        public int f() {
            return !this.f11156l ? this.f11148d.f11230d[this.f11150f] : this.f11146b.f11216i[this.f11150f];
        }

        public p g() {
            if (!this.f11156l) {
                return null;
            }
            int i6 = ((c) com.google.android.exoplayer2.util.s0.j(this.f11146b.f11208a)).f11106a;
            p pVarA = this.f11146b.f11222o;
            if (pVarA == null) {
                pVarA = this.f11148d.f11227a.a(i6);
            }
            if (pVarA == null || !pVarA.f11203a) {
                return null;
            }
            return pVarA;
        }

        public boolean h() {
            this.f11150f++;
            if (!this.f11156l) {
                return false;
            }
            int i6 = this.f11151g + 1;
            this.f11151g = i6;
            int[] iArr = this.f11146b.f11215h;
            int i7 = this.f11152h;
            if (i6 != iArr[i7]) {
                return true;
            }
            this.f11152h = i7 + 1;
            this.f11151g = 0;
            return false;
        }

        public int i(int i6, int i7) {
            y yVar;
            p pVarG = g();
            if (pVarG == null) {
                return 0;
            }
            int length = pVarG.f11206d;
            if (length != 0) {
                yVar = this.f11146b.f11223p;
            } else {
                byte[] bArr = (byte[]) com.google.android.exoplayer2.util.s0.j(pVarG.f11207e);
                this.f11155k.K(bArr, bArr.length);
                y yVar2 = this.f11155k;
                length = bArr.length;
                yVar = yVar2;
            }
            boolean zG = this.f11146b.g(this.f11150f);
            boolean z5 = zG || i7 != 0;
            this.f11154j.c()[0] = (byte) ((z5 ? 128 : 0) | length);
            this.f11154j.M(0);
            this.f11145a.f(this.f11154j, 1, 1);
            this.f11145a.f(yVar, length, 1);
            if (!z5) {
                return length + 1;
            }
            if (!zG) {
                this.f11147c.I(8);
                byte[] bArrC = this.f11147c.c();
                bArrC[0] = 0;
                bArrC[1] = 1;
                bArrC[2] = (byte) ((i7 >> 8) & 255);
                bArrC[3] = (byte) (i7 & 255);
                bArrC[4] = (byte) ((i6 >> 24) & 255);
                bArrC[5] = (byte) ((i6 >> 16) & 255);
                bArrC[6] = (byte) ((i6 >> 8) & 255);
                bArrC[7] = (byte) (i6 & 255);
                this.f11145a.f(this.f11147c, 8, 1);
                return length + 1 + 8;
            }
            y yVar3 = this.f11146b.f11223p;
            int iG = yVar3.G();
            yVar3.N(-2);
            int i8 = (iG * 6) + 2;
            if (i7 != 0) {
                this.f11147c.I(i8);
                byte[] bArrC2 = this.f11147c.c();
                yVar3.i(bArrC2, 0, i8);
                int i9 = (((bArrC2[2] & 255) << 8) | (bArrC2[3] & 255)) + i7;
                bArrC2[2] = (byte) ((i9 >> 8) & 255);
                bArrC2[3] = (byte) (i9 & 255);
                yVar3 = this.f11147c;
            }
            this.f11145a.f(yVar3, i8, 1);
            return length + 1 + i8;
        }

        public void j(r rVar, c cVar) {
            this.f11148d = rVar;
            this.f11149e = cVar;
            this.f11145a.e(rVar.f11227a.f11197f);
            k();
        }

        public void k() {
            this.f11146b.f();
            this.f11150f = 0;
            this.f11152h = 0;
            this.f11151g = 0;
            this.f11153i = 0;
            this.f11156l = false;
        }

        public void l(long j6) {
            int i6 = this.f11150f;
            while (true) {
                q qVar = this.f11146b;
                if (i6 >= qVar.f11213f || qVar.c(i6) >= j6) {
                    return;
                }
                if (this.f11146b.f11219l[i6]) {
                    this.f11153i = i6;
                }
                i6++;
            }
        }

        public void m() {
            p pVarG = g();
            if (pVarG == null) {
                return;
            }
            y yVar = this.f11146b.f11223p;
            int i6 = pVarG.f11206d;
            if (i6 != 0) {
                yVar.N(i6);
            }
            if (this.f11146b.g(this.f11150f)) {
                yVar.N(yVar.G() * 6);
            }
        }

        public void n(com.google.android.exoplayer2.drm.k kVar) {
            p pVarA = this.f11148d.f11227a.a(((c) com.google.android.exoplayer2.util.s0.j(this.f11146b.f11208a)).f11106a);
            this.f11145a.e(this.f11148d.f11227a.f11197f.e().L(kVar.g(pVarA != null ? pVarA.f11204b : null)).E());
        }
    }

    public g() {
        this(0);
    }

    private static void A(y yVar, int i6, q qVar) throws f1 {
        yVar.M(i6 + 8);
        int iB = i1.a.b(yVar.k());
        if ((iB & 1) != 0) {
            throw new f1("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z5 = (iB & 2) != 0;
        int iE = yVar.E();
        if (iE == 0) {
            Arrays.fill(qVar.f11221n, 0, qVar.f11213f, false);
            return;
        }
        if (iE == qVar.f11213f) {
            Arrays.fill(qVar.f11221n, 0, iE, z5);
            qVar.d(yVar.a());
            qVar.b(yVar);
        } else {
            int i7 = qVar.f11213f;
            StringBuilder sb = new StringBuilder(80);
            sb.append("Senc sample count ");
            sb.append(iE);
            sb.append(" is different from fragment sample count");
            sb.append(i7);
            throw new f1(sb.toString());
        }
    }

    private static void B(y yVar, q qVar) throws f1 {
        A(yVar, 0, qVar);
    }

    private static Pair C(y yVar, long j6) throws f1 {
        long jF;
        long jF2;
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        yVar.N(4);
        long jC = yVar.C();
        if (iC == 0) {
            jF = yVar.C();
            jF2 = yVar.C();
        } else {
            jF = yVar.F();
            jF2 = yVar.F();
        }
        long j7 = jF;
        long j8 = j6 + jF2;
        long jF0 = com.google.android.exoplayer2.util.s0.F0(j7, 1000000L, jC);
        yVar.N(2);
        int iG = yVar.G();
        int[] iArr = new int[iG];
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        long[] jArr3 = new long[iG];
        long j9 = j7;
        long j10 = jF0;
        int i6 = 0;
        while (i6 < iG) {
            int iK = yVar.k();
            if ((iK & Integer.MIN_VALUE) != 0) {
                throw new f1("Unhandled indirect reference");
            }
            long jC2 = yVar.C();
            iArr[i6] = iK & Integer.MAX_VALUE;
            jArr[i6] = j8;
            jArr3[i6] = j10;
            long j11 = j9 + jC2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i7 = iG;
            int[] iArr2 = iArr;
            long jF02 = com.google.android.exoplayer2.util.s0.F0(j11, 1000000L, jC);
            jArr4[i6] = jF02 - jArr5[i6];
            yVar.N(4);
            j8 += (long) iArr2[i6];
            i6++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iG = i7;
            j9 = j11;
            j10 = jF02;
        }
        return Pair.create(Long.valueOf(jF0), new c1.d(iArr, jArr, jArr2, jArr3));
    }

    private static long D(y yVar) {
        yVar.M(8);
        return i1.a.c(yVar.k()) == 1 ? yVar.F() : yVar.C();
    }

    private static b E(y yVar, SparseArray sparseArray) {
        yVar.M(8);
        int iB = i1.a.b(yVar.k());
        b bVarL = l(sparseArray, yVar.k());
        if (bVarL == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jF = yVar.F();
            q qVar = bVarL.f11146b;
            qVar.f11210c = jF;
            qVar.f11211d = jF;
        }
        c cVar = bVarL.f11149e;
        bVarL.f11146b.f11208a = new c((iB & 2) != 0 ? yVar.k() - 1 : cVar.f11106a, (iB & 8) != 0 ? yVar.k() : cVar.f11107b, (iB & 16) != 0 ? yVar.k() : cVar.f11108c, (iB & 32) != 0 ? yVar.k() : cVar.f11109d);
        return bVarL;
    }

    private static void F(a.C0177a c0177a, SparseArray sparseArray, int i6, byte[] bArr) throws f1 {
        b bVarE = E(((a.b) com.google.android.exoplayer2.util.a.e(c0177a.g(1952868452))).f11080b, sparseArray);
        if (bVarE == null) {
            return;
        }
        q qVar = bVarE.f11146b;
        long j6 = qVar.f11225r;
        boolean z5 = qVar.f11226s;
        bVarE.k();
        bVarE.f11156l = true;
        a.b bVarG = c0177a.g(1952867444);
        if (bVarG == null || (i6 & 2) != 0) {
            qVar.f11225r = j6;
            qVar.f11226s = z5;
        } else {
            qVar.f11225r = D(bVarG.f11080b);
            qVar.f11226s = true;
        }
        I(c0177a, bVarE, i6);
        p pVarA = bVarE.f11148d.f11227a.a(((c) com.google.android.exoplayer2.util.a.e(qVar.f11208a)).f11106a);
        a.b bVarG2 = c0177a.g(1935763834);
        if (bVarG2 != null) {
            y((p) com.google.android.exoplayer2.util.a.e(pVarA), bVarG2.f11080b, qVar);
        }
        a.b bVarG3 = c0177a.g(1935763823);
        if (bVarG3 != null) {
            x(bVarG3.f11080b, qVar);
        }
        a.b bVarG4 = c0177a.g(1936027235);
        if (bVarG4 != null) {
            B(bVarG4.f11080b, qVar);
        }
        z(c0177a, pVarA != null ? pVarA.f11204b : null, qVar);
        int size = c0177a.f11078c.size();
        for (int i7 = 0; i7 < size; i7++) {
            a.b bVar = (a.b) c0177a.f11078c.get(i7);
            if (bVar.f11076a == 1970628964) {
                J(bVar.f11080b, qVar, bArr);
            }
        }
    }

    private static Pair G(y yVar) {
        yVar.M(12);
        return Pair.create(Integer.valueOf(yVar.k()), new c(yVar.k() - 1, yVar.k(), yVar.k(), yVar.k()));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int H(b bVar, int i6, int i7, y yVar, int i8) throws f1 {
        long j6;
        long jF0;
        int i9;
        int i10;
        boolean z5;
        int iK;
        boolean z6;
        int iK2;
        boolean z7;
        boolean z8;
        b bVar2 = bVar;
        yVar.M(8);
        int iB = i1.a.b(yVar.k());
        o oVar = bVar2.f11148d.f11227a;
        q qVar = bVar2.f11146b;
        c cVar = (c) com.google.android.exoplayer2.util.s0.j(qVar.f11208a);
        qVar.f11215h[i6] = yVar.E();
        long[] jArr = qVar.f11214g;
        long j7 = qVar.f11210c;
        jArr[i6] = j7;
        if ((iB & 1) != 0) {
            jArr[i6] = j7 + ((long) yVar.k());
        }
        boolean z9 = (iB & 4) != 0;
        int iK3 = cVar.f11109d;
        if (z9) {
            iK3 = yVar.k();
        }
        boolean z10 = (iB & 256) != 0;
        boolean z11 = (iB & 512) != 0;
        boolean z12 = (iB & Segment.SHARE_MINIMUM) != 0;
        boolean z13 = (iB & 2048) != 0;
        long[] jArr2 = oVar.f11199h;
        if (jArr2 != null && jArr2.length == 1) {
            j6 = 0;
            if (jArr2[0] == 0) {
                jF0 = com.google.android.exoplayer2.util.s0.F0(((long[]) com.google.android.exoplayer2.util.s0.j(oVar.f11200i))[0], 1000000L, oVar.f11194c);
            }
            int[] iArr = qVar.f11216i;
            int[] iArr2 = qVar.f11217j;
            long[] jArr3 = qVar.f11218k;
            boolean[] zArr = qVar.f11219l;
            int i11 = iK3;
            boolean z14 = (oVar.f11193b == 2 || (i7 & 1) == 0) ? false : true;
            i9 = i8 + qVar.f11215h[i6];
            boolean z15 = z14;
            long j8 = oVar.f11194c;
            long j9 = jF0;
            long j10 = qVar.f11225r;
            i10 = i8;
            while (i10 < i9) {
                int iE = e(z10 ? yVar.k() : cVar.f11107b);
                if (z11) {
                    z5 = z10;
                    iK = yVar.k();
                } else {
                    z5 = z10;
                    iK = cVar.f11108c;
                }
                int iE2 = e(iK);
                if (z12) {
                    z6 = z9;
                    iK2 = yVar.k();
                } else if (i10 == 0 && z9) {
                    z6 = z9;
                    iK2 = i11;
                } else {
                    z6 = z9;
                    iK2 = cVar.f11109d;
                }
                boolean z16 = z13;
                if (z13) {
                    z7 = z11;
                    z8 = z12;
                    iArr2[i10] = (int) ((((long) yVar.k()) * 1000000) / j8);
                } else {
                    z7 = z11;
                    z8 = z12;
                    iArr2[i10] = 0;
                }
                long jF02 = com.google.android.exoplayer2.util.s0.F0(j10, 1000000L, j8) - j9;
                jArr3[i10] = jF02;
                if (!qVar.f11226s) {
                    jArr3[i10] = jF02 + bVar2.f11148d.f11234h;
                }
                iArr[i10] = iE2;
                zArr[i10] = ((iK2 >> 16) & 1) == 0 && (!z15 || i10 == 0);
                j10 += (long) iE;
                i10++;
                bVar2 = bVar;
                z10 = z5;
                j8 = j8;
                z9 = z6;
                z13 = z16;
                z11 = z7;
                z12 = z8;
            }
            qVar.f11225r = j10;
            return i9;
        }
        j6 = 0;
        jF0 = j6;
        int[] iArr3 = qVar.f11216i;
        int[] iArr22 = qVar.f11217j;
        long[] jArr32 = qVar.f11218k;
        boolean[] zArr2 = qVar.f11219l;
        int i112 = iK3;
        if (oVar.f11193b == 2) {
        }
        i9 = i8 + qVar.f11215h[i6];
        boolean z152 = z14;
        long j82 = oVar.f11194c;
        long j92 = jF0;
        long j102 = qVar.f11225r;
        i10 = i8;
        while (i10 < i9) {
        }
        qVar.f11225r = j102;
        return i9;
    }

    private static void I(a.C0177a c0177a, b bVar, int i6) throws f1 {
        List list = c0177a.f11078c;
        int size = list.size();
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            a.b bVar2 = (a.b) list.get(i9);
            if (bVar2.f11076a == 1953658222) {
                y yVar = bVar2.f11080b;
                yVar.M(12);
                int iE = yVar.E();
                if (iE > 0) {
                    i8 += iE;
                    i7++;
                }
            }
        }
        bVar.f11152h = 0;
        bVar.f11151g = 0;
        bVar.f11150f = 0;
        bVar.f11146b.e(i7, i8);
        int i10 = 0;
        int iH = 0;
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar3 = (a.b) list.get(i11);
            if (bVar3.f11076a == 1953658222) {
                iH = H(bVar, i10, i6, bVar3.f11080b, iH);
                i10++;
            }
        }
    }

    private static void J(y yVar, q qVar, byte[] bArr) throws f1 {
        yVar.M(8);
        yVar.i(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            A(yVar, 16, qVar);
        }
    }

    private void K(long j6) throws f1 {
        while (!this.f11129m.isEmpty() && ((a.C0177a) this.f11129m.peek()).f11077b == j6) {
            p((a.C0177a) this.f11129m.pop());
        }
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean L(c1.j jVar) throws f1 {
        long jP;
        if (this.f11135s == 0) {
            if (!jVar.d(this.f11128l.c(), 0, 8, true)) {
                return false;
            }
            this.f11135s = 8;
            this.f11128l.M(0);
            this.f11134r = this.f11128l.C();
            this.f11133q = this.f11128l.k();
        }
        long j6 = this.f11134r;
        if (j6 != 1) {
            if (j6 == 0) {
                long jA = jVar.a();
                if (jA == -1 && !this.f11129m.isEmpty()) {
                    jA = ((a.C0177a) this.f11129m.peek()).f11077b;
                }
                if (jA != -1) {
                    jP = (jA - jVar.p()) + ((long) this.f11135s);
                }
            }
            if (this.f11134r >= this.f11135s) {
                throw new f1("Atom size less than header length (unsupported).");
            }
            long jP2 = jVar.p() - ((long) this.f11135s);
            int i6 = this.f11133q;
            if ((i6 == 1836019558 || i6 == 1835295092) && !this.H) {
                this.E.r(new x.b(this.f11140x, jP2));
                this.H = true;
            }
            if (this.f11133q == 1836019558) {
                int size = this.f11120d.size();
                for (int i7 = 0; i7 < size; i7++) {
                    q qVar = ((b) this.f11120d.valueAt(i7)).f11146b;
                    qVar.f11209b = jP2;
                    qVar.f11211d = jP2;
                    qVar.f11210c = jP2;
                }
            }
            int i8 = this.f11133q;
            if (i8 == 1835295092) {
                this.f11142z = null;
                this.f11137u = jP2 + this.f11134r;
                this.f11132p = 2;
                return true;
            }
            if (P(i8)) {
                long jP3 = (jVar.p() + this.f11134r) - 8;
                this.f11129m.push(new a.C0177a(this.f11133q, jP3));
                if (this.f11134r == this.f11135s) {
                    K(jP3);
                } else {
                    f();
                }
            } else {
                if (Q(this.f11133q)) {
                    if (this.f11135s != 8) {
                        throw new f1("Leaf atom defines extended atom size (unsupported).");
                    }
                    long j7 = this.f11134r;
                    if (j7 > 2147483647L) {
                        throw new f1("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    y yVar = new y((int) j7);
                    System.arraycopy(this.f11128l.c(), 0, yVar.c(), 0, 8);
                    this.f11136t = yVar;
                } else {
                    if (this.f11134r > 2147483647L) {
                        throw new f1("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.f11136t = null;
                }
                this.f11132p = 1;
            }
            return true;
        }
        jVar.readFully(this.f11128l.c(), 8, 8);
        this.f11135s += 8;
        jP = this.f11128l.F();
        this.f11134r = jP;
        if (this.f11134r >= this.f11135s) {
        }
    }

    private void M(c1.j jVar) throws f1 {
        int i6 = ((int) this.f11134r) - this.f11135s;
        y yVar = this.f11136t;
        if (yVar != null) {
            jVar.readFully(yVar.c(), 8, i6);
            r(new a.b(this.f11133q, yVar), jVar.p());
        } else {
            jVar.h(i6);
        }
        K(jVar.p());
    }

    private void N(c1.j jVar) throws f1 {
        int size = this.f11120d.size();
        b bVar = null;
        long j6 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < size; i6++) {
            q qVar = ((b) this.f11120d.valueAt(i6)).f11146b;
            if (qVar.f11224q) {
                long j7 = qVar.f11211d;
                if (j7 < j6) {
                    bVar = (b) this.f11120d.valueAt(i6);
                    j6 = j7;
                }
            }
        }
        if (bVar == null) {
            this.f11132p = 3;
            return;
        }
        int iP = (int) (j6 - jVar.p());
        if (iP < 0) {
            throw new f1("Offset to encryption data was negative.");
        }
        jVar.h(iP);
        bVar.f11146b.a(jVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean O(c1.j jVar) throws f1 {
        int iB;
        int i6;
        b bVarK = this.f11142z;
        if (bVarK == null) {
            bVarK = k(this.f11120d);
            if (bVarK == null) {
                int iP = (int) (this.f11137u - jVar.p());
                if (iP < 0) {
                    throw new f1("Offset to end of mdat was negative.");
                }
                jVar.h(iP);
                f();
                return false;
            }
            int iD = (int) (bVarK.d() - jVar.p());
            if (iD < 0) {
                com.google.android.exoplayer2.util.n.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            jVar.h(iD);
            this.f11142z = bVarK;
        }
        int i7 = 4;
        int i8 = 1;
        if (this.f11132p == 3) {
            int iF = bVarK.f();
            this.A = iF;
            if (bVarK.f11150f < bVarK.f11153i) {
                jVar.h(iF);
                bVarK.m();
                if (!bVarK.h()) {
                    this.f11142z = null;
                }
                this.f11132p = 3;
                return true;
            }
            if (bVarK.f11148d.f11227a.f11198g == 1) {
                this.A = iF - 8;
                jVar.h(8);
            }
            if ("audio/ac4".equals(bVarK.f11148d.f11227a.f11197f.f4184n)) {
                this.B = bVarK.i(this.A, 7);
                com.google.android.exoplayer2.audio.c.a(this.A, this.f11125i);
                bVarK.f11145a.a(this.f11125i, 7);
                i6 = this.B + 7;
            } else {
                i6 = bVarK.i(this.A, 0);
            }
            this.B = i6;
            this.A += this.B;
            this.f11132p = 4;
            this.C = 0;
        }
        o oVar = bVarK.f11148d.f11227a;
        a0 a0Var = bVarK.f11145a;
        long jE = bVarK.e();
        k0 k0Var = this.f11126j;
        if (k0Var != null) {
            jE = k0Var.a(jE);
        }
        long j6 = jE;
        if (oVar.f11201j == 0) {
            while (true) {
                int i9 = this.B;
                int i10 = this.A;
                if (i9 >= i10) {
                    break;
                }
                this.B += a0Var.b(jVar, i10 - i9, false);
            }
        } else {
            byte[] bArrC = this.f11122f.c();
            bArrC[0] = 0;
            bArrC[1] = 0;
            bArrC[2] = 0;
            int i11 = oVar.f11201j;
            int i12 = i11 + 1;
            int i13 = 4 - i11;
            while (this.B < this.A) {
                int i14 = this.C;
                if (i14 == 0) {
                    jVar.readFully(bArrC, i13, i12);
                    this.f11122f.M(0);
                    int iK = this.f11122f.k();
                    if (iK < i8) {
                        throw new f1("Invalid NAL length");
                    }
                    this.C = iK - 1;
                    this.f11121e.M(0);
                    a0Var.a(this.f11121e, i7);
                    a0Var.a(this.f11122f, i8);
                    this.D = this.G.length > 0 && com.google.android.exoplayer2.util.r.g(oVar.f11197f.f4184n, bArrC[i7]);
                    this.B += 5;
                    this.A += i13;
                } else {
                    if (this.D) {
                        this.f11123g.I(i14);
                        jVar.readFully(this.f11123g.c(), 0, this.C);
                        a0Var.a(this.f11123g, this.C);
                        iB = this.C;
                        int iK2 = com.google.android.exoplayer2.util.r.k(this.f11123g.c(), this.f11123g.e());
                        this.f11123g.M("video/hevc".equals(oVar.f11197f.f4184n) ? 1 : 0);
                        this.f11123g.L(iK2);
                        c1.c.a(j6, this.f11123g, this.G);
                    } else {
                        iB = a0Var.b(jVar, i14, false);
                    }
                    this.B += iB;
                    this.C -= iB;
                    i7 = 4;
                    i8 = 1;
                }
            }
        }
        int iC = bVarK.c();
        p pVarG = bVarK.g();
        a0Var.d(j6, iC, this.A, 0, pVarG != null ? pVarG.f11205c : null);
        u(j6);
        if (!bVarK.h()) {
            this.f11142z = null;
        }
        this.f11132p = 3;
        return true;
    }

    private static boolean P(int i6) {
        return i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1836019558 || i6 == 1953653094 || i6 == 1836475768 || i6 == 1701082227;
    }

    private static boolean Q(int i6) {
        return i6 == 1751411826 || i6 == 1835296868 || i6 == 1836476516 || i6 == 1936286840 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1668576371 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1937011571 || i6 == 1952867444 || i6 == 1952868452 || i6 == 1953196132 || i6 == 1953654136 || i6 == 1953658222 || i6 == 1886614376 || i6 == 1935763834 || i6 == 1935763823 || i6 == 1936027235 || i6 == 1970628964 || i6 == 1935828848 || i6 == 1936158820 || i6 == 1701606260 || i6 == 1835362404 || i6 == 1701671783;
    }

    private static int e(int i6) throws f1 {
        if (i6 >= 0) {
            return i6;
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Unexpected negtive value: ");
        sb.append(i6);
        throw new f1(sb.toString());
    }

    private void f() {
        this.f11132p = 0;
        this.f11135s = 0;
    }

    private c i(SparseArray sparseArray, int i6) {
        return (c) (sparseArray.size() == 1 ? sparseArray.valueAt(0) : com.google.android.exoplayer2.util.a.e((c) sparseArray.get(i6)));
    }

    private static com.google.android.exoplayer2.drm.k j(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            a.b bVar = (a.b) list.get(i6);
            if (bVar.f11076a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrC = bVar.f11080b.c();
                UUID uuidF = m.f(bArrC);
                if (uuidF == null) {
                    com.google.android.exoplayer2.util.n.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new k.b(uuidF, "video/mp4", bArrC));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new com.google.android.exoplayer2.drm.k(arrayList);
    }

    private static b k(SparseArray sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j6 = Long.MAX_VALUE;
        for (int i6 = 0; i6 < size; i6++) {
            b bVar2 = (b) sparseArray.valueAt(i6);
            if ((bVar2.f11156l || bVar2.f11150f != bVar2.f11148d.f11228b) && (!bVar2.f11156l || bVar2.f11152h != bVar2.f11146b.f11212e)) {
                long jD = bVar2.d();
                if (jD < j6) {
                    bVar = bVar2;
                    j6 = jD;
                }
            }
        }
        return bVar;
    }

    private static b l(SparseArray sparseArray, int i6) {
        return (b) (sparseArray.size() == 1 ? sparseArray.valueAt(0) : sparseArray.get(i6));
    }

    private void m() {
        int i6;
        a0[] a0VarArr = new a0[2];
        this.F = a0VarArr;
        a0 a0Var = this.f11131o;
        int i7 = 0;
        if (a0Var != null) {
            a0VarArr[0] = a0Var;
            i6 = 1;
        } else {
            i6 = 0;
        }
        int i8 = 100;
        if ((this.f11117a & 4) != 0) {
            a0VarArr[i6] = this.E.e(100, 4);
            i8 = 101;
            i6++;
        }
        a0[] a0VarArr2 = (a0[]) com.google.android.exoplayer2.util.s0.y0(this.F, i6);
        this.F = a0VarArr2;
        for (a0 a0Var2 : a0VarArr2) {
            a0Var2.e(K);
        }
        this.G = new a0[this.f11119c.size()];
        while (i7 < this.G.length) {
            a0 a0VarE = this.E.e(i8, 3);
            a0VarE.e((s0) this.f11119c.get(i7));
            this.G[i7] = a0VarE;
            i7++;
            i8++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] n() {
        return new c1.i[]{new g()};
    }

    private void p(a.C0177a c0177a) throws f1 {
        int i6 = c0177a.f11076a;
        if (i6 == 1836019574) {
            t(c0177a);
        } else if (i6 == 1836019558) {
            s(c0177a);
        } else {
            if (this.f11129m.isEmpty()) {
                return;
            }
            ((a.C0177a) this.f11129m.peek()).d(c0177a);
        }
    }

    private void q(y yVar) {
        long jF0;
        String str;
        long jF02;
        String str2;
        long jC;
        long jA;
        if (this.F.length == 0) {
            return;
        }
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        if (iC == 0) {
            String str3 = (String) com.google.android.exoplayer2.util.a.e(yVar.u());
            String str4 = (String) com.google.android.exoplayer2.util.a.e(yVar.u());
            long jC2 = yVar.C();
            jF0 = com.google.android.exoplayer2.util.s0.F0(yVar.C(), 1000000L, jC2);
            long j6 = this.f11141y;
            long j7 = j6 != -9223372036854775807L ? j6 + jF0 : -9223372036854775807L;
            str = str3;
            jF02 = com.google.android.exoplayer2.util.s0.F0(yVar.C(), 1000L, jC2);
            str2 = str4;
            jC = yVar.C();
            jA = j7;
        } else {
            if (iC != 1) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Skipping unsupported emsg version: ");
                sb.append(iC);
                com.google.android.exoplayer2.util.n.h("FragmentedMp4Extractor", sb.toString());
                return;
            }
            long jC3 = yVar.C();
            jA = com.google.android.exoplayer2.util.s0.F0(yVar.F(), 1000000L, jC3);
            long jF03 = com.google.android.exoplayer2.util.s0.F0(yVar.C(), 1000L, jC3);
            long jC4 = yVar.C();
            str = (String) com.google.android.exoplayer2.util.a.e(yVar.u());
            jF02 = jF03;
            jC = jC4;
            str2 = (String) com.google.android.exoplayer2.util.a.e(yVar.u());
            jF0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[yVar.a()];
        yVar.i(bArr, 0, yVar.a());
        y yVar2 = new y(this.f11127k.a(new p1.a(str, str2, jF02, jC, bArr)));
        int iA = yVar2.a();
        for (a0 a0Var : this.F) {
            yVar2.M(0);
            a0Var.a(yVar2, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f11130n.addLast(new a(jF0, iA));
            this.f11138v += iA;
            return;
        }
        k0 k0Var = this.f11126j;
        if (k0Var != null) {
            jA = k0Var.a(jA);
        }
        for (a0 a0Var2 : this.F) {
            a0Var2.d(jA, 1, iA, 0, null);
        }
    }

    private void r(a.b bVar, long j6) throws f1 {
        if (!this.f11129m.isEmpty()) {
            ((a.C0177a) this.f11129m.peek()).e(bVar);
            return;
        }
        int i6 = bVar.f11076a;
        if (i6 != 1936286840) {
            if (i6 == 1701671783) {
                q(bVar.f11080b);
            }
        } else {
            Pair pairC = C(bVar.f11080b, j6);
            this.f11141y = ((Long) pairC.first).longValue();
            this.E.r((x) pairC.second);
            this.H = true;
        }
    }

    private void s(a.C0177a c0177a) throws f1 {
        w(c0177a, this.f11120d, this.f11117a, this.f11124h);
        com.google.android.exoplayer2.drm.k kVarJ = j(c0177a.f11078c);
        if (kVarJ != null) {
            int size = this.f11120d.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((b) this.f11120d.valueAt(i6)).n(kVarJ);
            }
        }
        if (this.f11139w != -9223372036854775807L) {
            int size2 = this.f11120d.size();
            for (int i7 = 0; i7 < size2; i7++) {
                ((b) this.f11120d.valueAt(i7)).l(this.f11139w);
            }
            this.f11139w = -9223372036854775807L;
        }
    }

    private void t(a.C0177a c0177a) {
        int i6 = 0;
        com.google.android.exoplayer2.util.a.h(this.f11118b == null, "Unexpected moov box.");
        com.google.android.exoplayer2.drm.k kVarJ = j(c0177a.f11078c);
        a.C0177a c0177a2 = (a.C0177a) com.google.android.exoplayer2.util.a.e(c0177a.f(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = c0177a2.f11078c.size();
        long jV = -9223372036854775807L;
        for (int i7 = 0; i7 < size; i7++) {
            a.b bVar = (a.b) c0177a2.f11078c.get(i7);
            int i8 = bVar.f11076a;
            if (i8 == 1953654136) {
                Pair pairG = G(bVar.f11080b);
                sparseArray.put(((Integer) pairG.first).intValue(), (c) pairG.second);
            } else if (i8 == 1835362404) {
                jV = v(bVar.f11080b);
            }
        }
        List listX = i1.b.x(c0177a, new t(), jV, kVarJ, (this.f11117a & 16) != 0, false, new com.google.common.base.e() { // from class: i1.e
            @Override // com.google.common.base.e
            public final Object apply(Object obj) {
                return this.f11116a.o((o) obj);
            }
        });
        int size2 = listX.size();
        if (this.f11120d.size() != 0) {
            com.google.android.exoplayer2.util.a.g(this.f11120d.size() == size2);
            while (i6 < size2) {
                r rVar = (r) listX.get(i6);
                o oVar = rVar.f11227a;
                ((b) this.f11120d.get(oVar.f11192a)).j(rVar, i(sparseArray, oVar.f11192a));
                i6++;
            }
            return;
        }
        while (i6 < size2) {
            r rVar2 = (r) listX.get(i6);
            o oVar2 = rVar2.f11227a;
            this.f11120d.put(oVar2.f11192a, new b(this.E.e(i6, oVar2.f11193b), rVar2, i(sparseArray, oVar2.f11192a)));
            this.f11140x = Math.max(this.f11140x, oVar2.f11196e);
            i6++;
        }
        this.E.g();
    }

    private void u(long j6) {
        while (!this.f11130n.isEmpty()) {
            a aVar = (a) this.f11130n.removeFirst();
            this.f11138v -= aVar.f11144b;
            long jA = aVar.f11143a + j6;
            k0 k0Var = this.f11126j;
            if (k0Var != null) {
                jA = k0Var.a(jA);
            }
            for (a0 a0Var : this.F) {
                a0Var.d(jA, 1, aVar.f11144b, this.f11138v, null);
            }
        }
    }

    private static long v(y yVar) {
        yVar.M(8);
        return i1.a.c(yVar.k()) == 0 ? yVar.C() : yVar.F();
    }

    private static void w(a.C0177a c0177a, SparseArray sparseArray, int i6, byte[] bArr) throws f1 {
        int size = c0177a.f11079d.size();
        for (int i7 = 0; i7 < size; i7++) {
            a.C0177a c0177a2 = (a.C0177a) c0177a.f11079d.get(i7);
            if (c0177a2.f11076a == 1953653094) {
                F(c0177a2, sparseArray, i6, bArr);
            }
        }
    }

    private static void x(y yVar, q qVar) throws f1 {
        yVar.M(8);
        int iK = yVar.k();
        if ((i1.a.b(iK) & 1) == 1) {
            yVar.N(8);
        }
        int iE = yVar.E();
        if (iE == 1) {
            qVar.f11211d += i1.a.c(iK) == 0 ? yVar.C() : yVar.F();
        } else {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Unexpected saio entry count: ");
            sb.append(iE);
            throw new f1(sb.toString());
        }
    }

    private static void y(p pVar, y yVar, q qVar) throws f1 {
        int i6;
        int i7 = pVar.f11206d;
        yVar.M(8);
        if ((i1.a.b(yVar.k()) & 1) == 1) {
            yVar.N(8);
        }
        int iA = yVar.A();
        int iE = yVar.E();
        if (iE > qVar.f11213f) {
            int i8 = qVar.f11213f;
            StringBuilder sb = new StringBuilder(78);
            sb.append("Saiz sample count ");
            sb.append(iE);
            sb.append(" is greater than fragment sample count");
            sb.append(i8);
            throw new f1(sb.toString());
        }
        if (iA == 0) {
            boolean[] zArr = qVar.f11221n;
            i6 = 0;
            for (int i9 = 0; i9 < iE; i9++) {
                int iA2 = yVar.A();
                i6 += iA2;
                zArr[i9] = iA2 > i7;
            }
        } else {
            i6 = (iA * iE) + 0;
            Arrays.fill(qVar.f11221n, 0, iE, iA > i7);
        }
        Arrays.fill(qVar.f11221n, iE, qVar.f11213f, false);
        if (i6 > 0) {
            qVar.d(i6);
        }
    }

    private static void z(a.C0177a c0177a, String str, q qVar) throws f1 {
        byte[] bArr = null;
        y yVar = null;
        y yVar2 = null;
        for (int i6 = 0; i6 < c0177a.f11078c.size(); i6++) {
            a.b bVar = (a.b) c0177a.f11078c.get(i6);
            y yVar3 = bVar.f11080b;
            int i7 = bVar.f11076a;
            if (i7 == 1935828848) {
                yVar3.M(12);
                if (yVar3.k() == 1936025959) {
                    yVar = yVar3;
                }
            } else if (i7 == 1936158820) {
                yVar3.M(12);
                if (yVar3.k() == 1936025959) {
                    yVar2 = yVar3;
                }
            }
        }
        if (yVar == null || yVar2 == null) {
            return;
        }
        yVar.M(8);
        int iC = i1.a.c(yVar.k());
        yVar.N(4);
        if (iC == 1) {
            yVar.N(4);
        }
        if (yVar.k() != 1) {
            throw new f1("Entry count in sbgp != 1 (unsupported).");
        }
        yVar2.M(8);
        int iC2 = i1.a.c(yVar2.k());
        yVar2.N(4);
        if (iC2 == 1) {
            if (yVar2.C() == 0) {
                throw new f1("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            yVar2.N(4);
        }
        if (yVar2.C() != 1) {
            throw new f1("Entry count in sgpd != 1 (unsupported).");
        }
        yVar2.N(1);
        int iA = yVar2.A();
        int i8 = (iA & 240) >> 4;
        int i9 = iA & 15;
        boolean z5 = yVar2.A() == 1;
        if (z5) {
            int iA2 = yVar2.A();
            byte[] bArr2 = new byte[16];
            yVar2.i(bArr2, 0, 16);
            if (iA2 == 0) {
                int iA3 = yVar2.A();
                bArr = new byte[iA3];
                yVar2.i(bArr, 0, iA3);
            }
            qVar.f11220m = true;
            qVar.f11222o = new p(z5, str, iA2, bArr2, i8, i9, bArr);
        }
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.E = kVar;
        f();
        m();
        o oVar = this.f11118b;
        if (oVar != null) {
            this.f11120d.put(0, new b(kVar.e(0, oVar.f11193b), new r(this.f11118b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.E.g();
        }
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        int size = this.f11120d.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((b) this.f11120d.valueAt(i6)).k();
        }
        this.f11130n.clear();
        this.f11138v = 0;
        this.f11139w = j7;
        this.f11129m.clear();
        f();
    }

    @Override // c1.i
    public int g(c1.j jVar, w wVar) throws f1 {
        while (true) {
            int i6 = this.f11132p;
            if (i6 != 0) {
                if (i6 == 1) {
                    M(jVar);
                } else if (i6 == 2) {
                    N(jVar);
                } else if (O(jVar)) {
                    return 0;
                }
            } else if (!L(jVar)) {
                return -1;
            }
        }
    }

    @Override // c1.i
    public boolean h(c1.j jVar) {
        return n.b(jVar);
    }

    protected o o(o oVar) {
        return oVar;
    }

    public g(int i6) {
        this(i6, null);
    }

    public g(int i6, k0 k0Var) {
        this(i6, k0Var, null, Collections.emptyList());
    }

    public g(int i6, k0 k0Var, o oVar) {
        this(i6, k0Var, oVar, Collections.emptyList());
    }

    public g(int i6, k0 k0Var, o oVar, List list) {
        this(i6, k0Var, oVar, list, null);
    }

    public g(int i6, k0 k0Var, o oVar, List list, a0 a0Var) {
        this.f11117a = i6 | (oVar != null ? 8 : 0);
        this.f11126j = k0Var;
        this.f11118b = oVar;
        this.f11119c = Collections.unmodifiableList(list);
        this.f11131o = a0Var;
        this.f11127k = new p1.c();
        this.f11128l = new y(16);
        this.f11121e = new y(com.google.android.exoplayer2.util.r.f4780a);
        this.f11122f = new y(5);
        this.f11123g = new y();
        byte[] bArr = new byte[16];
        this.f11124h = bArr;
        this.f11125i = new y(bArr);
        this.f11129m = new ArrayDeque();
        this.f11130n = new ArrayDeque();
        this.f11120d = new SparseArray();
        this.f11140x = -9223372036854775807L;
        this.f11139w = -9223372036854775807L;
        this.f11141y = -9223372036854775807L;
        this.E = c1.k.f3347i;
        this.F = new a0[0];
        this.G = new a0[0];
    }
}
