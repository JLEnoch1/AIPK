package w1;

import android.os.Looper;
import android.util.Log;
import c1.a0;
import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.drm.t;

/* JADX INFO: loaded from: classes.dex */
public class q0 implements c1.a0 {
    private boolean A;
    private com.google.android.exoplayer2.s0 B;
    private com.google.android.exoplayer2.s0 C;
    private com.google.android.exoplayer2.s0 D;
    private int E;
    private boolean F;
    private boolean G;
    private long H;
    private boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f14398a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Looper f14400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.v f14401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t.a f14402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f14403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.exoplayer2.s0 f14404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.exoplayer2.drm.m f14405h;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14414q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14415r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14416s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f14417t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14421x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f14399b = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14406i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f14407j = new int[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long[] f14408k = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long[] f14411n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f14410m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f14409l = new int[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a0.a[] f14412o = new a0.a[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.exoplayer2.s0[] f14413p = new com.google.android.exoplayer2.s0[1000];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f14418u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f14419v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f14420w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f14423z = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f14422y = true;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f14425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a0.a f14426c;

        a() {
        }
    }

    public interface b {
        void b(com.google.android.exoplayer2.s0 s0Var);
    }

    public q0(q2.b bVar, Looper looper, com.google.android.exoplayer2.drm.v vVar, t.a aVar) {
        this.f14400c = looper;
        this.f14401d = vVar;
        this.f14402e = aVar;
        this.f14398a = new p0(bVar);
    }

    private int A(int i6) {
        int i7 = this.f14416s + i6;
        int i8 = this.f14406i;
        return i7 < i8 ? i7 : i7 - i8;
    }

    private boolean E() {
        return this.f14417t != this.f14414q;
    }

    private boolean I(int i6) {
        com.google.android.exoplayer2.drm.m mVar = this.f14405h;
        return mVar == null || mVar.getState() == 4 || ((this.f14410m[i6] & 1073741824) == 0 && this.f14405h.a());
    }

    private void K(com.google.android.exoplayer2.s0 s0Var, com.google.android.exoplayer2.t0 t0Var) {
        com.google.android.exoplayer2.s0 s0Var2 = this.f14404g;
        boolean z5 = s0Var2 == null;
        com.google.android.exoplayer2.drm.k kVar = z5 ? null : s0Var2.f4187q;
        this.f14404g = s0Var;
        com.google.android.exoplayer2.drm.k kVar2 = s0Var.f4187q;
        t0Var.f4569b = s0Var.f(this.f14401d.d(s0Var));
        t0Var.f4568a = this.f14405h;
        if (z5 || !com.google.android.exoplayer2.util.s0.c(kVar, kVar2)) {
            com.google.android.exoplayer2.drm.m mVar = this.f14405h;
            com.google.android.exoplayer2.drm.m mVarC = this.f14401d.c(this.f14400c, this.f14402e, s0Var);
            this.f14405h = mVarC;
            t0Var.f4568a = mVarC;
            if (mVar != null) {
                mVar.d(this.f14402e);
            }
        }
    }

    private synchronized int O(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5, boolean z6, a aVar) {
        jVar.f3729c = false;
        if (!E()) {
            if (!z6 && !this.f14421x) {
                com.google.android.exoplayer2.s0 s0Var = this.C;
                if (s0Var == null || (!z5 && s0Var == this.f14404g)) {
                    return -3;
                }
                K((com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.e(s0Var), t0Var);
                return -5;
            }
            jVar.setFlags(4);
            return -4;
        }
        int iA = A(this.f14417t);
        if (!z5 && this.f14413p[iA] == this.f14404g) {
            if (!I(iA)) {
                jVar.f3729c = true;
                return -3;
            }
            jVar.setFlags(this.f14410m[iA]);
            long j6 = this.f14411n[iA];
            jVar.f3730d = j6;
            if (j6 < this.f14418u) {
                jVar.addFlag(Integer.MIN_VALUE);
            }
            if (jVar.i()) {
                return -4;
            }
            aVar.f14424a = this.f14409l[iA];
            aVar.f14425b = this.f14408k[iA];
            aVar.f14426c = this.f14412o[iA];
            this.f14417t++;
            return -4;
        }
        K(this.f14413p[iA], t0Var);
        return -5;
    }

    private void Q() {
        com.google.android.exoplayer2.drm.m mVar = this.f14405h;
        if (mVar != null) {
            mVar.d(this.f14402e);
            this.f14405h = null;
            this.f14404g = null;
        }
    }

    private synchronized void T() {
        this.f14417t = 0;
        this.f14398a.m();
    }

    private synchronized boolean Y(com.google.android.exoplayer2.s0 s0Var) {
        this.f14423z = false;
        if (com.google.android.exoplayer2.util.s0.c(s0Var, this.C)) {
            return false;
        }
        if (com.google.android.exoplayer2.util.s0.c(s0Var, this.D)) {
            s0Var = this.D;
        }
        this.C = s0Var;
        com.google.android.exoplayer2.s0 s0Var2 = this.C;
        this.F = com.google.android.exoplayer2.util.q.a(s0Var2.f4184n, s0Var2.f4181k);
        this.G = false;
        return true;
    }

    private synchronized boolean g(long j6) {
        if (this.f14414q == 0) {
            return j6 > this.f14419v;
        }
        if (x() >= j6) {
            return false;
        }
        q(this.f14415r + i(j6));
        return true;
    }

    private synchronized void h(long j6, int i6, long j7, int i7, a0.a aVar) {
        int i8 = this.f14414q;
        if (i8 > 0) {
            int iA = A(i8 - 1);
            com.google.android.exoplayer2.util.a.a(this.f14408k[iA] + ((long) this.f14409l[iA]) <= j7);
        }
        this.f14421x = (536870912 & i6) != 0;
        this.f14420w = Math.max(this.f14420w, j6);
        int iA2 = A(this.f14414q);
        this.f14411n[iA2] = j6;
        long[] jArr = this.f14408k;
        jArr[iA2] = j7;
        this.f14409l[iA2] = i7;
        this.f14410m[iA2] = i6;
        this.f14412o[iA2] = aVar;
        com.google.android.exoplayer2.s0[] s0VarArr = this.f14413p;
        com.google.android.exoplayer2.s0 s0Var = this.C;
        s0VarArr[iA2] = s0Var;
        this.f14407j[iA2] = this.E;
        this.D = s0Var;
        int i9 = this.f14414q + 1;
        this.f14414q = i9;
        int i10 = this.f14406i;
        if (i9 == i10) {
            int i11 = i10 + 1000;
            int[] iArr = new int[i11];
            long[] jArr2 = new long[i11];
            long[] jArr3 = new long[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            a0.a[] aVarArr = new a0.a[i11];
            com.google.android.exoplayer2.s0[] s0VarArr2 = new com.google.android.exoplayer2.s0[i11];
            int i12 = this.f14416s;
            int i13 = i10 - i12;
            System.arraycopy(jArr, i12, jArr2, 0, i13);
            System.arraycopy(this.f14411n, this.f14416s, jArr3, 0, i13);
            System.arraycopy(this.f14410m, this.f14416s, iArr2, 0, i13);
            System.arraycopy(this.f14409l, this.f14416s, iArr3, 0, i13);
            System.arraycopy(this.f14412o, this.f14416s, aVarArr, 0, i13);
            System.arraycopy(this.f14413p, this.f14416s, s0VarArr2, 0, i13);
            System.arraycopy(this.f14407j, this.f14416s, iArr, 0, i13);
            int i14 = this.f14416s;
            System.arraycopy(this.f14408k, 0, jArr2, i13, i14);
            System.arraycopy(this.f14411n, 0, jArr3, i13, i14);
            System.arraycopy(this.f14410m, 0, iArr2, i13, i14);
            System.arraycopy(this.f14409l, 0, iArr3, i13, i14);
            System.arraycopy(this.f14412o, 0, aVarArr, i13, i14);
            System.arraycopy(this.f14413p, 0, s0VarArr2, i13, i14);
            System.arraycopy(this.f14407j, 0, iArr, i13, i14);
            this.f14408k = jArr2;
            this.f14411n = jArr3;
            this.f14410m = iArr2;
            this.f14409l = iArr3;
            this.f14412o = aVarArr;
            this.f14413p = s0VarArr2;
            this.f14407j = iArr;
            this.f14416s = 0;
            this.f14406i = i11;
        }
    }

    private int i(long j6) {
        int i6 = this.f14414q;
        int iA = A(i6 - 1);
        while (i6 > this.f14417t && this.f14411n[iA] >= j6) {
            i6--;
            iA--;
            if (iA == -1) {
                iA = this.f14406i - 1;
            }
        }
        return i6;
    }

    private synchronized long j(long j6, boolean z5, boolean z6) {
        int i6;
        int i7 = this.f14414q;
        if (i7 != 0) {
            long[] jArr = this.f14411n;
            int i8 = this.f14416s;
            if (j6 >= jArr[i8]) {
                if (z6 && (i6 = this.f14417t) != i7) {
                    i7 = i6 + 1;
                }
                int iS = s(i8, i7, j6, z5);
                if (iS == -1) {
                    return -1L;
                }
                return m(iS);
            }
        }
        return -1L;
    }

    private synchronized long k() {
        int i6 = this.f14414q;
        if (i6 == 0) {
            return -1L;
        }
        return m(i6);
    }

    private long m(int i6) {
        this.f14419v = Math.max(this.f14419v, y(i6));
        int i7 = this.f14414q - i6;
        this.f14414q = i7;
        this.f14415r += i6;
        int i8 = this.f14416s + i6;
        this.f14416s = i8;
        int i9 = this.f14406i;
        if (i8 >= i9) {
            this.f14416s = i8 - i9;
        }
        int i10 = this.f14417t - i6;
        this.f14417t = i10;
        if (i10 < 0) {
            this.f14417t = 0;
        }
        if (i7 != 0) {
            return this.f14408k[this.f14416s];
        }
        int i11 = this.f14416s;
        if (i11 != 0) {
            i9 = i11;
        }
        int i12 = i9 - 1;
        return this.f14408k[i12] + ((long) this.f14409l[i12]);
    }

    private long q(int i6) {
        int iD = D() - i6;
        boolean z5 = false;
        com.google.android.exoplayer2.util.a.a(iD >= 0 && iD <= this.f14414q - this.f14417t);
        int i7 = this.f14414q - iD;
        this.f14414q = i7;
        this.f14420w = Math.max(this.f14419v, y(i7));
        if (iD == 0 && this.f14421x) {
            z5 = true;
        }
        this.f14421x = z5;
        int i8 = this.f14414q;
        if (i8 == 0) {
            return 0L;
        }
        int iA = A(i8 - 1);
        return this.f14408k[iA] + ((long) this.f14409l[iA]);
    }

    private int s(int i6, int i7, long j6, boolean z5) {
        int i8 = -1;
        for (int i9 = 0; i9 < i7 && this.f14411n[i6] <= j6; i9++) {
            if (!z5 || (this.f14410m[i6] & 1) != 0) {
                i8 = i9;
            }
            i6++;
            if (i6 == this.f14406i) {
                i6 = 0;
            }
        }
        return i8;
    }

    private long y(int i6) {
        long jMax = Long.MIN_VALUE;
        if (i6 == 0) {
            return Long.MIN_VALUE;
        }
        int iA = A(i6 - 1);
        for (int i7 = 0; i7 < i6; i7++) {
            jMax = Math.max(jMax, this.f14411n[iA]);
            if ((this.f14410m[iA] & 1) != 0) {
                break;
            }
            iA--;
            if (iA == -1) {
                iA = this.f14406i - 1;
            }
        }
        return jMax;
    }

    public final synchronized int B(long j6, boolean z5) {
        int iA = A(this.f14417t);
        if (E() && j6 >= this.f14411n[iA]) {
            if (j6 > this.f14420w && z5) {
                return this.f14414q - this.f14417t;
            }
            int iS = s(iA, this.f14414q - this.f14417t, j6, true);
            if (iS == -1) {
                return 0;
            }
            return iS;
        }
        return 0;
    }

    public final synchronized com.google.android.exoplayer2.s0 C() {
        return this.f14423z ? null : this.C;
    }

    public final int D() {
        return this.f14415r + this.f14414q;
    }

    protected final void F() {
        this.A = true;
    }

    public final synchronized boolean G() {
        return this.f14421x;
    }

    public synchronized boolean H(boolean z5) {
        com.google.android.exoplayer2.s0 s0Var;
        boolean z6 = true;
        if (E()) {
            int iA = A(this.f14417t);
            if (this.f14413p[iA] != this.f14404g) {
                return true;
            }
            return I(iA);
        }
        if (!z5 && !this.f14421x && ((s0Var = this.C) == null || s0Var == this.f14404g)) {
            z6 = false;
        }
        return z6;
    }

    public void J() throws m.a {
        com.google.android.exoplayer2.drm.m mVar = this.f14405h;
        if (mVar != null && mVar.getState() == 1) {
            throw ((m.a) com.google.android.exoplayer2.util.a.e(this.f14405h.f()));
        }
    }

    public final synchronized int L() {
        return E() ? this.f14407j[A(this.f14417t)] : this.E;
    }

    public void M() {
        o();
        Q();
    }

    public int N(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5, boolean z6) {
        int iO = O(t0Var, jVar, z5, z6, this.f14399b);
        if (iO == -4 && !jVar.isEndOfStream() && !jVar.i()) {
            this.f14398a.k(jVar, this.f14399b);
        }
        return iO;
    }

    public void P() {
        S(true);
        Q();
    }

    public final void R() {
        S(false);
    }

    public void S(boolean z5) {
        this.f14398a.l();
        this.f14414q = 0;
        this.f14415r = 0;
        this.f14416s = 0;
        this.f14417t = 0;
        this.f14422y = true;
        this.f14418u = Long.MIN_VALUE;
        this.f14419v = Long.MIN_VALUE;
        this.f14420w = Long.MIN_VALUE;
        this.f14421x = false;
        this.D = null;
        if (z5) {
            this.B = null;
            this.C = null;
            this.f14423z = true;
        }
    }

    public final synchronized boolean U(int i6) {
        T();
        int i7 = this.f14415r;
        if (i6 >= i7 && i6 <= this.f14414q + i7) {
            this.f14418u = Long.MIN_VALUE;
            this.f14417t = i6 - i7;
            return true;
        }
        return false;
    }

    public final synchronized boolean V(long j6, boolean z5) {
        T();
        int iA = A(this.f14417t);
        if (E() && j6 >= this.f14411n[iA] && (j6 <= this.f14420w || z5)) {
            int iS = s(iA, this.f14414q - this.f14417t, j6, true);
            if (iS == -1) {
                return false;
            }
            this.f14418u = j6;
            this.f14417t += iS;
            return true;
        }
        return false;
    }

    public final void W(long j6) {
        if (this.H != j6) {
            this.H = j6;
            F();
        }
    }

    public final void X(long j6) {
        this.f14418u = j6;
    }

    public final void Z(b bVar) {
        this.f14403f = bVar;
    }

    @Override // c1.a0
    public /* synthetic */ void a(com.google.android.exoplayer2.util.y yVar, int i6) {
        c1.z.b(this, yVar, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void a0(int i6) {
        boolean z5;
        if (i6 >= 0) {
            try {
                z5 = this.f14417t + i6 <= this.f14414q;
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.exoplayer2.util.a.a(z5);
        this.f14417t += i6;
    }

    @Override // c1.a0
    public /* synthetic */ int b(q2.h hVar, int i6, boolean z5) {
        return c1.z.a(this, hVar, i6, z5);
    }

    public final void b0(int i6) {
        this.E = i6;
    }

    @Override // c1.a0
    public final int c(q2.h hVar, int i6, boolean z5, int i7) {
        return this.f14398a.n(hVar, i6, z5);
    }

    public final void c0() {
        this.I = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    @Override // c1.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(long j6, int i6, int i7, int i8, a0.a aVar) {
        int i9;
        if (this.A) {
            e((com.google.android.exoplayer2.s0) com.google.android.exoplayer2.util.a.i(this.B));
        }
        int i10 = i6 & 1;
        boolean z5 = i10 != 0;
        if (this.f14422y) {
            if (!z5) {
                return;
            } else {
                this.f14422y = false;
            }
        }
        long j7 = this.H + j6;
        if (!this.F) {
            i9 = i6;
        } else {
            if (j7 < this.f14418u) {
                return;
            }
            if (i10 == 0) {
                if (!this.G) {
                    String strValueOf = String.valueOf(this.C);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 50);
                    sb.append("Overriding unexpected non-sync sample for format: ");
                    sb.append(strValueOf);
                    Log.w("SampleQueue", sb.toString());
                    this.G = true;
                }
                i9 = i6 | 1;
            }
        }
        if (this.I) {
            if (!z5 || !g(j7)) {
                return;
            } else {
                this.I = false;
            }
        }
        h(j7, i9, (this.f14398a.e() - ((long) i7)) - ((long) i8), i7, aVar);
    }

    @Override // c1.a0
    public final void e(com.google.android.exoplayer2.s0 s0Var) {
        com.google.android.exoplayer2.s0 s0VarT = t(s0Var);
        this.A = false;
        this.B = s0Var;
        boolean zY = Y(s0VarT);
        b bVar = this.f14403f;
        if (bVar == null || !zY) {
            return;
        }
        bVar.b(s0VarT);
    }

    @Override // c1.a0
    public final void f(com.google.android.exoplayer2.util.y yVar, int i6, int i7) {
        this.f14398a.o(yVar, i6);
    }

    public synchronized long l() {
        int i6 = this.f14417t;
        if (i6 == 0) {
            return -1L;
        }
        return m(i6);
    }

    public final void n(long j6, boolean z5, boolean z6) {
        this.f14398a.c(j(j6, z5, z6));
    }

    public final void o() {
        this.f14398a.c(k());
    }

    public final void p() {
        this.f14398a.c(l());
    }

    public final void r(int i6) {
        this.f14398a.d(q(i6));
    }

    protected com.google.android.exoplayer2.s0 t(com.google.android.exoplayer2.s0 s0Var) {
        return (this.H == 0 || s0Var.f4188r == Long.MAX_VALUE) ? s0Var : s0Var.e().i0(s0Var.f4188r + this.H).E();
    }

    public final int u() {
        return this.f14415r;
    }

    public final synchronized long v() {
        return this.f14414q == 0 ? Long.MIN_VALUE : this.f14411n[this.f14416s];
    }

    public final synchronized long w() {
        return this.f14420w;
    }

    public final synchronized long x() {
        return Math.max(this.f14419v, y(this.f14417t));
    }

    public final int z() {
        return this.f14415r + this.f14417t;
    }
}
