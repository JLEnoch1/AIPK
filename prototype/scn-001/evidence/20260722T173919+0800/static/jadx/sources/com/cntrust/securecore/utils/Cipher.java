package com.cntrust.securecore.utils;

import com.bouncycastle.crypto.AsymmetricCipherKeyPair;
import com.bouncycastle.crypto.params.ECPrivateKeyParameters;
import com.bouncycastle.crypto.params.ECPublicKeyParameters;
import com.bouncycastle.math.ec.ECPoint;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM2;
import com.cntrust.securecore.interfaces.OriginInterfaces.SM3Digest;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class Cipher {
    private int ct = 1;
    private byte[] key = new byte[32];
    private byte keyOff = 0;
    private ECPoint p2;
    private SM3Digest sm3c3;
    private SM3Digest sm3keybase;

    private void NextKey() {
        SM3Digest sM3Digest = new SM3Digest(this.sm3keybase);
        sM3Digest.update((byte) ((this.ct >> 24) & 255));
        sM3Digest.update((byte) ((this.ct >> 16) & 255));
        sM3Digest.update((byte) ((this.ct >> 8) & 255));
        sM3Digest.update((byte) (this.ct & 255));
        sM3Digest.doFinal(this.key, 0);
        this.keyOff = (byte) 0;
        this.ct++;
    }

    private void Reset() {
        this.sm3keybase = new SM3Digest();
        this.sm3c3 = new SM3Digest();
        byte[] bArrByteConvert32Bytes = Util.byteConvert32Bytes(this.p2.getX().toBigInteger());
        this.sm3keybase.update(bArrByteConvert32Bytes, 0, bArrByteConvert32Bytes.length);
        this.sm3c3.update(bArrByteConvert32Bytes, 0, bArrByteConvert32Bytes.length);
        byte[] bArrByteConvert32Bytes2 = Util.byteConvert32Bytes(this.p2.getY().toBigInteger());
        this.sm3keybase.update(bArrByteConvert32Bytes2, 0, bArrByteConvert32Bytes2.length);
        this.ct = 1;
        NextKey();
    }

    public void Decrypt(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (this.keyOff == this.key.length) {
                NextKey();
            }
            byte b2 = bArr[i];
            byte[] bArr2 = this.key;
            byte b3 = this.keyOff;
            this.keyOff = (byte) (b3 + 1);
            bArr[i] = (byte) (b2 ^ bArr2[b3]);
        }
        this.sm3c3.update(bArr, 0, bArr.length);
    }

    public void Dofinal(byte[] bArr) {
        byte[] bArrByteConvert32Bytes = Util.byteConvert32Bytes(this.p2.getY().toBigInteger());
        this.sm3c3.update(bArrByteConvert32Bytes, 0, bArrByteConvert32Bytes.length);
        this.sm3c3.doFinal(bArr, 0);
        Reset();
    }

    public void Encrypt(byte[] bArr) {
        this.sm3c3.update(bArr, 0, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            if (this.keyOff == this.key.length) {
                NextKey();
            }
            byte b2 = bArr[i];
            byte[] bArr2 = this.key;
            byte b3 = this.keyOff;
            this.keyOff = (byte) (b3 + 1);
            bArr[i] = (byte) (b2 ^ bArr2[b3]);
        }
    }

    public void Init_dec(ECPoint eCPoint) {
        this.p2 = eCPoint;
        Reset();
    }

    public ECPoint Init_enc(SM2 sm2, ECPoint eCPoint) {
        AsymmetricCipherKeyPair asymmetricCipherKeyPairGenerateKeyPair = sm2.ecc_key_pair_generator.generateKeyPair();
        ECPrivateKeyParameters eCPrivateKeyParameters = (ECPrivateKeyParameters) asymmetricCipherKeyPairGenerateKeyPair.getPrivate();
        ECPublicKeyParameters eCPublicKeyParameters = (ECPublicKeyParameters) asymmetricCipherKeyPairGenerateKeyPair.getPublic();
        BigInteger d = eCPrivateKeyParameters.getD();
        ECPoint q = eCPublicKeyParameters.getQ();
        this.p2 = eCPoint.multiply(d);
        Reset();
        return q;
    }

    public void Init_dec(BigInteger bigInteger, ECPoint eCPoint) {
        this.p2 = eCPoint.multiply(bigInteger);
        Reset();
    }
}
