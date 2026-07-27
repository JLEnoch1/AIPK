package com.beizi.fusion.tool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f7409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f7410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LinkedBlockingQueue<Runnable> f7411c;
    private static final LinkedBlockingQueue<Runnable> d;
    private static final LinkedBlockingQueue<Runnable> e;
    private static final ArrayBlockingQueue<Runnable> f;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f7409a = iAvailableProcessors;
        f7410b = Math.max((iAvailableProcessors / 2) + 1, 4);
        f7411c = new LinkedBlockingQueue<>();
        d = new LinkedBlockingQueue<>();
        e = new LinkedBlockingQueue<>();
        f = new ArrayBlockingQueue<>(200);
    }

    public static ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(2, f7410b, 5L, TimeUnit.SECONDS, f7411c, new h(5, "afAd-"), e());
    }

    public static ThreadPoolExecutor b() {
        return new ThreadPoolExecutor(2, f7410b, 5L, TimeUnit.SECONDS, d, new h(5, "afHb-"), e());
    }

    public static ThreadPoolExecutor c() {
        return new ThreadPoolExecutor(2, 20, 20L, TimeUnit.SECONDS, f, new h(5, "afFu-"), e());
    }

    public static ThreadPoolExecutor d() {
        return new ThreadPoolExecutor(2, f7410b, 20L, TimeUnit.SECONDS, e, new h(5, "afIt-"), e());
    }

    public static RejectedExecutionHandler e() {
        return new RejectedExecutionHandler() { // from class: com.beizi.fusion.tool.i.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }
}
