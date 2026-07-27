package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends y1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w1.t0 f3430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f3431d;

    public a(boolean z5, w1.t0 t0Var) {
        this.f3431d = z5;
        this.f3430c = t0Var;
        this.f3429b = t0Var.a();
    }

    private int A(int i6, boolean z5) {
        if (z5) {
            return this.f3430c.c(i6);
        }
        if (i6 < this.f3429b - 1) {
            return i6 + 1;
        }
        return -1;
    }

    private int B(int i6, boolean z5) {
        if (z5) {
            return this.f3430c.f(i6);
        }
        if (i6 > 0) {
            return i6 - 1;
        }
        return -1;
    }

    public static Object u(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object v(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object x(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    protected abstract y1 C(int i6);

    @Override // com.google.android.exoplayer2.y1
    public int a(boolean z5) {
        if (this.f3429b == 0) {
            return -1;
        }
        if (this.f3431d) {
            z5 = false;
        }
        int iE = z5 ? this.f3430c.e() : 0;
        while (C(iE).p()) {
            iE = A(iE, z5);
            if (iE == -1) {
                return -1;
            }
        }
        return z(iE) + C(iE).a(z5);
    }

    @Override // com.google.android.exoplayer2.y1
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objV = v(obj);
        Object objU = u(obj);
        int iR = r(objV);
        if (iR == -1 || (iB = C(iR).b(objU)) == -1) {
            return -1;
        }
        return y(iR) + iB;
    }

    @Override // com.google.android.exoplayer2.y1
    public int c(boolean z5) {
        int i6 = this.f3429b;
        if (i6 == 0) {
            return -1;
        }
        if (this.f3431d) {
            z5 = false;
        }
        int iG = z5 ? this.f3430c.g() : i6 - 1;
        while (C(iG).p()) {
            iG = B(iG, z5);
            if (iG == -1) {
                return -1;
            }
        }
        return z(iG) + C(iG).c(z5);
    }

    @Override // com.google.android.exoplayer2.y1
    public int e(int i6, int i7, boolean z5) {
        if (this.f3431d) {
            if (i7 == 1) {
                i7 = 2;
            }
            z5 = false;
        }
        int iT = t(i6);
        int iZ = z(iT);
        int iE = C(iT).e(i6 - iZ, i7 != 2 ? i7 : 0, z5);
        if (iE != -1) {
            return iZ + iE;
        }
        int iA = A(iT, z5);
        while (iA != -1 && C(iA).p()) {
            iA = A(iA, z5);
        }
        if (iA != -1) {
            return z(iA) + C(iA).a(z5);
        }
        if (i7 == 2) {
            return a(z5);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.y1
    public final y1.b g(int i6, y1.b bVar, boolean z5) {
        int iS = s(i6);
        int iZ = z(iS);
        C(iS).g(i6 - y(iS), bVar, z5);
        bVar.f4957c += iZ;
        if (z5) {
            bVar.f4956b = x(w(iS), com.google.android.exoplayer2.util.a.e(bVar.f4956b));
        }
        return bVar;
    }

    @Override // com.google.android.exoplayer2.y1
    public final y1.b h(Object obj, y1.b bVar) {
        Object objV = v(obj);
        Object objU = u(obj);
        int iR = r(objV);
        int iZ = z(iR);
        C(iR).h(objU, bVar);
        bVar.f4957c += iZ;
        bVar.f4956b = obj;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.y1
    public final Object l(int i6) {
        int iS = s(i6);
        return x(w(iS), C(iS).l(i6 - y(iS)));
    }

    @Override // com.google.android.exoplayer2.y1
    public final y1.c n(int i6, y1.c cVar, long j6) {
        int iT = t(i6);
        int iZ = z(iT);
        int iY = y(iT);
        C(iT).n(i6 - iZ, cVar, j6);
        Object objW = w(iT);
        if (!y1.c.f4961q.equals(cVar.f4963a)) {
            objW = x(objW, cVar.f4963a);
        }
        cVar.f4963a = objW;
        cVar.f4974l += iY;
        cVar.f4975m += iY;
        return cVar;
    }

    protected abstract int r(Object obj);

    protected abstract int s(int i6);

    protected abstract int t(int i6);

    protected abstract Object w(int i6);

    protected abstract int y(int i6);

    protected abstract int z(int i6);
}
