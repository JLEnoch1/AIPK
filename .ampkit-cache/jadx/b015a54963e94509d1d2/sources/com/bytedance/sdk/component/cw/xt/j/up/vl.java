package com.bytedance.sdk.component.cw.xt.j.up;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
final class vl {
    private final CountDownLatch j = new CountDownLatch(1);
    private long xt = -1;
    private long cw = -1;

    vl() {
    }

    void cw() {
        if (this.cw == -1) {
            long j = this.xt;
            if (j != -1) {
                this.cw = j - 1;
                this.j.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    void j() {
        if (this.xt != -1) {
            throw new IllegalStateException();
        }
        this.xt = System.nanoTime();
    }

    void xt() {
        if (this.cw != -1 || this.xt == -1) {
            throw new IllegalStateException();
        }
        this.cw = System.nanoTime();
        this.j.countDown();
    }
}
