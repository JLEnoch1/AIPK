package com.google.android.exoplayer2.mediacodec;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class e extends com.google.android.exoplayer2.decoder.j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.exoplayer2.decoder.j f3974h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f3976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f3977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3978n;

    public e() {
        super(2);
        this.f3974h = new com.google.android.exoplayer2.decoder.j(2);
        clear();
    }

    private boolean m(com.google.android.exoplayer2.decoder.j jVar) {
        ByteBuffer byteBuffer;
        if (u()) {
            return true;
        }
        if (jVar.isDecodeOnly() != isDecodeOnly()) {
            return false;
        }
        ByteBuffer byteBuffer2 = jVar.f3728b;
        return byteBuffer2 == null || (byteBuffer = this.f3728b) == null || byteBuffer.position() + byteBuffer2.limit() < 3072000;
    }

    private void n() {
        super.clear();
        this.f3977m = 0;
        this.f3976l = -9223372036854775807L;
        this.f3730d = -9223372036854775807L;
    }

    private void w(com.google.android.exoplayer2.decoder.j jVar) {
        ByteBuffer byteBuffer = jVar.f3728b;
        if (byteBuffer != null) {
            jVar.g();
            f(byteBuffer.remaining());
            this.f3728b.put(byteBuffer);
        }
        if (jVar.isEndOfStream()) {
            setFlags(4);
        }
        if (jVar.isDecodeOnly()) {
            setFlags(Integer.MIN_VALUE);
        }
        if (jVar.isKeyFrame()) {
            setFlags(1);
        }
        int i6 = this.f3977m + 1;
        this.f3977m = i6;
        long j6 = jVar.f3730d;
        this.f3730d = j6;
        if (i6 == 1) {
            this.f3976l = j6;
        }
        jVar.clear();
    }

    @Override // com.google.android.exoplayer2.decoder.j, com.google.android.exoplayer2.decoder.a
    public void clear() {
        p();
        this.f3978n = 32;
    }

    public void l() {
        n();
        if (this.f3975k) {
            w(this.f3974h);
            this.f3975k = false;
        }
    }

    public void o() {
        com.google.android.exoplayer2.decoder.j jVar = this.f3974h;
        boolean z5 = false;
        com.google.android.exoplayer2.util.a.g((v() || isEndOfStream()) ? false : true);
        if (!jVar.h() && !jVar.hasSupplementalData()) {
            z5 = true;
        }
        com.google.android.exoplayer2.util.a.a(z5);
        if (m(jVar)) {
            w(jVar);
        } else {
            this.f3975k = true;
        }
    }

    public void p() {
        n();
        this.f3974h.clear();
        this.f3975k = false;
    }

    public int q() {
        return this.f3977m;
    }

    public long r() {
        return this.f3976l;
    }

    public long s() {
        return this.f3730d;
    }

    public com.google.android.exoplayer2.decoder.j t() {
        return this.f3974h;
    }

    public boolean u() {
        return this.f3977m == 0;
    }

    public boolean v() {
        ByteBuffer byteBuffer;
        return this.f3977m >= this.f3978n || ((byteBuffer = this.f3728b) != null && byteBuffer.position() >= 3072000) || this.f3975k;
    }

    public void x(int i6) {
        com.google.android.exoplayer2.util.a.a(i6 > 0);
        this.f3978n = i6;
    }
}
