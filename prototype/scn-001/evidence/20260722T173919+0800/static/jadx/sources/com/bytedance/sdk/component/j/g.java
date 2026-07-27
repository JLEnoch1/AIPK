package com.bytedance.sdk.component.j;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
class g {
    private static boolean j;

    static void j(boolean z) {
        j = z;
    }

    static void xt(String str) {
        if (j) {
            com.bytedance.sdk.component.utils.vl.xt("JsBridge2", str);
        }
    }

    static void j(String str) {
        if (j) {
            com.bytedance.sdk.component.utils.vl.j("JsBridge2", str);
        }
    }

    static void xt(String str, Throwable th) {
        if (j) {
            com.bytedance.sdk.component.utils.vl.cw("JsBridge2", str, th);
            com.bytedance.sdk.component.utils.vl.r("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    static void j(String str, Throwable th) {
        if (j) {
            com.bytedance.sdk.component.utils.vl.xt("JsBridge2", str, th);
            com.bytedance.sdk.component.utils.vl.xt("JsBridge2", "Stacktrace: " + Log.getStackTraceString(th));
        }
    }

    static void j(RuntimeException runtimeException) {
        if (j) {
            throw runtimeException;
        }
    }
}
