package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgr extends RuntimeException {
    public zzgr(p26 p26Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzer zza() {
        return new zzer(getMessage());
    }
}
