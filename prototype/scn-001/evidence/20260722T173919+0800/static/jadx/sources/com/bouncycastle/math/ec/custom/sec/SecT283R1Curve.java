package com.bouncycastle.math.ec.custom.sec;

import com.bouncycastle.math.ec.ECCurve;
import com.bouncycastle.math.ec.ECFieldElement;
import com.bouncycastle.math.ec.ECLookupTable;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.math.raw.Nat320;
import com.bouncycastle.util.encoders.Hex;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SecT283R1Curve extends ECCurve.AbstractF2m {
    private static final int SecT283R1_DEFAULT_COORDS = 6;
    public SecT283R1Point infinity;

    public SecT283R1Curve() {
        super(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS, 5, 7, 12);
        this.infinity = new SecT283R1Point(this, null, null);
        this.f7713a = fromBigInteger(BigInteger.valueOf(1L));
        this.f7714b = fromBigInteger(new BigInteger(1, Hex.decode("027B680AC8B8596DA5A4AF8A19A0303FCA97FD7645309FA2A581485AF6263E313B79A2F5")));
        this.order = new BigInteger(1, Hex.decode("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEF90399660FC938A90165B042A7CEFADB307"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT283R1Curve();
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECLookupTable createCacheSafeLookupTable(ECPoint[] eCPointArr, int i, final int i2) {
        final long[] jArr = new long[i2 * 5 * 2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            ECPoint eCPoint = eCPointArr[i + i4];
            Nat320.copy64(((SecT283FieldElement) eCPoint.getRawXCoord()).x, 0, jArr, i3);
            int i5 = i3 + 5;
            Nat320.copy64(((SecT283FieldElement) eCPoint.getRawYCoord()).x, 0, jArr, i5);
            i3 = i5 + 5;
        }
        return new ECLookupTable() { // from class: com.bouncycastle.math.ec.custom.sec.SecT283R1Curve.1
            @Override // com.bouncycastle.math.ec.ECLookupTable
            public int getSize() {
                return i2;
            }

            @Override // com.bouncycastle.math.ec.ECLookupTable
            public ECPoint lookup(int i6) {
                long[] jArrCreate64 = Nat320.create64();
                long[] jArrCreate642 = Nat320.create64();
                int i7 = 0;
                for (int i8 = 0; i8 < i2; i8++) {
                    long j = ((i8 ^ i6) - 1) >> 31;
                    for (int i9 = 0; i9 < 5; i9++) {
                        long j2 = jArrCreate64[i9];
                        long[] jArr2 = jArr;
                        jArrCreate64[i9] = j2 ^ (jArr2[i7 + i9] & j);
                        jArrCreate642[i9] = jArrCreate642[i9] ^ (jArr2[(i7 + 5) + i9] & j);
                    }
                    i7 += 10;
                }
                return SecT283R1Curve.this.createRawPoint(new SecT283FieldElement(jArrCreate64), new SecT283FieldElement(jArrCreate642), false);
            }
        };
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new SecT283R1Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecT283FieldElement(bigInteger);
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public int getFieldSize() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS;
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }

    public int getK1() {
        return 5;
    }

    public int getK2() {
        return 7;
    }

    public int getK3() {
        return 12;
    }

    public int getM() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS;
    }

    @Override // com.bouncycastle.math.ec.ECCurve.AbstractF2m
    public boolean isKoblitz() {
        return false;
    }

    public boolean isTrinomial() {
        return false;
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 6;
    }

    @Override // com.bouncycastle.math.ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new SecT283R1Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }
}
