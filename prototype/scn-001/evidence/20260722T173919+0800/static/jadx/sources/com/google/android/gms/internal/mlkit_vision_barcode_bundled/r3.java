package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.r06;
import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class r3 extends x0 implements s26 {
    private static final r3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private r06 zzg = x0.t();
    private int zzh;

    static {
        r3 r3Var = new r3();
        zzb = r3Var;
        x0.z(r3.class, r3Var);
    }

    private r3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", p3.f10840a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new r3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new o3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
