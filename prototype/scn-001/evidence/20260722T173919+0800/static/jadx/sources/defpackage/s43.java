package defpackage;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* JADX INFO: loaded from: classes4.dex */
public final class s43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l91 f26087a;

    public s43(l91 l91Var) {
        this.f26087a = l91Var;
    }

    private int[] b(m91 m91Var) throws ReedSolomonException {
        int iD = m91Var.d();
        int i = 0;
        if (iD == 1) {
            return new int[]{m91Var.c(1)};
        }
        int[] iArr = new int[iD];
        for (int i2 = 1; i2 < this.f26087a.f() && i < iD; i2++) {
            if (m91Var.b(i2) == 0) {
                iArr[i] = this.f26087a.h(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    private int[] c(m91 m91Var, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iH = this.f26087a.h(iArr[i]);
            int iJ = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iJ2 = this.f26087a.j(iArr[i2], iH);
                    iJ = this.f26087a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i] = this.f26087a.j(m91Var.b(iH), this.f26087a.h(iJ));
            if (this.f26087a.d() != 0) {
                iArr2[i] = this.f26087a.j(iArr2[i], iH);
            }
        }
        return iArr2;
    }

    private m91[] d(m91 m91Var, m91 m91Var2, int i) throws ReedSolomonException {
        if (m91Var.d() < m91Var2.d()) {
            m91Var2 = m91Var;
            m91Var = m91Var2;
        }
        m91 m91VarG = this.f26087a.g();
        m91 m91VarE = this.f26087a.e();
        do {
            m91 m91Var3 = m91Var2;
            m91Var2 = m91Var;
            m91Var = m91Var3;
            m91 m91Var4 = m91VarE;
            m91 m91Var5 = m91VarG;
            m91VarG = m91Var4;
            if (m91Var.d() < i / 2) {
                int iC = m91VarG.c(0);
                if (iC == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iH = this.f26087a.h(iC);
                return new m91[]{m91VarG.f(iH), m91Var.f(iH)};
            }
            if (m91Var.e()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            m91 m91VarG2 = this.f26087a.g();
            int iH2 = this.f26087a.h(m91Var.c(m91Var.d()));
            while (m91Var2.d() >= m91Var.d() && !m91Var2.e()) {
                int iD = m91Var2.d() - m91Var.d();
                int iJ = this.f26087a.j(m91Var2.c(m91Var2.d()), iH2);
                m91VarG2 = m91VarG2.a(this.f26087a.b(iD, iJ));
                m91Var2 = m91Var2.a(m91Var.h(iD, iJ));
            }
            m91VarE = m91VarG2.g(m91VarG).a(m91Var5);
        } while (m91Var2.d() < m91Var.d());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
    }

    public void a(int[] iArr, int i) throws ReedSolomonException {
        m91 m91Var = new m91(this.f26087a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            l91 l91Var = this.f26087a;
            int iB = m91Var.b(l91Var.c(l91Var.d() + i2));
            iArr2[(i - 1) - i2] = iB;
            if (iB != 0) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        m91[] m91VarArrD = d(this.f26087a.b(i, 1), new m91(this.f26087a, iArr2), i);
        m91 m91Var2 = m91VarArrD[0];
        m91 m91Var3 = m91VarArrD[1];
        int[] iArrB = b(m91Var2);
        int[] iArrC = c(m91Var3, iArrB);
        for (int i3 = 0; i3 < iArrB.length; i3++) {
            int length = (iArr.length - 1) - this.f26087a.i(iArrB[i3]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = l91.a(iArr[length], iArrC[i3]);
        }
    }
}
