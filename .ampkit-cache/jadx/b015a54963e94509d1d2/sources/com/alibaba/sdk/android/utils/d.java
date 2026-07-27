package com.alibaba.sdk.android.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f3630c = false;

    public static void a(String str, String str2) {
        if (f3630c) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (f3630c) {
            Log.i(str, str2);
        }
    }

    public static boolean c() {
        return f3630c;
    }

    public static void setLogEnabled(boolean z) {
        f3630c = z;
    }

    public static void c(String str, String str2) {
        if (f3630c) {
            Log.e(str, str2);
        }
    }

    public static void a(String str, Throwable th) {
        if (!f3630c || th == null) {
            return;
        }
        Log.e(str, th.toString(), th);
    }
}
