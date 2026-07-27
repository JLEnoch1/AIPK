package defpackage;

import com.google.zxing.ChecksumException;

/* JADX INFO: loaded from: classes4.dex */
public final class hp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zb2 f21959a = zb2.f;

    private int[] b(ac2 ac2Var) throws ChecksumException {
        int iD = ac2Var.d();
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.f21959a.e() && i < iD; i2++) {
            if (ac2Var.b(i2) == 0) {
                iArr[i] = this.f21959a.g(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    private int[] c(ac2 ac2Var, ac2 ac2Var2, int[] iArr) {
        int iD = ac2Var2.d();
        int[] iArr2 = new int[iD];
        for (int i = 1; i <= iD; i++) {
            iArr2[iD - i] = this.f21959a.i(i, ac2Var2.c(i));
        }
        ac2 ac2Var3 = new ac2(this.f21959a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iG = this.f21959a.g(iArr[i2]);
            iArr3[i2] = this.f21959a.i(this.f21959a.j(0, ac2Var.b(iG)), this.f21959a.g(ac2Var3.b(iG)));
        }
        return iArr3;
    }

    private ac2[] d(ac2 ac2Var, ac2 ac2Var2, int i) throws ChecksumException {
        if (ac2Var.d() < ac2Var2.d()) {
            ac2Var2 = ac2Var;
            ac2Var = ac2Var2;
        }
        ac2 ac2VarF = this.f21959a.f();
        ac2 ac2VarD = this.f21959a.d();
        while (true) {
            ac2 ac2Var3 = ac2Var2;
            ac2Var2 = ac2Var;
            ac2Var = ac2Var3;
            ac2 ac2Var4 = ac2VarD;
            ac2 ac2Var5 = ac2VarF;
            ac2VarF = ac2Var4;
            if (ac2Var.d() < i / 2) {
                int iC = ac2VarF.c(0);
                if (iC == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int iG = this.f21959a.g(iC);
                return new ac2[]{ac2VarF.f(iG), ac2Var.f(iG)};
            }
            if (ac2Var.e()) {
                throw ChecksumException.getChecksumInstance();
            }
            ac2 ac2VarF2 = this.f21959a.f();
            int iG2 = this.f21959a.g(ac2Var.c(ac2Var.d()));
            while (ac2Var2.d() >= ac2Var.d() && !ac2Var2.e()) {
                int iD = ac2Var2.d() - ac2Var.d();
                int i2 = this.f21959a.i(ac2Var2.c(ac2Var2.d()), iG2);
                ac2VarF2 = ac2VarF2.a(this.f21959a.b(iD, i2));
                ac2Var2 = ac2Var2.j(ac2Var.h(iD, i2));
            }
            ac2VarD = ac2VarF2.g(ac2VarF).j(ac2Var5).i();
        }
    }

    public int a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        ac2 ac2Var = new ac2(this.f21959a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = ac2Var.b(this.f21959a.c(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        ac2 ac2VarD = this.f21959a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iC = this.f21959a.c((iArr.length - 1) - i3);
                zb2 zb2Var = this.f21959a;
                ac2VarD = ac2VarD.g(new ac2(zb2Var, new int[]{zb2Var.j(0, iC), 1}));
            }
        }
        ac2[] ac2VarArrD = d(this.f21959a.b(i, 1), new ac2(this.f21959a, iArr3), i);
        ac2 ac2Var2 = ac2VarArrD[0];
        ac2 ac2Var3 = ac2VarArrD[1];
        int[] iArrB = b(ac2Var2);
        int[] iArrC = c(ac2Var3, ac2Var2, iArrB);
        for (int i4 = 0; i4 < iArrB.length; i4++) {
            int length = (iArr.length - 1) - this.f21959a.h(iArrB[i4]);
            if (length < 0) {
                throw ChecksumException.getChecksumInstance();
            }
            iArr[length] = this.f21959a.j(iArr[length], iArrC[i4]);
        }
        return iArrB.length;
    }
}
