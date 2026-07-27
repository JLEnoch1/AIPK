package com.baidu.bmfmap.utils;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ThreadPoolUtil {
    private static volatile ThreadPoolUtil sInstance;
    private final int CORE_POOL_SIZE;
    private final int KEEP_ALIVE;
    private final int MAX_POLL_SIZE;
    private ExecutorService mExecutorService;
    private ScheduledExecutorService mScheduleExecutorService;
    private ThreadFactory mThreadFactory = new ThreadFactory() { // from class: com.baidu.bmfmap.utils.ThreadPoolUtil.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "mapThread" + ThreadPoolUtil.this.mAtomicInteger.getAndIncrement());
        }
    };
    private AtomicInteger mAtomicInteger = new AtomicInteger(0);

    public ThreadPoolUtil() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.CORE_POOL_SIZE = iAvailableProcessors;
        int i = iAvailableProcessors * 2;
        this.MAX_POLL_SIZE = i;
        this.KEEP_ALIVE = 3;
        this.mExecutorService = new ThreadPoolExecutor(iAvailableProcessors, i, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(1000), this.mThreadFactory, new ThreadPoolExecutor.DiscardOldestPolicy());
        this.mScheduleExecutorService = new ScheduledThreadPoolExecutor(iAvailableProcessors, this.mThreadFactory);
    }

    public static ThreadPoolUtil getInstance() {
        if (sInstance == null) {
            synchronized (ThreadPoolUtil.class) {
                if (sInstance == null) {
                    sInstance = new ThreadPoolUtil();
                }
            }
        }
        return sInstance;
    }

    public void execute(Runnable runnable) {
        ExecutorService executorService = this.mExecutorService;
        if (executorService == null) {
            return;
        }
        executorService.execute(runnable);
    }

    public ScheduledFuture execute(Runnable runnable, int i) {
        ScheduledExecutorService scheduledExecutorService = this.mScheduleExecutorService;
        if (scheduledExecutorService == null) {
            return null;
        }
        return scheduledExecutorService.schedule(runnable, i, TimeUnit.MILLISECONDS);
    }
}
