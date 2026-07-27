package com.bytedance.msdk.tl;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static boolean j() {
        Map<String, Object> mapGq = com.bytedance.msdk.core.j.qv().gq();
        Map<String, Object> mapLa = com.bytedance.msdk.core.j.qv().la();
        if (mapGq != null) {
            try {
                if (mapGq.get("eefo") instanceof Boolean) {
                    return ((Boolean) mapGq.get("eefo")).booleanValue();
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (mapLa == null || !(mapLa.get("eefo") instanceof Boolean)) {
            return false;
        }
        return ((Boolean) mapLa.get("eefo")).booleanValue();
    }

    private static String xt(String str, String str2) {
        try {
            return j.j(str.getBytes(StandardCharsets.UTF_8), str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String j(com.bytedance.msdk.api.cw cwVar) {
        if (cwVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, cwVar.g());
            jSONObject.put("custom_adn_name", cwVar.oq());
            jSONObject.put("slot_id", cwVar.qv());
            jSONObject.put("level_tag", cwVar.ws());
            jSONObject.put(MediationConstant.KEY_ECPM, cwVar.jy());
            jSONObject.put("bidding_type", cwVar.az());
            jSONObject.put("error_msg", cwVar.av());
            jSONObject.put("request_id", cwVar.i());
            jSONObject.put("ad_rit_type", cwVar.xt());
            jSONObject.put("ad_sub_rit_type", cwVar.cw());
            jSONObject.put("segment_id", cwVar.r());
            jSONObject.put("abtest_id", cwVar.ae());
            jSONObject.put("channel", cwVar.up());
            jSONObject.put("sub_channel", cwVar.m());
            jSONObject.put("scenario_id", cwVar.tl());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        String string = jSONObject.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            String strJ = j(16);
            String strXt = xt(string, strJ);
            String strJ2 = j(strJ, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA7aAsZzOAmVVuIl0EZtpY\nPkJGdr82VIOzPBDYNEOBK0tfk/oSWyY8yZDpeYuhNuSPySmhaN8Apn3HGfL1Eq6t\nSE3OdAovRJjnilU/5ugSM/nr5yMy6WRvJUskvQ9F3PF9MLez8ZJxVDb4tgUXjq2S\n1QKSP+NwAKdY+P/H8SD5evamqCpvzO1IwpqznNI2HGAo/Kdm5OQ+Yq47A31dDUSH\nVF/TTzTfae8j6lanqgz9DmFs+kqoy253aXlz8H0z8J3VpmOGvnOUiS00Hg5SILV0\nsoXtS9JKK/V3gXmbXWyFvZhuIvLqk3C8AdyZuDdy1GAI3GjI4wjtiMd11zSTECrV\ntQIDAQAB");
            return String.format("%04d", Integer.valueOf(strJ2.length())) + strJ2 + strXt;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String j(String str, String str2) {
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str2, 0)));
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher.init(1, publicKeyGeneratePublic);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String j(int i) {
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt = secureRandom.nextInt(3);
            if (iNextInt == 0) {
                sb.append(secureRandom.nextInt(10));
            } else if (iNextInt == 1) {
                sb.append((char) (secureRandom.nextInt(25) + 65));
            } else if (iNextInt == 2) {
                sb.append((char) (secureRandom.nextInt(25) + 97));
            }
        }
        return sb.toString();
    }
}
