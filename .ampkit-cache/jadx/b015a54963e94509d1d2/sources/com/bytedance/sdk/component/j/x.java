package com.bytedance.sdk.component.j;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
class x {
    private static boolean j;

    static String j() {
        return "";
    }

    static String j(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof w ? ((w) th).j : 0);
        sb.append("}");
        return sb.toString();
    }

    static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = j ? str.substring(1, str.length() - 1) : "";
        String str2 = "{\"code\":1,\"__data\":" + str;
        if (strSubstring.isEmpty()) {
            return str2 + "}";
        }
        return str2 + Constants.ACCEPT_TIME_SEPARATOR_SP + strSubstring + "}";
    }

    static void j(boolean z) {
        j = z;
    }
}
