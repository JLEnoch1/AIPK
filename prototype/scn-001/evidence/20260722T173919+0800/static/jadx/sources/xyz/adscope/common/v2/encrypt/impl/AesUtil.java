package xyz.adscope.common.v2.encrypt.impl;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class AesUtil implements IBaseEncrypt {
    private static final String ALGORITHM_AES = "AES";
    private static final String ALGORITHM_TRANSFORMATION = "AES/CBC/PKCS5PADDING";
    private static final String ALGORITHM_TRANSFORMATION_FCB = "AES/CFB/NoPadding";
    private static final String DEFAULT_CHARSET = "UTF-8";
    private static final String TAG = "AesUtil";
    private final IAESConfig mGenerate;

    public interface IAESConfig {
        String generateAesKey();

        String generateAesVector();
    }

    AesUtil(IAESConfig iAESConfig) {
        this.mGenerate = iAESConfig;
    }

    public static byte[] decryptByte(byte[] bArr, IAESConfig iAESConfig) {
        if (iAESConfig != null) {
            return decryptByte(iAESConfig.generateAesKey(), iAESConfig.generateAesVector(), bArr);
        }
        SDKLog.e(TAG, "configGenerate is null");
        return null;
    }

    public static byte[] encrypt(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance(ALGORITHM_TRANSFORMATION_FCB);
        int blockSize = cipher.getBlockSize();
        byte[] bArr3 = new byte[blockSize];
        new SecureRandom().nextBytes(bArr3);
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        byte[] bArr4 = new byte[bArrDoFinal.length + blockSize];
        System.arraycopy(bArr3, 0, bArr4, 0, blockSize);
        System.arraycopy(bArrDoFinal, 0, bArr4, blockSize, bArrDoFinal.length);
        return bArr4;
    }

    public static byte[] encryptByte(byte[] bArr, IAESConfig iAESConfig) {
        if (iAESConfig != null) {
            return encryptByte(iAESConfig.generateAesKey(), iAESConfig.generateAesVector(), bArr);
        }
        SDKLog.e(TAG, "configGenerate is null");
        return null;
    }

    public static String encryptCFB(String str) {
        try {
            return Base64.encodeToString(encrypt("666f430a0400462dbf62eb4e175186db".getBytes(StandardCharsets.UTF_8), Base64.encode(str.getBytes(StandardCharsets.UTF_8), 10)), 10);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // xyz.adscope.common.v2.encrypt.impl.IBaseEncrypt
    public byte[] decode(byte[] bArr) {
        return decryptByte(bArr, this.mGenerate);
    }

    @Override // xyz.adscope.common.v2.encrypt.impl.IBaseEncrypt
    public byte[] encode(byte[] bArr) {
        return encryptByte(bArr, this.mGenerate);
    }

    private static byte[] decryptByte(String str, String str2, byte[] bArr) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance(ALGORITHM_TRANSFORMATION);
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            SDKLog.stack(e);
            return null;
        }
    }

    private static byte[] encryptByte(String str, String str2, byte[] bArr) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance(ALGORITHM_TRANSFORMATION);
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            SDKLog.stack(e);
            return null;
        }
    }
}
