package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class f implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f10667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    Object f10668b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    Collection f10669c = null;
    Iterator d = zzcw.INSTANCE;
    final /* synthetic */ zzbr e;

    f(zzbr zzbrVar) {
        this.e = zzbrVar;
        this.f10667a = zzbrVar.zza.entrySet().iterator();
    }

    abstract Object a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10667a.hasNext() || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f10667a.next();
            this.f10668b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f10669c = collection;
            this.d = collection.iterator();
        }
        return a(this.f10668b, this.d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.d.remove();
        Collection collection = this.f10669c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f10667a.remove();
        }
        zzbr zzbrVar = this.e;
        zzbrVar.zzb--;
    }
}
