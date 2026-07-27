package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.umeng.analytics.pro.ei;
import defpackage.r06;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f10881a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f10882b = 0;

    static int a(byte[] bArr, int i, x xVar) throws zzer {
        int iJ = j(bArr, i, xVar);
        int i2 = xVar.f10876a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iJ) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            xVar.f10878c = zzdf.zzb;
            return iJ;
        }
        xVar.f10878c = zzdf.zzr(bArr, iJ, i2);
        return iJ + i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int b(int i, byte[] bArr, int i2, int i3, u0 u0Var, w0 w0Var, k2 k2Var, x xVar) throws IOException {
        int i4;
        o0 o0Var = u0Var.zzb;
        zzhf zzhfVar = w0Var.f10869b.f10863b;
        Object objValueOf = null;
        if (zzhfVar == zzhf.zzn) {
            j(bArr, i2, xVar);
            throw null;
        }
        switch (zzhfVar.ordinal()) {
            case 0:
                i4 = i2 + 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(bArr, i2)));
                i2 = i4;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 1:
                i4 = i2 + 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(bArr, i2)));
                i2 = i4;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 2:
            case 3:
                i2 = m(bArr, i2, xVar);
                objValueOf = Long.valueOf(xVar.f10877b);
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 4:
            case 12:
                i2 = j(bArr, i2, xVar);
                objValueOf = Integer.valueOf(xVar.f10876a);
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 5:
            case 15:
                i4 = i2 + 8;
                objValueOf = Long.valueOf(q(bArr, i2));
                i2 = i4;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 6:
            case 14:
                i4 = i2 + 4;
                objValueOf = Integer.valueOf(c(bArr, i2));
                i2 = i4;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 7:
                i2 = m(bArr, i2, xVar);
                objValueOf = Boolean.valueOf(xVar.f10877b != 0);
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 8:
                i2 = h(bArr, i2, xVar);
                objValueOf = xVar.f10878c;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 9:
                int i5 = ((i >>> 3) << 3) | 4;
                a2 a2VarB = t1.a().b(w0Var.f10868a.getClass());
                Object objE = o0Var.e(w0Var.f10869b);
                if (objE == null) {
                    objE = a2VarB.F();
                    o0Var.i(w0Var.f10869b, objE);
                }
                return n(objE, a2VarB, bArr, i2, i3, i5, xVar);
            case 10:
                a2 a2VarB2 = t1.a().b(w0Var.f10868a.getClass());
                Object objE2 = o0Var.e(w0Var.f10869b);
                if (objE2 == null) {
                    objE2 = a2VarB2.F();
                    o0Var.i(w0Var.f10869b, objE2);
                }
                return o(objE2, a2VarB2, bArr, i2, i3, xVar);
            case 11:
                i2 = a(bArr, i2, xVar);
                objValueOf = xVar.f10878c;
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                i2 = j(bArr, i2, xVar);
                objValueOf = Integer.valueOf(e0.a(xVar.f10876a));
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            case 17:
                i2 = m(bArr, i2, xVar);
                objValueOf = Long.valueOf(e0.b(xVar.f10877b));
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
            default:
                o0Var.i(w0Var.f10869b, objValueOf);
                return i2;
        }
    }

    static int c(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    static int d(a2 a2Var, byte[] bArr, int i, int i2, int i3, x xVar) throws IOException {
        Object objF = a2Var.F();
        int iN = n(objF, a2Var, bArr, i, i2, i3, xVar);
        a2Var.G(objF);
        xVar.f10878c = objF;
        return iN;
    }

    static int e(a2 a2Var, byte[] bArr, int i, int i2, x xVar) throws IOException {
        Object objF = a2Var.F();
        int iO = o(objF, a2Var, bArr, i, i2, xVar);
        a2Var.G(objF);
        xVar.f10878c = objF;
        return iO;
    }

    static int f(a2 a2Var, int i, byte[] bArr, int i2, int i3, r06 r06Var, x xVar) throws IOException {
        int iE = e(a2Var, bArr, i2, i3, xVar);
        r06Var.add(xVar.f10878c);
        while (iE < i3) {
            int iJ = j(bArr, iE, xVar);
            if (i != xVar.f10876a) {
                break;
            }
            iE = e(a2Var, bArr, iJ, i3, xVar);
            r06Var.add(xVar.f10878c);
        }
        return iE;
    }

    static int g(byte[] bArr, int i, r06 r06Var, x xVar) throws IOException {
        y0 y0Var = (y0) r06Var;
        int iJ = j(bArr, i, xVar);
        int i2 = xVar.f10876a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, xVar);
            y0Var.f(xVar.f10876a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int h(byte[] bArr, int i, x xVar) throws zzer {
        int iJ = j(bArr, i, xVar);
        int i2 = xVar.f10876a;
        if (i2 < 0) {
            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            xVar.f10878c = "";
            return iJ;
        }
        xVar.f10878c = new String(bArr, iJ, i2, z0.f10888a);
        return iJ + i2;
    }

    static int i(int i, byte[] bArr, int i2, int i3, l2 l2Var, x xVar) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, xVar);
            l2Var.j(i, Long.valueOf(xVar.f10877b));
            return iM;
        }
        if (i4 == 1) {
            l2Var.j(i, Long.valueOf(q(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, xVar);
            int i5 = xVar.f10876a;
            if (i5 < 0) {
                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iJ) {
                throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                l2Var.j(i, zzdf.zzb);
            } else {
                l2Var.j(i, zzdf.zzr(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzer("Protocol message contained an invalid tag (zero).");
            }
            l2Var.j(i, Integer.valueOf(c(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        l2 l2VarF = l2.f();
        int i7 = xVar.e + 1;
        xVar.e = i7;
        r(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iJ2 = j(bArr, i2, xVar);
            i8 = xVar.f10876a;
            if (i8 == i6) {
                i2 = iJ2;
                break;
            }
            i2 = i(i8, bArr, iJ2, i3, l2VarF, xVar);
        }
        xVar.e--;
        if (i2 > i3 || i8 != i6) {
            throw new zzer("Failed to parse the message.");
        }
        l2Var.j(i, l2VarF);
        return i2;
    }

    static int j(byte[] bArr, int i, x xVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return k(b2, bArr, i2, xVar);
        }
        xVar.f10876a = b2;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, x xVar) {
        byte b2 = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b2 >= 0) {
            xVar.f10876a = i4 | (b2 << 7);
            return i3;
        }
        int i5 = i4 | ((b2 & 127) << 7);
        int i6 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            xVar.f10876a = i5 | (b3 << ei.l);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            xVar.f10876a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            xVar.f10876a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                xVar.f10876a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, r06 r06Var, x xVar) {
        y0 y0Var = (y0) r06Var;
        int iJ = j(bArr, i2, xVar);
        y0Var.f(xVar.f10876a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, xVar);
            if (i != xVar.f10876a) {
                break;
            }
            iJ = j(bArr, iJ2, xVar);
            y0Var.f(xVar.f10876a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, x xVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            xVar.f10877b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            i3 = i5;
            b2 = b3;
        }
        xVar.f10877b = j2;
        return i3;
    }

    static int n(Object obj, a2 a2Var, byte[] bArr, int i, int i2, int i3, x xVar) throws IOException {
        p1 p1Var = (p1) a2Var;
        int i4 = xVar.e + 1;
        xVar.e = i4;
        r(i4);
        int iP = p1Var.p(obj, bArr, i, i2, i3, xVar);
        xVar.e--;
        xVar.f10878c = obj;
        return iP;
    }

    static int o(Object obj, a2 a2Var, byte[] bArr, int i, int i2, x xVar) throws IOException {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, xVar);
            i3 = xVar.f10876a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = xVar.e + 1;
        xVar.e = i5;
        r(i5);
        int i6 = i3 + i4;
        a2Var.M(obj, bArr, i4, i6, xVar);
        xVar.e--;
        xVar.f10878c = obj;
        return i6;
    }

    static int p(int i, byte[] bArr, int i2, int i3, x xVar) throws zzer {
        if ((i >>> 3) == 0) {
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return m(bArr, i2, xVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return j(bArr, i2, xVar) + xVar.f10876a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzer("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = j(bArr, i2, xVar);
            i6 = xVar.f10876a;
            if (i6 == i5) {
                break;
            }
            i2 = p(i6, bArr, i2, i3, xVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw new zzer("Failed to parse the message.");
        }
        return i2;
    }

    static long q(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    private static void r(int i) throws zzer {
        if (i >= f10881a) {
            throw new zzer("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
