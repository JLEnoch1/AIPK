package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import defpackage.mf;
import defpackage.nb3;
import defpackage.w11;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class f implements nb3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f9792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9793c = -1;

    public f(i iVar, int i) {
        this.f9792b = iVar;
        this.f9791a = i;
    }

    private boolean c() {
        int i = this.f9793c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // defpackage.nb3
    public void a() throws IOException {
        int i = this.f9793c;
        if (i == -2) {
            throw new SampleQueueMappingException(this.f9792b.t().b(this.f9791a).c(0).l);
        }
        if (i == -1) {
            this.f9792b.U();
        } else if (i != -3) {
            this.f9792b.V(i);
        }
    }

    public void b() {
        mf.a(this.f9793c == -1);
        this.f9793c = this.f9792b.y(this.f9791a);
    }

    public void d() {
        if (this.f9793c != -1) {
            this.f9792b.p0(this.f9791a);
            this.f9793c = -1;
        }
    }

    @Override // defpackage.nb3
    public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
        if (this.f9793c == -3) {
            decoderInputBuffer.f(4);
            return -4;
        }
        if (c()) {
            return this.f9792b.e0(this.f9793c, w11Var, decoderInputBuffer, i);
        }
        return -3;
    }

    @Override // defpackage.nb3
    public boolean isReady() {
        return this.f9793c == -3 || (c() && this.f9792b.Q(this.f9793c));
    }

    @Override // defpackage.nb3
    public int p(long j) {
        if (c()) {
            return this.f9792b.o0(this.f9793c, j);
        }
        return 0;
    }
}
