package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.d16;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class b1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f10778a;

    public b1(Iterator it) {
        this.f10778a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10778a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f10778a.next();
        return entry.getValue() instanceof d16 ? new a1(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10778a.remove();
    }
}
