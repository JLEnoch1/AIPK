package com.bytedance.msdk.up;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static volatile tl j;
    private Cipher cw;
    private Key xt;

    private tl() {
        try {
            this.xt = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(com.bytedance.msdk.core.xt.xt().z(), 0)));
            this.cw = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public static tl j() {
        if (j == null) {
            synchronized (tl.class) {
                if (j == null) {
                    j = new tl();
                }
            }
        }
        return j;
    }

    public String j(byte[] bArr) throws Exception {
        byte[] bArrDoFinal;
        if (bArr == null) {
            return null;
        }
        if (this.cw == null) {
            this.xt = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(com.bytedance.msdk.core.xt.xt().z(), 0)));
            this.cw = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        this.cw.init(1, this.xt);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    bArrDoFinal = this.cw.doFinal(bArr, i, 117);
                } else {
                    bArrDoFinal = this.cw.doFinal(bArr, i, i3);
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    public String j(com.bytedance.msdk.xt.cw cwVar) {
        if (cwVar == null || MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(cwVar.zs())) {
                jSONObject.putOpt("t", cwVar.zs());
            }
            if (!TextUtils.isEmpty(cwVar.qg())) {
                jSONObject.putOpt("d", cwVar.qg());
            }
            jSONObject.putOpt("e", String.valueOf(cwVar.t()));
            if (!TextUtils.isEmpty(cwVar.ln())) {
                jSONObject.putOpt("an", cwVar.ln());
            }
            if (!TextUtils.isEmpty(cwVar.xp())) {
                jSONObject.putOpt("aun", cwVar.xp());
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        try {
            return j(jSONObject.toString().getBytes());
        } catch (Exception e2) {
            vl.j(e2);
            return null;
        }
    }
}
