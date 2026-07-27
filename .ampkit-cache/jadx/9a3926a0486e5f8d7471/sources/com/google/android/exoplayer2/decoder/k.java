package com.google.android.exoplayer2.decoder;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends com.google.android.exoplayer2.decoder.a {
    public int skippedOutputBufferCount;
    public long timeUs;

    public interface a {
        void a(k kVar);
    }

    public abstract void release();
}
