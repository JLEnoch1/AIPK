package com.vivo.push.util;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static void a(String str) {
        if (p.a() && Looper.myLooper() == Looper.getMainLooper()) {
            Log.w("DebugUtil", "Operation: " + str + " in main thread!", new Throwable());
        }
    }
}
