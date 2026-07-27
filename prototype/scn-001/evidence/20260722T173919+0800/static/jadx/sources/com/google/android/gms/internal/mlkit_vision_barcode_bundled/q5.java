package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class q5 extends x0 implements s26 {
    private static final q5 zzb;
    private int zzd;
    private r06 zze = x0.t();
    private String zzf = "";

    static {
        q5 q5Var = new q5();
        zzb = q5Var;
        x0.z(q5.class, q5Var);
    }

    private q5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new q5();
        }
        o5 o5Var = null;
        if (i2 == 4) {
            return new p5(o5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
