package io.sentry.android.replay.video;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.view.Surface;
import defpackage.c31;
import defpackage.ce0;
import defpackage.ed2;
import defpackage.k34;
import defpackage.mf1;
import defpackage.pn1;
import defpackage.ut1;
import defpackage.xl3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.nio.ByteBuffer;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class SimpleVideoEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ed2 f22600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c31<k34> f22601c;
    private final ut1 d;
    private final MediaCodec e;
    private final ut1 f;
    private final MediaCodec.BufferInfo g;
    private final xl3 h;
    private Surface i;

    public SimpleVideoEncoder(SentryOptions sentryOptions, ed2 ed2Var, c31<k34> c31Var) {
        pn1.f(sentryOptions, "options");
        pn1.f(ed2Var, "muxerConfig");
        this.f22599a = sentryOptions;
        this.f22600b = ed2Var;
        this.f22601c = c31Var;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = b.b(lazyThreadSafetyMode, new c31<Boolean>() { // from class: io.sentry.android.replay.video.SimpleVideoEncoder$hasExynosCodec$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Boolean invoke() {
                boolean z = false;
                MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                pn1.e(codecInfos, "MediaCodecList(MediaCode…)\n            .codecInfos");
                int length = codecInfos.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String name = codecInfos[i].getName();
                    pn1.e(name, "it.name");
                    if (StringsKt__StringsKt.C(name, "c2.exynos", false, 2, null)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                return Boolean.valueOf(z);
            }
        });
        MediaCodec mediaCodecCreateByCodecName = d() ? MediaCodec.createByCodecName("c2.android.avc.encoder") : MediaCodec.createEncoderByType(ed2Var.d());
        pn1.e(mediaCodecCreateByCodecName, "if (hasExynosCodec) {\n  …onfig.mimeType)\n        }");
        this.e = mediaCodecCreateByCodecName;
        this.f = b.b(lazyThreadSafetyMode, new c31<MediaFormat>() { // from class: io.sentry.android.replay.video.SimpleVideoEncoder$mediaFormat$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final MediaFormat invoke() {
                int iA = this.this$0.g().a();
                try {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = this.this$0.e().getCodecInfo().getCapabilitiesForType(this.this$0.g().d()).getVideoCapabilities();
                    if (!videoCapabilities.getBitrateRange().contains(Integer.valueOf(iA))) {
                        this.this$0.h().getLogger().c(SentryLevel.DEBUG, "Encoder doesn't support the provided bitRate: " + iA + ", the value will be clamped to the closest one", new Object[0]);
                        Object objClamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(iA));
                        pn1.e(objClamp, "videoCapabilities.bitrateRange.clamp(bitRate)");
                        iA = ((Number) objClamp).intValue();
                    }
                } catch (Throwable th) {
                    this.this$0.h().getLogger().b(SentryLevel.DEBUG, "Could not retrieve MediaCodec info", th);
                }
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.this$0.g().d(), this.this$0.g().f(), this.this$0.g().e());
                pn1.e(mediaFormatCreateVideoFormat, "createVideoFormat(\n     …recordingHeight\n        )");
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                mediaFormatCreateVideoFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_BIT_RATE, iA);
                mediaFormatCreateVideoFormat.setFloat("frame-rate", this.this$0.g().c());
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 6);
                return mediaFormatCreateVideoFormat;
            }
        });
        this.g = new MediaCodec.BufferInfo();
        String absolutePath = ed2Var.b().getAbsolutePath();
        pn1.e(absolutePath, "muxerConfig.file.absolutePath");
        this.h = new xl3(absolutePath, ed2Var.c());
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x017e, code lost:
    
        throw new java.lang.RuntimeException("encoderOutputBuffer " + r1 + " was null");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(boolean z) {
        ByteBuffer byteBuffer;
        mf1 logger = this.f22599a.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "[Encoder]: drainCodec(" + z + ')', new Object[0]);
        if (z) {
            this.f22599a.getLogger().c(sentryLevel, "[Encoder]: sending EOS to encoder", new Object[0]);
            this.e.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = this.e.getOutputBuffers();
        while (true) {
            int iDequeueOutputBuffer = this.e.dequeueOutputBuffer(this.g, 100000L);
            if (iDequeueOutputBuffer == -1) {
                if (!z) {
                    return;
                } else {
                    this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            } else if (iDequeueOutputBuffer == -3) {
                outputBuffers = this.e.getOutputBuffers();
            } else if (iDequeueOutputBuffer == -2) {
                if (this.h.b()) {
                    throw new RuntimeException("format changed twice");
                }
                MediaFormat outputFormat = this.e.getOutputFormat();
                pn1.e(outputFormat, "mediaCodec.outputFormat");
                this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                this.h.e(outputFormat);
            } else if (iDequeueOutputBuffer < 0) {
                this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer, new Object[0]);
            } else {
                if (outputBuffers == null || (byteBuffer = outputBuffers[iDequeueOutputBuffer]) == null) {
                    break;
                }
                if ((this.g.flags & 2) != 0) {
                    this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                    this.g.size = 0;
                }
                if (this.g.size != 0) {
                    if (!this.h.b()) {
                        throw new RuntimeException("muxer hasn't started");
                    }
                    this.h.c(byteBuffer, this.g);
                    this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: sent " + this.g.size + " bytes to muxer", new Object[0]);
                }
                this.e.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.g.flags & 4) != 0) {
                    if (z) {
                        this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                        return;
                    } else {
                        this.f22599a.getLogger().c(SentryLevel.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                        return;
                    }
                }
            }
        }
    }

    private final boolean d() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    private final MediaFormat f() {
        return (MediaFormat) this.f.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Bitmap bitmap) {
        Canvas canvasLockCanvas;
        pn1.f(bitmap, "image");
        String str = Build.MANUFACTURER;
        pn1.e(str, "MANUFACTURER");
        if (!StringsKt__StringsKt.B(str, "xiaomi", true)) {
            pn1.e(str, "MANUFACTURER");
            if (StringsKt__StringsKt.B(str, "motorola", true)) {
                Surface surface = this.i;
                canvasLockCanvas = surface != null ? surface.lockCanvas(null) : null;
            } else {
                Surface surface2 = this.i;
                if (surface2 != null) {
                    canvasLockCanvas = surface2.lockHardwareCanvas();
                }
            }
        }
        if (canvasLockCanvas != null) {
            canvasLockCanvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Surface surface3 = this.i;
        if (surface3 != null) {
            surface3.unlockCanvasAndPost(canvasLockCanvas);
        }
        a(false);
    }

    public final long c() {
        return this.h.a();
    }

    public final MediaCodec e() {
        return this.e;
    }

    public final ed2 g() {
        return this.f22600b;
    }

    public final SentryOptions h() {
        return this.f22599a;
    }

    public final void i() {
        try {
            c31<k34> c31Var = this.f22601c;
            if (c31Var != null) {
                c31Var.invoke();
            }
            a(true);
            this.e.stop();
            this.e.release();
            Surface surface = this.i;
            if (surface != null) {
                surface.release();
            }
            this.h.d();
        } catch (Throwable th) {
            this.f22599a.getLogger().b(SentryLevel.DEBUG, "Failed to properly release video encoder", th);
        }
    }

    public final void j() {
        this.e.configure(f(), (Surface) null, (MediaCrypto) null, 1);
        this.i = this.e.createInputSurface();
        this.e.start();
        a(false);
    }

    public /* synthetic */ SimpleVideoEncoder(SentryOptions sentryOptions, ed2 ed2Var, c31 c31Var, int i, ce0 ce0Var) {
        this(sentryOptions, ed2Var, (i & 4) != 0 ? null : c31Var);
    }
}
