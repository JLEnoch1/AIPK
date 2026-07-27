package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.b;
import defpackage.a80;
import defpackage.aa3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class i0 implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9914a;

    public i0(long j) {
        this.f9914a = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b.a
    public b a(int i) throws IOException {
        h0 h0Var = new h0(this.f9914a);
        h0 h0Var2 = new h0(this.f9914a);
        try {
            h0Var.a(aa3.a(0));
            int localPort = h0Var.getLocalPort();
            boolean z = localPort % 2 == 0;
            h0Var2.a(aa3.a(z ? localPort + 1 : localPort - 1));
            if (z) {
                h0Var.h(h0Var2);
                return h0Var;
            }
            h0Var2.h(h0Var);
            return h0Var2;
        } catch (IOException e) {
            a80.a(h0Var);
            a80.a(h0Var2);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b.a
    public b.a b() {
        return new g0(this.f9914a);
    }
}
