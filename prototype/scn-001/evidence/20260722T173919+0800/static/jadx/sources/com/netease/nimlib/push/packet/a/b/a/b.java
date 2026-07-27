package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static boolean a(d dVar) {
        return a(dVar.d());
    }

    public static boolean a(com.netease.nimlib.push.packet.a.b.b.a aVar) {
        return aVar.a() == 1;
    }

    public static h a(d dVar, h hVar) {
        if (dVar.a(hVar.c())) {
            return dVar.a(hVar);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static void a(e[] eVarArr, int i, int i2, e eVar) {
        e[] eVarArr2 = new e[i2];
        int i3 = 0;
        eVarArr2[0] = eVarArr[i];
        while (true) {
            i3++;
            if (i3 >= i2) {
                break;
            } else {
                eVarArr2[i3] = eVarArr2[i3 - 1].b(eVarArr[i + i3]);
            }
        }
        int i4 = i3 - 1;
        if (eVar != null) {
            eVarArr2[i4] = eVarArr2[i4].b(eVar);
        }
        e eVarE = eVarArr2[i4].e();
        while (i4 > 0) {
            int i5 = i4 - 1;
            int i6 = i4 + i;
            e eVar2 = eVarArr[i6];
            eVarArr[i6] = eVarArr2[i5].b(eVarE);
            eVarE = eVarE.b(eVar2);
            i4 = i5;
        }
        eVarArr[i] = eVarE;
    }

    public static h a(h hVar, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        h hVarC = hVar.c().c();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                hVarC = hVar;
            }
            for (int i = 1; i < iBitLength; i++) {
                hVar = hVar.t();
                if (bigIntegerAbs.testBit(i)) {
                    hVarC = hVarC.b(hVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? hVarC.s() : hVarC;
    }

    static h a(h hVar) {
        if (hVar.q()) {
            return hVar;
        }
        throw new IllegalStateException("Invalid result");
    }

    static h a(h hVar, BigInteger bigInteger, h hVar2, BigInteger bigInteger2) {
        boolean z = bigInteger.signum() < 0;
        boolean z2 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, t.a(bigIntegerAbs.bitLength())));
        int iMax2 = Math.max(2, Math.min(16, t.a(bigIntegerAbs2.bitLength())));
        s sVarA = t.a(hVar, iMax, true);
        s sVarA2 = t.a(hVar2, iMax2, true);
        return a(z ? sVarA.b() : sVarA.a(), z ? sVarA.a() : sVarA.b(), t.b(iMax, bigIntegerAbs), z2 ? sVarA2.b() : sVarA2.a(), z2 ? sVarA2.a() : sVarA2.b(), t.b(iMax2, bigIntegerAbs2));
    }

    static h a(h hVar, BigInteger bigInteger, i iVar, BigInteger bigInteger2) {
        boolean z = bigInteger.signum() < 0;
        boolean z2 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iMax = Math.max(2, Math.min(16, t.a(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()))));
        h hVarA = t.a(hVar, iMax, true, iVar);
        s sVarA = t.a(hVar);
        s sVarA2 = t.a(hVarA);
        return a(z ? sVarA.b() : sVarA.a(), z ? sVarA.a() : sVarA.b(), t.b(iMax, bigIntegerAbs), z2 ? sVarA2.b() : sVarA2.a(), z2 ? sVarA2.a() : sVarA2.b(), t.b(iMax, bigIntegerAbs2));
    }

    private static h a(h[] hVarArr, h[] hVarArr2, byte[] bArr, h[] hVarArr3, h[] hVarArr4, byte[] bArr2) {
        h hVarB;
        int iMax = Math.max(bArr.length, bArr2.length);
        h hVarC = hVarArr[0].c().c();
        int i = iMax - 1;
        h hVarD = hVarC;
        int i2 = 0;
        while (i >= 0) {
            byte b2 = i < bArr.length ? bArr[i] : (byte) 0;
            byte b3 = i < bArr2.length ? bArr2[i] : (byte) 0;
            if ((b2 | b3) == 0) {
                i2++;
            } else {
                if (b2 != 0) {
                    hVarB = hVarC.b((b2 < 0 ? hVarArr2 : hVarArr)[Math.abs((int) b2) >>> 1]);
                } else {
                    hVarB = hVarC;
                }
                if (b3 != 0) {
                    hVarB = hVarB.b((b3 < 0 ? hVarArr4 : hVarArr3)[Math.abs((int) b3) >>> 1]);
                }
                if (i2 > 0) {
                    hVarD = hVarD.b(i2);
                    i2 = 0;
                }
                hVarD = hVarD.d(hVarB);
            }
            i--;
        }
        return i2 > 0 ? hVarD.b(i2) : hVarD;
    }
}
