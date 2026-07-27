package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMModuleRegister;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static boolean ae = false;
    public static String cw = "7.0.1.2";
    public static boolean j = false;
    public static String m = "main";
    public static int r = 999;
    public static String tl = "6.6.0.0";
    public static boolean up = true;
    public static int xt = 7012;

    public static boolean cw() {
        return com.bytedance.sdk.openadsdk.l.m.xt();
    }

    public static String j(Context context) {
        return "";
    }

    public static boolean j() {
        return true;
    }

    public static boolean m() {
        return TextUtils.equals(UMModuleRegister.INNER, m);
    }

    public static boolean r() {
        return com.bytedance.sdk.component.vl.xt.xt.kt();
    }

    public static String up() {
        StringBuilder sb = new StringBuilder();
        sb.append(m);
        sb.append(j() ? "_plugin" : "");
        sb.append(ae ? "_open" : "_close");
        return sb.toString();
    }

    public static boolean xt() {
        return false;
    }
}
