package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class o4 extends x0 implements s26 {
    private static final o4 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        o4 o4Var = new o4();
        zzb = o4Var;
        x0.z(o4.class, o4Var);
    }

    private o4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", m4.f10827a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new o4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new n4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
