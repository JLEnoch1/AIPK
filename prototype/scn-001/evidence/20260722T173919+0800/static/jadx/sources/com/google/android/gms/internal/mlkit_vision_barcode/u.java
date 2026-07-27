package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.bt5;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class u extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzci f10686a;

    u(zzci zzciVar) {
        this.f10686a = zzciVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f10686a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        Map mapZzl = this.f10686a.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iZzw = this.f10686a.zzw(entry.getKey());
            if (iZzw != -1 && bt5.a(zzci.zzj(this.f10686a, iZzw), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzci zzciVar = this.f10686a;
        Map mapZzl = zzciVar.zzl();
        return mapZzl != null ? mapZzl.entrySet().iterator() : new s(zzciVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object obj) {
        Map mapZzl = this.f10686a.zzl();
        if (mapZzl != null) {
            return mapZzl.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        zzci zzciVar = this.f10686a;
        if (zzciVar.zzr()) {
            return false;
        }
        int iZzv = zzciVar.zzv();
        Object key = entry.getKey();
        Object value = entry.getValue();
        zzci zzciVar2 = this.f10686a;
        int iB = z.b(key, value, iZzv, zzci.zzi(zzciVar2), zzciVar2.zzA(), zzciVar2.zzB(), zzciVar2.zzC());
        if (iB == -1) {
            return false;
        }
        this.f10686a.zzq(iB, iZzv);
        zzci zzciVar3 = this.f10686a;
        zzciVar3.zzg--;
        this.f10686a.zzo();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f10686a.size();
    }
}
