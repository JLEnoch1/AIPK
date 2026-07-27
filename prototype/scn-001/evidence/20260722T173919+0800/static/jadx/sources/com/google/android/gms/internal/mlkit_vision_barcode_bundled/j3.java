package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class j3 extends x0 implements s26 {
    private static final j3 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        j3 j3Var = new j3();
        zzb = j3Var;
        x0.z(j3.class, j3Var);
    }

    private j3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", i3.f10812a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new j3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new h3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
