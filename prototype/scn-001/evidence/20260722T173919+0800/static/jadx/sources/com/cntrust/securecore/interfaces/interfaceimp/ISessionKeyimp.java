package com.cntrust.securecore.interfaces.interfaceimp;

import com.bouncycastle.util.a;
import com.cntrust.securecore.bean.BlockCipherParam;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.exception.SecureCoreException;
import com.cntrust.securecore.interfaces.IMac;
import com.cntrust.securecore.interfaces.ISessionKey;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM4Utils;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.StringUtils;
import defpackage.ko4;

/* JADX INFO: loaded from: classes3.dex */
public class ISessionKeyimp implements ISessionKey {
    private String alg;
    public SM4Utils sm4;
    public String TAG = "ISessionKeyimp";
    private String key = StringUtils.GenerateRandom(32);

    public ISessionKeyimp(String str) {
        this.alg = str;
        StringBuilder sbA = ko4.a("ISessionKeyimp: 随机数为：");
        sbA.append(this.key);
        PHlog.d(this.TAG, sbA.toString());
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public ResultCode SKF_CloseHandle() {
        this.sm4 = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_Decrypt(byte[] bArr) throws SecureCoreException {
        String strDecryptData_ECB;
        if (this.alg.equals("SGD_SM4_CBC")) {
            strDecryptData_ECB = this.sm4.decryptData_CBC(HextoString.bytes2string(bArr));
        } else {
            if (!this.alg.equals("SGD_SM4_ECB")) {
                throw new SecureCoreException(ResultCode.SAR_NOTSUPPORTALG.value());
            }
            strDecryptData_ECB = this.sm4.decryptData_ECB(HextoString.bytes2string(bArr));
        }
        PHlog.d(this.TAG, a.a("SKF_Decrypt: 解密结果：", strDecryptData_ECB));
        return HextoString.string2bytes(strDecryptData_ECB);
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_DecryptFinal() {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public ResultCode SKF_DecryptInit(BlockCipherParam blockCipherParam) {
        byte[] iv = blockCipherParam.getIV();
        if (this.alg.equals("SGD_SM4_CBC")) {
            this.sm4 = new SM4Utils(this.key, true, HextoString.bytes2string(iv));
        } else {
            if (!this.alg.equals("SGD_SM4_ECB")) {
                return ResultCode.SAR_NOTSUPPORTALG;
            }
            this.sm4 = new SM4Utils(this.key, true, "");
        }
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_DecryptUpdate(byte[] bArr) throws SecureCoreException {
        String strDecryptData_ECB;
        if (this.alg.equals("SGD_SM4_CBC")) {
            strDecryptData_ECB = this.sm4.decryptData_CBC(HextoString.bytes2string(bArr));
        } else {
            if (!this.alg.equals("SGD_SM4_ECB")) {
                throw new SecureCoreException(ResultCode.SAR_NOTSUPPORTALG.value());
            }
            strDecryptData_ECB = this.sm4.decryptData_ECB(HextoString.bytes2string(bArr));
        }
        return HextoString.string2bytes(strDecryptData_ECB);
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_Encrypt(byte[] bArr) throws SecureCoreException {
        String strEncryptData_CBC;
        if (this.alg.equals("SGD_SM4_ECB")) {
            strEncryptData_CBC = this.sm4.encryptData_ECB(HextoString.bytes2string(bArr));
        } else {
            if (!this.alg.equals("SGD_SM4_CBC")) {
                throw new SecureCoreException(ResultCode.SAR_NOTSUPPORTALG.value());
            }
            strEncryptData_CBC = this.sm4.encryptData_CBC(HextoString.bytes2string(bArr));
        }
        PHlog.d(this.TAG, a.a("SKF_Encrypt: 加密结果：", strEncryptData_CBC));
        return HextoString.string2bytes(strEncryptData_CBC);
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_EncryptFinal() {
        return new byte[0];
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public ResultCode SKF_EncryptInit(BlockCipherParam blockCipherParam) {
        byte[] iv = blockCipherParam.getIV();
        if (this.alg.equals("SGD_SM4_CBC")) {
            this.sm4 = new SM4Utils(this.key, true, HextoString.bytes2string(iv));
        } else {
            if (!this.alg.equals("SGD_SM4_ECB")) {
                return ResultCode.SAR_NOTSUPPORTALG;
            }
            this.sm4 = new SM4Utils(this.key, true, "");
        }
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public byte[] SKF_EncryptUpdate(byte[] bArr) throws SecureCoreException {
        String strEncryptData_CBC;
        if (this.alg.equals("SGD_SM4_ECB")) {
            strEncryptData_CBC = this.sm4.encryptData_ECB(HextoString.bytes2string(bArr));
        } else {
            if (!this.alg.equals("SGD_SM4_CBC")) {
                throw new SecureCoreException(ResultCode.SAR_NOTSUPPORTALG.value());
            }
            strEncryptData_CBC = this.sm4.encryptData_CBC(HextoString.bytes2string(bArr));
        }
        return HextoString.string2bytes(strEncryptData_CBC);
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public IMac SKF_MacInit(BlockCipherParam blockCipherParam) {
        return null;
    }

    public String getKey() {
        return this.key;
    }

    @Override // com.cntrust.securecore.interfaces.ISessionKey
    public void setSymmeKey(String str) {
        this.key = str;
        StringBuilder sbA = ko4.a("ISessionKeyimp: 为：");
        sbA.append(this.key);
        PHlog.d(this.TAG, sbA.toString());
    }
}
