package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class m extends k implements List {
    final /* synthetic */ zzbr f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(zzbr zzbrVar, Object obj, @CheckForNull List list, k kVar) {
        super(zzbrVar, obj, list, kVar);
        this.f = zzbrVar;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        zzb();
        boolean zIsEmpty = this.f10680b.isEmpty();
        ((List) this.f10680b).add(i, obj);
        this.f.zzb++;
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f10680b).addAll(i, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f10680b.size();
        this.f.zzb += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        a();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzb();
        return ((List) this.f10680b).get(i);
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object obj) {
        zzb();
        return ((List) this.f10680b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object obj) {
        zzb();
        return ((List) this.f10680b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new l(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        zzb();
        Object objRemove = ((List) this.f10680b).remove(i);
        zzbr zzbrVar = this.f;
        zzbrVar.zzb--;
        c();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        zzb();
        return ((List) this.f10680b).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        zzb();
        List listSubList = ((List) this.f10680b).subList(i, i2);
        k kVar = this.f10681c;
        if (kVar == null) {
            kVar = this;
        }
        return this.f.zzm(this.f10679a, listSubList, kVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        zzb();
        return new l(this, i);
    }
}
