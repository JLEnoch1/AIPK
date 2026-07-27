package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends x0 implements s26 {
    private static final k zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        k kVar = new k();
        zzb = kVar;
        x0.z(k.class, kVar);
    }

    private k() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new k();
        }
        i iVar = null;
        if (i2 == 4) {
            return new j(iVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
