package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class om implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f24873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24874b;

    public om() {
        this.f24874b = 0;
        this.f24873a = new int[1];
    }

    private static int[] i(int i) {
        return new int[(i + 31) / 32];
    }

    public void a() {
        int length = this.f24873a.length;
        for (int i = 0; i < length; i++) {
            this.f24873a[i] = 0;
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public om clone() {
        return new om((int[]) this.f24873a.clone(), this.f24874b);
    }

    public boolean c(int i) {
        return ((1 << (i & 31)) & this.f24873a[i / 32]) != 0;
    }

    public int[] d() {
        return this.f24873a;
    }

    public int e(int i) {
        int i2 = this.f24874b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & this.f24873a[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f24873a;
            if (i3 == iArr.length) {
                return this.f24874b;
            }
            i4 = iArr[i3];
        }
        int iNumberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f24874b;
        return iNumberOfTrailingZeros > i5 ? i5 : iNumberOfTrailingZeros;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof om)) {
            return false;
        }
        om omVar = (om) obj;
        return this.f24874b == omVar.f24874b && Arrays.equals(this.f24873a, omVar.f24873a);
    }

    public int f(int i) {
        int i2 = this.f24874b;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (~((1 << (i & 31)) - 1)) & (~this.f24873a[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.f24873a;
            if (i3 == iArr.length) {
                return this.f24874b;
            }
            i4 = ~iArr[i3];
        }
        int iNumberOfTrailingZeros = (i3 << 5) + Integer.numberOfTrailingZeros(i4);
        int i5 = this.f24874b;
        return iNumberOfTrailingZeros > i5 ? i5 : iNumberOfTrailingZeros;
    }

    public int g() {
        return this.f24874b;
    }

    public boolean h(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.f24874b) {
            throw new IllegalArgumentException();
        }
        if (i2 == i) {
            return true;
        }
        int i3 = i2 - 1;
        int i4 = i / 32;
        int i5 = i3 / 32;
        int i6 = i4;
        while (i6 <= i5) {
            int i7 = (2 << (i6 >= i5 ? 31 & i3 : 31)) - (1 << (i6 > i4 ? 0 : i & 31));
            int i8 = this.f24873a[i6] & i7;
            if (!z) {
                i7 = 0;
            }
            if (i8 != i7) {
                return false;
            }
            i6++;
        }
        return true;
    }

    public int hashCode() {
        return (this.f24874b * 31) + Arrays.hashCode(this.f24873a);
    }

    public void k() {
        int[] iArr = new int[this.f24873a.length];
        int i = (this.f24874b - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            long j = this.f24873a[i3];
            long j2 = ((j & 1431655765) << 1) | ((j >> 1) & 1431655765);
            long j3 = ((j2 & 858993459) << 2) | ((j2 >> 2) & 858993459);
            long j4 = ((j3 & 252645135) << 4) | ((j3 >> 4) & 252645135);
            long j5 = ((j4 & 16711935) << 8) | ((j4 >> 8) & 16711935);
            iArr[i - i3] = (int) (((j5 & 65535) << 16) | ((j5 >> 16) & 65535));
        }
        int i4 = this.f24874b;
        int i5 = i2 << 5;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i2 - 1] = i7;
        }
        this.f24873a = iArr;
    }

    public void l(int i) {
        int[] iArr = this.f24873a;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public void n(int i, int i2) {
        this.f24873a[i / 32] = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f24874b);
        for (int i = 0; i < this.f24874b; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            sb.append(c(i) ? 'X' : '.');
        }
        return sb.toString();
    }

    public om(int i) {
        this.f24874b = i;
        this.f24873a = i(i);
    }

    om(int[] iArr, int i) {
        this.f24873a = iArr;
        this.f24874b = i;
    }
}
