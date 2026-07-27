package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.bouncycastle.util.a;
import com.cntrust.securecore.utils.HextoString;
import com.cntrust.securecore.utils.PHlog;
import com.cntrust.securecore.utils.Util;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class SM4Utils {
    private static final String TAG = "MainActivity";
    private boolean hexString;
    private String iv;
    private String secretKey;

    public SM4Utils(String str, boolean z, String str2) {
        this.secretKey = str;
        this.hexString = z;
        this.iv = str2;
    }

    public static void main(String[] strArr) {
        SM4Utils sM4Utils = new SM4Utils("JeF8U9wHFOMfs2Y8", false, "");
        sM4Utils.secretKey = "JeF8U9wHFOMfs2Y8";
        sM4Utils.hexString = false;
        PHlog.d("ECB模式");
        String strEncryptData_ECB = sM4Utils.encryptData_ECB("ererfeiisgod");
        PHlog.d(a.a("密文: ", strEncryptData_ECB));
        PHlog.d("");
        String strDecryptData_ECB = sM4Utils.decryptData_ECB(strEncryptData_ECB);
        PHlog.d(a.a("明文: ", strDecryptData_ECB));
        PHlog.d("");
        PHlog.d("CBC模式");
        sM4Utils.iv = "UISwD9fW6cFh9SNS";
        String strEncryptData_CBC = sM4Utils.encryptData_CBC(strDecryptData_ECB);
        PHlog.d(a.a("密文: ", strEncryptData_CBC));
        PHlog.d("");
        PHlog.d(a.a("明文: ", sM4Utils.decryptData_CBC(strEncryptData_CBC)));
    }

    public String decryptData_CBC(String str) {
        byte[] bytes;
        byte[] bytes2;
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = false;
            sM4_Context.mode = 0;
            if (this.hexString) {
                bytes = Util.hexStringToBytes(this.secretKey);
                bytes2 = Util.hexStringToBytes(this.iv);
            } else {
                bytes = this.secretKey.getBytes();
                bytes2 = this.iv.getBytes();
            }
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_dec(sM4_Context, bytes);
            return HextoString.bytes2string(sm4.sm4_crypt_cbc(sM4_Context, bytes2, HextoString.string2bytes(str)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String decryptData_ECB(String str) {
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = false;
            sM4_Context.mode = 0;
            byte[] bArrHexStringToBytes = this.hexString ? Util.hexStringToBytes(this.secretKey) : this.secretKey.getBytes();
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_dec(sM4_Context, bArrHexStringToBytes);
            return HextoString.bytes2string(sm4.sm4_crypt_ecb(sM4_Context, HextoString.string2bytes(str)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encryptData_CBC(String str) {
        byte[] bytes;
        byte[] bytes2;
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = false;
            sM4_Context.mode = 1;
            if (this.hexString) {
                bytes = Util.hexStringToBytes(this.secretKey);
                bytes2 = Util.hexStringToBytes(this.iv);
            } else {
                bytes = this.secretKey.getBytes();
                bytes2 = this.iv.getBytes();
            }
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_enc(sM4_Context, bytes);
            String strBytes2string = HextoString.bytes2string(sm4.sm4_crypt_cbc(sM4_Context, bytes2, HextoString.string2bytes(str)));
            return (strBytes2string == null || strBytes2string.trim().length() <= 0) ? strBytes2string : Pattern.compile("\\s*|\t|\r|\n").matcher(strBytes2string).replaceAll("");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encryptData_ECB(String str) {
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = false;
            sM4_Context.mode = 1;
            byte[] bArrHexStringToBytes = this.hexString ? Util.hexStringToBytes(this.secretKey) : this.secretKey.getBytes();
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_enc(sM4_Context, bArrHexStringToBytes);
            String strBytes2string = HextoString.bytes2string(sm4.sm4_crypt_ecb(sM4_Context, HextoString.string2bytes(str)));
            return (strBytes2string == null || strBytes2string.trim().length() <= 0) ? strBytes2string : Pattern.compile("\\s*|\t|\r|\n").matcher(strBytes2string).replaceAll("");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String decryptData_CBC(String str, boolean z) {
        byte[] bytes;
        byte[] bytes2;
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = z;
            sM4_Context.mode = 0;
            if (this.hexString) {
                bytes = Util.hexStringToBytes(this.secretKey);
                bytes2 = Util.hexStringToBytes(this.iv);
            } else {
                bytes = this.secretKey.getBytes();
                bytes2 = this.iv.getBytes();
            }
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_dec(sM4_Context, bytes);
            return HextoString.bytes2string(sm4.sm4_crypt_cbc(sM4_Context, bytes2, HextoString.string2bytes(str)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encryptData_CBC(String str, boolean z) {
        byte[] bytes;
        byte[] bytes2;
        try {
            SM4_Context sM4_Context = new SM4_Context();
            sM4_Context.isPadding = z;
            sM4_Context.mode = 1;
            if (this.hexString) {
                bytes = Util.hexStringToBytes(this.secretKey);
                bytes2 = Util.hexStringToBytes(this.iv);
            } else {
                bytes = this.secretKey.getBytes();
                bytes2 = this.iv.getBytes();
            }
            SM4 sm4 = new SM4();
            sm4.sm4_setkey_enc(sM4_Context, bytes);
            String strBytes2string = HextoString.bytes2string(sm4.sm4_crypt_cbc(sM4_Context, bytes2, HextoString.string2bytes(str)));
            return (strBytes2string == null || strBytes2string.trim().length() <= 0) ? strBytes2string : Pattern.compile("\\s*|\t|\r|\n").matcher(strBytes2string).replaceAll("");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
