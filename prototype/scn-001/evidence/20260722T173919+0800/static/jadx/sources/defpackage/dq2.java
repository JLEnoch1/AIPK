package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f20239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20241c;
    private int d;

    public dq2(byte[] bArr, int i, int i2) {
        i(bArr, i, i2);
    }

    private void a() {
        int i;
        int i2 = this.f20241c;
        mf.g(i2 >= 0 && (i2 < (i = this.f20240b) || (i2 == i && this.d == 0)));
    }

    private int f() {
        int i = 0;
        while (!d()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? e(i) : 0);
    }

    private boolean j(int i) {
        if (2 <= i && i < this.f20240b) {
            byte[] bArr = this.f20239a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean b(int i) {
        int i2 = this.f20241c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.d + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.f20240b) {
                break;
            }
            if (j(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.f20240b;
        if (i4 >= i6) {
            return i4 == i6 && i5 == 0;
        }
        return true;
    }

    public boolean c() {
        int i = this.f20241c;
        int i2 = this.d;
        int i3 = 0;
        while (this.f20241c < this.f20240b && !d()) {
            i3++;
        }
        boolean z = this.f20241c == this.f20240b;
        this.f20241c = i;
        this.d = i2;
        return !z && b((i3 * 2) + 1);
    }

    public boolean d() {
        boolean z = (this.f20239a[this.f20241c] & (128 >> this.d)) != 0;
        k();
        return z;
    }

    public int e(int i) {
        int i2;
        this.d += i;
        int i3 = 0;
        while (true) {
            i2 = this.d;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.d = i4;
            byte[] bArr = this.f20239a;
            int i5 = this.f20241c;
            i3 |= (bArr[i5] & 255) << i4;
            if (!j(i5 + 1)) {
                i = 1;
            }
            this.f20241c = i5 + i;
        }
        byte[] bArr2 = this.f20239a;
        int i6 = this.f20241c;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.d = 0;
            this.f20241c = i6 + (j(i6 + 1) ? 2 : 1);
        }
        a();
        return i7;
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] bArr, int i, int i2) {
        this.f20239a = bArr;
        this.f20241c = i;
        this.f20240b = i2;
        this.d = 0;
        a();
    }

    public void k() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            int i2 = this.f20241c;
            this.f20241c = i2 + (j(i2 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i) {
        int i2 = this.f20241c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f20241c = i4;
        int i5 = this.d + (i - (i3 * 8));
        this.d = i5;
        if (i5 > 7) {
            this.f20241c = i4 + 1;
            this.d = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.f20241c) {
                a();
                return;
            } else if (j(i2)) {
                this.f20241c++;
                i2 += 2;
            }
        }
    }
}
