package xyz.adscope.common.network.util;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class WorkExecutor implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f28205b = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f28206c = new ThreadFactory() { // from class: xyz.adscope.common.network.util.WorkExecutor.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f28208a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Request #" + this.f28208a.getAndIncrement());
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f28207a;

    public WorkExecutor() {
        int i = f28205b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Math.max(2, Math.min(i - 1, 4)), (i * 2) + 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), f28206c, rejectHandler());
        this.f28207a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f28207a.execute(runnable);
    }

    public RejectedExecutionHandler rejectHandler() {
        return new RejectedExecutionHandler() { // from class: xyz.adscope.common.network.util.WorkExecutor.2
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }
}
