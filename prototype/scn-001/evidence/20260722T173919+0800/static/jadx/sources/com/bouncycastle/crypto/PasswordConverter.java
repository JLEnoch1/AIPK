package com.bouncycastle.crypto;

/* JADX INFO: loaded from: classes2.dex */
public final class PasswordConverter {
    public static final CharToByteConverter ASCII = new CharToByteConverter() { // from class: com.bouncycastle.crypto.PasswordConverter.1
        @Override // com.bouncycastle.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS5PasswordToBytes(cArr);
        }

        @Override // com.bouncycastle.crypto.CharToByteConverter
        public String getType() {
            return "ASCII";
        }
    };
    public static final CharToByteConverter UTF8 = new CharToByteConverter() { // from class: com.bouncycastle.crypto.PasswordConverter.2
        @Override // com.bouncycastle.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS5PasswordToUTF8Bytes(cArr);
        }

        @Override // com.bouncycastle.crypto.CharToByteConverter
        public String getType() {
            return "UTF8";
        }
    };
    public static final CharToByteConverter PKCS12 = new CharToByteConverter() { // from class: com.bouncycastle.crypto.PasswordConverter.3
        @Override // com.bouncycastle.crypto.CharToByteConverter
        public byte[] convert(char[] cArr) {
            return PBEParametersGenerator.PKCS12PasswordToBytes(cArr);
        }

        @Override // com.bouncycastle.crypto.CharToByteConverter
        public String getType() {
            return "PKCS12";
        }
    };
}
