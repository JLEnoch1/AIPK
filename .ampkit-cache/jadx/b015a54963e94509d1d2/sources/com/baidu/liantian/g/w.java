package com.baidu.liantian.g;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f3978b = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile w f3979c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f3980a;

    private w() {
        this.f3980a = null;
        int iMax = Math.max(7, (f3978b * 2) + 3);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iMax, iMax, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.f3980a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public final void a(Runnable runnable) {
        try {
            this.f3980a.execute(runnable);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public static w a() {
        if (f3979c == null) {
            try {
                synchronized (w.class) {
                    if (f3979c == null) {
                        f3979c = new w();
                    }
                }
            } catch (Throwable unused) {
                e.a();
            }
        }
        return f3979c;
    }
}
