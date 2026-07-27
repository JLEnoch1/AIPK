package z3;

import com.google.zxing.s;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f14786c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f14784a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f14785b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, Utf8.REPLACEMENT_BYTE, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f14787d = new byte[128];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f14788e = StandardCharsets.ISO_8859_1;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14789a;

        static {
            int[] iArr = new int[c.values().length];
            f14789a = iArr;
            try {
                iArr[c.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14789a[c.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14789a[c.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f14786c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr2 = f14784a;
            if (i7 >= bArr2.length) {
                break;
            }
            byte b6 = bArr2[i7];
            if (b6 > 0) {
                f14786c[b6] = (byte) i7;
            }
            i7++;
        }
        Arrays.fill(f14787d, (byte) -1);
        while (true) {
            byte[] bArr3 = f14785b;
            if (i6 >= bArr3.length) {
                return;
            }
            byte b7 = bArr3[i6];
            if (b7 > 0) {
                f14787d[b7] = (byte) i6;
            }
            i6++;
        }
    }

    private static int a(String str, int i6, Charset charset) throws s {
        int i7;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i8 = i6;
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            int i9 = 0;
            while (i9 < 13 && k(cCharAt) && (i7 = i8 + (i9 = i9 + 1)) < length) {
                cCharAt = str.charAt(i7);
            }
            if (i9 >= 13) {
                return i8 - i6;
            }
            char cCharAt2 = str.charAt(i8);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new s("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i8++;
        }
        return i8 - i6;
    }

    private static int b(CharSequence charSequence, int i6) {
        int length = charSequence.length();
        int i7 = 0;
        if (i6 < length) {
            loop0: while (true) {
                char cCharAt = charSequence.charAt(i6);
                while (k(cCharAt) && i6 < length) {
                    i7++;
                    i6++;
                    if (i6 < length) {
                        break;
                    }
                }
            }
        }
        return i7;
    }

    private static int c(CharSequence charSequence, int i6) {
        int length = charSequence.length();
        int i7 = i6;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            int i8 = 0;
            while (i8 < 13 && k(cCharAt) && i7 < length) {
                i8++;
                i7++;
                if (i7 < length) {
                    cCharAt = charSequence.charAt(i7);
                }
            }
            if (i8 < 13) {
                if (i8 <= 0) {
                    if (!n(charSequence.charAt(i7))) {
                        break;
                    }
                    i7++;
                }
            } else {
                return (i7 - i6) - i8;
            }
        }
        return i7 - i6;
    }

    private static void d(byte[] bArr, int i6, int i7, int i8, StringBuilder sb) {
        int i9;
        sb.append((i7 == 1 && i8 == 0) ? (char) 913 : i7 % 6 == 0 ? (char) 924 : (char) 901);
        if (i7 >= 6) {
            char[] cArr = new char[5];
            i9 = i6;
            while ((i6 + i7) - i9 >= 6) {
                long j6 = 0;
                for (int i10 = 0; i10 < 6; i10++) {
                    j6 = (j6 << 8) + ((long) (bArr[i9 + i10] & 255));
                }
                for (int i11 = 0; i11 < 5; i11++) {
                    cArr[i11] = (char) (j6 % 900);
                    j6 /= 900;
                }
                for (int i12 = 4; i12 >= 0; i12--) {
                    sb.append(cArr[i12]);
                }
                i9 += 6;
            }
        } else {
            i9 = i6;
        }
        while (i9 < i6 + i7) {
            sb.append((char) (bArr[i9] & 255));
            i9++;
        }
    }

    static String e(String str, c cVar, Charset charset) throws s {
        s3.d characterSetECIByName;
        StringBuilder sb = new StringBuilder(str.length());
        if (charset == null) {
            charset = f14788e;
        } else if (!f14788e.equals(charset) && (characterSetECIByName = s3.d.getCharacterSetECIByName(charset.name())) != null) {
            h(characterSetECIByName.getValue(), sb);
        }
        int length = str.length();
        int i6 = a.f14789a[cVar.ordinal()];
        if (i6 == 1) {
            g(str, 0, length, sb, 0);
        } else if (i6 == 2) {
            byte[] bytes = str.getBytes(charset);
            d(bytes, 0, bytes.length, 1, sb);
        } else if (i6 != 3) {
            int i7 = 0;
            int iG = 0;
            int i8 = 0;
            while (i7 < length) {
                int iB = b(str, i7);
                if (iB >= 13) {
                    sb.append((char) 902);
                    f(str, i7, iB, sb);
                    i7 += iB;
                    iG = 0;
                    i8 = 2;
                } else {
                    int iC = c(str, i7);
                    if (iC >= 5 || iB == length) {
                        if (i8 != 0) {
                            sb.append((char) 900);
                            iG = 0;
                            i8 = 0;
                        }
                        iG = g(str, i7, iC, sb, iG);
                        i7 += iC;
                    } else {
                        int iA = a(str, i7, charset);
                        if (iA == 0) {
                            iA = 1;
                        }
                        int i9 = iA + i7;
                        byte[] bytes2 = str.substring(i7, i9).getBytes(charset);
                        if (bytes2.length == 1 && i8 == 0) {
                            d(bytes2, 0, 1, 0, sb);
                        } else {
                            d(bytes2, 0, bytes2.length, i8, sb);
                            iG = 0;
                            i8 = 1;
                        }
                        i7 = i9;
                    }
                }
            }
        } else {
            sb.append((char) 902);
            f(str, 0, length, sb);
        }
        return sb.toString();
    }

    private static void f(String str, int i6, int i7, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i7 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i8 = 0;
        while (i8 < i7) {
            sb2.setLength(0);
            int iMin = Math.min(44, i7 - i8);
            StringBuilder sb3 = new StringBuilder("1");
            int i9 = i6 + i8;
            sb3.append(str.substring(i9, i9 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i8 += iMin;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a0, code lost:
    
        if (r8 == ' ') goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf A[EDGE_INSN: B:77:0x00cf->B:56:0x00cf BREAK  A[LOOP:0: B:3:0x000f->B:94:0x000f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int g(CharSequence charSequence, int i6, int i7, StringBuilder sb, int i8) {
        byte b6;
        int i9;
        char c6;
        StringBuilder sb2 = new StringBuilder(i7);
        int i10 = i8;
        int i11 = 0;
        while (true) {
            int i12 = i6 + i11;
            char cCharAt = charSequence.charAt(i12);
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (m(cCharAt)) {
                            b6 = f14787d[cCharAt];
                        } else {
                            sb2.append((char) 29);
                            i10 = 0;
                        }
                    } else if (l(cCharAt)) {
                        b6 = f14786c[cCharAt];
                    } else if (j(cCharAt)) {
                        sb2.append((char) 28);
                        i10 = 0;
                    } else if (i(cCharAt)) {
                        sb2.append((char) 27);
                        i10 = 1;
                    } else {
                        int i13 = i12 + 1;
                        if (i13 >= i7 || !m(charSequence.charAt(i13))) {
                            sb2.append((char) 29);
                            b6 = f14787d[cCharAt];
                        } else {
                            sb2.append((char) 25);
                            i10 = 3;
                        }
                    }
                    i11++;
                    if (i11 < i7) {
                        break;
                    }
                } else if (i(cCharAt)) {
                    if (cCharAt != ' ') {
                        i9 = cCharAt - 'a';
                        c6 = (char) i9;
                        sb2.append(c6);
                        i11++;
                        if (i11 < i7) {
                        }
                    }
                    sb2.append((char) 26);
                    i11++;
                    if (i11 < i7) {
                    }
                } else if (j(cCharAt)) {
                    sb2.append((char) 27);
                    i9 = cCharAt - 'A';
                    c6 = (char) i9;
                    sb2.append(c6);
                    i11++;
                    if (i11 < i7) {
                    }
                } else if (l(cCharAt)) {
                    sb2.append((char) 28);
                    i10 = 2;
                } else {
                    sb2.append((char) 29);
                    b6 = f14787d[cCharAt];
                }
                c6 = (char) b6;
                sb2.append(c6);
                i11++;
                if (i11 < i7) {
                }
            } else if (!j(cCharAt)) {
                if (i(cCharAt)) {
                    sb2.append((char) 27);
                    i10 = 1;
                } else if (l(cCharAt)) {
                    sb2.append((char) 28);
                    i10 = 2;
                } else {
                    sb2.append((char) 29);
                    b6 = f14787d[cCharAt];
                    c6 = (char) b6;
                    sb2.append(c6);
                    i11++;
                    if (i11 < i7) {
                    }
                }
            }
        }
        int length = sb2.length();
        char cCharAt2 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            if (i14 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb2.charAt(i14));
                sb.append(cCharAt2);
            } else {
                cCharAt2 = sb2.charAt(i14);
            }
        }
        if (length % 2 != 0) {
            sb.append((char) ((cCharAt2 * 30) + 29));
        }
        return i10;
    }

    private static void h(int i6, StringBuilder sb) throws s {
        char c6;
        if (i6 >= 0 && i6 < 900) {
            sb.append((char) 927);
        } else {
            if (i6 >= 810900) {
                if (i6 >= 811800) {
                    throw new s("ECI number not in valid range from 0..811799, but was " + i6);
                }
                sb.append((char) 925);
                c6 = (char) (810900 - i6);
                sb.append(c6);
            }
            sb.append((char) 926);
            sb.append((char) ((i6 / 900) - 1));
            i6 %= 900;
        }
        c6 = (char) i6;
        sb.append(c6);
    }

    private static boolean i(char c6) {
        if (c6 != ' ') {
            return c6 >= 'a' && c6 <= 'z';
        }
        return true;
    }

    private static boolean j(char c6) {
        if (c6 != ' ') {
            return c6 >= 'A' && c6 <= 'Z';
        }
        return true;
    }

    private static boolean k(char c6) {
        return c6 >= '0' && c6 <= '9';
    }

    private static boolean l(char c6) {
        return f14786c[c6] != -1;
    }

    private static boolean m(char c6) {
        return f14787d[c6] != -1;
    }

    private static boolean n(char c6) {
        if (c6 == '\t' || c6 == '\n' || c6 == '\r') {
            return true;
        }
        return c6 >= ' ' && c6 <= '~';
    }
}
