package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class a6 extends x0 implements s26 {
    private static final a6 zzb;
    private int zzd;
    private a zze;

    static {
        a6 a6Var = new a6();
        zzb = a6Var;
        x0.z(a6.class, a6Var);
    }

    private a6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new a6();
        }
        y5 y5Var = null;
        if (i2 == 4) {
            return new z5(y5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
