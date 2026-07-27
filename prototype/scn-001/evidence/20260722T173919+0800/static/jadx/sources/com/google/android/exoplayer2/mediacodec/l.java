package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f9557a = new l() { // from class: n22
        @Override // com.google.android.exoplayer2.mediacodec.l
        public final List a(String str, boolean z, boolean z2) {
            return MediaCodecUtil.s(str, z, z2);
        }
    };

    List<k> a(String str, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException;
}
