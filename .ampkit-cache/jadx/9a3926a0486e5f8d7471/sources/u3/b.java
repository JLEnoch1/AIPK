package u3;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f14033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f14034b;

    b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f14033a = aVar;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f14034b = iArr;
            return;
        }
        int i6 = 1;
        while (i6 < length && iArr[i6] == 0) {
            i6++;
        }
        if (i6 == length) {
            this.f14034b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i6];
        this.f14034b = iArr2;
        System.arraycopy(iArr, i6, iArr2, 0, iArr2.length);
    }

    b a(b bVar) {
        if (!this.f14033a.equals(bVar.f14033a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g()) {
            return bVar;
        }
        if (bVar.g()) {
            return this;
        }
        int[] iArr = this.f14034b;
        int[] iArr2 = bVar.f14034b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i6 = length; i6 < iArr.length; i6++) {
            iArr3[i6] = a.a(iArr2[i6 - length], iArr[i6]);
        }
        return new b(this.f14033a, iArr3);
    }

    b[] b(b bVar) {
        if (!this.f14033a.equals(bVar.f14033a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (bVar.g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        b bVarG = this.f14033a.g();
        int iH = this.f14033a.h(bVar.d(bVar.f()));
        b bVarA = this;
        while (bVarA.f() >= bVar.f() && !bVarA.g()) {
            int iF = bVarA.f() - bVar.f();
            int iJ = this.f14033a.j(bVarA.d(bVarA.f()), iH);
            b bVarJ = bVar.j(iF, iJ);
            bVarG = bVarG.a(this.f14033a.b(iF, iJ));
            bVarA = bVarA.a(bVarJ);
        }
        return new b[]{bVarG, bVarA};
    }

    int c(int i6) {
        if (i6 == 0) {
            return d(0);
        }
        if (i6 == 1) {
            int iA = 0;
            for (int i7 : this.f14034b) {
                iA = a.a(iA, i7);
            }
            return iA;
        }
        int[] iArr = this.f14034b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i8 = 1; i8 < length; i8++) {
            iA2 = a.a(this.f14033a.j(i6, iA2), this.f14034b[i8]);
        }
        return iA2;
    }

    int d(int i6) {
        return this.f14034b[(r0.length - 1) - i6];
    }

    int[] e() {
        return this.f14034b;
    }

    int f() {
        return this.f14034b.length - 1;
    }

    boolean g() {
        return this.f14034b[0] == 0;
    }

    b h(int i6) {
        if (i6 == 0) {
            return this.f14033a.g();
        }
        if (i6 == 1) {
            return this;
        }
        int length = this.f14034b.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = this.f14033a.j(this.f14034b[i7], i6);
        }
        return new b(this.f14033a, iArr);
    }

    b i(b bVar) {
        if (!this.f14033a.equals(bVar.f14033a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g() || bVar.g()) {
            return this.f14033a.g();
        }
        int[] iArr = this.f14034b;
        int length = iArr.length;
        int[] iArr2 = bVar.f14034b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = iArr[i6];
            for (int i8 = 0; i8 < length2; i8++) {
                int i9 = i6 + i8;
                iArr3[i9] = a.a(iArr3[i9], this.f14033a.j(i7, iArr2[i8]));
            }
        }
        return new b(this.f14033a, iArr3);
    }

    b j(int i6, int i7) {
        if (i6 < 0) {
            throw new IllegalArgumentException();
        }
        if (i7 == 0) {
            return this.f14033a.g();
        }
        int length = this.f14034b.length;
        int[] iArr = new int[i6 + length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = this.f14033a.j(this.f14034b[i8], i7);
        }
        return new b(this.f14033a, iArr);
    }

    public String toString() {
        char c6;
        StringBuilder sb = new StringBuilder(f() * 8);
        for (int iF = f(); iF >= 0; iF--) {
            int iD = d(iF);
            if (iD != 0) {
                if (iD < 0) {
                    sb.append(" - ");
                    iD = -iD;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iF == 0 || iD != 1) {
                    int i6 = this.f14033a.i(iD);
                    if (i6 == 0) {
                        c6 = '1';
                    } else if (i6 == 1) {
                        c6 = 'a';
                    } else {
                        sb.append("a^");
                        sb.append(i6);
                    }
                    sb.append(c6);
                }
                if (iF != 0) {
                    if (iF == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iF);
                    }
                }
            }
        }
        return sb.toString();
    }
}
