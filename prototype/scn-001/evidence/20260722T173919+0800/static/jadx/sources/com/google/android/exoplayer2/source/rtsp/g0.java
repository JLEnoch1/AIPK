package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.b;
import defpackage.aa3;
import defpackage.w93;

/* JADX INFO: loaded from: classes3.dex */
final class g0 implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9905a;

    public g0(long j) {
        this.f9905a = j;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b.a
    public b a(int i) {
        f0 f0Var = new f0(this.f9905a);
        f0Var.a(aa3.a(i * 2));
        return f0Var;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.b.a
    public /* synthetic */ b.a b() {
        return w93.a(this);
    }
}
