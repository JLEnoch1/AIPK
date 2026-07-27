package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.crypto.params.ECDomainParameters;
import com.bouncycastle.crypto.params.ECKeyGenerationParameters;
import com.bouncycastle.math.ec.ECCurve;
import com.bouncycastle.math.ec.ECFieldElement;
import com.bouncycastle.math.ec.ECPoint;
import com.cntrust.securecore.utils.ECKeyPairGenerator1;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class SM2 {
    public static String[] ecc_param = {"FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF", "FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC", "28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93", "FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123", "32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", "BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0"};
    public final BigInteger ecc_a;
    public final BigInteger ecc_b;
    public final ECDomainParameters ecc_bc_spec;
    public final ECCurve ecc_curve;
    public final BigInteger ecc_gx;
    public final ECFieldElement ecc_gx_fieldelement;
    public final BigInteger ecc_gy;
    public final ECFieldElement ecc_gy_fieldelement;
    public final ECKeyPairGenerator1 ecc_key_pair_generator;
    public final BigInteger ecc_n;
    public final BigInteger ecc_p;
    public final ECPoint ecc_point_g;
    public final SM2Enc sm2Enc;
    public final SM2Sign sm2Sign;
    public final SM2Utils sm2Utils;
    public final SM3Digest sm3Digest;

    public SM2() {
        BigInteger bigInteger = new BigInteger(ecc_param[0], 16);
        this.ecc_p = bigInteger;
        BigInteger bigInteger2 = new BigInteger(ecc_param[1], 16);
        this.ecc_a = bigInteger2;
        BigInteger bigInteger3 = new BigInteger(ecc_param[2], 16);
        this.ecc_b = bigInteger3;
        BigInteger bigInteger4 = new BigInteger(ecc_param[3], 16);
        this.ecc_n = bigInteger4;
        BigInteger bigInteger5 = new BigInteger(ecc_param[4], 16);
        this.ecc_gx = bigInteger5;
        BigInteger bigInteger6 = new BigInteger(ecc_param[5], 16);
        this.ecc_gy = bigInteger6;
        ECFieldElement.Fp fp = new ECFieldElement.Fp(bigInteger, bigInteger5);
        this.ecc_gx_fieldelement = fp;
        ECFieldElement.Fp fp2 = new ECFieldElement.Fp(bigInteger, bigInteger6);
        this.ecc_gy_fieldelement = fp2;
        ECCurve.Fp fp3 = new ECCurve.Fp(bigInteger, bigInteger2, bigInteger3);
        this.ecc_curve = fp3;
        ECPoint.Fp fp4 = new ECPoint.Fp(fp3, fp, fp2);
        this.ecc_point_g = fp4;
        ECDomainParameters eCDomainParameters = new ECDomainParameters(fp3, fp4, bigInteger4);
        this.ecc_bc_spec = eCDomainParameters;
        ECKeyGenerationParameters eCKeyGenerationParameters = new ECKeyGenerationParameters(eCDomainParameters, new SecureRandom());
        ECKeyPairGenerator1 eCKeyPairGenerator1 = new ECKeyPairGenerator1();
        this.ecc_key_pair_generator = eCKeyPairGenerator1;
        eCKeyPairGenerator1.init(eCKeyGenerationParameters);
        SM2Sign sM2Sign = new SM2Sign();
        this.sm2Sign = sM2Sign;
        sM2Sign.init(eCKeyGenerationParameters);
        SM2Utils sM2Utils = new SM2Utils();
        this.sm2Utils = sM2Utils;
        sM2Utils.init(eCKeyGenerationParameters);
        SM3Digest sM3Digest = new SM3Digest();
        this.sm3Digest = sM3Digest;
        sM3Digest.init(eCKeyGenerationParameters);
        SM2Enc sM2Enc = new SM2Enc();
        this.sm2Enc = sM2Enc;
        sM2Enc.init(eCKeyGenerationParameters);
    }

    public static SM2 Instance() {
        return new SM2();
    }
}
