package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.vw6;
import defpackage.z06;

/* JADX INFO: loaded from: classes3.dex */
final class zzev extends zzer {
    final /* synthetic */ u0 zza;
    private final vw6 zzb;

    zzev(u0 u0Var, vw6 vw6Var) {
        this.zza = u0Var;
        this.zzb = vw6Var;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final /* bridge */ /* synthetic */ Object zza() throws Exception {
        return this.zzb.a();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final String zzb() {
        return this.zzb.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final void zzc(Throwable th) {
        this.zza.a(th);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final /* synthetic */ void zzd(Object obj) {
        this.zza.b((z06) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final boolean zzf() {
        return this.zza.isDone();
    }
}
