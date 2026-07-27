package io.jsonwebtoken;

/* JADX INFO: loaded from: classes.dex */
public interface CompressionCodec {
    byte[] compress(byte[] bArr);

    byte[] decompress(byte[] bArr);

    String getAlgorithmName();
}
