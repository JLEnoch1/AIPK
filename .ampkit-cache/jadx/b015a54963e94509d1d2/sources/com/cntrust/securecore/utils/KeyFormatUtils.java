package com.cntrust.securecore.utils;

import androidx.constraintlayout.widget.Constraints;
import com.bouncycastle.util.a;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cntrust.securecore.bean.Algorithm;
import com.cntrust.securecore.bean.ECCCipherBlob;
import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.ECCSignatureBlob;
import com.cntrust.securecore.bean.EnvelopedKeyBlob;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.ILocalContainer;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SignJni;
import com.cntrust.securecore.interfaces.interfaceimp.ILocalContainerimp;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import defpackage.ko4;
import defpackage.uo4;
import java.io.IOException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class KeyFormatUtils {
    public String pin = "12345678";
    private final int PubKeyStrLength = 130;
    private final int PubKeyByteLength = 65;
    private final int PubKeyHashIDStrLength = 32;
    private final int PubKeyHashIDByteLength = 16;
    private final int PriKeyStrLength = 64;
    private final int PriKeyByteLength = 32;

    public ResultCode SKF_ECCVerify(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCSignatureBlob eCCSignatureBlob) {
        String string = eCCPublicKeyBlob.toString();
        String strBytes2string = HextoString.bytes2string(eCCSignatureBlob.getSigndata().getValue());
        if (!string.startsWith("04")) {
            string = a.a("04", string);
        }
        if (eCCPublicKeyBlob.toString() == null || eCCPublicKeyBlob.toString().length() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (eCCSignatureBlob.getSigndata().getSize() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (string.length() > 130 || string.length() < 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (bArr.length != 32) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (strBytes2string.length() != 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (string.length() == 128) {
            string = a.a("04", string);
        }
        StringBuilder sbA = ko4.a("SKF_ECCVerify: 哈希值：");
        sbA.append(HextoString.bytes2string(bArr));
        PHlog.d(Constraints.TAG, sbA.toString());
        try {
            int iVerifySignData = SM2.Instance().sm2Sign.verifySignData(new PKI_DATA(bArr), new PKI_DATA(HextoString.string2bytes(string)), eCCSignatureBlob.getSigndata());
            PHlog.d(Constraints.TAG, "SKF_ECCVerify: 验签结果：" + iVerifySignData);
            return iVerifySignData == 0 ? ResultCode.SAR_OK : ResultCode.SAR_FAIL;
        } catch (IOException unused) {
            return ResultCode.SAR_SM2_COMPUTEERR;
        }
    }

    public ResultCode SKF_ExtECCEncrypt(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr, ECCCipherBlob eCCCipherBlob) {
        String string = eCCPublicKeyBlob.toString();
        if (eCCPublicKeyBlob.toString() == null || eCCPublicKeyBlob.toString().length() == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (bArr == null || bArr.length == 0) {
            return ResultCode.SAR_OBJERR;
        }
        if (eCCCipherBlob == null) {
            return ResultCode.SAR_OBJERR;
        }
        if (string.length() > 130 || string.length() < 128) {
            return ResultCode.SAR_INVALIDPARAMERR;
        }
        if (string.length() == 128) {
            string = a.a("04", string);
        }
        SM2.Instance();
        byte[] bArrString2bytes = HextoString.string2bytes(string);
        try {
            SignJni signJni = new SignJni();
            PKI_DATA pki_data = new PKI_DATA(bArr);
            PKI_DATA pki_data2 = new PKI_DATA();
            signJni.SDF_ExternalEncrypt_ECC(0L, Algorithm.SGD_SM2_ID, new PKI_DATA(bArrString2bytes), pki_data, pki_data2);
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: 加密密文数据：" + HextoString.bytes2string(pki_data2.getValue()));
            byte[] bArr2 = new byte[32];
            byte[] bArr3 = new byte[32];
            byte[] bArr4 = new byte[32];
            byte[] bArr5 = new byte[pki_data2.getSize() - 97];
            System.arraycopy(pki_data2.getValue(), 1, bArr2, 0, 32);
            System.arraycopy(pki_data2.getValue(), 33, bArr3, 0, 32);
            System.arraycopy(pki_data2.getValue(), 65, bArr5, 0, pki_data2.getSize() - 97);
            System.arraycopy(pki_data2.getValue(), (pki_data2.getSize() - 97) + 65, bArr4, 0, 32);
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: XBytes：" + HextoString.bytes2string(bArr2));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: YBytes：" + HextoString.bytes2string(bArr3));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: HashBytes：" + HextoString.bytes2string(bArr4));
            PHlog.d(Constraints.TAG, "SKF_ExtECCEncrypt: CipherBytes：" + HextoString.bytes2string(bArr5));
            eCCCipherBlob.setXCoordinate(bArr2);
            eCCCipherBlob.setYCoordinate(bArr3);
            eCCCipherBlob.setHash(bArr4);
            eCCCipherBlob.setCipher(bArr5);
            return ResultCode.SAR_OK;
        } catch (Throwable th) {
            th.printStackTrace();
            return ResultCode.SAR_ENCRYPTERR;
        }
    }

    public byte[] changeFormat4EncValue(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[32];
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArr, 32, bArr2, 0, 32);
        System.arraycopy(bArr, 96, bArr3, 0, 32);
        System.arraycopy(bArr, 128, bArr4, 0, 32);
        System.arraycopy(bArr, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, bArr5, 0, 16);
        String str = "04" + HextoString.bytes2string(bArr2) + HextoString.bytes2string(bArr3) + HextoString.bytes2string(bArr5) + HextoString.bytes2string(bArr4);
        StringBuilder sbA = ko4.a("changeFormat4EncValue: c2:");
        sbA.append(HextoString.bytes2string(bArr5));
        PHlog.d(Constraints.TAG, sbA.toString());
        StringBuilder sbA2 = ko4.a("changeFormat4EncValue: c3:");
        sbA2.append(HextoString.bytes2string(bArr4));
        PHlog.d(Constraints.TAG, sbA2.toString());
        PHlog.d(Constraints.TAG, a.a("changeFormat4EncValue: 待签名私钥解密的加密值：", str));
        return HextoString.string2bytes(str);
    }

    public PKI_DATA changePriKeyNationalFormattoPHFormat(PKI_DATA pki_data) {
        Pattern patternCompile = Pattern.compile("^[89abcdefABCDEF].+");
        String strSubstring = HextoString.bytes2string(pki_data.getValue()).substring(8).substring(64);
        if (patternCompile.matcher(strSubstring).matches()) {
            strSubstring = a.a(RobotMsgType.WELCOME, strSubstring);
        }
        return new PKI_DATA(HextoString.string2bytes(strSubstring));
    }

    public PKI_DATA changePriKeyPHFormattoNatinalFormat(PKI_DATA pki_data) {
        PKI_DATA pki_data2;
        String strBytes2string = HextoString.bytes2string(pki_data.getValue());
        if (strBytes2string.startsWith(RobotMsgType.WELCOME) && strBytes2string.length() == 66) {
            StringBuilder sbA = uo4.a("00010000", "0000000000000000000000000000000000000000000000000000000000000000");
            sbA.append(strBytes2string.substring(2));
            pki_data2 = new PKI_DATA(HextoString.string2bytes(sbA.toString()));
        } else {
            pki_data2 = null;
        }
        return strBytes2string.length() == 64 ? new PKI_DATA(HextoString.string2bytes(com.bouncycastle.math.a.a("00010000", "0000000000000000000000000000000000000000000000000000000000000000", strBytes2string))) : pki_data2;
    }

    public PKI_DATA changePubKeyNationalFormattoPHFormat(PKI_DATA pki_data) {
        String strSubstring = HextoString.bytes2string(pki_data.getValue()).substring(8);
        return new PKI_DATA(HextoString.string2bytes(com.bouncycastle.math.a.a("04", strSubstring.substring(64, 128), strSubstring.substring(192))));
    }

    public PKI_DATA changePubKeyPHFormattoNatinalFormat(PKI_DATA pki_data) {
        String strSubstring = HextoString.bytes2string(pki_data.getValue()).substring(2);
        if (strSubstring.length() != 128) {
            return null;
        }
        return new PKI_DATA(HextoString.string2bytes("000100000000000000000000000000000000000000000000000000000000000000000000" + strSubstring.substring(0, 64) + "0000000000000000000000000000000000000000000000000000000000000000" + strSubstring.substring(64)));
    }

    public String getSignPriKey(ILocalContainer iLocalContainer) {
        byte[] bArrSKF_ReadFile;
        byte[] bArrSKF_ReadFile2 = null;
        try {
            bArrSKF_ReadFile2 = iLocalContainer.SKF_ReadFile(this.pin, "LocalPrivateKey", 0, 1);
            bArrSKF_ReadFile = bArrSKF_ReadFile2[0] == 0 ? iLocalContainer.SKF_ReadFile(this.pin, "LocalPrivateKey", 0, 33) : iLocalContainer.SKF_ReadFile(this.pin, "LocalPrivateKey", 0, 32);
        } catch (SecureCoreException e) {
            e.printStackTrace();
            bArrSKF_ReadFile = bArrSKF_ReadFile2;
        }
        return HextoString.bytes2string(bArrSKF_ReadFile);
    }

    public String getSignPubKey(ILocalContainerimp iLocalContainerimp) throws SecureCoreException {
        try {
            return HextoString.bytes2string(iLocalContainerimp.SKF_ReadFile("12345678", "ServerPubkey", 0, 65));
        } catch (Exception e) {
            e.printStackTrace();
            ResultCode resultCode = ResultCode.SAR_DATAKEYERR;
            throw new SecureCoreException(resultCode.value(), resultCode.toString());
        }
    }

    public String getSignPubKeyID(ILocalContainerimp iLocalContainerimp) {
        byte[] bArrSKF_ReadFile;
        try {
            bArrSKF_ReadFile = iLocalContainerimp.SKF_ReadFile(this.pin, "ServerPubkeyID", 0, 16);
        } catch (SecureCoreException e) {
            e.printStackTrace();
            bArrSKF_ReadFile = null;
        }
        return HextoString.bytes2string(bArrSKF_ReadFile);
    }

    public EnvelopedKeyBlob parseEncObject(String str, EnvelopedKeyBlob envelopedKeyBlob) {
        try {
            byte[] bArrDecodeBuffer = new BASE64Decoder().decodeBuffer(str);
            PHlog.d(Constraints.TAG, "parseEncObject: base64解密：" + HextoString.bytes2string(bArrDecodeBuffer));
            byte[] bArr = new byte[MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT];
            System.arraycopy(bArrDecodeBuffer, 12, bArr, 0, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT);
            PHlog.d(Constraints.TAG, "parseEncObject: 矫正结构体：" + HextoString.bytes2string(bArr));
            byte[] bArr2 = new byte[64];
            System.arraycopy(bArr, 12, bArr2, 0, 64);
            PHlog.d(Constraints.TAG, "parseEncObject: 对称加密后的加密私钥:" + HextoString.bytes2string(bArr2));
            byte[] bArr3 = new byte[MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA];
            System.arraycopy(bArr, 76, bArr3, 0, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
            PHlog.d(Constraints.TAG, "parseEncObject: 加密公钥：" + HextoString.bytes2string(bArr3));
            byte[] bArr4 = new byte[180];
            System.arraycopy(bArr, 208, bArr4, 0, 180);
            PHlog.d(Constraints.TAG, "parseEncObject: 公钥加密后的对称密钥" + HextoString.bytes2string(bArr4));
            ECCCipherBlob eCCCipherBlob = new ECCCipherBlob();
            eCCCipherBlob.setCipher(changeFormat4EncValue(bArr4));
            envelopedKeyBlob.setECCCipherBlob(eCCCipherBlob);
            envelopedKeyBlob.setSymmAlg(Algorithm.SGD_SM4_ECB);
            new ECCPublicKeyBlob();
            envelopedKeyBlob.setPubKey(setXandY(HextoString.bytes2string(changePubKeyNationalFormattoPHFormat(new PKI_DATA(bArr3)).getValue())));
            envelopedKeyBlob.setEncryptedPriKey(bArr2);
            return envelopedKeyBlob;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public ECCPublicKeyBlob setXandY(String str) {
        ECCPublicKeyBlob eCCPublicKeyBlob = new ECCPublicKeyBlob();
        byte[] bArr = new byte[32];
        byte[] bArr2 = new byte[32];
        byte[] bArrString2bytes = HextoString.string2bytes(str);
        System.arraycopy(bArrString2bytes, 1, bArr, 0, 32);
        System.arraycopy(bArrString2bytes, 33, bArr2, 0, 32);
        eCCPublicKeyBlob.setXCoordinate(bArr);
        eCCPublicKeyBlob.setYCoordinate(bArr2);
        return eCCPublicKeyBlob;
    }

    public void writeSignPriKey(String str, ILocalContainer iLocalContainer) {
        byte[] bArrString2bytes = HextoString.string2bytes(str);
        iLocalContainer.SKF_WriteFile("12345678", "LocalPrivateKey", 0, bArrString2bytes, bArrString2bytes.length);
    }

    public void writeSignPubKey(String str, ILocalContainer iLocalContainer, String str2) {
        byte[] bArrString2bytes = HextoString.string2bytes(str);
        iLocalContainer.SKF_WriteFile("12345678", "ServerPubkey", 0, bArrString2bytes, bArrString2bytes.length);
        byte[] bArrString2bytes2 = HextoString.string2bytes(str2);
        iLocalContainer.SKF_WriteFile("12345678", "ServerPubkeyID", 0, bArrString2bytes2, bArrString2bytes2.length);
    }
}
