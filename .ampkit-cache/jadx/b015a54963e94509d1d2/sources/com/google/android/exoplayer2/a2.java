package com.google.android.exoplayer2;

import defpackage.gl3;
import defpackage.p54;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class a2 extends a {
    private final int i;
    private final int j;
    private final int[] k;
    private final int[] l;
    private final h2[] m;
    private final Object[] n;
    private final HashMap<Object, Integer> o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Collection<? extends f1> collection, gl3 gl3Var) {
        super(false, gl3Var);
        int iT = 0;
        int size = collection.size();
        this.k = new int[size];
        this.l = new int[size];
        this.m = new h2[size];
        this.n = new Object[size];
        this.o = new HashMap<>();
        int iM = 0;
        int i = 0;
        for (f1 f1Var : collection) {
            this.m[i] = f1Var.a();
            this.l[i] = iT;
            this.k[i] = iM;
            iT += this.m[i].t();
            iM += this.m[i].m();
            this.n[i] = f1Var.getUid();
            this.o.put(this.n[i], Integer.valueOf(i));
            i++;
        }
        this.i = iT;
        this.j = iM;
    }

    @Override // com.google.android.exoplayer2.a
    protected Object B(int i) {
        return this.n[i];
    }

    @Override // com.google.android.exoplayer2.a
    protected int D(int i) {
        return this.k[i];
    }

    @Override // com.google.android.exoplayer2.a
    protected int E(int i) {
        return this.l[i];
    }

    @Override // com.google.android.exoplayer2.a
    protected h2 H(int i) {
        return this.m[i];
    }

    List<h2> I() {
        return Arrays.asList(this.m);
    }

    @Override // com.google.android.exoplayer2.h2
    public int m() {
        return this.j;
    }

    @Override // com.google.android.exoplayer2.h2
    public int t() {
        return this.i;
    }

    @Override // com.google.android.exoplayer2.a
    protected int w(Object obj) {
        Integer num = this.o.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.a
    protected int x(int i) {
        return p54.h(this.k, i + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.a
    protected int y(int i) {
        return p54.h(this.l, i + 1, false, false);
    }
}
