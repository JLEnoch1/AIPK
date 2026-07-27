package defpackage;

import androidx.core.view.MotionEventCompat;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class bq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f2211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2213c;
    private int d;

    public bq2() {
        this.f2211a = p54.f;
    }

    private void a() {
        int i;
        int i2 = this.f2212b;
        mf.g(i2 >= 0 && (i2 < (i = this.d) || (i2 == i && this.f2213c == 0)));
    }

    public int b() {
        return ((this.d - this.f2212b) * 8) - this.f2213c;
    }

    public void c() {
        if (this.f2213c == 0) {
            return;
        }
        this.f2213c = 0;
        this.f2212b++;
        a();
    }

    public int d() {
        mf.g(this.f2213c == 0);
        return this.f2212b;
    }

    public int e() {
        return (this.f2212b * 8) + this.f2213c;
    }

    public void f(int i, int i2) {
        if (i2 < 32) {
            i &= (1 << i2) - 1;
        }
        int iMin = Math.min(8 - this.f2213c, i2);
        int i3 = this.f2213c;
        int i4 = (8 - i3) - iMin;
        int i5 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i3) | ((1 << i4) - 1);
        byte[] bArr = this.f2211a;
        int i6 = this.f2212b;
        byte b2 = (byte) (i5 & bArr[i6]);
        bArr[i6] = b2;
        int i7 = i2 - iMin;
        bArr[i6] = (byte) (b2 | ((i >>> i7) << i4));
        int i8 = i6 + 1;
        while (i7 > 8) {
            this.f2211a[i8] = (byte) (i >>> (i7 - 8));
            i7 -= 8;
            i8++;
        }
        int i9 = 8 - i7;
        byte[] bArr2 = this.f2211a;
        byte b3 = (byte) (bArr2[i8] & ((1 << i9) - 1));
        bArr2[i8] = b3;
        bArr2[i8] = (byte) (((i & ((1 << i7) - 1)) << i9) | b3);
        r(i2);
        a();
    }

    public boolean g() {
        boolean z = (this.f2211a[this.f2212b] & (128 >> this.f2213c)) != 0;
        q();
        return z;
    }

    public int h(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.f2213c += i;
        int i3 = 0;
        while (true) {
            i2 = this.f2213c;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f2213c = i4;
            byte[] bArr = this.f2211a;
            int i5 = this.f2212b;
            this.f2212b = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.f2211a;
        int i6 = this.f2212b;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f2213c = 0;
            this.f2212b = i6 + 1;
        }
        a();
        return i7;
    }

    public void i(byte[] bArr, int i, int i2) {
        int i3 = (i2 >> 3) + i;
        while (i < i3) {
            byte[] bArr2 = this.f2211a;
            int i4 = this.f2212b;
            int i5 = i4 + 1;
            this.f2212b = i5;
            byte b2 = bArr2[i4];
            int i6 = this.f2213c;
            byte b3 = (byte) (b2 << i6);
            bArr[i] = b3;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b3);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        byte b4 = (byte) (bArr[i3] & (255 >> i7));
        bArr[i3] = b4;
        int i8 = this.f2213c;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.f2211a;
            int i9 = this.f2212b;
            this.f2212b = i9 + 1;
            bArr[i3] = (byte) (b4 | ((bArr3[i9] & 255) << i8));
            this.f2213c = i8 - 8;
        }
        int i10 = this.f2213c + i7;
        this.f2213c = i10;
        byte[] bArr4 = this.f2211a;
        int i11 = this.f2212b;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i3]);
        if (i10 == 8) {
            this.f2213c = 0;
            this.f2212b = i11 + 1;
        }
        a();
    }

    public long j(int i) {
        return i <= 32 ? p54.f1(h(i)) : p54.e1(h(i - 32), h(32));
    }

    public void k(byte[] bArr, int i, int i2) {
        mf.g(this.f2213c == 0);
        System.arraycopy(this.f2211a, this.f2212b, bArr, i, i2);
        this.f2212b += i2;
        a();
    }

    public String l(int i, Charset charset) {
        byte[] bArr = new byte[i];
        k(bArr, 0, i);
        return new String(bArr, charset);
    }

    public void m(cq2 cq2Var) {
        o(cq2Var.e(), cq2Var.g());
        p(cq2Var.f() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i) {
        this.f2211a = bArr;
        this.f2212b = 0;
        this.f2213c = 0;
        this.d = i;
    }

    public void p(int i) {
        int i2 = i / 8;
        this.f2212b = i2;
        this.f2213c = i - (i2 * 8);
        a();
    }

    public void q() {
        int i = this.f2213c + 1;
        this.f2213c = i;
        if (i == 8) {
            this.f2213c = 0;
            this.f2212b++;
        }
        a();
    }

    public void r(int i) {
        int i2 = i / 8;
        int i3 = this.f2212b + i2;
        this.f2212b = i3;
        int i4 = this.f2213c + (i - (i2 * 8));
        this.f2213c = i4;
        if (i4 > 7) {
            this.f2212b = i3 + 1;
            this.f2213c = i4 - 8;
        }
        a();
    }

    public void s(int i) {
        mf.g(this.f2213c == 0);
        this.f2212b += i;
        a();
    }

    public bq2(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public bq2(byte[] bArr, int i) {
        this.f2211a = bArr;
        this.d = i;
    }
}
