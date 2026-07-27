package com.baidu.bmfmap.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class MapTaskManager {
    private static Handler mMainHandler = new Handler(Looper.getMainLooper());

    public static void postToMainThread(Runnable runnable, long j) {
        mMainHandler.postDelayed(runnable, j);
    }
}
