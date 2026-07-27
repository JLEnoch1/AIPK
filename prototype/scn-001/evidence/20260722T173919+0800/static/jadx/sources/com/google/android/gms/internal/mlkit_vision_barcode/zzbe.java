package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.tx5;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzbe extends zzbr implements tx5 {
    protected zzbe(Map map) {
        super(map);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    final /* synthetic */ Collection zzb() {
        return Collections.emptyList();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    final Collection zzc(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbr
    final Collection zzd(Object obj, Collection collection) {
        return zzm(obj, (List) collection, null);
    }

    @Override // defpackage.tx5
    public final List zze(Object obj) {
        return (List) super.zzj(obj);
    }

    public final List zzf(@CheckForNull Object obj) {
        return (List) super.zzk(obj);
    }
}
