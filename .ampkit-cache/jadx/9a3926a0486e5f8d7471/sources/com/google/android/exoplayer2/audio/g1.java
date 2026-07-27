package com.google.android.exoplayer2.audio;

import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f3507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f3508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f3511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final short[] f3513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private short[] f3514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private short[] f3516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private short[] f3518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f3521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f3523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f3524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f3525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f3526v;

    public g1(int i6, int i7, float f6, float f7, int i8) {
        this.f3505a = i6;
        this.f3506b = i7;
        this.f3507c = f6;
        this.f3508d = f7;
        this.f3509e = i6 / i8;
        this.f3510f = i6 / 400;
        int i9 = i6 / 65;
        this.f3511g = i9;
        int i10 = i9 * 2;
        this.f3512h = i10;
        this.f3513i = new short[i10];
        this.f3514j = new short[i10 * i7];
        this.f3516l = new short[i10 * i7];
        this.f3518n = new short[i10 * i7];
    }

    private void a(float f6, int i6) {
        int i7;
        int i8;
        if (this.f3517m == i6) {
            return;
        }
        int i9 = this.f3505a;
        int i10 = (int) (i9 / f6);
        while (true) {
            if (i10 <= 16384 && i9 <= 16384) {
                break;
            }
            i10 /= 2;
            i9 /= 2;
        }
        n(i6);
        int i11 = 0;
        while (true) {
            int i12 = this.f3519o;
            if (i11 >= i12 - 1) {
                t(i12 - 1);
                return;
            }
            while (true) {
                i7 = this.f3520p;
                int i13 = (i7 + 1) * i10;
                i8 = this.f3521q;
                if (i13 <= i8 * i9) {
                    break;
                }
                this.f3516l = f(this.f3516l, this.f3517m, 1);
                int i14 = 0;
                while (true) {
                    int i15 = this.f3506b;
                    if (i14 < i15) {
                        this.f3516l[(this.f3517m * i15) + i14] = m(this.f3518n, (i15 * i11) + i14, i9, i10);
                        i14++;
                    }
                }
                this.f3521q++;
                this.f3517m++;
            }
            int i16 = i7 + 1;
            this.f3520p = i16;
            if (i16 == i9) {
                this.f3520p = 0;
                com.google.android.exoplayer2.util.a.g(i8 == i10);
                this.f3521q = 0;
            }
            i11++;
        }
    }

    private void b(float f6) {
        int iV;
        int i6 = this.f3515k;
        if (i6 < this.f3512h) {
            return;
        }
        int i7 = 0;
        do {
            if (this.f3522r > 0) {
                iV = c(i7);
            } else {
                int iG = g(this.f3514j, i7);
                double d6 = f6;
                short[] sArr = this.f3514j;
                iV = d6 > 1.0d ? iG + v(sArr, i7, f6, iG) : l(sArr, i7, f6, iG);
            }
            i7 += iV;
        } while (this.f3512h + i7 <= i6);
        u(i7);
    }

    private int c(int i6) {
        int iMin = Math.min(this.f3512h, this.f3522r);
        d(this.f3514j, i6, iMin);
        this.f3522r -= iMin;
        return iMin;
    }

    private void d(short[] sArr, int i6, int i7) {
        short[] sArrF = f(this.f3516l, this.f3517m, i7);
        this.f3516l = sArrF;
        int i8 = this.f3506b;
        System.arraycopy(sArr, i6 * i8, sArrF, this.f3517m * i8, i8 * i7);
        this.f3517m += i7;
    }

    private void e(short[] sArr, int i6, int i7) {
        int i8 = this.f3512h / i7;
        int i9 = this.f3506b;
        int i10 = i7 * i9;
        int i11 = i6 * i9;
        for (int i12 = 0; i12 < i8; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 += sArr[(i12 * i10) + i11 + i14];
            }
            this.f3513i[i12] = (short) (i13 / i10);
        }
    }

    private short[] f(short[] sArr, int i6, int i7) {
        int length = sArr.length;
        int i8 = this.f3506b;
        int i9 = length / i8;
        return i6 + i7 <= i9 ? sArr : Arrays.copyOf(sArr, (((i9 * 3) / 2) + i7) * i8);
    }

    private int g(short[] sArr, int i6) {
        int iH;
        int i7 = this.f3505a;
        int i8 = i7 > 4000 ? i7 / 4000 : 1;
        if (this.f3506b == 1 && i8 == 1) {
            iH = h(sArr, i6, this.f3510f, this.f3511g);
        } else {
            e(sArr, i6, i8);
            int iH2 = h(this.f3513i, 0, this.f3510f / i8, this.f3511g / i8);
            if (i8 != 1) {
                int i9 = iH2 * i8;
                int i10 = i8 * 4;
                int i11 = i9 - i10;
                int i12 = i9 + i10;
                int i13 = this.f3510f;
                if (i11 < i13) {
                    i11 = i13;
                }
                int i14 = this.f3511g;
                if (i12 > i14) {
                    i12 = i14;
                }
                if (this.f3506b == 1) {
                    iH = h(sArr, i6, i11, i12);
                } else {
                    e(sArr, i6, 1);
                    iH = h(this.f3513i, 0, i11, i12);
                }
            } else {
                iH = iH2;
            }
        }
        int i15 = p(this.f3525u, this.f3526v) ? this.f3523s : iH;
        this.f3524t = this.f3525u;
        this.f3523s = iH;
        return i15;
    }

    private int h(short[] sArr, int i6, int i7, int i8) {
        int i9 = i6 * this.f3506b;
        int i10 = 255;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i7 <= i8) {
            int iAbs = 0;
            for (int i14 = 0; i14 < i7; i14++) {
                iAbs += Math.abs(sArr[i9 + i14] - sArr[(i9 + i7) + i14]);
            }
            if (iAbs * i12 < i11 * i7) {
                i12 = i7;
                i11 = iAbs;
            }
            if (iAbs * i10 > i13 * i7) {
                i10 = i7;
                i13 = iAbs;
            }
            i7++;
        }
        this.f3525u = i11 / i12;
        this.f3526v = i13 / i10;
        return i12;
    }

    private int l(short[] sArr, int i6, float f6, int i7) {
        int i8;
        if (f6 < 0.5f) {
            i8 = (int) ((i7 * f6) / (1.0f - f6));
        } else {
            this.f3522r = (int) ((i7 * ((2.0f * f6) - 1.0f)) / (1.0f - f6));
            i8 = i7;
        }
        int i9 = i7 + i8;
        short[] sArrF = f(this.f3516l, this.f3517m, i9);
        this.f3516l = sArrF;
        int i10 = this.f3506b;
        System.arraycopy(sArr, i6 * i10, sArrF, this.f3517m * i10, i10 * i7);
        o(i8, this.f3506b, this.f3516l, this.f3517m + i7, sArr, i6 + i7, sArr, i6);
        this.f3517m += i9;
        return i8;
    }

    private short m(short[] sArr, int i6, int i7, int i8) {
        short s5 = sArr[i6];
        short s6 = sArr[i6 + this.f3506b];
        int i9 = this.f3521q * i7;
        int i10 = this.f3520p;
        int i11 = i10 * i8;
        int i12 = (i10 + 1) * i8;
        int i13 = i12 - i9;
        int i14 = i12 - i11;
        return (short) (((s5 * i13) + ((i14 - i13) * s6)) / i14);
    }

    private void n(int i6) {
        int i7 = this.f3517m - i6;
        short[] sArrF = f(this.f3518n, this.f3519o, i7);
        this.f3518n = sArrF;
        short[] sArr = this.f3516l;
        int i8 = this.f3506b;
        System.arraycopy(sArr, i6 * i8, sArrF, this.f3519o * i8, i8 * i7);
        this.f3517m = i6;
        this.f3519o += i7;
    }

    private static void o(int i6, int i7, short[] sArr, int i8, short[] sArr2, int i9, short[] sArr3, int i10) {
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = (i8 * i7) + i11;
            int i13 = (i10 * i7) + i11;
            int i14 = (i9 * i7) + i11;
            for (int i15 = 0; i15 < i6; i15++) {
                sArr[i12] = (short) (((sArr2[i14] * (i6 - i15)) + (sArr3[i13] * i15)) / i6);
                i12 += i7;
                i14 += i7;
                i13 += i7;
            }
        }
    }

    private boolean p(int i6, int i7) {
        return i6 != 0 && this.f3523s != 0 && i7 <= i6 * 3 && i6 * 2 > this.f3524t * 3;
    }

    private void q() {
        int i6 = this.f3517m;
        float f6 = this.f3507c;
        float f7 = this.f3508d;
        float f8 = f6 / f7;
        float f9 = this.f3509e * f7;
        double d6 = f8;
        if (d6 > 1.00001d || d6 < 0.99999d) {
            b(f8);
        } else {
            d(this.f3514j, 0, this.f3515k);
            this.f3515k = 0;
        }
        if (f9 != 1.0f) {
            a(f9, i6);
        }
    }

    private void t(int i6) {
        if (i6 == 0) {
            return;
        }
        short[] sArr = this.f3518n;
        int i7 = this.f3506b;
        System.arraycopy(sArr, i6 * i7, sArr, 0, (this.f3519o - i6) * i7);
        this.f3519o -= i6;
    }

    private void u(int i6) {
        int i7 = this.f3515k - i6;
        short[] sArr = this.f3514j;
        int i8 = this.f3506b;
        System.arraycopy(sArr, i6 * i8, sArr, 0, i8 * i7);
        this.f3515k = i7;
    }

    private int v(short[] sArr, int i6, float f6, int i7) {
        int i8;
        if (f6 >= 2.0f) {
            i8 = (int) (i7 / (f6 - 1.0f));
        } else {
            this.f3522r = (int) ((i7 * (2.0f - f6)) / (f6 - 1.0f));
            i8 = i7;
        }
        short[] sArrF = f(this.f3516l, this.f3517m, i8);
        this.f3516l = sArrF;
        o(i8, this.f3506b, sArrF, this.f3517m, sArr, i6, sArr, i6 + i7);
        this.f3517m += i8;
        return i8;
    }

    public void i() {
        this.f3515k = 0;
        this.f3517m = 0;
        this.f3519o = 0;
        this.f3520p = 0;
        this.f3521q = 0;
        this.f3522r = 0;
        this.f3523s = 0;
        this.f3524t = 0;
        this.f3525u = 0;
        this.f3526v = 0;
    }

    public void j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f3506b, this.f3517m);
        shortBuffer.put(this.f3516l, 0, this.f3506b * iMin);
        int i6 = this.f3517m - iMin;
        this.f3517m = i6;
        short[] sArr = this.f3516l;
        int i7 = this.f3506b;
        System.arraycopy(sArr, iMin * i7, sArr, 0, i6 * i7);
    }

    public int k() {
        return this.f3517m * this.f3506b * 2;
    }

    public void r() {
        int i6;
        int i7 = this.f3515k;
        float f6 = this.f3507c;
        float f7 = this.f3508d;
        int i8 = this.f3517m + ((int) ((((i7 / (f6 / f7)) + this.f3519o) / (this.f3509e * f7)) + 0.5f));
        this.f3514j = f(this.f3514j, i7, (this.f3512h * 2) + i7);
        int i9 = 0;
        while (true) {
            i6 = this.f3512h;
            int i10 = this.f3506b;
            if (i9 >= i6 * 2 * i10) {
                break;
            }
            this.f3514j[(i10 * i7) + i9] = 0;
            i9++;
        }
        this.f3515k += i6 * 2;
        q();
        if (this.f3517m > i8) {
            this.f3517m = i8;
        }
        this.f3515k = 0;
        this.f3522r = 0;
        this.f3519o = 0;
    }

    public void s(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i6 = this.f3506b;
        int i7 = iRemaining / i6;
        short[] sArrF = f(this.f3514j, this.f3515k, i7);
        this.f3514j = sArrF;
        shortBuffer.get(sArrF, this.f3515k * this.f3506b, ((i6 * i7) * 2) / 2);
        this.f3515k += i7;
        q();
    }
}
