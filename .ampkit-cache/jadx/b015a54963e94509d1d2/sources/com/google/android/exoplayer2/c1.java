package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.o;
import defpackage.mf;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.b f9347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9349c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    c1(o.b bVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = false;
        mf.a(!z4 || z2);
        mf.a(!z3 || z2);
        if (!z || (!z2 && !z3 && !z4)) {
            z5 = true;
        }
        mf.a(z5);
        this.f9347a = bVar;
        this.f9348b = j;
        this.f9349c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public c1 a(long j) {
        return j == this.f9349c ? this : new c1(this.f9347a, this.f9348b, j, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public c1 b(long j) {
        return j == this.f9348b ? this : new c1(this.f9347a, j, this.f9349c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c1.class != obj.getClass()) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f9348b == c1Var.f9348b && this.f9349c == c1Var.f9349c && this.d == c1Var.d && this.e == c1Var.e && this.f == c1Var.f && this.g == c1Var.g && this.h == c1Var.h && this.i == c1Var.i && p54.c(this.f9347a, c1Var.f9347a);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f9347a.hashCode()) * 31) + ((int) this.f9348b)) * 31) + ((int) this.f9349c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
