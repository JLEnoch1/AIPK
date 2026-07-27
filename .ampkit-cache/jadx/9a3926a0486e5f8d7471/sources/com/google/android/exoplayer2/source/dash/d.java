package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.decoder.j;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.t0;
import w1.r0;

/* JADX INFO: loaded from: classes.dex */
final class d implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f4330a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f4332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a2.e f4334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4336g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1.c f4331b = new p1.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f4337h = -9223372036854775807L;

    public d(a2.e eVar, s0 s0Var, boolean z5) {
        this.f4330a = s0Var;
        this.f4334e = eVar;
        this.f4332c = eVar.f79b;
        d(eVar, z5);
    }

    public String a() {
        return this.f4334e.a();
    }

    @Override // w1.r0
    public void b() {
    }

    public void c(long j6) {
        int iE = com.google.android.exoplayer2.util.s0.e(this.f4332c, j6, true, false);
        this.f4336g = iE;
        if (!(this.f4333d && iE == this.f4332c.length)) {
            j6 = -9223372036854775807L;
        }
        this.f4337h = j6;
    }

    public void d(a2.e eVar, boolean z5) {
        int i6 = this.f4336g;
        long j6 = i6 == 0 ? -9223372036854775807L : this.f4332c[i6 - 1];
        this.f4333d = z5;
        this.f4334e = eVar;
        long[] jArr = eVar.f79b;
        this.f4332c = jArr;
        long j7 = this.f4337h;
        if (j7 != -9223372036854775807L) {
            c(j7);
        } else if (j6 != -9223372036854775807L) {
            this.f4336g = com.google.android.exoplayer2.util.s0.e(jArr, j6, false, false);
        }
    }

    @Override // w1.r0
    public int e(t0 t0Var, j jVar, boolean z5) {
        if (z5 || !this.f4335f) {
            t0Var.f4569b = this.f4330a;
            this.f4335f = true;
            return -5;
        }
        int i6 = this.f4336g;
        if (i6 == this.f4332c.length) {
            if (this.f4333d) {
                return -3;
            }
            jVar.setFlags(4);
            return -4;
        }
        this.f4336g = i6 + 1;
        byte[] bArrA = this.f4331b.a(this.f4334e.f78a[i6]);
        jVar.f(bArrA.length);
        jVar.f3728b.put(bArrA);
        jVar.f3730d = this.f4332c[i6];
        jVar.setFlags(1);
        return -4;
    }

    @Override // w1.r0
    public boolean g() {
        return true;
    }

    @Override // w1.r0
    public int r(long j6) {
        int iMax = Math.max(this.f4336g, com.google.android.exoplayer2.util.s0.e(this.f4332c, j6, true, false));
        int i6 = iMax - this.f4336g;
        this.f4336g = iMax;
        return i6;
    }
}
