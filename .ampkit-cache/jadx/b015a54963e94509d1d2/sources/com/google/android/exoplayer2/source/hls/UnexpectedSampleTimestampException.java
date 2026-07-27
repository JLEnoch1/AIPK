package com.google.android.exoplayer2.source.hls;

import defpackage.g22;
import defpackage.p54;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class UnexpectedSampleTimestampException extends IOException {
    public final long lastAcceptedSampleTimeUs;
    public final g22 mediaChunk;
    public final long rejectedSampleTimeUs;

    public UnexpectedSampleTimestampException(g22 g22Var, long j, long j2) {
        super("Unexpected sample timestamp: " + p54.i1(j2) + " in chunk [" + g22Var.g + ", " + g22Var.h + "]");
        this.mediaChunk = g22Var;
        this.lastAcceptedSampleTimeUs = j;
        this.rejectedSampleTimeUs = j2;
    }
}
