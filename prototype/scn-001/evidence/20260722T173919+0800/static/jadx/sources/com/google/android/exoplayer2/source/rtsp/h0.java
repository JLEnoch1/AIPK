package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.t;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.common.primitives.Ints;
import defpackage.mf;
import defpackage.p54;
import defpackage.w70;
import defpackage.xz3;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class h0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UdpDataSource f9909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private h0 f9910b;

    public h0(long j) {
        this.f9909a = new UdpDataSource(2000, Ints.d(j));
    }

    @Override // defpackage.x70
    public long a(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        return this.f9909a.a(aVar);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    public String b() {
        int localPort = getLocalPort();
        mf.g(localPort != -1);
        return p54.C("RTP/AVP;unicast;client_port=%d-%d", Integer.valueOf(localPort), Integer.valueOf(localPort + 1));
    }

    @Override // defpackage.x70
    public void close() {
        this.f9909a.close();
        h0 h0Var = this.f9910b;
        if (h0Var != null) {
            h0Var.close();
        }
    }

    @Override // defpackage.x70
    public /* synthetic */ Map d() {
        return w70.a(this);
    }

    @Override // defpackage.x70
    public void g(xz3 xz3Var) {
        this.f9909a.g(xz3Var);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    public int getLocalPort() {
        int localPort = this.f9909a.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // defpackage.x70
    @Nullable
    public Uri getUri() {
        return this.f9909a.getUri();
    }

    public void h(h0 h0Var) {
        mf.a(this != h0Var);
        this.f9910b = h0Var;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b
    @Nullable
    public t.b j() {
        return null;
    }

    @Override // defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f9909a.read(bArr, i, i2);
        } catch (UdpDataSource.UdpDataSourceException e) {
            if (e.reason == 2002) {
                return -1;
            }
            throw e;
        }
    }
}
