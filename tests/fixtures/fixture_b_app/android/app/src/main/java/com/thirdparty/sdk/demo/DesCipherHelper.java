package com.thirdparty.sdk.demo;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/**
 * 夹具 B 种料（3.3.2 expected=风险）：三方 SDK 包名下的 DES/ECB 弱算法调用。
 *
 * ⚠️ caliber 边界（设计稿 §3，detectors.py _is_crypto_caliber 实证）：
 * 本类只有「算法调用」形态，无 crypto marker 字段名（privatekey/secretkey/
 * aeskey/deskey/rsakey/pkcs）→ 触发 3.3.2 weak_algorithms，不触发 3.3.1。
 * "PKCS5Padding" 是 Cipher.getInstance 的参数字符串，非字段路径。
 */
public class DesCipherHelper {

    private static final String TRANSFORMATION = "DES/ECB/PKCS5Padding";

    public static byte[] encryptData(byte[] data, byte[] keyBytes) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "DES");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(data);
    }
}
