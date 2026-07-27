package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.crypto.KeyGenerationParameters;
import com.bouncycastle.crypto.params.ECDomainParameters;
import com.bouncycastle.crypto.params.ECKeyGenerationParameters;
import com.bouncycastle.math.ec.ECPoint;
import com.bouncycastle.util.encoders.Hex;
import com.cntrust.securecore.bean.PKI_DATA;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.PHlog;
import defpackage.dx4;
import defpackage.ko4;
import defpackage.ot4;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class SM3Digest {
    private static final int BLOCK_LENGTH = 64;
    private static final int BUFFER_LENGTH = 64;
    private static final int BYTE_LENGTH = 32;
    private byte[] V;
    private byte[] Z;
    private int Zlen;
    private int cntBlock;
    public ECDomainParameters params;
    public SecureRandom random;
    private byte[] xBuf;
    private int xBufOff;

    public SM3Digest() {
        this.xBuf = new byte[64];
        this.V = (byte[]) SM3.iv.clone();
        this.Zlen = 0;
        this.cntBlock = 0;
    }

    private void doHash(byte[] bArr) {
        byte[] bArrCF = SM3.CF(this.V, bArr);
        byte[] bArr2 = this.V;
        System.arraycopy(bArrCF, 0, bArr2, 0, bArr2.length);
        this.cntBlock++;
    }

    private void doUpdate() {
        byte[] bArr = new byte[64];
        System.arraycopy(this.xBuf, 0, bArr, 0, 64);
        doHash(bArr);
        this.xBufOff = 0;
    }

    public static byte[] intToBytes(int i) {
        return new byte[]{(byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public static void main(String[] strArr) {
        byte[] bArr = new byte[32];
        byte[] bArrHexString2Bytes = HextoString.HexString2Bytes("6211700E2B4C0622B01D05C215E01100");
        SM2 sm2Instance = SM2.Instance();
        new SM3Digest();
        sm2Instance.sm3Digest.hashinit("04a9d25df8660beed2e2ad6d198469f79f99be71fefe09b0d763e0a74a2a4d5e22a9aa609d7cb85780bea5771ffa98036640a40eb57ce8c40d2151cc0af5b752fd", "1234567812345678");
        sm2Instance.sm3Digest.update(bArrHexString2Bytes, 0, bArrHexString2Bytes.length);
        sm2Instance.sm3Digest.doFinal(bArr, 0);
        PHlog.d(new String(Hex.encode(bArr)).toUpperCase());
        PKI_DATA pki_data = new PKI_DATA("123456789".getBytes());
        PKI_DATA pki_data2 = new PKI_DATA();
        PKI_DATA pki_data3 = new PKI_DATA("1234567812345678");
        PKI_DATA pki_data4 = new PKI_DATA();
        sm2Instance.sm3Digest.SM32hash(pki_data, pki_data2, pki_data3, pki_data4);
        StringBuilder sbA = ko4.a("hash:");
        sbA.append(HextoString.Bytes2HexString(pki_data4.getValue()));
        PHlog.d(sbA.toString());
    }

    public int SM32hash(PKI_DATA pki_data, PKI_DATA pki_data2, PKI_DATA pki_data3, PKI_DATA pki_data4) {
        byte[] bArr = new byte[32];
        reset();
        hashinit(pki_data2.getValue(), pki_data3.getValueString());
        update(pki_data.getValue(), 0, pki_data.getSize());
        doFinal(bArr, 0);
        pki_data4.setSize(32);
        pki_data4.setValue(bArr);
        return 0;
    }

    public int doFinal(byte[] bArr, int i) {
        byte[] bArrDoFinal = doFinal();
        System.arraycopy(bArrDoFinal, 0, bArr, 0, bArrDoFinal.length);
        return 32;
    }

    public int getDigestSize() {
        return 32;
    }

    public int hashinit(String str, String str2) {
        int length;
        int length2;
        int length3;
        int length4;
        int length5;
        int length6;
        SM2 sm2Instance = SM2.Instance();
        BigInteger bigInteger = this.params.getCurve().getA().toBigInteger();
        BigInteger bigInteger2 = this.params.getCurve().getB().toBigInteger();
        ECPoint g = this.params.getG();
        ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(HextoString.string2bytes(str));
        this.Z = new byte[str2.length() + 2 + bigInteger.toByteArray().length + bigInteger2.toByteArray().length + ot4.a(g).length + dx4.a(g).length + ot4.a(eCPointDecodePoint).length + dx4.a(eCPointDecodePoint).length];
        System.arraycopy(intToBytes(str2.length() * 8), 0, this.Z, 0, 2);
        System.arraycopy(str2.getBytes(), 0, this.Z, 2, str2.getBytes().length);
        int length7 = str2.getBytes().length + 2;
        if (bigInteger.toByteArray()[0] == 0) {
            System.arraycopy(bigInteger.toByteArray(), 1, this.Z, length7, bigInteger.toByteArray().length - 1);
            length = (length7 + bigInteger.toByteArray().length) - 1;
        } else {
            System.arraycopy(bigInteger.toByteArray(), 1, this.Z, length7, bigInteger.toByteArray().length);
            length = length7 + bigInteger.toByteArray().length;
        }
        if (bigInteger2.toByteArray()[0] == 0) {
            System.arraycopy(bigInteger2.toByteArray(), 1, this.Z, length, bigInteger2.toByteArray().length - 1);
            length2 = (length + bigInteger2.toByteArray().length) - 1;
        } else {
            System.arraycopy(bigInteger2.toByteArray(), 0, this.Z, length, bigInteger2.toByteArray().length);
            length2 = length + bigInteger2.toByteArray().length;
        }
        if (ot4.a(g)[0] == 0) {
            System.arraycopy(ot4.a(g), 1, this.Z, length2, ot4.a(g).length - 1);
            length3 = (length2 + g.getX().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(ot4.a(g), 0, this.Z, length2, ot4.a(g).length);
            length3 = length2 + g.getX().toBigInteger().toByteArray().length;
        }
        if (dx4.a(g)[0] == 0) {
            System.arraycopy(dx4.a(g), 1, this.Z, length3, dx4.a(g).length - 1);
            length4 = (length3 + g.getY().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(dx4.a(g), 0, this.Z, length3, dx4.a(g).length);
            length4 = length3 + g.getY().toBigInteger().toByteArray().length;
        }
        if (ot4.a(eCPointDecodePoint)[0] == 0) {
            System.arraycopy(ot4.a(eCPointDecodePoint), 1, this.Z, length4, ot4.a(eCPointDecodePoint).length - 1);
            length5 = (length4 + eCPointDecodePoint.getX().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(ot4.a(eCPointDecodePoint), 0, this.Z, length4, ot4.a(eCPointDecodePoint).length);
            length5 = length4 + eCPointDecodePoint.getX().toBigInteger().toByteArray().length;
        }
        if (dx4.a(eCPointDecodePoint)[0] == 0) {
            System.arraycopy(dx4.a(eCPointDecodePoint), 1, this.Z, length5, dx4.a(eCPointDecodePoint).length - 1);
            length6 = (length5 + eCPointDecodePoint.getY().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(dx4.a(eCPointDecodePoint), 0, this.Z, length5, dx4.a(eCPointDecodePoint).length);
            length6 = length5 + eCPointDecodePoint.getY().toBigInteger().toByteArray().length;
        }
        this.Zlen = length6;
        update(this.Z, 0, length6);
        byte[] bArr = new byte[32];
        doFinal(bArr, 0);
        reset();
        update(bArr, 0, 32);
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

    public void reset() {
        this.xBufOff = 0;
        this.cntBlock = 0;
        this.V = (byte[]) SM3.iv.clone();
        this.Zlen = 0;
    }

    public void update(byte[] bArr, int i, int i2) {
        int i3 = this.xBufOff;
        int i4 = 64 - i3;
        if (i4 < i2) {
            System.arraycopy(bArr, i, this.xBuf, i3, i4);
            i2 -= i4;
            i += i4;
            doUpdate();
            while (i2 > 64) {
                System.arraycopy(bArr, i, this.xBuf, 0, 64);
                i2 -= 64;
                i += 64;
                doUpdate();
            }
        }
        System.arraycopy(bArr, i, this.xBuf, this.xBufOff, i2);
        this.xBufOff += i2;
    }

    private byte[] doFinal() {
        byte[] bArr = new byte[64];
        int i = this.xBufOff;
        byte[] bArr2 = new byte[i];
        System.arraycopy(this.xBuf, 0, bArr2, 0, i);
        byte[] bArrPadding = SM3.padding(bArr2, this.cntBlock);
        for (int i2 = 0; i2 < bArrPadding.length; i2 += 64) {
            System.arraycopy(bArrPadding, i2, bArr, 0, 64);
            doHash(bArr);
        }
        return this.V;
    }

    public SM3Digest(SM3Digest sM3Digest) {
        this.xBuf = new byte[64];
        this.V = (byte[]) SM3.iv.clone();
        this.Zlen = 0;
        this.cntBlock = 0;
        byte[] bArr = sM3Digest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = sM3Digest.xBufOff;
        byte[] bArr2 = sM3Digest.V;
        System.arraycopy(bArr2, 0, this.V, 0, bArr2.length);
    }

    public void update(byte b2) {
        update(new byte[]{b2}, 0, 1);
    }

    public int hashinit(byte[] bArr, String str) {
        int length;
        int length2;
        int length3;
        int length4;
        int length5;
        int length6;
        SM2 sm2Instance = SM2.Instance();
        BigInteger bigInteger = this.params.getCurve().getA().toBigInteger();
        BigInteger bigInteger2 = this.params.getCurve().getB().toBigInteger();
        ECPoint g = this.params.getG();
        if (bArr == null) {
            return 0;
        }
        ECPoint eCPointDecodePoint = sm2Instance.ecc_curve.decodePoint(bArr);
        this.Z = new byte[str.length() + 2 + bigInteger.toByteArray().length + bigInteger2.toByteArray().length + ot4.a(g).length + dx4.a(g).length + ot4.a(eCPointDecodePoint).length + dx4.a(eCPointDecodePoint).length];
        System.arraycopy(intToBytes(str.length() * 8), 0, this.Z, 0, 2);
        System.arraycopy(str.getBytes(), 0, this.Z, 2, str.getBytes().length);
        int length7 = str.getBytes().length + 2;
        if (bigInteger.toByteArray()[0] == 0) {
            System.arraycopy(bigInteger.toByteArray(), 1, this.Z, length7, bigInteger.toByteArray().length - 1);
            length = (length7 + bigInteger.toByteArray().length) - 1;
        } else {
            System.arraycopy(bigInteger.toByteArray(), 1, this.Z, length7, bigInteger.toByteArray().length);
            length = length7 + bigInteger.toByteArray().length;
        }
        if (bigInteger2.toByteArray()[0] == 0) {
            System.arraycopy(bigInteger2.toByteArray(), 1, this.Z, length, bigInteger2.toByteArray().length - 1);
            length2 = (length + bigInteger2.toByteArray().length) - 1;
        } else {
            System.arraycopy(bigInteger2.toByteArray(), 0, this.Z, length, bigInteger2.toByteArray().length);
            length2 = length + bigInteger2.toByteArray().length;
        }
        if (ot4.a(g)[0] == 0) {
            System.arraycopy(ot4.a(g), 1, this.Z, length2, ot4.a(g).length - 1);
            length3 = (length2 + g.getX().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(ot4.a(g), 0, this.Z, length2, ot4.a(g).length);
            length3 = length2 + g.getX().toBigInteger().toByteArray().length;
        }
        if (dx4.a(g)[0] == 0) {
            System.arraycopy(dx4.a(g), 1, this.Z, length3, dx4.a(g).length - 1);
            length4 = (length3 + g.getY().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(dx4.a(g), 0, this.Z, length3, dx4.a(g).length);
            length4 = length3 + g.getY().toBigInteger().toByteArray().length;
        }
        if (ot4.a(eCPointDecodePoint)[0] == 0) {
            System.arraycopy(ot4.a(eCPointDecodePoint), 1, this.Z, length4, ot4.a(eCPointDecodePoint).length - 1);
            length5 = (length4 + eCPointDecodePoint.getX().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(ot4.a(eCPointDecodePoint), 0, this.Z, length4, ot4.a(eCPointDecodePoint).length);
            length5 = length4 + eCPointDecodePoint.getX().toBigInteger().toByteArray().length;
        }
        if (dx4.a(eCPointDecodePoint)[0] == 0) {
            System.arraycopy(dx4.a(eCPointDecodePoint), 1, this.Z, length5, dx4.a(eCPointDecodePoint).length - 1);
            length6 = (length5 + eCPointDecodePoint.getY().toBigInteger().toByteArray().length) - 1;
        } else {
            System.arraycopy(dx4.a(eCPointDecodePoint), 0, this.Z, length5, dx4.a(eCPointDecodePoint).length);
            length6 = length5 + eCPointDecodePoint.getY().toBigInteger().toByteArray().length;
        }
        this.Zlen = length6;
        update(this.Z, 0, length6);
        byte[] bArr2 = new byte[32];
        doFinal(bArr2, 0);
        reset();
        update(bArr2, 0, 32);
        return 0;
    }
}
