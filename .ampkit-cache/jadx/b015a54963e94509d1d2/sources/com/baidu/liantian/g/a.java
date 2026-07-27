package com.baidu.liantian.g;

import com.litepal_n.crud.LitePalSupport;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            byte[] bArr3 = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr3[i] = 0;
            }
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            byte[] bArrB = q.b(bArr2);
            byte[] bArr4 = new byte[bArrDoFinal.length + bArrB.length];
            System.arraycopy(bArrDoFinal, 0, bArr4, 0, bArrDoFinal.length);
            System.arraycopy(bArrB, 0, bArr4, bArrDoFinal.length, bArrB.length);
            return bArr4;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            byte[] bArr3 = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr3[i] = 0;
            }
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr2);
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    public static byte[] a(String str, String str2, byte[] bArr) throws Exception {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, boolean z) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, LitePalSupport.AES);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            byte[] bArr3 = new byte[16];
            for (int i = 0; i < 16; i++) {
                bArr3[i] = 0;
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            if (z) {
                byte[] bArr4 = new byte[bArr2.length - 16];
                System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length - 16);
                bArr2 = bArr4;
            }
            return cipher.doFinal(bArr2);
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    public static int a(File file, File file2, byte[] bArr) {
        FileOutputStream fileOutputStream;
        byte[] bArr2;
        if (file == null || !file.exists()) {
            return -1;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable unused) {
                fileOutputStream = null;
            }
            try {
                byte[] bArr3 = new byte[8192];
                while (true) {
                    int i = fileInputStream2.read(bArr3);
                    if (i != -1) {
                        com.baidu.liantian.b.a();
                        if (i < 8192) {
                            bArr2 = new byte[i];
                            System.arraycopy(bArr3, 0, bArr2, 0, i);
                        } else {
                            bArr2 = bArr3;
                        }
                        byte[] bArrA = a(bArr, bArr2, false);
                        int length = bArrA.length;
                        com.baidu.liantian.b.a();
                        fileOutputStream.write(bArrA);
                    } else {
                        try {
                            break;
                        } catch (Throwable unused2) {
                        }
                    }
                }
                fileInputStream2.close();
                try {
                    fileOutputStream.close();
                } catch (Throwable unused3) {
                }
                return 0;
            } catch (Throwable unused4) {
                fileInputStream = fileInputStream2;
                try {
                    e.a();
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused5) {
                        }
                    }
                    if (fileOutputStream == null) {
                        return -1;
                    }
                    try {
                        fileOutputStream.close();
                        return -1;
                    } catch (Throwable unused6) {
                        return -1;
                    }
                } finally {
                }
            }
        } catch (Throwable unused7) {
            fileOutputStream = null;
        }
    }
}
