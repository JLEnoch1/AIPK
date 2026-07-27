package com.google.android.exoplayer2.source.rtsp;

import android.os.SystemClock;
import androidx.annotation.GuardedBy;
import defpackage.cq2;
import defpackage.eg0;
import defpackage.mf;
import defpackage.my2;
import defpackage.ns0;
import defpackage.os0;
import defpackage.ps0;
import defpackage.sd3;
import defpackage.y93;
import defpackage.z93;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class e implements ns0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z93 f9894a;
    private final int d;
    private ps0 g;
    private boolean h;

    @GuardedBy("lock")
    private boolean k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f9895b = new cq2(65507);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f9896c = new cq2();
    private final Object e = new Object();
    private final g f = new g();
    private volatile long i = -9223372036854775807L;
    private volatile int j = -1;

    @GuardedBy("lock")
    private long l = -9223372036854775807L;

    @GuardedBy("lock")
    private long m = -9223372036854775807L;

    public e(h hVar, int i) {
        this.d = i;
        this.f9894a = (z93) mf.e(new eg0().a(hVar));
    }

    private static long b(long j) {
        return j - 30;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        synchronized (this.e) {
            this.l = j;
            this.m = j2;
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f9894a.b(ps0Var, this.d);
        ps0Var.s();
        ps0Var.p(new sd3.b(-9223372036854775807L));
        this.g = ps0Var;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        mf.e(this.g);
        int i = os0Var.read(this.f9895b.e(), 0, 65507);
        if (i == -1) {
            return -1;
        }
        if (i == 0) {
            return 0;
        }
        this.f9895b.S(0);
        this.f9895b.R(i);
        y93 y93VarD = y93.d(this.f9895b);
        if (y93VarD == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jB = b(jElapsedRealtime);
        this.f.e(y93VarD, jElapsedRealtime);
        y93 y93VarF = this.f.f(jB);
        if (y93VarF == null) {
            return 0;
        }
        if (!this.h) {
            if (this.i == -9223372036854775807L) {
                this.i = y93VarF.h;
            }
            if (this.j == -1) {
                this.j = y93VarF.g;
            }
            this.f9894a.c(this.i, this.j);
            this.h = true;
        }
        synchronized (this.e) {
            if (!this.k) {
                do {
                    this.f9896c.P(y93VarF.k);
                    this.f9894a.d(this.f9896c, y93VarF.h, y93VarF.g, y93VarF.e);
                    y93VarF = this.f.f(jB);
                } while (y93VarF != null);
            } else if (this.l != -9223372036854775807L && this.m != -9223372036854775807L) {
                this.f.g();
                this.f9894a.a(this.l, this.m);
                this.k = false;
                this.l = -9223372036854775807L;
                this.m = -9223372036854775807L;
            }
        }
        return 0;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    public boolean f() {
        return this.h;
    }

    public void g() {
        synchronized (this.e) {
            this.k = true;
        }
    }

    public void h(int i) {
        this.j = i;
    }

    public void i(long j) {
        this.i = j;
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
