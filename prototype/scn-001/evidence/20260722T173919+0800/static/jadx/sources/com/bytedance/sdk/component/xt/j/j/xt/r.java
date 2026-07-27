package com.bytedance.sdk.component.xt.j.j.xt;

import com.bytedance.sdk.component.xt.j.j.xt.j;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class r extends com.bytedance.sdk.component.xt.j.r {
    private ExecutorService j;
    private final Deque<j.C0302j> xt = new ArrayDeque();
    private final Deque<j.C0302j> cw = new ArrayDeque();
    private final Deque<j> r = new ArrayDeque();
    private AtomicInteger up = new AtomicInteger(64);

    public r() {
        if (this.j == null) {
            this.j = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.xt.j.j.xt.r.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(runnable, "systemHttp Dispatcher");
                    cwVar.setDaemon(false);
                    cwVar.setPriority(10);
                    return cwVar;
                }
            });
        }
    }

    private void cw() {
        if (this.cw.size() < j() && !this.xt.isEmpty()) {
            Iterator<j.C0302j> it = this.xt.iterator();
            while (it.hasNext()) {
                j.C0302j next = it.next();
                it.remove();
                this.cw.add(next);
                if (next != null) {
                    next.j();
                }
                xt().submit(next);
                if (this.cw.size() >= j()) {
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.r
    public void j(int i) {
        this.up.set(i);
    }

    @Override // com.bytedance.sdk.component.xt.j.r
    public ExecutorService xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.xt.j.r
    public void xt(int i) {
    }

    @Override // com.bytedance.sdk.component.xt.j.r
    public int j() {
        return this.up.get();
    }

    void xt(j.C0302j c0302j) {
        j(this.cw, c0302j, true);
    }

    public synchronized void j(j.C0302j c0302j) {
        try {
            if (this.cw.size() < j()) {
                this.cw.add(c0302j);
                if (c0302j != null) {
                    c0302j.j();
                }
                xt().submit(c0302j);
                return;
            }
            this.xt.add(c0302j);
        } catch (Throwable unused) {
        }
    }

    void xt(j jVar) {
        j(this.r, jVar, false);
    }

    synchronized void j(j jVar) {
        this.r.add(jVar);
    }

    private <T> void j(Deque<T> deque, T t, boolean z) {
        synchronized (this) {
            deque.remove(t);
            if (z) {
                cw();
            }
        }
    }
}
