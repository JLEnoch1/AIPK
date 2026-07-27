package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final h2 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(h2 h2Var, int i, long j) {
        this.timeline = h2Var;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
