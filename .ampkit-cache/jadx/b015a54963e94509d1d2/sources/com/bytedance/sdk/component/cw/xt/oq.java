package com.bytedance.sdk.component.cw.xt;

import android.os.Bundle;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.C;
import com.bytedance.sdk.component.cw.xt.j.xt.ae;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class oq {
    static final /* synthetic */ boolean cw = true;
    private static final Executor r = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 20, TimeUnit.SECONDS, new SynchronousQueue(), com.bytedance.sdk.component.cw.xt.j.cw.j("OkHttp ConnectionPool", true));
    private List<String> ae;
    private final Runnable g;
    final com.bytedance.sdk.component.cw.xt.j.xt.r j;
    private long m;
    private final Deque<com.bytedance.sdk.component.cw.xt.j.xt.cw> oq;
    private long tl;
    private int up;
    boolean xt;

    public oq() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    private boolean cw(com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar) {
        try {
            List<String> list = this.ae;
            if (list != null && !list.isEmpty() && cwVar.j() != null && cwVar.j().j() != null && cwVar.j().j().j() != null && cwVar.j().j().j().ae() != null) {
                String strAe = cwVar.j().j().j().ae();
                if (!TextUtils.isEmpty(strAe)) {
                    if (this.ae.contains(strAe)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void j(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.containsKey("max_idle_cnt")) {
                    int i = bundle.getInt("max_idle_cnt");
                    if (i <= 5) {
                        i = this.up;
                    }
                    this.up = i;
                }
                if (bundle.containsKey("max_idle_time")) {
                    long j = bundle.getLong("max_idle_time");
                    this.m = j > 5 ? TimeUnit.MINUTES.toNanos(j) : this.m;
                }
                if (bundle.containsKey("white_hosts") && bundle.containsKey("white_extra_idle_time")) {
                    this.ae = bundle.getStringArrayList("white_hosts");
                    long j2 = bundle.getLong("white_extra_idle_time");
                    this.tl = j2 > 0 ? TimeUnit.MINUTES.toNanos(j2) : 0L;
                }
            } catch (Throwable unused) {
            }
        }
    }

    boolean xt(com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar) {
        if (!cw && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (cwVar.j || this.up == 0) {
            this.oq.remove(cwVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public oq(int i, long j, TimeUnit timeUnit) {
        this.g = new Runnable() { // from class: com.bytedance.sdk.component.cw.xt.oq.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long j2 = oq.this.j(System.nanoTime());
                    if (j2 == -1) {
                        return;
                    }
                    if (j2 > 0) {
                        long j3 = j2 / C.MICROS_PER_SECOND;
                        long j4 = j2 - (C.MICROS_PER_SECOND * j3);
                        synchronized (oq.this) {
                            try {
                                oq.this.wait(j3, (int) j4);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.oq = new ArrayDeque();
        this.j = new com.bytedance.sdk.component.cw.xt.j.xt.r();
        this.up = i;
        this.m = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: ".concat(String.valueOf(j)));
        }
    }

    com.bytedance.sdk.component.cw.xt.j.xt.cw j(j jVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar, la laVar) {
        if (!cw && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar : this.oq) {
            if (cwVar.j(jVar, laVar)) {
                if (aeVar != null) {
                    aeVar.j(cwVar, true);
                }
                return cwVar;
            }
        }
        return null;
    }

    Socket j(j jVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar) {
        if (!cw && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        for (com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar : this.oq) {
            if (cwVar.j(jVar, null) && cwVar.up() && cwVar != aeVar.xt()) {
                return aeVar.j(cwVar);
            }
        }
        return null;
    }

    void j(com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar) {
        if (!cw && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.xt) {
            this.xt = true;
            r.execute(this.g);
        }
        this.oq.add(cwVar);
    }

    long j(long j) {
        try {
            synchronized (this) {
                com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar2 : this.oq) {
                    if (j(cwVar2, j) > 0) {
                        i2++;
                    } else {
                        i++;
                        long j3 = j - cwVar2.up;
                        com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar3 = cwVar;
                        if (this.tl > 0 && cw(cwVar2)) {
                            j3 -= this.tl;
                        }
                        if (j3 > j2) {
                            cwVar = cwVar2;
                            j2 = j3;
                        } else {
                            cwVar = cwVar3;
                        }
                    }
                }
                com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar4 = cwVar;
                long j4 = this.m;
                if (j2 < j4 && i <= this.up) {
                    if (i > 0) {
                        return j4 - j2;
                    }
                    if (i2 > 0) {
                        return j4;
                    }
                    this.xt = false;
                    com.bytedance.sdk.component.utils.vl.j("ConnectionPool", "cleanup: ");
                    return -1L;
                }
                this.oq.remove(cwVar4);
                com.bytedance.sdk.component.cw.xt.j.cw.j(cwVar4.cw());
                return 0L;
            }
        } catch (OutOfMemoryError unused) {
            return this.m;
        }
    }

    private int j(com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar, long j) {
        List<Reference<com.bytedance.sdk.component.cw.xt.j.xt.ae>> list = cwVar.r;
        int i = 0;
        while (i < list.size()) {
            Reference<com.bytedance.sdk.component.cw.xt.j.xt.ae> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j("A connection to " + cwVar.j().j().j() + " was leaked. Did you forget to close a response body?", ((ae.j) reference).j);
                list.remove(i);
                cwVar.j = true;
                if (list.isEmpty()) {
                    cwVar.up = j - this.m;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
