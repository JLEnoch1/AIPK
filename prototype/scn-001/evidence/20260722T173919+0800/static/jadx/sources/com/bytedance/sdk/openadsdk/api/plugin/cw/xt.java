package com.bytedance.sdk.openadsdk.api.plugin.cw;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static SecureRandom cw() {
        if (Build.VERSION.SDK_INT < 26) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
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

    public static String xt(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strJ = j(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strJ == null) ? str : j.xt(str.substring(49), strSubstring, strJ);
    }

    public static String xt() {
        String strJ = j(8);
        if (strJ == null || strJ.length() != 16) {
            return null;
        }
        return strJ;
    }

    public static JSONObject j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strJ = j(jSONObject.toString());
                if (!TextUtils.isEmpty(strJ)) {
                    jSONObject2.put("message", strJ);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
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
            cw().nextBytes(bArr);
            return r.j(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
