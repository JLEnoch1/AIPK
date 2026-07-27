package com.bytedance.sdk.component.tl.xt.r.xt;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private int j;
    private int xt;

    j(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.j = i;
        this.xt = i2;
    }

    public static j cw() {
        return new j(1, 100, 172800000L);
    }

    public int j() {
        return this.j;
    }

    public int xt() {
        return this.xt;
    }

    public static j j(int i, int i2) {
        return new j(i, i2, 172800000L);
    }

    public static j j(int i, int i2, long j) {
        return new j(i, i2, j);
    }
}
