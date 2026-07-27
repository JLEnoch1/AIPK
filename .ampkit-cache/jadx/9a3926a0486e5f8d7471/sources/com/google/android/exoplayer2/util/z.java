package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f4823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4826d;

    public z(byte[] bArr, int i6, int i7) {
        i(bArr, i6, i7);
    }

    private void a() {
        int i6;
        int i7 = this.f4825c;
        a.g(i7 >= 0 && (i7 < (i6 = this.f4824b) || (i7 == i6 && this.f4826d == 0)));
    }

    private int f() {
        int i6 = 0;
        while (!d()) {
            i6++;
        }
        return ((1 << i6) - 1) + (i6 > 0 ? e(i6) : 0);
    }

    private boolean j(int i6) {
        if (2 <= i6 && i6 < this.f4824b) {
            byte[] bArr = this.f4823a;
            if (bArr[i6] == 3 && bArr[i6 - 2] == 0 && bArr[i6 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean b(int i6) {
        int i7 = this.f4825c;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        int i10 = (this.f4826d + i6) - (i8 * 8);
        if (i10 > 7) {
            i9++;
            i10 -= 8;
        }
        while (true) {
            i7++;
            if (i7 > i9 || i9 >= this.f4824b) {
                break;
            }
            if (j(i7)) {
                i9++;
                i7 += 2;
            }
        }
        int i11 = this.f4824b;
        if (i9 >= i11) {
            return i9 == i11 && i10 == 0;
        }
        return true;
    }

    public boolean c() {
        int i6 = this.f4825c;
        int i7 = this.f4826d;
        int i8 = 0;
        while (this.f4825c < this.f4824b && !d()) {
            i8++;
        }
        boolean z5 = this.f4825c == this.f4824b;
        this.f4825c = i6;
        this.f4826d = i7;
        return !z5 && b((i8 * 2) + 1);
    }

    public boolean d() {
        boolean z5 = (this.f4823a[this.f4825c] & (128 >> this.f4826d)) != 0;
        k();
        return z5;
    }

    public int e(int i6) {
        int i7;
        this.f4826d += i6;
        int i8 = 0;
        while (true) {
            i7 = this.f4826d;
            if (i7 <= 8) {
                break;
            }
            int i9 = i7 - 8;
            this.f4826d = i9;
            byte[] bArr = this.f4823a;
            int i10 = this.f4825c;
            i8 |= (bArr[i10] & 255) << i9;
            if (!j(i10 + 1)) {
                i = 1;
            }
            this.f4825c = i10 + i;
        }
        byte[] bArr2 = this.f4823a;
        int i11 = this.f4825c;
        int i12 = ((-1) >>> (32 - i6)) & (i8 | ((bArr2[i11] & 255) >> (8 - i7)));
        if (i7 == 8) {
            this.f4826d = 0;
            this.f4825c = i11 + (j(i11 + 1) ? 2 : 1);
        }
        a();
        return i12;
    }

    public int g() {
        int iF = f();
        return (iF % 2 == 0 ? -1 : 1) * ((iF + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] bArr, int i6, int i7) {
        this.f4823a = bArr;
        this.f4825c = i6;
        this.f4824b = i7;
        this.f4826d = 0;
        a();
    }

    public void k() {
        int i6 = this.f4826d + 1;
        this.f4826d = i6;
        if (i6 == 8) {
            this.f4826d = 0;
            int i7 = this.f4825c;
            this.f4825c = i7 + (j(i7 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i6) {
        int i7 = this.f4825c;
        int i8 = i6 / 8;
        int i9 = i7 + i8;
        this.f4825c = i9;
        int i10 = this.f4826d + (i6 - (i8 * 8));
        this.f4826d = i10;
        if (i10 > 7) {
            this.f4825c = i9 + 1;
            this.f4826d = i10 - 8;
        }
        while (true) {
            i7++;
            if (i7 > this.f4825c) {
                a();
                return;
            } else if (j(i7)) {
                this.f4825c++;
                i7 += 2;
            }
        }
    }
}
