package com.google.zxing.qrcode.decoder;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import s3.l;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f5984a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5985a;

        static {
            int[] iArr = new int[h.values().length];
            f5985a = iArr;
            try {
                iArr[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5985a[h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5985a[h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5985a[h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5985a[h.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5985a[h.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5985a[h.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5985a[h.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5985a[h.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5985a[h.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9 A[LOOP:0: B:52:0x001e->B:49:0x00d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static s3.e a(byte[] bArr, j jVar, f fVar, Map map) throws com.google.zxing.h {
        h hVar;
        s3.c cVar = new s3.c(bArr);
        StringBuilder sb = new StringBuilder(50);
        int i6 = 1;
        ArrayList arrayList = new ArrayList(1);
        s3.d characterSetECIByValue = null;
        int i7 = -1;
        int iB = -1;
        boolean z5 = false;
        while (true) {
            try {
                h hVarForBits = cVar.a() < 4 ? h.TERMINATOR : h.forBits(cVar.b(4));
                int[] iArr = a.f5985a;
                switch (iArr[hVarForBits.ordinal()]) {
                    case 5:
                        hVar = hVarForBits;
                        if (hVar != h.TERMINATOR) {
                            return new s3.e(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, fVar == null ? null : fVar.toString(), i7, iB);
                        }
                        i6 = 1;
                        break;
                    case 6:
                    case 7:
                        hVar = hVarForBits;
                        z5 = true;
                        if (hVar != h.TERMINATOR) {
                        }
                        break;
                    case 8:
                        if (cVar.a() < 16) {
                            throw com.google.zxing.h.getFormatInstance();
                        }
                        int iB2 = cVar.b(8);
                        iB = cVar.b(8);
                        i7 = iB2;
                        hVar = hVarForBits;
                        if (hVar != h.TERMINATOR) {
                        }
                        break;
                    case 9:
                        characterSetECIByValue = s3.d.getCharacterSetECIByValue(g(cVar));
                        if (characterSetECIByValue == null) {
                            throw com.google.zxing.h.getFormatInstance();
                        }
                        hVar = hVarForBits;
                        if (hVar != h.TERMINATOR) {
                        }
                        break;
                    case 10:
                        int iB3 = cVar.b(4);
                        int iB4 = cVar.b(hVarForBits.getCharacterCountBits(jVar));
                        if (iB3 == i6) {
                            d(cVar, sb, iB4);
                        }
                        hVar = hVarForBits;
                        if (hVar != h.TERMINATOR) {
                        }
                        break;
                    default:
                        int iB5 = cVar.b(hVarForBits.getCharacterCountBits(jVar));
                        int i8 = iArr[hVarForBits.ordinal()];
                        if (i8 == i6) {
                            hVar = hVarForBits;
                            f(cVar, sb, iB5);
                        } else if (i8 == 2) {
                            hVar = hVarForBits;
                            b(cVar, sb, iB5, z5);
                        } else if (i8 == 3) {
                            hVar = hVarForBits;
                            c(cVar, sb, iB5, characterSetECIByValue, arrayList, map);
                        } else {
                            if (i8 != 4) {
                                throw com.google.zxing.h.getFormatInstance();
                            }
                            e(cVar, sb, iB5);
                            hVar = hVarForBits;
                        }
                        if (hVar != h.TERMINATOR) {
                        }
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw com.google.zxing.h.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(s3.c cVar, StringBuilder sb, int i6, boolean z5) throws com.google.zxing.h {
        while (i6 > 1) {
            if (cVar.a() < 11) {
                throw com.google.zxing.h.getFormatInstance();
            }
            int iB = cVar.b(11);
            sb.append(h(iB / 45));
            sb.append(h(iB % 45));
            i6 -= 2;
        }
        if (i6 == 1) {
            if (cVar.a() < 6) {
                throw com.google.zxing.h.getFormatInstance();
            }
            sb.append(h(cVar.b(6)));
        }
        if (z5) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i7 = length + 1;
                        if (sb.charAt(i7) == '%') {
                            sb.deleteCharAt(i7);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    }
                }
            }
        }
    }

    private static void c(s3.c cVar, StringBuilder sb, int i6, s3.d dVar, Collection collection, Map map) throws com.google.zxing.h {
        if ((i6 << 3) > cVar.a()) {
            throw com.google.zxing.h.getFormatInstance();
        }
        byte[] bArr = new byte[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            bArr[i7] = (byte) cVar.b(8);
        }
        try {
            sb.append(new String(bArr, dVar == null ? l.a(bArr, map) : dVar.name()));
            collection.add(bArr);
        } catch (UnsupportedEncodingException unused) {
            throw com.google.zxing.h.getFormatInstance();
        }
    }

    private static void d(s3.c cVar, StringBuilder sb, int i6) throws com.google.zxing.h {
        if (i6 * 13 > cVar.a()) {
            throw com.google.zxing.h.getFormatInstance();
        }
        byte[] bArr = new byte[i6 * 2];
        int i7 = 0;
        while (i6 > 0) {
            int iB = cVar.b(13);
            int i8 = (iB % 96) | ((iB / 96) << 8);
            int i9 = i8 + (i8 < 959 ? 41377 : 42657);
            bArr[i7] = (byte) (i9 >> 8);
            bArr[i7 + 1] = (byte) i9;
            i7 += 2;
            i6--;
        }
        try {
            sb.append(new String(bArr, "GB2312"));
        } catch (UnsupportedEncodingException unused) {
            throw com.google.zxing.h.getFormatInstance();
        }
    }

    private static void e(s3.c cVar, StringBuilder sb, int i6) throws com.google.zxing.h {
        if (i6 * 13 > cVar.a()) {
            throw com.google.zxing.h.getFormatInstance();
        }
        byte[] bArr = new byte[i6 * 2];
        int i7 = 0;
        while (i6 > 0) {
            int iB = cVar.b(13);
            int i8 = (iB % 192) | ((iB / 192) << 8);
            int i9 = i8 + (i8 < 7936 ? 33088 : 49472);
            bArr[i7] = (byte) (i9 >> 8);
            bArr[i7 + 1] = (byte) i9;
            i7 += 2;
            i6--;
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw com.google.zxing.h.getFormatInstance();
        }
    }

    private static void f(s3.c cVar, StringBuilder sb, int i6) throws com.google.zxing.h {
        while (i6 >= 3) {
            if (cVar.a() < 10) {
                throw com.google.zxing.h.getFormatInstance();
            }
            int iB = cVar.b(10);
            if (iB >= 1000) {
                throw com.google.zxing.h.getFormatInstance();
            }
            sb.append(h(iB / 100));
            sb.append(h((iB / 10) % 10));
            sb.append(h(iB % 10));
            i6 -= 3;
        }
        if (i6 == 2) {
            if (cVar.a() < 7) {
                throw com.google.zxing.h.getFormatInstance();
            }
            int iB2 = cVar.b(7);
            if (iB2 >= 100) {
                throw com.google.zxing.h.getFormatInstance();
            }
            sb.append(h(iB2 / 10));
            sb.append(h(iB2 % 10));
            return;
        }
        if (i6 == 1) {
            if (cVar.a() < 4) {
                throw com.google.zxing.h.getFormatInstance();
            }
            int iB3 = cVar.b(4);
            if (iB3 >= 10) {
                throw com.google.zxing.h.getFormatInstance();
            }
            sb.append(h(iB3));
        }
    }

    private static int g(s3.c cVar) throws com.google.zxing.h {
        int iB = cVar.b(8);
        if ((iB & 128) == 0) {
            return iB & 127;
        }
        if ((iB & 192) == 128) {
            return cVar.b(8) | ((iB & 63) << 8);
        }
        if ((iB & 224) == 192) {
            return cVar.b(16) | ((iB & 31) << 16);
        }
        throw com.google.zxing.h.getFormatInstance();
    }

    private static char h(int i6) throws com.google.zxing.h {
        char[] cArr = f5984a;
        if (i6 < cArr.length) {
            return cArr[i6];
        }
        throw com.google.zxing.h.getFormatInstance();
    }
}
