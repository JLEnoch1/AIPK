package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzbr extends p implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    protected zzbr(Map map) {
        et5.c(map.isEmpty());
        this.zza = map;
    }

    static /* bridge */ /* synthetic */ void zzr(zzbr zzbrVar, Object obj) {
        Object objRemove;
        try {
            objRemove = zzbrVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzbrVar.zzb -= size;
        }
    }

    abstract Collection zza();

    Collection zzb() {
        throw null;
    }

    Collection zzc(Collection collection) {
        throw null;
    }

    Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // defpackage.ny5
    public final int zzh() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Collection zzi() {
        return new o(this);
    }

    public final Collection zzj(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzd(obj, collectionZza);
    }

    public final Collection zzk(@CheckForNull Object obj) {
        Collection collection = (Collection) this.zza.remove(obj);
        if (collection == null) {
            return zzb();
        }
        Collection collectionZza = zza();
        collectionZza.addAll(collection);
        this.zzb -= collection.size();
        collection.clear();
        return zzc(collectionZza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Iterator zzl() {
        return new b(this);
    }

    final List zzm(Object obj, List list, @CheckForNull k kVar) {
        return list instanceof RandomAccess ? new i(this, obj, list, kVar) : new m(this, obj, list, kVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Map zzo() {
        return new e(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Set zzp() {
        return new h(this, this.zza);
    }

    @Override // defpackage.ny5
    public final void zzs() {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p, defpackage.ny5
    public final boolean zzt(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
