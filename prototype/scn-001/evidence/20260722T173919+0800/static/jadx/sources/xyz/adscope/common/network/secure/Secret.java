package xyz.adscope.common.network.secure;

/* JADX INFO: loaded from: classes6.dex */
public interface Secret {
    String decrypt(String str);

    byte[] decrypt(byte[] bArr);

    String encrypt(String str);

    byte[] encrypt(byte[] bArr);
}
