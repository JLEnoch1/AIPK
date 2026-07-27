package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.t0;
import w1.r0;

/* JADX INFO: loaded from: classes.dex */
final class m implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f4460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4461c = -1;

    public m(q qVar, int i6) {
        this.f4460b = qVar;
        this.f4459a = i6;
    }

    private boolean c() {
        int i6 = this.f4461c;
        return (i6 == -1 || i6 == -3 || i6 == -2) ? false : true;
    }

    public void a() {
        com.google.android.exoplayer2.util.a.a(this.f4461c == -1);
        this.f4461c = this.f4460b.y(this.f4459a);
    }

    @Override // w1.r0
    public void b() throws s {
        int i6 = this.f4461c;
        if (i6 == -2) {
            throw new s(this.f4460b.n().e(this.f4459a).e(0).f4184n);
        }
        if (i6 == -1) {
            this.f4460b.T();
        } else if (i6 != -3) {
            this.f4460b.U(i6);
        }
    }

    public void d() {
        if (this.f4461c != -1) {
            this.f4460b.n0(this.f4459a);
            this.f4461c = -1;
        }
    }

    @Override // w1.r0
    public int e(t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
        if (this.f4461c == -3) {
            jVar.addFlag(4);
            return -4;
        }
        if (c()) {
            return this.f4460b.c0(this.f4461c, t0Var, jVar, z5);
        }
        return -3;
    }

    @Override // w1.r0
    public boolean g() {
        return this.f4461c == -3 || (c() && this.f4460b.Q(this.f4461c));
    }

    @Override // w1.r0
    public int r(long j6) {
        if (c()) {
            return this.f4460b.m0(this.f4461c, j6);
        }
        return 0;
    }
}
