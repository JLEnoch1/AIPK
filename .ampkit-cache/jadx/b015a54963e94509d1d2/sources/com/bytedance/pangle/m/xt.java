package com.bytedance.pangle.m;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.util.g;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static int j = 1;
    public static int xt = 2;

    public static SharedPreferences j(Context context) {
        return com.bytedance.sdk.openadsdk.ats.cw.j(context.getApplicationContext(), "plugin_oat_info", 0);
    }

    public static String xt(String str) {
        String strSubstring = str.substring(str.lastIndexOf("."));
        String str2 = Build.VERSION.SDK_INT >= 26 ? ".odex" : ".dex";
        if (".dex".equals(strSubstring)) {
            return strSubstring;
        }
        if (".zip".equals(strSubstring) || ".apk".equals(strSubstring)) {
            return str2;
        }
        return str + str2;
    }

    static String[] j(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
        }
        arrayList.add("--instruction-set=" + j());
        if (i == j) {
            if (g.ws()) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
        } else if (i == xt) {
            arrayList.add("--compiler-filter=speed");
        }
        arrayList.add("--dex-file=".concat(String.valueOf(str)));
        arrayList.add("--oat-file=".concat(String.valueOf(str2)));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String j() {
        try {
            return (String) MethodUtils.invokeStaticMethod(Class.forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.api.m.j(e);
            return null;
        }
    }

    public static String j(String str) {
        String strSubstring = str.substring(str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf("."));
        String str2 = Build.VERSION.SDK_INT >= 26 ? ".odex" : ".dex";
        if (".dex".equals(strSubstring2)) {
            return strSubstring;
        }
        if (!".zip".equals(strSubstring2) && !".apk".equals(strSubstring2)) {
            return strSubstring + str2;
        }
        return strSubstring.replace(strSubstring2, str2);
    }

    public static boolean j(String str, String str2) {
        return j.j(j(str, str2, j));
    }

    public static boolean j(String... strArr) {
        for (String str : strArr) {
            File file = new File(str);
            if (!file.exists() || !tl.j(file)) {
                return false;
            }
        }
        return true;
    }

    public static boolean j(String str, String... strArr) {
        for (String str2 : strArr) {
            if (!new File(str + File.separator + j(str2)).exists()) {
                return false;
            }
        }
        return true;
    }
}
