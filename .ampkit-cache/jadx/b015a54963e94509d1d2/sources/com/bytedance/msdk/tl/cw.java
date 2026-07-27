package com.bytedance.msdk.tl;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static Random j = new SecureRandom();

    public static JSONObject j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strJ = j(jSONObject.toString());
                if (TextUtils.isEmpty(strJ)) {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                } else {
                    jSONObject2.put("message", strJ);
                    jSONObject2.put("cypher", 3);
                }
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.j(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String xt() {
        String strJ = j(8);
        if (strJ == null || strJ.length() != 16) {
            return null;
        }
        return strJ;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strJ = j();
        String strJ2 = j(strJ, 32);
        String strXt = xt();
        return 3 + strJ + strXt + ((strJ2 == null || strXt == null) ? null : j.j(str, strXt, strJ2));
    }

    public static String j() {
        String strJ = j(16);
        if (strJ == null || strJ.length() != 32) {
            return null;
        }
        return strJ;
    }

    public static String j(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String j(int i) {
        try {
            byte[] bArr = new byte[i];
            j.nextBytes(bArr);
            return jy.j(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
