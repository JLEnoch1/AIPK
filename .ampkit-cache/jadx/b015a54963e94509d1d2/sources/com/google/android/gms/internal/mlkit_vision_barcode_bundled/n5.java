package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
public final class n5 extends u0 {
    private static final n5 zzd;
    private byte zze = 2;

    static {
        n5 n5Var = new n5();
        zzd = n5Var;
        x0.z(n5.class, n5Var);
    }

    private n5() {
    }

    public static n5 I() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        l5 l5Var = null;
        if (i2 == 2) {
            return x0.w(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new n5();
        }
        if (i2 == 4) {
            return new m5(l5Var);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
