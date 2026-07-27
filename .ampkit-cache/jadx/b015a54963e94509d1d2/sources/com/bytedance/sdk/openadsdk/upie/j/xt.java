package com.bytedance.sdk.openadsdk.upie.j;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.utils.tl;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static final Handler j = new Handler(Looper.getMainLooper());

    public static void cw(Runnable runnable) {
        tl.cw().post(runnable);
    }

    public static void j(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            j.post(runnable);
        }
    }

    public static void xt(Runnable runnable) {
        j.post(runnable);
    }
}
