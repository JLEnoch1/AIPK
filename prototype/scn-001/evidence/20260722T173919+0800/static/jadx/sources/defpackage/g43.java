package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public class g43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f21444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21446c;

    public g43(byte[] bArr, int i, int i2) {
        this.f21444a = bArr;
        this.f21445b = i;
        this.f21446c = i2;
    }

    public static byte[] e(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i3; i5++) {
            bArr2[i4] = bArr[i5];
            i4--;
        }
        return bArr2;
    }

    public static byte[] f(byte[] bArr, int i, int i2) {
        int i3 = i * i2;
        byte[] bArr2 = new byte[i3];
        int i4 = i3 - 1;
        for (int i5 = 0; i5 < i; i5++) {
            for (int i6 = i2 - 1; i6 >= 0; i6--) {
                bArr2[i4] = bArr[(i6 * i) + i5];
                i4--;
            }
        }
        return bArr2;
    }

    public static byte[] g(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i * i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            for (int i5 = i2 - 1; i5 >= 0; i5--) {
                bArr2[i3] = bArr[(i5 * i) + i4];
                i3++;
            }
        }
        return bArr2;
    }

    public g43 a(Rect rect, int i) {
        int iWidth = rect.width() / i;
        int iHeight = rect.height() / i;
        int i2 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i == 1) {
            int i3 = (i2 * this.f21445b) + rect.left;
            for (int i4 = 0; i4 < iHeight; i4++) {
                System.arraycopy(this.f21444a, i3, bArr, i4 * iWidth, iWidth);
                i3 += this.f21445b;
            }
        } else {
            int i5 = (i2 * this.f21445b) + rect.left;
            for (int i6 = 0; i6 < iHeight; i6++) {
                int i7 = i6 * iWidth;
                int i8 = i5;
                for (int i9 = 0; i9 < iWidth; i9++) {
                    bArr[i7] = this.f21444a[i8];
                    i8 += i;
                    i7++;
                }
                i5 += this.f21445b * i;
            }
        }
        return new g43(bArr, iWidth, iHeight);
    }

    public byte[] b() {
        return this.f21444a;
    }

    public int c() {
        return this.f21446c;
    }

    public int d() {
        return this.f21445b;
    }

    public g43 h(int i) {
        return i != 90 ? i != 180 ? i != 270 ? this : new g43(f(this.f21444a, this.f21445b, this.f21446c), this.f21446c, this.f21445b) : new g43(e(this.f21444a, this.f21445b, this.f21446c), this.f21445b, this.f21446c) : new g43(g(this.f21444a, this.f21445b, this.f21446c), this.f21446c, this.f21445b);
    }
}
