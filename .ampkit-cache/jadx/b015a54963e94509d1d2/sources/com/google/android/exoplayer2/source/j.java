package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.h2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends h2 {
    protected final h2 f;

    public j(h2 h2Var) {
        this.f = h2Var;
    }

    @Override // com.google.android.exoplayer2.h2
    public int e(boolean z) {
        return this.f.e(z);
    }

    @Override // com.google.android.exoplayer2.h2
    public int f(Object obj) {
        return this.f.f(obj);
    }

    @Override // com.google.android.exoplayer2.h2
    public int g(boolean z) {
        return this.f.g(z);
    }

    @Override // com.google.android.exoplayer2.h2
    public int i(int i, int i2, boolean z) {
        return this.f.i(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.h2
    public h2.b k(int i, h2.b bVar, boolean z) {
        return this.f.k(i, bVar, z);
    }

    @Override // com.google.android.exoplayer2.h2
    public int m() {
        return this.f.m();
    }

    @Override // com.google.android.exoplayer2.h2
    public int p(int i, int i2, boolean z) {
        return this.f.p(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.h2
    public Object q(int i) {
        return this.f.q(i);
    }

    @Override // com.google.android.exoplayer2.h2
    public h2.d s(int i, h2.d dVar, long j) {
        return this.f.s(i, dVar, j);
    }

    @Override // com.google.android.exoplayer2.h2
    public int t() {
        return this.f.t();
    }
}
