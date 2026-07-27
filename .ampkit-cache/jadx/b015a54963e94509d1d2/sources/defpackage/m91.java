package defpackage;

/* JADX INFO: loaded from: classes4.dex */
final class m91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l91 f24128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f24129b;

    m91(l91 l91Var, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f24128a = l91Var;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f24129b = iArr;
            return;
        }
        int i = 1;
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.f24129b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.f24129b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    m91 a(m91 m91Var) {
        if (!this.f24128a.equals(m91Var.f24128a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e()) {
            return m91Var;
        }
        if (m91Var.e()) {
            return this;
        }
        int[] iArr = this.f24129b;
        int[] iArr2 = m91Var.f24129b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = l91.a(iArr2[i - length], iArr[i]);
        }
        return new m91(this.f24128a, iArr3);
    }

    int b(int i) {
        if (i == 0) {
            return c(0);
        }
        if (i == 1) {
            int iA = 0;
            for (int i2 : this.f24129b) {
                iA = l91.a(iA, i2);
            }
            return iA;
        }
        int[] iArr = this.f24129b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iA2 = l91.a(this.f24128a.j(i, iA2), this.f24129b[i3]);
        }
        return iA2;
    }

    int c(int i) {
        return this.f24129b[(r0.length - 1) - i];
    }

    int d() {
        return this.f24129b.length - 1;
    }

    boolean e() {
        return this.f24129b[0] == 0;
    }

    m91 f(int i) {
        if (i == 0) {
            return this.f24128a.g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.f24129b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.f24128a.j(this.f24129b[i2], i);
        }
        return new m91(this.f24128a, iArr);
    }

    m91 g(m91 m91Var) {
        if (!this.f24128a.equals(m91Var.f24128a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e() || m91Var.e()) {
            return this.f24128a.g();
        }
        int[] iArr = this.f24129b;
        int length = iArr.length;
        int[] iArr2 = m91Var.f24129b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = l91.a(iArr3[i4], this.f24128a.j(i2, iArr2[i3]));
            }
        }
        return new m91(this.f24128a, iArr3);
    }

    m91 h(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f24128a.g();
        }
        int length = this.f24129b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f24128a.j(this.f24129b[i3], i2);
        }
        return new m91(this.f24128a, iArr);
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
                    int i = this.f24128a.i(iC);
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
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
