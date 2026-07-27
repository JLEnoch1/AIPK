package com.bytedance.sdk.openadsdk.core.mi;

/* JADX INFO: loaded from: classes3.dex */
public enum j {
    USE_KWS(0),
    USE_ALOG(1),
    USE_PITAYA(2),
    USE_OTHER(3);

    private long m;
    private long up;

    j(int i) {
        if (i < 0 || i > 63) {
            throw new IllegalArgumentException("bit argument illegal exception,range [0,63]");
        }
        this.up = 1 << i;
        this.m = i;
    }

    public long j() {
        return this.up;
    }
}
