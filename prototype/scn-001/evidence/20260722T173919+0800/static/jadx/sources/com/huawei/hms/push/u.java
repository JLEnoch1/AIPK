package com.huawei.hms.push;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f12489a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ThreadPoolExecutor f12490b = new ThreadPoolExecutor(1, 50, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public static ThreadPoolExecutor a() {
        ThreadPoolExecutor threadPoolExecutor;
        synchronized (f12489a) {
            threadPoolExecutor = f12490b;
        }
        return threadPoolExecutor;
    }
}
