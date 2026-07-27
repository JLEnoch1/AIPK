package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class r extends a {
    protected int a(int i) {
        return t.a(i);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.a
    protected h b(h hVar, BigInteger bigInteger) {
        h hVarB;
        int iMax = Math.max(2, Math.min(16, a(bigInteger.bitLength())));
        s sVarA = t.a(hVar, iMax, true);
        h[] hVarArrA = sVarA.a();
        h[] hVarArrB = sVarA.b();
        int[] iArrA = t.a(iMax, bigInteger);
        h hVarC = hVar.c().c();
        int length = iArrA.length;
        if (length > 1) {
            length--;
            int i = iArrA[length];
            int i2 = i >> 16;
            int i3 = i & 65535;
            int iAbs = Math.abs(i2);
            h[] hVarArr = i2 < 0 ? hVarArrB : hVarArrA;
            if ((iAbs << 2) < (1 << iMax)) {
                byte b2 = n.f16109a[iAbs];
                int i4 = iMax - b2;
                hVarB = hVarArr[((1 << (iMax - 1)) - 1) >>> 1].b(hVarArr[(((iAbs ^ (1 << (b2 - 1))) << i4) + 1) >>> 1]);
                i3 -= i4;
            } else {
                hVarB = hVarArr[iAbs >>> 1];
            }
            hVarC = hVarB.b(i3);
        }
        while (length > 0) {
            length--;
            int i5 = iArrA[length];
            int i6 = i5 >> 16;
            hVarC = hVarC.d((i6 < 0 ? hVarArrB : hVarArrA)[Math.abs(i6) >>> 1]).b(i5 & 65535);
        }
        return hVarC;
    }
}
