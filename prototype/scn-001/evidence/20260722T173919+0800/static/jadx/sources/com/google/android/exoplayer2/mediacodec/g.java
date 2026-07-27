package com.google.android.exoplayer2.mediacodec;

import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.v0;
import defpackage.mf;
import defpackage.nc2;
import defpackage.yy1;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9545c;

    g() {
    }

    private long a(long j) {
        return this.f9543a + Math.max(0L, ((this.f9544b - 529) * C.MICROS_PER_SECOND) / j);
    }

    public long b(v0 v0Var) {
        return a(v0Var.z);
    }

    public void c() {
        this.f9543a = 0L;
        this.f9544b = 0L;
        this.f9545c = false;
    }

    public long d(v0 v0Var, DecoderInputBuffer decoderInputBuffer) {
        if (this.f9544b == 0) {
            this.f9543a = decoderInputBuffer.e;
        }
        if (this.f9545c) {
            return decoderInputBuffer.e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) mf.e(decoderInputBuffer.f9360c);
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i = (i << 8) | (byteBuffer.get(i2) & 255);
        }
        int iM = nc2.m(i);
        if (iM != -1) {
            long jA = a(v0Var.z);
            this.f9544b += (long) iM;
            return jA;
        }
        this.f9545c = true;
        this.f9544b = 0L;
        this.f9543a = decoderInputBuffer.e;
        yy1.i("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return decoderInputBuffer.e;
    }
}
