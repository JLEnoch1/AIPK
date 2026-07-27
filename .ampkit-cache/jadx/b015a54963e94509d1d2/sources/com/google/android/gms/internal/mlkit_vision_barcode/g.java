package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    Map.Entry f10670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f10671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ h f10672c;

    g(h hVar, Iterator it) {
        this.f10671b = it;
        this.f10672c = hVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10671b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f10671b.next();
        this.f10670a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        et5.e(this.f10670a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f10670a.getValue();
        this.f10671b.remove();
        this.f10672c.f10673b.zzb -= collection.size();
        collection.clear();
        this.f10670a = null;
    }
}
