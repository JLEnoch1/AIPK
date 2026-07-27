package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.s26;

/* JADX INFO: loaded from: classes3.dex */
public final class t3 extends x0 implements s26 {
    private static final t3 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        t3 t3Var = new t3();
        zzb = t3Var;
        x0.z(t3.class, t3Var);
    }

    private t3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", u3.f10859a, "zzf"});
        }
        if (i2 == 3) {
            return new t3();
        }
        y2 y2Var = null;
        if (i2 == 4) {
            return new s3(y2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
