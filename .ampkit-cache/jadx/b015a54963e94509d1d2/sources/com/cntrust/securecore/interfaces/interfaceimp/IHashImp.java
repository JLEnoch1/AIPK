package com.cntrust.securecore.interfaces.interfaceimp;

import com.cntrust.securecore.bean.ECCPublicKeyBlob;
import com.cntrust.securecore.bean.ResultCode;
import com.cntrust.securecore.interfaces.IHash;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM3Digest;
import com.cntrust.securecore.utils.HextoString;
import defpackage.ko4;

/* JADX INFO: loaded from: classes3.dex */
public class IHashImp implements IHash {
    public String TAG;
    public SM2 sm2;
    public SM3Digest sm3Digest;

    public IHashImp(ECCPublicKeyBlob eCCPublicKeyBlob, byte[] bArr) {
        String string;
        SM2 sm2Instance = SM2.Instance();
        this.sm2 = sm2Instance;
        this.sm3Digest = sm2Instance.sm3Digest;
        this.TAG = "IHashImp";
        if (eCCPublicKeyBlob.toString().startsWith("04")) {
            string = eCCPublicKeyBlob.toString();
        } else {
            StringBuilder sbA = ko4.a("04");
            sbA.append(eCCPublicKeyBlob.toString());
            string = sbA.toString();
        }
        if (bArr == null) {
            this.sm3Digest.hashinit(string, "1234567812345678");
        } else {
            this.sm3Digest.hashinit(string, HextoString.bytes2string(bArr));
        }
    }

    @Override // com.cntrust.securecore.interfaces.IHash
    public ResultCode SKF_CloseHandle() {
        this.sm3Digest = null;
        return ResultCode.SAR_OK;
    }

    @Override // com.cntrust.securecore.interfaces.IHash
    public byte[] SKF_Digest(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.sm3Digest.update(bArr, 0, bArr.length);
        this.sm3Digest.doFinal(bArr2, 0);
        return bArr2;
    }

    @Override // com.cntrust.securecore.interfaces.IHash
    public byte[] SKF_DigestFinal() {
        byte[] bArr = new byte[32];
        this.sm3Digest.doFinal(bArr, 0);
        return bArr;
    }

    @Override // com.cntrust.securecore.interfaces.IHash
    public ResultCode SKF_DigestUpdate(byte[] bArr) {
        this.sm3Digest.update(bArr, 0, bArr.length);
        return ResultCode.SAR_OK;
    }
}
