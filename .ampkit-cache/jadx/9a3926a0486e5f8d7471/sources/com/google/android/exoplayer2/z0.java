package com.google.android.exoplayer2;

import w1.v;

/* JADX INFO: loaded from: classes.dex */
final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v.a f4980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4987h;

    z0(v.a aVar, long j6, long j7, long j8, long j9, boolean z5, boolean z6, boolean z7) {
        this.f4980a = aVar;
        this.f4981b = j6;
        this.f4982c = j7;
        this.f4983d = j8;
        this.f4984e = j9;
        this.f4985f = z5;
        this.f4986g = z6;
        this.f4987h = z7;
    }

    public z0 a(long j6) {
        return j6 == this.f4982c ? this : new z0(this.f4980a, this.f4981b, j6, this.f4983d, this.f4984e, this.f4985f, this.f4986g, this.f4987h);
    }

    public z0 b(long j6) {
        return j6 == this.f4981b ? this : new z0(this.f4980a, j6, this.f4982c, this.f4983d, this.f4984e, this.f4985f, this.f4986g, this.f4987h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z0.class != obj.getClass()) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f4981b == z0Var.f4981b && this.f4982c == z0Var.f4982c && this.f4983d == z0Var.f4983d && this.f4984e == z0Var.f4984e && this.f4985f == z0Var.f4985f && this.f4986g == z0Var.f4986g && this.f4987h == z0Var.f4987h && com.google.android.exoplayer2.util.s0.c(this.f4980a, z0Var.f4980a);
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f4980a.hashCode()) * 31) + ((int) this.f4981b)) * 31) + ((int) this.f4982c)) * 31) + ((int) this.f4983d)) * 31) + ((int) this.f4984e)) * 31) + (this.f4985f ? 1 : 0)) * 31) + (this.f4986g ? 1 : 0)) * 31) + (this.f4987h ? 1 : 0);
    }
}
