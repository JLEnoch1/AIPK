package com.google.common.collect;

import defpackage.nz2;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class CartesianList$1 extends ImmutableList<Object> {
    final /* synthetic */ j this$0;
    final /* synthetic */ int val$index;

    CartesianList$1(j jVar, int i) {
        this.val$index = i;
    }

    @Override // java.util.List
    public Object get(int i) {
        nz2.n(i, size());
        return ((List) j.a(null).get(i)).get(j.c(null, this.val$index, i));
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return j.a(null).size();
    }
}
