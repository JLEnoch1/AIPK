package com.bytedance.j.xt.up;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static volatile Handler cw;
    private static volatile HandlerThread j;
    private static volatile Handler xt;

    public static HandlerThread j() {
        if (j == null) {
            synchronized (ae.class) {
                if (j == null) {
                    HandlerThread handlerThread = new HandlerThread("default_npth_thread");
                    j = handlerThread;
                    handlerThread.start();
                    xt = new Handler(j.getLooper());
                }
            }
        }
        return j;
    }

    public static Handler xt() {
        if (xt == null) {
            j();
        }
        return xt;
    }
}
