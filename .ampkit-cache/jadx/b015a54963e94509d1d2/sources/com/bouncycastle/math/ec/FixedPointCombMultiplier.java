package com.bouncycastle.math.ec;

import com.bouncycastle.math.raw.Nat;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class FixedPointCombMultiplier extends AbstractECMultiplier {
    public String TAG = "ILocalContainerimp";

    public int getWidthForCombSize(int i) {
        return i > 257 ? 6 : 5;
    }

    @Override // com.bouncycastle.math.ec.AbstractECMultiplier
    public ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        ECCurve curve = eCPoint.getCurve();
        if (bigInteger.bitLength() > FixedPointUtil.getCombSize(curve)) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        FixedPointPreCompInfo fixedPointPreCompInfoPrecompute = FixedPointUtil.precompute(eCPoint);
        ECLookupTable lookupTable = fixedPointPreCompInfoPrecompute.getLookupTable();
        int width = fixedPointPreCompInfoPrecompute.getWidth();
        int i = ((r1 + width) - 1) / width;
        ECPoint infinity = curve.getInfinity();
        int i2 = width * i;
        int[] iArrFromBigInteger = Nat.fromBigInteger(i2, bigInteger);
        int i3 = i2 - 1;
        for (int i4 = 0; i4 < i; i4++) {
            int bit = 0;
            for (int i5 = i3 - i4; i5 >= 0; i5 -= i) {
                bit = (bit << 1) | Nat.getBit(iArrFromBigInteger, i5);
            }
            infinity = infinity.twicePlus(lookupTable.lookup(bit));
        }
        return infinity.add(fixedPointPreCompInfoPrecompute.getOffset());
    }
}
