package defpackage;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class cq2 {
    private static final char[] d = {'\r', '\n'};
    private static final char[] e = {'\n'};
    private static final ImmutableSet<Charset> f = ImmutableSet.of(iw.f22874a, iw.f22876c, iw.f, iw.d, iw.e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f19908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19910c;

    public cq2() {
        this.f19908a = p54.f;
    }

    private void U(Charset charset) {
        if (k(charset, d) == '\r') {
            k(charset, e);
        }
    }

    private int d(Charset charset) {
        int i;
        if (charset.equals(iw.f22876c) || charset.equals(iw.f22874a)) {
            i = 1;
        } else {
            if (!charset.equals(iw.f) && !charset.equals(iw.e) && !charset.equals(iw.d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i = 2;
        }
        int i2 = this.f19909b;
        while (true) {
            int i3 = this.f19910c;
            if (i2 >= i3 - (i - 1)) {
                return i3;
            }
            if ((charset.equals(iw.f22876c) || charset.equals(iw.f22874a)) && p54.x0(this.f19908a[i2])) {
                return i2;
            }
            if (charset.equals(iw.f) || charset.equals(iw.d)) {
                byte[] bArr = this.f19908a;
                if (bArr[i2] == 0 && p54.x0(bArr[i2 + 1])) {
                    return i2;
                }
            }
            if (charset.equals(iw.e)) {
                byte[] bArr2 = this.f19908a;
                if (bArr2[i2 + 1] == 0 && p54.x0(bArr2[i2])) {
                    return i2;
                }
            }
            i2 += i;
        }
    }

    private char k(Charset charset, char[] cArr) {
        char c2;
        int i = 1;
        if ((charset.equals(iw.f22876c) || charset.equals(iw.f22874a)) && a() >= 1) {
            c2 = Chars.c(z34.c(this.f19908a[this.f19909b]));
        } else {
            if ((!charset.equals(iw.f) && !charset.equals(iw.d)) || a() < 2) {
                if (charset.equals(iw.e) && a() >= 2) {
                    byte[] bArr = this.f19908a;
                    int i2 = this.f19909b;
                    c2 = Chars.f(bArr[i2 + 1], bArr[i2]);
                }
                return (char) 0;
            }
            byte[] bArr2 = this.f19908a;
            int i3 = this.f19909b;
            c2 = Chars.f(bArr2[i3], bArr2[i3 + 1]);
            i = 2;
        }
        if (Chars.e(cArr, c2)) {
            this.f19909b += i;
            return Chars.c(c2);
        }
        return (char) 0;
    }

    public String A(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f19909b;
        int i3 = (i2 + i) - 1;
        String strE = p54.E(this.f19908a, i2, (i3 >= this.f19910c || this.f19908a[i3] != 0) ? i : i - 1);
        this.f19909b += i;
        return strE;
    }

    public short B() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) << 8;
        this.f19909b = i2 + 1;
        return (short) ((bArr[i2] & 255) | i3);
    }

    public String C(int i) {
        return D(i, iw.f22876c);
    }

    public String D(int i, Charset charset) {
        String str = new String(this.f19908a, this.f19909b, i, charset);
        this.f19909b += i;
        return str;
    }

    public int E() {
        return (F() << 21) | (F() << 14) | (F() << 7) | F();
    }

    public int F() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        this.f19909b = i + 1;
        return bArr[i] & 255;
    }

    public int G() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = (bArr[i2] & 255) | ((bArr[i] & 255) << 8);
        this.f19909b = i2 + 1 + 2;
        return i3;
    }

    public long H() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        long j = (((long) bArr[i]) & 255) << 24;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 16) | ((((long) bArr[i3]) & 255) << 8);
        this.f19909b = i4 + 1;
        return j2 | (((long) bArr[i4]) & 255);
    }

    public int I() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8);
        this.f19909b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    public int J() {
        int iO = o();
        if (iO >= 0) {
            return iO;
        }
        throw new IllegalStateException("Top bit not zero: " + iO);
    }

    public long K() {
        long jY = y();
        if (jY >= 0) {
            return jY;
        }
        throw new IllegalStateException("Top bit not zero: " + jY);
    }

    public int L() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) << 8;
        this.f19909b = i2 + 1;
        return (bArr[i2] & 255) | i3;
    }

    public long M() {
        int i;
        int i2;
        long j = this.f19908a[this.f19909b];
        int i3 = 7;
        while (true) {
            if (i3 < 0) {
                break;
            }
            int i4 = 1 << i3;
            if ((((long) i4) & j) != 0) {
                i3--;
            } else if (i3 < 6) {
                j &= (long) (i4 - 1);
                i2 = 7 - i3;
            } else if (i3 == 7) {
                i2 = 1;
            }
        }
        i2 = 0;
        if (i2 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
        }
        for (i = 1; i < i2; i++) {
            byte b2 = this.f19908a[this.f19909b + i];
            if ((b2 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
            }
            j = (j << 6) | ((long) (b2 & 63));
        }
        this.f19909b += i2;
        return j;
    }

    @Nullable
    public Charset N() {
        if (a() >= 3) {
            byte[] bArr = this.f19908a;
            int i = this.f19909b;
            if (bArr[i] == -17 && bArr[i + 1] == -69 && bArr[i + 2] == -65) {
                this.f19909b = i + 3;
                return iw.f22876c;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f19908a;
        int i2 = this.f19909b;
        byte b2 = bArr2[i2];
        if (b2 == -2 && bArr2[i2 + 1] == -1) {
            this.f19909b = i2 + 2;
            return iw.d;
        }
        if (b2 != -1 || bArr2[i2 + 1] != -2) {
            return null;
        }
        this.f19909b = i2 + 2;
        return iw.e;
    }

    public void O(int i) {
        Q(b() < i ? new byte[i] : this.f19908a, i);
    }

    public void P(byte[] bArr) {
        Q(bArr, bArr.length);
    }

    public void Q(byte[] bArr, int i) {
        this.f19908a = bArr;
        this.f19910c = i;
        this.f19909b = 0;
    }

    public void R(int i) {
        mf.a(i >= 0 && i <= this.f19908a.length);
        this.f19910c = i;
    }

    public void S(int i) {
        mf.a(i >= 0 && i <= this.f19910c);
        this.f19909b = i;
    }

    public void T(int i) {
        S(this.f19909b + i);
    }

    public int a() {
        return this.f19910c - this.f19909b;
    }

    public int b() {
        return this.f19908a.length;
    }

    public void c(int i) {
        if (i > b()) {
            this.f19908a = Arrays.copyOf(this.f19908a, i);
        }
    }

    public byte[] e() {
        return this.f19908a;
    }

    public int f() {
        return this.f19909b;
    }

    public int g() {
        return this.f19910c;
    }

    public int h() {
        return this.f19908a[this.f19909b] & 255;
    }

    public void i(bq2 bq2Var, int i) {
        j(bq2Var.f2211a, 0, i);
        bq2Var.p(0);
    }

    public void j(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f19908a, this.f19909b, bArr, i, i2);
        this.f19909b += i2;
    }

    @Nullable
    public String l(char c2) {
        if (a() == 0) {
            return null;
        }
        int i = this.f19909b;
        while (i < this.f19910c && this.f19908a[i] != c2) {
            i++;
        }
        byte[] bArr = this.f19908a;
        int i2 = this.f19909b;
        String strE = p54.E(bArr, i2, i - i2);
        this.f19909b = i;
        if (i < this.f19910c) {
            this.f19909b = i + 1;
        }
        return strE;
    }

    public double m() {
        return Double.longBitsToDouble(y());
    }

    public float n() {
        return Float.intBitsToFloat(o());
    }

    public int o() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        int i6 = i4 | ((bArr[i3] & 255) << 8);
        this.f19909b = i5 + 1;
        return (bArr[i5] & 255) | i6;
    }

    public int p() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        this.f19909b = i3 + 1;
        return (bArr[i3] & 255) | i4;
    }

    @Nullable
    public String q() {
        return r(iw.f22876c);
    }

    @Nullable
    public String r(Charset charset) {
        mf.b(f.contains(charset), "Unsupported charset: " + charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(iw.f22874a)) {
            N();
        }
        String strD = D(d(charset) - this.f19909b, charset);
        if (this.f19909b == this.f19910c) {
            return strD;
        }
        U(charset);
        return strD;
    }

    public int s() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        this.f19909b = i5 + 1;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    public long t() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        long j = ((long) bArr[i]) & 255;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 8) | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 24);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 40);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 48);
        this.f19909b = i8 + 1;
        return j6 | ((((long) bArr[i8]) & 255) << 56);
    }

    public short u() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.f19909b = i2 + 1;
        return (short) (((bArr[i2] & 255) << 8) | i3);
    }

    public long v() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        long j = ((long) bArr[i]) & 255;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 8) | ((((long) bArr[i3]) & 255) << 16);
        this.f19909b = i4 + 1;
        return j2 | ((((long) bArr[i4]) & 255) << 24);
    }

    public int w() {
        int iS = s();
        if (iS >= 0) {
            return iS;
        }
        throw new IllegalStateException("Top bit not zero: " + iS);
    }

    public int x() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        this.f19909b = i2 + 1;
        return ((bArr[i2] & 255) << 8) | i3;
    }

    public long y() {
        byte[] bArr = this.f19908a;
        int i = this.f19909b;
        int i2 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 8);
        this.f19909b = i8 + 1;
        return j6 | (((long) bArr[i8]) & 255);
    }

    @Nullable
    public String z() {
        return l((char) 0);
    }

    public cq2(int i) {
        this.f19908a = new byte[i];
        this.f19910c = i;
    }

    public cq2(byte[] bArr) {
        this.f19908a = bArr;
        this.f19910c = bArr.length;
    }

    public cq2(byte[] bArr, int i) {
        this.f19908a = bArr;
        this.f19910c = i;
    }
}
