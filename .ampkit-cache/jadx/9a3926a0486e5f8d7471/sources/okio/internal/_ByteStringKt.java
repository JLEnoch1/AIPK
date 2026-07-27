package okio.internal;

import java.util.Arrays;
import kotlin.collections.i;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import okio.Buffer;
import okio.ByteString;
import okio._Base64Kt;
import okio._JvmPlatformKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class _ByteStringKt {
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:162:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x007a A[EDGE_INSN: B:261:0x007a->B:55:0x007a BREAK  A[LOOP:1: B:31:0x004d->B:59:0x0080, LOOP_LABEL: LOOP:0: B:3:0x0008->B:289:0x0008], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int codePointIndexToCharIndex(byte[] bArr, int i6) {
        byte b6;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean z9;
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        loop0: while (i8 < length) {
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                int i11 = i10 + 1;
                if (i10 == i6) {
                    return i9;
                }
                if (b7 != 10 && b7 != 13) {
                    if (!(b7 >= 0 && b7 < 32)) {
                        if (!(127 <= b7 && b7 < 160)) {
                            z6 = false;
                        }
                        if (z6) {
                        }
                        return -1;
                    }
                    z6 = true;
                    if (z6) {
                    }
                    return -1;
                }
                if (b7 == 65533) {
                    return -1;
                }
                i9 += b7 < 65536 ? 1 : 2;
                i8++;
                while (true) {
                    i10 = i11;
                    if (i8 >= length || (b6 = bArr[i8]) < 0) {
                        break;
                    }
                    i8++;
                    i11 = i10 + 1;
                    if (i10 == i6) {
                        return i9;
                    }
                    if (b6 != 10 && b6 != 13) {
                        if (b6 >= 0 && b6 < 32) {
                            z5 = true;
                            if (!z5) {
                                break loop0;
                            }
                        } else {
                            if (!(127 <= b6 && b6 < 160)) {
                                z5 = false;
                            }
                            if (!z5) {
                            }
                        }
                    } else {
                        if (b6 == 65533) {
                            break loop0;
                        }
                        i9 += b6 < 65536 ? 1 : 2;
                    }
                }
                return -1;
            }
            if ((b7 >> 5) == -2) {
                int i12 = i8 + 1;
                if (length <= i12) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b8 = bArr[i12];
                if (!((b8 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                int i13 = (b8 ^ 3968) ^ (b7 << 6);
                if (i13 < 128) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                i7 = i10 + 1;
                if (i10 == i6) {
                    return i9;
                }
                if (i13 != 10 && i13 != 13) {
                    if (i13 >= 0 && i13 < 32) {
                        z9 = true;
                        if (z9) {
                        }
                        return -1;
                    }
                    if (!(127 <= i13 && i13 < 160)) {
                        z9 = false;
                    }
                    if (z9) {
                    }
                    return -1;
                }
                if (i13 == 65533) {
                    return -1;
                }
                i9 += i13 < 65536 ? 1 : 2;
                i8 += 2;
            } else if ((b7 >> 4) == -2) {
                int i14 = i8 + 2;
                if (length <= i14) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b9 = bArr[i8 + 1];
                if (!((b9 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b10 = bArr[i14];
                if (!((b10 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                int i15 = ((b10 ^ (-123008)) ^ (b9 << 6)) ^ (b7 << 12);
                if (i15 < 2048) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                if (55296 <= i15 && i15 < 57344) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                i7 = i10 + 1;
                if (i10 == i6) {
                    return i9;
                }
                if (i15 != 10 && i15 != 13) {
                    if (i15 >= 0 && i15 < 32) {
                        z8 = true;
                        if (z8) {
                        }
                        return -1;
                    }
                    if (!(127 <= i15 && i15 < 160)) {
                        z8 = false;
                    }
                    if (z8) {
                    }
                    return -1;
                }
                if (i15 == 65533) {
                    return -1;
                }
                i9 += i15 < 65536 ? 1 : 2;
                i8 += 3;
            } else {
                if ((b7 >> 3) != -2) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                int i16 = i8 + 3;
                if (length <= i16) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b11 = bArr[i8 + 1];
                if (!((b11 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b12 = bArr[i8 + 2];
                if (!((b12 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                byte b13 = bArr[i16];
                if (!((b13 & 192) == 128)) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                int i17 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12)) ^ (b7 << 18);
                if (i17 > 1114111) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                if (55296 <= i17 && i17 < 57344) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                if (i17 < 65536) {
                    if (i10 == i6) {
                        return i9;
                    }
                    return -1;
                }
                i7 = i10 + 1;
                if (i10 == i6) {
                    return i9;
                }
                if (i17 != 10 && i17 != 13) {
                    if (i17 >= 0 && i17 < 32) {
                        z7 = true;
                        if (z7) {
                        }
                        return -1;
                    }
                    if (!(127 <= i17 && i17 < 160)) {
                        z7 = false;
                    }
                    if (z7) {
                    }
                    return -1;
                }
                if (i17 == 65533) {
                    return -1;
                }
                i9 += i17 < 65536 ? 1 : 2;
                i8 += 4;
            }
            i10 = i7;
        }
        return i9;
    }

    public static final String commonBase64(ByteString byteString) {
        l.d(byteString, "<this>");
        return _Base64Kt.encodeBase64$default(byteString.getData$okio(), null, 1, null);
    }

    public static final String commonBase64Url(ByteString byteString) {
        l.d(byteString, "<this>");
        return _Base64Kt.encodeBase64(byteString.getData$okio(), _Base64Kt.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(ByteString byteString, ByteString byteString2) {
        l.d(byteString, "<this>");
        l.d(byteString2, "other");
        int size = byteString.size();
        int size2 = byteString2.size();
        int iMin = Math.min(size, size2);
        for (int i6 = 0; i6 < iMin; i6++) {
            int i7 = byteString.getByte(i6) & 255;
            int i8 = byteString2.getByte(i6) & 255;
            if (i7 != i8) {
                return i7 < i8 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public static final void commonCopyInto(ByteString byteString, int i6, byte[] bArr, int i7, int i8) {
        l.d(byteString, "<this>");
        l.d(bArr, "target");
        i.d(byteString.getData$okio(), bArr, i7, i6, i8 + i6);
    }

    public static final ByteString commonDecodeBase64(String str) {
        l.d(str, "<this>");
        byte[] bArrDecodeBase64ToArray = _Base64Kt.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    public static final ByteString commonDecodeHex(String str) {
        l.d(str, "<this>");
        if (!(str.length() % 2 == 0)) {
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i6 * 2;
            bArr[i6] = (byte) ((decodeHexDigit(str.charAt(i7)) << 4) + decodeHexDigit(str.charAt(i7 + 1)));
        }
        return new ByteString(bArr);
    }

    public static final ByteString commonEncodeUtf8(String str) {
        l.d(str, "<this>");
        ByteString byteString = new ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public static final boolean commonEndsWith(ByteString byteString, ByteString byteString2) {
        l.d(byteString, "<this>");
        l.d(byteString2, "suffix");
        return byteString.rangeEquals(byteString.size() - byteString2.size(), byteString2, 0, byteString2.size());
    }

    public static final boolean commonEquals(ByteString byteString, Object obj) {
        l.d(byteString, "<this>");
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString2 = (ByteString) obj;
            if (byteString2.size() == byteString.getData$okio().length && byteString2.rangeEquals(0, byteString.getData$okio(), 0, byteString.getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(ByteString byteString, int i6) {
        l.d(byteString, "<this>");
        return byteString.getData$okio()[i6];
    }

    public static final int commonGetSize(ByteString byteString) {
        l.d(byteString, "<this>");
        return byteString.getData$okio().length;
    }

    public static final int commonHashCode(ByteString byteString) {
        l.d(byteString, "<this>");
        int hashCode$okio = byteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(byteString.getData$okio());
        byteString.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    public static final String commonHex(ByteString byteString) {
        l.d(byteString, "<this>");
        char[] cArr = new char[byteString.getData$okio().length * 2];
        int i6 = 0;
        for (byte b6 : byteString.getData$okio()) {
            int i7 = i6 + 1;
            cArr[i6] = getHEX_DIGIT_CHARS()[(b6 >> 4) & 15];
            i6 = i7 + 1;
            cArr[i7] = getHEX_DIGIT_CHARS()[b6 & 15];
        }
        return w.h(cArr);
    }

    public static final int commonIndexOf(ByteString byteString, byte[] bArr, int i6) {
        l.d(byteString, "<this>");
        l.d(bArr, "other");
        int length = byteString.getData$okio().length - bArr.length;
        int iMax = Math.max(i6, 0);
        if (iMax > length) {
            return -1;
        }
        while (!_UtilKt.arrayRangeEquals(byteString.getData$okio(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public static final byte[] commonInternalArray(ByteString byteString) {
        l.d(byteString, "<this>");
        return byteString.getData$okio();
    }

    public static final int commonLastIndexOf(ByteString byteString, ByteString byteString2, int i6) {
        l.d(byteString, "<this>");
        l.d(byteString2, "other");
        return byteString.lastIndexOf(byteString2.internalArray$okio(), i6);
    }

    public static final ByteString commonOf(byte[] bArr) {
        l.d(bArr, "data");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        l.c(bArrCopyOf, "copyOf(this, size)");
        return new ByteString(bArrCopyOf);
    }

    public static final boolean commonRangeEquals(ByteString byteString, int i6, ByteString byteString2, int i7, int i8) {
        l.d(byteString, "<this>");
        l.d(byteString2, "other");
        return byteString2.rangeEquals(i7, byteString.getData$okio(), i6, i8);
    }

    public static final boolean commonStartsWith(ByteString byteString, ByteString byteString2) {
        l.d(byteString, "<this>");
        l.d(byteString2, "prefix");
        return byteString.rangeEquals(0, byteString2, 0, byteString2.size());
    }

    public static final ByteString commonSubstring(ByteString byteString, int i6, int i7) {
        l.d(byteString, "<this>");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(byteString, i7);
        if (!(i6 >= 0)) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        if (iResolveDefaultParameter <= byteString.getData$okio().length) {
            if (iResolveDefaultParameter - i6 >= 0) {
                return (i6 == 0 && iResolveDefaultParameter == byteString.getData$okio().length) ? byteString : new ByteString(i.h(byteString.getData$okio(), i6, iResolveDefaultParameter));
            }
            throw new IllegalArgumentException("endIndex < beginIndex".toString());
        }
        throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
    }

    public static final ByteString commonToAsciiLowercase(ByteString byteString) {
        byte b6;
        l.d(byteString, "<this>");
        for (int i6 = 0; i6 < byteString.getData$okio().length; i6++) {
            byte b7 = byteString.getData$okio()[i6];
            byte b8 = (byte) 65;
            if (b7 >= b8 && b7 <= (b6 = (byte) 90)) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                l.c(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i6] = (byte) (b7 + 32);
                for (int i7 = i6 + 1; i7 < bArrCopyOf.length; i7++) {
                    byte b9 = bArrCopyOf[i7];
                    if (b9 >= b8 && b9 <= b6) {
                        bArrCopyOf[i7] = (byte) (b9 + 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final ByteString commonToAsciiUppercase(ByteString byteString) {
        byte b6;
        l.d(byteString, "<this>");
        for (int i6 = 0; i6 < byteString.getData$okio().length; i6++) {
            byte b7 = byteString.getData$okio()[i6];
            byte b8 = (byte) 97;
            if (b7 >= b8 && b7 <= (b6 = (byte) 122)) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                l.c(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i6] = (byte) (b7 - 32);
                for (int i7 = i6 + 1; i7 < bArrCopyOf.length; i7++) {
                    byte b9 = bArrCopyOf[i7];
                    if (b9 >= b8 && b9 <= b6) {
                        bArrCopyOf[i7] = (byte) (b9 - 32);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    public static final byte[] commonToByteArray(ByteString byteString) {
        l.d(byteString, "<this>");
        byte[] data$okio = byteString.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        l.c(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public static final ByteString commonToByteString(byte[] bArr, int i6, int i7) {
        l.d(bArr, "<this>");
        int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(bArr, i7);
        _UtilKt.checkOffsetAndCount(bArr.length, i6, iResolveDefaultParameter);
        return new ByteString(i.h(bArr, i6, iResolveDefaultParameter + i6));
    }

    public static final String commonToString(ByteString byteString) {
        StringBuilder sb;
        ByteString byteString2 = byteString;
        l.d(byteString2, "<this>");
        if (byteString.getData$okio().length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData$okio(), 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            String strSubstring = strUtf8.substring(0, iCodePointIndexToCharIndex);
            l.c(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strU = w.u(w.u(w.u(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return "[text=" + strU + ']';
            }
            return "[size=" + byteString.getData$okio().length + " text=" + strU + "…]";
        }
        if (byteString.getData$okio().length <= 64) {
            sb = new StringBuilder();
            sb.append("[hex=");
            sb.append(byteString.hex());
            sb.append(']');
        } else {
            sb = new StringBuilder();
            sb.append("[size=");
            sb.append(byteString.getData$okio().length);
            sb.append(" hex=");
            int iResolveDefaultParameter = _UtilKt.resolveDefaultParameter(byteString2, 64);
            if (!(iResolveDefaultParameter <= byteString.getData$okio().length)) {
                throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
            }
            if (!(iResolveDefaultParameter + 0 >= 0)) {
                throw new IllegalArgumentException("endIndex < beginIndex".toString());
            }
            if (iResolveDefaultParameter != byteString.getData$okio().length) {
                byteString2 = new ByteString(i.h(byteString.getData$okio(), 0, iResolveDefaultParameter));
            }
            sb.append(byteString2.hex());
            sb.append("…]");
        }
        return sb.toString();
    }

    public static final String commonUtf8(ByteString byteString) {
        l.d(byteString, "<this>");
        String utf8$okio = byteString.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(byteString.internalArray$okio());
        byteString.setUtf8$okio(utf8String);
        return utf8String;
    }

    public static final void commonWrite(ByteString byteString, Buffer buffer, int i6, int i7) {
        l.d(byteString, "<this>");
        l.d(buffer, "buffer");
        buffer.write(byteString.getData$okio(), i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c6) {
        if ('0' <= c6 && c6 < ':') {
            return c6 - '0';
        }
        char c7 = 'a';
        if (!('a' <= c6 && c6 < 'g')) {
            c7 = 'A';
            if (!('A' <= c6 && c6 < 'G')) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c6);
            }
        }
        return (c6 - c7) + 10;
    }

    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    public static /* synthetic */ void getHEX_DIGIT_CHARS$annotations() {
    }

    public static final boolean commonEndsWith(ByteString byteString, byte[] bArr) {
        l.d(byteString, "<this>");
        l.d(bArr, "suffix");
        return byteString.rangeEquals(byteString.size() - bArr.length, bArr, 0, bArr.length);
    }

    public static final int commonLastIndexOf(ByteString byteString, byte[] bArr, int i6) {
        l.d(byteString, "<this>");
        l.d(bArr, "other");
        for (int iMin = Math.min(_UtilKt.resolveDefaultParameter(byteString, i6), byteString.getData$okio().length - bArr.length); -1 < iMin; iMin--) {
            if (_UtilKt.arrayRangeEquals(byteString.getData$okio(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public static final boolean commonRangeEquals(ByteString byteString, int i6, byte[] bArr, int i7, int i8) {
        l.d(byteString, "<this>");
        l.d(bArr, "other");
        return i6 >= 0 && i6 <= byteString.getData$okio().length - i8 && i7 >= 0 && i7 <= bArr.length - i8 && _UtilKt.arrayRangeEquals(byteString.getData$okio(), i6, bArr, i7, i8);
    }

    public static final boolean commonStartsWith(ByteString byteString, byte[] bArr) {
        l.d(byteString, "<this>");
        l.d(bArr, "prefix");
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }
}
