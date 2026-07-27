package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class c4 extends x0 implements s26 {
    private static final c4 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        c4 c4Var = new c4();
        zzb = c4Var;
        x0.z(c4.class, c4Var);
    }

    private c4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new c4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new b4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
