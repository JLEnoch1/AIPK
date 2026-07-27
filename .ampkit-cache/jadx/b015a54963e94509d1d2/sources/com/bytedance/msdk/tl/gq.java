package com.bytedance.msdk.tl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public class gq {
    private static String j;

    public static boolean j() {
        return com.bytedance.msdk.j.up.cw.xt() && com.bytedance.msdk.core.j.qv().ch() && com.bytedance.msdk.core.j.qv().s();
    }

    public static String xt() {
        if (TextUtils.isEmpty(j)) {
            j = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return j;
    }

    public static String j(String str) {
        try {
            if (!j()) {
                return str;
            }
            String strX = com.bytedance.msdk.core.j.qv().x();
            if (TextUtils.isEmpty(strX)) {
                return str;
            }
            com.bytedance.msdk.j.up.cw.j("TestHelperUtils", "AnyDoorId=" + strX);
            return Uri.parse(str).buildUpon().appendQueryParameter(xt(), strX).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
