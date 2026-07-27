package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class c extends MediaCodec.Callback implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaCodec f3951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HandlerThread f3952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f3953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f3954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f3956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private IllegalStateException f3957i;

    c(MediaCodec mediaCodec, int i6) {
        this(mediaCodec, false, i6, new HandlerThread(j(i6)));
    }

    private static String j(int i6) {
        String str;
        StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecAsyncAdapter:");
        if (i6 == 1) {
            str = "Audio";
        } else if (i6 == 2) {
            str = "Video";
        } else {
            sb.append("Unknown(");
            sb.append(i6);
            str = ")";
        }
        sb.append(str);
        return sb.toString();
    }

    private boolean k() {
        return this.f3954f > 0;
    }

    private void l() {
        m();
        this.f3950b.f();
    }

    private void m() {
        IllegalStateException illegalStateException = this.f3957i;
        if (illegalStateException == null) {
            return;
        }
        this.f3957i = null;
        throw illegalStateException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f3949a) {
            o();
        }
    }

    private void o() {
        if (this.f3955g == 3) {
            return;
        }
        long j6 = this.f3954f - 1;
        this.f3954f = j6;
        if (j6 > 0) {
            return;
        }
        if (j6 < 0) {
            this.f3957i = new IllegalStateException();
            return;
        }
        this.f3950b.d();
        try {
            this.f3951c.start();
        } catch (IllegalStateException e6) {
            this.f3957i = e6;
        } catch (Exception e7) {
            this.f3957i = new IllegalStateException(e7);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void a() {
        synchronized (this.f3949a) {
            if (this.f3955g == 2) {
                this.f3956h.a();
            }
            int i6 = this.f3955g;
            if (i6 == 1 || i6 == 2) {
                this.f3952d.quit();
                this.f3950b.d();
                this.f3954f++;
            }
            this.f3955g = 3;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void b(int i6, int i7, com.google.android.exoplayer2.decoder.b bVar, long j6, int i8) {
        this.f3956h.b(i6, i7, bVar, j6, i8);
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void c(int i6, int i7, int i8, long j6, int i9) {
        this.f3956h.c(i6, i7, i8, j6, i9);
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f3949a) {
            if (k()) {
                return -1;
            }
            l();
            return this.f3950b.c(bufferInfo);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void e(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i6) {
        this.f3952d.start();
        Handler handler = new Handler(this.f3952d.getLooper());
        this.f3953e = handler;
        this.f3951c.setCallback(this, handler);
        this.f3951c.configure(mediaFormat, surface, mediaCrypto, i6);
        this.f3955g = 1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public MediaFormat f() {
        MediaFormat mediaFormatE;
        synchronized (this.f3949a) {
            mediaFormatE = this.f3950b.e();
        }
        return mediaFormatE;
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void flush() {
        synchronized (this.f3949a) {
            this.f3956h.flush();
            this.f3951c.flush();
            this.f3954f++;
            ((Handler) s0.j(this.f3953e)).post(new Runnable() { // from class: com.google.android.exoplayer2.mediacodec.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3948a.n();
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public int g() {
        synchronized (this.f3949a) {
            if (k()) {
                return -1;
            }
            l();
            return this.f3950b.b();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public MediaCodec h() {
        return this.f3951c;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f3949a) {
            this.f3950b.onError(mediaCodec, codecException);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i6) {
        synchronized (this.f3949a) {
            this.f3950b.onInputBufferAvailable(mediaCodec, i6);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i6, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f3949a) {
            this.f3950b.onOutputBufferAvailable(mediaCodec, i6, bufferInfo);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f3949a) {
            this.f3950b.onOutputFormatChanged(mediaCodec, mediaFormat);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.g
    public void start() {
        this.f3956h.start();
        this.f3951c.start();
        this.f3955g = 2;
    }

    c(MediaCodec mediaCodec, boolean z5, int i6) {
        this(mediaCodec, z5, i6, new HandlerThread(j(i6)));
    }

    c(MediaCodec mediaCodec, boolean z5, int i6, HandlerThread handlerThread) {
        this.f3949a = new Object();
        this.f3950b = new h();
        this.f3951c = mediaCodec;
        this.f3952d = handlerThread;
        this.f3956h = z5 ? new d(mediaCodec, i6) : new a0(mediaCodec);
        this.f3955g = 0;
    }
}
