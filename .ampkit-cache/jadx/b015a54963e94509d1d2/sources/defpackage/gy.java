package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class gy extends fn2 {
    static final char[] d = "0123456789-$:/.+ABCD".toCharArray();
    static final int[] e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    private static final char[] f = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f21680a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f21681b = new int[80];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21682c = 0;

    static boolean h(char[] cArr, char c2) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c3 == c2) {
                    return true;
                }
            }
        }
        return false;
    }

    private void i(int i) {
        int[] iArr = this.f21681b;
        int i2 = this.f21682c;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.f21682c = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f21681b = iArr2;
        }
    }

    private int j() throws NotFoundException {
        for (int i = 1; i < this.f21682c; i += 2) {
            int iL = l(i);
            if (iL != -1 && h(f, d[iL])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.f21681b[i3];
                }
                if (i == 1 || this.f21681b[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private void k(om omVar) throws NotFoundException {
        int i = 0;
        this.f21682c = 0;
        int iF = omVar.f(0);
        int iG = omVar.g();
        if (iF >= iG) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = true;
        while (iF < iG) {
            if (omVar.c(iF) ^ z) {
                i++;
            } else {
                i(i);
                z = !z;
                i = 1;
            }
            iF++;
        }
        i(i);
    }

    private int l(int i) {
        int i2 = i + 7;
        if (i2 >= this.f21682c) {
            return -1;
        }
        int[] iArr = this.f21681b;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = e;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }

    private void m(int i) throws NotFoundException {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f21680a.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = e[this.f21680a.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.f21681b[i3 + i6];
                iArr2[i7] = iArr2[i7] + 1;
                i5 >>= 1;
            }
            if (i4 >= length) {
                break;
            }
            i3 += 8;
            i4++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = 0.0f;
            int i9 = i8 + 2;
            int i10 = iArr[i9];
            int i11 = iArr2[i9];
            float f2 = ((iArr[i8] / iArr2[i8]) + (i10 / i11)) / 2.0f;
            fArr2[i9] = f2;
            fArr[i8] = f2;
            fArr[i9] = ((i10 * 2.0f) + 1.5f) / i11;
        }
        loop3: while (true) {
            int i12 = e[this.f21680a.charAt(i2)];
            for (int i13 = 6; i13 >= 0; i13--) {
                int i14 = (i13 & 1) + ((i12 & 1) << 1);
                float f3 = this.f21681b[i + i13];
                if (f3 < fArr2[i14] || f3 > fArr[i14]) {
                    break loop3;
                }
                i12 >>= 1;
            }
            if (i2 >= length) {
                return;
            }
            i += 8;
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Arrays.fill(this.f21681b, 0);
        k(omVar);
        int iJ = j();
        this.f21680a.setLength(0);
        int i2 = iJ;
        do {
            int iL = l(i2);
            if (iL == -1) {
                throw NotFoundException.getNotFoundInstance();
            }
            this.f21680a.append((char) iL);
            i2 += 8;
            if (this.f21680a.length() > 1 && h(f, d[iL])) {
                break;
            }
        } while (i2 < this.f21682c);
        int i3 = i2 - 1;
        int i4 = this.f21681b[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.f21681b[i2 + i6];
        }
        if (i2 < this.f21682c && i4 < i5 / 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        m(iJ);
        for (int i7 = 0; i7 < this.f21680a.length(); i7++) {
            StringBuilder sb = this.f21680a;
            sb.setCharAt(i7, d[sb.charAt(i7)]);
        }
        char cCharAt = this.f21680a.charAt(0);
        char[] cArr = f;
        if (!h(cArr, cCharAt)) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb2 = this.f21680a;
        if (!h(cArr, sb2.charAt(sb2.length() - 1))) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (this.f21680a.length() <= 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
            StringBuilder sb3 = this.f21680a;
            sb3.deleteCharAt(sb3.length() - 1);
            this.f21680a.deleteCharAt(0);
        }
        int i8 = 0;
        for (int i9 = 0; i9 < iJ; i9++) {
            i8 += this.f21681b[i9];
        }
        float f2 = i8;
        while (iJ < i3) {
            i8 += this.f21681b[iJ];
            iJ++;
        }
        float f3 = i;
        return new g83(this.f21680a.toString(), null, new q83[]{new q83(f2, f3), new q83(i8, f3)}, BarcodeFormat.CODABAR);
    }
}
