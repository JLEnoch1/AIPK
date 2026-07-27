package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
abstract class r1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f5854a;

    r1(Iterator it) {
        this.f5854a = (Iterator) com.google.common.base.j.j(it);
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5854a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f5854a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5854a.remove();
    }
}
