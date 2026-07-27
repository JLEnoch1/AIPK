package io.jsonwebtoken.impl;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface TextCodec {

    @Deprecated
    public static final TextCodec BASE64 = new Base64Codec();

    @Deprecated
    public static final TextCodec BASE64URL = new Base64UrlCodec();

    byte[] decode(String str);

    String decodeToString(String str);

    String encode(String str);

    String encode(byte[] bArr);
}
