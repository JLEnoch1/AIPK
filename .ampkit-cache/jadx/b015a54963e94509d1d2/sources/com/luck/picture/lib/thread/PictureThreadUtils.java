package com.luck.picture.lib.thread;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.umeng.analytics.pro.bt;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class PictureThreadUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f13128a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, Map<Integer, ExecutorService>> f13129b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<e, ExecutorService> f13130c = new ConcurrentHashMap();
    private static final int d = Runtime.getRuntime().availableProcessors();
    private static final Timer e = new Timer();
    private static Executor f;

    private static final class LinkedBlockingQueue4Util extends LinkedBlockingQueue<Runnable> {
        private int mCapacity;
        private volatile f mPool;

        LinkedBlockingQueue4Util() {
            this.mCapacity = Integer.MAX_VALUE;
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        public boolean offer(@NonNull Runnable runnable) {
            if (this.mCapacity > size() || this.mPool == null || this.mPool.getPoolSize() >= this.mPool.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }

        LinkedBlockingQueue4Util(boolean z) {
            this.mCapacity = Integer.MAX_VALUE;
            if (z) {
                this.mCapacity = 0;
            }
        }

        LinkedBlockingQueue4Util(int i) {
            this.mCapacity = i;
        }
    }

    static final class UtilsThreadFactory extends AtomicLong implements ThreadFactory {
        private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
        private static final long serialVersionUID = -9209200509960368598L;
        private final boolean isDaemon;
        private final String namePrefix;
        private final int priority;

        class a extends Thread {
            a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable th) {
                    Log.e("ThreadUtils", "Request threw uncaught throwable", th);
                }
            }
        }

        class b implements Thread.UncaughtExceptionHandler {
            b() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                System.out.println(th);
            }
        }

        UtilsThreadFactory(String str, int i) {
            this(str, i, false);
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            a aVar = new a(runnable, this.namePrefix + getAndIncrement());
            aVar.setDaemon(this.isDaemon);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.priority);
            return aVar;
        }

        UtilsThreadFactory(String str, int i, boolean z) {
            this.namePrefix = str + "-pool-" + POOL_NUMBER.getAndIncrement() + "-thread-";
            this.priority = i;
            this.isDaemon = z;
        }
    }

    class a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExecutorService f13133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f13134b;

        a(ExecutorService executorService, e eVar) {
            this.f13133a = executorService;
            this.f13134b = eVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f13133a.execute(this.f13134b);
        }
    }

    class b extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExecutorService f13135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f13136b;

        b(ExecutorService executorService, e eVar) {
            this.f13135a = executorService;
            this.f13136b = eVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f13135a.execute(this.f13136b);
        }
    }

    class c implements Executor {
        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            PictureThreadUtils.m(runnable);
        }
    }

    public static abstract class d<T> extends e<T> {
        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        public void f() {
            Log.e("ThreadUtils", "onCancel: " + Thread.currentThread());
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        public void h(Throwable th) {
            Log.e("ThreadUtils", "onFail: ", th);
        }
    }

    public static abstract class e<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f13137a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f13138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Thread f13139c;
        private Timer d;
        private Executor e;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f13140a;

            a(Object obj) {
                this.f13140a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                e.this.i(this.f13140a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f13142a;

            b(Object obj) {
                this.f13142a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                e.this.i(this.f13142a);
                e.this.g();
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Throwable f13144a;

            c(Throwable th) {
                this.f13144a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.h(this.f13144a);
                e.this.g();
            }
        }

        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f();
                e.this.g();
            }
        }

        private Executor e() {
            Executor executor = this.e;
            return executor == null ? PictureThreadUtils.i() : executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(boolean z) {
            this.f13138b = z;
        }

        public void b() {
            c(true);
        }

        public void c(boolean z) {
            synchronized (this.f13137a) {
                if (this.f13137a.get() > 1) {
                    return;
                }
                this.f13137a.set(4);
                if (z && this.f13139c != null) {
                    this.f13139c.interrupt();
                }
                e().execute(new d());
            }
        }

        public abstract T d() throws Throwable;

        public abstract void f();

        @CallSuper
        protected void g() {
            PictureThreadUtils.f13130c.remove(this);
            Timer timer = this.d;
            if (timer != null) {
                timer.cancel();
                this.d = null;
            }
        }

        public abstract void h(Throwable th);

        public abstract void i(T t);

        @Override // java.lang.Runnable
        public void run() {
            if (this.f13138b) {
                if (this.f13139c == null) {
                    if (!this.f13137a.compareAndSet(0, 1)) {
                        return;
                    } else {
                        this.f13139c = Thread.currentThread();
                    }
                } else if (this.f13137a.get() != 1) {
                    return;
                }
            } else if (!this.f13137a.compareAndSet(0, 1)) {
                return;
            } else {
                this.f13139c = Thread.currentThread();
            }
            try {
                T tD = d();
                if (this.f13138b) {
                    if (this.f13137a.get() != 1) {
                        return;
                    }
                    e().execute(new a(tD));
                } else if (this.f13137a.compareAndSet(1, 3)) {
                    e().execute(new b(tD));
                }
            } catch (InterruptedException unused) {
                this.f13137a.compareAndSet(4, 5);
            } catch (Throwable th) {
                if (this.f13137a.compareAndSet(1, 2)) {
                    e().execute(new c(th));
                }
            }
        }
    }

    static final class f extends ThreadPoolExecutor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f13147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LinkedBlockingQueue4Util f13148b;

        f(int i, int i2, long j, TimeUnit timeUnit, LinkedBlockingQueue4Util linkedBlockingQueue4Util, ThreadFactory threadFactory) {
            super(i, i2, j, timeUnit, linkedBlockingQueue4Util, threadFactory);
            this.f13147a = new AtomicInteger();
            linkedBlockingQueue4Util.mPool = this;
            this.f13148b = linkedBlockingQueue4Util;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ExecutorService b(int i, int i2) {
            if (i == -8) {
                return new f(PictureThreadUtils.d + 1, (PictureThreadUtils.d * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue4Util(true), new UtilsThreadFactory(bt.w, i2));
            }
            if (i == -4) {
                return new f((PictureThreadUtils.d * 2) + 1, (PictureThreadUtils.d * 2) + 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue4Util(), new UtilsThreadFactory("io", i2));
            }
            if (i == -2) {
                return new f(0, 128, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue4Util(true), new UtilsThreadFactory("cached", i2));
            }
            if (i == -1) {
                return new f(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue4Util(), new UtilsThreadFactory("single", i2));
            }
            return new f(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue4Util(), new UtilsThreadFactory("fixed(" + i + ")", i2));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            this.f13147a.decrementAndGet();
            super.afterExecute(runnable, th);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            if (isShutdown()) {
                return;
            }
            this.f13147a.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.f13148b.offer(runnable);
            } catch (Throwable unused2) {
                this.f13147a.decrementAndGet();
            }
        }
    }

    public static void d(e eVar) {
        if (eVar == null) {
            return;
        }
        eVar.b();
    }

    public static void e(ExecutorService executorService) {
        if (!(executorService instanceof f)) {
            Log.e("ThreadUtils", "The executorService is not ThreadUtils's pool.");
            return;
        }
        for (Map.Entry<e, ExecutorService> entry : f13130c.entrySet()) {
            if (entry.getValue() == executorService) {
                d(entry.getKey());
            }
        }
    }

    private static <T> void f(ExecutorService executorService, e<T> eVar) {
        g(executorService, eVar, 0L, 0L, null);
    }

    private static <T> void g(ExecutorService executorService, e<T> eVar, long j, long j2, TimeUnit timeUnit) {
        Map<e, ExecutorService> map = f13130c;
        synchronized (map) {
            if (map.get(eVar) != null) {
                Log.e("ThreadUtils", "Task can only be executed once.");
                return;
            }
            map.put(eVar, executorService);
            if (j2 != 0) {
                eVar.j(true);
                e.scheduleAtFixedRate(new b(executorService, eVar), timeUnit.toMillis(j), timeUnit.toMillis(j2));
            } else if (j == 0) {
                executorService.execute(eVar);
            } else {
                e.schedule(new a(executorService, eVar), timeUnit.toMillis(j));
            }
        }
    }

    public static <T> void h(e<T> eVar) {
        f(k(-4), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Executor i() {
        if (f == null) {
            f = new c();
        }
        return f;
    }

    public static ExecutorService j() {
        return k(-4);
    }

    private static ExecutorService k(int i) {
        return l(i, 5);
    }

    private static ExecutorService l(int i, int i2) {
        ExecutorService executorServiceB;
        Map<Integer, Map<Integer, ExecutorService>> map = f13129b;
        synchronized (map) {
            Map<Integer, ExecutorService> map2 = map.get(Integer.valueOf(i));
            if (map2 == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                executorServiceB = f.b(i, i2);
                concurrentHashMap.put(Integer.valueOf(i2), executorServiceB);
                map.put(Integer.valueOf(i), concurrentHashMap);
            } else {
                executorServiceB = map2.get(Integer.valueOf(i2));
                if (executorServiceB == null) {
                    executorServiceB = f.b(i, i2);
                    map2.put(Integer.valueOf(i2), executorServiceB);
                }
            }
        }
        return executorServiceB;
    }

    public static void m(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f13128a.post(runnable);
        }
    }
}
