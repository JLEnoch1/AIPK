package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final class ac2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zb2 f1234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f1235b;

    ac2(zb2 zb2Var, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f1234a = zb2Var;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f1235b = iArr;
            return;
        }
        int i = 1;
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.f1235b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.f1235b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    ac2 a(ac2 ac2Var) {
        if (!this.f1234a.equals(ac2Var.f1234a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (e()) {
            return ac2Var;
        }
        if (ac2Var.e()) {
            return this;
        }
        int[] iArr = this.f1235b;
        int[] iArr2 = ac2Var.f1235b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = this.f1234a.a(iArr2[i - length], iArr[i]);
        }
        return new ac2(this.f1234a, iArr3);
    }

    int b(int i) {
        if (i == 0) {
            return c(0);
        }
        if (i == 1) {
            int iA = 0;
            for (int i2 : this.f1235b) {
                iA = this.f1234a.a(iA, i2);
            }
            return iA;
        }
        int[] iArr = this.f1235b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            zb2 zb2Var = this.f1234a;
            iA2 = zb2Var.a(zb2Var.i(i, iA2), this.f1235b[i3]);
        }
        return iA2;
    }

    int c(int i) {
        return this.f1235b[(r0.length - 1) - i];
    }

    int d() {
        return this.f1235b.length - 1;
    }

    boolean e() {
        return this.f1235b[0] == 0;
    }

    ac2 f(int i) {
        if (i == 0) {
            return this.f1234a.f();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f1235b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f1234a.i(this.f1235b[i2], i);
        }
        return new ac2(this.f1234a, iArr);
    }

    ac2 g(ac2 ac2Var) {
        if (!this.f1234a.equals(ac2Var.f1234a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (e() || ac2Var.e()) {
            return this.f1234a.f();
        }
        int[] iArr = this.f1235b;
        int length = iArr.length;
        int[] iArr2 = ac2Var.f1235b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                zb2 zb2Var = this.f1234a;
                iArr3[i4] = zb2Var.a(iArr3[i4], zb2Var.i(i2, iArr2[i3]));
            }
        }
        return new ac2(this.f1234a, iArr3);
    }

    ac2 h(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f1234a.f();
        }
        int length = this.f1235b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f1234a.i(this.f1235b[i3], i2);
        }
        return new ac2(this.f1234a, iArr);
    }

    ac2 i() {
        int length = this.f1235b.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = this.f1234a.j(0, this.f1235b[i]);
        }
        return new ac2(this.f1234a, iArr);
    }

    ac2 j(ac2 ac2Var) {
        if (this.f1234a.equals(ac2Var.f1234a)) {
            return ac2Var.e() ? this : a(ac2Var.i());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    sb.append(" - ");
                    iC = -iC;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    sb.append(iC);
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iD);
                    }
                }
            }
        }
        return sb.toString();
    }
}
