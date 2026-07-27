package defpackage;

import okio.ByteString;
import okio.SegmentedByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f23698a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0066, code lost:
    
        return -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(byte[] bArr, int i) {
        byte b2;
        int i2;
        int length = bArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i3 < length) {
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                int i6 = i5 + 1;
                if (i5 != i) {
                    if (b3 != 10 && b3 != 13) {
                        if (!((b3 >= 0 && 31 >= b3) || (127 <= b3 && 159 >= b3))) {
                        }
                        return -1;
                    }
                    if (b3 != 65533) {
                        i4 += b3 < 65536 ? 1 : 2;
                        i3++;
                        while (true) {
                            i5 = i6;
                            if (i3 < length && (b2 = bArr[i3]) >= 0) {
                                i3++;
                                i6 = i5 + 1;
                                if (i5 != i) {
                                    if (b2 != 10 && b2 != 13) {
                                        if ((b2 >= 0 && 31 >= b2) || (127 <= b2 && 159 >= b2)) {
                                            break loop0;
                                        }
                                    } else {
                                        if (b2 == 65533) {
                                            break loop0;
                                        }
                                        i4 += b2 < 65536 ? 1 : 2;
                                    }
                                } else {
                                    return i4;
                                }
                            } else {
                                break;
                            }
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return i4;
                }
            } else {
                if ((b3 >> 5) == -2) {
                    int i7 = i3 + 1;
                    if (length <= i7) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b4 = bArr[i7];
                    if (!((b4 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    int i8 = (b4 ^ 3968) ^ (b3 << 6);
                    if (i8 < 128) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    i2 = i5 + 1;
                    if (i5 == i) {
                        return i4;
                    }
                    if (i8 != 10 && i8 != 13) {
                        if (!((i8 >= 0 && 31 >= i8) || (127 <= i8 && 159 >= i8))) {
                        }
                        return -1;
                    }
                    if (i8 == 65533) {
                        return -1;
                    }
                    i4 += i8 < 65536 ? 1 : 2;
                    k34 k34Var = k34.f23233a;
                    i3 += 2;
                } else if ((b3 >> 4) == -2) {
                    int i9 = i3 + 2;
                    if (length <= i9) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b5 = bArr[i3 + 1];
                    if (!((b5 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b6 = bArr[i9];
                    if (!((b6 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    int i10 = ((b6 ^ (-123008)) ^ (b5 << 6)) ^ (b3 << 12);
                    if (i10 < 2048) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    if (55296 <= i10 && 57343 >= i10) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    i2 = i5 + 1;
                    if (i5 == i) {
                        return i4;
                    }
                    if (i10 != 10 && i10 != 13) {
                        if (!((i10 >= 0 && 31 >= i10) || (127 <= i10 && 159 >= i10))) {
                        }
                        return -1;
                    }
                    if (i10 == 65533) {
                        return -1;
                    }
                    i4 += i10 < 65536 ? 1 : 2;
                    k34 k34Var2 = k34.f23233a;
                    i3 += 3;
                } else {
                    if ((b3 >> 3) != -2) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    int i11 = i3 + 3;
                    if (length <= i11) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b7 = bArr[i3 + 1];
                    if (!((b7 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b8 = bArr[i3 + 2];
                    if (!((b8 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    byte b9 = bArr[i11];
                    if (!((b9 & 192) == 128)) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    int i12 = (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12)) ^ (b3 << 18);
                    if (i12 > 1114111) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    if (55296 <= i12 && 57343 >= i12) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    if (i12 < 65536) {
                        if (i5 == i) {
                            return i4;
                        }
                        return -1;
                    }
                    i2 = i5 + 1;
                    if (i5 == i) {
                        return i4;
                    }
                    if (i12 != 10 && i12 != 13) {
                        if (!((i12 >= 0 && 31 >= i12) || (127 <= i12 && 159 >= i12))) {
                        }
                        return -1;
                    }
                    if (i12 == 65533) {
                        return -1;
                    }
                    i4 += i12 < 65536 ? 1 : 2;
                    k34 k34Var3 = k34.f23233a;
                    i3 += 4;
                }
                i5 = i2;
            }
        }
        return i4;
    }

    public static final ByteString d(ByteString byteString, String str) {
        pn1.f(byteString, "$this$commonDigest");
        pn1.f(str, "algorithm");
        vc1 vc1VarA = xc1.a(str);
        vc1VarA.update(byteString.getData$okio(), 0, byteString.size());
        return new ByteString(vc1VarA.a());
    }

    public static final ByteString e(SegmentedByteString segmentedByteString, String str) {
        pn1.f(segmentedByteString, "$this$commonSegmentDigest");
        pn1.f(str, "algorithm");
        vc1 vc1VarA = xc1.a(str);
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = segmentedByteString.getDirectory$okio()[length + i];
            int i4 = segmentedByteString.getDirectory$okio()[i];
            vc1VarA.update(segmentedByteString.getSegments$okio()[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        return new ByteString(vc1VarA.a());
    }

    public static final void f(ByteString byteString, xp xpVar, int i, int i2) {
        pn1.f(byteString, "$this$commonWrite");
        pn1.f(xpVar, "buffer");
        xpVar.write(byteString.getData$okio(), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        char c3 = 'a';
        if ('a' > c2 || 'f' < c2) {
            c3 = 'A';
            if ('A' > c2 || 'F' < c2) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c2);
            }
        }
        return (c2 - c3) + 10;
    }

    public static final char[] h() {
        return f23698a;
    }
}
