package com.google.android.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.common.collect.ImmutableList;
import defpackage.kz3;
import defpackage.lz3;
import defpackage.mf;
import defpackage.rc1;
import defpackage.u5;
import defpackage.x53;
import defpackage.z5;

/* JADX INFO: loaded from: classes3.dex */
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.b f9418a = new h2.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.d f9419b = new h2.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z5 f9420c;
    private final rc1 d;
    private long e;
    private int f;
    private boolean g;

    @Nullable
    private b1 h;

    @Nullable
    private b1 i;

    @Nullable
    private b1 j;
    private int k;

    @Nullable
    private Object l;
    private long m;

    public e1(z5 z5Var, rc1 rc1Var) {
        this.f9420c = z5Var;
        this.d = rc1Var;
    }

    private static o.b A(h2 h2Var, Object obj, long j, long j2, h2.d dVar, h2.b bVar) {
        h2Var.l(obj, bVar);
        h2Var.r(bVar.f9460c, dVar);
        int iF = h2Var.f(obj);
        Object objE = obj;
        while (bVar.d == 0 && bVar.f() > 0 && bVar.t(bVar.r()) && bVar.h(0L) == -1) {
            int i = iF + 1;
            if (iF >= dVar.p) {
                break;
            }
            h2Var.k(i, bVar, true);
            objE = mf.e(bVar.f9459b);
            iF = i;
        }
        h2Var.l(objE, bVar);
        int iH = bVar.h(j);
        return iH == -1 ? new o.b(objE, j2, bVar.g(j)) : new o.b(objE, iH, bVar.n(iH), j2);
    }

    private long C(h2 h2Var, Object obj) {
        int iF;
        int i = h2Var.l(obj, this.f9418a).f9460c;
        Object obj2 = this.l;
        if (obj2 != null && (iF = h2Var.f(obj2)) != -1 && h2Var.j(iF, this.f9418a).f9460c == i) {
            return this.m;
        }
        for (b1 b1VarJ = this.h; b1VarJ != null; b1VarJ = b1VarJ.j()) {
            if (b1VarJ.f9340b.equals(obj)) {
                return b1VarJ.f.f9347a.d;
            }
        }
        for (b1 b1VarJ2 = this.h; b1VarJ2 != null; b1VarJ2 = b1VarJ2.j()) {
            int iF2 = h2Var.f(b1VarJ2.f9340b);
            if (iF2 != -1 && h2Var.j(iF2, this.f9418a).f9460c == i) {
                return b1VarJ2.f.f9347a.d;
            }
        }
        long j = this.e;
        this.e = 1 + j;
        if (this.h == null) {
            this.l = obj;
            this.m = j;
        }
        return j;
    }

    private boolean E(h2 h2Var) {
        b1 b1VarJ = this.h;
        if (b1VarJ == null) {
            return true;
        }
        int iF = h2Var.f(b1VarJ.f9340b);
        while (true) {
            iF = h2Var.h(iF, this.f9418a, this.f9419b, this.f, this.g);
            while (b1VarJ.j() != null && !b1VarJ.f.g) {
                b1VarJ = b1VarJ.j();
            }
            b1 b1VarJ2 = b1VarJ.j();
            if (iF == -1 || b1VarJ2 == null || h2Var.f(b1VarJ2.f9340b) != iF) {
                break;
            }
            b1VarJ = b1VarJ2;
        }
        boolean z = z(b1VarJ);
        b1VarJ.f = r(h2Var, b1VarJ.f);
        return !z;
    }

    private boolean d(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    private boolean e(c1 c1Var, c1 c1Var2) {
        return c1Var.f9348b == c1Var2.f9348b && c1Var.f9347a.equals(c1Var2.f9347a);
    }

    @Nullable
    private c1 h(w1 w1Var) {
        return k(w1Var.f10251a, w1Var.f10252b, w1Var.f10253c, w1Var.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c1 i(h2 h2Var, b1 b1Var, long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        c1 c1Var = b1Var.f;
        long jL = (b1Var.l() + c1Var.e) - j;
        if (!c1Var.g) {
            o.b bVar = c1Var.f9347a;
            h2Var.l(bVar.f23244a, this.f9418a);
            if (!bVar.b()) {
                int iN = this.f9418a.n(bVar.e);
                boolean z = this.f9418a.t(bVar.e) && this.f9418a.k(bVar.e, iN) == 3;
                if (iN == this.f9418a.d(bVar.e) || z) {
                    return m(h2Var, bVar.f23244a, n(h2Var, bVar.f23244a, bVar.e), c1Var.e, bVar.d);
                }
                return l(h2Var, bVar.f23244a, bVar.e, iN, c1Var.e, bVar.d);
            }
            int i = bVar.f23245b;
            int iD = this.f9418a.d(i);
            if (iD == -1) {
                return null;
            }
            int iO = this.f9418a.o(i, bVar.f23246c);
            if (iO < iD) {
                return l(h2Var, bVar.f23244a, i, iO, c1Var.f9349c, bVar.d);
            }
            long jLongValue = c1Var.f9349c;
            if (jLongValue == -9223372036854775807L) {
                h2.d dVar = this.f9419b;
                h2.b bVar2 = this.f9418a;
                Pair<Object, Long> pairO = h2Var.o(dVar, bVar2, bVar2.f9460c, -9223372036854775807L, Math.max(0L, jL));
                if (pairO == null) {
                    return null;
                }
                jLongValue = ((Long) pairO.second).longValue();
            }
            return m(h2Var, bVar.f23244a, Math.max(n(h2Var, bVar.f23244a, bVar.f23245b), jLongValue), c1Var.f9349c, bVar.d);
        }
        int iH = h2Var.h(h2Var.f(c1Var.f9347a.f23244a), this.f9418a, this.f9419b, this.f, this.g);
        if (iH == -1) {
            return null;
        }
        int i2 = h2Var.k(iH, this.f9418a, true).f9460c;
        Object objE = mf.e(this.f9418a.f9459b);
        long j7 = c1Var.f9347a.d;
        if (h2Var.r(i2, this.f9419b).o == iH) {
            Pair<Object, Long> pairO2 = h2Var.o(this.f9419b, this.f9418a, i2, -9223372036854775807L, Math.max(0L, jL));
            if (pairO2 == null) {
                return null;
            }
            objE = pairO2.first;
            long jLongValue2 = ((Long) pairO2.second).longValue();
            b1 b1VarJ = b1Var.j();
            if (b1VarJ == null || !b1VarJ.f9340b.equals(objE)) {
                j6 = this.e;
                this.e = 1 + j6;
            } else {
                j6 = b1VarJ.f.f9347a.d;
            }
            j2 = jLongValue2;
            j3 = -9223372036854775807L;
            j7 = j6;
        } else {
            j2 = 0;
            j3 = 0;
        }
        o.b bVarA = A(h2Var, objE, j2, j7, this.f9419b, this.f9418a);
        if (j3 == -9223372036854775807L || c1Var.f9349c == -9223372036854775807L) {
            j4 = j2;
            j5 = j3;
        } else if (h2Var.l(c1Var.f9347a.f23244a, this.f9418a).f() > 0) {
            h2.b bVar3 = this.f9418a;
            boolean z2 = bVar3.t(bVar3.r());
            if (bVarA.b() && z2) {
                j5 = c1Var.f9349c;
                j4 = j2;
            } else {
                if (z2) {
                    j4 = c1Var.f9349c;
                }
                j5 = j3;
            }
        }
        return k(h2Var, bVarA, j5, j4);
    }

    @Nullable
    private c1 k(h2 h2Var, o.b bVar, long j, long j2) {
        h2Var.l(bVar.f23244a, this.f9418a);
        return bVar.b() ? l(h2Var, bVar.f23244a, bVar.f23245b, bVar.f23246c, j, bVar.d) : m(h2Var, bVar.f23244a, j2, j, bVar.d);
    }

    private c1 l(h2 h2Var, Object obj, int i, int i2, long j, long j2) {
        o.b bVar = new o.b(obj, i, i2, j2);
        long jE = h2Var.l(bVar.f23244a, this.f9418a).e(bVar.f23245b, bVar.f23246c);
        long j3 = i2 == this.f9418a.n(i) ? this.f9418a.j() : 0L;
        return new c1(bVar, (jE == -9223372036854775807L || j3 < jE) ? j3 : Math.max(0L, jE - 1), j, -9223372036854775807L, jE, this.f9418a.t(bVar.f23245b), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c1 m(h2 h2Var, Object obj, long j, long j2, long j3) {
        boolean z;
        long j4;
        long jI;
        long j5;
        long jMax = j;
        h2Var.l(obj, this.f9418a);
        int iG = this.f9418a.g(jMax);
        int i = 1;
        if (iG == -1) {
            if (this.f9418a.f() > 0) {
                h2.b bVar = this.f9418a;
                z = bVar.t(bVar.r());
            }
        } else {
            if (this.f9418a.t(iG)) {
                long jI2 = this.f9418a.i(iG);
                h2.b bVar2 = this.f9418a;
                if (jI2 == bVar2.d && bVar2.s(iG)) {
                    iG = -1;
                }
            }
        }
        o.b bVar3 = new o.b(obj, j3, iG);
        boolean zS = s(bVar3);
        boolean zU = u(h2Var, bVar3);
        boolean zT = t(h2Var, bVar3, zS);
        boolean z2 = iG != -1 && this.f9418a.t(iG);
        if (iG != -1) {
            jI = this.f9418a.i(iG);
        } else {
            if (!z) {
                j4 = -9223372036854775807L;
                j5 = (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) ? this.f9418a.d : j4;
                if (j5 != -9223372036854775807L && jMax >= j5) {
                    if (!zT && z) {
                        i = 0;
                    }
                    jMax = Math.max(0L, j5 - ((long) i));
                }
                return new c1(bVar3, jMax, j2, j4, j5, z2, zS, zU, zT);
            }
            jI = this.f9418a.d;
        }
        j4 = jI;
        if (j4 != -9223372036854775807L) {
        }
        if (j5 != -9223372036854775807L) {
            if (!zT) {
                i = 0;
            }
            jMax = Math.max(0L, j5 - ((long) i));
        }
        return new c1(bVar3, jMax, j2, j4, j5, z2, zS, zU, zT);
    }

    private long n(h2 h2Var, Object obj, int i) {
        h2Var.l(obj, this.f9418a);
        long jI = this.f9418a.i(i);
        return jI == Long.MIN_VALUE ? this.f9418a.d : jI + this.f9418a.l(i);
    }

    private boolean s(o.b bVar) {
        return !bVar.b() && bVar.e == -1;
    }

    private boolean t(h2 h2Var, o.b bVar, boolean z) {
        int iF = h2Var.f(bVar.f23244a);
        return !h2Var.r(h2Var.j(iF, this.f9418a).f9460c, this.f9419b).i && h2Var.v(iF, this.f9418a, this.f9419b, this.f, this.g) && z;
    }

    private boolean u(h2 h2Var, o.b bVar) {
        if (s(bVar)) {
            return h2Var.r(h2Var.l(bVar.f23244a, this.f9418a).f9460c, this.f9419b).p == h2Var.f(bVar.f23244a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(ImmutableList.a aVar, o.b bVar) {
        this.f9420c.C(aVar.l(), bVar);
    }

    private void x() {
        final ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (b1 b1VarJ = this.h; b1VarJ != null; b1VarJ = b1VarJ.j()) {
            aVarBuilder.a(b1VarJ.f.f9347a);
        }
        b1 b1Var = this.i;
        final o.b bVar = b1Var == null ? null : b1Var.f.f9347a;
        this.d.i(new Runnable() { // from class: com.google.android.exoplayer2.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f9355a.w(aVarBuilder, bVar);
            }
        });
    }

    public o.b B(h2 h2Var, Object obj, long j) {
        long jC = C(h2Var, obj);
        h2Var.l(obj, this.f9418a);
        h2Var.r(this.f9418a.f9460c, this.f9419b);
        boolean z = false;
        for (int iF = h2Var.f(obj); iF >= this.f9419b.o; iF--) {
            h2Var.k(iF, this.f9418a, true);
            boolean z2 = this.f9418a.f() > 0;
            z |= z2;
            h2.b bVar = this.f9418a;
            if (bVar.h(bVar.d) != -1) {
                obj = mf.e(this.f9418a.f9459b);
            }
            if (z && (!z2 || this.f9418a.d != 0)) {
                break;
            }
        }
        return A(h2Var, obj, j, jC, this.f9419b, this.f9418a);
    }

    public boolean D() {
        b1 b1Var = this.j;
        return b1Var == null || (!b1Var.f.i && b1Var.q() && this.j.f.e != -9223372036854775807L && this.k < 100);
    }

    public boolean F(h2 h2Var, long j, long j2) {
        c1 c1VarR;
        b1 b1VarJ = this.h;
        b1 b1Var = null;
        while (b1VarJ != null) {
            c1 c1Var = b1VarJ.f;
            if (b1Var == null) {
                c1VarR = r(h2Var, c1Var);
            } else {
                c1 c1VarI = i(h2Var, b1Var, j);
                if (c1VarI == null) {
                    return !z(b1Var);
                }
                if (!e(c1Var, c1VarI)) {
                    return !z(b1Var);
                }
                c1VarR = c1VarI;
            }
            b1VarJ.f = c1VarR.a(c1Var.f9349c);
            if (!d(c1Var.e, c1VarR.e)) {
                b1VarJ.A();
                long j3 = c1VarR.e;
                return (z(b1VarJ) || (b1VarJ == this.i && !b1VarJ.f.f && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : b1VarJ.z(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : b1VarJ.z(j3)) ? 0 : -1)) >= 0))) ? false : true;
            }
            b1Var = b1VarJ;
            b1VarJ = b1VarJ.j();
        }
        return true;
    }

    public boolean G(h2 h2Var, int i) {
        this.f = i;
        return E(h2Var);
    }

    public boolean H(h2 h2Var, boolean z) {
        this.g = z;
        return E(h2Var);
    }

    @Nullable
    public b1 b() {
        b1 b1Var = this.h;
        if (b1Var == null) {
            return null;
        }
        if (b1Var == this.i) {
            this.i = b1Var.j();
        }
        this.h.t();
        int i = this.k - 1;
        this.k = i;
        if (i == 0) {
            this.j = null;
            b1 b1Var2 = this.h;
            this.l = b1Var2.f9340b;
            this.m = b1Var2.f.f9347a.d;
        }
        this.h = this.h.j();
        x();
        return this.h;
    }

    public b1 c() {
        b1 b1Var = this.i;
        mf.g((b1Var == null || b1Var.j() == null) ? false : true);
        this.i = this.i.j();
        x();
        return this.i;
    }

    public void f() {
        if (this.k == 0) {
            return;
        }
        b1 b1VarJ = (b1) mf.i(this.h);
        this.l = b1VarJ.f9340b;
        this.m = b1VarJ.f.f9347a.d;
        while (b1VarJ != null) {
            b1VarJ.t();
            b1VarJ = b1VarJ.j();
        }
        this.h = null;
        this.j = null;
        this.i = null;
        this.k = 0;
        x();
    }

    public b1 g(x53[] x53VarArr, kz3 kz3Var, u5 u5Var, t1 t1Var, c1 c1Var, lz3 lz3Var) {
        b1 b1Var = this.j;
        b1 b1Var2 = new b1(x53VarArr, b1Var == null ? 1000000000000L : (b1Var.l() + this.j.f.e) - c1Var.f9348b, kz3Var, u5Var, t1Var, c1Var, lz3Var);
        b1 b1Var3 = this.j;
        if (b1Var3 != null) {
            b1Var3.w(b1Var2);
        } else {
            this.h = b1Var2;
            this.i = b1Var2;
        }
        this.l = null;
        this.j = b1Var2;
        this.k++;
        x();
        return b1Var2;
    }

    @Nullable
    public b1 j() {
        return this.j;
    }

    @Nullable
    public c1 o(long j, w1 w1Var) {
        b1 b1Var = this.j;
        return b1Var == null ? h(w1Var) : i(w1Var.f10251a, b1Var, j);
    }

    @Nullable
    public b1 p() {
        return this.h;
    }

    @Nullable
    public b1 q() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c1 r(h2 h2Var, c1 c1Var) {
        long jM;
        long j;
        boolean zT;
        int i;
        o.b bVar = c1Var.f9347a;
        boolean zS = s(bVar);
        boolean zU = u(h2Var, bVar);
        boolean zT2 = t(h2Var, bVar, zS);
        h2Var.l(c1Var.f9347a.f23244a, this.f9418a);
        long jI = (bVar.b() || (i = bVar.e) == -1) ? -9223372036854775807L : this.f9418a.i(i);
        if (bVar.b()) {
            jM = this.f9418a.e(bVar.f23245b, bVar.f23246c);
        } else {
            if (jI != -9223372036854775807L && jI != Long.MIN_VALUE) {
                j = jI;
                if (bVar.b()) {
                    int i2 = bVar.e;
                    zT = i2 != -1 && this.f9418a.t(i2);
                } else {
                    zT = this.f9418a.t(bVar.f23245b);
                }
                return new c1(bVar, c1Var.f9348b, c1Var.f9349c, jI, j, zT, zS, zU, zT2);
            }
            jM = this.f9418a.m();
        }
        j = jM;
        if (bVar.b()) {
        }
        return new c1(bVar, c1Var.f9348b, c1Var.f9349c, jI, j, zT, zS, zU, zT2);
    }

    public boolean v(com.google.android.exoplayer2.source.n nVar) {
        b1 b1Var = this.j;
        return b1Var != null && b1Var.f9339a == nVar;
    }

    public void y(long j) {
        b1 b1Var = this.j;
        if (b1Var != null) {
            b1Var.s(j);
        }
    }

    public boolean z(b1 b1Var) {
        boolean z = false;
        mf.g(b1Var != null);
        if (b1Var.equals(this.j)) {
            return false;
        }
        this.j = b1Var;
        while (b1Var.j() != null) {
            b1Var = b1Var.j();
            if (b1Var == this.i) {
                this.i = this.h;
                z = true;
            }
            b1Var.t();
            this.k--;
        }
        this.j.w(null);
        x();
        return z;
    }
}
