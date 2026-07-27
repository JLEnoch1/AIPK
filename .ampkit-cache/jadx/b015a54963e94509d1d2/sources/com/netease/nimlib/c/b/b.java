package com.netease.nimlib.c.b;

import android.annotation.TargetApi;
import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Executor f14872a = new Executor() { // from class: com.netease.nimlib.c.b.b.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f14873b = new a(3, 5, 30000, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f14874c = new a(1, 1, 30000, false);
    Comparator<Runnable> d;
    private final String e;
    private final a f;
    private ExecutorService g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14878c;
        public boolean d;
        public int e = 5;

        public a(int i, int i2, int i3, boolean z) {
            this.f14876a = i;
            this.f14877b = i2;
            this.f14878c = i3;
            this.d = z;
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.c.b.b$b, reason: collision with other inner class name */
    public static class ThreadFactoryC0544b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadGroup f14879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f14880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14881c;
        private final int d;

        public ThreadFactoryC0544b(String str) {
            this(str, 5);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f14879a, runnable, this.f14881c + this.f14880b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            int priority = thread.getPriority();
            int i = this.d;
            if (priority != i) {
                thread.setPriority(i);
            }
            return thread;
        }

        public ThreadFactoryC0544b(String str, int i) {
            this.f14880b = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            this.f14879a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f14881c = str + "#";
            this.d = i;
        }
    }

    public b(String str, a aVar) {
        this(str, aVar, true);
    }

    public void a() {
        synchronized (this) {
            ExecutorService executorService = this.g;
            if (executorService == null || executorService.isShutdown()) {
                this.g = a(this.f);
            }
        }
    }

    public void b() {
        ExecutorService executorService;
        synchronized (this) {
            executorService = this.g;
            if (executorService != null) {
                this.g = null;
            } else {
                executorService = null;
            }
        }
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        executorService.shutdown();
    }

    public boolean c() {
        ExecutorService executorService = this.g;
        return (executorService == null || executorService.isShutdown()) ? false : true;
    }

    public int d() {
        ExecutorService executorService = this.g;
        if (executorService != null && (executorService instanceof ThreadPoolExecutor)) {
            BlockingQueue<Runnable> queue = ((ThreadPoolExecutor) executorService).getQueue();
            size = queue != null ? queue.size() : 0;
            com.netease.nimlib.log.c.b.a.N("response queue size = " + size);
        }
        return size;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        a(new com.netease.nimlib.o.a.a(runnable, 0));
    }

    public b(String str, a aVar, boolean z) {
        this.d = new Comparator<Runnable>() { // from class: com.netease.nimlib.c.b.b.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Runnable runnable, Runnable runnable2) {
                return com.netease.nimlib.o.a.a.a((com.netease.nimlib.o.a.a) runnable, (com.netease.nimlib.o.a.a) runnable2);
            }
        };
        this.e = str;
        this.f = aVar;
        if (z) {
            a();
        }
    }

    public void a(Runnable runnable, int i) {
        a(new com.netease.nimlib.o.a.a(runnable, i));
    }

    private void a(com.netease.nimlib.o.a.a aVar) {
        synchronized (this) {
            ExecutorService executorService = this.g;
            if (executorService != null && !executorService.isShutdown()) {
                this.g.execute(aVar);
            }
        }
    }

    @TargetApi(9)
    private static void b(ThreadPoolExecutor threadPoolExecutor, boolean z) {
        threadPoolExecutor.allowCoreThreadTimeOut(z);
    }

    private ExecutorService a(a aVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(aVar.f14876a, aVar.f14877b, aVar.f14878c, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(11, this.d), new ThreadFactoryC0544b(this.e), new ThreadPoolExecutor.DiscardPolicy());
        a(threadPoolExecutor, aVar.d);
        return threadPoolExecutor;
    }

    private static void a(ThreadPoolExecutor threadPoolExecutor, boolean z) {
        b(threadPoolExecutor, z);
    }
}
