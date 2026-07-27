package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class c extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f10661a;

    c(e eVar) {
        this.f10661a = eVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.h0
    final Map a() {
        return this.f10661a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.h0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        Set setEntrySet = this.f10661a.f10665c.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.f10661a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        e eVar = this.f10661a;
        zzbr.zzr(eVar.d, entry.getKey());
        return true;
    }
}
