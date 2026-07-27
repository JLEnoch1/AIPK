package com.icinfo.fastjson.util;

import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.icinfo.fastjson.JSONException;
import com.taobao.accs.data.Message;
import defpackage.ko4;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Properties;

/* JADX INFO: loaded from: classes4.dex */
public class IOUtils {
    public static final char[] ASCII_CHARS;
    public static final char[] CA;
    public static final char[] DigitOnes;
    public static final char[] DigitTens;
    public static final String FASTJSON_COMPATIBLEWITHFIELDNAME = "fastjson.compatibleWithFieldName";
    public static final String FASTJSON_COMPATIBLEWITHJAVABEAN = "fastjson.compatibleWithJavaBean";
    public static final String FASTJSON_PROPERTIES = "fastjson.properties";
    public static final int[] IA;
    public static final char[] digits;
    public static final char[] replaceChars;
    public static final int[] sizeTable;
    public static final byte[] specicalFlags_doubleQuotes;
    public static final boolean[] specicalFlags_doubleQuotesFlags;
    public static final byte[] specicalFlags_singleQuotes;
    public static final boolean[] specicalFlags_singleQuotesFlags;
    public static final Properties DEFAULT_PROPERTIES = new Properties();
    public static final Charset UTF8 = Charset.forName("UTF-8");
    public static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final boolean[] firstIdentifierFlags = new boolean[256];
    public static final boolean[] identifierFlags = new boolean[256];

    static {
        char c2 = 0;
        while (true) {
            boolean[] zArr = firstIdentifierFlags;
            if (c2 >= zArr.length) {
                break;
            }
            if (c2 >= 'A' && c2 <= 'Z') {
                zArr[c2] = true;
            } else if (c2 >= 'a' && c2 <= 'z') {
                zArr[c2] = true;
            } else if (c2 == '_' || c2 == '$') {
                zArr[c2] = true;
            }
            c2 = (char) (c2 + 1);
        }
        char c3 = 0;
        while (true) {
            boolean[] zArr2 = identifierFlags;
            if (c3 < zArr2.length) {
                if (c3 >= 'A' && c3 <= 'Z') {
                    zArr2[c3] = true;
                } else if (c3 >= 'a' && c3 <= 'z') {
                    zArr2[c3] = true;
                } else if (c3 == '_') {
                    zArr2[c3] = true;
                } else if (c3 >= '0' && c3 <= '9') {
                    zArr2[c3] = true;
                }
                c3 = (char) (c3 + 1);
            } else {
                try {
                    break;
                } catch (Throwable unused) {
                }
            }
        }
        loadPropertiesFromFile();
        byte[] bArr = new byte[161];
        specicalFlags_doubleQuotes = bArr;
        byte[] bArr2 = new byte[161];
        specicalFlags_singleQuotes = bArr2;
        specicalFlags_doubleQuotesFlags = new boolean[161];
        specicalFlags_singleQuotesFlags = new boolean[161];
        replaceChars = new char[93];
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i = 14; i <= 31; i++) {
            specicalFlags_doubleQuotes[i] = 4;
            specicalFlags_singleQuotes[i] = 4;
        }
        for (int i2 = 127; i2 < 160; i2++) {
            specicalFlags_doubleQuotes[i2] = 4;
            specicalFlags_singleQuotes[i2] = 4;
        }
        for (int i3 = 0; i3 < 161; i3++) {
            specicalFlags_doubleQuotesFlags[i3] = specicalFlags_doubleQuotes[i3] != 0;
            specicalFlags_singleQuotesFlags[i3] = specicalFlags_singleQuotes[i3] != 0;
        }
        char[] cArr = replaceChars;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        ASCII_CHARS = new char[]{'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
        digits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        DigitTens = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        DigitOnes = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        sizeTable = new int[]{9, 99, 999, AVMDLDataLoader.KeyIsEnableEventInfo, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        CA = charArray;
        int[] iArr = new int[256];
        IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i4 = 0; i4 < length; i4++) {
            IA[CA[i4]] = i4;
        }
        IA[61] = 0;
    }

