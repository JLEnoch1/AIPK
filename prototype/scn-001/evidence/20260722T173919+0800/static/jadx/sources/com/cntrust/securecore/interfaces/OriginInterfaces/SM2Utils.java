package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.crypto.AsymmetricCipherKeyPair;
import com.bouncycastle.crypto.KeyGenerationParameters;
import com.bouncycastle.crypto.params.ECDomainParameters;
import com.bouncycastle.crypto.params.ECKeyGenerationParameters;
import com.bouncycastle.crypto.params.ECPrivateKeyParameters;
import com.bouncycastle.crypto.params.ECPublicKeyParameters;
import com.bouncycastle.math.ec.ECMultiplier;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.math.ec.FixedPointCombMultiplier;
import com.bouncycastle.util.BigIntegers;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.utils.Cipher;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.Util;
import defpackage.ko4;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class SM2Utils {
    public ECDomainParameters params;
    public SecureRandom random;

    public int ECC_decrypt_ph_byKMC(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data3 != null && pki_data3.getSize() != 0) {
            String strByteToHex = Util.byteToHex(pki_data3.getValue());
            byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
            int size = (pki_data3.getSize() - 97) * 2;
            int i = size + 130;
            byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
            byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
            SM2 sm2Instance = SM2.Instance();
            BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
            BigInteger bigInteger2 = new BigInteger(1, pki_data2.getValue());
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger);
            ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArrHexToByte);
            ECPoint eCPointSubtract = createBasePointMultiplier().multiply(eCPointDecodePoint, bigIntegerAdd).subtract(createBasePointMultiplier().multiply(eCPointDecodePoint, bigInteger2));
            Cipher cipher = new Cipher();
            cipher.Init_dec(eCPointSubtract);
            cipher.Decrypt(bArrHexToByte2);
            cipher.Dofinal(bArrHexToByte3);
            pki_data4.setSize(bArrHexToByte2.length);
            pki_data4.setValue(bArrHexToByte2);
        }
        return 0;
    }

    public int ECC_decrypt_ph_byKMC_PartOne(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data2 != null && pki_data2.getSize() != 0) {
            String strByteToHex = Util.byteToHex(pki_data2.getValue());
            byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
            int size = (pki_data2.getSize() - 97) * 2;
            int i = size + 130;
            byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
            byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
            SM2 sm2Instance = SM2.Instance();
            BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
            ECPoint eCPointSubtract = createBasePointMultiplier().multiply(sm2Instance.ecc_curve.decodePoint(bArrHexToByte), bigInteger.add(bigInteger)).subtract(sm2Instance.ecc_curve.decodePoint(pki_data3.getValue()));
            Cipher cipher = new Cipher();
            cipher.Init_dec(eCPointSubtract);
            cipher.Decrypt(bArrHexToByte2);
            cipher.Dofinal(bArrHexToByte3);
            pki_data4.setSize(bArrHexToByte2.length);
            pki_data4.setValue(bArrHexToByte2);
        }
        return 0;
    }

    public int ECC_decrypt_ph_byKMC_PartTwo(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data2 != null && pki_data2.getSize() != 0) {
            String strByteToHex = Util.byteToHex(pki_data2.getValue());
            PHlog.d(strByteToHex);
            byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
            int size = (pki_data2.getSize() - 97) * 2;
            int i = size + 130;
            Util.hexToByte(strByteToHex.substring(130, i));
            Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
            ECPoint eCPointMultiply = createBasePointMultiplier().multiply(SM2.Instance().ecc_curve.decodePoint(bArrHexToByte), new BigInteger(1, pki_data.getValue()));
            pki_data3.setValue(eCPointMultiply.getEncoded());
            pki_data3.setSize(eCPointMultiply.getEncoded().length);
        }
        return 0;
    }

    public ECMultiplier createBasePointMultiplier() {
        return new FixedPointCombMultiplier();
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        String strByteToHex = Util.byteToHex(bArr2);
        byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
        int length = (bArr2.length - 97) * 2;
        int i = length + 130;
        byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
        byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, length + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
        SM2 sm2Instance = SM2.Instance();
        BigInteger bigInteger = new BigInteger(1, bArr);
        ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArrHexToByte);
        Cipher cipher = new Cipher();
        cipher.Init_dec(bigInteger, eCPointDecodePoint);
        cipher.Decrypt(bArrHexToByte2);
        cipher.Dofinal(bArrHexToByte3);
        return bArrHexToByte2;
    }

    public String encrypt(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = new byte[bArr2.length];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        Cipher cipher = new Cipher();
        SM2 sm2Instance = SM2.Instance();
        ECPoint eCPointInit_enc = cipher.Init_enc(sm2Instance, sm2Instance.ecc_curve.decodePoint(bArr));
        cipher.Encrypt(bArr3);
        byte[] bArr4 = new byte[32];
        cipher.Dofinal(bArr4);
        StringBuilder sbA = ko4.a("C1 ");
        sbA.append(Util.byteToHex(eCPointInit_enc.getEncoded()));
        PHlog.d(sbA.toString());
        StringBuilder sbA2 = ko4.a("C2 ");
        sbA2.append(Util.byteToHex(bArr3));
        PHlog.d(sbA2.toString());
        StringBuilder sbA3 = ko4.a("C3 ");
        sbA3.append(Util.byteToHex(bArr4));
        PHlog.d(sbA3.toString());
        return Util.byteToHex(eCPointInit_enc.getEncoded()) + Util.byteToHex(bArr3) + Util.byteToHex(bArr4);
    }

    public int generateKeyPair(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        SM2 sm2Instance = SM2.Instance();
        AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair_PartOne = sm2Instance.ecc_key_pair_generator.generateKeyPair_PartOne();
        ECPrivateKeyParameters eCPrivateKeyParameters = (ECPrivateKeyParameters) asymmetricCipherKeyPairGenerateKeyPair_PartOne.getPrivate();
        AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair_PartTwo = sm2Instance.ecc_key_pair_generator.generateKeyPair_PartTwo((ECPublicKeyParameters) asymmetricCipherKeyPairGenerateKeyPair_PartOne.getPublic());
        ECPrivateKeyParameters eCPrivateKeyParameters2 = (ECPrivateKeyParameters) asymmetricCipherKeyPairGenerateKeyPair_PartTwo.getPrivate();
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) asymmetricCipherKeyPairGenerateKeyPair_PartTwo.getPublic();
        BigInteger d = eCPrivateKeyParameters.getD();
        BigInteger d2 = eCPrivateKeyParameters2.getD();
        ECPoint q = eCPublicKeyParameters.getQ();
        pki_data.setValue(q.getEncoded());
        pki_data.setSize(q.getEncoded().length);
        pki_data2.setValue(BigIntegers.asUnsignedByteArray(32, d));
        pki_data2.setSize(pki_data2.getValue().length);
        pki_data3.setValue(BigIntegers.asUnsignedByteArray(32, d2));
        pki_data3.setSize(pki_data3.getValue().length);
        return 0;
    }

    public void init(KeyGenerationParameters keyGenerationParameters) {
        ECKeyGenerationParameters eCKeyGenerationParameters = (ECKeyGenerationParameters) keyGenerationParameters;
        this.random = eCKeyGenerationParameters.getRandom();
        this.params = eCKeyGenerationParameters.getDomainParameters();
        if (this.random == null) {
            this.random = new SecureRandom();
        }
    }
}
