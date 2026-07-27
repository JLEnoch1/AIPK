package defpackage;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
final class bv1 implements ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList<ij> f2272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2273b;

    private bv1(int i, ImmutableList<ij> immutableList) {
        this.f2273b = i;
        this.f2272a = immutableList;
    }

    @Nullable
    private static ij a(int i, int i2, cq2 cq2Var) {
        switch (i) {
            case 1718776947:
                return sp3.d(i2, cq2Var);
            case 1751742049:
                return kj.b(cq2Var);
            case 1752331379:
                return lj.c(cq2Var);
            case 1852994675:
                return yp3.a(cq2Var);
            default:
                return null;
        }
    }

    public static bv1 c(int i, cq2 cq2Var) {
        ImmutableList.a aVar = new ImmutableList.a();
        int iG = cq2Var.g();
        int iB = -2;
        while (cq2Var.a() > 8) {
            int iS = cq2Var.s();
            int iF = cq2Var.f() + cq2Var.s();
            cq2Var.R(iF);
            ij ijVarC = iS == 1414744396 ? c(cq2Var.s(), cq2Var) : a(iS, iB, cq2Var);
            if (ijVarC != null) {
                if (ijVarC.getType() == 1752331379) {
                    iB = ((lj) ijVarC).b();
                }
                aVar.a(ijVarC);
            }
            cq2Var.S(iF);
            cq2Var.R(iG);
        }
        return new bv1(i, aVar.l());
    }

    @Nullable
    public <T extends ij> T b(Class<T> cls) {
        r34<ij> it = this.f2272a.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.getClass() == cls) {
                return t;
            }
        }
        return null;
    }

    @Override // defpackage.ij
    public int getType() {
        return this.f2273b;
    }
}
