package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.mediacodec.b;
import com.google.android.exoplayer2.mediacodec.j;
import defpackage.dr3;
import defpackage.ny3;
import defpackage.t50;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(23)
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f9526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f9528c;
    private final boolean d;
    private boolean e;
    private int f;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.mediacodec.b$b, reason: collision with other inner class name */
    public static final class C0426b implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final dr3<HandlerThread> f9529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final dr3<HandlerThread> f9530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9531c;

        public C0426b(final int i, boolean z) {
            this(new dr3() { // from class: ng
                @Override // defpackage.dr3
                public final Object get() {
                    return b.C0426b.e(i);
                }
            }, new dr3() { // from class: og
                @Override // defpackage.dr3
                public final Object get() {
                    return b.C0426b.f(i);
                }
            }, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread e(int i) {
            return new HandlerThread(b.s(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ HandlerThread f(int i) {
            return new HandlerThread(b.t(i));
        }

        @Override // com.google.android.exoplayer2.mediacodec.j.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a(j.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            b bVar;
            String str = aVar.f9551a.f9554a;
            b bVar2 = null;
            try {
                ny3.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    bVar = new b(mediaCodecCreateByCodecName, this.f9529a.get(), this.f9530b.get(), this.f9531c);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                e = e2;
                mediaCodecCreateByCodecName = null;
            }
            try {
                ny3.c();
                bVar.v(aVar.f9552b, aVar.d, aVar.e, aVar.f);
                return bVar;
            } catch (Exception e3) {
                e = e3;
                bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.release();
                } else if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw e;
            }
        }

        @VisibleForTesting
        C0426b(dr3<HandlerThread> dr3Var, dr3<HandlerThread> dr3Var2, boolean z) {
            this.f9529a = dr3Var;
            this.f9530b = dr3Var2;
            this.f9531c = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(int i) {
        return u(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(int i) {
        return u(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String u(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(@Nullable MediaFormat mediaFormat, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i) {
        this.f9527b.h(this.f9526a);
        ny3.a("configureCodec");
        this.f9526a.configure(mediaFormat, surface, mediaCrypto, i);
        ny3.c();
        this.f9528c.q();
        ny3.a("startCodec");
        this.f9526a.start();
        ny3.c();
        this.f = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(j.c cVar, MediaCodec mediaCodec, long j, long j2) {
        cVar.a(this, j, j2);
    }

    private void x() {
        if (this.d) {
            try {
                this.f9528c.r();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void a(int i, int i2, t50 t50Var, long j, int i3) {
        this.f9528c.n(i, i2, t50Var, j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void b(final j.c cVar, Handler handler) {
        x();
        this.f9526a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: com.google.android.exoplayer2.mediacodec.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.f9524a.w(cVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void c(int i) {
        x();
        this.f9526a.setVideoScalingMode(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @Nullable
    public ByteBuffer d(int i) {
        return this.f9526a.getInputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void e(Surface surface) {
        x();
        this.f9526a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public MediaFormat f() {
        return this.f9527b.g();
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void flush() {
        this.f9528c.i();
        this.f9526a.flush();
        this.f9527b.e();
        this.f9526a.start();
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void g(int i, int i2, int i3, long j, int i4) {
        this.f9528c.m(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public boolean h() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void i(Bundle bundle) {
        x();
        this.f9526a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void j(int i, long j) {
        this.f9526a.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public int k() {
        this.f9528c.l();
        return this.f9527b.c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public int l(MediaCodec.BufferInfo bufferInfo) {
        this.f9528c.l();
        return this.f9527b.d(bufferInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void m(int i, boolean z) {
        this.f9526a.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @Nullable
    public ByteBuffer n(int i) {
        return this.f9526a.getOutputBuffer(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void release() {
        try {
            if (this.f == 1) {
                this.f9528c.p();
                this.f9527b.o();
            }
            this.f = 2;
        } finally {
            if (!this.e) {
                this.f9526a.release();
                this.e = true;
            }
        }
    }

    private b(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z) {
        this.f9526a = mediaCodec;
        this.f9527b = new e(handlerThread);
        this.f9528c = new c(mediaCodec, handlerThread2);
        this.d = z;
        this.f = 0;
    }
}
