package xyz.adscope.common.tool.thread;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class CommonThreadFactory implements ThreadFactory {
    private static final AtomicInteger e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadGroup f28217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f28218b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28219c;
    private final int d;

    CommonThreadFactory(int i, String str) {
        this.d = i;
        SecurityManager securityManager = System.getSecurityManager();
        this.f28217a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        if (TextUtils.isEmpty(str)) {
            this.f28219c = "common-adsdk-background-" + e.getAndIncrement() + "-thread-";
            return;
        }
        this.f28219c = str + e.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f28217a, runnable, this.f28219c + this.f28218b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (this.d == 1) {
            thread.setPriority(1);
        } else if (thread.getPriority() != 5) {
            thread.setPriority(3);
        } else {
            thread.setPriority(5);
        }
        return thread;
    }
}
