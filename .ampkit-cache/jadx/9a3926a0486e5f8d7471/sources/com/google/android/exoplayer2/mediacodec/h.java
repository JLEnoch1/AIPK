package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class h extends MediaCodec.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.m f3982a = new com.google.android.exoplayer2.util.m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.m f3983b = new com.google.android.exoplayer2.util.m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f3984c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f3985d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediaFormat f3986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediaFormat f3987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IllegalStateException f3988g;

    private void a(MediaFormat mediaFormat) {
        this.f3983b.a(-2);
        this.f3985d.add(mediaFormat);
    }

    public int b() {
        if (this.f3982a.d()) {
            return -1;
        }
        return this.f3982a.e();
    }

    public int c(MediaCodec.BufferInfo bufferInfo) {
        if (this.f3983b.d()) {
            return -1;
        }
        int iE = this.f3983b.e();
        if (iE >= 0) {
            MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f3984c.remove();
            bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
        } else if (iE == -2) {
            this.f3986e = (MediaFormat) this.f3985d.remove();
        }
        return iE;
    }

    public void d() {
        this.f3987f = this.f3985d.isEmpty() ? null : (MediaFormat) this.f3985d.getLast();
        this.f3982a.b();
        this.f3983b.b();
        this.f3984c.clear();
        this.f3985d.clear();
        this.f3988g = null;
    }

    public MediaFormat e() {
        MediaFormat mediaFormat = this.f3986e;
        if (mediaFormat != null) {
            return mediaFormat;
        }
        throw new IllegalStateException();
    }

    public void f() {
        IllegalStateException illegalStateException = this.f3988g;
        this.f3988g = null;
        if (illegalStateException != null) {
            throw illegalStateException;
        }
    }

    void g(IllegalStateException illegalStateException) {
        this.f3988g = illegalStateException;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        g(codecException);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i6) {
        this.f3982a.a(i6);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i6, MediaCodec.BufferInfo bufferInfo) {
        MediaFormat mediaFormat = this.f3987f;
        if (mediaFormat != null) {
            a(mediaFormat);
            this.f3987f = null;
        }
        this.f3983b.a(i6);
        this.f3984c.add(bufferInfo);
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        a(mediaFormat);
        this.f3987f = null;
    }
}
