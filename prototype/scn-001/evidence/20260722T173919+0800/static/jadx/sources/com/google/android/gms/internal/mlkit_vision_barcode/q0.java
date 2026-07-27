package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
abstract class q0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10685a;

    q0(Iterator it) {
        it.getClass();
        this.f10685a = it;
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10685a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f10685a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10685a.remove();
    }
}
