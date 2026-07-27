package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class e3 extends x0 implements s26 {
    private static final e3 zzb;
    private int zzd;
    private int zze = -1;

    static {
        e3 e3Var = new e3();
        zzb = e3Var;
        x0.z(e3.class, e3Var);
    }

    private e3() {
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
            return new e3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new d3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
