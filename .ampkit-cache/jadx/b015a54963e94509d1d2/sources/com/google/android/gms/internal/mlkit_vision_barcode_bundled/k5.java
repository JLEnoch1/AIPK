package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class k5 extends x0 implements s26 {
    private static final k5 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        k5 k5Var = new k5();
        zzb = k5Var;
        x0.z(k5.class, k5Var);
    }

    private k5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", i5.f10813a, "zzg"});
        }
        if (i2 == 3) {
            return new k5();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new j5(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
