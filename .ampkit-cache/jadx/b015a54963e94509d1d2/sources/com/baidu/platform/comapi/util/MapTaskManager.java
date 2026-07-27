package com.baidu.platform.comapi.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class MapTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f6007a = Executors.newSingleThreadExecutor(new b("Single"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f6008b = Executors.newFixedThreadPool(4, new b("FixedPool"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Handler f6009c = new Handler(Looper.getMainLooper());
    private static final ExecutorService d = f.a("DefaultPool");

    public static ExecutorService getDefaultThreadPool() {
        return d;
    }

    public static ExecutorService getFixedThreadPool() {
        return f6008b;
    }

    public static ExecutorService getSingleThreadPool() {
        return f6007a;
    }

    public static void postToMainThread(Runnable runnable, long j) {
        f6009c.postDelayed(runnable, j);
    }
}
