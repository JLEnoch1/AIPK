package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.t;
import defpackage.mf;
import defpackage.p54;
import defpackage.rk;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class f0 extends rk implements b, t.b {
    private final LinkedBlockingQueue<byte[]> e;
    private final long f;
    private byte[] g;
    private int h;

    public f0(long j) {
        super(true);
        this.f = j;
        this.e = new LinkedBlockingQueue<>();
        this.g = new byte[0];
        this.h = -1;
    }

    @Override // defpackage.x70
    public long a(com.google.android.exoplayer2.upstream.a aVar) {
        this.h = aVar.f10131a.getPort();
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    public String b() {
        mf.g(this.h != -1);
        return p54.C("RTP/AVP/TCP;unicast;interleaved=%d-%d", Integer.valueOf(this.h), Integer.valueOf(this.h + 1));
    }

    @Override // defpackage.x70
    public void close() {
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    public int getLocalPort() {
        return this.h;
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.t.b
    public void h(byte[] bArr) {
        this.e.add(bArr);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    public t.b j() {
        return this;
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int iMin = Math.min(i2, this.g.length);
        System.arraycopy(this.g, 0, bArr, i, iMin);
        int i3 = iMin + 0;
        byte[] bArr2 = this.g;
        this.g = Arrays.copyOfRange(bArr2, iMin, bArr2.length);
        if (i3 == i2) {
            return i3;
        }
        try {
            byte[] bArrPoll = this.e.poll(this.f, TimeUnit.MILLISECONDS);
            if (bArrPoll == null) {
                return -1;
            }
            int iMin2 = Math.min(i2 - i3, bArrPoll.length);
            System.arraycopy(bArrPoll, 0, bArr, i + i3, iMin2);
            if (iMin2 < bArrPoll.length) {
                this.g = Arrays.copyOfRange(bArrPoll, iMin2, bArrPoll.length);
            }
            return i3 + iMin2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }
}
