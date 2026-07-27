package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class sf3 implements gg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f26177a;

    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26178a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryExecutorServiceThreadFactory-");
            int i = this.f26178a;
            this.f26178a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    sf3(ScheduledExecutorService scheduledExecutorService) {
        this.f26177a = scheduledExecutorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[Catch: all -> 0x002e, DONT_GENERATE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:7:0x0010, B:9:0x001a, B:11:0x0020, B:12:0x002c), top: B:19:0x0003, inners: #0 }] */
    @Override // defpackage.gg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r4) {
        /*
            r3 = this;
            java.util.concurrent.ScheduledExecutorService r0 = r3.f26177a
            monitor-enter(r0)
            java.util.concurrent.ScheduledExecutorService r1 = r3.f26177a     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r1.isShutdown()     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L2c
            java.util.concurrent.ScheduledExecutorService r1 = r3.f26177a     // Catch: java.lang.Throwable -> L2e
            r1.shutdown()     // Catch: java.lang.Throwable -> L2e
            java.util.concurrent.ScheduledExecutorService r1 = r3.f26177a     // Catch: java.lang.InterruptedException -> L20 java.lang.Throwable -> L2e
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L20 java.lang.Throwable -> L2e
            boolean r4 = r1.awaitTermination(r4, r2)     // Catch: java.lang.InterruptedException -> L20 java.lang.Throwable -> L2e
            if (r4 != 0) goto L2c
            java.util.concurrent.ScheduledExecutorService r4 = r3.f26177a     // Catch: java.lang.InterruptedException -> L20 java.lang.Throwable -> L2e
            r4.shutdownNow()     // Catch: java.lang.InterruptedException -> L20 java.lang.Throwable -> L2e
            goto L2c
        L20:
            java.util.concurrent.ScheduledExecutorService r4 = r3.f26177a     // Catch: java.lang.Throwable -> L2e
            r4.shutdownNow()     // Catch: java.lang.Throwable -> L2e
            java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2e
            r4.interrupt()     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            return
        L2e:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf3.a(long):void");
    }

    @Override // defpackage.gg1
    public Future<?> b(Runnable runnable, long j) {
        return this.f26177a.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // defpackage.gg1
    public boolean isClosed() {
        boolean zIsShutdown;
        synchronized (this.f26177a) {
            zIsShutdown = this.f26177a.isShutdown();
        }
        return zIsShutdown;
    }

    @Override // defpackage.gg1
    public Future<?> submit(Runnable runnable) {
        return this.f26177a.submit(runnable);
    }

    public sf3() {
        this(Executors.newSingleThreadScheduledExecutor(new b()));
    }
}
