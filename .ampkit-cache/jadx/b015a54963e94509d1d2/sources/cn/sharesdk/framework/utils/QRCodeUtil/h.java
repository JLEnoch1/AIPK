package cn.sharesdk.framework.utils.QRCodeUtil;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f2848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f2849b;

    h(g gVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f2848a = gVar;
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            this.f2849b = iArr;
            return;
        }
        int i = 1;
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.f2849b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.f2849b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    int[] a() {
        return this.f2849b;
    }

    int b() {
        return this.f2849b.length - 1;
    }

    boolean c() {
        return this.f2849b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int iA = a(iB);
            if (iA != 0) {
                if (iA < 0) {
                    sb.append(" - ");
                    iA = -iA;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || iA != 1) {
                    int iB2 = this.f2848a.b(iA);
                    if (iB2 == 0) {
                        sb.append('1');
                    } else if (iB2 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iB2);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
        }
        return sb.toString();
    }

    int a(int i) {
        return this.f2849b[(r0.length - 1) - i];
    }

    h b(h hVar) {
        if (!this.f2848a.equals(hVar.f2848a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c() || hVar.c()) {
            return this.f2848a.a();
        }
        int[] iArr = this.f2849b;
        int length = iArr.length;
        int[] iArr2 = hVar.f2849b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = g.b(iArr3[i4], this.f2848a.c(i2, iArr2[i3]));
            }
        }
        return new h(this.f2848a, iArr3);
    }

    h[] c(h hVar) {
        if (!this.f2848a.equals(hVar.f2848a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (hVar.c()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        h hVarA = this.f2848a.a();
        int iC = this.f2848a.c(hVar.a(hVar.b()));
        h hVarA2 = this;
        while (hVarA2.b() >= hVar.b() && !hVarA2.c()) {
            int iB = hVarA2.b() - hVar.b();
            int iC2 = this.f2848a.c(hVarA2.a(hVarA2.b()), iC);
            h hVarA3 = hVar.a(iB, iC2);
            hVarA = hVarA.a(this.f2848a.a(iB, iC2));
            hVarA2 = hVarA2.a(hVarA3);
        }
        return new h[]{hVarA, hVarA2};
    }

    h a(h hVar) {
        if (this.f2848a.equals(hVar.f2848a)) {
            if (c()) {
                return hVar;
            }
            if (hVar.c()) {
                return this;
            }
            int[] iArr = this.f2849b;
            int[] iArr2 = hVar.f2849b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = g.b(iArr2[i - length], iArr[i]);
            }
            return new h(this.f2848a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    h a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.f2848a.a();
        }
        int length = this.f2849b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.f2848a.c(this.f2849b[i3], i2);
        }
        return new h(this.f2848a, iArr);
    }
}
