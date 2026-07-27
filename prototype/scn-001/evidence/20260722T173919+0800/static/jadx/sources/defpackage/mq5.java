package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* JADX INFO: loaded from: classes4.dex */
public final class mq5 extends x0 implements s26 {
    private static final mq5 zzb;
    private int zzd;
    private int zze;
    private zzdf zzf = zzdf.zzb;

    static {
        mq5 mq5Var = new mq5();
        zzb = mq5Var;
        x0.z(mq5.class, mq5Var);
    }

    private mq5() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new mq5();
        }
        op5 op5Var = null;
        if (i2 == 4) {
            return new fq5(op5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