    public static void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void decode(CharsetDecoder charsetDecoder, ByteBuffer byteBuffer, CharBuffer charBuffer) {
        try {
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, true);
            if (!coderResultDecode.isUnderflow()) {
                coderResultDecode.throwException();
            }
            CoderResult coderResultFlush = charsetDecoder.flush(charBuffer);
            if (coderResultFlush.isUnderflow()) {
                return;
            }
            coderResultFlush.throwException();
        } catch (CharacterCodingException e) {
            StringBuilder sbA = ko4.a("utf8 decode error, ");
            sbA.append(e.getMessage());
            throw new JSONException(sbA.toString(), e);
        }
    }

    public static byte[] decodeBase64(char[] cArr, int i, int i2) {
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

    public static int decodeUTF8(byte[] bArr, int i, int i2, char[] cArr) {
        int i3 = i + i2;
        int iMin = Math.min(i2, cArr.length);
        int i4 = 0;
        while (i4 < iMin) {
            byte b2 = bArr[i];
            if (b2 < 0) {
                break;
            }
            i++;
            cArr[i4] = (char) b2;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b3 = bArr[i];
            if (b3 >= 0) {
                cArr[i4] = (char) b3;
                i = i5;
                i4++;
            } else {
                if ((b3 >> 5) != -2 || (b3 & 30) == 0) {
                    if ((b3 >> 4) == -2) {
                        int i6 = i5 + 1;
                        if (i6 < i3) {
                            byte b4 = bArr[i5];
                            int i7 = i6 + 1;
                            byte b5 = bArr[i6];
                            if ((b3 != -32 || (b4 & 224) != 128) && (b4 & 192) == 128 && (b5 & 192) == 128) {
                                char c2 = (char) (((b3 << 12) ^ (b4 << 6)) ^ ((-123008) ^ b5));
                                if (c2 >= 55296 && c2 < 57344) {
                                    return -1;
                                }
                                cArr[i4] = c2;
                                i4++;
                                i = i7;
                            }
                        }
                        return -1;
                    }
                    if ((b3 >> 3) == -2 && i5 + 2 < i3) {
                        int i8 = i5 + 1;
                        byte b6 = bArr[i5];
                        int i9 = i8 + 1;
                        byte b7 = bArr[i8];
                        int i10 = i9 + 1;
                        byte b8 = bArr[i9];
                        int i11 = (((b3 << 18) ^ (b6 << 12)) ^ (b7 << 6)) ^ (3678080 ^ b8);
                        if ((b6 & 192) == 128 && (b7 & 192) == 128 && (b8 & 192) == 128 && i11 >= 65536 && i11 < 1114112) {
                            int i12 = i4 + 1;
                            cArr[i4] = (char) ((i11 >>> 10) + 55232);
                            i4 = i12 + 1;
                            cArr[i12] = (char) ((i11 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
                            i = i10;
                        }
                    }
                    return -1;
                }
                if (i5 >= i3) {
                    return -1;
                }
                int i13 = i5 + 1;
                byte b9 = bArr[i5];
                if ((b9 & 192) != 128) {
                    return -1;
                }
                cArr[i4] = (char) (((b3 << 6) ^ b9) ^ 3968);
                i = i13;
                i4++;
            }
        }
        return i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Type inference failed for: r10v16, types: [int] */
    /* JADX WARN: Type inference failed for: r10v24, types: [int] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v3, types: [char, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int encodeUTF8(char[] r9, int r10, int r11, byte[] r12) {
        /*
            int r0 = r10 + r11
            int r1 = r12.length
            int r11 = java.lang.Math.min(r11, r1)
            r1 = 0
            int r11 = r11 + r1
        L9:
            r2 = 128(0x80, float:1.8E-43)
            if (r1 >= r11) goto L1a
            char r3 = r9[r10]
            if (r3 >= r2) goto L1a
            int r2 = r1 + 1
            int r10 = r10 + 1
            byte r3 = (byte) r3
            r12[r1] = r3
            r1 = r2
            goto L9
        L1a:
            if (r10 >= r0) goto Lc5
            int r11 = r10 + 1
            char r10 = r9[r10]
            if (r10 >= r2) goto L2a
            int r3 = r1 + 1
            byte r10 = (byte) r10
            r12[r1] = r10
        L27:
            r10 = r11
            r1 = r3
            goto L1a
        L2a:
            r3 = 2048(0x800, float:2.87E-42)
            if (r10 >= r3) goto L41
            int r3 = r1 + 1
            int r4 = r10 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            r12[r1] = r4
            int r1 = r3 + 1
            r10 = r10 & 63
            r10 = r10 | r2
            byte r10 = (byte) r10
            r12[r3] = r10
        L3f:
            r10 = r11
            goto L1a
        L41:
            r3 = 55296(0xd800, float:7.7486E-41)
            r4 = 63
            if (r10 < r3) goto La9
            r5 = 57344(0xe000, float:8.0356E-41)
            if (r10 >= r5) goto La9
            int r6 = r11 + (-1)
            r7 = 56320(0xdc00, float:7.8921E-41)
            if (r10 < r3) goto L72
            if (r10 >= r7) goto L72
            int r3 = r0 - r6
            r8 = 2
            if (r3 >= r8) goto L5d
            r10 = -1
            goto L7c
        L5d:
            int r6 = r6 + 1
            char r3 = r9[r6]
            if (r3 < r7) goto L6d
            if (r3 >= r5) goto L6d
            int r10 = r10 << 10
            int r10 = r10 + r3
            r3 = -56613888(0xfffffffffca02400, float:-6.651981E36)
            int r10 = r10 + r3
            goto L7c
        L6d:
            int r10 = r1 + 1
            r12[r1] = r4
            goto L7a
        L72:
            if (r10 < r7) goto L7c
            if (r10 >= r5) goto L7c
            int r10 = r1 + 1
            r12[r1] = r4
        L7a:
            r1 = r10
            goto L3f
        L7c:
            if (r10 >= 0) goto L83
            int r10 = r1 + 1
            r12[r1] = r4
            goto L7a
        L83:
            int r3 = r1 + 1
            int r5 = r10 >> 18
            r5 = r5 | 240(0xf0, float:3.36E-43)
            byte r5 = (byte) r5
            r12[r1] = r5
            int r1 = r3 + 1
            int r5 = r10 >> 12
            r5 = r5 & r4
            r5 = r5 | r2
            byte r5 = (byte) r5
            r12[r3] = r5
            int r3 = r1 + 1
            int r5 = r10 >> 6
            r4 = r4 & r5
            r4 = r4 | r2
            byte r4 = (byte) r4
            r12[r1] = r4
            int r1 = r3 + 1
            r10 = r10 & 63
            r10 = r10 | r2
            byte r10 = (byte) r10
            r12[r3] = r10
            int r11 = r11 + 1
            goto L3f
        La9:
            int r3 = r1 + 1
            int r5 = r10 >> 12
            r5 = r5 | 224(0xe0, float:3.14E-43)
            byte r5 = (byte) r5
            r12[r1] = r5
            int r1 = r3 + 1
            int r5 = r10 >> 6
            r4 = r4 & r5
            r4 = r4 | r2
            byte r4 = (byte) r4
            r12[r3] = r4
            int r3 = r1 + 1
            r10 = r10 & 63
            r10 = r10 | r2
            byte r10 = (byte) r10
            r12[r1] = r10
            goto L27
        Lc5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.icinfo.fastjson.util.IOUtils.encodeUTF8(char[], int, int, byte[]):int");
    }

    public static boolean firstIdentifier(char c2) {
        boolean[] zArr = firstIdentifierFlags;
        return c2 < zArr.length && zArr[c2];
    }

    public static void getChars(long j, int i, char[] cArr) {
        char c2;
        if (j < 0) {
            j = -j;
            c2 = '-';
        } else {
            c2 = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            int i3 = i - 1;
            cArr[i3] = DigitOnes[i2];
            i = i3 - 1;
            cArr[i] = DigitTens[i2];
            j = j2;
        }
        int i4 = (int) j;
        while (i4 >= 65536) {
            int i5 = i4 / 100;
            int i6 = i4 - (((i5 << 6) + (i5 << 5)) + (i5 << 2));
            int i7 = i - 1;
            cArr[i7] = DigitOnes[i6];
            i = i7 - 1;
            cArr[i] = DigitTens[i6];
            i4 = i5;
        }
        while (true) {
            int i8 = (52429 * i4) >>> 19;
            i--;
            cArr[i] = digits[i4 - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            } else {
                i4 = i8;
            }
        }
        if (c2 != 0) {
            cArr[i - 1] = c2;
        }
    }

    public static String getStringProperty(String str) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        return property == null ? DEFAULT_PROPERTIES.getProperty(str) : property;
    }

    public static boolean isIdent(char c2) {
        boolean[] zArr = identifierFlags;
        return c2 < zArr.length && zArr[c2];
    }

    public static boolean isValidJsonpQueryParam(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '.' && !isIdent(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static void loadPropertiesFromFile() {
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: com.icinfo.fastjson.util.IOUtils.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public InputStream run() {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                return contextClassLoader != null ? contextClassLoader.getResourceAsStream(IOUtils.FASTJSON_PROPERTIES) : ClassLoader.getSystemResourceAsStream(IOUtils.FASTJSON_PROPERTIES);
            }
        });
        if (inputStream != null) {
            try {
                DEFAULT_PROPERTIES.load(inputStream);
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String readAll(Reader reader) {
        StringBuilder sb = new StringBuilder();
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i = reader.read(cArr, 0, 2048);
                if (i < 0) {
                    return sb.toString();
                }
                sb.append(cArr, 0, i);
            }
        } catch (Exception e) {
            throw new JSONException("read string from reader error", e);
        }
    }

    public static int stringSize(int i) {
        int i2;
        int i3 = 0;
        do {
            i2 = sizeTable[i3];
            i3++;
        } while (i > i2);
        return i3;
    }

    public static int stringSize(long j) {
        long j2 = 10;
        for (int i = 1; i < 19; i++) {
            if (j < j2) {
                return i;
            }
            j2 *= 10;
        }
        return 19;
    }

    public static void getChars(int i, int i2, char[] cArr) {
        char c2;
        if (i < 0) {
            i = -i;
            c2 = '-';
        } else {
            c2 = 0;
        }
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            int i5 = i2 - 1;
            cArr[i5] = DigitOnes[i4];
            i2 = i5 - 1;
            cArr[i2] = DigitTens[i4];
            i = i3;
        }
        while (true) {
            int i6 = (52429 * i) >>> 19;
            i2--;
            cArr[i2] = digits[i - ((i6 << 3) + (i6 << 1))];
            if (i6 == 0) {
                break;
            } else {
                i = i6;
            }
        }
        if (c2 != 0) {
            cArr[i2 - 1] = c2;
        }
    }

    public static byte[] decodeBase64(String str, int i, int i2) {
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

    public static void getChars(byte b2, int i, char[] cArr) {
        char c2;
        int i2;
        if (b2 < 0) {
            c2 = '-';
            i2 = -b2;
        } else {
            c2 = 0;
            i2 = b2;
        }
        while (true) {
            int i3 = (52429 * i2) >>> 19;
            i--;
            cArr[i] = digits[i2 - ((i3 << 3) + (i3 << 1))];
            if (i3 == 0) {
                break;
            } else {
                i2 = i3;
            }
        }
        if (c2 != 0) {
            cArr[i - 1] = c2;
        }
    }

    public static byte[] decodeBase64(String str) {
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
