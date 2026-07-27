package okhttp3.internal;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import kotlin.text.x;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public final class HostnamesKt {
    private static final boolean containsInvalidHostnameAsciiCodes(String str) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            int i7 = i6 + 1;
            char cCharAt = str.charAt(i6);
            if (l.e(cCharAt, 31) <= 0 || l.e(cCharAt, 127) >= 0 || x.N(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
            i6 = i7;
        }
        return false;
    }

    private static final boolean decodeIpv4Suffix(String str, int i6, int i7, byte[] bArr, int i8) {
        int i9 = i8;
        while (i6 < i7) {
            if (i9 == bArr.length) {
                return false;
            }
            if (i9 != i8) {
                if (str.charAt(i6) != '.') {
                    return false;
                }
                i6++;
            }
            int i10 = i6;
            int i11 = 0;
            while (i10 < i7) {
                char cCharAt = str.charAt(i10);
                if (l.e(cCharAt, 48) < 0 || l.e(cCharAt, 57) > 0) {
                    break;
                }
                if ((i11 == 0 && i6 != i10) || (i11 = ((i11 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i10++;
            }
            if (i10 - i6 == 0) {
                return false;
            }
            bArr[i9] = (byte) i11;
            i9++;
            i6 = i10;
        }
        return i9 == i8 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
    
        if (r13 == 16) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0099, code lost:
    
        if (r14 != (-1)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009c, code lost:
    
        r0 = r13 - r14;
        java.lang.System.arraycopy(r9, r14, r9, 16 - r0, r0);
        java.util.Arrays.fill(r9, r14, (16 - r13) + r14, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ad, code lost:
    
        return java.net.InetAddress.getByAddress(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress decodeIpv6(String str, int i6, int i7) {
        int i8;
        byte[] bArr = new byte[16];
        int i9 = i6;
        int i10 = 0;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            if (i9 < i7) {
                if (i10 != 16) {
                    int i13 = i9 + 2;
                    if (i13 <= i7 && w.x(str, "::", i9, false, 4, null)) {
                        if (i11 == -1) {
                            i10 += 2;
                            if (i13 != i7) {
                                i12 = i13;
                                i11 = i10;
                                i9 = i12;
                                int i14 = 0;
                                while (i9 < i7) {
                                }
                                i8 = i9 - i12;
                                if (i8 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i11 = i10;
                            break;
                        }
                        return null;
                    }
                    if (i10 != 0) {
                        if (w.x(str, ":", i9, false, 4, null)) {
                            i9++;
                        } else {
                            if (!w.x(str, ".", i9, false, 4, null) || !decodeIpv4Suffix(str, i12, i7, bArr, i10 - 2)) {
                                return null;
                            }
                            i10 += 2;
                        }
                    }
                    i12 = i9;
                    i9 = i12;
                    int i142 = 0;
                    while (i9 < i7) {
                        int hexDigit = Util.parseHexDigit(str.charAt(i9));
                        if (hexDigit == -1) {
                            break;
                        }
                        i142 = (i142 << 4) + hexDigit;
                        i9++;
                    }
                    i8 = i9 - i12;
                    if (i8 == 0 || i8 > 4) {
                        break;
                    }
                    int i15 = i10 + 1;
                    bArr[i10] = (byte) ((i142 >>> 8) & 255);
                    i10 = i15 + 1;
                    bArr[i15] = (byte) (i142 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
        int i6 = -1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < bArr.length) {
            int i10 = i8;
            while (i10 < 16 && bArr[i10] == 0 && bArr[i10 + 1] == 0) {
                i10 += 2;
            }
            int i11 = i10 - i8;
            if (i11 > i9 && i11 >= 4) {
                i6 = i8;
                i9 = i11;
            }
            i8 = i10 + 2;
        }
        Buffer buffer = new Buffer();
        while (i7 < bArr.length) {
            if (i7 == i6) {
                buffer.writeByte(58);
                i7 += i9;
                if (i7 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i7 > 0) {
                    buffer.writeByte(58);
                }
                buffer.writeHexadecimalUnsignedLong((Util.and(bArr[i7], 255) << 8) | Util.and(bArr[i7 + 1], 255));
                i7 += 2;
            }
        }
        return buffer.readUtf8();
    }

    public static final String toCanonicalHost(String str) {
        l.d(str, "<this>");
        if (!x.D(str, ":", false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                l.c(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                l.c(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                l.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                if (containsInvalidHostnameAsciiCodes(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressDecodeIpv6 = (w.y(str, "[", false, 2, null) && w.k(str, "]", false, 2, null)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
        if (inetAddressDecodeIpv6 == null) {
            return null;
        }
        byte[] address = inetAddressDecodeIpv6.getAddress();
        if (address.length == 16) {
            l.c(address, "address");
            return inet6AddressToAscii(address);
        }
        if (address.length == 4) {
            return inetAddressDecodeIpv6.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }
}
