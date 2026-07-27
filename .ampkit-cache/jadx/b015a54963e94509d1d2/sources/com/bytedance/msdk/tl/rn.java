package com.bytedance.msdk.tl;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rn {
    private static String cw = null;
    private static String j = null;
    private static String r = "ToolUtils";
    private static String xt;

    public static synchronized String cw() {
        if (!TextUtils.isEmpty(cw) || com.bytedance.msdk.core.xt.getContext() == null) {
        } else {
            try {
                PackageInfo packageInfo = com.bytedance.msdk.core.xt.getContext().getPackageManager().getPackageInfo(j(), 0);
                xt = String.valueOf(packageInfo.versionCode);
                cw = packageInfo.versionName;
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.r(r, "ToolUtils getVersionName throws exception :" + th);
            }
        }
        return cw;
    }

    public static synchronized String j() {
        if (!TextUtils.isEmpty(j) || com.bytedance.msdk.core.xt.getContext() == null) {
        } else {
            try {
                j = com.bytedance.msdk.core.xt.getContext().getPackageName();
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.r(r, "ToolUtils getPackageName throws exception :" + th);
            }
        }
        return j;
    }

    public static String r() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(" " + Locale.getDefault().getLanguage() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String up() {
        try {
            byte[] bArr = new byte[8];
            new SecureRandom().nextBytes(bArr);
            return jy.j(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized String xt() {
        if (!TextUtils.isEmpty(xt) || com.bytedance.msdk.core.xt.getContext() == null) {
        } else {
            try {
                PackageInfo packageInfo = com.bytedance.msdk.core.xt.getContext().getPackageManager().getPackageInfo(j(), 0);
                xt = String.valueOf(packageInfo.versionCode);
                cw = packageInfo.versionName;
            } catch (Throwable th) {
                com.bytedance.msdk.j.up.cw.r(r, "ToolUtils getVersionCode throws exception :" + th);
            }
        }
        return xt;
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 17) {
            return str;
        }
        return j.xt(str.substring(17), cw(str.substring(1, 17)));
    }

    public static boolean j(com.bytedance.sdk.component.g.xt xtVar) {
        if (xtVar == null || !com.bytedance.sdk.component.g.r.j.j(xtVar.cw())) {
            return (xtVar == null || xtVar.r() == null || xtVar.r().startsWith("{") || xtVar.r().endsWith("}")) ? false : true;
        }
        return true;
    }

    private static String cw(String str) {
        String strJ = j.j(str);
        if (str != null) {
            return strJ;
        }
        String strJ2 = xt.j();
        return strJ2.concat(strJ2).substring(8, 24);
    }

    public static byte[] xt(String str) {
        return com.bytedance.sdk.component.panglearmor.g.j().j(r(str));
    }

    public static String j(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    String strXt = com.bytedance.sdk.openadsdk.core.rn.vl.xt(com.bytedance.sdk.component.panglearmor.g.j().xt(bArr));
                    if (TextUtils.isEmpty(strXt)) {
                        return null;
                    }
                    return strXt;
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return null;
    }

    private static byte[] r(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            com.bytedance.sdk.component.utils.vl.j(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    com.bytedance.sdk.component.utils.vl.j(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static JSONObject j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strJ = j.j();
                String str = "2" + strJ + j.j(jSONObject.toString(), j.j(strJ));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put("message", str);
                    jSONObject2.put("cypher", 2);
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
}
