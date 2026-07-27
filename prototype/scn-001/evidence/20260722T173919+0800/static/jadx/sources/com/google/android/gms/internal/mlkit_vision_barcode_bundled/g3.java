package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class g3 extends x0 implements s26 {
    private static final g3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        g3 g3Var = new g3();
        zzb = g3Var;
        x0.z(g3.class, g3Var);
    }

    private g3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new g3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new f3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
