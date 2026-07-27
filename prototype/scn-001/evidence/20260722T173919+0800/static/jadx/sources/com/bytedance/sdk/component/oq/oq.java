package com.bytedance.sdk.component.oq;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class oq implements ThreadFactory {
    private int cw;
    public final String j;
    private final AtomicInteger r;
    private final ThreadGroup xt;

    public oq(String str) {
        this(5, str);
    }

    protected Thread j(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new com.bytedance.sdk.component.oq.r.cw(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadJ = j(this.xt, runnable, this.j + HXBridgeUtil.UNDERLINE_STR + this.r.getAndIncrement());
        if (threadJ.isDaemon()) {
            threadJ.setDaemon(false);
        }
        int i = this.cw;
        if (i > 10) {
            this.cw = 10;
        } else if (i <= 0) {
            this.cw = 1;
        }
        threadJ.setPriority(this.cw);
        return threadJ;
    }

    public oq(int i, String str) {
        this.r = new AtomicInteger(1);
        this.cw = i;
        this.xt = new ThreadGroup("csj_g_" + str);
        StringBuilder sb = new StringBuilder("csj_");
        sb.append(qv.xt.m() ? "p" : "");
        sb.append(str);
        this.j = sb.toString();
    }
}
