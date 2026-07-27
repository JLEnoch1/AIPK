package defpackage;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.RequiresApi;
import com.litepal_n.crud.LitePalSupport;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: classes3.dex */
final class d60 implements w50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20031a = 256;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20032b = "AndroidKeyStore";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20033c = "GCM";
    private final String d = "NoPadding";
    private final String e = LitePalSupport.AES;

    private final Cipher e() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = Cipher.getInstance(this.e + '/' + this.f20033c + '/' + this.d);
        pn1.e(cipher, "getInstance(transformation)");
        return cipher;
    }

    @RequiresApi(24)
    private final SecretKey f(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance(this.f20032b);
        keyStore.load(null);
        Key key = keyStore.getKey(str, null);
        if (key != null) {
            return (SecretKey) key;
        }
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 3);
        builder.setBlockModes(this.f20033c);
        builder.setEncryptionPaddings(this.d);
        builder.setKeySize(this.f20031a);
        builder.setUserAuthenticationRequired(true);
        builder.setInvalidatedByBiometricEnrollment(true);
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        pn1.e(keyGenParameterSpecBuild, "paramsBuilder.build()");
        KeyGenerator keyGenerator = KeyGenerator.getInstance(LitePalSupport.AES, this.f20032b);
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        pn1.e(secretKeyGenerateKey, "keyGenerator.generateKey()");
        return secretKeyGenerateKey;
    }

    @Override // defpackage.w50
    @RequiresApi(24)
    public Cipher a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        pn1.f(str, "keyName");
        Cipher cipherE = e();
        cipherE.init(1, f(str));
        return cipherE;
    }

    @Override // defpackage.w50
    public String b(byte[] bArr, Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        pn1.f(bArr, "ciphertext");
        pn1.f(cipher, "cipher");
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        pn1.e(bArrDoFinal, "plaintext");
        Charset charsetForName = Charset.forName("UTF-8");
        pn1.e(charsetForName, "forName(\"UTF-8\")");
        return new String(bArrDoFinal, charsetForName);
    }

    @Override // defpackage.w50
    public yw c(String str, Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        pn1.f(str, "plaintext");
        pn1.f(cipher, "cipher");
        Charset charsetForName = Charset.forName("UTF-8");
        pn1.e(charsetForName, "forName(\"UTF-8\")");
        byte[] bytes = str.getBytes(charsetForName);
        pn1.e(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        pn1.e(bArrDoFinal, "ciphertext");
        byte[] iv = cipher.getIV();
        pn1.e(iv, "cipher.iv");
        return new yw(bArrDoFinal, iv);
    }

    @Override // defpackage.w50
    @RequiresApi(24)
    public Cipher d(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        pn1.f(str, "keyName");
        pn1.f(bArr, "initializationVector");
        Cipher cipherE = e();
        cipherE.init(2, f(str), new GCMParameterSpec(128, bArr));
        return cipherE;
    }
}
