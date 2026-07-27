package cn.sharesdk.framework.loopshare.watermark;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static BlockingQueue<Runnable> d = new ArrayBlockingQueue(10);
    private static ThreadFactory e = new ThreadFactory() { // from class: cn.sharesdk.framework.loopshare.watermark.f.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f2806a = new AtomicInteger();

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "myThreadPool thread:" + this.f2806a.getAndIncrement());
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f2803a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2804b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f2805c = 10000;
    private static ThreadPoolExecutor f = new ThreadPoolExecutor(f2803a, f2804b, f2805c, TimeUnit.SECONDS, d, e);

    public static void a(Runnable runnable) {
        f.execute(runnable);
    }
}
