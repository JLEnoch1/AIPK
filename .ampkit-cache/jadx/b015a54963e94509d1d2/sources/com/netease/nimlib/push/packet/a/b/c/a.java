package com.netease.nimlib.push.packet.a.b.c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    private static int a(int i) {
        int i2 = 0;
        while ((i & 1) == 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (b.c(length, iArr2)) {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
        int iA = 0;
        if (b.b(length, iArr2)) {
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] iArrA = b.a(length, iArr2);
        int[] iArrA2 = b.a(length);
        iArrA2[0] = 1;
        int iA2 = (1 & iArrA[0]) == 0 ? a(iArr, iArrA, length, iArrA2, 0) : 0;
        if (b.b(length, iArrA)) {
            a(iArr, iA2, iArrA2, iArr3);
            return;
        }
        int[] iArrA3 = b.a(length, iArr);
        int[] iArrA4 = b.a(length);
        int i = length;
        while (true) {
            int i2 = i - 1;
            if (iArrA[i2] == 0 && iArrA3[i2] == 0) {
                i--;
            } else if (b.b(i, iArrA, iArrA3)) {
                b.c(i, iArrA3, iArrA);
                iA2 = a(iArr, iArrA, i, iArrA2, iA2 + (b.c(length, iArrA4, iArrA2) - iA));
                if (b.b(i, iArrA)) {
                    a(iArr, iA2, iArrA2, iArr3);
                    return;
                }
            } else {
                b.c(i, iArrA, iArrA3);
                iA = a(iArr, iArrA3, i, iArrA4, iA + (b.c(length, iArrA2, iArrA4) - iA2));
                if (b.b(i, iArrA3)) {
                    a(iArr, iA, iArrA4, iArr3);
                    return;
                }
            }
        }
    }

    private static void a(int[] iArr, int i, int[] iArr2, int[] iArr3) {
        if (i < 0) {
            b.a(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    private static int a(int[] iArr, int[] iArr2, int i, int[] iArr3, int i2) {
        int i3;
        int iC;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            i3 = iArr2[0];
            if (i3 != 0) {
                break;
            }
            b.b(i, iArr2, 0);
            i4 += 32;
        }
        int iA = a(i3);
        if (iA > 0) {
            b.a(i, iArr2, iA, 0);
            i4 += iA;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if ((iArr3[0] & 1) != 0) {
                if (i2 < 0) {
                    iC = b.a(length, iArr, iArr3);
                } else {
                    iC = b.c(length, iArr, iArr3);
                }
                i2 += iC;
            }
            b.a(length, iArr3, i2);
        }
        return i2;
    }
}
