package com.bytedance.sdk.openadsdk.core.tl;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static String j(String str) {
        String strI = v.xt().i();
        if (TextUtils.isEmpty(strI)) {
            return "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".concat(String.valueOf(str));
        }
        return strI + str;
    }
}
