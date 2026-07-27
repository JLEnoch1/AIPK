package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    Collection f10663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f10664c;

    d(e eVar) {
        this.f10664c = eVar;
        this.f10662a = eVar.f10665c.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10662a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f10662a.next();
        this.f10663b = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new zzco(key, this.f10664c.d.zzd(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        et5.e(this.f10663b != null, "no calls to next() since the last call to remove()");
        this.f10662a.remove();
        this.f10664c.d.zzb -= this.f10663b.size();
        this.f10663b.clear();
        this.f10663b = null;
    }
}
