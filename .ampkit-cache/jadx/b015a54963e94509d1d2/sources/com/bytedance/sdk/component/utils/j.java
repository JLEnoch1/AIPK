package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.j$j, reason: collision with other inner class name */
    static class C0296j {
        static final Random j = j.cw();
    }

    public static String cw(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strJ = j(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strJ == null) ? str : com.bytedance.sdk.component.up.j.xt(str.substring(49), strSubstring, strJ);
    }

    public static JSONObject j(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : j(jSONObject.toString());
    }

    public static String xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strJ = j();
        String strJ2 = j(strJ, 32);
        String strXt = xt();
        return 3 + strJ + strXt + ((strJ2 == null || strXt == null) ? null : com.bytedance.sdk.component.up.j.j(str, strXt, strJ2));
    }

    public static JSONObject j(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strXt = xt(str);
                if (!TextUtils.isEmpty(strXt)) {
                    jSONObject.put("message", strXt);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random cw() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String xt() {
        String strJ = j(8);
        if (strJ == null || strJ.length() != 16) {
            return null;
        }
        return strJ;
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
            C0296j.j.nextBytes(bArr);
            return up.j(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
