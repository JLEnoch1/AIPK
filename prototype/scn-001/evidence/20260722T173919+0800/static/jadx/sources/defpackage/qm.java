package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class qm implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25629c;
    private final int[] d;

    public qm(int i) {
        this(i, i);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f25628b * (this.f25627a + 1));
        for (int i = 0; i < this.f25628b; i++) {
            for (int i2 = 0; i2 < this.f25627a; i2++) {
                sb.append(d(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qm clone() {
        return new qm(this.f25627a, this.f25628b, this.f25629c, (int[]) this.d.clone());
    }

    public void c(int i, int i2) {
        int i3 = (i2 * this.f25629c) + (i / 32);
        int[] iArr = this.d;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public boolean d(int i, int i2) {
        return ((this.d[(i2 * this.f25629c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public int[] e() {
        int length = this.d.length - 1;
        while (length >= 0 && this.d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.f25629c;
        int i2 = length / i;
        int i3 = (length % i) << 5;
        int i4 = 31;
        while ((this.d[length] >>> i4) == 0) {
            i4--;
        }
        return new int[]{i3 + i4, i2};
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof qm)) {
            return false;
        }
        qm qmVar = (qm) obj;
        return this.f25627a == qmVar.f25627a && this.f25628b == qmVar.f25628b && this.f25629c == qmVar.f25629c && Arrays.equals(this.d, qmVar.d);
    }

    public int[] f() {
        int i = this.f25627a;
        int i2 = this.f25628b;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.f25628b; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.f25629c;
                if (i6 < i7) {
                    int i8 = this.d[(i7 * i5) + i6];
                    if (i8 != 0) {
                        if (i5 < i2) {
                            i2 = i5;
                        }
                        if (i5 > i4) {
                            i4 = i5;
                        }
                        int i9 = i6 << 5;
                        if (i9 < i) {
                            int i10 = 0;
                            while ((i8 << (31 - i10)) == 0) {
                                i10++;
                            }
                            int i11 = i10 + i9;
                            if (i11 < i) {
                                i = i11;
                            }
                        }
                        if (i9 + 31 > i3) {
                            int i12 = 31;
                            while ((i8 >>> i12) == 0) {
                                i12--;
                            }
                            int i13 = i9 + i12;
                            if (i13 > i3) {
                                i3 = i13;
                            }
                        }
                    }
                    i6++;
                }
            }
        }
        if (i3 < i || i4 < i2) {
            return null;
        }
        return new int[]{i, i2, (i3 - i) + 1, (i4 - i2) + 1};
    }

    public int g() {
        return this.f25628b;
    }

    public om h(int i, om omVar) {
        if (omVar == null || omVar.g() < this.f25627a) {
            omVar = new om(this.f25627a);
        } else {
            omVar.a();
        }
        int i2 = i * this.f25629c;
        for (int i3 = 0; i3 < this.f25629c; i3++) {
            omVar.n(i3 << 5, this.d[i2 + i3]);
        }
        return omVar;
    }

    public int hashCode() {
        int i = this.f25627a;
        return (((((((i * 31) + i) * 31) + this.f25628b) * 31) + this.f25629c) * 31) + Arrays.hashCode(this.d);
    }

    public int[] i() {
        int[] iArr;
        int i = 0;
        while (true) {
            iArr = this.d;
            if (i >= iArr.length || iArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == iArr.length) {
            return null;
        }
        int i2 = this.f25629c;
        int i3 = i / i2;
        int i4 = (i % i2) << 5;
        int i5 = iArr[i];
        int i6 = 0;
        while ((i5 << (31 - i6)) == 0) {
            i6++;
        }
        return new int[]{i4 + i6, i3};
    }

    public int k() {
        return this.f25627a;
    }

    public void l() {
        int iK = k();
        int iG = g();
        om omVar = new om(iK);
        om omVar2 = new om(iK);
        for (int i = 0; i < (iG + 1) / 2; i++) {
            omVar = h(i, omVar);
            int i2 = (iG - 1) - i;
            omVar2 = h(i2, omVar2);
            omVar.k();
            omVar2.k();
            p(i, omVar2);
            p(i2, omVar);
        }
    }

    public void n(int i, int i2) {
        int i3 = (i2 * this.f25629c) + (i / 32);
        int[] iArr = this.d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void o(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.f25628b || i5 > this.f25627a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.f25629c * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.d;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public void p(int i, om omVar) {
        int[] iArrD = omVar.d();
        int[] iArr = this.d;
        int i2 = this.f25629c;
        System.arraycopy(iArrD, 0, iArr, i * i2, i2);
    }

    public String q(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return q("X ", "  ");
    }

    public qm(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f25627a = i;
        this.f25628b = i2;
        int i3 = (i + 31) / 32;
        this.f25629c = i3;
        this.d = new int[i3 * i2];
    }

    private qm(int i, int i2, int i3, int[] iArr) {
        this.f25627a = i;
        this.f25628b = i2;
        this.f25629c = i3;
        this.d = iArr;
    }
}
