package com.bytedance.sdk.component.m.j;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class j implements ThreadFactory {
    private final ThreadGroup j;
    private final AtomicInteger xt = new AtomicInteger(1);

    public j(String str) {
        this.j = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(this.j, runnable, "tt_img_" + this.xt.getAndIncrement());
        if (cwVar.isDaemon()) {
            cwVar.setDaemon(false);
        }
        return cwVar;
    }
}
