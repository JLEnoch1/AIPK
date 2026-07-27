package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static volatile Handler j;

    public static Handler cw() {
        return com.bytedance.sdk.component.oq.xt.j.j().cw();
    }

    public static Handler j() {
        return com.bytedance.sdk.component.oq.xt.j.j().xt();
    }

    public static Handler xt() {
        if (j == null) {
            synchronized (tl.class) {
                if (j == null) {
                    j = new Handler(Looper.getMainLooper());
                }
            }
        }
        return j;
    }
}
