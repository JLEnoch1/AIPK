package com.baidu.platform.comapi.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f6031b;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f6030a = iAvailableProcessors;
        f6031b = Math.min((iAvailableProcessors * 2) + 1, 8);
    }

    public static ExecutorService a(String str) {
        int i = f6031b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 60L, timeUnit, new LinkedBlockingQueue(), new b(str));
        try {
            threadPoolExecutor.setKeepAliveTime(60L, timeUnit);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        return threadPoolExecutor;
    }
}
