package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class m3 extends x0 implements s26 {
    private static final m3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        m3 m3Var = new m3();
        zzb = m3Var;
        x0.z(m3.class, m3Var);
    }

    private m3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", l3.f10826a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new m3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new k3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
