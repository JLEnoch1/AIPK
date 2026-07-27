package xyz.adscope.amps.tool.thread;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSThreadFactory implements ThreadFactory {
    private static final AtomicInteger threadNum = new AtomicInteger(1);
    private final AtomicInteger NEW_NUM = new AtomicInteger(1);
    private final int priority;
    private final ThreadGroup threadGroup;
    private final String threadName;

    AMPSThreadFactory(int i, String str) {
        this.priority = i;
        SecurityManager securityManager = System.getSecurityManager();
        this.threadGroup = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        if (TextUtils.isEmpty(str)) {
            this.threadName = "amps-adsdk-background-" + threadNum.getAndIncrement() + "-thread-";
            return;
        }
        this.threadName = str + threadNum.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.threadGroup, runnable, this.threadName + this.NEW_NUM.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (this.priority == 1) {
            thread.setPriority(1);
        } else if (thread.getPriority() != 5) {
            thread.setPriority(3);
        } else {
            thread.setPriority(5);
        }
        return thread;
    }
}
