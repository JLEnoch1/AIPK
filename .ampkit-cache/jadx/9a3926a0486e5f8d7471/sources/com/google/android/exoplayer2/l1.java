package com.google.android.exoplayer2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class l1 extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f3928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f3929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f3930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f3931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y1[] f3932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object[] f3933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f3934k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Collection collection, w1.t0 t0Var) {
        super(false, t0Var);
        int iO = 0;
        int size = collection.size();
        this.f3930g = new int[size];
        this.f3931h = new int[size];
        this.f3932i = new y1[size];
        this.f3933j = new Object[size];
        this.f3934k = new HashMap();
        Iterator it = collection.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            this.f3932i[i7] = c1Var.b();
            this.f3931h[i7] = iO;
            this.f3930g[i7] = i6;
            iO += this.f3932i[i7].o();
            i6 += this.f3932i[i7].i();
            this.f3933j[i7] = c1Var.a();
            this.f3934k.put(this.f3933j[i7], Integer.valueOf(i7));
            i7++;
        }
        this.f3928e = iO;
        this.f3929f = i6;
    }

    @Override // com.google.android.exoplayer2.a
    protected y1 C(int i6) {
        return this.f3932i[i6];
    }

    List D() {
        return Arrays.asList(this.f3932i);
    }

    @Override // com.google.android.exoplayer2.y1
    public int i() {
        return this.f3929f;
    }

    @Override // com.google.android.exoplayer2.y1
    public int o() {
        return this.f3928e;
    }

    @Override // com.google.android.exoplayer2.a
    protected int r(Object obj) {
        Integer num = (Integer) this.f3934k.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.google.android.exoplayer2.a
    protected int s(int i6) {
        return com.google.android.exoplayer2.util.s0.h(this.f3930g, i6 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.a
    protected int t(int i6) {
        return com.google.android.exoplayer2.util.s0.h(this.f3931h, i6 + 1, false, false);
    }

    @Override // com.google.android.exoplayer2.a
    protected Object w(int i6) {
        return this.f3933j[i6];
    }

    @Override // com.google.android.exoplayer2.a
    protected int y(int i6) {
        return this.f3930g[i6];
    }

    @Override // com.google.android.exoplayer2.a
    protected int z(int i6) {
        return this.f3931h[i6];
    }
}
