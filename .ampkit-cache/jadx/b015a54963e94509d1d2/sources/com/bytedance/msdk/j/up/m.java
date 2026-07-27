package com.bytedance.msdk.j.up;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static final int ae;
    private static boolean cw = false;
    private static final ThreadPoolExecutor g;
    static final /* synthetic */ boolean j = true;
    private static Handler m;
    private static final Executor oq;
    private static Handler r;
    private static final int tl;
    private static HandlerThread up;
    private static final Object xt = new Object();

    static {
        j();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ae = iAvailableProcessors;
        tl = Math.min(iAvailableProcessors, 4);
        g = g();
        oq = oq();
    }

    public static Executor ae() {
        return oq;
    }

    public static boolean cw() {
        return tl() && up.getLooper() == Looper.myLooper();
    }

    private static ThreadPoolExecutor g() {
        int i = tl;
        com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(1024), j("gm_t_executor:"), new ThreadPoolExecutor.DiscardOldestPolicy() { // from class: com.bytedance.msdk.j.up.m.2
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                com.bytedance.msdk.ae.xt.j.j().cw();
            }
        });
        try {
            rVar.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            vl.cw("ThreadHelper", "stackerror:", e);
        } catch (NoSuchMethodError e2) {
            vl.j(e2);
        }
        return rVar;
    }

    public static void j() {
        try {
            HandlerThread handlerThread = new HandlerThread("gm_t_main", -19);
            up = handlerThread;
            handlerThread.start();
            m = new Handler(up.getLooper());
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static Executor m() {
        return g;
    }

    private static Executor oq() {
        return new com.bytedance.sdk.component.oq.r.r(2, 2, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), j("gm_t_log_upload:"), new ThreadPoolExecutor.DiscardPolicy());
    }

    public static Handler r() {
        Handler handler;
        synchronized (xt) {
            if (r == null) {
                if (cw) {
                    throw new RuntimeException("Did not yet override the UI thread");
                }
                r = new Handler(Looper.getMainLooper());
            }
            handler = r;
        }
        return handler;
    }

    private static boolean tl() {
        HandlerThread handlerThread = up;
        return (handlerThread == null || !handlerThread.isAlive() || m == null) ? false : true;
    }

    public static boolean up() {
        return r().getLooper() == Looper.myLooper();
    }

    public static Looper xt() {
        if (tl()) {
            return up.getLooper();
        }
        return null;
    }

    public static void cw(Runnable runnable) {
        if (up()) {
            runnable.run();
        } else {
            r().post(runnable);
        }
    }

    public static void xt(Runnable runnable) {
        if (up()) {
            runnable.run();
            return;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        j(futureTask);
        try {
            futureTask.get();
        } catch (Exception e) {
            throw new RuntimeException("Exception occured while waiting for runnable", e);
        }
    }

    public static void j(Runnable runnable) {
        if (tl()) {
            if (cw()) {
                runnable.run();
                return;
            } else {
                m.post(runnable);
                return;
            }
        }
        j();
    }

    public static void r(Runnable runnable) {
        j(g, runnable);
    }

    public static void xt(Runnable runnable, long j2) {
        r().postDelayed(runnable, j2);
    }

    public static void j(Runnable runnable, long j2) {
        if (tl()) {
            m.postDelayed(runnable, j2);
        } else {
            j();
        }
    }

    public static ThreadFactory j(final String str) {
        return new ThreadFactory() { // from class: com.bytedance.msdk.j.up.m.1
            private final AtomicInteger xt = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new com.bytedance.sdk.component.oq.r.cw(runnable, str + " # " + this.xt.getAndIncrement());
            }
        };
    }

    public static <T> FutureTask<T> j(FutureTask<T> futureTask) {
        r().post(futureTask);
        return futureTask;
    }

    public static ExecutorService j(String str, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        return new com.bytedance.sdk.component.oq.r.r(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(i), j("gm_t_single_".concat(String.valueOf(str))), rejectedExecutionHandler);
    }

    public static <T> Future<T> j(Callable<T> callable) {
        try {
            return g.submit(callable);
        } catch (Exception e) {
            vl.cw("ThreadHelper", "stackerror:", e);
            return null;
        }
    }

    private static boolean j(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
            return true;
        } catch (Exception e) {
            vl.cw("ThreadHelper", "stackerror:", e);
            return false;
        }
    }
}
