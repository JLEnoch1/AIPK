package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class e extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Map f10665c;
    final /* synthetic */ zzbr d;

    e(zzbr zzbrVar, Map map) {
        this.d = zzbrVar;
        this.f10665c = map;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.k0
    protected final Set a() {
        return new c(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Collection get(@CheckForNull Object obj) {
        Collection collection = (Collection) l0.a(this.f10665c, obj);
        if (collection == null) {
            return null;
        }
        return this.d.zzd(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzbr zzbrVar = this.d;
        if (this.f10665c == zzbrVar.zza) {
            zzbrVar.zzs();
        } else {
            f0.a(new d(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return l0.b(this.f10665c, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        return this == obj || this.f10665c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f10665c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.d.zzw();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object remove(@CheckForNull Object obj) {
        Collection collection = (Collection) this.f10665c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionZza = this.d.zza();
        collectionZza.addAll(collection);
        this.d.zzb -= collection.size();
        collection.clear();
        return collectionZza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f10665c.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f10665c.toString();
    }
}
