package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18243a = "cl_count";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f18244b = "interval_";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f18245c = "config_ts";
    public static final String d = "iucc_s1";
    public static final String e = "iucc_s2";
    public static final String f = "sdk_type_ver";
    public static final String g = "should_fetch";
    public static final String h = "last_type_index";
    public static final String i = "last_ap_mode";
    public static final String j = "last_ap_time";
    private static final String k = "ccg_sp_config_file";

    private au() {
    }

    public static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(k, 0);
        } catch (Throwable unused) {
            return null;
        }
    }
}
