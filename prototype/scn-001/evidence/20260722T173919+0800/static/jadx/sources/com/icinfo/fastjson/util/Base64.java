package com.icinfo.fastjson.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Base64 {
    public static final char[] CA;
    public static final int[] IA;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = charArray;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            IA[CA[i]] = i;
        }
        IA[61] = 0;
    }

    public static byte[] decodeFast(char[] cArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[cArr[i]] < 0) {
            i++;
        }
        while (i7 > 0 && IA[cArr[i7]] < 0) {
            i7--;
        }
        int i8 = cArr[i7] == '=' ? cArr[i7 + (-1)] == '=' ? 2 : 1 : 0;
        int i9 = (i7 - i) + 1;
        if (i2 > 76) {
            i3 = (cArr[76] == '\r' ? i9 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i10 = (((i9 - i3) * 6) >> 3) - i8;
        byte[] bArr = new byte[i10];
        int i11 = (i10 / 3) * 3;
        int i12 = 0;
        loop2: while (true) {
            int i13 = 0;
            while (i12 < i11) {
                int[] iArr = IA;
                int i14 = i + 1;
                int i15 = i14 + 1;
                int i16 = (iArr[cArr[i]] << 18) | (iArr[cArr[i14]] << 12);
                int i17 = i15 + 1;
                int i18 = i16 | (iArr[cArr[i15]] << 6);
                i4 = i17 + 1;
                int i19 = i18 | iArr[cArr[i17]];
                int i20 = i12 + 1;
                bArr[i12] = (byte) (i19 >> 16);
                int i21 = i20 + 1;
                bArr[i20] = (byte) (i19 >> 8);
                i5 = i21 + 1;
                bArr[i21] = (byte) i19;
                if (i3 <= 0 || (i13 = i13 + 1) != 19) {
                    i12 = i5;
                    i = i4;
                }
            }
            i = i4 + 2;
            i12 = i5;
        }
        if (i12 < i10) {
            int i22 = 0;
            while (i <= i7 - i8) {
                i6 |= IA[cArr[i]] << (18 - (i22 * 6));
                i22++;
                i++;
            }
            int i23 = 16;
            while (i12 < i10) {
                bArr[i12] = (byte) (i6 >> i23);
                i23 -= 8;
                i12++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i7 = (i + i2) - 1;
        while (i < i7 && IA[str.charAt(i)] < 0) {
            i++;
        }
        while (i7 > 0 && IA[str.charAt(i7)] < 0) {
            i7--;
        }
        int i8 = str.charAt(i7) == '=' ? str.charAt(i7 + (-1)) == '=' ? 2 : 1 : 0;
        int i9 = (i7 - i) + 1;
        if (i2 > 76) {
            i3 = (str.charAt(76) == '\r' ? i9 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i10 = (((i9 - i3) * 6) >> 3) - i8;
        byte[] bArr = new byte[i10];
        int i11 = (i10 / 3) * 3;
        int i12 = 0;
        loop2: while (true) {
            int i13 = 0;
            while (i12 < i11) {
                int[] iArr = IA;
                int i14 = i + 1;
                int i15 = i14 + 1;
                int i16 = (iArr[str.charAt(i)] << 18) | (iArr[str.charAt(i14)] << 12);
                int i17 = i15 + 1;
                int i18 = i16 | (iArr[str.charAt(i15)] << 6);
                i4 = i17 + 1;
                int i19 = i18 | iArr[str.charAt(i17)];
                int i20 = i12 + 1;
                bArr[i12] = (byte) (i19 >> 16);
                int i21 = i20 + 1;
                bArr[i20] = (byte) (i19 >> 8);
                i5 = i21 + 1;
                bArr[i21] = (byte) i19;
                if (i3 <= 0 || (i13 = i13 + 1) != 19) {
                    i12 = i5;
                    i = i4;
                }
            }
            i = i4 + 2;
            i12 = i5;
        }
        if (i12 < i10) {
            int i22 = 0;
            while (i <= i7 - i8) {
                i6 |= IA[str.charAt(i)] << (18 - (i22 * 6));
                i22++;
                i++;
            }
            int i23 = 16;
            while (i12 < i10) {
                bArr[i12] = (byte) (i6 >> i23);
                i23 -= 8;
                i12++;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        int i4 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i5 = length - 1;
        int i6 = 0;
        while (i6 < i5 && IA[str.charAt(i6) & 255] < 0) {
            i6++;
        }
        while (i5 > 0 && IA[str.charAt(i5) & 255] < 0) {
            i5--;
        }
        int i7 = str.charAt(i5) == '=' ? str.charAt(i5 + (-1)) == '=' ? 2 : 1 : 0;
        int i8 = (i5 - i6) + 1;
        if (length > 76) {
            i = (str.charAt(76) == '\r' ? i8 / 78 : 0) << 1;
        } else {
            i = 0;
        }
        int i9 = (((i8 - i) * 6) >> 3) - i7;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = 0;
        loop2: while (true) {
            int i12 = 0;
            while (i11 < i10) {
                int[] iArr = IA;
                int i13 = i6 + 1;
                int i14 = i13 + 1;
                int i15 = (iArr[str.charAt(i6)] << 18) | (iArr[str.charAt(i13)] << 12);
                int i16 = i14 + 1;
                int i17 = i15 | (iArr[str.charAt(i14)] << 6);
                i2 = i16 + 1;
                int i18 = i17 | iArr[str.charAt(i16)];
                int i19 = i11 + 1;
                bArr[i11] = (byte) (i18 >> 16);
                int i20 = i19 + 1;
                bArr[i19] = (byte) (i18 >> 8);
                i3 = i20 + 1;
                bArr[i20] = (byte) i18;
                if (i <= 0 || (i12 = i12 + 1) != 19) {
                    i11 = i3;
                    i6 = i2;
                }
            }
            i6 = i2 + 2;
            i11 = i3;
        }
        if (i11 < i9) {
            int i21 = 0;
            while (i6 <= i5 - i7) {
                i4 |= IA[str.charAt(i6)] << (18 - (i21 * 6));
                i21++;
                i6++;
            }
            int i22 = 16;
            while (i11 < i9) {
                bArr[i11] = (byte) (i4 >> i22);
                i22 -= 8;
                i11++;
            }
        }
        return bArr;
    }
}
