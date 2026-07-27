package defpackage;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class sn4 {
    private static String a() {
        byte[] bArrC = c(b("com.nearme.mcs"));
        return bArrC != null ? new String(bArrC, Charset.forName("UTF-8")) : "";
    }

    public static byte[] b(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] c(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            byte b2 = bArr[i];
            int i2 = i + 1;
            bArr[i] = bArr[i2];
            bArr[i2] = b2;
        }
        return bArr;
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return ru4.a(str, a());
            } catch (Exception e) {
                dy4.b("desDecrypt-" + e.getMessage());
            }
        }
        return "";
    }
}
