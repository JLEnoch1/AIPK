package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.crypto.KeyGenerationParameters;
import com.bouncycastle.crypto.params.ECDomainParameters;
import com.bouncycastle.crypto.params.ECKeyGenerationParameters;
import com.bouncycastle.math.ec.ECMultiplier;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.math.ec.FixedPointCombMultiplier;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.utils.Cipher;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.Util;
import defpackage.ko4;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class SM2Enc {
    public ECDomainParameters params;
    public SecureRandom random;

    public int ECC_decrypt_ph(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data3 == null || pki_data3.getSize() == 0) {
            return 0;
        }
        String strByteToHex = Util.byteToHex(pki_data3.getValue());
        byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
        int size = (pki_data3.getSize() - 97) * 2;
        int i = size + 130;
        byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
        byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
        SM2 sm2Instance = SM2.Instance();
        BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
        BigInteger bigInteger2 = new BigInteger(1, pki_data2.getValue());
        ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArrHexToByte);
        BigInteger n = this.params.getN();
        ECPoint eCPointSubtract = createBasePointMultiplier().multiply(createBasePointMultiplier().multiply(eCPointDecodePoint, bigInteger.modInverse(n)), bigInteger2.modInverse(n)).subtract(eCPointDecodePoint);
        Cipher cipher = new Cipher();
        cipher.Init_dec(eCPointSubtract);
        cipher.Decrypt(bArrHexToByte2);
        System.arraycopy(bArrHexToByte2, 0, new byte[bArrHexToByte2.length], 0, bArrHexToByte2.length);
        byte[] bArr = new byte[32];
        cipher.Dofinal(bArr);
        int i2 = Arrays.equals(bArr, bArrHexToByte3) ? 0 : -1;
        pki_data4.setSize(bArrHexToByte2.length);
        pki_data4.setValue(bArrHexToByte2);
        return i2;
    }

    public int ECC_decrypt_ph_PartOne_1(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data2 != null && pki_data2.getSize() != 0) {
            String strByteToHex = Util.byteToHex(pki_data2.getValue());
            byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
            int size = (pki_data2.getSize() - 97) * 2;
            int i = size + 130;
            Util.hexToByte(strByteToHex.substring(130, i));
            Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
            ECPoint eCPointMultiply = createBasePointMultiplier().multiply(SM2.Instance().ecc_curve.decodePoint(bArrHexToByte), new BigInteger(1, pki_data.getValue()).modInverse(this.params.getN()));
            pki_data3.setValue(eCPointMultiply.getEncoded());
            pki_data3.setSize(eCPointMultiply.getEncoded().length);
        }
        return 0;
    }

    public int ECC_decrypt_ph_PartOne_2(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        if (pki_data != null && pki_data.getSize() != 0) {
            String strByteToHex = Util.byteToHex(pki_data.getValue());
            byte[] bArrHexToByte = Util.hexToByte(strByteToHex.substring(0, 130));
            int size = (pki_data.getSize() - 97) * 2;
            int i = size + 130;
            byte[] bArrHexToByte2 = Util.hexToByte(strByteToHex.substring(130, i));
            byte[] bArrHexToByte3 = Util.hexToByte(strByteToHex.substring(i, size + MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY));
            SM2 sm2Instance = SM2.Instance();
            ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArrHexToByte);
            this.params.getN();
            ECPoint eCPointSubtract = sm2Instance.ecc_curve.decodePoint(pki_data2.getValue()).subtract(eCPointDecodePoint);
            Cipher cipher = new Cipher();
            cipher.Init_dec(eCPointSubtract);
            cipher.Decrypt(bArrHexToByte2);
            System.arraycopy(bArrHexToByte2, 0, new byte[bArrHexToByte2.length], 0, bArrHexToByte2.length);
            byte[] bArr = new byte[32];
            cipher.Dofinal(bArr);
            i = !Arrays.equals(bArr, bArrHexToByte3) ? -1 : 0;
            pki_data3.setSize(bArrHexToByte2.length);
            pki_data3.setValue(bArrHexToByte2);
        }
        return i;
    }

    public int ECC_decrypt_ph_PartTwo(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data2 != null && pki_data2.getSize() != 0) {
            SM2 sm2Instance = SM2.Instance();
            BigInteger bigInteger = new BigInteger(1, pki_data.getValue());
            ECPoint eCPointMultiply = createBasePointMultiplier().multiply(sm2Instance.ecc_curve.decodePoint(pki_data2.getValue()), bigInteger.modInverse(this.params.getN()));
            pki_data3.setValue(eCPointMultiply.getEncoded());
            pki_data3.setSize(eCPointMultiply.getEncoded().length);
        }
        return 0;
    }

    public int ECC_decrypt_ph_byKMC(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data3 == null || pki_data3.getSize() == 0) {
            return 0;
        }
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
        System.arraycopy(bArrHexToByte2, 0, new byte[bArrHexToByte2.length], 0, bArrHexToByte2.length);
        byte[] bArr = new byte[32];
        cipher.Dofinal(bArr);
        int i2 = Arrays.equals(bArr, bArrHexToByte3) ? 0 : -1;
        pki_data4.setSize(bArrHexToByte2.length);
        pki_data4.setValue(bArrHexToByte2);
        return i2;
    }

    public int ECC_decrypt_ph_byKMC_PartOne(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        if (pki_data == null || pki_data.getSize() == 0) {
            return -1;
        }
        if (pki_data2 == null || pki_data2.getSize() == 0) {
            return -2;
        }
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
        System.arraycopy(bArrHexToByte2, 0, new byte[bArrHexToByte2.length], 0, bArrHexToByte2.length);
        byte[] bArr = new byte[32];
        cipher.Dofinal(bArr);
        StringBuilder sbA = ko4.a("C3: ");
        sbA.append(HextoString.bytes2string(bArr));
        PHlog.d(sbA.toString());
        StringBuilder sbA2 = ko4.a("c3: ");
        sbA2.append(HextoString.bytes2string(bArrHexToByte3));
        PHlog.d(sbA2.toString());
        int i2 = !Arrays.equals(bArr, bArrHexToByte3) ? -3 : 0;
        pki_data4.setSize(bArrHexToByte2.length);
        pki_data4.setValue(bArrHexToByte2);
        return i2;
    }

    public int ECC_decrypt_ph_byKMC_PartTwo(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3) {
        if (pki_data == null || pki_data.getSize() == 0 || pki_data2 == null || pki_data2.getSize() == 0) {
            return -1;
        }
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
        StringBuilder sbA = ko4.a("C1== ");
        sbA.append(Util.byteToHex(eCPointInit_enc.getEncoded()));
        PHlog.d(sbA.toString());
        StringBuilder sbA2 = ko4.a("C2 ==");
        sbA2.append(Util.byteToHex(bArr3));
        PHlog.d(sbA2.toString());
        StringBuilder sbA3 = ko4.a("C3 ==");
        sbA3.append(Util.byteToHex(bArr4));
        PHlog.d(sbA3.toString());
        return Util.byteToHex(eCPointInit_enc.getEncoded()) + Util.byteToHex(bArr3) + Util.byteToHex(bArr4);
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
