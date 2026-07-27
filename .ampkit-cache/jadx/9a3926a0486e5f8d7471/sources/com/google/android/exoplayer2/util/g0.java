package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.h1;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f4743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h1 f4747e = h1.f3905d;

    public g0(c cVar) {
        this.f4743a = cVar;
    }

    public void a(long j6) {
        this.f4745c = j6;
        if (this.f4744b) {
            this.f4746d = this.f4743a.c();
        }
    }

    @Override // com.google.android.exoplayer2.util.p
    public h1 b() {
        return this.f4747e;
    }

    public void c() {
        if (this.f4744b) {
            return;
        }
        this.f4746d = this.f4743a.c();
        this.f4744b = true;
    }

    public void d() {
        if (this.f4744b) {
            a(z());
            this.f4744b = false;
        }
    }

    @Override // com.google.android.exoplayer2.util.p
    public void h(h1 h1Var) {
        if (this.f4744b) {
            a(z());
        }
        this.f4747e = h1Var;
    }

    @Override // com.google.android.exoplayer2.util.p
    public long z() {
        long j6 = this.f4745c;
        if (!this.f4744b) {
            return j6;
        }
        long jC = this.f4743a.c() - this.f4746d;
        h1 h1Var = this.f4747e;
        return j6 + (h1Var.f3906a == 1.0f ? com.google.android.exoplayer2.p.a(jC) : h1Var.a(jC));
    }
}
