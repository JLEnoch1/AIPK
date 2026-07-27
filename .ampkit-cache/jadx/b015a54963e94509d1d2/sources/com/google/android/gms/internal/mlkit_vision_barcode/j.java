package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class j implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection f10676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f10677c;

    j(k kVar) {
        this.f10677c = kVar;
        Collection collection = kVar.f10680b;
        this.f10676b = collection;
        this.f10675a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    j(k kVar, Iterator it) {
        this.f10677c = kVar;
        this.f10676b = kVar.f10680b;
        this.f10675a = it;
    }

    final void a() {
        this.f10677c.zzb();
        if (this.f10677c.f10680b != this.f10676b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f10675a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f10675a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f10675a.remove();
        zzbr zzbrVar = this.f10677c.e;
        zzbrVar.zzb--;
        this.f10677c.c();
    }
}
