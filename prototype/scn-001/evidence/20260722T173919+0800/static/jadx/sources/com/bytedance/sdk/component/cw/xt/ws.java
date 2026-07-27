package com.bytedance.sdk.component.cw.xt;

import com.bytedance.sdk.component.cw.xt.ch;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class ws {
    private Runnable cw;
    private String r;
    private ExecutorService up;
    private int j = 64;
    private int xt = 5;
    private final Deque<ch.j> m = new ArrayDeque();
    private final Deque<ch.j> ae = new ArrayDeque();
    private final Deque<ch> tl = new ArrayDeque();

    public ws() {
    }

    private void cw() {
        if (this.ae.size() < this.j && !this.m.isEmpty()) {
            Iterator<ch.j> it = this.m.iterator();
            while (it.hasNext()) {
                ch.j next = it.next();
                if (cw(next) < this.xt) {
                    it.remove();
                    this.ae.add(next);
                    if (next != null) {
                        next.xt();
                    }
                    j().execute(next);
                }
                if (this.ae.size() >= this.j) {
                    return;
                }
            }
        }
    }

    public synchronized ExecutorService j() {
        if (this.up == null) {
            String str = this.r;
            this.up = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), com.bytedance.sdk.component.cw.xt.j.cw.j((str == null || str.length() == 0) ? "net" : this.r, false));
        }
        return this.up;
    }

    public synchronized void xt(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
        this.xt = i;
        cw();
    }

    void xt(ch.j jVar) {
        j(this.ae, jVar, true);
    }

    public synchronized void j(int i) {
        if (i > 0) {
            this.j = i;
            cw();
        } else {
            throw new IllegalArgumentException("max < 1: ".concat(String.valueOf(i)));
        }
    }

    void xt(ch chVar) {
        j(this.tl, chVar, false);
    }

    public ws(String str) {
        this.r = str;
    }

    public synchronized int xt() {
        return this.ae.size() + this.tl.size();
    }

    synchronized void j(ch.j jVar) {
        try {
            if (this.ae.size() < this.j && cw(jVar) < this.xt) {
                this.ae.add(jVar);
                if (jVar != null) {
                    jVar.xt();
                }
                j().execute(jVar);
                return;
            }
            this.m.add(jVar);
        } catch (Throwable unused) {
        }
    }

    private int cw(ch.j jVar) {
        Iterator<ch.j> it = this.ae.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().j().equals(jVar.j())) {
                i++;
            }
        }
        return i;
    }

    synchronized void j(ch chVar) {
        this.tl.add(chVar);
    }

    private <T> void j(Deque<T> deque, T t, boolean z) {
        int iXt;
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                if (z) {
                    cw();
                }
                iXt = xt();
                runnable = this.cw;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (iXt != 0 || runnable == null) {
            return;
        }
        runnable.run();
    }
}
