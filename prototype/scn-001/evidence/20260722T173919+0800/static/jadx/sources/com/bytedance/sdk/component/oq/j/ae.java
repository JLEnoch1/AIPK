package com.bytedance.sdk.component.oq.j;

import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.oq.qv;

/* JADX INFO: loaded from: classes2.dex */
public final class ae extends Thread {
    private final Thread cw;
    private volatile Thread j;
    private volatile boolean xt;

    public ae(Thread thread) {
        this.cw = thread;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        if (this.j != null) {
            this.j.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        if (this.j != null) {
            return this.j.isInterrupted();
        }
        return true;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (this.xt) {
            return;
        }
        this.xt = true;
        qv.xt.oq().execute(new com.bytedance.sdk.component.oq.cw.cw(new g(this.cw.getName()) { // from class: com.bytedance.sdk.component.oq.j.ae.1
            @Override // java.lang.Runnable
            public void run() {
                if (qv.xt.az()) {
                    ae.this.j();
                } else {
                    ae.this.xt();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        try {
            xt xtVarCw = qv.xt.cw();
            String name2 = this.cw.getName();
            if (xtVarCw != null) {
                name2 = xtVarCw.j(name2);
            }
            threadCurrentThread.setName(name2);
            this.j = threadCurrentThread;
            threadCurrentThread.setPriority(this.cw.getPriority());
            this.cw.run();
        } finally {
            threadCurrentThread.setName(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        Thread threadCurrentThread = Thread.currentThread();
        this.j = threadCurrentThread;
        threadCurrentThread.setPriority(this.cw.getPriority());
        this.cw.run();
    }
}
