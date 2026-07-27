package com.google.android.exoplayer2.source;

import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.drm.i;
import com.google.android.exoplayer2.source.a0;
import com.google.android.exoplayer2.v0;
import defpackage.bz3;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.eb2;
import defpackage.mf;
import defpackage.p54;
import defpackage.t70;
import defpackage.u5;
import defpackage.v20;
import defpackage.w11;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a0 implements cz3 {

    @Nullable
    private v0 A;

    @Nullable
    private v0 B;
    private int C;
    private boolean D;
    private boolean E;
    private long F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f9683a;

    @Nullable
    private final com.google.android.exoplayer2.drm.i d;

    @Nullable
    private final h.a e;

    @Nullable
    private d f;

    @Nullable
    private v0 g;

    @Nullable
    private DrmSession h;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean w;
    private boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9684b = new b();
    private int i = 1000;
    private int[] j = new int[1000];
    private long[] k = new long[1000];
    private long[] n = new long[1000];
    private int[] m = new int[1000];
    private int[] l = new int[1000];
    private cz3.a[] o = new cz3.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0<c> f9685c = new e0<>(new v20() { // from class: com.google.android.exoplayer2.source.z
        @Override // defpackage.v20
        public final void accept(Object obj) {
            a0.L((a0.c) obj);
        }
    });
    private long t = Long.MIN_VALUE;
    private long u = Long.MIN_VALUE;
    private long v = Long.MIN_VALUE;
    private boolean y = true;
    private boolean x = true;

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f9687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public cz3.a f9688c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v0 f9689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i.b f9690b;

        private c(v0 v0Var, i.b bVar) {
            this.f9689a = v0Var;
            this.f9690b = bVar;
        }
    }

    public interface d {
        void a(v0 v0Var);
    }

    protected a0(u5 u5Var, @Nullable com.google.android.exoplayer2.drm.i iVar, @Nullable h.a aVar) {
        this.d = iVar;
        this.e = aVar;
        this.f9683a = new y(u5Var);
    }

    private long B(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iD = D(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iD]);
            if ((this.m[iD] & 1) != 0) {
                break;
            }
            iD--;
            if (iD == -1) {
                iD = this.i - 1;
            }
        }
        return jMax;
    }

    private int D(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    private boolean H() {
        return this.s != this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(c cVar) {
        cVar.f9690b.release();
    }

    private boolean M(int i) {
        DrmSession drmSession = this.h;
        return drmSession == null || drmSession.getState() == 4 || ((this.m[i] & 1073741824) == 0 && this.h.d());
    }

    private void O(v0 v0Var, w11 w11Var) {
        v0 v0Var2 = this.g;
        boolean z = v0Var2 == null;
        DrmInitData drmInitData = z ? null : v0Var2.o;
        this.g = v0Var;
        DrmInitData drmInitData2 = v0Var.o;
        com.google.android.exoplayer2.drm.i iVar = this.d;
        w11Var.f27270b = iVar != null ? v0Var.c(iVar.a(v0Var)) : v0Var;
        w11Var.f27269a = this.h;
        if (this.d == null) {
            return;
        }
        if (z || !p54.c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.h;
            DrmSession drmSessionC = this.d.c(this.e, v0Var);
            this.h = drmSessionC;
            w11Var.f27269a = drmSessionC;
            if (drmSession != null) {
                drmSession.b(this.e);
            }
        }
    }

    private synchronized int P(w11 w11Var, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, b bVar) {
        decoderInputBuffer.d = false;
        if (!H()) {
            if (!z2 && !this.w) {
                v0 v0Var = this.B;
                if (v0Var == null || (!z && v0Var == this.g)) {
                    return -3;
                }
                O((v0) mf.e(v0Var), w11Var);
                return -5;
            }
            decoderInputBuffer.o(4);
            return -4;
        }
        v0 v0Var2 = this.f9685c.e(C()).f9689a;
        if (!z && v0Var2 == this.g) {
            int iD = D(this.s);
            if (!M(iD)) {
                decoderInputBuffer.d = true;
                return -3;
            }
            decoderInputBuffer.o(this.m[iD]);
            long j = this.n[iD];
            decoderInputBuffer.e = j;
            if (j < this.t) {
                decoderInputBuffer.f(Integer.MIN_VALUE);
            }
            bVar.f9686a = this.l[iD];
            bVar.f9687b = this.k[iD];
            bVar.f9688c = this.o[iD];
            return -4;
        }
        O(v0Var2, w11Var);
        return -5;
    }

    private void U() {
        DrmSession drmSession = this.h;
        if (drmSession != null) {
            drmSession.b(this.e);
            this.h = null;
            this.g = null;
        }
    }

    private synchronized void X() {
        this.s = 0;
        this.f9683a.o();
    }

    private synchronized boolean c0(v0 v0Var) {
        this.y = false;
        if (p54.c(v0Var, this.B)) {
            return false;
        }
        if (this.f9685c.g() || !this.f9685c.f().f9689a.equals(v0Var)) {
            this.B = v0Var;
        } else {
            this.B = this.f9685c.f().f9689a;
        }
        v0 v0Var2 = this.B;
        this.D = eb2.a(v0Var2.l, v0Var2.i);
        this.E = false;
        return true;
    }

    private synchronized boolean h(long j) {
        if (this.p == 0) {
            return j > this.u;
        }
        if (A() >= j) {
            return false;
        }
        t(this.q + j(j));
        return true;
    }

    private synchronized void i(long j, int i, long j2, int i2, @Nullable cz3.a aVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int iD = D(i3 - 1);
            mf.a(this.k[iD] + ((long) this.l[iD]) <= j2);
        }
        this.w = (536870912 & i) != 0;
        this.v = Math.max(this.v, j);
        int iD2 = D(this.p);
        this.n[iD2] = j;
        this.k[iD2] = j2;
        this.l[iD2] = i2;
        this.m[iD2] = i;
        this.o[iD2] = aVar;
        this.j[iD2] = this.C;
        if (this.f9685c.g() || !this.f9685c.f().f9689a.equals(this.B)) {
            com.google.android.exoplayer2.drm.i iVar = this.d;
            this.f9685c.a(G(), new c((v0) mf.e(this.B), iVar != null ? iVar.d(this.e, this.B) : i.b.f9403a));
        }
        int i4 = this.p + 1;
        this.p = i4;
        int i5 = this.i;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            int[] iArr = new int[i6];
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            cz3.a[] aVarArr = new cz3.a[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr, 0, i8);
            System.arraycopy(this.n, this.r, jArr2, 0, i8);
            System.arraycopy(this.m, this.r, iArr2, 0, i8);
            System.arraycopy(this.l, this.r, iArr3, 0, i8);
            System.arraycopy(this.o, this.r, aVarArr, 0, i8);
            System.arraycopy(this.j, this.r, iArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr, i8, i9);
            System.arraycopy(this.n, 0, jArr2, i8, i9);
            System.arraycopy(this.m, 0, iArr2, i8, i9);
            System.arraycopy(this.l, 0, iArr3, i8, i9);
            System.arraycopy(this.o, 0, aVarArr, i8, i9);
            System.arraycopy(this.j, 0, iArr, i8, i9);
            this.k = jArr;
            this.n = jArr2;
            this.m = iArr2;
            this.l = iArr3;
            this.o = aVarArr;
            this.j = iArr;
            this.r = 0;
            this.i = i6;
        }
    }

    private int j(long j) {
        int i = this.p;
        int iD = D(i - 1);
        while (i > this.s && this.n[iD] >= j) {
            i--;
            iD--;
            if (iD == -1) {
                iD = this.i - 1;
            }
        }
        return i;
    }

    public static a0 k(u5 u5Var, com.google.android.exoplayer2.drm.i iVar, h.a aVar) {
        return new a0(u5Var, (com.google.android.exoplayer2.drm.i) mf.e(iVar), (h.a) mf.e(aVar));
    }

    public static a0 l(u5 u5Var) {
        return new a0(u5Var, null, null);
    }

    private synchronized long m(long j, boolean z, boolean z2) {
        int i;
        int i2 = this.p;
        if (i2 != 0) {
            long[] jArr = this.n;
            int i3 = this.r;
            if (j >= jArr[i3]) {
                if (z2 && (i = this.s) != i2) {
                    i2 = i + 1;
                }
                int iV = v(i3, i2, j, z);
                if (iV == -1) {
                    return -1L;
                }
                return p(iV);
            }
        }
        return -1L;
    }

    private synchronized long n() {
        int i = this.p;
        if (i == 0) {
            return -1L;
        }
        return p(i);
    }

    @GuardedBy("this")
    private long p(int i) {
        this.u = Math.max(this.u, B(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        if (i5 < 0) {
            this.s = 0;
        }
        this.f9685c.d(i2);
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i6 = this.r;
        if (i6 == 0) {
            i6 = this.i;
        }
        int i7 = i6 - 1;
        return this.k[i7] + ((long) this.l[i7]);
    }

    private long t(int i) {
        int iG = G() - i;
        boolean z = false;
        mf.a(iG >= 0 && iG <= this.p - this.s);
        int i2 = this.p - iG;
        this.p = i2;
        this.v = Math.max(this.u, B(i2));
        if (iG == 0 && this.w) {
            z = true;
        }
        this.w = z;
        this.f9685c.c(i);
        int i3 = this.p;
        if (i3 == 0) {
            return 0L;
        }
        int iD = D(i3 - 1);
        return this.k[iD] + ((long) this.l[iD]);
    }

    private int v(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                return i3;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public final synchronized long A() {
        return Math.max(this.u, B(this.s));
    }

    public final int C() {
        return this.q + this.s;
    }

    public final synchronized int E(long j, boolean z) {
        int iD = D(this.s);
        if (H() && j >= this.n[iD]) {
            if (j > this.v && z) {
                return this.p - this.s;
            }
            int iV = v(iD, this.p - this.s, j, true);
            if (iV == -1) {
                return 0;
            }
            return iV;
        }
        return 0;
    }

    @Nullable
    public final synchronized v0 F() {
        return this.y ? null : this.B;
    }

    public final int G() {
        return this.q + this.p;
    }

    protected final void I() {
        this.z = true;
    }

    public final synchronized boolean J() {
        return this.w;
    }

    @CallSuper
    public synchronized boolean K(boolean z) {
        v0 v0Var;
        boolean z2 = true;
        if (H()) {
            if (this.f9685c.e(C()).f9689a != this.g) {
                return true;
            }
            return M(D(this.s));
        }
        if (!z && !this.w && ((v0Var = this.B) == null || v0Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    @CallSuper
    public void N() throws IOException {
        DrmSession drmSession = this.h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) mf.e(this.h.getError()));
        }
    }

    public final synchronized int Q() {
        return H() ? this.j[D(this.s)] : this.C;
    }

    @CallSuper
    public void R() {
        r();
        U();
    }

    @CallSuper
    public int S(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i, boolean z) {
        int iP = P(w11Var, decoderInputBuffer, (i & 2) != 0, z, this.f9684b);
        if (iP == -4 && !decoderInputBuffer.l()) {
            boolean z2 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z2) {
                    this.f9683a.f(decoderInputBuffer, this.f9684b);
                } else {
                    this.f9683a.m(decoderInputBuffer, this.f9684b);
                }
            }
            if (!z2) {
                this.s++;
            }
        }
        return iP;
    }

    @CallSuper
    public void T() {
        W(true);
        U();
    }

    public final void V() {
        W(false);
    }

    @CallSuper
    public void W(boolean z) {
        this.f9683a.n();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        this.f9685c.b();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
        }
    }

    public final synchronized boolean Y(int i) {
        X();
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    public final synchronized boolean Z(long j, boolean z) {
        X();
        int iD = D(this.s);
        if (H() && j >= this.n[iD] && (j <= this.v || z)) {
            int iV = v(iD, this.p - this.s, j, true);
            if (iV == -1) {
                return false;
            }
            this.t = j;
            this.s += iV;
            return true;
        }
        return false;
    }

    @Override // defpackage.cz3
    public /* synthetic */ void a(cq2 cq2Var, int i) {
        bz3.b(this, cq2Var, i);
    }

    public final void a0(long j) {
        if (this.F != j) {
            this.F = j;
            I();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // defpackage.cz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable cz3.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.z
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.v0 r0 = r8.A
            java.lang.Object r0 = defpackage.mf.i(r0)
            com.google.android.exoplayer2.v0 r0 = (com.google.android.exoplayer2.v0) r0
            r11.d(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            boolean r4 = r8.x
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.x = r1
        L22:
            long r4 = r8.F
            long r4 = r4 + r12
            boolean r6 = r8.D
            if (r6 == 0) goto L54
            long r6 = r8.t
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L54
            boolean r0 = r8.E
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.append(r6)
            com.google.android.exoplayer2.v0 r6 = r8.B
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            defpackage.yy1.i(r6, r0)
            r8.E = r2
        L50:
            r0 = r14 | 1
            r6 = r0
            goto L55
        L54:
            r6 = r14
        L55:
            boolean r0 = r8.G
            if (r0 == 0) goto L66
            if (r3 == 0) goto L65
            boolean r0 = r11.h(r4)
            if (r0 != 0) goto L62
            goto L65
        L62:
            r8.G = r1
            goto L66
        L65:
            return
        L66:
            com.google.android.exoplayer2.source.y r0 = r8.f9683a
            long r0 = r0.e()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.i(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.a0.b(long, int, int, int, cz3$a):void");
    }

    public final void b0(long j) {
        this.t = j;
    }

    @Override // defpackage.cz3
    public final void c(cq2 cq2Var, int i, int i2) {
        this.f9683a.q(cq2Var, i);
    }

    @Override // defpackage.cz3
    public final void d(v0 v0Var) {
        v0 v0VarW = w(v0Var);
        this.z = false;
        this.A = v0Var;
        boolean zC0 = c0(v0VarW);
        d dVar = this.f;
        if (dVar == null || !zC0) {
            return;
        }
        dVar.a(v0VarW);
    }

    public final void d0(@Nullable d dVar) {
        this.f = dVar;
    }

    @Override // defpackage.cz3
    public /* synthetic */ int e(t70 t70Var, int i, boolean z) {
        return bz3.a(this, t70Var, i, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void e0(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.p     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            defpackage.mf.a(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.s     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.s = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.a0.e0(int):void");
    }

    @Override // defpackage.cz3
    public final int f(t70 t70Var, int i, boolean z, int i2) throws IOException {
        return this.f9683a.p(t70Var, i, z);
    }

    public final void f0(int i) {
        this.C = i;
    }

    public final void g0() {
        this.G = true;
    }

    public synchronized long o() {
        int i = this.s;
        if (i == 0) {
            return -1L;
        }
        return p(i);
    }

    public final void q(long j, boolean z, boolean z2) {
        this.f9683a.b(m(j, z, z2));
    }

    public final void r() {
        this.f9683a.b(n());
    }

    public final void s() {
        this.f9683a.b(o());
    }

    public final void u(int i) {
        this.f9683a.c(t(i));
    }

    @CallSuper
    protected v0 w(v0 v0Var) {
        return (this.F == 0 || v0Var.p == LocationRequestCompat.PASSIVE_INTERVAL) ? v0Var : v0Var.b().k0(v0Var.p + this.F).G();
    }

    public final int x() {
        return this.q;
    }

    public final synchronized long y() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long z() {
        return this.v;
    }
}
