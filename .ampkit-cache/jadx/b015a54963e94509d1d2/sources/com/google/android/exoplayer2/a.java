package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.h2;
import defpackage.gl3;
import defpackage.mf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends h2 {
    private final int f;
    private final gl3 g;
    private final boolean h;

    public a(boolean z, gl3 gl3Var) {
        this.h = z;
        this.g = gl3Var;
        this.f = gl3Var.getLength();
    }

    public static Object A(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object C(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    private int F(int i, boolean z) {
        if (z) {
            return this.g.c(i);
        }
        if (i < this.f - 1) {
            return i + 1;
        }
        return -1;
    }

    private int G(int i, boolean z) {
        if (z) {
            return this.g.b(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    public static Object z(Object obj) {
        return ((Pair) obj).second;
    }

    protected abstract Object B(int i);

    protected abstract int D(int i);

    protected abstract int E(int i);

    protected abstract h2 H(int i);

    @Override // com.google.android.exoplayer2.h2
    public int e(boolean z) {
        if (this.f == 0) {
            return -1;
        }
        if (this.h) {
            z = false;
        }
        int iF = z ? this.g.f() : 0;
        while (H(iF).u()) {
            iF = F(iF, z);
            if (iF == -1) {
                return -1;
            }
        }
        return E(iF) + H(iF).e(z);
    }

    @Override // com.google.android.exoplayer2.h2
    public final int f(Object obj) {
        int iF;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objA = A(obj);
        Object objZ = z(obj);
        int iW = w(objA);
        if (iW == -1 || (iF = H(iW).f(objZ)) == -1) {
            return -1;
        }
        return D(iW) + iF;
    }

    @Override // com.google.android.exoplayer2.h2
    public int g(boolean z) {
        int i = this.f;
        if (i == 0) {
            return -1;
        }
        if (this.h) {
            z = false;
        }
        int iD = z ? this.g.d() : i - 1;
        while (H(iD).u()) {
            iD = G(iD, z);
            if (iD == -1) {
                return -1;
            }
        }
        return E(iD) + H(iD).g(z);
    }

    @Override // com.google.android.exoplayer2.h2
    public int i(int i, int i2, boolean z) {
        if (this.h) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iY = y(i);
        int iE = E(iY);
        int i3 = H(iY).i(i - iE, i2 != 2 ? i2 : 0, z);
        if (i3 != -1) {
            return iE + i3;
        }
        int iF = F(iY, z);
        while (iF != -1 && H(iF).u()) {
            iF = F(iF, z);
        }
        if (iF != -1) {
            return E(iF) + H(iF).e(z);
        }
        if (i2 == 2) {
            return e(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.h2
    public final h2.b k(int i, h2.b bVar, boolean z) {
        int iX = x(i);
        int iE = E(iX);
        H(iX).k(i - D(iX), bVar, z);
        bVar.f9460c += iE;
        if (z) {
            bVar.f9459b = C(B(iX), mf.e(bVar.f9459b));
        }
        return bVar;
    }

    @Override // com.google.android.exoplayer2.h2
    public final h2.b l(Object obj, h2.b bVar) {
        Object objA = A(obj);
        Object objZ = z(obj);
        int iW = w(objA);
        int iE = E(iW);
        H(iW).l(objZ, bVar);
        bVar.f9460c += iE;
        bVar.f9459b = obj;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.h2
    public int p(int i, int i2, boolean z) {
        if (this.h) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iY = y(i);
        int iE = E(iY);
        int iP = H(iY).p(i - iE, i2 != 2 ? i2 : 0, z);
        if (iP != -1) {
            return iE + iP;
        }
        int iG = G(iY, z);
        while (iG != -1 && H(iG).u()) {
            iG = G(iG, z);
        }
        if (iG != -1) {
            return E(iG) + H(iG).g(z);
        }
        if (i2 == 2) {
            return g(z);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.h2
    public final Object q(int i) {
        int iX = x(i);
        return C(B(iX), H(iX).q(i - D(iX)));
    }

    @Override // com.google.android.exoplayer2.h2
    public final h2.d s(int i, h2.d dVar, long j) {
        int iY = y(i);
        int iE = E(iY);
        int iD = D(iY);
        H(iY).s(i - iE, dVar, j);
        Object objB = B(iY);
        if (!h2.d.r.equals(dVar.f9461a)) {
            objB = C(objB, dVar.f9461a);
        }
        dVar.f9461a = objB;
        dVar.o += iD;
        dVar.p += iD;
        return dVar;
    }

    protected abstract int w(Object obj);

    protected abstract int x(int i);

    protected abstract int y(int i);
}
