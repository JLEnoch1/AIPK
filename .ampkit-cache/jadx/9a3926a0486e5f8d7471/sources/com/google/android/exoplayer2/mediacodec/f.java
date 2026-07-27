package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.audio.c1;
import com.google.android.exoplayer2.s0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3981c;

    f() {
    }

    private long a(s0 s0Var) {
        return (this.f3979a * 1000000) / ((long) s0Var.B);
    }

    public void b() {
        this.f3979a = 0L;
        this.f3980b = 0L;
        this.f3981c = false;
    }

    public long c(s0 s0Var, com.google.android.exoplayer2.decoder.j jVar) {
        if (this.f3981c) {
            return jVar.f3730d;
        }
        ByteBuffer byteBuffer = (ByteBuffer) com.google.android.exoplayer2.util.a.e(jVar.f3728b);
        int i6 = 0;
        for (int i7 = 0; i7 < 4; i7++) {
            i6 = (i6 << 8) | (byteBuffer.get(i7) & 255);
        }
        int iM = c1.m(i6);
        if (iM == -1) {
            this.f3981c = true;
            com.google.android.exoplayer2.util.n.h("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return jVar.f3730d;
        }
        if (this.f3979a != 0) {
            long jA = a(s0Var);
            this.f3979a += (long) iM;
            return this.f3980b + jA;
        }
        long j6 = jVar.f3730d;
        this.f3980b = j6;
        this.f3979a = ((long) iM) - 529;
        return j6;
    }
}
