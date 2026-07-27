package okio.internal;

import java.util.Arrays;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class _Utf8Kt {
    public static final byte[] commonAsUtf8ToByteArray(String str) {
        int i6;
        int i7;
        l.d(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            if (l.e(cCharAt, 128) >= 0) {
                int length2 = str.length();
                int i9 = i8;
                while (i8 < length2) {
                    char cCharAt2 = str.charAt(i8);
                    if (l.e(cCharAt2, 128) < 0) {
                        int i10 = i9 + 1;
                        bArr[i9] = (byte) cCharAt2;
                        i8++;
                        while (true) {
                            i9 = i10;
                            if (i8 >= length2 || l.e(str.charAt(i8), 128) >= 0) {
                                break;
                            }
                            i10 = i9 + 1;
                            bArr[i9] = (byte) str.charAt(i8);
                            i8++;
                        }
                    } else {
                        if (l.e(cCharAt2, 2048) < 0) {
                            int i11 = i9 + 1;
                            bArr[i9] = (byte) ((cCharAt2 >> 6) | 192);
                            byte b6 = (byte) ((cCharAt2 & '?') | 128);
                            i6 = i11 + 1;
                            bArr[i11] = b6;
                        } else {
                            if (55296 <= cCharAt2 && cCharAt2 < 57344) {
                                if (l.e(cCharAt2, 56319) <= 0 && length2 > (i7 = i8 + 1)) {
                                    char cCharAt3 = str.charAt(i7);
                                    if (56320 <= cCharAt3 && cCharAt3 < 57344) {
                                        int iCharAt = ((cCharAt2 << '\n') + str.charAt(i7)) - 56613888;
                                        int i12 = i9 + 1;
                                        bArr[i9] = (byte) ((iCharAt >> 18) | 240);
                                        int i13 = i12 + 1;
                                        bArr[i12] = (byte) (((iCharAt >> 12) & 63) | 128);
                                        int i14 = i13 + 1;
                                        bArr[i13] = (byte) (((iCharAt >> 6) & 63) | 128);
                                        byte b7 = (byte) ((iCharAt & 63) | 128);
                                        i6 = i14 + 1;
                                        bArr[i14] = b7;
                                        i8 += 2;
                                        i9 = i6;
                                    }
                                }
                                i6 = i9 + 1;
                                bArr[i9] = Utf8.REPLACEMENT_BYTE;
                            } else {
                                int i15 = i9 + 1;
                                bArr[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                                int i16 = i15 + 1;
                                bArr[i15] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                                byte b8 = (byte) ((cCharAt2 & '?') | 128);
                                i6 = i16 + 1;
                                bArr[i16] = b8;
                            }
                        }
                        i8++;
                        i9 = i6;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i9);
                l.c(bArrCopyOf, "copyOf(this, newSize)");
                return bArrCopyOf;
            }
            bArr[i8] = (byte) cCharAt;
            i8++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        l.c(bArrCopyOf2, "copyOf(this, newSize)");
        return bArrCopyOf2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x010d, code lost:
    
        if (((r16[r5] & 192) == 128) == false) goto L94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String commonToUtf8String(byte[] bArr, int i6, int i7) {
        byte b6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = i6;
        l.d(bArr, "<this>");
        if (i13 < 0 || i7 > bArr.length || i13 > i7) {
            throw new ArrayIndexOutOfBoundsException("size=" + bArr.length + " beginIndex=" + i13 + " endIndex=" + i7);
        }
        char[] cArr = new char[i7 - i13];
        int i14 = 0;
        while (i13 < i7) {
            byte b7 = bArr[i13];
            if (b7 >= 0) {
                int i15 = i14 + 1;
                cArr[i14] = (char) b7;
                i13++;
                while (true) {
                    i14 = i15;
                    if (i13 >= i7 || (b6 = bArr[i13]) < 0) {
                        break;
                    }
                    i13++;
                    i15 = i14 + 1;
                    cArr[i14] = (char) b6;
                }
            } else {
                if ((b7 >> 5) == -2) {
                    int i16 = i13 + 1;
                    if (i7 <= i16) {
                        i8 = i14 + 1;
                        cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                    } else {
                        byte b8 = bArr[i16];
                        if ((b8 & 192) == 128) {
                            int i17 = (b7 << 6) ^ (b8 ^ 3968);
                            if (i17 < 128) {
                                i8 = i14 + 1;
                                cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            } else {
                                i8 = i14 + 1;
                                cArr[i14] = (char) i17;
                            }
                            i14 = i8;
                            i9 = 2;
                        } else {
                            i8 = i14 + 1;
                            cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        }
                    }
                    i14 = i8;
                    i9 = 1;
                } else {
                    if ((b7 >> 4) == -2) {
                        int i18 = i13 + 2;
                        if (i7 <= i18) {
                            i8 = i14 + 1;
                            cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            int i19 = i13 + 1;
                            if (i7 > i19) {
                            }
                            i14 = i8;
                            i9 = 1;
                        } else {
                            byte b9 = bArr[i13 + 1];
                            if ((b9 & 192) == 128) {
                                byte b10 = bArr[i18];
                                if ((b10 & 192) == 128) {
                                    int i20 = (b7 << 12) ^ ((b10 ^ (-123008)) ^ (b9 << 6));
                                    if (i20 < 2048) {
                                        i10 = i14 + 1;
                                        cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                    } else {
                                        if (55296 <= i20 && i20 < 57344) {
                                            i10 = i14 + 1;
                                            cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                        } else {
                                            i10 = i14 + 1;
                                            cArr[i14] = (char) i20;
                                        }
                                    }
                                    i14 = i10;
                                } else {
                                    i8 = i14 + 1;
                                    cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                    i14 = i8;
                                    i9 = 2;
                                }
                            } else {
                                i8 = i14 + 1;
                                cArr[i14] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                i14 = i8;
                                i9 = 1;
                            }
                        }
                    } else if ((b7 >> 3) == -2) {
                        int i21 = i13 + 3;
                        if (i7 <= i21) {
                            i12 = i14 + 1;
                            cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                            int i22 = i13 + 1;
                            if (i7 > i22) {
                                if ((bArr[i22] & 192) == 128) {
                                    int i23 = i13 + 2;
                                    if (i7 > i23) {
                                    }
                                    i14 = i12;
                                    i9 = 2;
                                }
                            }
                            i14 = i12;
                            i9 = 1;
                        } else {
                            byte b11 = bArr[i13 + 1];
                            if ((b11 & 192) == 128) {
                                byte b12 = bArr[i13 + 2];
                                if ((b12 & 192) == 128) {
                                    byte b13 = bArr[i21];
                                    if ((b13 & 192) == 128) {
                                        int i24 = (b7 << 18) ^ (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12));
                                        if (i24 > 1114111) {
                                            i11 = i14 + 1;
                                            cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                                        } else {
                                            if ((55296 <= i24 && i24 < 57344) || i24 < 65536 || i24 == 65533) {
                                                i11 = i14 + 1;
                                                cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                                            } else {
                                                int i25 = i14 + 1;
                                                cArr[i14] = (char) ((i24 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                                char c6 = (char) ((i24 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                                i11 = i25 + 1;
                                                cArr[i25] = c6;
                                            }
                                        }
                                        i9 = 4;
                                        i14 = i11;
                                    } else {
                                        i12 = i14 + 1;
                                        cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                                        i14 = i12;
                                    }
                                } else {
                                    i12 = i14 + 1;
                                    cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                                    i14 = i12;
                                    i9 = 2;
                                }
                            } else {
                                i12 = i14 + 1;
                                cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                                i14 = i12;
                                i9 = 1;
                            }
                        }
                    } else {
                        cArr[i14] = Utf8.REPLACEMENT_CHARACTER;
                        i13++;
                        i14++;
                    }
                    i9 = 3;
                }
                i13 += i9;
            }
        }
        return w.i(cArr, 0, i14);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i6 = 0;
        }
        if ((i8 & 2) != 0) {
            i7 = bArr.length;
        }
        return commonToUtf8String(bArr, i6, i7);
    }
}
