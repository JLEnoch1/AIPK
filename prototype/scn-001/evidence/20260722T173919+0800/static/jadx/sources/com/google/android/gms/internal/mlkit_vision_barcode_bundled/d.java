package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends x0 implements s26 {
    private static final d zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        d dVar = new d();
        zzb = dVar;
        x0.z(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", u5.f10860a, "zzf"});
        }
        if (i2 == 3) {
            return new d();
        }
        b bVar = null;
        if (i2 == 4) {
            return new c(bVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
