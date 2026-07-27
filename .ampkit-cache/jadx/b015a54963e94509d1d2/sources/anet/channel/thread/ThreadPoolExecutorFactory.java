package anet.channel.thread;

import anet.channel.util.ALog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ThreadPoolExecutorFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ScheduledThreadPoolExecutor f1737a = new ScheduledThreadPoolExecutor(1, new b("AWCN Scheduler"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadPoolExecutor f1738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ThreadPoolExecutor f1739c;
    private static ThreadPoolExecutor d;
    private static ThreadPoolExecutor e;
    private static ThreadPoolExecutor f;
    private static ThreadPoolExecutor g;
    private static ThreadPoolExecutor h;

    public static class Priority {
        public static int HIGH = 0;
        public static int LOW = 9;
        public static int NORMAL = 1;
    }

    static class a implements Comparable<a>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Runnable f1740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f1742c;

        public a(Runnable runnable, int i) {
            this.f1740a = null;
            this.f1741b = 0;
            this.f1742c = System.currentTimeMillis();
            this.f1740a = runnable;
            this.f1741b = i;
            this.f1742c = System.currentTimeMillis();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int i = this.f1741b;
            int i2 = aVar.f1741b;
            return i != i2 ? i - i2 : (int) (aVar.f1742c - this.f1742c);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1740a.run();
        }
    }

    private static class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        AtomicInteger f1743a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1744b;

        b(String str) {
            this.f1744b = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f1744b + this.f1743a.incrementAndGet());
            ALog.i("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f1738b = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(H)"));
        f1739c = new anet.channel.thread.a(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new b("AWCN Worker(M)"));
        d = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(L)"));
        e = new ThreadPoolExecutor(32, 32, 60L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Worker(Backup)"));
        f = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Detector"));
        g = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new b("AWCN HR"));
        h = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new b("AWCN Cookie"));
        f1738b.allowCoreThreadTimeOut(true);
        f1739c.allowCoreThreadTimeOut(true);
        d.allowCoreThreadTimeOut(true);
        e.allowCoreThreadTimeOut(true);
        f.allowCoreThreadTimeOut(true);
        g.allowCoreThreadTimeOut(true);
        h.allowCoreThreadTimeOut(true);
    }

    public static void removeScheduleTask(Runnable runnable) {
        f1737a.remove(runnable);
    }

    public static synchronized void setNormalExecutorPoolSize(int i) {
        if (i < 6) {
            i = 6;
        }
        f1739c.setCorePoolSize(i);
        f1739c.setMaximumPoolSize(i);
    }

    public static Future<?> submitBackupTask(Runnable runnable) {
        return e.submit(runnable);
    }

    public static Future<?> submitCookieMonitor(Runnable runnable) {
        return h.submit(runnable);
    }

    public static Future<?> submitDetectTask(Runnable runnable) {
        return f.submit(runnable);
    }

    public static Future<?> submitHRTask(Runnable runnable) {
        return g.submit(runnable);
    }

    public static Future<?> submitPriorityTask(Runnable runnable, int i) {
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.ThreadPoolExecutorFactory", "submit priority task", null, RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(i));
        }
        if (i < Priority.HIGH || i > Priority.LOW) {
            i = Priority.LOW;
        }
        return i == Priority.HIGH ? f1738b.submit(runnable) : i == Priority.LOW ? d.submit(runnable) : f1739c.submit(new a(runnable, i));
    }

    public static Future<?> submitScheduledTask(Runnable runnable) {
        return f1737a.submit(runnable);
    }

    public static Future<?> submitScheduledTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return f1737a.schedule(runnable, j, timeUnit);
    }
}
