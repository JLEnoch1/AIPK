package com.bytedance.j.cw.j.xt;

import com.bytedance.j.cw.j.xt.xt;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static final int cw;
    private static final int j;
    private static final PriorityBlockingQueue<Runnable> r;
    private static final PriorityBlockingQueue<Runnable> up;
    private static final int xt;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        j = iAvailableProcessors;
        xt = (iAvailableProcessors / 2) + 1 < 4 ? 4 : (iAvailableProcessors / 2) + 1;
        cw = (iAvailableProcessors / 2) + 1 >= 4 ? (iAvailableProcessors / 2) + 1 : 4;
        r = new PriorityBlockingQueue<>();
        up = new PriorityBlockingQueue<>();
    }

    public static ScheduledExecutorService cw() {
        return com.bytedance.sdk.component.oq.cw.cw(new r(xt.j.LOW, "tt-delay-thread-"));
    }

    public static ThreadPoolExecutor j() {
        int i = xt;
        return new com.bytedance.sdk.component.oq.r.r(i, i, 1L, TimeUnit.SECONDS, r, new r(xt.j.NORMAL, "tt-api-thread-"));
    }

    public static ThreadPoolExecutor xt() {
        int i = cw;
        return new com.bytedance.sdk.component.oq.r.r(i, i, 1L, TimeUnit.SECONDS, up, new r(xt.j.NORMAL, "tt-default-thread-"));
    }
}
