package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class k extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f10679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Collection f10680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    final k f10681c;

    @CheckForNull
    final Collection d;
    final /* synthetic */ zzbr e;

    k(zzbr zzbrVar, Object obj, @CheckForNull Collection collection, k kVar) {
        this.e = zzbrVar;
        this.f10679a = obj;
        this.f10680b = collection;
        this.f10681c = kVar;
        this.d = kVar == null ? null : kVar.f10680b;
    }

    final void a() {
        k kVar = this.f10681c;
        if (kVar != null) {
            kVar.a();
            return;
        }
        zzbr zzbrVar = this.e;
        zzbrVar.zza.put(this.f10679a, this.f10680b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.f10680b.isEmpty();
        boolean zAdd = this.f10680b.add(obj);
        if (zAdd) {
            this.e.zzb++;
            if (zIsEmpty) {
                a();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f10680b.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f10680b.size();
        this.e.zzb += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    final void c() {
        k kVar = this.f10681c;
        if (kVar != null) {
            kVar.c();
        } else if (this.f10680b.isEmpty()) {
            zzbr zzbrVar = this.e;
            zzbrVar.zza.remove(this.f10679a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f10680b.clear();
        this.e.zzb -= size;
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@CheckForNull Object obj) {
        zzb();
        return this.f10680b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.f10680b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.f10680b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.f10680b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new j(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(@CheckForNull Object obj) {
        zzb();
        boolean zRemove = this.f10680b.remove(obj);
        if (zRemove) {
            zzbr zzbrVar = this.e;
            zzbrVar.zzb--;
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f10680b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f10680b.size();
            this.e.zzb += size2 - size;
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f10680b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f10680b.size();
            this.e.zzb += size2 - size;
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.f10680b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.f10680b.toString();
    }

    final void zzb() {
        k kVar = this.f10681c;
        if (kVar != null) {
            kVar.zzb();
            k kVar2 = this.f10681c;
            if (kVar2.f10680b != this.d) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f10680b.isEmpty()) {
            zzbr zzbrVar = this.e;
            Collection collection = (Collection) zzbrVar.zza.get(this.f10679a);
            if (collection != null) {
                this.f10680b = collection;
            }
        }
    }
}
