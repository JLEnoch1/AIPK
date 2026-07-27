package com.bytedance.j.xt.m;

import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements Runnable {
    private final long cw;
    private Handler j;
    private final long xt;

    j(Handler handler, long j, long j2) {
        this.j = handler;
        this.xt = j;
        this.cw = j2;
    }

    long cw() {
        return this.cw;
    }

    void j() {
        if (xt() > 0) {
            this.j.postDelayed(this, xt());
        } else {
            this.j.post(this);
        }
    }

    long xt() {
        return this.xt;
    }

    void j(long j) {
        if (j > 0) {
            this.j.postDelayed(this, j);
        } else {
            this.j.post(this);
        }
    }
}
