package io.jsonwebtoken.io;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class Base64 {
    private static final char[] BASE64URL_ALPHABET;
    private static final int[] BASE64URL_IALPHABET;
    private static final char[] BASE64_ALPHABET;
    private static final int[] BASE64_IALPHABET;
    static final Base64 DEFAULT;
    private static final int IALPHABET_MAX_INDEX;
    static final Base64 URL_SAFE;
    private final char[] ALPHABET;
    private final int[] IALPHABET;
    private final boolean urlsafe;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        BASE64_ALPHABET = charArray;
        BASE64URL_ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        int[] iArr = new int[256];
        BASE64_IALPHABET = iArr;
        int[] iArr2 = new int[256];
        BASE64URL_IALPHABET = iArr2;
        IALPHABET_MAX_INDEX = iArr.length - 1;
        Arrays.fill(iArr, -1);
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int length = charArray.length;
        for (int i6 = 0; i6 < length; i6++) {
            BASE64_IALPHABET[BASE64_ALPHABET[i6]] = i6;
            BASE64URL_IALPHABET[BASE64URL_ALPHABET[i6]] = i6;
        }
        BASE64_IALPHABET[61] = 0;
        BASE64URL_IALPHABET[61] = 0;
        DEFAULT = new Base64(false);
        URL_SAFE = new Base64(true);
    }

    private Base64(boolean z5) {
        this.urlsafe = z5;
        this.ALPHABET = z5 ? BASE64URL_ALPHABET : BASE64_ALPHABET;
        this.IALPHABET = z5 ? BASE64URL_IALPHABET : BASE64_IALPHABET;
    }

    private int ctoi(char c6) {
        int i6 = c6 > IALPHABET_MAX_INDEX ? -1 : this.IALPHABET[c6];
        if (i6 >= 0) {
            return i6;
        }
        throw new DecodingException("Illegal " + getName() + " character: '" + c6 + "'");
    }

    private char[] encodeToChar(byte[] bArr, boolean z5) {
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return new char[0];
        }
        int i6 = (length / 3) * 3;
        int i7 = length - i6;
        int i8 = length - 1;
        int i9 = ((i8 / 3) + 1) << 2;
        int i10 = i9 + (z5 ? ((i9 - 1) / 76) << 1 : 0);
        char[] cArr = new char[this.urlsafe ? i10 - (i7 == 2 ? 1 : i7 == 1 ? 2 : 0) : i10];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < i6) {
            int i14 = i11 + 1;
            int i15 = i14 + 1;
            int i16 = ((bArr[i11] & 255) << 16) | ((bArr[i14] & 255) << 8);
            int i17 = i15 + 1;
            int i18 = i16 | (bArr[i15] & 255);
            int i19 = i12 + 1;
            char[] cArr2 = this.ALPHABET;
            cArr[i12] = cArr2[(i18 >>> 18) & 63];
            int i20 = i19 + 1;
            cArr[i19] = cArr2[(i18 >>> 12) & 63];
            int i21 = i20 + 1;
            cArr[i20] = cArr2[(i18 >>> 6) & 63];
            i12 = i21 + 1;
            cArr[i21] = cArr2[i18 & 63];
            if (z5 && (i13 = i13 + 1) == 19 && i12 < i10 - 2) {
                int i22 = i12 + 1;
                cArr[i12] = '\r';
                cArr[i22] = '\n';
                i12 = i22 + 1;
                i13 = 0;
            }
            i11 = i17;
        }
        if (i7 > 0) {
            int i23 = ((bArr[i6] & 255) << 10) | (i7 == 2 ? (bArr[i8] & 255) << 2 : 0);
            char[] cArr3 = this.ALPHABET;
            cArr[i10 - 4] = cArr3[i23 >> 12];
            cArr[i10 - 3] = cArr3[(i23 >>> 6) & 63];
            if (i7 == 2) {
                cArr[i10 - 2] = cArr3[i23 & 63];
            } else if (!this.urlsafe) {
                cArr[i10 - 2] = '=';
            }
            if (!this.urlsafe) {
                cArr[i10 - 1] = '=';
            }
        }
        return cArr;
    }

    private String getName() {
        return this.urlsafe ? "base64url" : "base64";
    }

    final byte[] decodeFast(char[] cArr) {
        int i6;
        int iCtoi = 0;
        int length = cArr != null ? cArr.length : 0;
        if (length == 0) {
            return new byte[0];
        }
        int i7 = length - 1;
        int i8 = 0;
        while (i8 < i7 && this.IALPHABET[cArr[i8]] < 0) {
            i8++;
        }
        while (i7 > 0 && this.IALPHABET[cArr[i7]] < 0) {
            i7--;
        }
        int i9 = cArr[i7] == '=' ? cArr[i7 + (-1)] == '=' ? 2 : 1 : 0;
        int i10 = (i7 - i8) + 1;
        if (length > 76) {
            i6 = (cArr[76] == '\r' ? i10 / 78 : 0) << 1;
        } else {
            i6 = 0;
        }
        int i11 = (((i10 - i6) * 6) >> 3) - i9;
        byte[] bArr = new byte[i11];
        int i12 = (i11 / 3) * 3;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i8 + 1;
            int i16 = i15 + 1;
            int iCtoi2 = (ctoi(cArr[i8]) << 18) | (ctoi(cArr[i15]) << 12);
            int i17 = i16 + 1;
            int iCtoi3 = iCtoi2 | (ctoi(cArr[i16]) << 6);
            int i18 = i17 + 1;
            int iCtoi4 = iCtoi3 | ctoi(cArr[i17]);
            int i19 = i13 + 1;
            bArr[i13] = (byte) (iCtoi4 >> 16);
            int i20 = i19 + 1;
            bArr[i19] = (byte) (iCtoi4 >> 8);
            int i21 = i20 + 1;
            bArr[i20] = (byte) iCtoi4;
            if (i6 <= 0 || (i14 = i14 + 1) != 19) {
                i8 = i18;
            } else {
                i8 = i18 + 2;
                i14 = 0;
            }
            i13 = i21;
        }
        if (i13 < i11) {
            int i22 = 0;
            while (i8 <= i7 - i9) {
                iCtoi |= ctoi(cArr[i8]) << (18 - (i22 * 6));
                i22++;
                i8++;
            }
            int i23 = 16;
            while (i13 < i11) {
                bArr[i13] = (byte) (iCtoi >> i23);
                i23 -= 8;
                i13++;
            }
        }
        return bArr;
    }

    final String encodeToString(byte[] bArr, boolean z5) {
        return new String(encodeToChar(bArr, z5));
    }
}
