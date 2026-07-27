package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.b;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.mediacodec.q;
import defpackage.eb2;
import defpackage.p54;
import defpackage.yy1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9546a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9547b;

    @Override // com.google.android.exoplayer2.mediacodec.j.b
    public j a(j.a aVar) throws IOException {
        int i;
        int i2 = p54.f25124a;
        if (i2 < 23 || ((i = this.f9546a) != 1 && (i != 0 || i2 < 31))) {
            return new q.b().a(aVar);
        }
        int iK = eb2.k(aVar.f9553c.l);
        yy1.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + p54.m0(iK));
        return new b.C0426b(iK, this.f9547b).a(aVar);
    }
}
