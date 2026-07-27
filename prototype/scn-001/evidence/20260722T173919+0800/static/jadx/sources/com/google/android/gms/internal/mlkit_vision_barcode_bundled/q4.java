package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class q4 extends x0 implements s26 {
    private static final q4 zzb;
    private int zzd;
    private int zze;

    static {
        q4 q4Var = new q4();
        zzb = q4Var;
        x0.z(q4.class, q4Var);
    }

    private q4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new q4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new p4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
