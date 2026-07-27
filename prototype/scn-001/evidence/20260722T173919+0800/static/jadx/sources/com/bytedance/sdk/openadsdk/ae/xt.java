package com.bytedance.sdk.openadsdk.ae;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static String cw = "OutProcessEncryptUtils";
    static String j = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBALo9WqslO45/EjPWz6YMAu8PBgzV9Ujk3TSQSgebYdNPLJ2u0Y69eSj5DRk7uVplC+WkdEJGznST4OXTRZyKI9ECAwEAAQ==";
    private static volatile xt xt;
    private PublicKey r = null;
    private r up;

    private xt() {
    }

    private PublicKey cw(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(j, 2)));
    }

    public static xt j() {
        if (xt == null) {
            synchronized (xt.class) {
                if (xt == null) {
                    xt = new xt();
                }
            }
        }
        return xt;
    }

    private r r(Context context) {
        r rVar = new r();
        rVar.j = cw.j();
        rVar.xt = cw.j();
        String str = rVar.j + "#" + rVar.xt;
        for (int i = 2; i >= 0; i--) {
            byte[] bArrJ = j(context, str);
            if (bArrJ != null && bArrJ.length > 0) {
                rVar.cw = Base64.encodeToString(bArrJ, 2);
            }
            if (!TextUtils.isEmpty(rVar.cw)) {
                break;
            }
        }
        return rVar;
    }

    private PublicKey xt(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (this.r == null) {
            this.r = cw(context);
        }
        return this.r;
    }

    private byte[] j(PublicKey publicKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        return cipher.doFinal(bArr);
    }

    public r j(Context context) {
        r rVarR;
        r rVar = this.up;
        if (rVar != null) {
            return rVar;
        }
        synchronized (this) {
            rVarR = r(context);
            this.up = rVarR;
        }
        return rVarR;
    }

    private byte[] j(Context context, String str) {
        try {
            return j(xt(context), str.getBytes());
        } catch (Exception unused) {
            return null;
        }
    }
}
