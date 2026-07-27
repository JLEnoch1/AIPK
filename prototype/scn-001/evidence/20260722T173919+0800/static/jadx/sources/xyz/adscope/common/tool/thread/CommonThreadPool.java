package xyz.adscope.common.tool.thread;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class CommonThreadPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f28220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f28221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LinkedBlockingQueue<Runnable> f28222c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f28220a = iAvailableProcessors;
        f28221b = Math.max((iAvailableProcessors / 2) + 1, 4);
        f28222c = new LinkedBlockingQueue<>();
    }

    public static ThreadPoolExecutor getInitRequestPool() {
        return new ThreadPoolExecutor(2, f28221b, 5L, TimeUnit.SECONDS, f28222c, new CommonThreadFactory(5, "common-adsdk-adrequest-thread-"), rejectHandler());
    }

    public static ScheduledExecutorService getScheduledExecutorService() {
        return Executors.newScheduledThreadPool(3);
    }

    public static ScheduledExecutorService getSingleExecutorService() {
        return Executors.newSingleThreadScheduledExecutor();
    }

    public static RejectedExecutionHandler rejectHandler() {
        return new RejectedExecutionHandler() { // from class: xyz.adscope.common.tool.thread.CommonThreadPool.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }
}
