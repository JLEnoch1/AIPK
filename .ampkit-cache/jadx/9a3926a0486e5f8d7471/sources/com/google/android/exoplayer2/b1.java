package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.y1;
import com.google.common.collect.y;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y1.b f3688a = new y1.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y1.c f3689b = new y1.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y0.a f3690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f3691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private y0 f3695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y0 f3696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y0 f3697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Object f3699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f3700m;

    public b1(y0.a aVar, Handler handler) {
        this.f3690c = aVar;
        this.f3691d = handler;
    }

    private static v.a A(y1 y1Var, Object obj, long j6, long j7, y1.b bVar) {
        y1Var.h(obj, bVar);
        int iD = bVar.d(j6);
        return iD == -1 ? new v.a(obj, j7, bVar.c(j6)) : new v.a(obj, iD, bVar.h(iD), j7);
    }

    private long B(y1 y1Var, Object obj) {
        int iB;
        int i6 = y1Var.h(obj, this.f3688a).f4957c;
        Object obj2 = this.f3699l;
        if (obj2 != null && (iB = y1Var.b(obj2)) != -1 && y1Var.f(iB, this.f3688a).f4957c == i6) {
            return this.f3700m;
        }
        y0 y0VarJ = this.f3695h;
        while (true) {
            if (y0VarJ == null) {
                y0VarJ = this.f3695h;
                while (y0VarJ != null) {
                    int iB2 = y1Var.b(y0VarJ.f4940b);
                    if (iB2 == -1 || y1Var.f(iB2, this.f3688a).f4957c != i6) {
                        y0VarJ = y0VarJ.j();
                    }
                }
                long j6 = this.f3692e;
                this.f3692e = 1 + j6;
                if (this.f3695h == null) {
                    this.f3699l = obj;
                    this.f3700m = j6;
                }
                return j6;
            }
            if (y0VarJ.f4940b.equals(obj)) {
                break;
            }
            y0VarJ = y0VarJ.j();
        }
        return y0VarJ.f4944f.f4980a.f14467d;
    }

    private boolean D(y1 y1Var) {
        y0 y0VarJ = this.f3695h;
        if (y0VarJ == null) {
            return true;
        }
        int iB = y1Var.b(y0VarJ.f4940b);
        while (true) {
            iB = y1Var.d(iB, this.f3688a, this.f3689b, this.f3693f, this.f3694g);
            while (y0VarJ.j() != null && !y0VarJ.f4944f.f4985f) {
                y0VarJ = y0VarJ.j();
            }
            y0 y0VarJ2 = y0VarJ.j();
            if (iB == -1 || y0VarJ2 == null || y1Var.b(y0VarJ2.f4940b) != iB) {
                break;
            }
            y0VarJ = y0VarJ2;
        }
        boolean zY = y(y0VarJ);
        y0VarJ.f4944f = q(y1Var, y0VarJ.f4944f);
        return !zY;
    }

    private boolean d(long j6, long j7) {
        return j6 == -9223372036854775807L || j6 == j7;
    }

    private boolean e(z0 z0Var, z0 z0Var2) {
        return z0Var.f4981b == z0Var2.f4981b && z0Var.f4980a.equals(z0Var2.f4980a);
    }

    private z0 h(g1 g1Var) {
        return k(g1Var.f3888a, g1Var.f3889b, g1Var.f3890c, g1Var.f3903p);
    }

    private z0 i(y1 y1Var, y0 y0Var, long j6) {
        long j7;
        z0 z0Var = y0Var.f4944f;
        long jL = (y0Var.l() + z0Var.f4984e) - j6;
        if (z0Var.f4985f) {
            long j8 = 0;
            int iD = y1Var.d(y1Var.b(z0Var.f4980a.f14464a), this.f3688a, this.f3689b, this.f3693f, this.f3694g);
            if (iD == -1) {
                return null;
            }
            int i6 = y1Var.g(iD, this.f3688a, true).f4957c;
            Object obj = this.f3688a.f4956b;
            long j9 = z0Var.f4980a.f14467d;
            if (y1Var.m(i6, this.f3689b).f4974l == iD) {
                Pair pairK = y1Var.k(this.f3689b, this.f3688a, i6, -9223372036854775807L, Math.max(0L, jL));
                if (pairK == null) {
                    return null;
                }
                obj = pairK.first;
                long jLongValue = ((Long) pairK.second).longValue();
                y0 y0VarJ = y0Var.j();
                if (y0VarJ == null || !y0VarJ.f4940b.equals(obj)) {
                    j9 = this.f3692e;
                    this.f3692e = 1 + j9;
                } else {
                    j9 = y0VarJ.f4944f.f4980a.f14467d;
                }
                j7 = jLongValue;
                j8 = -9223372036854775807L;
            } else {
                j7 = 0;
            }
            return k(y1Var, A(y1Var, obj, j7, j9, this.f3688a), j8, j7);
        }
        v.a aVar = z0Var.f4980a;
        y1Var.h(aVar.f14464a, this.f3688a);
        if (!aVar.b()) {
            int iD2 = this.f3688a.d(z0Var.f4983d);
            if (iD2 == -1) {
                Object obj2 = aVar.f14464a;
                long j10 = z0Var.f4984e;
                return m(y1Var, obj2, j10, j10, aVar.f14467d);
            }
            int iH = this.f3688a.h(iD2);
            if (this.f3688a.l(iD2, iH)) {
                return l(y1Var, aVar.f14464a, iD2, iH, z0Var.f4984e, aVar.f14467d);
            }
            return null;
        }
        int i7 = aVar.f14465b;
        int iA = this.f3688a.a(i7);
        if (iA == -1) {
            return null;
        }
        int i8 = this.f3688a.i(i7, aVar.f14466c);
        if (i8 < iA) {
            if (this.f3688a.l(i7, i8)) {
                return l(y1Var, aVar.f14464a, i7, i8, z0Var.f4982c, aVar.f14467d);
            }
            return null;
        }
        long jLongValue2 = z0Var.f4982c;
        if (jLongValue2 == -9223372036854775807L) {
            y1.c cVar = this.f3689b;
            y1.b bVar = this.f3688a;
            Pair pairK2 = y1Var.k(cVar, bVar, bVar.f4957c, -9223372036854775807L, Math.max(0L, jL));
            if (pairK2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairK2.second).longValue();
        }
        return m(y1Var, aVar.f14464a, jLongValue2, z0Var.f4982c, aVar.f14467d);
    }

    private z0 k(y1 y1Var, v.a aVar, long j6, long j7) {
        y1Var.h(aVar.f14464a, this.f3688a);
        if (!aVar.b()) {
            return m(y1Var, aVar.f14464a, j7, j6, aVar.f14467d);
        }
        if (this.f3688a.l(aVar.f14465b, aVar.f14466c)) {
            return l(y1Var, aVar.f14464a, aVar.f14465b, aVar.f14466c, j6, aVar.f14467d);
        }
        return null;
    }

    private z0 l(y1 y1Var, Object obj, int i6, int i7, long j6, long j7) {
        v.a aVar = new v.a(obj, i6, i7, j7);
        long jB = y1Var.h(aVar.f14464a, this.f3688a).b(aVar.f14465b, aVar.f14466c);
        long jF = i7 == this.f3688a.h(i6) ? this.f3688a.f() : 0L;
        return new z0(aVar, (jB == -9223372036854775807L || jF < jB) ? jF : Math.max(0L, jB - 1), j6, -9223372036854775807L, jB, false, false, false);
    }

    private z0 m(y1 y1Var, Object obj, long j6, long j7, long j8) {
        long jMax = j6;
        y1Var.h(obj, this.f3688a);
        int iC = this.f3688a.c(jMax);
        v.a aVar = new v.a(obj, j8, iC);
        boolean zR = r(aVar);
        boolean zT = t(y1Var, aVar);
        boolean zS = s(y1Var, aVar, zR);
        long jE = iC != -1 ? this.f3688a.e(iC) : -9223372036854775807L;
        long j9 = (jE == -9223372036854775807L || jE == Long.MIN_VALUE) ? this.f3688a.f4958d : jE;
        if (j9 != -9223372036854775807L && jMax >= j9) {
            jMax = Math.max(0L, j9 - 1);
        }
        return new z0(aVar, jMax, j7, jE, j9, zR, zT, zS);
    }

    private boolean r(v.a aVar) {
        return !aVar.b() && aVar.f14468e == -1;
    }

    private boolean s(y1 y1Var, v.a aVar, boolean z5) {
        int iB = y1Var.b(aVar.f14464a);
        return !y1Var.m(y1Var.f(iB, this.f3688a).f4957c, this.f3689b).f4971i && y1Var.q(iB, this.f3688a, this.f3689b, this.f3693f, this.f3694g) && z5;
    }

    private boolean t(y1 y1Var, v.a aVar) {
        if (r(aVar)) {
            return y1Var.m(y1Var.h(aVar.f14464a, this.f3688a).f4957c, this.f3689b).f4975m == y1Var.b(aVar.f14464a);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(y.a aVar, v.a aVar2) {
        this.f3690c.g0(aVar.j(), aVar2);
    }

    private void w() {
        if (this.f3690c != null) {
            final y.a aVarBuilder = com.google.common.collect.y.builder();
            for (y0 y0VarJ = this.f3695h; y0VarJ != null; y0VarJ = y0VarJ.j()) {
                aVarBuilder.a(y0VarJ.f4944f.f4980a);
            }
            y0 y0Var = this.f3696i;
            final v.a aVar = y0Var == null ? null : y0Var.f4944f.f4980a;
            this.f3691d.post(new Runnable() { // from class: com.google.android.exoplayer2.a1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3433a.v(aVarBuilder, aVar);
                }
            });
        }
    }

    public boolean C() {
        y0 y0Var = this.f3697j;
        return y0Var == null || (!y0Var.f4944f.f4987h && y0Var.q() && this.f3697j.f4944f.f4984e != -9223372036854775807L && this.f3698k < 100);
    }

    public boolean E(y1 y1Var, long j6, long j7) {
        z0 z0VarQ;
        y0 y0VarJ = this.f3695h;
        y0 y0Var = null;
        while (y0VarJ != null) {
            z0 z0Var = y0VarJ.f4944f;
            if (y0Var != null) {
                z0 z0VarI = i(y1Var, y0Var, j6);
                if (z0VarI != null && e(z0Var, z0VarI)) {
                    z0VarQ = z0VarI;
                }
                return !y(y0Var);
            }
            z0VarQ = q(y1Var, z0Var);
            y0VarJ.f4944f = z0VarQ.a(z0Var.f4982c);
            if (!d(z0Var.f4984e, z0VarQ.f4984e)) {
                long j8 = z0VarQ.f4984e;
                return (y(y0VarJ) || (y0VarJ == this.f3696i && ((j7 > Long.MIN_VALUE ? 1 : (j7 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j7 > ((j8 > (-9223372036854775807L) ? 1 : (j8 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : y0VarJ.z(j8)) ? 1 : (j7 == ((j8 > (-9223372036854775807L) ? 1 : (j8 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : y0VarJ.z(j8)) ? 0 : -1)) >= 0))) ? false : true;
            }
            y0Var = y0VarJ;
            y0VarJ = y0VarJ.j();
        }
        return true;
    }

    public boolean F(y1 y1Var, int i6) {
        this.f3693f = i6;
        return D(y1Var);
    }

    public boolean G(y1 y1Var, boolean z5) {
        this.f3694g = z5;
        return D(y1Var);
    }

    public y0 b() {
        y0 y0Var = this.f3695h;
        if (y0Var == null) {
            return null;
        }
        if (y0Var == this.f3696i) {
            this.f3696i = y0Var.j();
        }
        this.f3695h.t();
        int i6 = this.f3698k - 1;
        this.f3698k = i6;
        if (i6 == 0) {
            this.f3697j = null;
            y0 y0Var2 = this.f3695h;
            this.f3699l = y0Var2.f4940b;
            this.f3700m = y0Var2.f4944f.f4980a.f14467d;
        }
        this.f3695h = this.f3695h.j();
        w();
        return this.f3695h;
    }

    public y0 c() {
        y0 y0Var = this.f3696i;
        com.google.android.exoplayer2.util.a.g((y0Var == null || y0Var.j() == null) ? false : true);
        this.f3696i = this.f3696i.j();
        w();
        return this.f3696i;
    }

    public void f() {
        if (this.f3698k == 0) {
            return;
        }
        y0 y0VarJ = (y0) com.google.android.exoplayer2.util.a.i(this.f3695h);
        this.f3699l = y0VarJ.f4940b;
        this.f3700m = y0VarJ.f4944f.f4980a.f14467d;
        while (y0VarJ != null) {
            y0VarJ.t();
            y0VarJ = y0VarJ.j();
        }
        this.f3695h = null;
        this.f3697j = null;
        this.f3696i = null;
        this.f3698k = 0;
        w();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y0 g(p1[] p1VarArr, o2.m mVar, q2.b bVar, e1 e1Var, z0 z0Var, o2.n nVar) {
        long jL;
        y0 y0Var = this.f3697j;
        if (y0Var != null) {
            jL = (y0Var.l() + this.f3697j.f4944f.f4984e) - z0Var.f4981b;
        } else if (z0Var.f4980a.b()) {
            jL = z0Var.f4982c;
            if (jL == -9223372036854775807L) {
                jL = 0;
            }
        }
        y0 y0Var2 = new y0(p1VarArr, jL, mVar, bVar, e1Var, z0Var, nVar);
        y0 y0Var3 = this.f3697j;
        if (y0Var3 != null) {
            y0Var3.w(y0Var2);
        } else {
            this.f3695h = y0Var2;
            this.f3696i = y0Var2;
        }
        this.f3699l = null;
        this.f3697j = y0Var2;
        this.f3698k++;
        w();
        return y0Var2;
    }

    public y0 j() {
        return this.f3697j;
    }

    public z0 n(long j6, g1 g1Var) {
        y0 y0Var = this.f3697j;
        return y0Var == null ? h(g1Var) : i(g1Var.f3888a, y0Var, j6);
    }

    public y0 o() {
        return this.f3695h;
    }

    public y0 p() {
        return this.f3696i;
    }

    public z0 q(y1 y1Var, z0 z0Var) {
        long jG;
        v.a aVar = z0Var.f4980a;
        boolean zR = r(aVar);
        boolean zT = t(y1Var, aVar);
        boolean zS = s(y1Var, aVar, zR);
        y1Var.h(z0Var.f4980a.f14464a, this.f3688a);
        if (aVar.b()) {
            jG = this.f3688a.b(aVar.f14465b, aVar.f14466c);
        } else {
            jG = z0Var.f4983d;
            if (jG == -9223372036854775807L || jG == Long.MIN_VALUE) {
                jG = this.f3688a.g();
            }
        }
        return new z0(aVar, z0Var.f4981b, z0Var.f4982c, z0Var.f4983d, jG, zR, zT, zS);
    }

    public boolean u(w1.t tVar) {
        y0 y0Var = this.f3697j;
        return y0Var != null && y0Var.f4939a == tVar;
    }

    public void x(long j6) {
        y0 y0Var = this.f3697j;
        if (y0Var != null) {
            y0Var.s(j6);
        }
    }

    public boolean y(y0 y0Var) {
        boolean z5 = false;
        com.google.android.exoplayer2.util.a.g(y0Var != null);
        if (y0Var.equals(this.f3697j)) {
            return false;
        }
        this.f3697j = y0Var;
        while (y0Var.j() != null) {
            y0Var = y0Var.j();
            if (y0Var == this.f3696i) {
                this.f3696i = this.f3695h;
                z5 = true;
            }
            y0Var.t();
            this.f3698k--;
        }
        this.f3697j.w(null);
        w();
        return z5;
    }

    public v.a z(y1 y1Var, Object obj, long j6) {
        return A(y1Var, obj, j6, B(y1Var, obj), this.f3688a);
    }
}
