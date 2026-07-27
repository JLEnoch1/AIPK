package com.facebook.imagepipeline.memory;

import defpackage.xk2;
import java.util.LinkedList;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
class j<V> extends a<V> {
    private LinkedList<xk2<V>> f;

    public j(int i, int i2, int i3) {
        super(i, i2, i3, false);
        this.f = new LinkedList<>();
    }

    @Override // com.facebook.imagepipeline.memory.a
    void a(V v) {
        xk2<V> xk2VarPoll = this.f.poll();
        if (xk2VarPoll == null) {
            xk2VarPoll = new xk2<>();
        }
        xk2VarPoll.c(v);
        this.f9084c.add(xk2VarPoll);
    }

    @Override // com.facebook.imagepipeline.memory.a
    public V g() {
        xk2<V> xk2Var = (xk2) this.f9084c.poll();
        V vB = xk2Var.b();
        xk2Var.a();
        this.f.add(xk2Var);
        return vB;
    }
}
