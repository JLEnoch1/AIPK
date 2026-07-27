package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class v4 extends x0 implements s26 {
    private static final v4 zzb;
    private int zzd;
    private r06 zze = x0.t();
    private x4 zzf;
    private c3 zzg;

    static {
        v4 v4Var = new v4();
        zzb = v4Var;
        x0.z(v4.class, v4Var);
    }

    private v4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", h5.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new v4();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new u4(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
