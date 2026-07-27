package com.ss.android.socialbase.downloader.ws;

import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class j implements ThreadFactory {
    private final boolean cw;
    private final String j;
    private final AtomicInteger xt;

    public j(String str) {
        this(str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(runnable, this.j + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.xt.incrementAndGet());
        if (!this.cw) {
            if (cwVar.isDaemon()) {
                cwVar.setDaemon(false);
            }
            if (cwVar.getPriority() != 5) {
                cwVar.setPriority(5);
            }
        }
        return cwVar;
    }

    public j(String str, boolean z) {
        this.xt = new AtomicInteger();
        this.j = str;
        this.cw = z;
    }
}
