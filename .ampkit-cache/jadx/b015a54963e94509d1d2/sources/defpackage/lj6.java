package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;

/* JADX INFO: loaded from: classes3.dex */
public final class lj6 extends x0 implements s26 {
    private static final lj6 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        lj6 lj6Var = new lj6();
        zzb = lj6Var;
        x0.z(lj6.class, lj6Var);
    }

    private lj6() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", wr6.class, ay6.class, iv6.class});
        }
        if (i2 == 3) {
            return new lj6();
        }
        df6 df6Var = null;
        if (i2 == 4) {
            return new jh6(df6Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
