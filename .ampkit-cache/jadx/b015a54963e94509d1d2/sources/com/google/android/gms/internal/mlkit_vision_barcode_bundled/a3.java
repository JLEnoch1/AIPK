package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class a3 extends x0 implements s26 {
    private static final a3 zzb;
    private int zzd;
    private int zze;
    private h5 zzf;
    private t4 zzg;
    private v4 zzh;

    static {
        a3 a3Var = new a3();
        zzb = a3Var;
        x0.z(a3.class, a3Var);
    }

    private a3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzd", "zze", a4.f10777a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new a3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new z2(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
