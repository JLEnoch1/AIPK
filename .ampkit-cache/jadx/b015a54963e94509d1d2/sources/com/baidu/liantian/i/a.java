package com.baidu.liantian.i;

import com.litepal_n.crud.LitePalSupport;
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
            byte[] bArrA = b.a(bArr2);
            byte[] bArr4 = new byte[bArrDoFinal.length + bArrA.length];
            System.arraycopy(bArrDoFinal, 0, bArr4, 0, bArrDoFinal.length);
            System.arraycopy(bArrA, 0, bArr4, bArrDoFinal.length, bArrA.length);
            return bArr4;
        } catch (Throwable unused) {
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
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            byte[] bArr4 = new byte[bArr2.length - 16];
            System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length - 16);
            return cipher.doFinal(bArr4);
        } catch (Throwable unused) {
            return null;
        }
    }
}
