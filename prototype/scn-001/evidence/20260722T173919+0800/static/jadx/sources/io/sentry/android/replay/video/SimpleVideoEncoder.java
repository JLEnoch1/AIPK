package io.sentry.android.replay.video;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import defpackage.c31;
import defpackage.ce0;
import defpackage.ed2;
import defpackage.k34;
import defpackage.pn1;
import defpackage.ut1;
import defpackage.xl3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(boolean r9) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.video.SimpleVideoEncoder.a(boolean):void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.graphics.Bitmap r6) {
        /*
            r5 = this;
            java.lang.String r0 = "image"
            defpackage.pn1.f(r6, r0)
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "MANUFACTURER"
            defpackage.pn1.e(r0, r1)
            java.lang.String r2 = "xiaomi"
            r3 = 1
            boolean r2 = kotlin.text.h.B(r0, r2, r3)
            r4 = 0
            if (r2 != 0) goto L2b
            defpackage.pn1.e(r0, r1)
            java.lang.String r1 = "motorola"
            boolean r0 = kotlin.text.h.B(r0, r1, r3)
            if (r0 == 0) goto L22
            goto L2b
        L22:
            android.view.Surface r0 = r5.i
            if (r0 == 0) goto L34
            android.graphics.Canvas r0 = defpackage.dx2.a(r0)
            goto L35
        L2b:
            android.view.Surface r0 = r5.i
            if (r0 == 0) goto L34
            android.graphics.Canvas r0 = r0.lockCanvas(r4)
            goto L35
        L34:
            r0 = r4
        L35:
            if (r0 == 0) goto L3b
            r1 = 0
            r0.drawBitmap(r6, r1, r1, r4)
        L3b:
            android.view.Surface r6 = r5.i
            if (r6 == 0) goto L42
            r6.unlockCanvasAndPost(r0)
        L42:
            r6 = 0
            r5.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.video.SimpleVideoEncoder.b(android.graphics.Bitmap):void");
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
