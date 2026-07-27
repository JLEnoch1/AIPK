package com.bytedance.sdk.component.oq;

import java.lang.reflect.Field;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class up {
    public static ThreadGroup xt() {
        try {
            Field declaredField = ThreadGroup.class.getDeclaredField("systemThreadGroup");
            declaredField.setAccessible(true);
            return (ThreadGroup) declaredField.get(ThreadGroup.class);
        } catch (Exception e) {
            j(e);
            return null;
        }
    }

    private static void j(Throwable th) {
        th.getMessage();
    }

    public static int j() {
        ThreadGroup threadGroupXt = xt();
        if (threadGroupXt == null) {
            return 0;
        }
        int iActiveCount = threadGroupXt.activeCount();
        try {
            return threadGroupXt.enumerate(new Thread[(iActiveCount / 2) + iActiveCount]);
        } catch (Throwable unused) {
            return iActiveCount;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.setKeepAliveTime(1L, TimeUnit.MILLISECONDS);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            j(e);
        }
        BlockingQueue<Runnable> queue = threadPoolExecutor.getQueue();
        while (true) {
            if (queue != null) {
                try {
                    if (queue.size() > 0) {
                        while (true) {
                            Runnable runnablePoll = queue.poll(0L, TimeUnit.MILLISECONDS);
                            if (runnablePoll == null) {
                                break;
                            } else {
                                runnablePoll.run();
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (threadPoolExecutor.getActiveCount() == 0) {
                threadPoolExecutor.shutdown();
                return;
            }
            Thread.sleep(1000L);
        }
    }

    public static void j(ExecutorService executorService, final ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            try {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                threadPoolExecutor.setKeepAliveTime(2L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                j(e);
            }
            executorService.execute(new Runnable() { // from class: com.bytedance.sdk.component.oq.up.1
                @Override // java.lang.Runnable
                public void run() {
                    up.xt(threadPoolExecutor);
                }
            });
        }
    }
}
