package com.bytedance.sdk.openadsdk.api.plugin.cw;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.m;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static String[] j;

    public static boolean cw() {
        r();
        String[] strArr = j;
        return strArr != null && strArr.length != 0 && strArr.length == 1 && strArr[0].toLowerCase().contains("arm64-v8a");
    }

    public static boolean j() {
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb = new StringBuilder("abi-support: ");
        sb.append(strArr == null ? "null" : strArr.toString());
        m.j(sb.toString());
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("arm64-v8a")) {
                return true;
            }
        }
        return false;
    }

    private static void r() {
        if (j != null || TextUtils.isEmpty("null")) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray("null");
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = jSONArray.getString(i);
            }
            j = strArr;
        } catch (Exception unused) {
        }
    }

    public static boolean xt() {
        return cw() && !j();
    }
}
