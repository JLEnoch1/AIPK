package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.z0;
import defpackage.xz3;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 extends c<Void> {
    private static final Void l = null;
    protected final o k;

    protected f0(o oVar) {
        this.k = oVar;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected final void B(@Nullable xz3 xz3Var) {
        super.B(xz3Var);
        U();
    }

    @Nullable
    protected o.b L(o.b bVar) {
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    @Nullable
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final o.b F(Void r1, o.b bVar) {
        return L(bVar);
    }

    protected long N(long j) {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final long G(Void r1, long j) {
        return N(j);
    }

    protected int P(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final int H(Void r1, int i) {
        return P(i);
    }

    protected abstract void R(h2 h2Var);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void I(Void r1, o oVar, h2 h2Var) {
        R(h2Var);
    }

    protected final void T() {
        K(l, this.k);
    }

    protected void U() {
        T();
    }

    @Override // com.google.android.exoplayer2.source.o
    public z0 getMediaItem() {
        return this.k.getMediaItem();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.o
    public boolean p() {
        return this.k.p();
    }

    @Override // com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.o
    @Nullable
    public h2 q() {
        return this.k.q();
    }
}
