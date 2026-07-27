package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18392a = "cl_count";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f18393b = "interval_";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f18394c = "config_ts";
    private static final String d = "ncc_sp_config_file";

    private cx() {
    }

    public static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(d, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void b(Context context) {
        SharedPreferences sharedPreferencesA;
        if (context == null || (sharedPreferencesA = a(context)) == null) {
            return;
        }
        sharedPreferencesA.edit().putInt("cl_count", sharedPreferencesA.getInt("cl_count", 0) + 1).apply();
    }

    public static int c(Context context) {
        SharedPreferences sharedPreferencesA;
        if (context == null || (sharedPreferencesA = a(context)) == null) {
            return 0;
        }
        return sharedPreferencesA.getInt("cl_count", 0);
    }
}
