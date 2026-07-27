package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.crypto.KeyGenerationParameters;
import com.bouncycastle.crypto.params.ECDomainParameters;
import com.bouncycastle.crypto.params.ECKeyGenerationParameters;
import com.bouncycastle.math.ec.ECConstants;
import com.bouncycastle.math.ec.ECMultiplier;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.math.ec.FixedPointCombMultiplier;
import com.bouncycastle.math.ec.WNafUtil;
import com.bouncycastle.util.BigIntegers;
import com.cntrust.securecore.bean.PKI_DATA;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class SM2Sign implements ECConstants {
    public ECDomainParameters params;
    public SecureRandom random;

    public int SignData_PartOne_1(PKI_DATA pki_data, PKI_DATA pki_data2) {
        BigInteger n = this.params.getN();
        int iBitLength = n.bitLength();
        int i = iBitLength >>> 2;
        while (true) {
            BigInteger bigInteger = new BigInteger(iBitLength, this.random);
            if (bigInteger.compareTo(ECConstants.TWO) >= 0 && bigInteger.compareTo(n) < 0 && WNafUtil.getNafWeight(bigInteger) >= i) {
                ECPoint eCPointMultiply = createBasePointMultiplier().multiply(this.params.getG(), bigInteger);
                pki_data.setValue(eCPointMultiply.getEncoded());
                pki_data.setSize(eCPointMultiply.getEncoded().length);
                pki_data2.setValue(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigInteger));
                pki_data2.setSize(pki_data2.getValue().length);
                return 0;
            }
        }
    }

    public int SignData_PartOne_2(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4, PKI_DATA pki_data5, PKI_DATA pki_data6) {
        BigInteger bigIntegerMod;
        BigInteger n = this.params.getN();
        n.bitLength();
        BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
        BigInteger bigInteger2 = new BigInteger(1, pki_data2.getValue());
        BigInteger bigInteger3 = new BigInteger(1, pki_data3.getValue());
        BigInteger bigInteger4 = new BigInteger(1, pki_data4.getValue());
        BigInteger bigInteger5 = new BigInteger(1, pki_data5.getValue());
        do {
            bigIntegerMod = bigInteger2.multiply(bigInteger).multiply(bigInteger4).add(bigInteger2.multiply(bigInteger5)).subtract(bigInteger3).mod(n);
        } while (bigIntegerMod.equals(BigInteger.ZERO));
        int iBitLength = ((n.bitLength() + 7) / 8) + ((n.bitLength() + 7) / 8);
        byte[] bArr = new byte[iBitLength];
        System.arraycopy(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigInteger3), 0, bArr, 0, (n.bitLength() + 7) / 8);
        System.arraycopy(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigIntegerMod), 0, bArr, (n.bitLength() + 7) / 8, (n.bitLength() + 7) / 8);
        pki_data6.setValue(bArr);
        pki_data6.setSize(iBitLength);
        return 0;
    }

    public int SignData_PartTwo_1(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4, PKI_DATA pki_data5, PKI_DATA pki_data6) {
        BigInteger bigInteger;
        if (pki_data == null || pki_data.getSize() == 0 || pki_data3 == null || pki_data3.getSize() == 0 || pki_data2 == null || pki_data2.getSize() == 0) {
            return -1001;
        }
        BigInteger n = this.params.getN();
        int iBitLength = n.bitLength();
        int i = iBitLength >>> 2;
        ECPoint eCPointDecodePoint = SM2.Instance().ecc_curve.decodePoint(pki_data2.getValue());
        BigInteger bigInteger2 = new BigInteger(1, pki_data.getValue());
        BigInteger bigInteger3 = new BigInteger(1, pki_data3.getValue());
        while (true) {
            BigInteger bigInteger4 = new BigInteger(iBitLength, this.random);
            if (bigInteger4.compareTo(ECConstants.TWO) >= 0 && bigInteger4.compareTo(n) < 0 && WNafUtil.getNafWeight(bigInteger4) >= i && bigInteger4.toByteArray().length >= 32) {
                while (true) {
                    bigInteger = new BigInteger(iBitLength, this.random);
                    if (bigInteger.compareTo(ECConstants.TWO) >= 0 && bigInteger.compareTo(n) < 0 && bigInteger.toByteArray().length >= 32 && WNafUtil.getNafWeight(bigInteger) >= i) {
                        break;
                    }
                }
                BigInteger bigIntegerMod = bigInteger2.add(createBasePointMultiplier().multiply(eCPointDecodePoint, bigInteger).add(createBasePointMultiplier().multiply(this.params.getG(), bigInteger4)).getX().toBigInteger()).mod(n);
                if (!bigIntegerMod.equals(BigInteger.ZERO) && bigIntegerMod.toByteArray().length >= 32) {
                    BigInteger bigIntegerMod2 = bigInteger3.multiply(bigInteger).mod(n);
                    BigInteger bigIntegerMod3 = bigInteger3.multiply(bigIntegerMod.add(bigInteger4)).mod(n);
                    pki_data4.setValue(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigIntegerMod));
                    pki_data4.setSize(pki_data4.getValue().length);
                    pki_data5.setValue(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigIntegerMod2));
                    pki_data5.setSize(pki_data5.getValue().length);
                    pki_data6.setValue(BigIntegers.asUnsignedByteArray((n.bitLength() + 7) / 8, bigIntegerMod3));
                    pki_data6.setSize(pki_data5.getValue().length);
                    return 0;
                }
            }
        }
    }

    public ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }

    public void init(KeyGenerationParameters keyGenerationParameters) {
        ECKeyGenerationParameters eCKeyGenerationParameters = (ECKeyGenerationParameters) keyGenerationParameters;
        this.random = eCKeyGenerationParameters.getRandom();
        this.params = eCKeyGenerationParameters.getDomainParameters();
        if (this.random == null) {
            this.random = new SecureRandom();
        }
    }

    public int verifySignData(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        BigInteger n = this.params.getN();
        n.bitLength();
        BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
        ECPoint eCPointDecodePoint = SM2.Instance().ecc_curve.decodePoint(pki_data2.getValue());
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        byte[] value = pki_data3.getValue();
        System.arraycopy(value, 0, bArr, 0, 32);
        System.arraycopy(value, 32, bArr2, 0, 32);
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        BigInteger bigInteger3 = new BigInteger(1, bArr2);
        BigInteger bigIntegerMod = bigInteger2.add(bigInteger3).mod(n);
        if (bigInteger2.intValue() == 0) {
            return -1;
        }
        return bigInteger.add(createBasePointMultiplier().multiply(this.params.getG(), bigInteger3).add(createBasePointMultiplier().multiply(eCPointDecodePoint, bigIntegerMod)).getX().toBigInteger()).mod(n).compareTo(bigInteger2) == 0 ? 0 : -2;
    }
}
