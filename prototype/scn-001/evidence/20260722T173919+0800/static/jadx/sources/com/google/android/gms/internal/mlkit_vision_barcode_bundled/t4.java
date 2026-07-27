package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class t4 extends x0 implements s26 {
    private static final t4 zzb;
    private int zzd;
    private String zze = "";
    private z4 zzf;

    static {
        t4 t4Var = new t4();
        zzb = t4Var;
        x0.z(t4.class, t4Var);
    }

    private t4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new t4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new s4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
