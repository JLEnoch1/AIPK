package com.bytedance.msdk.core;

import android.text.TextUtils;
import com.bytedance.msdk.tl.gq;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static String j;
    private static String xt;

    public static String cw() {
        return gq.j(up() + "/api/ad/union/mediation/exchange/");
    }

    public static String j() {
        return gq.j(up() + "/api/ad/union/mediation/config/");
    }

    private static String m() {
        String strXt = com.bytedance.msdk.ae.j.j().xt("server_dist_host");
        if (TextUtils.isEmpty(strXt)) {
            return null;
        }
        if (TextUtils.equals(strXt, j) && !TextUtils.isEmpty(xt)) {
            return xt;
        }
        j = strXt;
        xt = null;
        if (!TextUtils.isEmpty(strXt)) {
            xt = com.bytedance.msdk.tl.j.xt(j, com.bytedance.msdk.tl.xt.j());
        }
        if (TextUtils.isEmpty(xt)) {
            return null;
        }
        String str = "https://" + xt;
        xt = str;
        return str;
    }

    public static String r() {
        return gq.j(up() + "/api/ad/union/mediation/reward_video/reward/");
    }

    private static String up() {
        String strM = m();
        return !TextUtils.isEmpty(strM) ? strM : "https://gromore.pangolin-sdk-toutiao.com";
    }

    public static String xt() {
        return gq.j("https://" + xt.xt().qv());
    }
}
