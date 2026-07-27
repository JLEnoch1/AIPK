package com.bytedance.adsdk.ugeno.m;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    @SuppressLint({"StaticFieldLeak"})
    private static Context cw;
    private static String j;
    private static Resources xt;

    public static int cw(Context context, String str) {
        return j(context, str, "id");
    }

    private static String j(Context context) {
        if (j == null) {
            j = context.getPackageName();
        }
        return j;
    }

    public static int xt(Context context, String str) {
        return j(context, str, "drawable");
    }

    private static int j(Context context, String str, String str2) {
        if (xt == null) {
            xt = context.getResources();
        }
        return xt.getIdentifier(str, str2, j(context));
    }

    public static int j(Context context, String str) {
        return j(context, str, ResIdentify.RES_TYPE_RAW);
    }
}
