package com.bytedance.sdk.openadsdk.core.rn;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy {
    private static int ae = 1;
    private static Boolean cw = null;
    private static String j = null;
    private static Boolean m = null;
    private static String r = null;
    private static int tl = 1;
    private static String up;
    private static String xt;

    public static String ae() {
        return up;
    }

    public static boolean cw() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith("HUAWEI")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith("HUAWEI");
    }

    public static boolean g() {
        return qv() == 0 && oq();
    }

    public static void j() {
        if (cw == null) {
            if (!r() && !cw()) {
                cw = Boolean.FALSE;
                return;
            }
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                cw = Boolean.valueOf("harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0])));
            } catch (Throwable unused) {
                cw = Boolean.FALSE;
            }
            if (j == null) {
                j = j("getApiVersion");
            }
            if (xt == null) {
                xt = j("getVersion");
            }
            if (up == null) {
                up = j("getReleaseType");
            }
            if (r == null) {
                r = j("getBuildVersion");
            }
            if (m == null) {
                m = Boolean.FALSE;
                try {
                    m = Boolean.valueOf("156".equals(xt("ro.config.hw_optb", "0")) && RequestConstant.TRUE.equals(xt("hw_mc.pure_mode.enable", RequestConstant.FALSE)));
                } catch (Exception unused2) {
                }
            }
            try {
                ae = Settings.Secure.getInt(com.bytedance.sdk.openadsdk.core.v.getContext().getContentResolver(), "pure_enhanced_mode_state", 1);
            } catch (Throwable unused3) {
            }
            try {
                Class<?> cls2 = Class.forName("com.huawei.android.os.UserHandleEx");
                tl = ((Integer) cls2.getMethod("getUserId", Integer.TYPE).invoke(cls2, Integer.valueOf(Process.myUid()))).intValue();
            } catch (Throwable unused4) {
            }
        }
    }

    private static int jy() {
        return tl;
    }

    public static String m() {
        return xt;
    }

    public static boolean oq() {
        return vl() && j(m(), up()) && jy() == 0;
    }

    public static int qv() {
        return ae;
    }

    public static boolean r() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toUpperCase().startsWith("HONOR")) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toUpperCase().startsWith("HONOR");
    }

    public static String tl() {
        return r;
    }

    public static String up() {
        return j;
    }

    public static boolean vl() {
        Boolean bool = m;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean xt() {
        Boolean bool = cw;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static int xt(Context context) {
        if (context != null) {
            return Settings.Secure.getInt(context.getContentResolver(), "pure_mode_state", 0);
        }
        return 1;
    }

    private static String xt(String str, String str2) {
        try {
            Class<?> cls = Class.forName("com.huawei.android.os.SystemPropertiesEx");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return str2;
        } catch (Throwable unused) {
            return str2;
        }
    }

    private static String j(String str) {
        try {
            Class<?> cls = Class.forName("ohos.system.version.SystemVersion");
            return cls.getMethod(str, new Class[0]).invoke(cls, new Object[0]).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean j(Context context) {
        return context != null && xt(context) == 0 && vl();
    }

    public static void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            int i = 1;
            jSONObject.put("pure_enhanced_mode", g() ? 1 : 2);
            if (!oq()) {
                i = 2;
            }
            jSONObject.put("pure_enhanced_mode_enable", i);
        } catch (Throwable unused) {
        }
    }

    private static boolean j(String str, String str2) {
        return (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !str.startsWith("3")) ? false : true;
    }
}
