package com.bytedance.sdk.component.oq.j;

import com.bytedance.sdk.component.oq.oq;
import com.bytedance.sdk.component.oq.qv;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class r implements ThreadFactory {
    private final ThreadFactory j;
    private final int xt;

    public r(ThreadFactory threadFactory, int i) {
        if (threadFactory == null) {
            this.j = new oq("default");
        } else {
            this.j = threadFactory;
        }
        this.xt = i;
    }

    public final String j() {
        return this.j.getClass().getName();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.j.newThread(runnable);
        return xt() ? new ae(threadNewThread) : threadNewThread;
    }

    protected boolean xt() {
        return qv.xt.xt(this.xt);
    }
}
