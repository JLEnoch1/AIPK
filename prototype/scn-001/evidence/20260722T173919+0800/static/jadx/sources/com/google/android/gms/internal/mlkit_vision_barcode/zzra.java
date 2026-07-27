package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.v16;

/* JADX INFO: loaded from: classes3.dex */
public enum zzra implements v16 {
    TYPE_UNKNOWN(0),
    TYPE_THIN(1),
    TYPE_THICK(2),
    TYPE_GMV(3);

    private final int zzf;

    zzra(int i) {
        this.zzf = i;
    }

    @Override // defpackage.v16
    public final int zza() {
        return this.zzf;
    }
}
