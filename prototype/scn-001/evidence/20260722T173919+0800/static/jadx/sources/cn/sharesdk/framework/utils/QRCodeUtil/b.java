package cn.sharesdk.framework.utils.QRCodeUtil;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f2831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2832b;

    public b() {
        this.f2832b = 0;
        this.f2831a = new int[1];
    }

    private static int[] c(int i) {
        return new int[(i + 31) / 32];
    }

    public int a() {
        return this.f2832b;
    }

    public int b() {
        return (this.f2832b + 7) / 8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2832b == bVar.f2832b && Arrays.equals(this.f2831a, bVar.f2831a);
    }

    public int hashCode() {
        return (this.f2832b * 31) + Arrays.hashCode(this.f2831a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f2832b);
        for (int i = 0; i < this.f2832b; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            sb.append(a(i) ? 'X' : '.');
        }
        return sb.toString();
    }

    private void b(int i) {
        if (i > this.f2831a.length * 32) {
            int[] iArrC = c(i);
            int[] iArr = this.f2831a;
            System.arraycopy(iArr, 0, iArrC, 0, iArr.length);
            this.f2831a = iArrC;
        }
    }

    public boolean a(int i) {
        return ((1 << (i & 31)) & this.f2831a[i / 32]) != 0;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b((int[]) this.f2831a.clone(), this.f2832b);
    }

    public void a(boolean z) {
        b(this.f2832b + 1);
        if (z) {
            int[] iArr = this.f2831a;
            int i = this.f2832b;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.f2832b++;
    }

    b(int[] iArr, int i) {
        this.f2831a = iArr;
        this.f2832b = i;
    }

    public void a(int i, int i2) {
        if (i2 >= 0 && i2 <= 32) {
            b(this.f2832b + i2);
            while (i2 > 0) {
                boolean z = true;
                if (((i >> (i2 - 1)) & 1) != 1) {
                    z = false;
                }
                a(z);
                i2--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public void b(b bVar) {
        if (this.f2831a.length != bVar.f2831a.length) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.f2831a;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ bVar.f2831a[i];
            i++;
        }
    }

    public void a(b bVar) {
        int i = bVar.f2832b;
        b(this.f2832b + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(bVar.a(i2));
        }
    }

    public void a(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (a(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }
}
