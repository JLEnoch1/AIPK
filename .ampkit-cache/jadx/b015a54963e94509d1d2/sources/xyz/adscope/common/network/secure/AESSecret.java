package xyz.adscope.common.network.secure;

import com.litepal_n.crud.LitePalSupport;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class AESSecret implements Secret {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Cipher f28156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cipher f28157b;

    public AESSecret(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Key keyA = a(str.getBytes());
        Cipher cipher = Cipher.getInstance(LitePalSupport.AES);
        this.f28156a = cipher;
        cipher.init(1, keyA);
        Cipher cipher2 = Cipher.getInstance(LitePalSupport.AES);
        this.f28157b = cipher2;
        cipher2.init(2, keyA);
    }

    private Key a(byte[] bArr) {
        byte[] bArr2 = new byte[8];
        for (int i = 0; i < bArr.length && i < 8; i++) {
            bArr2[i] = bArr[i];
        }
        return new SecretKeySpec(bArr2, LitePalSupport.AES);
    }

    @Override // xyz.adscope.common.network.secure.Secret
    public String decrypt(String str) {
        return new String(decrypt(Encryption.hexToByteArray(str)));
    }

    @Override // xyz.adscope.common.network.secure.Secret
    public String encrypt(String str) {
        return Encryption.byteArrayToHex(encrypt(str.getBytes()));
    }

    @Override // xyz.adscope.common.network.secure.Secret
    public byte[] decrypt(byte[] bArr) {
        return this.f28157b.doFinal(bArr);
    }

    @Override // xyz.adscope.common.network.secure.Secret
    public byte[] encrypt(byte[] bArr) {
        return this.f28156a.doFinal(bArr);
    }
}
