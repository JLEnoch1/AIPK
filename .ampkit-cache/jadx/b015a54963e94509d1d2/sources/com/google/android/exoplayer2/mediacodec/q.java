package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.mediacodec.j;
import defpackage.mf;
import defpackage.ny3;
import defpackage.p54;
import defpackage.t50;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f9560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private ByteBuffer[] f9561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private ByteBuffer[] f9562c;

    public static class b implements j.b {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.mediacodec.q$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // com.google.android.exoplayer2.mediacodec.j.b
        public j a(j.a aVar) throws Throwable {
            MediaCodec mediaCodecB;
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                mediaCodecB = b(aVar);
            } catch (IOException e) {
                e = e;
            } catch (RuntimeException e2) {
                e = e2;
            }
            try {
                ny3.a("configureCodec");
                mediaCodecB.configure(aVar.f9552b, aVar.d, aVar.e, aVar.f);
                ny3.c();
                ny3.a("startCodec");
                mediaCodecB.start();
                ny3.c();
                return new q(mediaCodecB);
            } catch (IOException | RuntimeException e3) {
                e = e3;
                mediaCodec = mediaCodecB;
                if (mediaCodec != 0) {
                    mediaCodec.release();
                }
                throw e;
            }
        }

        protected MediaCodec b(j.a aVar) throws IOException {
            mf.e(aVar.f9551a);
            String str = aVar.f9551a.f9554a;
            ny3.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            ny3.c();
            return mediaCodecCreateByCodecName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(j.c cVar, MediaCodec mediaCodec, long j, long j2) {
        cVar.a(this, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void a(int i, int i2, t50 t50Var, long j, int i3) {
        this.f9560a.queueSecureInputBuffer(i, i2, t50Var.a(), j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @RequiresApi(23)
    public void b(final j.c cVar, Handler handler) {
        this.f9560a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: ur3
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                this.f26879a.p(cVar, mediaCodec, j, j2);
            }
        }, handler);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void c(int i) {
        this.f9560a.setVideoScalingMode(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @Nullable
    public ByteBuffer d(int i) {
        return p54.f25124a >= 21 ? this.f9560a.getInputBuffer(i) : ((ByteBuffer[]) p54.j(this.f9561b))[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @RequiresApi(23)
    public void e(Surface surface) {
        this.f9560a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public MediaFormat f() {
        return this.f9560a.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void flush() {
        this.f9560a.flush();
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void g(int i, int i2, int i3, long j, int i4) {
        this.f9560a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public boolean h() {
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @RequiresApi(19)
    public void i(Bundle bundle) {
        this.f9560a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @RequiresApi(21)
    public void j(int i, long j) {
        this.f9560a.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public int k() {
        return this.f9560a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public int l(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f9560a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && p54.f25124a < 21) {
                this.f9562c = this.f9560a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void m(int i, boolean z) {
        this.f9560a.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    @Nullable
    public ByteBuffer n(int i) {
        return p54.f25124a >= 21 ? this.f9560a.getOutputBuffer(i) : ((ByteBuffer[]) p54.j(this.f9562c))[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.j
    public void release() {
        this.f9561b = null;
        this.f9562c = null;
        this.f9560a.release();
    }

    private q(MediaCodec mediaCodec) {
        this.f9560a = mediaCodec;
        if (p54.f25124a < 21) {
            this.f9561b = mediaCodec.getInputBuffers();
            this.f9562c = mediaCodec.getOutputBuffers();
        }
    }
}
