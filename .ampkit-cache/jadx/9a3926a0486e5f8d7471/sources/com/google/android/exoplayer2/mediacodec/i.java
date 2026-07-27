package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public class i extends com.google.android.exoplayer2.decoder.i {
    public final j codecInfo;
    public final String diagnosticInfo;

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Throwable th, j jVar) {
        String strValueOf = String.valueOf(jVar == null ? null : jVar.f3989a);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), th);
        this.codecInfo = jVar;
        this.diagnosticInfo = s0.f4801a >= 21 ? getDiagnosticInfoV21(th) : null;
    }

    private static String getDiagnosticInfoV21(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
