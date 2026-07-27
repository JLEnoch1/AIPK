package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends x0 implements s26 {
    private static final a zzb;
    private int zzd;
    private d zze;
    private boolean zzf;

    static {
        a aVar = new a();
        zzb = aVar;
        x0.z(a.class, aVar);
    }

    private a() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new a();
        }
        b6 b6Var = null;
        if (i2 == 4) {
            return new c6(b6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
