package com.google.common.collect;

import defpackage.nz2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class q0<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<? extends F> f11443a;

    q0(Iterator<? extends F> it) {
        this.f11443a = (Iterator) nz2.p(it);
    }

    abstract T a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11443a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f11443a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11443a.remove();
    }
}
