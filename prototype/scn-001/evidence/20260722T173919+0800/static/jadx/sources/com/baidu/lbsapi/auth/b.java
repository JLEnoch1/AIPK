package com.baidu.lbsapi.auth;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3818a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3819b = "BaiduApiAuth";

    public static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }

    public static void a(String str) {
        if (!f3818a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.d(f3819b, a() + ";" + str);
    }

    public static void b(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.i(f3819b, str);
    }

    public static void c(String str) {
        if (!f3818a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.e(f3819b, a() + ";" + str);
    }
}
