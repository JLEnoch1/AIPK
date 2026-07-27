package xyz.adscope.amps.adapter.gdt.util;

import android.os.Build;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes6.dex */
public class RSAEncryptUtil {
    private static final String transformationCode = "RSA/ECB/PKCS1Padding";

    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                PublicKey publicKey = getPublicKey(str2);
                Cipher cipher = Cipher.getInstance(transformationCode);
                cipher.init(1, publicKey);
                byte[] bArrDoFinal = cipher.doFinal(str.getBytes(StandardCharsets.UTF_8));
                return URLEncoder.encode(Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 0), "UTF-8");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return str;
    }

    public static PublicKey getPublicKey(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(Build.VERSION.SDK_INT >= 26 ? new X509EncodedKeySpec(Base64.getMimeDecoder().decode(str.getBytes(StandardCharsets.UTF_8))) : new X509EncodedKeySpec(android.util.Base64.decode(str, 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
            return null;
        }
    }
}
