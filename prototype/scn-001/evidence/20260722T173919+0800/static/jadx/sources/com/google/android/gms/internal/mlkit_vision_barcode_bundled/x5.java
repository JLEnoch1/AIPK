package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class x5 extends x0 implements s26 {
    private static final x5 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private n5 zzg;
    private byte zzh = 2;

    static {
        x5 x5Var = new x5();
        zzb = x5Var;
        x0.z(x5.class, x5Var);
        x0.m(n5.I(), x5Var, x5Var, null, 13258261, zzhf.zzk, x5.class);
    }

    private x5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new x5();
        }
        v5 v5Var = null;
        if (i2 == 4) {
            return new w5(v5Var);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
