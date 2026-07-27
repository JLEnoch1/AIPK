package com.bytedance.sdk.component.adexpress.r;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    public static boolean j(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    public static boolean xt(String str) {
        return com.bytedance.sdk.component.adexpress.r.j() && j(str);
    }
}
