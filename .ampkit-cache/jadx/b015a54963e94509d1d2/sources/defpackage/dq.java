package defpackage;

import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class dq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f20237a = c.a("0123456789abcdef");

    public static final byte[] a() {
        return f20237a;
    }

    public static final String b(xp xpVar, long j) throws EOFException {
        pn1.f(xpVar, "$this$readUtf8Line");
        if (j > 0) {
            long j2 = j - 1;
            if (xpVar.H(j2) == ((byte) 13)) {
                String strY0 = xpVar.y0(j2);
                xpVar.skip(2L);
                return strY0;
            }
        }
        String strY02 = xpVar.y0(j);
        xpVar.skip(1L);
        return strY02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r19 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int c(xp xpVar, oo2 oo2Var, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        xd3 xd3Var;
        pn1.f(xpVar, "$this$selectPrefix");
        pn1.f(oo2Var, "options");
        xd3 xd3Var2 = xpVar.f27826a;
        if (xd3Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = xd3Var2.f27732a;
        int i5 = xd3Var2.f27733b;
        int i6 = xd3Var2.f27734c;
        int[] iArrI = oo2Var.i();
        xd3 xd3Var3 = xd3Var2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = iArrI[i7];
            int i11 = i9 + 1;
            int i12 = iArrI[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (xd3Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == iArrI[i11]) {
                        i2 = iArrI[i11 + i10];
                        if (i == i6) {
                            xd3Var3 = xd3Var3.f;
                            pn1.c(xd3Var3);
                            i = xd3Var3.f27733b;
                            bArr = xd3Var3.f27732a;
                            i6 = xd3Var3.f27734c;
                            if (xd3Var3 == xd3Var2) {
                                xd3Var3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & 255) != iArrI[i11]) {
                    return i8;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    pn1.c(xd3Var3);
                    xd3 xd3Var4 = xd3Var3.f;
                    pn1.c(xd3Var4);
                    i4 = xd3Var4.f27733b;
                    byte[] bArr2 = xd3Var4.f27732a;
                    i3 = xd3Var4.f27734c;
                    if (xd3Var4 != xd3Var2) {
                        xd3Var = xd3Var4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        xd3Var = null;
                    }
                } else {
                    xd3 xd3Var5 = xd3Var3;
                    i3 = i6;
                    i4 = i16;
                    xd3Var = xd3Var5;
                }
                if (z2) {
                    i2 = iArrI[i17];
                    i = i4;
                    i6 = i3;
                    xd3Var3 = xd3Var;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                xd3Var3 = xd3Var;
            }
            if (i2 >= 0) {
                return i2;
            }
            i7 = -i2;
            i5 = i;
        }
    }

    public static /* synthetic */ int d(xp xpVar, oo2 oo2Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return c(xpVar, oo2Var, z);
    }
}
