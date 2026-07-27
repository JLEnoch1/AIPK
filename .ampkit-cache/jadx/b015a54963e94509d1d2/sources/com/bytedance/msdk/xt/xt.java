package com.bytedance.msdk.xt;

import android.text.TextUtils;
import com.bytedance.msdk.tl.rn;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static final String j = rn.r();
    public static boolean xt = true;

    public static String cw() {
        if (TextUtils.isEmpty(xt())) {
            return "";
        }
        String[] strArrSplit = xt().split("\\.");
        if (strArrSplit.length < 4) {
            return "";
        }
        return strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2];
    }

    public static int j() {
        return Integer.parseInt(xt().replace(".", ""));
    }

    public static String r() {
        return com.bytedance.sdk.gromore.init.j.r();
    }

    public static String xt() {
        return com.bytedance.sdk.gromore.init.j.cw();
    }
}
