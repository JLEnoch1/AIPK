package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class j extends a {
    @Override // com.netease.nimlib.push.packet.a.b.a.a
    protected h b(h hVar, BigInteger bigInteger) {
        d dVarC = hVar.c();
        if (bigInteger.bitLength() > l.a(dVarC)) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        k kVarA = l.a(hVar);
        f fVarA = kVarA.a();
        int iC = kVarA.c();
        int i = ((r1 + iC) - 1) / iC;
        h hVarC = dVarC.c();
        int i2 = iC * i;
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.b.a(i2, bigInteger);
        int i3 = i2 - 1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = 0;
            for (int i6 = i3 - i4; i6 >= 0; i6 -= i) {
                int i7 = iArrA[i6 >>> 5] >>> (i6 & 31);
                i5 = ((i5 ^ (i7 >>> 1)) << 1) ^ i7;
            }
            hVarC = hVarC.d(fVarA.a(i5));
        }
        return hVarC.b(kVarA.b());
    }
}
